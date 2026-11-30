package org.telegram.ui;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.RecordingCanvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.graphics.SurfaceTexture;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.media.AudioManager;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.os.SystemClock;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.URLSpan;
import android.transition.ChangeBounds;
import android.transition.Fade;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.util.Pair;
import android.util.Property;
import android.util.Range;
import android.util.SparseArray;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.OvershootInterpolator;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Scroller;
import android.widget.Space;
import android.widget.TextView;
import android.widget.Toast;
import android.window.OnBackInvokedDispatcher;
import androidx.core.content.FileProvider;
import j$.util.Objects;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.camera.Size;
import org.telegram.messenger.video.VideoAds;
import org.telegram.messenger.video.VideoFramesRewinder;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.Components.ClippingImageView;
import org.telegram.ui.Components.Crop.CropAreaView;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.PhotoViewer;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public class PhotoViewer implements ap7, nv4, mv4, b94 {
    public static Drawable[] d9;
    public static final Paint e9 = new Paint(2);
    public static final HashMap f9 = new HashMap();
    public static DecelerateInterpolator g9;
    public static Paint h9;
    public static final Property i9;
    public static volatile PhotoViewer j9;
    public static volatile PhotoViewer k9;
    public j8 A0;
    public ihc A1;
    public View A2;
    public final int[] A3;
    public ImageReceiver A4;
    public boolean A5;
    public float A6;
    public boolean A7;
    public long A8;
    public r6 B0;
    public n1a B1;
    public AnimatorSet B2;
    public boolean B3;
    public ImageReceiver B4;
    public byte B5;
    public float B6;
    public boolean B7;
    public float B8;
    public r7 C0;
    public AnimatorSet C1;
    public TextureView C2;
    public Bitmap C3;
    public ImageReceiver C4;
    public long C5;
    public float C6;
    public c C7;
    public pe8 C8;
    public r7 D0;
    public ia8 D1;
    public SurfaceView D2;
    public Bitmap D3;
    public fi0 D4;
    public long D5;
    public float D6;
    public final float[] D7;
    public y57 D8;
    public Activity E;
    public r7 E0;
    public final d43 E1;
    public boolean E2;
    public ImageView E3;
    public fi0 E4;
    public e79 E5;
    public float E6;
    public final float[] E7;
    public boolean E8;
    public ContextThemeWrapper F;
    public r7 F0;
    public d43 F1;
    public ze8 F2;
    public boolean F3;
    public fi0 F4;
    public String F5;
    public float F6;
    public ObjectAnimator F7;
    public boolean F8;
    public x10 G;
    public a8 G0;
    public d43 G1;
    public bic G2;
    public byte G3;
    public boolean G4;
    public boolean G5;
    public float G6;
    public byte G7;
    public boolean G8;
    public ImageView H;
    public o10 H0;
    public jp6 H1;
    public boolean H2;
    public boolean H3;
    public boolean H4;
    public long H5;
    public boolean H6;
    public hba H7;
    public boolean H8;
    public Drawable I;
    public drb I0;
    public jp6 I1;
    public Runnable I2;
    public boolean I3;
    public boolean I4;
    public int I5;
    public boolean I6;
    public float I7;
    public String I8;
    public tk0 J;
    public drb J0;
    public ab8 J1;
    public boolean J2;
    public boolean J3;
    public boolean J4;
    public int J5;
    public boolean J6;
    public float J7;
    public final lm J8;
    public boolean K;
    public lh2 K0;
    public AnimatorSet K1;
    public float K2;
    public boolean K3;
    public boolean K4;
    public int K5;
    public boolean K6;
    public final yb8 K7;
    public lm[] K8;
    public boolean L;
    public final HashMap L0;
    public sy5 L1;
    public float L2;
    public boolean L3;
    public final Matrix L4;
    public boolean L5;
    public byte L6;
    private Path L7;
    public RectF L8;
    public AnimatorSet M;
    public final BackgroundDrawable M0;
    public he8 M1;
    public float M2;
    public boolean M3;
    public final Paint M4;
    public boolean M5;
    public byte M6;
    public Paint M7;
    public RectF M8;
    public df8 N;
    public final Paint N0;
    public boolean N1;
    public float N2;
    public float N3;
    public Bitmap N4;
    public boolean N5;
    public boolean N6;
    public Paint N7;
    public Matrix N8;
    public cf8 O;
    public CheckBox O0;
    public ge8 O1;
    public float O2;
    public long O3;
    public int O4;
    public final boolean[] O5;
    public boolean O6;
    public LinearGradient O7;
    public float[] O8;
    public boolean P;
    public CounterView P0;
    public boolean P1;
    public float P2;
    public boolean P3;
    public int P4;
    public boolean P5;
    public boolean P6;
    public LinearGradient P7;
    public RenderNode P8;
    public boolean Q;
    public jo0 Q0;
    public hd Q1;
    public boolean Q2;
    public boolean Q3;
    public boolean Q4;
    public boolean Q5;
    public boolean Q6;
    public Matrix Q7;
    public RenderNode Q8;
    public jd8 R;
    public FrameLayout R0;
    public we8 R1;
    public int R2;
    public boolean R3;
    public boolean R4;
    public boolean R5;
    public boolean R6;
    public Matrix R7;
    public final hhb R8;
    public boolean S;
    public FrameLayout S0;
    public FrameLayout S1;
    public bic S2;
    public long S3;
    public y57 S4;
    public boolean S5;
    public byte S6;
    public final int[] S7;
    public final ej6 S8;
    public Paint T;
    public mi3 T0;
    public TextView T1;
    public SurfaceTexture T2;
    public View T3;
    public VideoAds T4;
    public boolean T5;
    public VelocityTracker T6;
    public gf8 T7;
    public boolean T8;
    public int U;
    public k95 U0;
    public ie8 U1;
    public boolean U2;
    public ed8 U3;
    public ArrayList U4;
    public boolean U5;
    public Scroller U6;
    public wa2 U7;
    public og8 U8;
    public int V;
    public wa2 V0;
    public od8 V1;
    public boolean V2;
    public int V3;
    public Uri V4;
    public float V5;
    public final ArrayList V6;
    public RadialProgressView V7;
    public float V8;
    public int W;
    public TextView W0;
    public pd8 W1;
    public boolean W2;
    public lv3 W3;
    public final xe8 W4;
    public float W5;
    public final SparseArray[] W6;
    public FrameLayout W7;
    public boolean W8;
    public float X;
    public final kd8[] X0;
    public float X1;
    public boolean X2;
    public int X3;
    public TLRPC.BotInlineResult X4;
    public float X5;
    public final ArrayList X6;
    public ld8 X7;
    public boolean X8;
    public vc8 Y;
    public gi1 Y0;
    public f36 Y1;
    public boolean Y2;
    public byte Y3;
    public io5 Y4;
    public float Y5;
    public final SparseArray[] Y6;
    public TextView Y7;
    public final RectF Y8;
    public ll0 Z;
    public ImageView Z0;
    public FrameLayout Z1;
    public boolean Z2;
    public boolean Z3;
    public io5 Z4;
    public float Z5;
    public final ArrayList Z6;
    public AnimatorSet Z7;
    public boolean Z8;
    public final fm0 a = new fm0(0, this, t43.h, 380, false);
    public za9 a0;
    public ImageView a1;
    public FrameLayout a2;
    public float a3;
    public final vb2 a4;
    public z0a a5;
    public float a6;
    public final ArrayList a7;
    public long a8;
    public boolean a9;
    public final boolean b;
    public za9 b0;
    public ImageView b1;
    public s12 b2;
    public String b3;
    public final VideoFramesRewinder b4;
    public final String[] b5;
    public float b6;
    public final ArrayList b7;
    public long b8;
    public final yb8 b9;
    public int c;
    public tl0 c0;
    public ImageView c1;
    public g36 c2;
    public String c3;
    public final yd8 c4;
    public ff8 c5;
    public float c6;
    public final ArrayList c7;
    public long c8;
    public final gd8 c9;
    public ef8 d;
    public xl0 d0;
    public ImageView d1;
    public int d2;
    public long d3;
    public final v10 d4;
    public String d5;
    public float d6;
    public final ArrayList d7;
    public volatile int d8;
    public boolean e;
    public WindowManager.LayoutParams e0;
    public el7 e1;
    public boolean e2;
    public float e3;
    public String e4;
    public long e5;
    public float e6;
    public final ArrayList e7;
    public volatile int e8;
    public boolean f;
    public af8 f0;
    public c7 f1;
    public boolean f2;
    public boolean f3;
    public boolean f4;
    public String f5;
    public float f6;
    public final ArrayList f7;
    public int f8;
    public ne8 g0;
    public wa6 g1;
    public boolean g2;
    public long g3;
    public boolean g4;
    public boolean g5;
    public float g6;
    public io5 g7;
    public int g8;
    public int h;
    public z h0;
    public md8 h1;
    public boolean h2;
    public boolean h3;
    public final nd8 h4;
    public TL_iv.PageBlock h5;
    public float h6;
    public a0 h7;
    public volatile int h8;
    public ClippingImageView i0;
    public ArrayList i1;
    public boolean i2;
    public kf8 i3;
    public final nd8 i4;
    public lo5 i5;
    public float i6;
    public bf8 i7;
    public volatile int i8;
    public b6 j0;
    public ArrayList j1;
    public boolean j2;
    public String j3;
    public final float[][] j4;
    public boolean j5;
    public float j6;
    public final Rect j7;
    public volatile int j8;
    public View k0;
    public zgc k1;
    public km k2;
    public ValueAnimator k3;
    public cv1 k4;
    public boolean k5;
    public float k6;
    public cic k7;
    public volatile int k8;
    public int l0;
    public jh5 l1;
    public boolean l2;
    public boolean l3;
    public org.telegram.ui.ActionBar.e l4;
    public boolean l5;
    public float l6;
    public Uri l7;
    public volatile int l8;
    public TextView m0;
    public ue5 m1;
    public boolean m2;
    public final int[] m3;
    public byte m4;
    public boolean m5;
    public long m6;
    public long m7;
    public volatile int m8;
    public boolean n;
    public TextView n0;
    public b0c n1;
    public boolean n2;
    public final int[] n3;
    public long n4;
    public String n5;
    public int n6;
    public final yb8 n7;
    public float n8;
    public TextView o0;
    public UndoView o1;
    public boolean o2;
    public qoa o3;
    public Runnable o4;
    public a6b o5;
    public AnimatorSet o6;
    public a8 o7;
    public int o8;
    public r7 p0;
    public jf8 p1;
    public wo5 p2;
    public ImageView p3;
    public ff8 p4;
    public lf8 p5;
    public AnimatorSet p6;
    public y96 p7;
    public volatile boolean p8;
    public r7 q0;
    public s20 q1;
    public boolean q2;
    public jic q3;
    public ff8 q4;
    public ArrayList q5;
    public ov4 q6;
    public final on q7;
    public volatile boolean q8;
    public boolean r;
    public a8 r0;
    public ImageReceiver r1;
    public ld7 r2;
    public sb r3;
    public boolean r4;
    public qd8 r5;
    public boolean r6;
    public g36 r7;
    public long r8;
    public boolean s;
    public v7 s0;
    public boolean s1;
    public boolean s2;
    public zd8 s3;
    public boolean s4;
    public se8 s5;
    public final DecelerateInterpolator s6;
    public w21 s7;
    public long s8;
    public a8 t0;
    public final yb8 t1;
    public final Rect t2;
    public AnimatorSet t3;
    public byte t4;
    public LinearLayout t5;
    public float t6;
    public int t7;
    public float t8;
    public a8 u0;
    public float u1;
    public boolean u2;
    public boolean u3;
    public final yb8 u4;
    public se8 u5;
    public float u6;
    public boolean u7;
    public float u8;
    public j8 v0;
    public long v1;
    public boolean v2;
    public int v3;
    public byte v4;
    public se8 v5;
    public float v6;
    public CharSequence v7;
    public long v8;
    public int w;
    public a8 w0;
    public final GradientDrawable[] w1;
    public kqb w2;
    public pg8 w3;
    public String w4;
    public se8 w5;
    public float w6;
    public boolean w7;
    public long w8;
    public AnimatorSet x;
    public mh2 x0;
    public final boolean[] x1;
    public final hd8 x2;
    public ImageView x3;
    public nz7 x4;
    public se8 x5;
    public float x6;
    public ValueAnimator x7;
    public long x8;
    public final yb8 y;
    public LinearLayout y0;
    public final float[] y1;
    public final nd8 y2;
    public final ImageView[] y3;
    public nz7 y4;
    public long y5;
    public float y6;
    public TLRPC.Document y7;
    public long y8;
    public final ArrayList z0;
    public int z1;
    public de8 z2;
    public boolean z3;
    public nz7 z4;
    public boolean z5;
    public float z6;
    public TLRPC.Document z7;
    public long z8;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
    class BackgroundDrawable extends ColorDrawable {
        public static final /* synthetic */ int g = 0;
        public final RectF a;
        public final RectF b;
        public final Paint c;
        public b48 d;
        public boolean e;

        public BackgroundDrawable() {
            super(-16777216);
            this.a = new RectF();
            this.b = new RectF();
            Paint paint = new Paint(1);
            this.c = paint;
            paint.setColor(-16777216);
        }

        public final void a() {
            PhotoViewer photoViewer = PhotoViewer.this;
            g36 g36Var = photoViewer.r7;
            if (g36Var != null) {
                g36Var.b(!this.e);
            }
            g36 g36Var2 = photoViewer.c2;
            if (g36Var2 != null) {
                g36Var2.b(!this.e);
            }
            s12 s12Var = photoViewer.b2;
            if (s12Var != null) {
                boolean z = this.e;
                s12Var.v2.m(s12Var.i4);
                if (s12Var.r4 != z) {
                    s12Var.r4 = z;
                    k12 k12Var = s12Var.v2;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = s12Var.d2;
                    if (k12Var != chatAttachAlertPhotoLayout || chatAttachAlertPhotoLayout == null || chatAttachAlertPhotoLayout.l1) {
                        return;
                    }
                    boolean z2 = !z || s12Var.s4;
                    if (!chatAttachAlertPhotoLayout.n || chatAttachAlertPhotoLayout.P0) {
                        return;
                    }
                    if (!z2) {
                        chatAttachAlertPhotoLayout.u0();
                        return;
                    }
                    x52 x52Var = chatAttachAlertPhotoLayout.Q;
                    if (x52Var != null) {
                        chatAttachAlertPhotoLayout.p0 = Boolean.valueOf(x52Var.isFrontface());
                        chatAttachAlertPhotoLayout.e0(true);
                    }
                }
            }
        }

        @Override // android.graphics.drawable.ColorDrawable, android.graphics.drawable.Drawable
        public final void draw(Canvas canvas) {
            b48 b48Var;
            ff8 ff8Var;
            Drawable[] drawableArr = PhotoViewer.d9;
            PhotoViewer photoViewer = PhotoViewer.this;
            if (photoViewer.m4 == 0 || gl.P1() || (ff8Var = photoViewer.c5) == null || ff8Var.m == null) {
                super.draw(canvas);
            } else {
                ClippingImageView clippingImageView = photoViewer.i0;
                float translationX = clippingImageView.getTranslationX();
                RectF rectF = this.b;
                rectF.left = translationX;
                rectF.top = clippingImageView.getTranslationY();
                rectF.right = (clippingImageView.getScaleX() * clippingImageView.getMeasuredWidth()) + rectF.left;
                float scaleY = (clippingImageView.getScaleY() * clippingImageView.getMeasuredHeight()) + rectF.top;
                rectF.left += clippingImageView.b;
                rectF.top += clippingImageView.d;
                rectF.right -= clippingImageView.c;
                rectF.bottom = scaleY - clippingImageView.a;
                if (!rectF.isEmpty()) {
                    rectF.inset(gl.M(1.0f), gl.M(1.0f));
                    Rect bounds = getBounds();
                    float f = bounds.right;
                    float f2 = bounds.bottom;
                    for (int i = 0; i < 4; i++) {
                        RectF rectF2 = this.a;
                        if (i == 0) {
                            rectF2.set(0.0f, rectF.top, rectF.left, rectF.bottom);
                        } else if (i == 1) {
                            rectF2.set(0.0f, 0.0f, f, rectF.top);
                        } else if (i == 2) {
                            rectF2.set(rectF.right, rectF.top, f, rectF.bottom);
                        } else if (i == 3) {
                            rectF2.set(0.0f, rectF.bottom, f, f2);
                        }
                        canvas.drawRect(rectF2, this.c);
                    }
                }
            }
            if (getAlpha() == 0 || (b48Var = this.d) == null) {
                return;
            }
            gl.d3(b48Var);
            this.d = null;
        }

        @Override // android.graphics.drawable.ColorDrawable, android.graphics.drawable.Drawable
        public void setAlpha(int i) {
            PhotoViewer photoViewer = PhotoViewer.this;
            if (photoViewer.E instanceof LaunchActivity) {
                boolean z = (photoViewer.e && i == 255) ? false : true;
                this.e = z;
                if (z) {
                    a();
                } else {
                    gl.e3(new Runnable() { // from class: org.telegram.ui.y
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i2 = PhotoViewer.BackgroundDrawable.g;
                            PhotoViewer.BackgroundDrawable.this.a();
                        }
                    }, 70L);
                }
            }
            super.setAlpha(i);
            this.c.setAlpha(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
    public static class CounterView extends View {
        public StaticLayout a;
        public final TextPaint b;
        public final Paint c;
        public int d;
        public int e;
        public final RectF f;
        public int h;
        public float n;

        public CounterView(Context context) {
            super(context);
            this.h = 0;
            TextPaint textPaint = new TextPaint(1);
            this.b = textPaint;
            textPaint.setTextSize(gl.M(15.0f));
            textPaint.setTypeface(gl.o());
            textPaint.setColor(-1);
            Paint paint = new Paint(1);
            this.c = paint;
            paint.setColor(-1);
            paint.setStrokeWidth(gl.M(2.0f));
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeJoin(Paint.Join.ROUND);
            this.f = new RectF();
            a(0);
        }

        public final void a(int i) {
            String valueOf = String.valueOf(Math.max(1, i));
            int M = gl.M(100.0f);
            Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
            TextPaint textPaint = this.b;
            this.a = new StaticLayout(valueOf, textPaint, M, alignment, 1.0f, 0.0f, false);
            this.d = (int) Math.ceil(r0.getLineWidth(0));
            this.e = this.a.getLineBottom(0);
            AnimatorSet animatorSet = new AnimatorSet();
            Paint paint = this.c;
            Property property = View.SCALE_X;
            Property property2 = View.SCALE_Y;
            if (i == 0) {
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, (Property<CounterView, Float>) property, 0.0f);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this, (Property<CounterView, Float>) property2, 0.0f);
                pn pnVar = rn.b;
                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofInt(paint, pnVar, 0), ObjectAnimator.ofInt(textPaint, pnVar, 0));
                animatorSet.setInterpolator(new DecelerateInterpolator());
            } else {
                int i2 = this.h;
                if (i2 == 0) {
                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this, (Property<CounterView, Float>) property, 0.0f, 1.0f);
                    ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this, (Property<CounterView, Float>) property2, 0.0f, 1.0f);
                    pn pnVar2 = rn.b;
                    animatorSet.playTogether(ofFloat3, ofFloat4, ObjectAnimator.ofInt(paint, pnVar2, 0, ep7.d4), ObjectAnimator.ofInt(textPaint, pnVar2, 0, ep7.d4));
                    animatorSet.setInterpolator(new DecelerateInterpolator());
                } else if (i < i2) {
                    animatorSet.playTogether(ObjectAnimator.ofFloat(this, (Property<CounterView, Float>) property, 1.1f, 1.0f), ObjectAnimator.ofFloat(this, (Property<CounterView, Float>) property2, 1.1f, 1.0f));
                    animatorSet.setInterpolator(new OvershootInterpolator());
                } else {
                    animatorSet.playTogether(ObjectAnimator.ofFloat(this, (Property<CounterView, Float>) property, 0.9f, 1.0f), ObjectAnimator.ofFloat(this, (Property<CounterView, Float>) property2, 0.9f, 1.0f));
                    animatorSet.setInterpolator(new OvershootInterpolator());
                }
            }
            animatorSet.setDuration(180L);
            animatorSet.start();
            requestLayout();
            this.h = i;
        }

        @Override // android.view.View
        public final float getRotationX() {
            return this.n;
        }

        @Override // android.view.View
        public final void onDraw(Canvas canvas) {
            int measuredHeight = getMeasuredHeight() / 2;
            Paint paint = this.c;
            paint.setAlpha(ep7.d4);
            float M = gl.M(1.0f);
            float M2 = measuredHeight - gl.M(14.0f);
            float measuredWidth = getMeasuredWidth() - gl.M(1.0f);
            float M3 = gl.M(14.0f) + measuredHeight;
            RectF rectF = this.f;
            rectF.set(M, M2, measuredWidth, M3);
            canvas.drawRoundRect(rectF, gl.M(15.0f), gl.M(15.0f), paint);
            if (this.a != null) {
                this.b.setAlpha((int) ((1.0f - this.n) * 255.0f));
                canvas.save();
                canvas.translate((getMeasuredWidth() - this.d) / 2, (this.n * gl.M(5.0f)) + gl.O(0.2f) + ((getMeasuredHeight() - this.e) / 2));
                this.a.draw(canvas);
                canvas.restore();
                paint.setAlpha((int) (this.n * 255.0f));
                int centerX = (int) rectF.centerX();
                int B = (int) uv6.B(1.0f, this.n, gl.M(5.0f), (int) rectF.centerY());
                canvas.drawLine(gl.M(5.0f) + centerX, B - gl.M(5.0f), centerX - gl.M(5.0f), gl.M(5.0f) + B, paint);
                canvas.drawLine(centerX - gl.M(5.0f), B - gl.M(5.0f), gl.M(5.0f) + centerX, gl.M(5.0f) + B, paint);
            }
        }

        @Override // android.view.View
        public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            accessibilityNodeInfo.setClassName("android.widget.Button");
            int i = this.h;
            if (i > 0) {
                accessibilityNodeInfo.setContentDescription(sc6.G(i, "PhotosSelected", new Object[0]));
            }
        }

        @Override // android.view.View
        public final void onMeasure(int i, int i2) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.max(gl.M(20.0f) + this.d, gl.M(30.0f)), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(40.0f), TLObject.FLAG_30));
        }

        @Override // android.view.View
        public void setRotationX(float f) {
            this.n = f;
            invalidate();
        }

        @Override // android.view.View
        public void setScaleX(float f) {
            super.setScaleX(f);
            invalidate();
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 24) {
            i9 = new uc8();
        } else {
            i9 = new sx1(Float.class, "progress", (byte) 2);
        }
        j9 = null;
        k9 = null;
    }

    public PhotoViewer() {
        byte b = 0;
        byte b2 = 1;
        this.b = Build.VERSION.SDK_INT >= 30;
        this.h = -1;
        this.n = true;
        this.y = new yb8(this, (byte) 20);
        this.K = true;
        this.P = true;
        this.Q = false;
        this.a0 = new za9(0, false);
        this.z0 = new ArrayList();
        this.L0 = new HashMap(3);
        this.M0 = new BackgroundDrawable();
        Paint paint = new Paint();
        this.N0 = paint;
        this.X0 = new kd8[3];
        this.t1 = new yb8(this, (byte) 21);
        this.w1 = new GradientDrawable[2];
        this.x1 = new boolean[2];
        this.y1 = new float[2];
        this.E1 = new d43();
        this.F1 = new d43();
        this.G1 = new d43();
        this.X1 = -8.0f;
        this.t2 = new Rect();
        this.x2 = new hd8(this);
        this.y2 = new nd8(this, b);
        this.l3 = true;
        this.m3 = new int[2];
        this.n3 = new int[2];
        this.y3 = new ImageView[3];
        this.A3 = new int[2];
        this.K3 = true;
        this.V3 = -1;
        this.X3 = -10;
        this.a4 = new vb2(this, b2);
        VideoFramesRewinder videoFramesRewinder = new VideoFramesRewinder();
        this.b4 = videoFramesRewinder;
        this.c4 = new yd8(this, videoFramesRewinder);
        this.d4 = new v10(this);
        this.h4 = new nd8(this, b2);
        this.i4 = new nd8(this, (byte) 2);
        this.j4 = (float[][]) Array.newInstance((Class<?>) Float.TYPE, 2, 13);
        this.u4 = new yb8(this, (byte) 22);
        this.A4 = new ImageReceiver(null);
        this.B4 = new ml(this, (byte) 6);
        this.C4 = new ImageReceiver(null);
        byte b3 = 23;
        this.D4 = new fi0(1, new yb8(this, b3));
        this.E4 = new fi0(1, new yb8(this, b3));
        this.F4 = new fi0(1, new yb8(this, b3));
        this.K4 = false;
        this.L4 = new Matrix();
        Paint paint2 = new Paint();
        this.M4 = paint2;
        this.N4 = null;
        this.W4 = new xe8();
        this.b5 = new String[3];
        this.O5 = new boolean[]{false, true};
        this.Z5 = 1.0f;
        this.a6 = 0.0f;
        this.n6 = -1;
        this.s6 = new DecelerateInterpolator(1.5f);
        this.v6 = 1.0f;
        this.w6 = 0.0f;
        this.H6 = true;
        this.P6 = true;
        this.V6 = new ArrayList();
        this.W6 = new SparseArray[]{new SparseArray(), new SparseArray()};
        this.X6 = new ArrayList();
        this.Y6 = new SparseArray[]{new SparseArray(), new SparseArray()};
        this.Z6 = new ArrayList();
        this.a7 = new ArrayList();
        this.b7 = new ArrayList();
        this.c7 = new ArrayList();
        this.d7 = new ArrayList();
        this.e7 = new ArrayList();
        this.f7 = new ArrayList();
        this.g7 = null;
        this.h7 = null;
        this.j7 = new Rect();
        this.n7 = new yb8(this, (byte) 24);
        this.q7 = new on(new int[]{ep7.r, ep7.s, ep7.W, ep7.V, ep7.g3});
        this.D7 = new float[]{1.0f};
        this.E7 = new float[]{1.0f};
        this.K7 = new yb8(this, (byte) 25);
        this.S7 = new int[2];
        this.a8 = -1L;
        this.b8 = -1L;
        this.c8 = -1L;
        this.e8 = -1;
        this.J8 = new lm(new yb8(this, b3), 180L, t43.g);
        this.R8 = new hhb();
        this.S8 = new ej6();
        this.Y8 = new RectF();
        this.b9 = new yb8(this, (byte) 26);
        this.c9 = new gd8(this);
        paint.setColor(-16777216);
        paint2.setColor(-1);
        this.B4.T(3);
    }

    public static boolean C0() {
        return j9 != null;
    }

    public static Bitmap D(Bitmap bitmap, jp6 jp6Var, int[] iArr, boolean z) {
        int i;
        int i2;
        try {
            int i3 = 0;
            int i4 = (jp6Var.k + (iArr != null ? iArr[0] : 0)) % 360;
            if (iArr != null && iArr.length > 1) {
                i3 = iArr[1];
            }
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            if (i4 == 90 || i4 == 270) {
                i = width;
                i2 = height;
            } else {
                i2 = width;
                i = height;
            }
            float f = i2;
            float f2 = i;
            Bitmap createBitmap = Bitmap.createBitmap((int) (jp6Var.e * f), (int) (jp6Var.f * f2), Bitmap.Config.ARGB_8888);
            Matrix matrix = new Matrix();
            matrix.postTranslate((-width) / 2, (-height) / 2);
            if (z && jp6Var.l) {
                if (i4 == 90 || i4 == 270) {
                    matrix.postScale(1.0f, -1.0f);
                } else {
                    matrix.postScale(-1.0f, 1.0f);
                }
            }
            if (i3 == 1) {
                matrix.postScale(-1.0f, 1.0f);
            } else if (i3 == 2) {
                matrix.postScale(1.0f, -1.0f);
            }
            matrix.postRotate(jp6Var.d + i4);
            matrix.postTranslate(jp6Var.a * f, jp6Var.b * f2);
            float f3 = jp6Var.c;
            matrix.postScale(f3, f3);
            matrix.postTranslate(r10 / 2, r11 / 2);
            new Canvas(createBitmap).drawBitmap(bitmap, matrix, new Paint(2));
            return createBitmap;
        } catch (Throwable th) {
            yc4.g(th, true);
            return null;
        }
    }

    public static boolean N0(y57 y57Var) {
        return (j9 == null || j9.B3 || !j9.e || y57Var == null || j9.S4 == null || j9.S4.e1() != y57Var.e1() || y57.B0(j9.S4.k) != y57.B0(y57Var.k)) ? false : true;
    }

    public static boolean O0(y57 y57Var) {
        return (k9 == null || y57Var == null || k9.S4 == null || k9.S4.e1() != y57Var.e1() || y57.B0(k9.S4.k) != y57.B0(y57Var.k)) ? false : true;
    }

    public static boolean P0(y57 y57Var) {
        boolean z;
        if (j9 != null && !j9.B3 && j9.e && !j9.r4 && y57Var != null) {
            y57 y57Var2 = j9.S4;
            if (y57Var2 == null && j9.d != null) {
                y57Var2 = j9.d.V();
            }
            if (y57Var2 != null && y57Var2.e1() == y57Var.e1() && y57.B0(y57Var2.k) == y57.B0(y57Var.k)) {
                z = true;
                return (!z || k9 == null) ? z : k9.e && !k9.r4 && y57Var != null && k9.S4 != null && k9.S4.e1() == y57Var.e1() && y57.B0(k9.S4.k) == y57.B0(y57Var.k);
            }
        }
        z = false;
        if (z) {
        }
    }

    public static boolean Q0(String str) {
        return (j9 == null || !j9.e || j9.r4 || str == null || !str.equals(j9.d5)) ? false : true;
    }

    public static boolean R0(TLRPC.BotInlineResult botInlineResult) {
        return (j9 == null || !j9.e || j9.r4 || botInlineResult == null || j9.X4 == null || botInlineResult.id != j9.X4.id) ? false : true;
    }

    public static boolean S0(TLRPC.FileLocation fileLocation) {
        if (j9 == null || !j9.e || j9.r4 || fileLocation == null) {
            return false;
        }
        if (j9.Y4 != null && fileLocation.local_id == j9.Y4.f.local_id && fileLocation.volume_id == j9.Y4.f.volume_id && fileLocation.dc_id == j9.Y4.a) {
            return true;
        }
        return j9.Z4 != null && fileLocation.local_id == j9.Z4.f.local_id && fileLocation.volume_id == j9.Z4.f.volume_id && fileLocation.dc_id == j9.Z4.a;
    }

    public static int T(kp6 kp6Var) {
        if (kp6Var.d()) {
            return gl.Z0(false);
        }
        return 512;
    }

    public static String W(int i, int i2) {
        char c = (char) (((i >= 100 ? 99 : i) / 10) + 48);
        if (i >= 100) {
            i = 99;
        }
        char c2 = (char) ((i % 10) + 48);
        char c3 = (char) (((i2 >= 100 ? 99 : i2) / 10) + 48);
        if (i2 >= 100) {
            i2 = 99;
        }
        return new String(new char[]{c, c2, ':', c3, (char) ((i2 % 10) + 48)});
    }

    public static String X(int i, int i2, int i3) {
        char c = (char) (((i >= 100 ? 99 : i) / 10) + 48);
        if (i >= 100) {
            i = 99;
        }
        char c2 = (char) ((i % 10) + 48);
        char c3 = (char) (((i2 >= 100 ? 99 : i2) / 10) + 48);
        if (i2 >= 100) {
            i2 = 99;
        }
        char c4 = (char) ((i2 % 10) + 48);
        char c5 = (char) (((i3 >= 100 ? 99 : i3) / 10) + 48);
        if (i3 >= 100) {
            i3 = 99;
        }
        return new String(new char[]{c, c2, ':', c3, c4, ':', c5, (char) ((i3 % 10) + 48)});
    }

    public static boolean a() {
        return Build.VERSION.SDK_INT >= 31 && kha.X && kha.o() >= 2 && !gl.m0;
    }

    public static boolean a2(y57 y57Var) {
        if (y57Var == null || !y57.K4(y57Var.k)) {
            return false;
        }
        if (!y57Var.z0 && !y57Var.y0 && !y57Var.D2(true) && (!y57Var.B() || !kha.x0)) {
            return false;
        }
        boolean z = kha.a;
        return l96.e(1024);
    }

    public static String n0(io5 io5Var) {
        if (io5Var == null || io5Var.p != 2) {
            return null;
        }
        return "mp4";
    }

    public static PhotoViewer q0() {
        PhotoViewer photoViewer;
        PhotoViewer photoViewer2 = j9;
        if (photoViewer2 != null) {
            return photoViewer2;
        }
        synchronized (PhotoViewer.class) {
            photoViewer = j9;
            if (photoViewer == null) {
                photoViewer = new PhotoViewer();
                j9 = photoViewer;
            }
        }
        return photoViewer;
    }

    public static CharSequence s1(y57 y57Var) {
        if (y57Var.k == null) {
            return "";
        }
        Spannable A5 = y57.A5(yv3.m(new SpannableStringBuilder(y57Var.k.translatedText.text), pqb.o2.getFontMetricsInt(), false, null, 0), y57Var.k.translatedText.entities, pqb.o2.getFontMetricsInt(), false);
        if (y57.M(A5)) {
            try {
                gl.c(A5, 5, false, true);
            } catch (Exception e) {
                yc4.g(e, true);
            }
        }
        y57.h(y57Var.O3(), A5, true, 0, 0, true);
        y57.b(A5, y57Var.k.translatedText.entities, y57Var.O3(), true, true, true, 0);
        if (y57.K4(y57Var.k)) {
            y57.h(y57Var.O3(), A5, true, 3, (int) y57Var.L0(), false);
        } else if (y57Var.I3() || y57.Q4(y57Var.k)) {
            y57.h(y57Var.O3(), A5, true, 4, (int) y57Var.L0(), false);
        }
        return A5;
    }

    public static String x0() {
        return new File(tc4.A(4), kha.p() + "_temp.jpg").getAbsolutePath();
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x07f9  */
    /* JADX WARN: Removed duplicated region for block: B:163:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x01d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A(boolean z, boolean z2) {
        float f;
        float f2;
        float f3;
        float f4;
        ef8 ef8Var;
        ef8 ef8Var2;
        byte b;
        ff8 M;
        int i;
        int i2;
        byte b2;
        float f5;
        ne8 ne8Var;
        cv1 cv1Var;
        hba hbaVar;
        VelocityTracker velocityTracker;
        boolean z3;
        float[][] fArr;
        int i3;
        RectF rectF;
        float min;
        boolean z4;
        byte b3;
        org.telegram.ui.ActionBar.e eVar;
        TLRPC.Document R;
        TLRPC.Document document;
        boolean z5;
        ImageReceiver imageReceiver;
        Bitmap m;
        int i4;
        byte b4;
        a6b a6bVar = this.o5;
        byte b5 = 1;
        if (a6bVar != null) {
            a6bVar.W = false;
            se8 se8Var = this.s5;
            if (se8Var.o0 == 2) {
                se8Var.setCutOutState(true);
                g2(false, true);
                this.o5.g();
                this.f0.invalidate();
            }
        }
        if (!z2 && (b4 = this.t4) != 0) {
            if (b4 == 3 && this.M1 != null) {
                z();
                return;
            }
            if (b4 == 1) {
                this.E1.b(this.J2, this.K2, this.L2, this.P2, this.R2, this.O2, 1.0f, 1.0f, this.M2, this.N2, 0.0f, 0.0f, this.Q2);
            }
            if (this.t4 == 4) {
                e();
            }
            o2(0);
            return;
        }
        gf8 gf8Var = this.T7;
        if (gf8Var != null && gf8Var.getTag() != null) {
            ((TextView) this.U7.d).callOnClick();
            return;
        }
        this.f = false;
        this.m2 = false;
        try {
            hd hdVar = this.Q1;
            if (hdVar != null) {
                hdVar.dismiss();
                this.Q1 = null;
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
        if (this.f0 != null) {
            gl.r(this.u4);
            H2(true);
        }
        byte b6 = this.t4;
        byte b7 = 10;
        if (b6 != 0) {
            if (b6 == 2) {
                this.J1.b();
                this.f0.removeView(this.J1);
                this.J1 = null;
            } else if (b6 == 1) {
                this.V0.setVisibility(8);
                this.D1.setVisibility(8);
            } else if (b6 == 3) {
                this.M1.C0();
                this.f0.removeView(this.M1.getView());
                this.M1 = null;
                this.h7 = null;
            } else if (b6 == 4) {
                this.P1 = true;
                af8 af8Var = this.f0;
                if (af8Var != null) {
                    af8Var.invalidate();
                    this.f0.post(new b48(this, this.O1, b7));
                } else {
                    ge8 ge8Var = this.O1;
                    ge8Var.e.h();
                    ge8Var.c.postRunnable(new uh6(b5));
                }
                this.O1 = null;
            }
            this.t4 = (byte) 0;
            c0().M.b(false);
            sy5 sy5Var = this.L1;
            if (sy5Var != null) {
                sy5Var.b(this.t4 != 3);
            }
        }
        View view = this.k0;
        if (view != null) {
            view.setVisibility(0);
        }
        z zVar = this.h0;
        if (zVar != null) {
            zVar.setClipChildren(false);
        }
        if (this.E == null) {
            return;
        }
        if ((!this.J3 && !this.e) || p() || this.d == null) {
            return;
        }
        Activity activity = this.E;
        if (activity != null && this.Y3 != 0) {
            activity.setRequestedOrientation(this.X3);
            this.Y3 = (byte) 0;
            this.Z3 = false;
        }
        if (!this.v2) {
            ArrayList arrayList = this.f7;
            if (!arrayList.isEmpty() && (i4 = this.O4) >= 0 && i4 < arrayList.size()) {
                Object obj = arrayList.get(this.O4);
                if (obj instanceof kp6) {
                    kp6 kp6Var = (kp6) obj;
                    kp6Var.s = k0();
                    if (this.d2 == 11) {
                        kp6Var.e();
                    }
                }
            }
        }
        org.telegram.ui.ActionBar.e eVar2 = this.l4;
        if (eVar2 == null || eVar2.getFragmentView() == null) {
            f = 1.0f;
            f2 = 1.0f;
            f3 = 1.0f;
        } else {
            View fragmentView = this.l4.getFragmentView();
            f = fragmentView.getScaleX();
            f2 = fragmentView.getScaleY();
            fragmentView.setScaleX(1.0f);
            fragmentView.setScaleY(1.0f);
            s12 s12Var = this.b2;
            if (s12Var != null) {
                ex0 ex0Var = s12Var.c;
                f3 = ex0Var.getScaleX();
                f4 = ex0Var.getScaleY();
                ex0Var.setScaleX(1.0f);
                ex0Var.setScaleY(1.0f);
                ef8Var = this.d;
                if (ef8Var != null) {
                    ef8Var.Z(this.O4);
                }
                boolean[] zArr = {true};
                ef8Var2 = this.d;
                if (ef8Var2 != null) {
                    M = null;
                    b = 11;
                } else {
                    y57 y57Var = this.S4;
                    b = 11;
                    io5 io5Var = this.Y4;
                    M = ef8Var2.M(y57Var, io5Var == null ? null : io5Var.f, this.O4, true, true);
                }
                if (this.G2 != null || M == null) {
                    i = 2;
                    i2 = 4;
                    b2 = 10;
                } else {
                    b2 = 10;
                    km m2 = M.a.m();
                    if (m2 != null) {
                        f5 = f;
                        long j = (long) (m2.h0 * 1000.0f);
                        long S = this.G2.S();
                        if (j <= 0) {
                            j = 0;
                        }
                        long j2 = S + j;
                        if (this.G2.R() == null) {
                            y57 y57Var2 = this.S4;
                            if (y57Var2 == null) {
                                i2 = 4;
                                document = null;
                                if (this.H3 || (m = m2.m()) == null) {
                                    i = 2;
                                } else {
                                    i = 2;
                                    if (!this.E2) {
                                        try {
                                            Bitmap bitmap = this.C2.getBitmap(m.getWidth(), m.getHeight());
                                            new Canvas(m).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                                            bitmap.recycle();
                                            z5 = true;
                                        } catch (Throwable th) {
                                            z5 = true;
                                            yc4.g(th, true);
                                        }
                                        if (document != null) {
                                            yc4.b("seeking from photo viewer to animation object");
                                            m2.y(j2, tc4.H(this.U).U(document, z5) ^ z5, z5);
                                        }
                                        imageReceiver = M.a;
                                        if (imageReceiver != null) {
                                            imageReceiver.u0 = z5;
                                            imageReceiver.w0(false);
                                        }
                                        ne8Var = this.g0;
                                        if (ne8Var != null) {
                                            nv3 nv3Var = ne8Var.f;
                                            nv3Var.stopLoading();
                                            nv3Var.loadUrl("about:blank");
                                            nv3Var.destroy();
                                            ne8Var.I = 0;
                                            ne8Var.J = 0;
                                            gl.r(ne8Var.M);
                                            this.f0.removeView(this.g0);
                                            this.g0 = null;
                                        }
                                        cv1Var = this.k4;
                                        if (cv1Var != null && cv1Var.getFragmentView() != null) {
                                            this.k4.getFragmentView().invalidate();
                                        }
                                        this.k4 = null;
                                        hbaVar = this.H7;
                                        if (hbaVar != null) {
                                            hbaVar.a();
                                            this.H7 = null;
                                        }
                                        ConnectionsManager.getInstance(this.U).cancelRequestsForGuid(this.c);
                                        this.K = false;
                                        velocityTracker = this.T6;
                                        if (velocityTracker != null) {
                                            velocityTracker.recycle();
                                            this.T6 = null;
                                        }
                                        if (this.J3) {
                                            this.J3 = false;
                                            this.m4 = (byte) 0;
                                            c1(M);
                                            this.f0.setScaleX(1.0f);
                                            this.f0.setScaleY(1.0f);
                                            if (!this.v2) {
                                                w1(true);
                                            }
                                        } else {
                                            BackgroundDrawable backgroundDrawable = this.M0;
                                            if (z) {
                                                ClippingImageView[] b0 = b0(M);
                                                int i5 = 0;
                                                while (true) {
                                                    int length = b0.length;
                                                    fArr = this.j4;
                                                    if (i5 >= length) {
                                                        break;
                                                    }
                                                    ClippingImageView clippingImageView = b0[i5];
                                                    boolean z6 = M == null ? false : M.r;
                                                    clippingImageView.O = fArr;
                                                    clippingImageView.L = false;
                                                    clippingImageView.N = z6;
                                                    clippingImageView.setVisibility(0);
                                                    i5++;
                                                }
                                                byte b8 = 5;
                                                AnimatorSet animatorSet = new AnimatorSet();
                                                ViewGroup.LayoutParams layoutParams = this.i0.getLayoutParams();
                                                if (M != null) {
                                                    rectF = M.a.Q0;
                                                    layoutParams.width = (int) rectF.width();
                                                    layoutParams.height = (int) rectF.height();
                                                    ImageReceiver imageReceiver2 = M.a;
                                                    int i6 = imageReceiver2.V;
                                                    km m3 = imageReceiver2.m();
                                                    int i7 = m3 != null ? m3.d[i] : 0;
                                                    if (i7 != 0) {
                                                        i6 = i7;
                                                    }
                                                    for (ClippingImageView clippingImageView2 : b0) {
                                                        int i8 = M.a.W;
                                                        clippingImageView2.e = i6;
                                                        clippingImageView2.f = i8;
                                                        clippingImageView2.setImageBitmap(M.e);
                                                    }
                                                    i3 = 6;
                                                } else {
                                                    i3 = 6;
                                                    ImageReceiver imageReceiver3 = this.B4;
                                                    layoutParams.width = (int) imageReceiver3.N0;
                                                    layoutParams.height = (int) imageReceiver3.O0;
                                                    for (ClippingImageView clippingImageView3 : b0) {
                                                        ImageReceiver imageReceiver4 = this.B4;
                                                        int i10 = imageReceiver4.V;
                                                        int i11 = imageReceiver4.W;
                                                        clippingImageView3.e = i10;
                                                        clippingImageView3.f = i11;
                                                        clippingImageView3.setImageBitmap(imageReceiver4.p());
                                                    }
                                                    rectF = null;
                                                }
                                                if (layoutParams.width <= 0) {
                                                    layoutParams.width = 100;
                                                }
                                                if (layoutParams.height <= 0) {
                                                    layoutParams.height = 100;
                                                }
                                                if (this.d2 == 1) {
                                                    float min2 = Math.min(this.D1.getMeasuredWidth(), (this.D1.getMeasuredHeight() - gl.M(64.0f)) - (!this.s ? gl.m : 0)) - (gl.M(16.0f) << 1);
                                                    min = Math.max(min2 / layoutParams.width, min2 / layoutParams.height);
                                                } else {
                                                    min = Math.min(this.h0.getMeasuredWidth() / layoutParams.width, (gl.q.y + (!this.s ? gl.m : 0)) / layoutParams.height);
                                                }
                                                float f6 = layoutParams.width;
                                                float f7 = this.Z5;
                                                float f8 = layoutParams.height * f7 * min;
                                                float measuredWidth = (this.h0.getMeasuredWidth() - ((f6 * f7) * min)) / 2.0f;
                                                float f10 = min;
                                                float measuredHeight = this.d2 == 1 ? ((this.D1.getMeasuredHeight() - (!this.s ? gl.m : 0)) - f8) / 2.0f : ((gl.q.y + (!this.s ? gl.m : 0)) - f8) / 2.0f;
                                                int i12 = 0;
                                                while (i12 < b0.length) {
                                                    b0[i12].setLayoutParams(layoutParams);
                                                    b0[i12].setTranslationX(this.W5 + measuredWidth);
                                                    b0[i12].setTranslationY(this.X5 + measuredHeight);
                                                    b0[i12].setScaleX(this.Z5 * f10);
                                                    b0[i12].setScaleY(this.Z5 * f10);
                                                    i12++;
                                                    fArr = fArr;
                                                }
                                                float[][] fArr2 = fArr;
                                                if (M != null) {
                                                    int abs = (int) Math.abs(rectF.left - M.a.L0);
                                                    int abs2 = (int) Math.abs(rectF.top - M.a.M0);
                                                    if (M.a.S0) {
                                                        abs = 0;
                                                    }
                                                    int[] iArr = new int[i];
                                                    M.d.getLocationInWindow(iArr);
                                                    int i13 = iArr[1];
                                                    float f11 = M.c;
                                                    float f12 = rectF.top;
                                                    float f13 = f11 + f12;
                                                    int i14 = (int) ((i13 - f13) + M.j);
                                                    if (i14 < 0) {
                                                        i14 = 0;
                                                    }
                                                    int height = (int) ((((rectF.bottom - f12) + f13) - (M.d.getHeight() + i13)) + M.i);
                                                    if (height < 0) {
                                                        height = 0;
                                                    }
                                                    int max = Math.max(i14, abs2);
                                                    int max2 = Math.max(height, abs2);
                                                    fArr2[0][0] = this.i0.getScaleX();
                                                    fArr2[0][1] = this.i0.getScaleY();
                                                    fArr2[0][2] = this.i0.getTranslationX();
                                                    fArr2[0][3] = this.i0.getTranslationY();
                                                    float[] fArr3 = fArr2[0];
                                                    fArr3[i2] = 0.0f;
                                                    fArr3[5] = 0.0f;
                                                    fArr3[i3] = 0.0f;
                                                    fArr3[7] = 0.0f;
                                                    fArr3[8] = 0.0f;
                                                    fArr3[9] = 0.0f;
                                                    fArr3[b2] = 0.0f;
                                                    fArr3[b] = 0.0f;
                                                    fArr3[12] = 0.0f;
                                                    float[] fArr4 = fArr2[1];
                                                    float f14 = M.k;
                                                    fArr4[0] = f14;
                                                    fArr4[1] = f14;
                                                    fArr4[2] = (rectF.left * f14) + M.b;
                                                    fArr4[3] = (rectF.top * f14) + M.c;
                                                    float f15 = abs;
                                                    fArr4[i2] = f15 * f14;
                                                    fArr4[5] = max * f14;
                                                    fArr4[i3] = max2 * f14;
                                                    int i15 = 0;
                                                    for (int i16 = i2; i15 < i16; i16 = 4) {
                                                        fArr2[1][i15 + 7] = M.h != null ? r10[i15] : 0.0f;
                                                        i15++;
                                                    }
                                                    float[] fArr5 = fArr2[1];
                                                    float f16 = M.k;
                                                    fArr5[b] = abs2 * f16;
                                                    fArr5[12] = f15 * f16;
                                                    ArrayList arrayList2 = new ArrayList((this.d2 == 1 ? 3 : 2) + b0.length + (b0.length > 1 ? 1 : 0));
                                                    int i17 = 0;
                                                    while (i17 < b0.length) {
                                                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(b0[i17], rn.f, 0.0f, 1.0f);
                                                        if (i17 == 0) {
                                                            b3 = b2;
                                                            ofFloat.addUpdateListener(new wb8(this, b3));
                                                        } else {
                                                            b3 = b2;
                                                        }
                                                        arrayList2.add(ofFloat);
                                                        i17++;
                                                        b2 = b3;
                                                    }
                                                    if (b0.length > 1) {
                                                        arrayList2.add(ObjectAnimator.ofFloat(this.i0, (Property<ClippingImageView, Float>) View.ALPHA, 0.0f));
                                                        b0[1].setAdditionalTranslationX(-this.t2.left);
                                                    }
                                                    arrayList2.add(ObjectAnimator.ofInt(backgroundDrawable, rn.d, 0));
                                                    af8 af8Var2 = this.f0;
                                                    Property property = View.ALPHA;
                                                    arrayList2.add(ObjectAnimator.ofFloat(af8Var2, (Property<af8, Float>) property, 0.0f));
                                                    arrayList2.add(ObjectAnimator.ofFloat(this.k0, (Property<View, Float>) property, 0.0f));
                                                    if (this.d2 == 1) {
                                                        arrayList2.add(ObjectAnimator.ofFloat(this.D1, (Property<ia8, Float>) property, 0.0f));
                                                    }
                                                    animatorSet.playTogether(arrayList2);
                                                } else {
                                                    int i18 = gl.q.y + (!this.s ? gl.m : 0);
                                                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                                                    ofFloat2.addUpdateListener(new wb8(this, b));
                                                    ObjectAnimator ofInt = ObjectAnimator.ofInt(backgroundDrawable, rn.d, 0);
                                                    ClippingImageView clippingImageView4 = this.i0;
                                                    Property property2 = View.ALPHA;
                                                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(clippingImageView4, (Property<ClippingImageView, Float>) property2, 0.0f);
                                                    ClippingImageView clippingImageView5 = this.i0;
                                                    Property property3 = View.TRANSLATION_Y;
                                                    if (this.X5 < 0.0f) {
                                                        i18 = -i18;
                                                    }
                                                    ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(clippingImageView5, (Property<ClippingImageView, Float>) property3, i18);
                                                    ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(this.f0, (Property<af8, Float>) property2, 0.0f);
                                                    ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(this.k0, (Property<View, Float>) property2, 0.0f);
                                                    Animator[] animatorArr = new Animator[i3];
                                                    animatorArr[0] = ofFloat2;
                                                    animatorArr[1] = ofInt;
                                                    animatorArr[2] = ofFloat3;
                                                    animatorArr[3] = ofFloat4;
                                                    animatorArr[4] = ofFloat5;
                                                    animatorArr[5] = ofFloat6;
                                                    animatorSet.playTogether(animatorArr);
                                                }
                                                ef8 ef8Var3 = this.d;
                                                if (ef8Var3 != null) {
                                                    ef8Var3.r();
                                                }
                                                this.o4 = new bc8(this, M, (byte) 1);
                                                animatorSet.setDuration(200L);
                                                animatorSet.addListener(new wd8(this, b8));
                                                if (zArr[0]) {
                                                    if (M == null || M.s) {
                                                        z4 = true;
                                                    } else {
                                                        z4 = true;
                                                        M.a.v0(false, true);
                                                    }
                                                    if (!this.v2) {
                                                        w1(z4);
                                                    }
                                                    this.m4 = (byte) 3;
                                                    this.f0.invalidate();
                                                    this.n4 = System.currentTimeMillis();
                                                    this.f0.setLayerType(2, null);
                                                    animatorSet.start();
                                                }
                                            } else {
                                                AnimatorSet animatorSet2 = new AnimatorSet();
                                                float[] fArr6 = new float[i];
                                                // fill-array-data instruction
                                                fArr6[0] = 0.0f;
                                                fArr6[1] = 1.0f;
                                                ValueAnimator ofFloat7 = ValueAnimator.ofFloat(fArr6);
                                                ofFloat7.addUpdateListener(new wb8(this, (byte) 12));
                                                ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(this.f0, (Property<af8, Float>) View.SCALE_X, 0.9f);
                                                ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(this.f0, (Property<af8, Float>) View.SCALE_Y, 0.9f);
                                                ObjectAnimator ofInt2 = ObjectAnimator.ofInt(backgroundDrawable, rn.d, 0);
                                                af8 af8Var3 = this.f0;
                                                Property property4 = View.ALPHA;
                                                byte b9 = 2;
                                                animatorSet2.playTogether(ofFloat7, ofFloat8, ofFloat9, ofInt2, ObjectAnimator.ofFloat(af8Var3, (Property<af8, Float>) property4, 0.0f), ObjectAnimator.ofFloat(this.k0, (Property<View, Float>) property4, 0.0f));
                                                ef8 ef8Var4 = this.d;
                                                if (ef8Var4 != null) {
                                                    ef8Var4.r();
                                                }
                                                this.o4 = new bc8(this, M, b9);
                                                animatorSet2.setDuration(200L);
                                                animatorSet2.addListener(new wd8(this, (byte) 6));
                                                if (zArr[0]) {
                                                    if (this.v2) {
                                                        z3 = true;
                                                    } else {
                                                        z3 = true;
                                                        w1(true);
                                                    }
                                                    this.m4 = (byte) 2;
                                                    this.n4 = System.currentTimeMillis();
                                                    this.f0.setLayerType(2, null);
                                                    animatorSet2.start();
                                                    if (M != null) {
                                                        M.a.v0(z3, z3);
                                                    }
                                                }
                                            }
                                            km kmVar = this.k2;
                                            if (kmVar != null) {
                                                kmVar.w(this.f0);
                                                this.k2 = null;
                                                this.B4.g0(null);
                                                this.E4.a();
                                            }
                                            ef8 ef8Var5 = this.d;
                                            if (ef8Var5 != null && !ef8Var5.T()) {
                                                this.d.t();
                                            }
                                        }
                                        eVar = this.l4;
                                        if (eVar == null || eVar.getFragmentView() == null) {
                                            return;
                                        }
                                        View fragmentView2 = this.l4.getFragmentView();
                                        fragmentView2.setScaleX(f5);
                                        fragmentView2.setScaleY(f2);
                                        s12 s12Var2 = this.b2;
                                        if (s12Var2 != null) {
                                            ex0 ex0Var2 = s12Var2.c;
                                            ex0Var2.setScaleX(f3);
                                            ex0Var2.setScaleY(f4);
                                            return;
                                        }
                                        return;
                                    }
                                    gl.z0(this.D2, m);
                                }
                                z5 = true;
                                if (document != null) {
                                }
                                imageReceiver = M.a;
                                if (imageReceiver != null) {
                                }
                                ne8Var = this.g0;
                                if (ne8Var != null) {
                                }
                                cv1Var = this.k4;
                                if (cv1Var != null) {
                                    this.k4.getFragmentView().invalidate();
                                }
                                this.k4 = null;
                                hbaVar = this.H7;
                                if (hbaVar != null) {
                                }
                                ConnectionsManager.getInstance(this.U).cancelRequestsForGuid(this.c);
                                this.K = false;
                                velocityTracker = this.T6;
                                if (velocityTracker != null) {
                                }
                                if (this.J3) {
                                }
                                eVar = this.l4;
                                if (eVar == null) {
                                    return;
                                } else {
                                    return;
                                }
                            }
                            R = y57Var2.F0();
                        } else {
                            R = this.G2.R();
                        }
                        i2 = 4;
                        document = R;
                        if (this.H3) {
                        }
                        i = 2;
                        z5 = true;
                        if (document != null) {
                        }
                        imageReceiver = M.a;
                        if (imageReceiver != null) {
                        }
                        ne8Var = this.g0;
                        if (ne8Var != null) {
                        }
                        cv1Var = this.k4;
                        if (cv1Var != null) {
                        }
                        this.k4 = null;
                        hbaVar = this.H7;
                        if (hbaVar != null) {
                        }
                        ConnectionsManager.getInstance(this.U).cancelRequestsForGuid(this.c);
                        this.K = false;
                        velocityTracker = this.T6;
                        if (velocityTracker != null) {
                        }
                        if (this.J3) {
                        }
                        eVar = this.l4;
                        if (eVar == null) {
                        }
                    } else {
                        i = 2;
                        i2 = 4;
                    }
                }
                f5 = f;
                ne8Var = this.g0;
                if (ne8Var != null) {
                }
                cv1Var = this.k4;
                if (cv1Var != null) {
                }
                this.k4 = null;
                hbaVar = this.H7;
                if (hbaVar != null) {
                }
                ConnectionsManager.getInstance(this.U).cancelRequestsForGuid(this.c);
                this.K = false;
                velocityTracker = this.T6;
                if (velocityTracker != null) {
                }
                if (this.J3) {
                }
                eVar = this.l4;
                if (eVar == null) {
                }
            } else {
                f3 = 1.0f;
            }
        }
        f4 = f3;
        ef8Var = this.d;
        if (ef8Var != null) {
        }
        boolean[] zArr2 = {true};
        ef8Var2 = this.d;
        if (ef8Var2 != null) {
        }
        if (this.G2 != null) {
        }
        i = 2;
        i2 = 4;
        b2 = 10;
        f5 = f;
        ne8Var = this.g0;
        if (ne8Var != null) {
        }
        cv1Var = this.k4;
        if (cv1Var != null) {
        }
        this.k4 = null;
        hbaVar = this.H7;
        if (hbaVar != null) {
        }
        ConnectionsManager.getInstance(this.U).cancelRequestsForGuid(this.c);
        this.K = false;
        velocityTracker = this.T6;
        if (velocityTracker != null) {
        }
        if (this.J3) {
        }
        eVar = this.l4;
        if (eVar == null) {
        }
    }

    public final int A0() {
        int measuredHeight;
        int f0 = f0();
        af8 af8Var = this.f0;
        return (af8Var == null || (measuredHeight = af8Var.getMeasuredHeight()) <= 0) ? f0 : Math.min(f0, measuredHeight);
    }

    public final void A1() {
        if (J0()) {
            return;
        }
        y57 y57Var = this.S4;
        if (y57Var == null || !y57Var.q4()) {
            nd8 nd8Var = this.y2;
            gl.r(nd8Var);
            gl.e3(nd8Var, 3000L);
        }
    }

    public final void A2(boolean z, boolean z2) {
        if (z != this.L) {
            if (z) {
                this.p1.setVisibility(0);
            }
            this.L = z;
            this.p1.setEnabled(z);
            if (!z2) {
                this.p1.setAlpha(z ? 1.0f : 0.0f);
                this.p1.setTranslationY(z ? 0.0f : -gl.M(10.0f));
                this.P0.setRotationX(z ? 1.0f : 0.0f);
                if (z) {
                    return;
                }
                this.p1.setVisibility(8);
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(this.p1, (Property<jf8, Float>) View.ALPHA, z ? 1.0f : 0.0f));
            arrayList.add(ObjectAnimator.ofFloat(this.p1, (Property<jf8, Float>) View.TRANSLATION_Y, z ? 0.0f : -gl.M(10.0f)));
            arrayList.add(ObjectAnimator.ofFloat(this.P0, (Property<CounterView, Float>) View.ROTATION_X, z ? 1.0f : 0.0f));
            AnimatorSet animatorSet = new AnimatorSet();
            this.C1 = animatorSet;
            animatorSet.playTogether(arrayList);
            if (!z) {
                this.C1.addListener(new wd8(this, (byte) 4));
            }
            this.C1.setDuration(200L);
            this.C1.start();
        }
    }

    public final void B() {
        boolean z = this.E2;
        og8 og8Var = this.U8;
        if (!z) {
            og8Var.a(new ec8(this, (byte) 3));
        } else {
            og8Var.a(new bm0((byte) 21));
            gl.d3(new yb8(this, (byte) 14));
        }
    }

    public final boolean B0() {
        return a0(true) != 0;
    }

    public final void B1(long j) {
        j49 y;
        xe8 xe8Var = this.W4;
        ArrayList arrayList = xe8Var.e;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                dhc dhcVar = (dhc) xe8Var.e.get(i);
                if (dhcVar.a == 0 && (dhcVar.b & 1) != 0) {
                    View view = dhcVar.I;
                    if ((view instanceof de0) && (y = ((de0) view).getImageReceiver().y()) != null) {
                        long j2 = this.r8;
                        y.P(j - (j2 > 0 ? j2 / 1000 : 0L));
                    }
                }
            }
        }
    }

    public final void B2() {
        boolean z;
        bic bicVar;
        bic bicVar2;
        if (this.G2 == null) {
            ne8 ne8Var = this.g0;
            if (ne8Var == null || !ne8Var.y) {
                return;
            } else {
                z = ne8Var.H;
            }
        } else {
            z = this.P3;
        }
        m();
        gl.r(this.y2);
        if (z) {
            p1();
        } else {
            if (!this.s1) {
                if (Math.abs(this.q3.c() - this.X7.getRightProgress()) < 0.01f || ((bicVar = this.G2) != null && bicVar.S() == this.G2.U())) {
                    D1(0.0f);
                }
                A1();
            } else if (Math.abs(this.X7.getProgress() - this.X7.getRightProgress()) < 0.01f || ((bicVar2 = this.G2) != null && bicVar2.S() == this.G2.U())) {
                D1(this.X7.getLeftProgress());
            }
            r1();
        }
        this.f0.invalidate();
    }

    public final void C() {
        if (this.D1 != null) {
            return;
        }
        ia8 ia8Var = new ia8(this.F, this.w2);
        this.D1 = ia8Var;
        ia8Var.setVisibility(8);
        this.D1.a();
        this.f0.addView(this.D1, this.f0.indexOfChild(this.W7) - 1, que.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        this.D1.setDelegate(new tc8(this));
    }

    public final void C1(long j) {
        ne8 ne8Var = this.g0;
        if (ne8Var == null || !ne8Var.y) {
            bic bicVar = this.G2;
            if (bicVar != null) {
                bicVar.o0(j);
            }
        } else {
            ne8Var.i(j);
        }
        Q2();
    }

    public final void C2() {
        View view = this.T3;
        if (view != null) {
            kd8 kd8Var = this.X0[0];
            int i = kd8Var.h;
            if (!kd8Var.p || (i != 3 && i != 4 && i != 2 && i != 1)) {
                view.setVisibility(4);
                return;
            }
            if (i == 3) {
                view.setContentDescription(sc6.M0(2131754925, "AccActionPlay"));
            } else if (i == 2) {
                view.setContentDescription(sc6.M0(2131754934, "AccActionDownload"));
            } else if (i == 1) {
                view.setContentDescription(sc6.M0(2131754937, "AccActionCancelDownload"));
            } else {
                view.setContentDescription(sc6.M0(2131754926, "AccActionPause"));
            }
            this.T3.setVisibility(0);
        }
    }

    public final void D0() {
        if (this.X8) {
            this.X8 = false;
            ImageView imageView = this.x3;
            if (imageView != null) {
                imageView.setVisibility(4);
                this.x3.setImageDrawable(null);
            }
            Bitmap bitmap = this.C3;
            if (bitmap != null) {
                bitmap.recycle();
                this.C3 = null;
            }
        }
    }

    public final void D1(float f) {
        bic bicVar = this.G2;
        if (bicVar != null) {
            bicVar.o0((long) (f * bicVar.U()));
            return;
        }
        ne8 ne8Var = this.g0;
        if (ne8Var != null) {
            ne8Var.i((long) (f * ne8Var.getVideoDuration()));
        }
    }

    public final void D2() {
        if (this.B0 == null || this.N == null) {
            return;
        }
        float f = 0.0f;
        for (int i = 0; i < this.B0.getChildCount(); i++) {
            View childAt = this.B0.getChildAt(i);
            if (childAt.getVisibility() == 0) {
                f = (Math.min(0.5f, childAt.getAlpha()) * 2.0f * childAt.getWidth()) + f;
            }
        }
        CheckBox checkBox = this.O0;
        if (checkBox != null && checkBox.getVisibility() == 0) {
            f = Math.max(f, gl.M(48.0f));
        }
        CounterView counterView = this.P0;
        if (counterView != null && counterView.getVisibility() == 0) {
            f = Math.max(f, gl.M(100.0f));
        }
        df8 df8Var = this.N;
        ValueAnimator valueAnimator = df8Var.n;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            df8Var.n = null;
        }
        df8Var.r = f;
        df8Var.c[0].setRightPadding((int) f);
        df8Var.d.setRightPadding(f);
    }

    public final void E() {
        jp6 jp6Var;
        if (this.O1 != null) {
            return;
        }
        if (this.d2 == 1) {
            jp6Var = new jp6();
            jp6Var.k = this.E1.i;
        } else {
            jp6Var = this.W4.c;
        }
        jp6 jp6Var2 = jp6Var;
        int q = this.B4.q();
        int o = this.B4.o();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap createBitmap = Bitmap.createBitmap(q, o, config);
        a6b a6bVar = this.o5;
        if (a6bVar != null && a6bVar.getSourceBitmap() != null) {
            Bitmap sourceBitmap = this.o5.getSourceBitmap();
            Canvas canvas = new Canvas(createBitmap);
            canvas.translate(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f);
            canvas.rotate(this.o5.K);
            float width = createBitmap.getWidth() / ((this.o5.K / 90) % 2 != 0 ? sourceBitmap.getHeight() : sourceBitmap.getWidth());
            RectF rectF = gl.P;
            rectF.set(((-sourceBitmap.getWidth()) / 2.0f) * width, ((-sourceBitmap.getHeight()) / 2.0f) * width, (sourceBitmap.getWidth() / 2.0f) * width, (sourceBitmap.getHeight() / 2.0f) * width);
            canvas.drawBitmap(sourceBitmap, (Rect) null, rectF, new Paint(3));
        }
        Bitmap createBitmap2 = Bitmap.createBitmap(this.B4.q(), this.B4.o(), config);
        if (this.B4.n() != null) {
            Bitmap n = this.B4.n();
            Canvas canvas2 = new Canvas(createBitmap2);
            canvas2.translate(createBitmap2.getWidth() / 2.0f, createBitmap2.getHeight() / 2.0f);
            canvas2.rotate(this.B4.V);
            float width2 = createBitmap2.getWidth() / ((this.B4.V / 90) % 2 != 0 ? n.getHeight() : n.getWidth());
            RectF rectF2 = gl.P;
            rectF2.set(((-n.getWidth()) / 2.0f) * width2, ((-n.getHeight()) / 2.0f) * width2, (n.getWidth() / 2.0f) * width2, (n.getHeight() / 2.0f) * width2);
            canvas2.drawBitmap(n, (Rect) null, rectF2, new Paint(3));
        }
        ge8 ge8Var = new ge8(this, this.E, this.U, createBitmap2, createBitmap, this.B4.V, jp6Var2);
        this.O1 = ge8Var;
        ge8Var.s.setOnClickListener(new zb8(this, (byte) 5));
        this.O1.w.setOnClickListener(new zb8(this, (byte) 6));
        this.O1.setEraser(this.N1);
        int indexOfChild = this.f0.indexOfChild(this.t5) - 1;
        if (indexOfChild < 0) {
            indexOfChild = this.f0.getChildCount();
        }
        this.f0.addView(this.O1, indexOfChild, que.c(-1.0f, -1));
        this.P1 = false;
    }

    public final void E0() {
        boolean[] zArr = this.x1;
        zArr[1] = false;
        zArr[0] = false;
        this.f0.invalidate();
    }

    public final int E1() {
        if (this.z8 > 1048576000) {
            return this.e8 - 1;
        }
        SharedPreferences e1 = ce7.e1();
        int i = this.e8;
        while (i < 5) {
            Locale locale = Locale.US;
            int i2 = e1.getInt("compress_video_" + i, -1);
            if (i2 >= 0) {
                return Math.min(i2, 2);
            }
            i++;
        }
        vq3 q = vq3.q(this.U);
        int e = org.telegram.messenger.a.e();
        return Math.min(2, Math.round((e == 1 ? q.p().h : e == 2 ? q.o().h : q.n().h) / (100.0f / i)) - 1);
    }

    public final void E2(Object obj) {
        TLRPC.EncryptedChat encryptedChat;
        CharSequence charSequence = this.u7 ? this.v7 : obj instanceof rp6 ? ((rp6) obj).a : ((obj instanceof TLRPC.BotInlineResult) || !(obj instanceof vp6)) ? null : ((vp6) obj).I;
        if (TextUtils.isEmpty(charSequence)) {
            c0().setText("");
        } else {
            c0().setText(gm.cloneSpans(charSequence, 3));
        }
        hu3 editText = c0().f.getEditText();
        cv1 cv1Var = this.k4;
        editText.setAllowTextEntitiesIntersection(cv1Var != null && ((encryptedChat = cv1Var.h) == null || gl.X0(encryptedChat.layer) >= 101));
    }

    public final void F() {
        int q;
        int o;
        jp6 jp6Var;
        if (this.M1 == null) {
            TextureView textureView = this.C2;
            if (textureView != null) {
                bhc bhcVar = (bhc) textureView;
                q = bhcVar.getVideoWidth();
                o = bhcVar.getVideoHeight();
                while (true) {
                    if (q <= 1280 && o <= 1280) {
                        break;
                    }
                    q /= 2;
                    o /= 2;
                }
            } else {
                q = this.B4.q();
                o = this.B4.o();
            }
            Bitmap bitmap = this.x4.getBitmap();
            if (bitmap == null) {
                bitmap = Bitmap.createBitmap(q, o, Bitmap.Config.ARGB_8888);
            }
            Bitmap bitmap2 = bitmap;
            int i = this.d2;
            xe8 xe8Var = this.W4;
            if (i == 1) {
                jp6Var = new jp6();
                jp6Var.k = this.E1.i;
            } else {
                jp6Var = xe8Var.c;
            }
            jp6 jp6Var2 = jp6Var;
            sy5 sy5Var = new sy5(this.h0, false, new ec8(this, (byte) 2));
            sy5Var.f = true;
            sy5Var.g = true;
            this.L1 = sy5Var;
            sy5Var.b(this.t4 != 3);
            Activity activity = this.E;
            he8 he8Var = new he8(this, activity, activity, this.U, bitmap2, this.s1 ? null : this.B4.n(), this.B4.V, xe8Var.e, jp6Var2, new yb8(this, (byte) 11), this.w2);
            this.M1 = he8Var;
            jl0 c = this.Z.c(he8Var.M0, null, false);
            c.q(awd.i(this.w2));
            he8Var.setBlurredBackgroundDrawableForTools(c);
            this.f0.addView(this.M1.getView(), que.c(-1.0f, -1));
            this.M1.setOnDoneButtonClickedListener(new yb8(this, (byte) 12));
            this.M1.getCancelView().setOnClickListener(new zb8(this, (byte) 9));
            this.M1.v0(gl.M(126.0f));
            this.M1.setOffsetTranslationX(-gl.M(12.0f));
        }
    }

    public final void F0() {
        ia8 ia8Var = this.D1;
        if (ia8Var != null) {
            ia8Var.b(null, 0, false, false, null, null, null);
            if (this.d2 != 1) {
                return;
            }
            CropAreaView cropAreaView = this.D1.b.a;
            cropAreaView.f(true, false);
            cropAreaView.setDimVisibility(true);
            cropAreaView.invalidate();
            this.D1.setVisibility(0);
            this.D1.setAlpha(1.0f);
            k43 k43Var = this.D1.b;
            k43Var.q();
            CropAreaView cropAreaView2 = k43Var.a;
            cropAreaView2.setDimVisibility(true);
            cropAreaView2.f(true, true);
            cropAreaView2.invalidate();
            this.u2 = true;
        }
    }

    public final void F1(final boolean z, final int i, final int i2, final boolean z2, final boolean z3, boolean z4) {
        byte b;
        float f;
        boolean z5;
        fhc fhcVar;
        String str;
        char c;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        jp6 jp6Var;
        jp6 jp6Var2;
        TLRPC.Chat chat;
        int i3;
        cv1 cv1Var;
        wo5 wo5Var;
        String str2;
        long j;
        String M0;
        TextureView textureView;
        if (K0() || this.d == null || this.v2) {
            return;
        }
        byte b2 = 1;
        if (this.d2 == 1) {
            if (!z4 && (wo5Var = this.p2) != null) {
                TLObject tLObject = wo5Var.a;
                if (tLObject instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject;
                    String str3 = user.first_name;
                    long j2 = user.id;
                    str2 = str3;
                    j = j2;
                } else {
                    str2 = "";
                    j = 0;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.f0.getContext());
                int M = gl.M(8.0f);
                hd hdVar = alertDialog$Builder.a;
                hdVar.W0 = M;
                Context context = this.f0.getContext();
                d0 d0Var = new d0(context);
                ImageReceiver imageReceiver = new ImageReceiver(d0Var);
                d0Var.a = imageReceiver;
                ImageReceiver imageReceiver2 = new ImageReceiver(d0Var);
                d0Var.b = imageReceiver2;
                rb0 rb0Var = new rb0((kqb) null);
                d0Var.e = new Path();
                rb0Var.q(pdc.h(pdc.t0).f());
                imageReceiver.U(pdc.h(pdc.t0).f(), rb0Var, null);
                imageReceiver2.U(pdc.h(pdc.t0).f(), rb0Var, null);
                Drawable drawable = context.getDrawable(R.drawable.msg_arrow_avatar);
                d0Var.f = drawable;
                drawable.setAlpha(100);
                TLObject tLObject2 = this.p2.a;
                af8 af8Var = this.f0;
                ia8 ia8Var = this.D1;
                rb0Var.k(tLObject2);
                imageReceiver.U(tLObject2, rb0Var, null);
                d0Var.c = af8Var;
                d0Var.d = ia8Var;
                hdVar.W = d0Var;
                if (this.p2.c == 1) {
                    if (pdc.h(this.U).n == j) {
                        hdVar.U = gl.T2(sc6.M0(2131745219, "SetUserPhotoSelfAlertMessage"));
                    } else {
                        hdVar.U = gl.T2(sc6.a0(null, null, 2131745220, str2, str2));
                    }
                    M0 = this.H4 ? sc6.M0(2131745217, "SetVideo") : sc6.M0(2131745239, "SetPhoto");
                } else {
                    if (this.H4) {
                        hdVar.U = gl.T2(sc6.a0(null, null, 2131744041, str2));
                    } else {
                        hdVar.U = gl.T2(sc6.a0(null, null, 2131744052, str2));
                    }
                    M0 = sc6.M0(2131744050, "SuggestPhotoShort");
                }
                String str4 = M0;
                alertDialog$Builder.g(sc6.M0(2131752562, "Cancel"), new gw7((byte) 19));
                alertDialog$Builder.j(str4, new ed() { // from class: oc8
                    @Override // ed
                    public final void w(hd hdVar2, int i4) {
                        Drawable[] drawableArr = PhotoViewer.d9;
                        PhotoViewer.this.F1(z, i, i2, z2, z3, true);
                    }
                });
                hdVar.J = pqb.gh;
                hdVar.U0 = true;
                hdVar.j(en2.o(-15461356, ep7.h3));
                hdVar.show();
                hdVar.o(pqb.w0(null, pqb.eh, false));
                hdVar.setOnDismissListener(new ag3(this, b2));
                if (!this.s1 || (textureView = this.C2) == null) {
                    return;
                }
                try {
                    this.D3 = textureView.getBitmap();
                    ImageView imageView = this.E3;
                    if (imageView != null) {
                        this.z2.removeView(imageView);
                        this.E3 = null;
                    }
                    ImageView imageView2 = new ImageView(this.C2.getContext());
                    this.E3 = imageView2;
                    imageView2.setBackground(new BitmapDrawable(this.D3));
                    this.z2.addView(this.E3);
                    return;
                } catch (Throwable th) {
                    Bitmap bitmap = this.C3;
                    if (bitmap != null) {
                        bitmap.recycle();
                        this.C3 = null;
                    }
                    yc4.g(th, true);
                    return;
                }
            }
            e();
        }
        if (!z2 && (cv1Var = this.k4) != null) {
            TLRPC.Chat chat2 = cv1Var.e;
            if (cv1Var.h() != null || ((fd2.T(chat2) && chat2.megagroup) || !fd2.T(chat2))) {
                ce7.s1(this.U).X3.edit().putBoolean("silent_" + this.k4.a(), !z).commit();
            }
        }
        fhc k0 = k0();
        ArrayList arrayList = this.f7;
        if (!arrayList.isEmpty() && (i3 = this.O4) >= 0 && i3 < arrayList.size()) {
            Object obj = arrayList.get(this.O4);
            if (obj instanceof kp6) {
                ((kp6) obj).s = k0;
            }
        }
        cv1 cv1Var2 = this.k4;
        if (cv1Var2 != null && (chat = cv1Var2.e) != null && this.d2 != 11) {
            if (this.s1 || k0 != null) {
                if (!fd2.u(chat)) {
                    mqb.x(null, 2131749301, new e31(this.f0, this.w2), null);
                    return;
                }
            } else if (!fd2.p(chat)) {
                mqb.x(null, 2131749305, new e31(this.f0, this.w2), null);
                return;
            }
        }
        this.v2 = true;
        if (k0 != null) {
            long j3 = (long) (k0.q * 0.9f);
            if ((j3 > 2097152000 && !pdc.h(this.U).p()) || j3 > 4194304000L) {
                if (this.b2 != null) {
                    s12 s12Var = this.b2;
                    new o56(6, pdc.t0, null, s12Var.c.getContext(), s12Var.Z1).show();
                    return;
                }
                return;
            }
        }
        if (z2) {
            b = 5;
            this.d.c(k0);
        } else {
            if (this.d2 == 11) {
                Object obj2 = arrayList.get(this.O4);
                if (obj2 instanceof rp6) {
                    rp6 rp6Var = (rp6) obj2;
                    Bitmap createBitmap = Bitmap.createBitmap(512, 512, Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    Path path = new Path();
                    RectF rectF = new RectF();
                    rectF.set(0.0f, 0.0f, createBitmap.getWidth(), createBitmap.getHeight());
                    float width = createBitmap.getWidth() / 8;
                    path.addRoundRect(rectF, width, width, Path.Direction.CW);
                    canvas.clipPath(path);
                    int h0 = h0(this.t4);
                    f0();
                    float M2 = h0 - gl.M(20.0f);
                    a6b a6bVar = this.o5;
                    if (a6bVar == null || !a6bVar.j0 || a6bVar.getSourceBitmap() == null) {
                        canvas.save();
                        canvas.translate(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f);
                        canvas.scale(createBitmap.getWidth() / M2, createBitmap.getHeight() / M2);
                        g(canvas);
                        this.B4.h(canvas, null);
                        canvas.restore();
                    } else {
                        canvas.save();
                        canvas.translate(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f);
                        canvas.scale(createBitmap.getWidth() / M2, createBitmap.getHeight() / M2);
                        g(canvas);
                        this.o5.h(canvas, false, null, false);
                        canvas.restore();
                        canvas.save();
                        canvas.translate(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f);
                        canvas.scale(createBitmap.getWidth() / M2, createBitmap.getHeight() / M2);
                        g(canvas);
                        this.B4.h(canvas, null);
                        canvas.restore();
                        canvas.save();
                        canvas.translate(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f);
                        canvas.scale(createBitmap.getWidth() / M2, createBitmap.getHeight() / M2);
                        g(canvas);
                        this.o5.h(canvas, true, null, false);
                        canvas.restore();
                    }
                    if (this.x4 != null) {
                        canvas.save();
                        canvas.translate(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f);
                        canvas.scale(createBitmap.getWidth() / M2, createBitmap.getHeight() / M2);
                        g(canvas);
                        ImageReceiver imageReceiver3 = this.B4;
                        canvas.translate((-imageReceiver3.N0) / 2.0f, (-imageReceiver3.O0) / 2.0f);
                        f = 2.0f;
                        canvas.scale(this.B4.N0 / this.x4.getMeasuredWidth(), this.B4.O0 / this.x4.getMeasuredHeight());
                        this.x4.e = !B0();
                        this.x4.draw(canvas);
                        this.x4.e = true;
                        canvas.restore();
                    } else {
                        f = 2.0f;
                    }
                    if (B0()) {
                        Matrix matrix = new Matrix();
                        matrix.reset();
                        float f7 = M2 / f;
                        matrix.preTranslate(f7, f7);
                        if (this.o6 != null) {
                            f6 = gl.S1(0.0f, this.f6, this.k6);
                            c = 5;
                            f2 = gl.S1(this.Z5, this.d6, this.k6);
                            f3 = gl.S1(this.a6, this.e6, this.k6);
                            f4 = gl.S1(this.X5, this.c6, this.k6);
                            f5 = gl.S1(this.W5, this.b6, this.k6);
                        } else {
                            c = 5;
                            f2 = this.Z5;
                            f3 = this.a6;
                            f4 = this.X5;
                            f5 = this.W5;
                            if (this.m6 != 0) {
                                f5 = this.b6;
                                f4 = this.c6;
                                f2 = this.d6;
                            }
                            f6 = 0.0f;
                        }
                        int h02 = h0(this.t4);
                        int f0 = f0();
                        matrix.preTranslate(f5, f4 + 0.0f);
                        matrix.preScale(f2, f2);
                        matrix.preRotate(f3);
                        int q = this.B4.q();
                        int o = this.B4.o();
                        float f8 = h02;
                        float f10 = f0;
                        float min = Math.min(f8 / q, f10 / o);
                        d43 d43Var = this.E1;
                        int i4 = d43Var.i;
                        if (i4 == 90 || i4 == 270) {
                            o = q;
                            q = o;
                        }
                        float f11 = d43Var.j;
                        float f12 = d43Var.k;
                        float f13 = q;
                        float f14 = o;
                        float f15 = f8 / ((int) ((((1.0f - f11) * 0.0f) + f11) * f13));
                        float f16 = (int) ((((1.0f - f12) * 0.0f) + f12) * f14);
                        if (f15 * f16 > f10) {
                            f15 = f10 / f16;
                        }
                        int i5 = this.d2;
                        xe8 xe8Var = this.W4;
                        if (i5 == 1 || d43Var.a) {
                            TextureView textureView2 = this.C2;
                            if (textureView2 != null) {
                                jp6 jp6Var3 = xe8Var.c;
                                textureView2.setScaleX((jp6Var3 == null || !jp6Var3.l) ? 1.0f : -1.0f);
                                ze8 ze8Var = this.F2;
                                if (ze8Var != null) {
                                    ze8Var.setScaleX(this.C2.getScaleX());
                                }
                            }
                            jp6 jp6Var4 = xe8Var.c;
                            float f17 = jp6Var4 != null ? jp6Var4.c : 1.0f;
                            float A = ((f15 / min) / me4.A(f17, 1.0f, 0.0f, 1.0f)) * f17;
                            matrix.preTranslate(d43Var.d * 1.0f, d43Var.e * 1.0f);
                            matrix.preScale(A, A);
                            matrix.preTranslate(mqb.C(d43Var.b, f13, min, 1.0f), mqb.C(d43Var.c, f14, min, 1.0f));
                            float f18 = d43Var.g + i4;
                            if (f18 > 180.0f) {
                                f18 -= 360.0f;
                            }
                            matrix.preRotate(f18);
                        }
                        if (!arrayList.isEmpty() && (jp6Var2 = xe8Var.c) != null && jp6Var2.l) {
                            matrix.preScale(-1.0f, 1.0f);
                        }
                        if (f6 > 0.0f) {
                            matrix.preScale(1.0f - (f6 * f), 1.0f);
                            matrix.preSkew(0.0f, me4.z(1.0f, f6, 4.0f * f6, 0.25f));
                        }
                        ImageReceiver imageReceiver4 = this.B4;
                        matrix.preTranslate((-imageReceiver4.N0) / f, (-imageReceiver4.O0) / f);
                        ImageReceiver imageReceiver5 = this.B4;
                        matrix.preScale(imageReceiver5.N0, imageReceiver5.O0);
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = rp6Var.p;
                        int size = arrayList3.size();
                        int i6 = 0;
                        String str5 = null;
                        while (i6 < size) {
                            Object obj3 = arrayList3.get(i6);
                            i6++;
                            dhc a = ((dhc) obj3).a();
                            float f19 = a.c;
                            float f20 = a.d;
                            float f21 = a.f + f19;
                            float f22 = a.g + f20;
                            float[] fArr = new float[8];
                            fArr[0] = f19;
                            fArr[1] = f20;
                            fArr[2] = f21;
                            fArr[3] = f20;
                            fArr[4] = f21;
                            fArr[c] = f22;
                            fArr[6] = f19;
                            fArr[7] = f22;
                            matrix.mapPoints(fArr);
                            Matrix matrix2 = matrix;
                            ArrayList arrayList4 = arrayList3;
                            int i7 = size;
                            a.f = ((float) Math.sqrt(Math.pow(fArr[1] - fArr[3], 2.0d) + Math.pow(fArr[0] - fArr[2], 2.0d))) / M2;
                            float sqrt = ((float) Math.sqrt(Math.pow(fArr[1] - fArr[7], 2.0d) + Math.pow(fArr[0] - fArr[6], 2.0d))) / M2;
                            a.g = sqrt;
                            a.c = (((fArr[0] + fArr[4]) / f) / M2) - (a.f / f);
                            a.d = (((fArr[1] + fArr[c]) / f) / M2) - (sqrt / f);
                            a.v = 1.0f;
                            a.A = true;
                            if (rp6Var.w && (jp6Var = rp6Var.A) != null) {
                                a.e = (float) (a.e - ((jp6Var.k / 180.0f) * 3.141592653589793d));
                            }
                            a.e = (float) (a.e - ((this.a6 / 180.0f) * 3.141592653589793d));
                            arrayList2.add(a);
                            TLRPC.Document document = a.B;
                            if (document != null && str5 == null) {
                                str5 = y57.V(document, null, null);
                            }
                            arrayList3 = arrayList4;
                            matrix = matrix2;
                            size = i7;
                        }
                        fhc fhcVar2 = new fhc();
                        fhcVar2.I = true;
                        fhcVar2.k = 512;
                        fhcVar2.h = 512;
                        fhcVar2.l = 512;
                        fhcVar2.i = 512;
                        fhcVar2.G = arrayList2;
                        long k = Utilities.k(rp6Var.t, 2999L, 800L);
                        fhcVar2.r = k;
                        fhcVar2.v = k;
                        fhcVar2.m = 200000;
                        fhcVar2.n = 30;
                        z5 = true;
                        fhcVar2.N = true;
                        fhcVar2.q = 262144L;
                        fhcVar = fhcVar2;
                        str = str5;
                    } else {
                        z5 = true;
                        fhcVar = null;
                        str = null;
                    }
                    TLRPC.PhotoSize V = ho5.V(createBitmap, Bitmap.CompressFormat.WEBP, 512.0f, 512.0f, 100);
                    tc4.H(pdc.t0);
                    String file = tc4.K(V, "webp", z5, z5).toString();
                    if (fhcVar != null) {
                        fhcVar.o = file;
                    }
                    ArrayList arrayList5 = this.q5;
                    if (arrayList5 == null) {
                        arrayList5 = new ArrayList();
                        this.q5 = arrayList5;
                    }
                    if (arrayList5.isEmpty()) {
                        String str6 = this.o5.d0;
                        if (str6 == null || yv3.g(str6) == null) {
                            ArrayList arrayList6 = this.q5;
                            if (str != null) {
                                arrayList6.add(str);
                            } else {
                                arrayList6.add("👍");
                            }
                        } else {
                            this.q5.add(this.o5.d0);
                        }
                    }
                    this.v2 = false;
                    ax2 e = ax2.e();
                    a6b a6bVar2 = this.o5;
                    ArrayList arrayList7 = this.q5;
                    sd8 sd8Var = new sd8(this, file, fhcVar, rp6Var, z, i, i2, z3);
                    ww2 ww2Var = e.U;
                    Activity X = gl.X(a6bVar2.getContext());
                    if (X != null) {
                        e.m(X);
                        e.l(sd8Var);
                        w9a w9aVar = new w9a();
                        w9aVar.a = file;
                        w9aVar.g = fhcVar;
                        e.o = arrayList7;
                        e.j(null, w9aVar, null, null, null, 3, false, null, new g63(), 0);
                        gl.r(ww2Var);
                        gl.e3(ww2Var, 16L);
                        return;
                    }
                    return;
                }
            }
            b = 5;
            this.d.L(this.O4, k0, z, i, i2, z3);
        }
        if (this.P) {
            if (this.Q) {
                gl.e3(new nc8(this, b), 200L);
            } else {
                A(false, false);
            }
        }
    }

    public final void F2() {
        int i;
        y57 y57Var;
        TLRPC.Message message;
        ArrayList arrayList = this.X6;
        if (arrayList.isEmpty() || (i = this.P4) < 0 || i >= arrayList.size() || (y57Var = (y57) arrayList.get(this.P4)) == null) {
            return;
        }
        if (!this.m5 || (message = y57Var.k) == null || message.translatedText == null || !TextUtils.equals(message.translatedToLanguage, i6c.H0())) {
            J1(y57Var, y57Var.z, this.m5, true);
        } else {
            J1(y57Var, s1(y57Var), false, true);
        }
    }

    public final void G() {
        kf8 kf8Var = new kf8(this.f0.getContext(), this);
        this.i3 = kf8Var;
        this.f0.addView(kf8Var, que.e(-1, 48, 83));
        byte b = 27;
        hk4 hk4Var = new hk4(this, b);
        xd8 xd8Var = new xd8(this, hk4Var);
        sb sbVar = new sb(b, this.f0.getContext(), this);
        this.r3 = sbVar;
        sbVar.setAccessibilityDelegate(xd8Var);
        this.r3.setImportantForAccessibility(1);
        this.i3.addView(this.r3, que.c(-1.0f, -1));
        jic jicVar = new jic(this.r3);
        this.q3 = jicVar;
        jicVar.z = gl.M(2.0f);
        jic jicVar2 = this.q3;
        jicVar2.k = 872415231;
        jicVar2.l = 872415231;
        jicVar2.m = -1;
        jicVar2.n = -1;
        jicVar2.A = 1509949439;
        jicVar2.j = hk4Var;
        zd8 zd8Var = new zd8(this, this.f0.getContext(), new fc8(this));
        this.s3 = zd8Var;
        zd8Var.setAlpha(0.0f);
        this.f0.addView(this.s3, que.d(-2, -2.0f, 83, 0.0f, 0.0f, 0.0f, 58.0f));
        qoa qoaVar = new qoa(this.f0.getContext());
        this.o3 = qoaVar;
        qoaVar.setTextColor(-1);
        this.o3.setGravity(53);
        this.o3.setTextSize(14);
        this.o3.setImportantForAccessibility(2);
        this.i3.addView(this.o3, que.d(-2, -2.0f, 53, 0.0f, 15.0f, 12.0f, 0.0f));
        ImageView imageView = new ImageView(this.f0.getContext());
        this.p3 = imageView;
        imageView.setImageResource(R.drawable.msg_minvideo);
        this.p3.setContentDescription(sc6.M0(2131754719, "AccExitFullscreen"));
        this.p3.setScaleType(ImageView.ScaleType.CENTER);
        this.p3.setBackground(pqb.f0(1090519039, 1, -1));
        this.p3.setVisibility(4);
        this.i3.addView(this.p3, que.e(48, 48, 53));
        this.p3.setOnClickListener(new mc8(this, (byte) 6));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00b4 A[Catch: Exception -> 0x00f9, LOOP:0: B:13:0x00ae->B:15:0x00b4, LOOP_END, TryCatch #0 {Exception -> 0x00f9, blocks: (B:7:0x002f, B:9:0x0033, B:12:0x0097, B:13:0x00ae, B:15:0x00b4, B:17:0x00b8, B:50:0x0093, B:51:0x00e5, B:35:0x0048, B:37:0x004e, B:39:0x0056, B:41:0x005e, B:43:0x0066, B:45:0x006c, B:46:0x0088), top: B:6:0x002f, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00b8 A[EDGE_INSN: B:16:0x00b8->B:17:0x00b8 BREAK  A[LOOP:0: B:13:0x00ae->B:15:0x00b4], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void G0(int i) {
        String valueOf;
        int intValue;
        InputStream open;
        ByteArrayOutputStream byteArrayOutputStream;
        byte[] bArr;
        int read;
        if (this.s4) {
            ne8 ne8Var = new ne8(this, this, this.E, this.w0);
            this.g0 = ne8Var;
            TLRPC.WebPage webPage = y57.n1(this.S4.k).webpage;
            ne8Var.E = webPage;
            ne8Var.x = e1d.e(webPage.embed_url);
            String str = webPage.url;
            ne8Var.requestLayout();
            try {
                if (ne8Var.x != null) {
                    ne8Var.h.setVisibility(0);
                    ne8Var.y = true;
                    ne8Var.f.addJavascriptInterface(new pf8(ne8Var), "YoutubeProxy");
                    if (str != null) {
                        try {
                            Uri parse = Uri.parse(str);
                            valueOf = i > 0 ? String.valueOf(i) : null;
                            if (valueOf == null && (valueOf = parse.getQueryParameter("t")) == null) {
                                valueOf = parse.getQueryParameter("time_continue");
                            }
                        } catch (Exception e) {
                            yc4.g(e, true);
                        }
                        if (valueOf != null) {
                            if (valueOf.contains("m")) {
                                String[] split = valueOf.split("m");
                                intValue = (Utilities.z(split[0]).intValue() * 60) + Utilities.z(split[1]).intValue();
                            } else {
                                intValue = Utilities.z(valueOf).intValue();
                            }
                            open = ne8Var.getContext().getAssets().open("youtube_embed.html");
                            byteArrayOutputStream = new ByteArrayOutputStream();
                            bArr = new byte[10240];
                            while (true) {
                                read = open.read(bArr);
                                if (read != -1) {
                                    break;
                                } else {
                                    byteArrayOutputStream.write(bArr, 0, read);
                                }
                            }
                            byteArrayOutputStream.close();
                            open.close();
                            ne8Var.f.loadDataWithBaseURL("https://messenger.telegram.org/", String.format(Locale.US, byteArrayOutputStream.toString("UTF-8"), ne8Var.x, Integer.valueOf(intValue)), "text/html", "UTF-8", "https://youtube.com");
                        }
                    }
                    intValue = 0;
                    open = ne8Var.getContext().getAssets().open("youtube_embed.html");
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    bArr = new byte[10240];
                    while (true) {
                        read = open.read(bArr);
                        if (read != -1) {
                        }
                        byteArrayOutputStream.write(bArr, 0, read);
                    }
                    byteArrayOutputStream.close();
                    open.close();
                    ne8Var.f.loadDataWithBaseURL("https://messenger.telegram.org/", String.format(Locale.US, byteArrayOutputStream.toString("UTF-8"), ne8Var.x, Integer.valueOf(intValue)), "text/html", "UTF-8", "https://youtube.com");
                } else {
                    HashMap hashMap = new HashMap();
                    hashMap.put("Referer", "messenger.telegram.org");
                    ne8Var.f.loadUrl(webPage.embed_url, hashMap);
                }
            } catch (Exception e2) {
                yc4.g(e2, true);
            }
            ne8Var.r.setEnabled(false);
            ne8Var.r.setAlpha(0.5f);
            ne8Var.n.setVisibility(0);
            if (ne8Var.x != null) {
                ne8Var.h.setVisibility(0);
            }
            ne8Var.f.setVisibility(0);
            ne8Var.f.setKeepScreenOn(true);
            if (ne8Var.x != null && "disabled".equals(ce7.s1(ne8Var.a).l4.Q0.f)) {
                ne8Var.r.setVisibility(8);
            }
            this.g0.setPlaybackSpeed(this.u1);
            this.f0.addView(this.g0, 0, que.c(-1.0f, -1));
            if (this.g0.y) {
                Y1(true, true);
            }
            jic jicVar = this.q3;
            jicVar.F = null;
            jicVar.J = -1;
            jicVar.I = 0.0f;
            StaticLayout[] staticLayoutArr = jicVar.K;
            if (staticLayoutArr != null) {
                staticLayoutArr[1] = null;
                staticLayoutArr[0] = null;
            }
            jicVar.G = null;
            jicVar.H = -1L;
            Q2();
            this.b3 = null;
            this.c3 = null;
            this.d3 = 0L;
            this.a3 = this.e3;
            this.q3.h(false, 0.0f);
            this.X7.setProgress(0.0f);
            this.q3.f(0.0f);
        }
    }

    public final void G1(wo5 wo5Var) {
        String str;
        int i;
        TLRPC.User user;
        this.p2 = wo5Var;
        if (this.d2 == 1) {
            if (T2()) {
                this.o0.setVisibility(0);
                this.T0.setVisibility(8);
            } else {
                this.T0.setVisibility(0);
                this.o0.setVisibility(8);
            }
            if (wo5Var == null || (user = wo5Var.b) == null || wo5Var.c != 1 || !this.p2.d) {
                this.D1.setSubtitle(null);
            } else {
                boolean z = wo5Var.e;
                ia8 ia8Var = this.D1;
                String str2 = user.first_name;
                if (z) {
                    ia8Var.setSubtitle(sc6.a0(null, null, 2131745232, str2));
                } else {
                    ia8Var.setSubtitle(sc6.a0(null, null, 2131745233, str2));
                }
            }
        }
        if (wo5Var != null) {
            if (wo5Var.c == 2) {
                if (wo5Var.e) {
                    str = "SuggestVideo";
                    i = 2131744042;
                } else {
                    str = "SuggestPhoto";
                    i = 2131744053;
                }
                X1(sc6.M0(i, str));
            }
            if (wo5Var.e) {
                this.Y7.setText(sc6.M0(2131745255, "SetCover"));
            }
            this.G.setBackground(null);
            this.G.setElevation(2.0f);
        }
    }

    public final void G2() {
        int i = pqb.qg;
        int y0 = y0(i);
        mi3 mi3Var = this.T0;
        if (mi3Var != null) {
            mi3Var.k();
            this.T0.invalidate();
        }
        CheckBox checkBox = this.O0;
        if (checkBox != null) {
            checkBox.c(y0(i), -1);
        }
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(y0, mode);
        ImageView imageView = this.Z0;
        if (imageView != null && imageView.getColorFilter() != null) {
            this.Z0.setColorFilter(porterDuffColorFilter);
        }
        ImageView imageView2 = this.a1;
        if (imageView2 != null && imageView2.getColorFilter() != null) {
            this.a1.setColorFilter(porterDuffColorFilter);
        }
        ImageView imageView3 = this.d1;
        if (imageView3 != null && imageView3.getColorFilter() != null) {
            this.d1.setColorFilter(porterDuffColorFilter);
        }
        ImageView imageView4 = this.c1;
        if (imageView4 != null && imageView4.getColorFilter() != null) {
            this.c1.setColorFilter(porterDuffColorFilter);
        }
        ImageView imageView5 = this.b1;
        if (imageView5 != null && imageView5.getColorFilter() != null) {
            this.b1.setColorFilter(porterDuffColorFilter);
        }
        wa2 wa2Var = this.V0;
        if (wa2Var != null) {
            ((TextView) wa2Var.b).setTextColor(y0);
        }
        wa2 wa2Var2 = this.U7;
        if (wa2Var2 != null) {
            ((TextView) wa2Var2.b).setTextColor(y0);
        }
        he8 he8Var = this.M1;
        if (he8Var != null) {
            he8Var.updateColors();
        }
        ab8 ab8Var = this.J1;
        if (ab8Var != null) {
            ImageView imageView6 = ab8Var.C0;
            ImageView imageView7 = ab8Var.B0;
            ImageView imageView8 = ab8Var.A0;
            kqb kqbVar = ab8Var.J0;
            TextView textView = ab8Var.h0;
            if (textView != null) {
                textView.setTextColor(pqb.v0(i, kqbVar));
            }
            if (imageView8 != null && imageView8.getColorFilter() != null) {
                imageView8.setColorFilter(new PorterDuffColorFilter(pqb.v0(i, kqbVar), mode));
            }
            if (imageView7 != null && imageView7.getColorFilter() != null) {
                imageView7.setColorFilter(new PorterDuffColorFilter(pqb.v0(i, kqbVar), mode));
            }
            if (imageView6 != null && imageView6.getColorFilter() != null) {
                imageView6.setColorFilter(new PorterDuffColorFilter(pqb.v0(i, kqbVar), mode));
            }
            ab8Var.f();
        }
        od8 od8Var = this.V1;
        if (od8Var != null) {
            od8Var.H(this.w2);
        }
        pd8 pd8Var = this.W1;
        if (pd8Var != null) {
            pd8Var.H(this.w2);
        }
        ld8 ld8Var = this.X7;
        if (ld8Var != null) {
            ld8Var.invalidate();
        }
        jf8 jf8Var = this.p1;
        if (jf8Var != null) {
            int childCount = jf8Var.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = this.p1.getChildAt(i2);
                if (childAt instanceof ob8) {
                    ((ob8) childAt).c.b(pqb.W9, pqb.X9, pqb.V9);
                }
            }
        }
        ed8 ed8Var = this.U3;
        if (ed8Var != null) {
            ed8Var.S0(true);
        }
    }

    @Override // nv4
    public final void H() {
        E0();
    }

    public final void H0() {
        a6b a6bVar = this.o5;
        if (a6bVar == null || !a6bVar.W) {
            za9 za9Var = this.a0;
            if (za9Var != null) {
                Iterator it = za9Var.iterator();
                while (it.hasNext()) {
                    hl0 hl0Var = ((jl0) it.next()).h0;
                    if (hl0Var != null) {
                        hl0Var.h = true;
                    }
                }
            }
            za9 za9Var2 = this.b0;
            if (za9Var2 != null) {
                Iterator it2 = za9Var2.iterator();
                while (it2.hasNext()) {
                    ((View) it2.next()).invalidate();
                }
            }
            od8 od8Var = this.V1;
            if (od8Var != null) {
                od8Var.m();
            }
            pd8 pd8Var = this.W1;
            if (pd8Var != null) {
                pd8Var.m();
            }
            se8 se8Var = this.s5;
            if (se8Var != null) {
                se8Var.invalidate();
            }
            se8 se8Var2 = this.u5;
            if (se8Var2 != null) {
                se8Var2.invalidate();
            }
            se8 se8Var3 = this.v5;
            if (se8Var3 != null) {
                se8Var3.invalidate();
            }
            se8 se8Var4 = this.w5;
            if (se8Var4 != null) {
                se8Var4.invalidate();
            }
            se8 se8Var5 = this.x5;
            if (se8Var5 != null) {
                se8Var5.invalidate();
            }
            ld8 ld8Var = this.X7;
            if (ld8Var != null && ld8Var.f0) {
                ld8Var.invalidate();
            }
            af8 af8Var = this.f0;
            if (af8Var != null) {
                af8Var.invalidate();
            }
        }
    }

    public final void H1(boolean z) {
        if (this.o2 != z) {
            this.o2 = z;
            this.R1.setLayerType(2, null);
            this.R1.getCurrentView().setLayerType(2, null);
            this.R1.getNextView().setLayerType(2, null);
        }
    }

    public final void H2(boolean z) {
        af8 af8Var;
        if (this.d2 == 1 || (af8Var = this.f0) == null) {
            return;
        }
        this.f0.setSystemUiVisibility(!z ? (af8Var.getPaddingLeft() > 0 || this.f0.getPaddingRight() > 0) ? 5894 : 1796 : 1792);
    }

    public final void I(tp6 tp6Var) {
        yl0 yl0Var;
        if (this.C2 == null) {
            byte b = 0;
            de8 de8Var = new de8(b, this.E, this);
            this.z2 = de8Var;
            de8Var.setWillNotDraw(false);
            this.z2.setVisibility(4);
            this.f0.addView(this.z2, 0, que.e(-1, -1, 17));
            this.E2 = false;
            if (!this.f7.isEmpty()) {
                bhc bhcVar = new bhc(this.G2, this.E);
                this.c0.e();
                tl0 tl0Var = this.c0;
                bhcVar.s = tl0Var;
                og4 og4Var = bhcVar.b;
                if (og4Var != null && (yl0Var = og4Var.J) != null) {
                    tl0 tl0Var2 = yl0Var.t;
                    if (tl0Var2 != null && tl0Var2.m != null) {
                        tl0Var2.m = null;
                    }
                    yl0Var.t = tl0Var;
                    if (tl0Var != null && tl0Var.m != yl0Var) {
                        tl0Var.m = yl0Var;
                        tl0Var.d();
                    }
                }
                if (tp6Var != null) {
                    bhcVar.setDelegate(new jc8(tp6Var, b));
                }
                this.C2 = bhcVar;
            } else if (this.b && this.T2 == null) {
                this.D2 = new SurfaceView(this.E);
                this.E2 = true;
            } else {
                this.C2 = new TextureView(this.E);
            }
            SurfaceTexture surfaceTexture = this.T2;
            if (surfaceTexture != null) {
                this.C2.setSurfaceTexture(surfaceTexture);
                this.H3 = true;
                this.I3 = true;
                this.T2 = null;
            }
            TextureView textureView = this.C2;
            if (textureView != null) {
                textureView.setPivotX(0.0f);
                this.C2.setPivotY(0.0f);
                this.C2.setOpaque(false);
                this.z2.addView(this.C2, que.e(-1, -1, 17));
            } else {
                this.z2.addView(this.D2, que.e(-1, -1, 17));
            }
            ze8 ze8Var = new ze8(this.E, this);
            this.F2 = ze8Var;
            ze8Var.setPivotX(0.0f);
            this.F2.setPivotY(0.0f);
            this.F2.setScaleType(ImageView.ScaleType.FIT_XY);
            this.z2.addView(this.F2, que.e(-1, -1, 17));
            if (this.d2 == 1) {
                View view = new View(this.E);
                this.A2 = view;
                view.setBackgroundColor(-1);
                this.A2.setAlpha(0.0f);
                this.z2.addView(this.A2, que.e(-1, -1, 17));
            }
        }
    }

    public final void I0() {
        og8 og8Var = this.U8;
        if (og8Var != null) {
            og8Var.e();
        }
    }

    public final void I1() {
        bhc bhcVar;
        if (this.h2 || this.d2 != 1) {
            return;
        }
        if (!this.s1 || ((bhcVar = (bhc) this.C2) != null && bhcVar.getVideoWidth() > 0 && bhcVar.getVideoHeight() > 0)) {
            this.h2 = true;
            Bitmap n = this.B4.n();
            int i = this.B4.V;
            if (n == null) {
                n = this.i0.getBitmap();
                i = this.i0.getOrientation();
            }
            Bitmap bitmap = n;
            int i2 = i;
            if (bitmap == null && this.C2 == null) {
                return;
            }
            this.D1.b(bitmap, i2, false, false, this.E1, this.s1 ? (bhc) this.C2 : null, this.W4.c);
        }
    }

    public final void I2(float f) {
        de8 de8Var = this.z2;
        if (de8Var != null && de8Var.getVisibility() == 0 && this.H3) {
            View view = this.E2 ? this.D2 : this.C2;
            f *= Math.min(h0(this.t4) / view.getMeasuredWidth(), A0() / view.getMeasuredHeight());
        }
        ImageReceiver imageReceiver = this.B4;
        float f2 = imageReceiver.N0;
        float f3 = imageReceiver.O0;
        jp6 jp6Var = this.W4.c;
        if (jp6Var != null) {
            f2 *= jp6Var.e;
            f3 *= jp6Var.f;
        }
        int h0 = this.d2 == 11 ? (int) (f2 * f) : ((int) ((f2 * f) - h0(this.t4))) / 2;
        int f0 = this.d2 == 11 ? (int) (f3 * f) : ((int) ((f3 * f) - f0())) / 2;
        if (h0 > 0) {
            this.D6 = -h0;
            this.E6 = h0;
        } else {
            this.E6 = 0.0f;
            this.D6 = 0.0f;
        }
        if (f0 > 0) {
            this.F6 = -f0;
            this.G6 = f0;
        } else {
            this.G6 = 0.0f;
            this.F6 = 0.0f;
        }
        he8 he8Var = this.M1;
        if (he8Var != null) {
            boolean z = f <= 1.1f;
            LinearLayout linearLayout = he8Var.h1;
            boolean z2 = !z;
            if (he8Var.M1 != z2) {
                he8Var.M1 = z2;
                linearLayout.animate().cancel();
                km8.t(linearLayout.animate().alpha(z ? 0.0f : 1.0f), t43.h, 240L);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean J() {
        Object[] objArr = 0;
        if (this.o6 != null || this.D1 == null) {
            return false;
        }
        this.f6 = 1.0f;
        this.m6 = System.currentTimeMillis();
        AnimatorSet animatorSet = new AnimatorSet();
        this.o6 = animatorSet;
        animatorSet.playTogether(ObjectAnimator.ofFloat(this, rn.g, 0.0f, 1.0f));
        this.o6.setDuration(250L);
        this.o6.setInterpolator(t43.f);
        this.o6.addListener(new wd8(this, objArr == true ? 1 : 0));
        this.o6.start();
        return !(this.D1.b.M != null ? r6.j : false);
    }

    public final boolean J0() {
        try {
            AccessibilityManager accessibilityManager = (AccessibilityManager) this.F.getSystemService("accessibility");
            if (accessibilityManager.isEnabled()) {
                if (accessibilityManager.isTouchExplorationEnabled()) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            yc4.g(e, true);
            return false;
        }
    }

    public final void J1(y57 y57Var, CharSequence charSequence, boolean z, boolean z2) {
        int i;
        boolean z3;
        TLRPC.Message message;
        CharSequence cloneSpans = gm.cloneSpans(charSequence, 3);
        f2(this.Q4, z2);
        if (!this.Q4) {
            if (this.d2 != 1) {
                this.V1.setVisibility(8);
                this.W1.setVisibility(8);
                byte b = 4;
                byte b2 = 0;
                if (!this.j2) {
                    if (this.U1 == null) {
                        FrameLayout frameLayout = new FrameLayout(this.f0.getContext());
                        this.a2 = frameLayout;
                        this.R1.setContainer(frameLayout);
                        ie8 ie8Var = new ie8(this, this.f0.getContext(), this.R1, this.a2, (byte) 0);
                        this.U1 = ie8Var;
                        this.R1.setScrollView(ie8Var);
                        this.a2.setClipChildren(false);
                        this.U1.addView(this.a2, new ViewGroup.LayoutParams(-1, -2));
                        this.f0.addView(this.U1, que.e(-1, -1, 80));
                    }
                    if (this.R1.getParent() != this.a2) {
                        this.Q0.removeView(this.R1);
                        this.R1.setMeasureAllChildren(true);
                        this.a2.addView(this.R1, -1, -2);
                        this.s3.bringToFront();
                    }
                    if (y57Var == null || !y57Var.q4()) {
                        FrameLayout frameLayout2 = this.S1;
                        if (frameLayout2 != null) {
                            gl.C2(frameLayout2);
                            this.R1.setPadding(0, 0, 0, 0);
                        }
                    } else {
                        if (this.S1 == null) {
                            FrameLayout frameLayout3 = new FrameLayout(this.F);
                            this.S1 = frameLayout3;
                            frameLayout3.setBackground(pqb.Z(620756991, 369098751, 8, 8));
                            g1f.b(this.S1, 0.05f, 1.25f);
                            TextView textView = new TextView(this.F);
                            this.T1 = textView;
                            textView.setTextSize(1, 14.0f);
                            this.T1.setTextColor(-1);
                            this.T1.setTypeface(gl.o());
                            this.S1.addView(this.T1, que.e(-2, -2, 17));
                            this.S1.setOnClickListener(new zb8(this, b));
                        }
                        gl.C2(this.S1);
                        this.T1.setText(y57Var.Y0);
                        this.a2.addView(this.S1, que.d(-1, 44.0f, 87, 16.0f, 0.0f, 16.0f, 12.0f));
                        this.R1.setPadding(0, 0, 0, gl.M(64.0f));
                        this.S1.bringToFront();
                    }
                } else if (this.R1.getParent() != this.Q0) {
                    FrameLayout frameLayout4 = this.a2;
                    if (frameLayout4 != null) {
                        frameLayout4.removeView(this.R1);
                    }
                    this.R1.setMeasureAllChildren(false);
                    this.Q0.addView(this.R1, que.d(-1, -2.0f, 83, 0.0f, 0.0f, 76.0f, 48.0f));
                }
                boolean isEmpty = TextUtils.isEmpty(cloneSpans);
                boolean isEmpty2 = TextUtils.isEmpty(this.R1.getCurrentView().getText());
                we8 we8Var = this.R1;
                TextView nextView = z2 ? we8Var.getNextView() : we8Var.getCurrentView();
                if (!this.s1) {
                    int maxLines = nextView.getMaxLines();
                    if (maxLines == 1) {
                        this.R1.getCurrentView().setSingleLine(false);
                        this.R1.getNextView().setSingleLine(false);
                    }
                    if (this.j2) {
                        Point point = gl.q;
                        i = point.x > point.y ? 5 : 10;
                    } else {
                        i = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    }
                    if (maxLines != i) {
                        this.R1.getCurrentView().setMaxLines(i);
                        this.R1.getNextView().setMaxLines(i);
                        this.R1.getCurrentView().setEllipsize(null);
                        this.R1.getNextView().setEllipsize(null);
                    }
                } else if (nextView.getMaxLines() != 1) {
                    this.R1.getCurrentView().setMaxLines(1);
                    this.R1.getNextView().setMaxLines(1);
                    this.R1.getCurrentView().setSingleLine(true);
                    this.R1.getNextView().setSingleLine(true);
                    TextView currentView = this.R1.getCurrentView();
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    currentView.setEllipsize(truncateAt);
                    this.R1.getNextView().setEllipsize(truncateAt);
                }
                nextView.setScrollX(0);
                boolean z4 = this.j2;
                this.n2 = !z4 && z2 && isEmpty;
                if (!z4) {
                    this.U1.l0 = false;
                }
                if (z2) {
                    TransitionManager.endTransitions(z4 ? this.Q0 : this.U1);
                    if (this.j2) {
                        TransitionSet transitionSet = new TransitionSet();
                        transitionSet.setOrdering(0);
                        transitionSet.addTransition(new ChangeBounds());
                        transitionSet.addTransition(new Fade(2));
                        transitionSet.addTransition(new Fade(1));
                        transitionSet.setDuration(200L);
                        TransitionManager.beginDelayedTransition(this.Q0, transitionSet);
                    } else {
                        TransitionSet duration = new TransitionSet().addTransition(new je8(this, isEmpty2, isEmpty, (byte) 1)).addTransition(new je8(this, isEmpty2, isEmpty, (byte) 0)).setDuration(200L);
                        if (!isEmpty2) {
                            this.U1.l0 = true;
                            duration.addTransition(new le8(this, b2));
                        } else if (!isEmpty) {
                            duration.addTarget((View) this.R1);
                        }
                        TransitionManager.beginDelayedTransition(this.U1, duration);
                    }
                    z3 = true;
                } else {
                    this.R1.getCurrentView().setText((CharSequence) null);
                    ie8 ie8Var2 = this.U1;
                    if (ie8Var2 != null) {
                        ie8Var2.scrollTo(0, 0);
                    }
                    z3 = false;
                }
                if (isEmpty) {
                    boolean z5 = this.j2;
                    we8 we8Var2 = this.R1;
                    if (z5) {
                        we8Var2.a(sc6.M0(2131754447, "AddCaption"), z2, false);
                        this.R1.getCurrentView().setTextColor(-1291845633);
                        this.R1.setTag("empty");
                        this.R1.setVisibility(0);
                    } else {
                        we8Var2.a(null, z2, false);
                        this.R1.getCurrentView().setTextColor(-1);
                        this.R1.b(4, !z3 || isEmpty2);
                        this.R1.setTag(null);
                    }
                } else {
                    pqb.J(null, true);
                    if (y57Var == null || !this.m5 || (message = y57Var.k) == null || message.translatedText == null || !TextUtils.equals(message.translatedToLanguage, i6c.H0())) {
                        if (y57Var == null || y57Var.k.entities.isEmpty()) {
                            cloneSpans = yv3.m(new SpannableStringBuilder(cloneSpans), nextView.getPaint().getFontMetricsInt(), false, null, 0);
                        } else {
                            SpannableString spannableString = new SpannableString(cloneSpans);
                            y57Var.c(spannableString, true, false);
                            if (y57.K4(y57Var.k)) {
                                y57.h(y57Var.O3(), spannableString, false, 3, (int) y57Var.L0(), false);
                            }
                            cloneSpans = yv3.m(spannableString, nextView.getPaint().getFontMetricsInt(), false, null, 0);
                        }
                    }
                    if (y57Var != null && y57Var.q4()) {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        if (!TextUtils.isEmpty(y57Var.S0)) {
                            spannableStringBuilder.append((CharSequence) y57Var.S0);
                            spannableStringBuilder.setSpan(new qac(gl.o()), 0, spannableStringBuilder.length(), 33);
                            spannableStringBuilder.setSpan(new qe8(b2), 0, spannableStringBuilder.length(), 33);
                            spannableStringBuilder.append((CharSequence) "\n");
                        }
                        spannableStringBuilder.append(cloneSpans);
                        cloneSpans = spannableStringBuilder;
                    }
                    this.R1.setTag(cloneSpans);
                    try {
                        this.R1.a(cloneSpans, z2, this.q2 != z);
                        ie8 ie8Var3 = this.U1;
                        if (ie8Var3 != null) {
                            ie8Var3.H(ie8Var3.getWidth(), ie8Var3.getHeight());
                        }
                    } catch (Exception e) {
                        yc4.g(e, true);
                    }
                    nextView.setScrollY(0);
                    nextView.setTextColor(-1);
                    this.R1.setVisibility(this.K && (!this.s1 || this.Q0.getVisibility() == 0 || this.i7 != null) ? 0 : 4);
                }
                if (this.R1.getCurrentView() instanceof ve8) {
                    ((ve8) this.R1.getCurrentView()).setLoading(z);
                }
                this.q2 = !isEmpty && z;
                return;
            }
        }
        c0().setText(cloneSpans);
        this.R1.setVisibility(8);
    }

    public final void J2() {
        bic bicVar = this.G2;
        if (bicVar != null) {
            bicVar.s0(fo.w() || this.r);
        }
        boolean z = this.p8;
        c7 c7Var = this.f1;
        if (!z) {
            c7Var.setEnabled(false);
            this.f1.setClickable(false);
            this.f1.animate().alpha(0.5f).setDuration(180L).start();
            this.X7.setMode(0);
            return;
        }
        c7Var.setEnabled(true);
        this.f1.setClickable(true);
        this.f1.animate().alpha(1.0f).setDuration(180L).start();
        if (!this.r) {
            this.N.a(this.I8, true);
            el7 el7Var = this.e1;
            el7Var.e = false;
            el7Var.invalidateSelf();
            if (this.k1.getTag() != null) {
                this.k1.setAlpha(1.0f);
                this.k1.setEnabled(true);
            }
            this.X7.setMaxProgressDiff(1.0f);
            this.X7.setMode(0);
            return;
        }
        if (this.e4 == null) {
            this.N.a(sc6.M0(2131744999, "SoundMuted"), true);
        }
        el7 el7Var2 = this.e1;
        el7Var2.e = true;
        el7Var2.invalidateSelf();
        if (this.k1.getTag() != null) {
            this.k1.setAlpha(0.5f);
            this.k1.setEnabled(false);
        }
        int i = this.d2;
        ld8 ld8Var = this.X7;
        if (i != 1) {
            ld8Var.setMaxProgressDiff(1.0f);
            this.X7.setMode(0);
        } else {
            ld8Var.setMaxProgressDiff(9600.0f / this.n8);
            this.X7.setMode(1);
            P2();
        }
    }

    public final boolean K(float f, boolean z, Runnable runnable) {
        ia8 ia8Var;
        if (this.o6 == null && (ia8Var = this.D1) != null) {
            ia8Var.b.i();
            this.a6 = 0.0f;
            this.e6 = 0.0f + f;
            if (z) {
                this.f6 = 1.0f;
            }
            this.m6 = System.currentTimeMillis();
            this.o6 = new AnimatorSet();
            if (this.d2 == 1) {
                this.d6 = 1.0f;
                this.Z5 = 1.0f;
            } else {
                ImageReceiver imageReceiver = this.B4;
                if (imageReceiver != null) {
                    int q = imageReceiver.q();
                    int o = this.B4.o();
                    if (Math.abs((((int) this.D1.b.getStateOrientation()) / 90) % 2) == 1) {
                        o = q;
                        q = o;
                    }
                    jp6 jp6Var = this.W4.c;
                    if (jp6Var != null) {
                        q = (int) (q * jp6Var.e);
                        o = (int) (o * jp6Var.f);
                    }
                    float f2 = q;
                    float f3 = o;
                    float min = Math.min(h0(1) / f2, e0(1, false) / f3);
                    this.d6 = (Math.abs((f / 90.0f) % 2.0f) == 1.0f ? Math.min(h0(1) / f3, e0(1, false) / f2) : min) / min;
                }
            }
            if (this.d2 == 11) {
                this.Z5 = z1(false) * this.Z5;
                this.d6 = z1(false) * this.d6;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new jy1(this, f, this.D1.c.getRotation(), (byte) 4));
            this.o6.playTogether(ObjectAnimator.ofFloat(this, rn.g, 0.0f, 1.0f), ofFloat);
            this.o6.setDuration(250L);
            this.o6.setInterpolator(t43.f);
            this.o6.addListener(new kl4(this, f, runnable, (byte) 3));
            this.o6.start();
            if (Math.abs(this.D1.b.getStateOrientation() + f) > 0.01f) {
                return true;
            }
        }
        return false;
    }

    public final boolean K0() {
        wb1 c0 = c0();
        if (c0 != null) {
            return c0.M.c() || c0.f.e;
        }
        return false;
    }

    public final void K1(int i) {
        L1(true, false, false, i);
    }

    public final void K2(float f, float f2, float f3, float f4) {
        float f5 = f - (f3 / 2.0f);
        float f6 = f2 - (f4 / 2.0f);
        boolean z = this.Z8;
        RectF rectF = this.Y8;
        if (!z || Math.abs(rectF.left - f5) >= 1.0f || Math.abs(rectF.top - f6) >= 1.0f || Math.abs(rectF.width() - f3) >= 1.0f || Math.abs(rectF.height() - f4) >= 1.0f) {
            rectF.set(f5, f6, f3 + f5, f4 + f6);
            this.Z8 = true;
            if (this.U8 == null || this.a9) {
                return;
            }
            this.a9 = true;
            gl.e3(this.b9, 150L);
        }
    }

    public final void L() {
        if (this.E == null || this.h0 == null) {
            return;
        }
        og8 og8Var = this.U8;
        if (og8Var != null) {
            this.U8 = null;
            og8Var.b();
        }
        hba hbaVar = this.H7;
        if (hbaVar != null) {
            hbaVar.a();
            this.H7 = null;
        }
        ConnectionsManager.getInstance(this.U).cancelRequestsForGuid(this.c);
        w1(false);
        try {
            if (this.h0.getParent() != null) {
                ((WindowManager) this.E.getSystemService("window")).removeViewImmediate(this.h0);
                a1();
            }
            this.h0 = null;
        } catch (Exception e) {
            yc4.g(e, true);
        }
        lo5 lo5Var = this.i5;
        if (lo5Var != null) {
            lo5Var.a();
            this.i5 = null;
        }
        this.i0.setImageBitmap(null);
        if (this == k9) {
            k9 = null;
        } else {
            j9 = null;
        }
        a1();
    }

    public final boolean L0() {
        int i;
        if (this.g7 != null && (i = this.O4) >= 0) {
            ArrayList arrayList = this.e7;
            if (i < arrayList.size()) {
                TLRPC.Photo photo = (TLRPC.Photo) arrayList.get(this.O4);
                io5 io5Var = (io5) this.Z6.get(this.O4);
                if (photo instanceof TLRPC.TL_photoEmpty) {
                    photo = null;
                }
                if (photo != null) {
                    int size = photo.sizes.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        TLRPC.FileLocation fileLocation = photo.sizes.get(i2).location;
                        if (fileLocation != null) {
                            int i3 = fileLocation.local_id;
                            TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = this.g7.f;
                            if (i3 == tL_fileLocationToBeDeprecated.local_id && fileLocation.volume_id == tL_fileLocationToBeDeprecated.volume_id) {
                                return true;
                            }
                        }
                    }
                } else if (io5Var != null) {
                    TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated2 = io5Var.f;
                    int i4 = tL_fileLocationToBeDeprecated2.local_id;
                    TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated3 = this.g7.f;
                    if (i4 == tL_fileLocationToBeDeprecated3.local_id && tL_fileLocationToBeDeprecated2.volume_id == tL_fileLocationToBeDeprecated3.volume_id) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:235:0x0130, code lost:
    
        if (r43.G2.d.h() == 3) goto L67;
     */
    /* JADX WARN: Removed duplicated region for block: B:216:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01aa A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void L1(boolean z, boolean z2, boolean z3, int i) {
        jp6 jp6Var;
        ArrayList arrayList;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        long j;
        long j2;
        boolean z8;
        Uri uri;
        boolean z9;
        boolean z10;
        File file;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        Uri uri2;
        boolean z15;
        boolean z16;
        xe8 xe8Var;
        jp6 jp6Var2;
        boolean z17;
        y57 y57Var;
        y57 y57Var2;
        char c;
        char c2;
        boolean z18;
        byte b;
        boolean z19;
        boolean K4;
        y57 y57Var3;
        y57 y57Var4;
        y57 y57Var5;
        TLRPC.Message message;
        jp6 jp6Var3;
        lo5 lo5Var;
        if ((z3 || this.O4 != i) && this.d != null) {
            if (!z && (lo5Var = this.i5) != null) {
                lo5Var.a();
                this.i5 = null;
            }
            String o0 = o0(i);
            String[] strArr = this.b5;
            strArr[0] = o0;
            strArr[1] = o0(i + 1);
            strArr[2] = o0(i - 1);
            this.d.b0(this.O4);
            this.v1 = SystemClock.elapsedRealtime();
            int i2 = this.O4;
            this.O4 = i;
            P1(z, z2, false, i);
            d43 clone = this.E1.clone();
            xe8 xe8Var2 = this.W4;
            jp6 clone2 = (xe8Var2 == null || (jp6Var3 = xe8Var2.c) == null) ? null : jp6Var3.clone();
            boolean z20 = this.H4;
            xe8Var2.a = null;
            xe8Var2.c = null;
            xe8Var2.d = null;
            xe8Var2.e = null;
            xe8Var2.b = null;
            xe8Var2.f = null;
            xe8Var2.g = 0L;
            ArrayList arrayList2 = this.X6;
            boolean isEmpty = arrayList2.isEmpty();
            ArrayList arrayList3 = this.f7;
            if (isEmpty) {
                jp6Var = clone2;
                ArrayList arrayList4 = this.d7;
                if (arrayList4.isEmpty()) {
                    ArrayList arrayList5 = this.Z6;
                    if (!arrayList5.isEmpty()) {
                        if (i < 0 || i >= arrayList5.size()) {
                            A(false, false);
                            return;
                        }
                        io5 io5Var = this.Y4;
                        io5 io5Var2 = (io5) arrayList5.get(i);
                        if (z && io5Var != null && io5Var2 != null) {
                            TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = io5Var.f;
                            int i3 = tL_fileLocationToBeDeprecated.local_id;
                            TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated2 = io5Var2.f;
                            if (i3 == tL_fileLocationToBeDeprecated2.local_id && tL_fileLocationToBeDeprecated.volume_id == tL_fileLocationToBeDeprecated2.volume_id) {
                                z13 = true;
                                this.Y4 = (io5) arrayList5.get(i);
                                this.Z4 = (io5) this.a7.get(i);
                                this.p0.u(25);
                                arrayList = arrayList3;
                                z7 = z13;
                                z4 = z20;
                                j = 0;
                                z6 = false;
                            }
                        }
                        z13 = false;
                        this.Y4 = (io5) arrayList5.get(i);
                        this.Z4 = (io5) this.a7.get(i);
                        this.p0.u(25);
                        arrayList = arrayList3;
                        z7 = z13;
                        z4 = z20;
                        j = 0;
                        z6 = false;
                    } else if (arrayList3.isEmpty()) {
                        arrayList = arrayList3;
                        z4 = z20;
                        bf8 bf8Var = this.i7;
                        if (bf8Var != null) {
                            int i4 = this.O4;
                            if (i4 < 0 || i4 >= bf8Var.j()) {
                                A(false, false);
                                return;
                            }
                            TL_iv.PageBlock pageBlock = this.i7.get(this.O4);
                            TL_iv.PageBlock pageBlock2 = this.h5;
                            boolean z21 = pageBlock2 != null && pageBlock2 == pageBlock;
                            this.h5 = pageBlock;
                            z6 = this.i7.a(this.O4) || this.i7.e(this.O4);
                            this.p0.u(25);
                            z7 = z21;
                            j = 0;
                        } else {
                            z5 = false;
                            this.p0.u(25);
                        }
                    } else {
                        if (i < 0 || i >= arrayList3.size()) {
                            A(false, false);
                            return;
                        }
                        Object obj = arrayList3.get(i);
                        if (obj instanceof TLRPC.BotInlineResult) {
                            TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj;
                            this.X4 = botInlineResult;
                            if (botInlineResult.document != null) {
                                tc4.H(this.U);
                                this.d5 = tc4.J(botInlineResult.document).getAbsolutePath();
                                z10 = y57.J4(botInlineResult.document);
                            } else {
                                if (botInlineResult.photo != null) {
                                    tc4.H(this.U);
                                    this.d5 = tc4.J(tc4.x(botInlineResult.photo.sizes, gl.Z0(false), false, null, false)).getAbsolutePath();
                                } else {
                                    TLRPC.WebDocument webDocument = botInlineResult.content;
                                    if (webDocument instanceof TLRPC.TL_webDocument) {
                                        this.d5 = webDocument.url;
                                        z10 = botInlineResult.type.equals(MediaStreamTrack.VIDEO_TRACK_KIND);
                                    }
                                }
                                z10 = false;
                            }
                            arrayList = arrayList3;
                            z4 = z20;
                            j2 = 0;
                            z7 = false;
                            uri = null;
                            z9 = false;
                        } else {
                            if (obj instanceof rp6) {
                                rp6 rp6Var = (rp6) obj;
                                long j3 = rp6Var.H;
                                int i5 = rp6Var.G;
                                int i6 = rp6Var.F;
                                String str = rp6Var.I;
                                this.d5 = str;
                                if (str == null) {
                                    A(false, false);
                                    return;
                                }
                                z9 = rp6Var.d();
                                boolean z22 = rp6Var.b;
                                z4 = z20;
                                long j4 = rp6Var.m;
                                this.e5 = j4;
                                arrayList = arrayList3;
                                xe8Var2.d = rp6Var.o;
                                xe8Var2.a = rp6Var.j;
                                xe8Var2.b = rp6Var.k;
                                xe8Var2.f = rp6Var.q;
                                xe8Var2.g = rp6Var.t;
                                xe8Var2.e = rp6Var.p;
                                xe8Var2.c = rp6Var.A;
                                File file2 = new File(str);
                                Uri fromFile = Uri.fromFile(file2);
                                if (this.i2) {
                                    StringBuilder sb = new StringBuilder();
                                    if (i6 == 0 || i5 == 0) {
                                        file = file2;
                                    } else {
                                        if (sb.length() > 0) {
                                            sb.append(", ");
                                        }
                                        Locale locale = Locale.US;
                                        file = file2;
                                        sb.append(i6 + "x" + i5);
                                    }
                                    if (rp6Var.b && !rp6Var.d()) {
                                        if (sb.length() > 0) {
                                            sb.append(", ");
                                        }
                                        sb.append(gl.h0(rp6Var.E, false, false));
                                    }
                                    if (j3 != 0) {
                                        if (sb.length() > 0) {
                                            sb.append(", ");
                                        }
                                        sb.append(gl.j0(j3, false, false));
                                    }
                                    this.m0.setText(file.getName());
                                    this.n0.setText(sb);
                                }
                                z7 = this.h7 != null;
                                uri = fromFile;
                                j2 = j4;
                                z8 = z22;
                            } else {
                                arrayList = arrayList3;
                                z4 = z20;
                                if (obj instanceof vp6) {
                                    vp6 vp6Var = (vp6) obj;
                                    this.d5 = vp6Var.g();
                                    xe8Var2.d = vp6Var.o;
                                    xe8Var2.a = vp6Var.j;
                                    xe8Var2.b = vp6Var.k;
                                    xe8Var2.f = vp6Var.q;
                                    xe8Var2.g = vp6Var.t;
                                    xe8Var2.e = vp6Var.p;
                                    xe8Var2.c = vp6Var.A;
                                }
                                j2 = 0;
                                z8 = false;
                                z7 = false;
                                uri = null;
                                z9 = false;
                            }
                            if (obj instanceof kp6) {
                                kp6 kp6Var = (kp6) obj;
                                if (B0()) {
                                    this.f5 = kp6Var.h;
                                } else {
                                    String str2 = kp6Var.i;
                                    if (str2 != null) {
                                        this.f5 = str2;
                                    } else {
                                        this.f5 = this.d5;
                                    }
                                }
                            }
                            z10 = z8;
                        }
                        jp6 jp6Var4 = xe8Var2.c;
                        if (jp6Var4 != null) {
                            this.J2 = true;
                            float f = jp6Var4.a;
                            this.K2 = f;
                            float f2 = jp6Var4.b;
                            this.L2 = f2;
                            float f3 = jp6Var4.c;
                            this.O2 = f3;
                            float f4 = jp6Var4.d;
                            this.P2 = f4;
                            z11 = z10;
                            int i7 = jp6Var4.k;
                            this.R2 = i7;
                            float f5 = jp6Var4.e;
                            this.M2 = f5;
                            float f6 = jp6Var4.f;
                            this.N2 = f6;
                            boolean z23 = jp6Var4.l;
                            this.Q2 = z23;
                            this.E1.b(true, f, f2, f4, i7, f3, 1.0f, 1.0f, f5, f6, 0.0f, 0.0f, z23);
                        } else {
                            z11 = z10;
                            this.J2 = false;
                            this.E1.b(false, this.K2, this.L2, this.P2, this.R2, this.O2, 1.0f, 1.0f, this.M2, this.N2, 0.0f, 0.0f, this.Q2);
                        }
                        this.p0.u(25);
                        z6 = z11;
                        j = j2;
                        z5 = false;
                        z12 = true;
                    }
                    z5 = false;
                    uri = null;
                    z12 = true;
                    z9 = false;
                } else {
                    if (i < 0 || i >= arrayList4.size()) {
                        A(false, false);
                        return;
                    }
                    this.a5 = (z0a) arrayList4.get(i);
                    this.p0.u(25);
                    arrayList = arrayList3;
                    z4 = z20;
                    z5 = false;
                }
                z6 = z5;
                z7 = z6;
                z9 = z7;
                j = 0;
                uri = null;
                z12 = true;
            } else {
                int i8 = this.O4;
                if (i8 < 0 || i8 >= arrayList2.size()) {
                    A(false, false);
                    return;
                }
                y57 y57Var6 = (y57) arrayList2.get(this.O4);
                boolean z24 = y57Var6 != null && (ce7.s1(this.U).E2(y57.B0(y57Var6.k)) || (((message = y57Var6.k) != null && message.noforwards) || y57Var6.y2()));
                boolean z25 = z && (y57Var5 = this.S4) != null && y57Var5.e1() == y57Var6.e1();
                if (z25) {
                    y57Var6.P = this.S4.P;
                }
                if (this.T4 == null || y57Var6 == null || ((y57Var4 = this.S4) != null && y57.B0(y57Var4.k) != y57.B0(y57Var6.k))) {
                    VideoAds videoAds = this.T4;
                    if (videoAds != null) {
                        videoAds.stop();
                        this.T4 = null;
                    }
                    if (y57Var6 != null) {
                        z18 = z25;
                        jp6Var = clone2;
                        VideoAds make = VideoAds.make(y57Var6.K1, y57.B0(y57Var6.k), y57Var6.e1(), new e31(this.f0, this.w2));
                        this.T4 = make;
                        bic bicVar = this.G2;
                        if (bicVar != null) {
                            if (bicVar.c0()) {
                                b = 3;
                            } else {
                                b = 3;
                            }
                            z19 = false;
                            make.setWaitingPaused(z19);
                            this.T4.setPauseOnPopupCallback(new yb8(this, b));
                            this.S4 = y57Var6;
                            if (y57Var6 != null) {
                                y57Var6.j3 = true;
                            }
                            boolean D3 = y57Var6.D3();
                            K4 = y57.K4(y57Var6.k);
                            if (y57Var6.q4()) {
                                gl.r(this.y2);
                            }
                            if (this.B5 == 1) {
                                boolean x = y57Var6.x();
                                this.H6 = x;
                                if (x) {
                                    boolean z26 = this.l2;
                                    a8 a8Var = this.u0;
                                    if (z26) {
                                        a8Var.setVisibility(0);
                                        this.v0.setVisibility(0);
                                    } else {
                                        a8Var.setVisibility(8);
                                        this.v0.setVisibility(8);
                                    }
                                    this.r6 = true;
                                    this.q6.h = this;
                                } else {
                                    this.u0.setVisibility(8);
                                    this.v0.setVisibility(8);
                                    this.r6 = false;
                                    this.q6.h = null;
                                }
                            }
                            if ((K4 || D3) && !this.s4) {
                                this.s0.setVisibility(8);
                                this.q0.setVisibility(8);
                                this.A0.setVisibility(8);
                                this.p0.Q(25, z24 && (y57Var3 = this.S4) != null && y57.R3(y57Var3.k) && !this.S4.D3());
                                this.p0.m();
                            } else {
                                this.s0.setVisibility(0);
                                this.q0.setVisibility(0);
                                this.p0.S(17);
                                this.p0.u(25);
                                this.A0.setVisibility(this.p0.getVisibleSubItemsCount() > 1 ? 0 : 8);
                            }
                            N2();
                            z9 = D3;
                            arrayList = arrayList3;
                            z6 = K4;
                            z4 = z20;
                            j = 0;
                            z5 = false;
                            uri = null;
                            z12 = true;
                            z7 = z18;
                        } else {
                            b = 3;
                        }
                        z19 = true;
                        make.setWaitingPaused(z19);
                        this.T4.setPauseOnPopupCallback(new yb8(this, b));
                        this.S4 = y57Var6;
                        if (y57Var6 != null) {
                        }
                        boolean D32 = y57Var6.D3();
                        K4 = y57.K4(y57Var6.k);
                        if (y57Var6.q4()) {
                        }
                        if (this.B5 == 1) {
                        }
                        if (K4) {
                        }
                        this.s0.setVisibility(8);
                        this.q0.setVisibility(8);
                        this.A0.setVisibility(8);
                        this.p0.Q(25, z24 && (y57Var3 = this.S4) != null && y57.R3(y57Var3.k) && !this.S4.D3());
                        this.p0.m();
                        N2();
                        z9 = D32;
                        arrayList = arrayList3;
                        z6 = K4;
                        z4 = z20;
                        j = 0;
                        z5 = false;
                        uri = null;
                        z12 = true;
                        z7 = z18;
                    }
                }
                jp6Var = clone2;
                z18 = z25;
                this.S4 = y57Var6;
                if (y57Var6 != null) {
                }
                boolean D322 = y57Var6.D3();
                K4 = y57.K4(y57Var6.k);
                if (y57Var6.q4()) {
                }
                if (this.B5 == 1) {
                }
                if (K4) {
                }
                this.s0.setVisibility(8);
                this.q0.setVisibility(8);
                this.A0.setVisibility(8);
                this.p0.Q(25, z24 && (y57Var3 = this.S4) != null && y57.R3(y57Var3.k) && !this.S4.D3());
                this.p0.m();
                N2();
                z9 = D322;
                arrayList = arrayList3;
                z6 = K4;
                z4 = z20;
                j = 0;
                z5 = false;
                uri = null;
                z12 = true;
                z7 = z18;
            }
            S1(z5, z12);
            ff8 ff8Var = this.c5;
            if (ff8Var != null) {
                if (this.m4 == 0) {
                    ff8Var.a.v0(z12, z12);
                } else {
                    this.p4 = ff8Var;
                }
            }
            ef8 ef8Var = this.d;
            y57 y57Var7 = this.S4;
            io5 io5Var3 = this.Y4;
            ff8 M = ef8Var.M(y57Var7, io5Var3 == null ? null : io5Var3.f, this.O4, false, false);
            this.c5 = M;
            if (M == null || M.s) {
                z14 = false;
            } else if (this.m4 == 0) {
                z14 = false;
                M.a.v0(false, true);
            } else {
                z14 = false;
                this.q4 = M;
            }
            kd8[] kd8VarArr = this.X0;
            if (!z7) {
                this.U5 = z14;
                this.W5 = 0.0f;
                this.X5 = 0.0f;
                this.b6 = 0.0f;
                this.c6 = 0.0f;
                float z1 = z1(true);
                this.d6 = z1;
                this.Z5 = z1;
                this.e6 = 0.0f;
                this.m6 = 0L;
                this.Q6 = z14;
                this.o6 = null;
                this.p6 = null;
                de8 de8Var = this.z2;
                if (de8Var != null) {
                    de8Var.setVisibility(4);
                }
                this.t6 = 0.0f;
                this.u6 = 0.0f;
                this.v6 = 1.0f;
                this.w6 = 0.0f;
                this.x6 = 0.0f;
                this.y6 = 0.0f;
                this.z6 = 0.0f;
                this.A6 = 0.0f;
                this.B6 = 0.0f;
                this.C6 = 0.0f;
                this.J6 = false;
                this.K6 = false;
                this.L6 = (byte) 0;
                this.M6 = (byte) 0;
                this.N6 = false;
                this.O6 = false;
                this.P6 = true;
                this.I6 = false;
                this.S6 = (byte) 0;
                if (this.B5 != 1) {
                    this.H6 = (this.s4 || (arrayList.isEmpty() && (strArr[0] == null || kd8VarArr[0].h == 0))) ? false : true;
                }
                I2(this.Z5);
                w1(false);
            }
            if (z9 && this.d2 == 11) {
                uri2 = null;
                z15 = false;
                z16 = false;
            } else {
                uri2 = uri;
                z15 = z9;
                z16 = z6;
            }
            if (!z16 || uri2 == null) {
                xe8Var = xe8Var2;
                jp6Var2 = jp6Var;
                z17 = z4;
            } else {
                this.Q3 = false;
                xe8Var = xe8Var2;
                jp6Var2 = jp6Var;
                z17 = z4;
                t1(null, uri2, (this.d2 == 1 && !(z15 && U0())) || (z15 && !U0()), false, xe8Var2.d, z15, j);
            }
            if (arrayList.isEmpty()) {
                xe8Var.a = null;
                xe8Var.c = null;
                xe8Var.d = null;
                xe8Var.e = null;
                xe8Var.b = null;
                xe8Var.f = null;
                xe8Var.g = 0L;
            }
            this.H4 = z16;
            this.I4 = z15;
            if (i2 == -1 || z3) {
                M1();
                for (int i10 = 0; i10 < 3; i10++) {
                    v(i10, false);
                }
            } else {
                v(0, false);
                int i11 = this.O4;
                ImageView[] imageViewArr = this.y3;
                if (i2 > i11) {
                    ImageReceiver imageReceiver = this.C4;
                    this.C4 = this.B4;
                    this.B4 = this.A4;
                    this.A4 = imageReceiver;
                    fi0 fi0Var = this.F4;
                    this.F4 = this.E4;
                    this.E4 = this.D4;
                    this.D4 = fi0Var;
                    lm[] lmVarArr = this.K8;
                    if (lmVarArr != null) {
                        lm lmVar = lmVarArr[0];
                        lmVarArr[0] = lmVarArr[1];
                        lmVarArr[1] = lmVarArr[2];
                        lmVarArr[2] = lmVar;
                    }
                    this.J4 = z17;
                    this.G1 = clone;
                    this.I1 = jp6Var2;
                    kd8 kd8Var = kd8VarArr[0];
                    kd8VarArr[0] = kd8VarArr[2];
                    kd8VarArr[2] = kd8Var;
                    ImageView imageView = imageViewArr[0];
                    ImageView imageView2 = imageViewArr[2];
                    imageViewArr[0] = imageView2;
                    imageViewArr[2] = imageView;
                    imageView2.setTranslationY(imageView.getTranslationY());
                    this.H1 = null;
                    O1(this.O4 - 1, this.y4);
                    O1(this.O4, this.x4);
                    O1(this.O4 + 1, this.z4);
                    N1(this.A4, this.O4 - 1, this.F1);
                    Integer num = this.B4.Z0;
                    if (num != null && num.equals(1)) {
                        N1(this.B4, this.O4, null);
                    }
                    C2();
                    v(1, false);
                    v(2, false);
                } else {
                    jp6 jp6Var5 = jp6Var2;
                    boolean z27 = z17;
                    if (i2 < i11) {
                        ImageReceiver imageReceiver2 = this.A4;
                        this.A4 = this.B4;
                        this.B4 = this.C4;
                        this.C4 = imageReceiver2;
                        fi0 fi0Var2 = this.D4;
                        this.D4 = this.E4;
                        this.E4 = this.F4;
                        this.F4 = fi0Var2;
                        lm[] lmVarArr2 = this.K8;
                        if (lmVarArr2 != null) {
                            lm lmVar2 = lmVarArr2[2];
                            c2 = 1;
                            lmVarArr2[2] = lmVarArr2[1];
                            c = 0;
                            lmVarArr2[1] = lmVarArr2[0];
                            lmVarArr2[0] = lmVar2;
                        } else {
                            c = 0;
                            c2 = 1;
                        }
                        this.G4 = z27;
                        this.F1 = clone;
                        this.H1 = jp6Var5;
                        kd8 kd8Var2 = kd8VarArr[c];
                        kd8VarArr[c] = kd8VarArr[c2];
                        kd8VarArr[c2] = kd8Var2;
                        ImageView imageView3 = imageViewArr[c];
                        ImageView imageView4 = imageViewArr[c2];
                        imageViewArr[c] = imageView4;
                        imageViewArr[c2] = imageView3;
                        imageView4.setTranslationY(imageView3.getTranslationY());
                        this.I1 = null;
                        O1(this.O4 - 1, this.y4);
                        O1(this.O4, this.x4);
                        O1(this.O4 + 1, this.z4);
                        N1(this.C4, this.O4 + 1, this.G1);
                        Integer num2 = this.B4.Z0;
                        if (num2 != null && num2.equals(1)) {
                            N1(this.B4, this.O4, null);
                        }
                        C2();
                        v(1, false);
                        v(2, false);
                    }
                }
                Bitmap bitmap = this.N4;
                if (bitmap != null) {
                    bitmap.recycle();
                    this.N4 = null;
                }
            }
            M();
            if (this.V1 != null) {
                ef8 ef8Var2 = this.d;
                long a = ef8Var2 != null ? ef8Var2.a() : 0L;
                if (a == 0 && (y57Var2 = this.S4) != null) {
                    a = y57.B0(y57Var2.k);
                }
                this.V1.setDialogId(a);
                pd8 pd8Var = this.W1;
                if (pd8Var != null) {
                    pd8Var.setDialogId(a);
                }
            }
            if (this.T0 != null) {
                ef8 ef8Var3 = this.d;
                long a2 = ef8Var3 != null ? ef8Var3.a() : 0L;
                if (a2 == 0 && (y57Var = this.S4) != null) {
                    a2 = y57.B0(y57Var.k);
                }
                mi3 mi3Var = this.T0;
                ef8 ef8Var4 = this.d;
                long M1 = (ef8Var4 == null || !ef8Var4.p() || this.d.v()) ? ce7.s1(this.U).M1(a2) : 0L;
                ef8 ef8Var5 = this.d;
                mi3Var.i(Math.max(1, ef8Var5 == null ? 1 : ef8Var5.G()), M1, true);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0111  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void L2() {
        eab eabVar;
        long j;
        String k;
        ArrayList arrayList;
        Uri uri;
        TLRPC.Document document;
        if (this.f0 != null) {
            bic bicVar = this.G2;
            if (bicVar == null || this.s1 || this.G8 || this.d2 != 0 || this.I4) {
                eabVar = null;
            } else {
                Uri uri2 = this.V4;
                byte b = 0;
                if (uri2 != null || this.U4 == null) {
                    j = 0;
                } else {
                    if (this.l7 == null) {
                        TLRPC.Document R = bicVar.R();
                        ArrayList arrayList2 = this.U4;
                        int size = arrayList2.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList2.get(i);
                            i++;
                            ArrayList arrayList3 = ((yhc) obj).d;
                            int size2 = arrayList3.size();
                            int i2 = 0;
                            while (i2 < size2) {
                                Object obj2 = arrayList3.get(i2);
                                i2++;
                                aic aicVar = (aic) obj2;
                                if (R == null || (uri = aicVar.d) == null || (document = aicVar.g) == null) {
                                    arrayList = arrayList2;
                                } else {
                                    arrayList = arrayList2;
                                    if (document.id == R.id) {
                                        this.l7 = uri;
                                        this.m7 = document.size;
                                    }
                                }
                                arrayList2 = arrayList;
                            }
                        }
                    }
                    j = 0;
                    uri2 = this.l7;
                    if (uri2 != null && "file".equals(uri2.getScheme()) && uri2.getPath() != null && this.m7 > 0 && new File(uri2.getPath()).length() < this.m7) {
                        yb8 yb8Var = this.n7;
                        gl.r(yb8Var);
                        gl.e3(yb8Var, 3000L);
                        uri2 = null;
                    }
                }
                String scheme = uri2 == null ? null : uri2.getScheme();
                if (!"file".equals(scheme) || uri2.getPath() == null) {
                    if ("tg".equals(scheme)) {
                        Long A = uri2 == null ? null : Utilities.A(uri2.getQueryParameter("size"));
                        if (A != null && A.longValue() > j) {
                            eabVar = new vn4(uri2, A, (byte) 26);
                            StringBuilder sb = new StringBuilder("captions: player video ");
                            if (eabVar == null) {
                                k = b00.i("heard from ", scheme);
                            } else {
                                StringBuilder sb2 = new StringBuilder("can't be heard (");
                                if (uri2 == null) {
                                    scheme = "no single file";
                                }
                                k = b00.k(sb2, scheme, ")");
                            }
                            ks2.x(sb, k, "Dictation");
                        }
                    }
                    eabVar = null;
                    StringBuilder sb3 = new StringBuilder("captions: player video ");
                    if (eabVar == null) {
                    }
                    ks2.x(sb3, k, "Dictation");
                } else {
                    File file = new File(uri2.getPath());
                    if (file.exists()) {
                        eabVar = new z9b(file.getAbsolutePath(), file, b);
                        StringBuilder sb32 = new StringBuilder("captions: player video ");
                        if (eabVar == null) {
                        }
                        ks2.x(sb32, k, "Dictation");
                    }
                    eabVar = null;
                    StringBuilder sb322 = new StringBuilder("captions: player video ");
                    if (eabVar == null) {
                    }
                    ks2.x(sb322, k, "Dictation");
                }
            }
            if (eabVar == null && this.k7 == null) {
                return;
            }
            cic cicVar = this.k7;
            if (cicVar == null) {
                cicVar = new cic(new tc8(this));
                this.k7 = cicVar;
            }
            cicVar.a(this.U, eabVar);
        }
    }

    public final void M() {
        if (this.B4.m() != null || this.f7.isEmpty() || this.d2 == 1) {
            return;
        }
        String str = this.B4.R;
        String str2 = this.w4;
        if (str2 == null || !str2.equals(str)) {
            this.v4 = (byte) 0;
            lo5 p = this.B4.p();
            int i = this.B4.V;
            if (str == null || p == null || p.c == null) {
                return;
            }
            Utilities.e.c(new a56((Object) this, (Object) p, i, (Object) str, (byte) 18));
        }
    }

    public final boolean M0(bf8 bf8Var) {
        if (bf8Var == null) {
            return false;
        }
        Object g = bf8Var.g();
        if (!(g instanceof y57)) {
            return false;
        }
        y57 y57Var = (y57) g;
        if (y57Var.k != null) {
            return ce7.s1(this.U).E2(y57.B0(y57Var.k)) || y57Var.k.noforwards || y57Var.y2();
        }
        return false;
    }

    public final void M1() {
        if (this.m4 == 0) {
            N1(this.B4, this.O4, null);
            O1(this.O4, this.x4);
            N1(this.C4, this.O4 + 1, this.G1);
            O1(this.O4 + 1, this.z4);
            N1(this.A4, this.O4 - 1, this.F1);
            O1(this.O4 - 1, this.y4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:188:0x0449  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void M2(int i, boolean z) {
        bic bicVar;
        y57 y57Var;
        jic jicVar;
        y57 y57Var2;
        StaticLayout[] staticLayoutArr;
        String str;
        sm4 sm4Var;
        float f;
        TLRPC.MessageMedia messageMedia;
        TLRPC.WebPage webPage;
        ne8 ne8Var;
        if (this.G2 != null || ((ne8Var = this.g0) != null && ne8Var.y)) {
            VideoAds videoAds = this.T4;
            if (videoAds != null) {
                videoAds.setWaitingPaused((z && i == 3) ? false : true);
            }
            ne8 ne8Var2 = this.g0;
            if (ne8Var2 != null && ne8Var2.y && !z) {
                t2(true, true);
            }
            ne8 ne8Var3 = this.g0;
            if (ne8Var3 != null && ne8Var3.y && i == 3 && z0() >= 10000 && this.b3 == null && this.c3 == null) {
                if (this.S4 != null) {
                    long z0 = z0() / 1000;
                    TLRPC.Message message = this.S4.k;
                    String str2 = (message == null || (messageMedia = message.media) == null || (webPage = messageMedia.webpage) == null) ? null : webPage.url;
                    if (!TextUtils.isEmpty(str2)) {
                        if (z0 >= 10) {
                            hf8 hf8Var = (hf8) f9.get(str2);
                            y57 y57Var3 = this.S4;
                            f = 0.999f;
                            if (y57Var3.c0 < 0.0f && hf8Var != null) {
                                float f2 = hf8Var.a;
                                if (f2 > 0.0f && f2 < 0.999f) {
                                    y57Var3.c0 = f2;
                                    this.q3.h(false, f2);
                                }
                            }
                            this.c3 = str2;
                        } else {
                            f = 0.999f;
                        }
                        if (z0 >= 300) {
                            if (this.S4.c0 < 0.0f) {
                                float f3 = org.telegram.messenger.a.b.getSharedPreferences("media_saved_pos", 0).getFloat(str2, -1.0f);
                                if (f3 > 0.0f && f3 < f) {
                                    this.S4.c0 = f3;
                                    this.q3.h(false, f3);
                                }
                            }
                            this.b3 = str2;
                        }
                    }
                }
                y57 y57Var4 = this.S4;
                if (y57Var4 != null) {
                    float f4 = y57Var4.c0;
                    if (f4 >= 0.0f) {
                        D1(f4);
                        this.S4.c0 = -1.0f;
                    }
                }
            }
            if (this.Q3) {
                if (i != 2 || !this.V2) {
                    boolean z2 = this.a3 != 0.0f || i == 2;
                    if (z2) {
                        gl.r(this.y2);
                    } else {
                        A1();
                    }
                    x2(z2, true);
                } else if (z) {
                    this.V2 = false;
                }
            }
            de8 de8Var = this.z2;
            if (de8Var != null) {
                de8Var.setKeepScreenOn((!z || i == 4 || i == 1) ? false : true);
            }
            if (!z || i == 4 || i == 1) {
                try {
                    this.E.getWindow().clearFlags(128);
                    this.h3 = false;
                } catch (Exception e) {
                    yc4.g(e, true);
                }
            } else {
                try {
                    this.E.getWindow().addFlags(128);
                    this.h3 = true;
                } catch (Exception e2) {
                    yc4.g(e2, true);
                }
            }
            if (i == 3 || i == 1) {
                y57 y57Var5 = this.S4;
                if (y57Var5 != null && (bicVar = this.G2) != null) {
                    this.s3.c(y57Var5, bicVar);
                }
                float f5 = this.a3;
                if (f5 != 0.0f) {
                    D1(f5);
                    this.a3 = 0.0f;
                    y57 y57Var6 = this.S4;
                    if (y57Var6 != null) {
                        tc4 H = tc4.H(y57Var6.K1);
                        TLRPC.Document F0 = this.S4.F0();
                        if (!H.U(F0, false) && !H.U(F0, true)) {
                            this.V2 = true;
                        }
                    }
                }
            }
            float f6 = 1.0f;
            if (i == 3) {
                de8 de8Var2 = this.z2;
                if (de8Var2 != null && de8Var2.getVisibility() != 0) {
                    this.z2.setVisibility(0);
                }
                if (!this.w0.isEnabled() && this.w0.getVisibility() == 0) {
                    this.s2 = true;
                    this.w0.setEnabled(true);
                    this.w0.animate().alpha(1.0f).setDuration(175L).withEndAction(null).start();
                }
                this.W2 = true;
                y57 y57Var7 = this.S4;
                if (y57Var7 != null && y57.K4(y57Var7.k)) {
                    gl.r(this.x2);
                    tc4.H(this.S4.K1).a0(this.S4.F0(), true, false);
                }
            } else if (i == 2 && z && (y57Var = this.S4) != null && y57.K4(y57Var.k)) {
                boolean z3 = this.W2;
                hd8 hd8Var = this.x2;
                if (z3) {
                    hd8Var.run();
                } else {
                    gl.e3(hd8Var, 1000L);
                }
            }
            bic bicVar2 = this.G2;
            if (bicVar2 == null ? this.g0.H : bicVar2.c0()) {
                if (i != 4) {
                    if (!this.P3) {
                        this.P3 = true;
                        this.X0[0].d(this.s1 ? -1 : 4, false, true);
                        kd8 kd8Var = this.X0[0];
                        if (!this.s1 && ((!J0() || this.X2) && ((this.Y2 && !this.X2) || !this.K))) {
                            f6 = 0.0f;
                        }
                        kd8Var.e(1, f6, false);
                        this.X2 = true;
                        gl.d3(this.h4);
                    }
                    I0();
                    jicVar = this.q3;
                    y57Var2 = this.S4;
                    long z02 = z0();
                    jicVar.getClass();
                    if (y57Var2 != null || z02 < 0) {
                        jicVar.F = null;
                        jicVar.J = -1;
                        jicVar.I = 0.0f;
                        staticLayoutArr = jicVar.K;
                        if (staticLayoutArr != null) {
                            staticLayoutArr[1] = null;
                            staticLayoutArr[0] = null;
                        }
                        jicVar.G = null;
                        jicVar.H = -1L;
                    } else {
                        CharSequence charSequence = y57Var2.z;
                        if (y57Var2.d5()) {
                            if (y57Var2.B == null && (str = y57Var2.k.media.webpage.description) != null) {
                                y57Var2.B = SpannableString.valueOf(str);
                                y57.h(y57Var2.N3(), y57Var2.B, false, 3, (int) z02, false);
                            }
                            charSequence = y57Var2.B;
                        }
                        if (charSequence != jicVar.G || jicVar.H != z02) {
                            jicVar.G = charSequence;
                            jicVar.H = z02;
                            if (charSequence instanceof Spanned) {
                                Spanned spanned = (Spanned) charSequence;
                                try {
                                    xac[] xacVarArr = (xac[]) spanned.getSpans(0, spanned.length(), xac.class);
                                    jicVar.F = new ArrayList();
                                    jicVar.I = 0.0f;
                                    if (jicVar.L == null) {
                                        TextPaint textPaint = new TextPaint(1);
                                        jicVar.L = textPaint;
                                        textPaint.setTextSize(gl.M(12.0f));
                                        jicVar.L.setColor(-1);
                                    }
                                    for (xac xacVar : xacVarArr) {
                                        if (xacVar != null && xacVar.getURL() != null && xacVar.d != null && xacVar.getURL().startsWith("video?")) {
                                            if (Utilities.z(xacVar.getURL().substring(6)).intValue() >= 0) {
                                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xacVar.d);
                                                yv3.l(spannableStringBuilder, jicVar.L.getFontMetricsInt(), false);
                                                jicVar.F.add(new Pair(Float.valueOf((r6.intValue() * 1000) / z02), spannableStringBuilder));
                                            }
                                        }
                                    }
                                    Collections.sort(jicVar.F, new spa((byte) 14));
                                } catch (Exception e3) {
                                    yc4.g(e3, true);
                                    jicVar.F = null;
                                    jicVar.J = -1;
                                    jicVar.I = 0.0f;
                                    StaticLayout[] staticLayoutArr2 = jicVar.K;
                                    if (staticLayoutArr2 != null) {
                                        staticLayoutArr2[1] = null;
                                        staticLayoutArr2[0] = null;
                                    }
                                }
                            } else {
                                jicVar.F = null;
                                jicVar.J = -1;
                                jicVar.I = 0.0f;
                                StaticLayout[] staticLayoutArr3 = jicVar.K;
                                if (staticLayoutArr3 != null) {
                                    staticLayoutArr3[1] = null;
                                    staticLayoutArr3[0] = null;
                                }
                            }
                        }
                    }
                    Q2();
                    gl.d3(new yb8(this, (byte) 10));
                }
            }
            if (this.P3 || i == 4) {
                if (this.t4 != 3) {
                    this.X0[0].e(1, 1.0f, i == 4);
                    kd8 kd8Var2 = this.X0[0];
                    kd8Var2.d(3, false, kd8Var2.m[1] > 0.0f);
                }
                this.P3 = false;
                gl.r(this.h4);
                if (i == 4) {
                    if (this.s1) {
                        ld8 ld8Var = this.X7;
                        if (!ld8Var.r) {
                            ld8Var.setProgress(ld8Var.getLeftProgress());
                            if (this.G8 || (this.t4 == 0 && this.W7.getVisibility() != 0)) {
                                D1(0.0f);
                            } else {
                                D1(this.X7.getLeftProgress());
                            }
                            this.H2 = false;
                            m();
                            if (this.d2 == 1 || this.t4 != 0 || this.n6 > 0) {
                                r1();
                            } else {
                                p1();
                            }
                            this.f0.invalidate();
                        }
                    } else {
                        this.q3.h(false, 0.0f);
                        this.r3.invalidate();
                        if (this.G8 || this.W7.getVisibility() != 0) {
                            D1(0.0f);
                        } else {
                            D1(this.X7.getLeftProgress());
                        }
                        this.H2 = false;
                        p1();
                        if (!this.K) {
                            t2(true, true);
                        }
                    }
                    og8 og8Var = this.U8;
                    if (og8Var != null) {
                        um4 um4Var = og8Var.e;
                        if (um4Var != null && (sm4Var = um4Var.q) != null) {
                            um4Var.K = true;
                            um4Var.L = 0.0f;
                            um4Var.M = 0.0f;
                            sm4Var.invalidate();
                            um4Var.s();
                            if (!um4Var.x) {
                                um4Var.x = true;
                                um4Var.q(true);
                                gl.r(um4Var.V);
                                um4Var.z = false;
                            }
                        }
                        og8Var.b.d();
                    }
                }
            }
            I0();
            jicVar = this.q3;
            y57Var2 = this.S4;
            long z022 = z0();
            jicVar.getClass();
            if (y57Var2 != null) {
            }
            jicVar.F = null;
            jicVar.J = -1;
            jicVar.I = 0.0f;
            staticLayoutArr = jicVar.K;
            if (staticLayoutArr != null) {
            }
            jicVar.G = null;
            jicVar.H = -1L;
            Q2();
            gl.d3(new yb8(this, (byte) 10));
        }
    }

    public final void N() {
        SharedPreferences.Editor edit = ce7.e1().edit();
        edit.putInt(String.format("compress_video_%d", Integer.valueOf(this.e8)), this.d8);
        edit.commit();
        S2();
        P2();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:385:0x0797  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x0804  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x0833  */
    /* JADX WARN: Removed duplicated region for block: B:431:0x07ba  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0361  */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v37, types: [org.telegram.tgnet.TLRPC$PhotoSize] */
    /* JADX WARN: Type inference failed for: r11v44 */
    /* JADX WARN: Type inference failed for: r11v45 */
    /* JADX WARN: Type inference failed for: r11v46 */
    /* JADX WARN: Type inference failed for: r24v4 */
    /* JADX WARN: Type inference failed for: r24v6 */
    /* JADX WARN: Type inference failed for: r24v7 */
    /* JADX WARN: Type inference failed for: r24v8 */
    /* JADX WARN: Type inference failed for: r2v68, types: [org.telegram.tgnet.TLRPC$Photo] */
    /* JADX WARN: Type inference failed for: r7v32 */
    /* JADX WARN: Type inference failed for: r7v34 */
    /* JADX WARN: Type inference failed for: r7v35 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void N1(ImageReceiver imageReceiver, int i, d43 d43Var) {
        y57 y57Var;
        TLRPC.PhotoSize photoSize;
        TLObject tLObject;
        int i2;
        boolean z;
        boolean z2;
        long[] jArr;
        io5 io5Var;
        Object obj;
        ?? r24;
        BitmapDrawable bitmapDrawable;
        io5 io5Var2;
        io5 io5Var3;
        boolean z3;
        TLRPC.Photo photo;
        BitmapDrawable bitmapDrawable2;
        io5 io5Var4;
        km kmVar;
        km kmVar2;
        TLRPC.PhotoSize photoSize2;
        BitmapDrawable bitmapDrawable3;
        io5 io5Var5;
        String str;
        g0d g0dVar;
        io5 io5Var6;
        ?? r11;
        jp6 jp6Var;
        TLObject tLObject2;
        String str2;
        int i3;
        boolean z4;
        long j;
        TLRPC.Document document;
        String str3;
        TLRPC.PhotoSize photoSize3;
        ?? r7;
        TLRPC.Document document2;
        TLObject tLObject3;
        io5 io5Var7;
        TLRPC.Document document3;
        long j2;
        io5 io5Var8;
        TLObject tLObject4;
        io5 io5Var9;
        io5 io5Var10;
        TLRPC.Document document4;
        jp6 jp6Var2;
        boolean z5;
        Drawable drawable;
        Activity activity;
        Drawable drawable2;
        Drawable drawable3;
        Activity activity2;
        boolean z6;
        jp6 jp6Var3;
        ImageReceiver imageReceiver2;
        io5 io5Var11;
        io5 io5Var12;
        io5 io5Var13;
        Object obj2;
        BitmapDrawable bitmapDrawable4;
        String str4;
        imageReceiver.o0(0, 0, false);
        ArrayList arrayList = this.d7;
        TLRPC.Document document5 = null;
        document5 = null;
        if (!arrayList.isEmpty()) {
            if (i < 0 || i >= arrayList.size()) {
                return;
            }
            arrayList.get(i);
            gl.Z0(false);
            lo5 lo5Var = this.i5;
            if (lo5Var == null || imageReceiver != this.B4) {
                lo5Var = null;
            }
            if (lo5Var == null) {
                lo5Var = this.d.k(i);
            }
            z0a z0aVar = (z0a) arrayList.get(i);
            long j3 = z0aVar.b.size;
            io5 io5Var14 = new io5();
            io5Var14.h = z0aVar;
            imageReceiver.Z(io5Var14, "d", null, null, lo5Var != null ? new BitmapDrawable(lo5Var.c) : null, j3, null, null, 0);
            return;
        }
        ArrayList arrayList2 = this.f7;
        if (arrayList2.isEmpty()) {
            bf8 bf8Var = this.i7;
            if (bf8Var != null) {
                int[] iArr = new int[1];
                TLObject d = bf8Var.d(i);
                TLRPC.PhotoSize f = this.i7.f(d, iArr);
                if (f == null) {
                    if (iArr[0] == 0) {
                        imageReceiver.g0(null);
                        return;
                    } else {
                        imageReceiver.g0(this.E.getResources().getDrawable(R.drawable.transparent));
                        return;
                    }
                }
                if (!(d instanceof TLRPC.Photo)) {
                    if (!this.i7.a(i) && !this.i7.e(i)) {
                        if (imageReceiver != this.B4 || (kmVar2 = this.k2) == null) {
                            return;
                        }
                        imageReceiver.g0(kmVar2);
                        this.k2.f(this.f0);
                        return;
                    }
                    if (f.location instanceof TLRPC.TL_fileLocationUnavailable) {
                        imageReceiver.g0(this.E.getResources().getDrawable(R.drawable.photoview_placeholder));
                        return;
                    }
                    lo5 lo5Var2 = this.i5;
                    if (lo5Var2 == null || imageReceiver != this.B4) {
                        lo5Var2 = null;
                    }
                    imageReceiver.Z(null, null, lo5Var2 == null ? io5.c(f, (TLRPC.Document) d) : null, "b", lo5Var2 != null ? new BitmapDrawable(lo5Var2.c) : null, 0L, null, this.i7.g(), 1);
                    return;
                }
                TLRPC.Photo photo2 = (TLRPC.Photo) d;
                lo5 lo5Var3 = this.i5;
                if (lo5Var3 == null || imageReceiver != this.B4) {
                    lo5Var3 = null;
                }
                if (iArr[0] == 0) {
                    iArr[0] = -1;
                }
                if ((vq3.q(this.U).l() & 1) != 0 || this.O4 == i) {
                    photoSize2 = null;
                } else {
                    tc4.H(this.U);
                    photoSize2 = null;
                    if (!tc4.K(f, null, true, true).exists()) {
                        r13 = false;
                    }
                }
                if (lo5Var3 == null) {
                    io5Var5 = io5.i(tc4.x(photo2.sizes, 80, false, photoSize2, false), photo2);
                    bitmapDrawable3 = null;
                } else {
                    bitmapDrawable3 = new BitmapDrawable(lo5Var3.c);
                    io5Var5 = null;
                }
                imageReceiver.Z(r13 ? io5.i(f, photo2) : null, null, io5Var5, "b", bitmapDrawable3, iArr[0], null, this.i7.g(), 1);
                imageReceiver.Z0 = r13 ? null : 1;
                return;
            }
            ArrayList arrayList3 = this.X6;
            if (arrayList3.isEmpty() || i < 0 || i >= arrayList3.size()) {
                y57Var = null;
            } else {
                y57 y57Var2 = (y57) arrayList3.get(i);
                imageReceiver.H0 = true;
                y57Var = y57Var2;
            }
            if (y57Var != null) {
                int i4 = y57Var.K1;
                if (!TextUtils.isEmpty(ce7.s1(i4).E1(y57Var.k.restriction_reason))) {
                    imageReceiver.g0(this.E.getResources().getDrawable(R.drawable.photoview_placeholder));
                    return;
                }
                if (y57.K4(y57Var.k)) {
                    ArrayList arrayList4 = y57Var.p0;
                    if (arrayList4 == null || arrayList4.isEmpty()) {
                        imageReceiver.g0(this.E.getResources().getDrawable(R.drawable.photoview_placeholder));
                        return;
                    }
                    lo5 lo5Var4 = this.i5;
                    if (lo5Var4 == null || imageReceiver != this.B4) {
                        lo5Var4 = null;
                    }
                    TLRPC.PhotoSize x = tc4.x(y57Var.p0, ep7.q5, false, null, false);
                    if (y57Var.D3()) {
                        imageReceiver.G0 = true;
                        imageReceiver.Z(p0(i, null), null, lo5Var4 == null ? io5.f(x, y57Var.n0) : null, "b", lo5Var4 != null ? new BitmapDrawable(lo5Var4.c) : null, 0L, null, y57Var, 1);
                    } else {
                        imageReceiver.G0 = x.w < 100 && x.h < 100;
                        imageReceiver.Z(null, null, lo5Var4 == null ? io5.f(x, y57Var.n0) : null, "b", lo5Var4 != null ? new BitmapDrawable(lo5Var4.c) : null, 0L, null, y57Var, 1);
                    }
                    lo5 lo5Var5 = this.i5;
                    if (lo5Var5 != null) {
                        imageReceiver.o0(lo5Var5.e, 0, false);
                        return;
                    }
                    return;
                }
                if (imageReceiver == this.B4 && (kmVar = this.k2) != null) {
                    kmVar.f(this.f0);
                    imageReceiver.g0(this.k2);
                    return;
                }
                if (this.B5 == 1) {
                    if (y57Var.x()) {
                        TLRPC.Document F0 = y57Var.F0();
                        imageReceiver.G0 = true;
                        lo5 lo5Var6 = this.i5;
                        if (lo5Var6 == null || imageReceiver != this.B4) {
                            lo5Var6 = null;
                        }
                        int i5 = (int) (2048.0f / gl.p);
                        if ((vq3.q(this.U).l() & 8) == 0 && this.O4 != i) {
                            tc4.H(this.U);
                            if (!tc4.J(F0).exists()) {
                                r13 = false;
                            }
                        }
                        if (lo5Var6 == null) {
                            io5Var4 = io5.c(tc4.x(y57Var.p0, 100, false, null, false), F0);
                            bitmapDrawable2 = null;
                        } else {
                            bitmapDrawable2 = new BitmapDrawable(lo5Var6.c);
                            io5Var4 = null;
                        }
                        io5 b = r13 ? io5.b(F0) : null;
                        Locale locale = Locale.US;
                        imageReceiver.Z(b, me4.m(i5, i5, "_"), io5Var4, "b", bitmapDrawable2, F0.size, null, y57Var, 0);
                        imageReceiver.Z0 = r13 ? null : 1;
                        return;
                    }
                    Activity activity3 = this.E;
                    af8 af8Var = this.f0;
                    ew7 ew7Var = new ew7();
                    ew7Var.a = 0L;
                    ew7Var.b = 0.0f;
                    ew7Var.c = 0.0f;
                    ew7Var.d = 0L;
                    ew7Var.e = 0.0f;
                    ew7Var.f = 1.0f;
                    TextPaint textPaint = ew7.K;
                    textPaint.setTextSize(gl.M(14.0f));
                    TextPaint textPaint2 = ew7.L;
                    textPaint2.setTextSize(gl.M(19.0f));
                    ew7.M.setTextSize(gl.M(15.0f));
                    ew7.N.setTextSize(gl.M(15.0f));
                    ew7.O.setTextSize(gl.M(15.0f));
                    ew7.P.setTextSize(gl.M(15.0f));
                    ew7.J.setStrokeWidth(gl.M(2.0f));
                    ew7Var.n = af8Var;
                    ew7Var.r = y57Var;
                    ew7Var.s = vq3.q(i4).k();
                    TLRPC.Document F02 = y57Var.F0();
                    if (F02 != null) {
                        String C = tc4.C(y57Var.F0());
                        ew7Var.F = C;
                        if (TextUtils.isEmpty(C)) {
                            C = "name";
                            ew7Var.F = "name";
                        }
                        int lastIndexOf = C.lastIndexOf(46);
                        String upperCase = lastIndexOf == -1 ? "" : C.substring(lastIndexOf + 1).toUpperCase();
                        ew7Var.E = upperCase;
                        if (((int) Math.ceil(textPaint.measureText(upperCase))) > gl.M(40.0f)) {
                            ew7Var.E = TextUtils.ellipsize(upperCase, textPaint, gl.M(40.0f), TextUtils.TruncateAt.END).toString();
                        }
                        Resources resources = activity3.getResources();
                        String str5 = y57Var.F0().mime_type;
                        ew7Var.y = resources.getDrawable(gl.m1(C, true)).mutate();
                        ew7Var.G = gl.j0(F02.size, false, false);
                        if (((int) Math.ceil(textPaint2.measureText(C))) > gl.M(320.0f)) {
                            ew7Var.F = TextUtils.ellipsize(C, textPaint2, gl.M(320.0f), TextUtils.TruncateAt.END).toString();
                        }
                    }
                    ew7Var.a();
                    imageReceiver.g0(ew7Var);
                    return;
                }
            }
            long[] jArr2 = new long[1];
            io5 p0 = p0(i, jArr2);
            TLObject m0 = m0(i, jArr2);
            imageReceiver.G0 = true;
            if (p0 == null) {
                if (jArr2[0] == 0) {
                    imageReceiver.g0(null);
                    return;
                } else {
                    imageReceiver.g0(this.E.getResources().getDrawable(R.drawable.photoview_placeholder));
                    return;
                }
            }
            lo5 lo5Var7 = this.i5;
            if (lo5Var7 == null || imageReceiver != this.B4) {
                lo5Var7 = null;
            }
            if (jArr2[0] == 0) {
                jArr2[0] = -1;
            }
            if (y57Var != null) {
                photoSize = tc4.x(y57Var.p0, 100, false, null, false);
                tLObject = y57Var.n0;
            } else {
                photoSize = null;
                tLObject = null;
            }
            if (photoSize != null && photoSize == m0) {
                photoSize = null;
            }
            if (photoSize == null && (photo = p0.l) != null && photo.sizes != null) {
                int i6 = 0;
                while (true) {
                    if (i6 >= p0.l.sizes.size()) {
                        break;
                    }
                    if (p0.l.sizes.get(i6) instanceof TLRPC.TL_photoStrippedSize) {
                        photoSize = p0.l.sizes.get(i6);
                        tLObject = p0.l;
                        break;
                    }
                    i6++;
                }
            }
            if (y57Var == null || !y57Var.Y4()) {
                z3 = false;
                if (this.y5 == 0) {
                    z3 = false;
                    if (!this.A5) {
                        i2 = 0;
                        z = false;
                        if (y57Var != null) {
                            z2 = z;
                            long j4 = this.y5;
                            if (j4 != 0) {
                                int i7 = this.U;
                                obj = j4 > 0 ? ce7.s1(i7).X1(Long.valueOf(this.y5)) : ce7.s1(i7).M0(Long.valueOf(-this.y5));
                                if (tLObject != null) {
                                    obj = tLObject;
                                }
                                if (lo5Var7 == null && (photoSize instanceof TLRPC.TL_photoStrippedSize)) {
                                    lo5Var7 = new lo5(ho5.B("b", photoSize.bytes));
                                }
                                jArr = jArr2;
                                io5Var = null;
                                r24 = z2;
                            } else {
                                jArr = jArr2;
                                io5Var = null;
                                obj = null;
                                r24 = z2;
                            }
                        } else if (this.B5 == 5) {
                            TLRPC.Document F03 = y57Var.F0();
                            r24 = z;
                            TLRPC.VideoSize J0 = y57.J0(F03);
                            y57 y57Var3 = y57Var;
                            jArr = jArr2;
                            io5Var = J0 != null ? io5.d(J0, F03) : null;
                            obj = y57Var3;
                        } else {
                            z2 = z;
                            obj = y57Var;
                            jArr = jArr2;
                            io5Var = null;
                            r24 = z2;
                        }
                        if (io5Var == null) {
                            imageReceiver.Y(p0, this.B5 == 5 ? "g" : null, io5Var, null, lo5Var7 == null ? io5.f(photoSize, tLObject) : null, "b", lo5Var7 != null ? new BitmapDrawable(lo5Var7.c) : null, jArr[r24], null, obj, i2);
                            imageReceiver.u0 = true;
                            return;
                        }
                        Object obj3 = obj;
                        long[] jArr3 = jArr;
                        String str6 = (this.y5 == 0 || p0.p != 2) ? null : "g";
                        boolean z7 = true;
                        if ((vq3.q(this.U).l() & 1) == 0 && this.O4 != i) {
                            tc4.H(this.U);
                            if (!tc4.J(m0).exists()) {
                                z7 = r24;
                            }
                        }
                        if (lo5Var7 == null) {
                            io5Var2 = p0;
                            io5Var3 = io5.f(photoSize, tLObject);
                            bitmapDrawable = null;
                        } else {
                            bitmapDrawable = new BitmapDrawable(lo5Var7.c);
                            io5Var2 = p0;
                            io5Var3 = null;
                        }
                        imageReceiver.Z(z7 ? io5Var2 : null, str6, io5Var3, "b", bitmapDrawable, jArr3[r24], null, obj3, i2);
                        imageReceiver.Z0 = z7 ? null : 1;
                        return;
                    }
                }
            } else {
                z3 = false;
            }
            i2 = 1;
            z = z3;
            if (y57Var != null) {
            }
            if (io5Var == null) {
            }
        } else {
            if (i < 0 || i >= arrayList2.size()) {
                imageReceiver.g0(null);
                return;
            }
            Object obj4 = arrayList2.get(i);
            int Z0 = (int) (gl.Z0(false) / gl.p);
            lo5 lo5Var8 = this.i5;
            if (lo5Var8 == null || imageReceiver != this.B4) {
                lo5Var8 = null;
            }
            if (lo5Var8 == null) {
                lo5Var8 = this.d.k(i);
            }
            if (obj4 instanceof rp6) {
                rp6 rp6Var = (rp6) obj4;
                String str7 = rp6Var.I;
                jp6 jp6Var4 = rp6Var.A;
                boolean z8 = rp6Var.b;
                if (!z8 || rp6Var.d()) {
                    String str8 = rp6Var.i;
                    if (str8 != null) {
                        str7 = str8;
                    } else {
                        imageReceiver.o0(rp6Var.J, rp6Var.K, false);
                    }
                    Locale locale2 = Locale.US;
                    str = me4.m(Z0, Z0, "_");
                    str4 = str7;
                } else {
                    str4 = rp6Var.c;
                    if (str4 == null) {
                        str4 = "vthumb://" + rp6Var.C + ":" + str7;
                    } else if (this.l5) {
                        Bitmap decodeFile = BitmapFactory.decodeFile(str4);
                        if (decodeFile != null) {
                            lo5Var8 = new lo5(decodeFile);
                            rp6Var.c = null;
                        }
                        str = null;
                        str4 = null;
                    }
                    str = null;
                }
                g0dVar = null;
                io5Var6 = null;
                z4 = z8;
                i3 = 0;
                str2 = str4;
                j = 0;
                jp6Var = jp6Var4;
                r11 = 0;
                tLObject2 = null;
            } else {
                String str9 = "d";
                if (obj4 instanceof TLRPC.BotInlineResult) {
                    TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj4;
                    if (botInlineResult.type.equals(MediaStreamTrack.VIDEO_TRACK_KIND) || y57.J4(botInlineResult.document)) {
                        TLRPC.Document document6 = botInlineResult.document;
                        if (document6 != null) {
                            TLObject x2 = tc4.x(document6.thumbs, 90, false, null, false);
                            document2 = botInlineResult.document;
                            tLObject3 = x2;
                            str = null;
                            g0dVar = null;
                            io5Var7 = null;
                            document3 = null;
                            j2 = 0;
                            io5Var9 = io5Var7;
                            tLObject4 = tLObject3;
                            z4 = false;
                            TLRPC.Document document7 = document3;
                            tLObject2 = document2;
                            j = j2;
                            str2 = null;
                            i3 = 1;
                            jp6Var = null;
                            document5 = document7;
                            io5Var6 = io5Var9;
                            r11 = tLObject4;
                        } else {
                            TLRPC.WebDocument webDocument = botInlineResult.thumb;
                            if (webDocument instanceof TLRPC.TL_webDocument) {
                                g0dVar = g0d.c(webDocument);
                                str = null;
                                r7 = null;
                                document2 = r7;
                                io5Var8 = r7;
                                TLRPC.Document document8 = document2;
                                document3 = document8;
                                io5Var7 = io5Var8;
                                tLObject3 = document8;
                                j2 = 0;
                                io5Var9 = io5Var7;
                                tLObject4 = tLObject3;
                                z4 = false;
                                TLRPC.Document document72 = document3;
                                tLObject2 = document2;
                                j = j2;
                                str2 = null;
                                i3 = 1;
                                jp6Var = null;
                                document5 = document72;
                                io5Var6 = io5Var9;
                                r11 = tLObject4;
                            }
                        }
                    } else {
                        if (!botInlineResult.type.equals("gif") || (document4 = botInlineResult.document) == null) {
                            TLRPC.Photo photo3 = botInlineResult.photo;
                            if (photo3 != null) {
                                TLRPC.PhotoSize x3 = tc4.x(photo3.sizes, gl.Z0(false), false, null, false);
                                ?? r2 = botInlineResult.photo;
                                long j5 = x3.size;
                                Locale locale3 = Locale.US;
                                j2 = j5;
                                document3 = null;
                                document2 = r2;
                                tLObject4 = x3;
                                str = me4.m(Z0, Z0, "_");
                                g0dVar = null;
                                io5Var9 = null;
                            } else if (botInlineResult.content instanceof TLRPC.TL_webDocument) {
                                if (botInlineResult.type.equals("gif")) {
                                    TLRPC.WebDocument webDocument2 = botInlineResult.thumb;
                                    if ((webDocument2 instanceof TLRPC.TL_webDocument) && "video/mp4".equals(webDocument2.mime_type)) {
                                        io5Var10 = io5.p(g0d.c(botInlineResult.thumb));
                                        String str10 = str9;
                                        g0dVar = g0d.c(botInlineResult.content);
                                        str = str10;
                                        document2 = null;
                                        io5Var8 = io5Var10;
                                        TLRPC.Document document82 = document2;
                                        document3 = document82;
                                        io5Var7 = io5Var8;
                                        tLObject3 = document82;
                                        j2 = 0;
                                        io5Var9 = io5Var7;
                                        tLObject4 = tLObject3;
                                    }
                                } else {
                                    Locale locale4 = Locale.US;
                                    str9 = me4.m(Z0, Z0, "_");
                                }
                                io5Var10 = null;
                                String str102 = str9;
                                g0dVar = g0d.c(botInlineResult.content);
                                str = str102;
                                document2 = null;
                                io5Var8 = io5Var10;
                                TLRPC.Document document822 = document2;
                                document3 = document822;
                                io5Var7 = io5Var8;
                                tLObject3 = document822;
                                j2 = 0;
                                io5Var9 = io5Var7;
                                tLObject4 = tLObject3;
                            }
                        } else {
                            long j6 = document4.size;
                            TLRPC.VideoSize J02 = y57.J0(document4);
                            document3 = document4;
                            j2 = j6;
                            document2 = null;
                            tLObject4 = null;
                            io5Var9 = J02 != null ? io5.d(J02, document4) : null;
                            str = "d";
                            g0dVar = null;
                        }
                        z4 = false;
                        TLRPC.Document document722 = document3;
                        tLObject2 = document2;
                        j = j2;
                        str2 = null;
                        i3 = 1;
                        jp6Var = null;
                        document5 = document722;
                        io5Var6 = io5Var9;
                        r11 = tLObject4;
                    }
                    str = null;
                    g0dVar = null;
                    r7 = null;
                    document2 = r7;
                    io5Var8 = r7;
                    TLRPC.Document document8222 = document2;
                    document3 = document8222;
                    io5Var7 = io5Var8;
                    tLObject3 = document8222;
                    j2 = 0;
                    io5Var9 = io5Var7;
                    tLObject4 = tLObject3;
                    z4 = false;
                    TLRPC.Document document7222 = document3;
                    tLObject2 = document2;
                    j = j2;
                    str2 = null;
                    i3 = 1;
                    jp6Var = null;
                    document5 = document7222;
                    io5Var6 = io5Var9;
                    r11 = tLObject4;
                } else if (obj4 instanceof vp6) {
                    vp6 vp6Var = (vp6) obj4;
                    TLRPC.PhotoSize photoSize4 = vp6Var.L;
                    if (photoSize4 != null) {
                        tLObject2 = vp6Var.K;
                        j = photoSize4.size;
                        photoSize3 = photoSize4;
                        document = null;
                        str3 = null;
                    } else {
                        String str11 = vp6Var.i;
                        if (str11 != null) {
                            str3 = str11;
                            document = null;
                            photoSize3 = null;
                            tLObject2 = null;
                            j = 0;
                        } else {
                            document = vp6Var.J;
                            if (document != null) {
                                j = document.size;
                                photoSize3 = null;
                                tLObject2 = null;
                                str3 = null;
                            } else {
                                String str12 = vp6Var.C;
                                j = vp6Var.G;
                                str3 = str12;
                                document = null;
                                photoSize3 = null;
                                tLObject2 = null;
                            }
                        }
                    }
                    z4 = false;
                    str2 = str3;
                    i3 = 1;
                    jp6Var = vp6Var.A;
                    str = "d";
                    g0dVar = null;
                    document5 = document;
                    io5Var6 = null;
                    r11 = photoSize3;
                } else {
                    str = null;
                    g0dVar = null;
                    io5Var6 = null;
                    r11 = 0;
                    jp6Var = null;
                    tLObject2 = null;
                    str2 = null;
                    i3 = 0;
                    z4 = false;
                    j = 0;
                }
            }
            if (document5 != null) {
                TLRPC.PhotoSize x4 = tc4.x(document5.thumbs, 90, false, null, false);
                if (io5Var6 != null) {
                    io5 b2 = io5.b(document5);
                    if (lo5Var8 == null) {
                        io5Var12 = io5.c(x4, document5);
                        io5Var11 = b2;
                    } else {
                        io5Var11 = b2;
                        io5Var12 = null;
                    }
                    Locale locale5 = Locale.US;
                    io5 io5Var15 = io5Var6;
                    String m = me4.m(Z0, Z0, "_");
                    if (lo5Var8 != null) {
                        BitmapDrawable bitmapDrawable5 = new BitmapDrawable(lo5Var8.c);
                        io5Var13 = io5Var15;
                        obj2 = obj4;
                        bitmapDrawable4 = bitmapDrawable5;
                    } else {
                        io5Var13 = io5Var15;
                        obj2 = obj4;
                        bitmapDrawable4 = null;
                    }
                    jp6Var2 = jp6Var;
                    imageReceiver.Y(io5Var11, "d", io5Var13, null, io5Var12, m, bitmapDrawable4, j, null, obj2, i3);
                } else {
                    long j7 = j;
                    jp6Var2 = jp6Var;
                    int i8 = i3;
                    io5 b3 = io5.b(document5);
                    io5 c = lo5Var8 == null ? io5.c(x4, document5) : null;
                    Locale locale6 = Locale.US;
                    imageReceiver.Z(b3, "d", c, me4.m(Z0, Z0, "_"), lo5Var8 != null ? new BitmapDrawable(lo5Var8.c) : null, j7, null, obj4, i8);
                }
            } else {
                jp6 jp6Var5 = jp6Var;
                int i10 = i3;
                if (r11 == 0) {
                    jp6Var2 = jp6Var5;
                    String str13 = str;
                    if (g0dVar == null) {
                        z5 = z4;
                        if (lo5Var8 != null) {
                            drawable2 = new BitmapDrawable(lo5Var8.c);
                        } else if (!z5 || (activity = this.E) == null) {
                            drawable = null;
                            imageReceiver.e0(str2, str13, drawable, null, j);
                        } else {
                            drawable2 = activity.getResources().getDrawable(R.drawable.nophotos);
                        }
                        drawable = drawable2;
                        imageReceiver.e0(str2, str13, drawable, null, j);
                    } else if (io5Var6 != null) {
                        imageReceiver.a0(io5.p(g0dVar), str13, io5Var6, null, null, obj4, i10);
                    } else {
                        io5 p = io5.p(g0dVar);
                        if (lo5Var8 != null) {
                            drawable3 = new BitmapDrawable(lo5Var8.c);
                            z5 = z4;
                        } else {
                            z5 = z4;
                            drawable3 = (!z5 || (activity2 = this.E) == null) ? null : activity2.getResources().getDrawable(R.drawable.nophotos);
                        }
                        imageReceiver.d0(p, str13, drawable3, null, obj4, i10);
                    }
                    if (d43Var != null) {
                        z6 = z5;
                        jp6Var3 = jp6Var2;
                        imageReceiver2 = imageReceiver;
                    } else if (jp6Var2 != null) {
                        float f2 = jp6Var2.a;
                        float f3 = jp6Var2.b;
                        float f4 = jp6Var2.d;
                        int i11 = jp6Var2.k;
                        float f5 = jp6Var2.c;
                        float f6 = jp6Var2.e;
                        float f7 = jp6Var2.f;
                        boolean z9 = jp6Var2.l;
                        z6 = z5;
                        jp6Var3 = jp6Var2;
                        imageReceiver2 = imageReceiver;
                        d43Var.b(true, f2, f3, f4, i11, f5, 1.0f, 1.0f, f6, f7, 0.0f, 0.0f, z9);
                    } else {
                        z6 = z5;
                        jp6Var3 = jp6Var2;
                        imageReceiver2 = imageReceiver;
                        d43Var.a = false;
                    }
                    if (imageReceiver2 != this.A4) {
                        this.H1 = jp6Var3;
                        this.G4 = z6;
                        return;
                    }
                    jp6 jp6Var6 = jp6Var3;
                    boolean z10 = z6;
                    if (imageReceiver2 == this.C4) {
                        this.I1 = jp6Var6;
                        this.J4 = z10;
                        return;
                    }
                    return;
                }
                io5 f8 = io5.f(r11, tLObject2);
                jp6Var2 = jp6Var5;
                imageReceiver.c0(f8, str, lo5Var8 != null ? new BitmapDrawable(lo5Var8.c) : null, j, null, obj4, i10);
            }
            z5 = z4;
            if (d43Var != null) {
            }
            if (imageReceiver2 != this.A4) {
            }
        }
    }

    public final void N2() {
        yhc yhcVar;
        int i;
        int i2;
        String str;
        yhc yhcVar2;
        yhc Z;
        String str2;
        ArrayList arrayList;
        String str3;
        String str4;
        String str5;
        y57 y57Var;
        bic bicVar;
        yhc yhcVar3;
        int i3;
        yhc yhcVar4;
        String str6;
        String str7;
        if (this.l7 == null && this.V4 == null && this.U4 != null) {
            L2();
        }
        bic bicVar2 = this.G2;
        String str8 = "";
        if (bicVar2 == null || bicVar2.Y() <= 1) {
            this.y0.setVisibility(8);
            this.J0.setVisibility(0);
            this.u0.setRightIcon(0);
            this.x0.g.t("", true, true);
            this.t7 = -1;
            return;
        }
        this.u0.setRightIcon(R.drawable.msg_arrowright);
        this.J0.setVisibility(8);
        this.y0.setVisibility(0);
        bic bicVar3 = this.G2;
        int T = bicVar3.T();
        yhc Z2 = (T < 0 || T >= bicVar3.Y()) ? null : bicVar3.Z(T);
        int T2 = this.G2.T();
        int Y = this.G2.Y() + 1;
        ArrayList arrayList2 = this.z0;
        String str9 = ", ";
        String str10 = "\n";
        String str11 = "x";
        if (Y != arrayList2.size()) {
            this.y0.removeAllViews();
            arrayList2.clear();
            TextView textView = new TextView(this.F);
            textView.setText(sc6.M0(2131746172, null));
            textView.setTypeface(gl.o());
            textView.setPadding(gl.M(16.0f), gl.M(9.0f), gl.M(16.0f), gl.M(8.0f));
            textView.setTextSize(1, 14.0f);
            int i4 = -1;
            textView.setTextColor(-1);
            this.y0.addView(textView, que.o(-1, -2));
            final int i5 = -1;
            while (i5 < this.G2.Y()) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (i5 == i4) {
                    spannableStringBuilder.append((CharSequence) sc6.M0(2131746174, null));
                    if (i5 != this.G2.e0 || Z2 == null) {
                        yhcVar3 = Z2;
                        i3 = T2;
                        yhcVar4 = null;
                    } else {
                        spannableStringBuilder.append((CharSequence) " ");
                        int length = spannableStringBuilder.length();
                        if (kha.N0) {
                            spannableStringBuilder.append((CharSequence) Integer.toString(Z2.b)).append((CharSequence) "x").append((CharSequence) Integer.toString(Z2.c));
                        } else {
                            spannableStringBuilder.append((CharSequence) String.valueOf(Z2.b())).append((CharSequence) "p");
                        }
                        yhcVar3 = Z2;
                        i3 = T2;
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(pqb.p1(0.5f, -1)), length, spannableStringBuilder.length(), 33);
                        yhcVar4 = yhcVar3;
                    }
                } else {
                    yhcVar3 = Z2;
                    i3 = T2;
                    yhc Z3 = this.G2.Z(i5);
                    if (Z3.a) {
                        spannableStringBuilder.append((CharSequence) sc6.M0(2131746171, null));
                    } else if (Z3.b() >= 2000) {
                        spannableStringBuilder.append((CharSequence) sc6.M0(2131746181, null));
                    } else if (Z3.b() >= 1400) {
                        spannableStringBuilder.append((CharSequence) sc6.M0(2131746183, null));
                    } else if (Z3.b() >= 1000) {
                        spannableStringBuilder.append((CharSequence) sc6.M0(2131746186, null));
                    } else if (Z3.b() >= 700) {
                        spannableStringBuilder.append((CharSequence) sc6.M0(2131746176, null));
                    } else if (Z3.b() >= 400) {
                        spannableStringBuilder.append((CharSequence) sc6.M0(2131746177, null));
                    } else if (Z3.b() >= 340) {
                        spannableStringBuilder.append((CharSequence) sc6.M0(2131746178, null));
                    } else if (Z3.b() >= 200) {
                        spannableStringBuilder.append((CharSequence) sc6.M0(2131746179, null));
                    } else {
                        spannableStringBuilder.append((CharSequence) sc6.M0(2131746184, null));
                    }
                    spannableStringBuilder.append((CharSequence) " ");
                    int length2 = spannableStringBuilder.length();
                    if (kha.N0) {
                        spannableStringBuilder.append((CharSequence) Integer.toString(Z3.b)).append((CharSequence) "x").append((CharSequence) Integer.toString(Z3.c));
                    } else {
                        spannableStringBuilder.append((CharSequence) String.valueOf(Z3.b())).append((CharSequence) "p");
                    }
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(pqb.p1(0.5f, -1)), length2, spannableStringBuilder.length(), 33);
                    yhcVar4 = Z3;
                }
                a8 c = r7.c(false, false, this.y0, 0, spannableStringBuilder, true, null);
                if (!kha.N0 || yhcVar4 == null) {
                    str6 = str9;
                    str7 = str10;
                    c.setSubtext("");
                } else {
                    StringBuilder sb = new StringBuilder();
                    ArrayList arrayList3 = yhcVar4.d;
                    int size = arrayList3.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj = arrayList3.get(i6);
                        int i7 = i6 + 1;
                        aic aicVar = (aic) obj;
                        if (sb.length() > 0) {
                            sb.append(str10);
                        }
                        ArrayList arrayList4 = arrayList3;
                        if (!TextUtils.isEmpty(aicVar.m)) {
                            sb.append(aicVar.m);
                            sb.append(str9);
                        }
                        int i8 = size;
                        sb.append(gl.j0(aicVar.k, false, false).replace(" ", ""));
                        sb.append("(");
                        StringBuilder sb2 = new StringBuilder();
                        String str12 = str9;
                        String str13 = str10;
                        sb2.append(gl.j0((long) aicVar.l, false, false).replace(" ", ""));
                        sb2.append("/s)");
                        sb.append(sb2.toString());
                        sb.append(aicVar.c() ? "!" : " ");
                        sb.append(aicVar.b() ? "!" : " ");
                        str9 = str12;
                        arrayList3 = arrayList4;
                        i6 = i7;
                        size = i8;
                        str10 = str13;
                    }
                    str6 = str9;
                    str7 = str10;
                    c.setSubtext(sb.toString());
                }
                c.setChecked(i5 == this.G2.e0);
                c.d(-328966, -328966);
                final byte b = 0;
                c.setVisibility(0);
                c.setOnClickListener(new View.OnClickListener(this) { // from class: hc8
                    public final /* synthetic */ PhotoViewer b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b2 = b;
                        int i10 = i5;
                        PhotoViewer photoViewer = this.b;
                        switch (b2) {
                            case 0:
                                Drawable[] drawableArr = PhotoViewer.d9;
                                photoViewer.w(i10);
                                break;
                            default:
                                Drawable[] drawableArr2 = PhotoViewer.d9;
                                photoViewer.w(i10);
                                break;
                        }
                    }
                });
                c.setSelectorColor(268435455);
                arrayList2.add(c);
                i5++;
                str9 = str6;
                T2 = i3;
                str10 = str7;
                Z2 = yhcVar3;
                i4 = -1;
            }
            yhcVar = Z2;
            i = T2;
            j8 j8Var = new j8(pqb.H8, this.w2, this.F);
            j8Var.setTag(R.id.fit_width_tag, 1);
            j8Var.setColor(-15198184);
            this.y0.addView(j8Var, que.o(-1, 8));
        } else {
            yhcVar = Z2;
            i = T2;
            String str14 = ", ";
            String str15 = "\n";
            final int i10 = -1;
            while (i10 < this.G2.Y()) {
                int i11 = i10 + 1;
                a8 a8Var = (a8) arrayList2.get(i11);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                if (i10 == -1) {
                    spannableStringBuilder2.append((CharSequence) sc6.M0(2131746174, null));
                    if (i10 != this.G2.e0 || yhcVar == null) {
                        i2 = i11;
                        str = str14;
                        yhcVar2 = yhcVar;
                        str2 = str11;
                        Z = null;
                    } else {
                        spannableStringBuilder2.append((CharSequence) " ");
                        int length3 = spannableStringBuilder2.length();
                        if (kha.N0) {
                            yhcVar2 = yhcVar;
                            spannableStringBuilder2.append((CharSequence) Integer.toString(yhcVar2.b)).append((CharSequence) str11).append((CharSequence) Integer.toString(yhcVar2.c));
                        } else {
                            yhcVar2 = yhcVar;
                            spannableStringBuilder2.append((CharSequence) String.valueOf(yhcVar2.b())).append((CharSequence) "p");
                        }
                        i2 = i11;
                        str = str14;
                        spannableStringBuilder2.setSpan(new ForegroundColorSpan(pqb.p1(0.5f, -1)), length3, spannableStringBuilder2.length(), 33);
                        str2 = str11;
                        Z = yhcVar2;
                    }
                } else {
                    i2 = i11;
                    str = str14;
                    yhcVar2 = yhcVar;
                    Z = this.G2.Z(i10);
                    if (Z.a) {
                        spannableStringBuilder2.append((CharSequence) sc6.M0(2131746171, null));
                    } else if (Z.b() >= 2000) {
                        spannableStringBuilder2.append((CharSequence) sc6.M0(2131746181, null));
                    } else if (Z.b() >= 1400) {
                        spannableStringBuilder2.append((CharSequence) sc6.M0(2131746183, null));
                    } else if (Z.b() >= 1000) {
                        spannableStringBuilder2.append((CharSequence) sc6.M0(2131746186, null));
                    } else if (Z.b() >= 700) {
                        spannableStringBuilder2.append((CharSequence) sc6.M0(2131746176, null));
                    } else if (Z.b() >= 400) {
                        spannableStringBuilder2.append((CharSequence) sc6.M0(2131746177, null));
                    } else if (Z.b() >= 340) {
                        spannableStringBuilder2.append((CharSequence) sc6.M0(2131746178, null));
                    } else if (Z.b() >= 200) {
                        spannableStringBuilder2.append((CharSequence) sc6.M0(2131746179, null));
                    } else {
                        spannableStringBuilder2.append((CharSequence) sc6.M0(2131746184, null));
                    }
                    spannableStringBuilder2.append((CharSequence) " ");
                    int length4 = spannableStringBuilder2.length();
                    if (kha.N0) {
                        spannableStringBuilder2.append((CharSequence) Integer.toString(Z.b)).append((CharSequence) str11).append((CharSequence) Integer.toString(Z.c));
                    } else {
                        spannableStringBuilder2.append((CharSequence) String.valueOf(Z.b())).append((CharSequence) "p");
                    }
                    str2 = str11;
                    spannableStringBuilder2.setSpan(new ForegroundColorSpan(pqb.p1(0.5f, -1)), length4, spannableStringBuilder2.length(), 33);
                }
                a8Var.setText(spannableStringBuilder2);
                a8Var.setVisibility(0);
                if (!kha.N0 || Z == null) {
                    arrayList = arrayList2;
                    str3 = str;
                    str4 = str15;
                    a8Var.setSubtext("");
                } else {
                    StringBuilder sb3 = new StringBuilder();
                    ArrayList arrayList5 = Z.d;
                    int size2 = arrayList5.size();
                    int i12 = 0;
                    while (i12 < size2) {
                        Object obj2 = arrayList5.get(i12);
                        int i13 = i12 + 1;
                        aic aicVar2 = (aic) obj2;
                        String str16 = str15;
                        if (sb3.length() > 0) {
                            sb3.append(str16);
                        }
                        if (TextUtils.isEmpty(aicVar2.m)) {
                            str5 = str;
                        } else {
                            sb3.append(aicVar2.m);
                            str5 = str;
                            sb3.append(str5);
                        }
                        int i14 = size2;
                        ArrayList arrayList6 = arrayList5;
                        sb3.append(gl.j0(aicVar2.k, false, false).replace(" ", ""));
                        sb3.append(" (");
                        StringBuilder sb4 = new StringBuilder();
                        ArrayList arrayList7 = arrayList2;
                        sb4.append(gl.j0((long) aicVar2.l, false, false).replace(" ", ""));
                        sb4.append("/s)");
                        sb3.append(sb4.toString());
                        sb3.append(aicVar2.c() ? "!" : " ");
                        sb3.append(aicVar2.b() ? "!" : " ");
                        arrayList2 = arrayList7;
                        size2 = i14;
                        i12 = i13;
                        arrayList5 = arrayList6;
                        str15 = str16;
                        str = str5;
                    }
                    arrayList = arrayList2;
                    str3 = str;
                    str4 = str15;
                    a8Var.setSubtext(sb3.toString());
                }
                a8Var.setChecked(i10 == this.G2.e0);
                final byte b2 = 1;
                a8Var.setOnClickListener(new View.OnClickListener(this) { // from class: hc8
                    public final /* synthetic */ PhotoViewer b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b22 = b2;
                        int i102 = i10;
                        PhotoViewer photoViewer = this.b;
                        switch (b22) {
                            case 0:
                                Drawable[] drawableArr = PhotoViewer.d9;
                                photoViewer.w(i102);
                                break;
                            default:
                                Drawable[] drawableArr2 = PhotoViewer.d9;
                                photoViewer.w(i102);
                                break;
                        }
                    }
                });
                arrayList2 = arrayList;
                yhcVar = yhcVar2;
                str14 = str3;
                i10 = i2;
                str11 = str2;
                str15 = str4;
            }
        }
        yhc yhcVar5 = yhcVar;
        if (yhcVar5 != null) {
            if (yhcVar5.b() >= 2000) {
                str8 = sc6.M0(2131746180, null);
            } else if (yhcVar5.b() >= 1000) {
                str8 = sc6.M0(2131746185, null);
            } else if (yhcVar5.b() >= 700) {
                str8 = sc6.M0(2131746175, null);
            } else {
                str8 = yhcVar5.b() + "p";
            }
        }
        this.x0.g.t(str8, true, true);
        zd8 zd8Var = this.s3;
        if (zd8Var != null && (y57Var = this.S4) != null && (bicVar = this.G2) != null) {
            zd8Var.c(y57Var, bicVar);
        }
        if (this.t7 != i) {
            try {
                fo.b(0);
                if (th2.t().w()) {
                    th2.t().T(j0());
                }
                bic bicVar4 = this.G2;
                if (bicVar4 != null) {
                    fo.z(bicVar4.c0());
                }
            } catch (Exception e) {
                yc4.g(e, true);
            }
        }
    }

    public final void O() {
        g36 g36Var = this.r7;
        if (g36Var != null) {
            g36Var.a();
            this.r7 = null;
        }
        g36 g36Var2 = this.c2;
        if (g36Var2 != null) {
            g36Var2.a();
            this.c2 = null;
        }
        try {
            if (this.h0.getParent() != null) {
                ((WindowManager) this.E.getSystemService("window")).removeView(this.h0);
                a1();
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    public final void O1(int i, nz7 nz7Var) {
        ArrayList arrayList;
        String str;
        boolean z;
        if (nz7Var != null) {
            nz7Var.a();
            nz7Var.setVisibility(8);
            ArrayList arrayList2 = this.f7;
            if (arrayList2.isEmpty() || i < 0 || i >= arrayList2.size()) {
                return;
            }
            Object obj = arrayList2.get(i);
            if (obj instanceof rp6) {
                rp6 rp6Var = (rp6) obj;
                z = rp6Var.b;
                str = rp6Var.j;
                arrayList = rp6Var.p;
            } else {
                if (obj instanceof vp6) {
                    vp6 vp6Var = (vp6) obj;
                    str = vp6Var.j;
                    arrayList = vp6Var.p;
                } else {
                    arrayList = null;
                    str = null;
                }
                z = false;
            }
            nz7Var.setVisibility(0);
            nz7Var.b(arrayList, z, false, this.d2 != 11);
            if (str == null) {
                nz7Var.a = null;
                nz7Var.d = null;
                nz7Var.setBackground(null);
            } else {
                nz7Var.a = BitmapFactory.decodeFile(str);
                BitmapDrawable bitmapDrawable = new BitmapDrawable(nz7Var.a);
                nz7Var.d = bitmapDrawable;
                nz7Var.setBackground(bitmapDrawable);
            }
        }
    }

    public final void O2() {
        y57 y57Var;
        ef8 ef8Var = this.d;
        if (ef8Var != null) {
            int G = ef8Var.G();
            this.P0.a(G);
            if (G == 0) {
                A2(false, true);
            }
            if (this.T0 != null) {
                ef8 ef8Var2 = this.d;
                long a = ef8Var2 != null ? ef8Var2.a() : 0L;
                if (a == 0 && (y57Var = this.S4) != null) {
                    a = y57.B0(y57Var.k);
                }
                mi3 mi3Var = this.T0;
                ef8 ef8Var3 = this.d;
                long M1 = (ef8Var3 == null || !ef8Var3.p() || this.d.v()) ? ce7.s1(this.U).M1(a) : 0L;
                ef8 ef8Var4 = this.d;
                mi3Var.i(Math.max(1, ef8Var4 == null ? 1 : ef8Var4.G()), M1, true);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:265:0x075a, code lost:
    
        if (r7 == r19) goto L369;
     */
    /* JADX WARN: Code restructure failed: missing block: B:269:0x0762, code lost:
    
        if (r15 == (-1)) goto L254;
     */
    /* JADX WARN: Code restructure failed: missing block: B:273:0x076b, code lost:
    
        if (r15 == r11) goto L369;
     */
    /* JADX WARN: Code restructure failed: missing block: B:286:0x0791, code lost:
    
        if (r0.n6 != 3) goto L273;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x03fa A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0ad2  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0ae1  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0b2d  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0bae  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0c21  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0c3f  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0c4e  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0c3c  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0cbe  */
    /* JADX WARN: Removed duplicated region for block: B:190:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:193:0x043b  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x046b  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x049c  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x04a8  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x04fa A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0551  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0745  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x07e0  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x07e7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:309:0x07fb  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x081f  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0932  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0951  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0966  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x0ac3  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x098e  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x0a4b  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x0a55  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x0a3f  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x095e  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x0ac9  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x0827 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:381:0x08d5  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x0900  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x0908  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x0922  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x0867  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x0893  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x089c  */
    /* JADX WARN: Removed duplicated region for block: B:432:0x071c  */
    /* JADX WARN: Removed duplicated region for block: B:439:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:448:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:451:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x030b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P(Canvas canvas, xl0 xl0Var, int i, int i2, boolean z, boolean z2, boolean z3) {
        float d;
        byte b;
        int i3;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        ImageReceiver imageReceiver;
        ImageReceiver imageReceiver2;
        float f6;
        ImageReceiver imageReceiver3;
        ArrayList arrayList;
        int i4;
        float f7;
        float f8;
        int i5;
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        boolean z4;
        int q;
        int o;
        float f15;
        float f16;
        float f17;
        float f18;
        int i6;
        int i7;
        float f19;
        float f20;
        ImageReceiver imageReceiver4;
        float f21;
        float f22;
        float f23;
        float f24;
        boolean z5;
        boolean isEmpty;
        boolean z6;
        float f25;
        float f26;
        float f27;
        boolean z7;
        float f28;
        boolean z8;
        ne8 ne8Var;
        float f29;
        float f30;
        Bitmap b2;
        int i8;
        int i10;
        float f31;
        float f32;
        float f33;
        float f34;
        float f35;
        float f36;
        float f37;
        int i11;
        TextureView textureView;
        float f38;
        float f39;
        int i12;
        float f40;
        int i13;
        int i14;
        float f41;
        float min;
        float f42;
        float f43;
        Bitmap b3;
        Bitmap d2;
        ImageReceiver imageReceiver5;
        int i15;
        boolean z9;
        Bitmap d3;
        jp6 jp6Var;
        Bitmap b4;
        de8 de8Var;
        float f44;
        float f45;
        float f46;
        float f47;
        float f48;
        Shader shader;
        int i16;
        Bitmap d4;
        de8 de8Var2;
        PhotoViewer photoViewer = this;
        xl0 xl0Var2 = xl0Var;
        if (a()) {
            RenderNode u0 = photoViewer.u0(xl0Var2.c);
            int k = gl.k(i, xl0Var2.c);
            if (photoViewer.P8 == null || u0 == null || !canvas.isHardwareAccelerated()) {
                canvas.drawColor(en2.k(i2, k));
                return;
            }
            canvas.drawColor(k);
            canvas.save();
            canvas.scale(photoViewer.P8.getWidth() / u0.getWidth(), photoViewer.P8.getHeight() / u0.getHeight());
            canvas.drawRenderNode(u0);
            canvas.restore();
            canvas.drawColor(i2);
            return;
        }
        boolean z10 = kha.Z;
        lm lmVar = photoViewer.J8;
        if (z10) {
            byte b5 = photoViewer.m4;
            d = lmVar.d(b5 == 0 || b5 == 2 || b5 == 3);
        } else {
            d = 1.0f;
        }
        xl0Var2.h.setShader(null);
        if (i != 0) {
            xl0Var2.h.setColor(i);
            xl0Var2.h.setAlpha((int) (gl.S1(0.7f, 1.0f, z2 ? d : 1.0f) * r2.getAlpha()));
            canvas.drawPaint(xl0Var2.h);
        }
        if (!kha.Z || photoViewer.m4 != 0) {
            float f49 = d;
            lmVar.e(true, 0.0f);
            if (i2 != 0) {
                xl0Var2.h.setColor(i2);
                Paint paint = xl0Var2.h;
                float alpha = paint.getAlpha();
                if (!z2) {
                    f49 = 1.0f;
                }
                paint.setAlpha((int) (gl.S1(0.7f, 1.0f, f49) * alpha));
                canvas.drawPaint(xl0Var2.h);
                return;
            }
            return;
        }
        if (z3) {
            if (photoViewer.K8 == null) {
                lm[] lmVarArr = new lm[3];
                photoViewer.K8 = lmVarArr;
                byte b6 = 23;
                yb8 yb8Var = new yb8(photoViewer, b6);
                t43 t43Var = t43.g;
                b = 2;
                lmVarArr[0] = new lm(yb8Var, 180L, t43Var);
                photoViewer.K8[1] = new lm(new yb8(photoViewer, b6), 180L, t43Var);
                photoViewer.K8[2] = new lm(new yb8(photoViewer, b6), 180L, t43Var);
            } else {
                b = 2;
            }
            photoViewer.K8[0].e(true, 1.0f);
            photoViewer.K8[b].e(true, 1.0f);
            if (photoViewer.L8 == null) {
                photoViewer.L8 = new RectF();
            }
            if (photoViewer.M8 == null) {
                photoViewer.M8 = new RectF();
            }
            if (photoViewer.N8 == null) {
                photoViewer.N8 = new Matrix();
            }
            if (photoViewer.O8 == null) {
                photoViewer.O8 = new float[8];
            }
            photoViewer.L8.set(photoViewer.V1.getBounds());
            photoViewer.L8.offset(photoViewer.Y1.getX(), photoViewer.Y1.getY());
            photoViewer.L8.offset(photoViewer.V1.getX(), photoViewer.V1.getY());
            photoViewer.N8.reset();
        } else {
            b = 2;
        }
        int saveCount = canvas.getSaveCount();
        if (photoViewer.u2) {
            canvas.save();
            canvas.translate((photoViewer.r0() / 2) - (photoViewer.w0() / 2), 0.0f);
            if (z3) {
                photoViewer.N8.preTranslate((photoViewer.r0() / 2) - (photoViewer.w0() / 2), 0.0f);
            }
        }
        if (photoViewer.o6 != null) {
            float S1 = gl.S1(0.0f, photoViewer.f6, photoViewer.k6);
            float S12 = gl.S1(photoViewer.Z5, photoViewer.d6, photoViewer.k6);
            f = gl.S1(photoViewer.a6, photoViewer.e6, photoViewer.k6);
            float S13 = gl.S1(photoViewer.X5, photoViewer.c6, photoViewer.k6);
            i3 = 0;
            f2 = gl.S1(photoViewer.W5, photoViewer.b6, photoViewer.k6);
            f5 = S1;
            f3 = S12;
            f4 = S13;
        } else {
            i3 = 0;
            float f50 = photoViewer.Z5;
            f = photoViewer.a6;
            float f51 = photoViewer.X5;
            f2 = photoViewer.W5;
            if (photoViewer.m6 != 0) {
                f2 = photoViewer.b6;
                f51 = photoViewer.c6;
                f50 = photoViewer.d6;
            }
            f3 = f50;
            f4 = f51;
            f5 = 0.0f;
        }
        float f52 = f2;
        int g0 = photoViewer.g0();
        int f0 = photoViewer.f0();
        if (photoViewer.I3 && (de8Var2 = photoViewer.z2) != null && de8Var2.getVisibility() == 0) {
            f0 = photoViewer.A0();
        }
        if (photoViewer.t4 == 0 && photoViewer.d2 != 1 && photoViewer.Z5 >= 1.0f && !photoViewer.Q6 && !photoViewer.J6) {
            if (f52 > photoViewer.E6 + gl.M(5.0f)) {
                imageReceiver = photoViewer.A4;
            } else if (f52 < photoViewer.D6 - gl.M(5.0f)) {
                imageReceiver = photoViewer.C4;
            }
            imageReceiver2 = photoViewer.C4;
            ArrayList arrayList2 = photoViewer.f7;
            if (imageReceiver != imageReceiver2) {
                float e = z3 ? photoViewer.K8[i3].e(true, 1.0f) : 1.0f;
                if (!photoViewer.Q6) {
                    float f53 = photoViewer.D6;
                    if (f52 < f53) {
                        f44 = d;
                        float min2 = Math.min(1.0f, (f53 - f52) / g0);
                        f48 = (1.0f - min2) * 0.3f;
                        f45 = 1.0f;
                        f47 = min2;
                        f46 = (-g0) - (gl.M(30.0f) / 2);
                        if (imageReceiver.B()) {
                            i5 = f0;
                            f6 = f;
                            imageReceiver3 = imageReceiver;
                            arrayList = arrayList2;
                            i4 = saveCount;
                            f7 = f3;
                            f8 = f44;
                        } else {
                            canvas.save();
                            canvas.translate(g0 / 2, f0 / 2);
                            canvas.translate((gl.M(30.0f) / 2) + g0 + f46, 0.0f);
                            float f54 = f45 - f48;
                            canvas.scale(f54, f54);
                            i5 = f0;
                            int q2 = imageReceiver.q();
                            float f55 = f;
                            int o2 = imageReceiver.o();
                            if (photoViewer.J4) {
                                imageReceiver3 = imageReceiver;
                                arrayList = arrayList2;
                                f6 = f55;
                            } else {
                                jp6 jp6Var2 = photoViewer.I1;
                                if (jp6Var2 != null) {
                                    arrayList = arrayList2;
                                    d43 d43Var = photoViewer.G1;
                                    if (d43Var.a) {
                                        imageReceiver3 = imageReceiver;
                                        f6 = f55;
                                        i4 = saveCount;
                                        f7 = f3;
                                        f8 = f44;
                                        g0 = g0;
                                        shader = null;
                                        photoViewer = this;
                                        photoViewer.d(canvas, g0, i5, q2, o2, 1.0f, d43Var, jp6Var2);
                                        float f56 = q2;
                                        float f57 = o2;
                                        float min3 = Math.min(g0 / f56, i5 / f57);
                                        int i17 = (int) (f56 * min3);
                                        int i18 = (int) (f57 * min3);
                                        if (!arrayList.isEmpty()) {
                                            if (photoViewer.t4 == 1 || photoViewer.d2 == 1) {
                                                i16 = photoViewer.G1.h;
                                            } else {
                                                jp6 jp6Var3 = photoViewer.I1;
                                                if (jp6Var3 != null && jp6Var3.l) {
                                                    i16 = 1;
                                                }
                                            }
                                            if (i16 != 0) {
                                                canvas.scale(-1.0f, f45);
                                            }
                                            d4 = photoViewer.F4.d(imageReceiver3);
                                            if (d4 != null) {
                                                xl0Var2.h.setShader(shader);
                                                xl0Var2.h.setAlpha((int) mqb.C(f47, 255.0f, f8, e));
                                                canvas.scale(d4.getWidth() / (d4.getWidth() - 3.0f), d4.getHeight() / (d4.getHeight() - 3.0f));
                                                canvas.translate((-i17) / 2, (-i18) / 2);
                                                canvas.scale((i17 * 1.0f) / d4.getWidth(), (i18 * 1.0f) / d4.getHeight());
                                                if (z) {
                                                    int i19 = i3;
                                                    canvas.clipRect(i19, i19, d4.getWidth(), d4.getHeight());
                                                }
                                                canvas.drawBitmap(d4, 0.0f, 0.0f, xl0Var2.h);
                                            }
                                            canvas.restore();
                                        }
                                        i16 = i3;
                                        if (i16 != 0) {
                                        }
                                        d4 = photoViewer.F4.d(imageReceiver3);
                                        if (d4 != null) {
                                        }
                                        canvas.restore();
                                    } else {
                                        photoViewer = this;
                                        f6 = f55;
                                        imageReceiver3 = imageReceiver;
                                    }
                                } else {
                                    f6 = f55;
                                    imageReceiver3 = imageReceiver;
                                    arrayList = arrayList2;
                                }
                            }
                            i4 = saveCount;
                            f7 = f3;
                            f8 = f44;
                            g0 = g0;
                            shader = null;
                            float f562 = q2;
                            float f572 = o2;
                            float min32 = Math.min(g0 / f562, i5 / f572);
                            int i172 = (int) (f562 * min32);
                            int i182 = (int) (f572 * min32);
                            if (!arrayList.isEmpty()) {
                            }
                            i16 = i3;
                            if (i16 != 0) {
                            }
                            d4 = photoViewer.F4.d(imageReceiver3);
                            if (d4 != null) {
                            }
                            canvas.restore();
                        }
                    }
                }
                f44 = d;
                f45 = 1.0f;
                f46 = f52;
                f47 = 1.0f;
                f48 = 0.0f;
                if (imageReceiver.B()) {
                }
            } else {
                f6 = f;
                imageReceiver3 = imageReceiver;
                arrayList = arrayList2;
                i4 = saveCount;
                f7 = f3;
                f8 = d;
                i5 = f0;
            }
            if (!photoViewer.Q6) {
                float f58 = photoViewer.E6;
                if (f52 > f58 && photoViewer.t4 == 0 && photoViewer.d2 != 1) {
                    float min4 = Math.min(1.0f, (f52 - f58) / g0);
                    float f59 = min4 * 0.3f;
                    f11 = 1.0f - min4;
                    f10 = photoViewer.E6;
                    f12 = f59;
                    boolean z11 = (photoViewer.I3 || (de8Var = photoViewer.z2) == null || de8Var.getVisibility() != 0) ? false : true;
                    if (!photoViewer.B4.B() || (z11 && photoViewer.H3)) {
                        canvas.save();
                        int i20 = g0 / 2;
                        int i21 = i5 / 2;
                        f13 = 2.0f;
                        canvas.translate(photoViewer.Y(photoViewer.t4) + i20, photoViewer.Z(photoViewer.t4) + i21);
                        float f60 = f4 + 0.0f;
                        canvas.translate(f10, f60);
                        f14 = f7 - f12;
                        canvas.scale(f14, f14);
                        float f61 = f6;
                        canvas.rotate(f61);
                        if (z3) {
                            z4 = z11;
                            photoViewer.N8.preTranslate(photoViewer.Y(photoViewer.t4) + i20, photoViewer.Z(photoViewer.t4) + i21);
                            photoViewer.N8.preTranslate(f10, f60);
                            photoViewer.N8.preScale(f14, f14, 0.0f, 0.0f);
                            photoViewer.N8.preRotate(f61);
                        } else {
                            z4 = z11;
                        }
                        if (photoViewer.t4 == 3 && photoViewer.M1 != null) {
                            int e0 = photoViewer.e0(0, true);
                            he8 he8Var = photoViewer.M1;
                            int i22 = gl.q.y;
                            Typeface typeface = gl.a;
                            gl.M(20.0f);
                            photoViewer.M1.getClass();
                            float e02 = (((e0 - he8Var.X1) - photoViewer.e0(0, false)) / 2.0f) * 1.0f;
                            canvas.translate(0.0f, e02);
                            if (z3) {
                                Matrix matrix = photoViewer.N8;
                                photoViewer.M1.getClass();
                                matrix.preTranslate(0.0f, e02);
                            }
                        }
                        if (!z4 && photoViewer.H3 && photoViewer.I3) {
                            View view = photoViewer.E2 ? photoViewer.D2 : photoViewer.C2;
                            q = view.getMeasuredWidth();
                            o = view.getMeasuredHeight();
                        } else {
                            q = photoViewer.B4.q();
                            o = photoViewer.B4.o();
                        }
                        f15 = g0;
                        f16 = q;
                        f17 = f15 / f16;
                        f18 = i5;
                        i6 = i5;
                        float f62 = o;
                        float f63 = f18 / f62;
                        int i23 = o;
                        float min5 = Math.min(f17, f63);
                        int i24 = q;
                        int i25 = (int) (f62 * min5);
                        float f64 = (int) (f16 * min5);
                        float f65 = i25;
                        if (!photoViewer.B3 || ((z4 && ((photoViewer.H3 || photoViewer.I3) && photoViewer.M3 && photoViewer.N3 == 1.0f)) || (photoViewer.N4 != null && photoViewer.s1))) {
                            i7 = g0;
                            f19 = f14;
                            f20 = f15;
                            imageReceiver4 = imageReceiver3;
                            f21 = f16;
                            f22 = f17;
                            f23 = f18;
                            f24 = f64;
                        } else {
                            float q3 = photoViewer.B4.q();
                            float o3 = photoViewer.B4.o();
                            if (photoViewer.s1 && photoViewer.t4 == 0) {
                                f41 = o3;
                                if (photoViewer.d2 == 1) {
                                    min = photoViewer.i0(false);
                                    f24 = q3 * min;
                                    f65 = min * f41;
                                    f19 = f14;
                                    if (photoViewer.s1) {
                                        i7 = g0;
                                        f20 = f15;
                                        imageReceiver4 = imageReceiver3;
                                        f21 = f16;
                                        f22 = f17;
                                        f23 = f18;
                                    } else {
                                        if (z3) {
                                            f20 = f15;
                                            f21 = f16;
                                            photoViewer.N8.preTranslate((-f24) / 2.0f, (-f65) / 2.0f);
                                            float[] fArr = photoViewer.O8;
                                            fArr[0] = 0.0f;
                                            fArr[1] = 0.0f;
                                            fArr[b] = f24;
                                            fArr[3] = 0.0f;
                                            fArr[4] = f24;
                                            fArr[5] = f65;
                                            fArr[6] = 0.0f;
                                            fArr[7] = f65;
                                            photoViewer.N8.mapPoints(fArr);
                                            RectF rectF = photoViewer.M8;
                                            float[] fArr2 = photoViewer.O8;
                                            float min6 = Math.min(fArr2[0], fArr2[b]);
                                            float[] fArr3 = photoViewer.O8;
                                            f22 = f17;
                                            float min7 = Math.min(min6, Math.min(fArr3[4], fArr3[6]));
                                            float[] fArr4 = photoViewer.O8;
                                            float min8 = Math.min(fArr4[1], fArr4[3]);
                                            float[] fArr5 = photoViewer.O8;
                                            f23 = f18;
                                            float min9 = Math.min(min8, Math.min(fArr5[5], fArr5[7]));
                                            float[] fArr6 = photoViewer.O8;
                                            float max = Math.max(fArr6[0], fArr6[b]);
                                            float[] fArr7 = photoViewer.O8;
                                            i7 = g0;
                                            float max2 = Math.max(max, Math.max(fArr7[4], fArr7[6]));
                                            float[] fArr8 = photoViewer.O8;
                                            float max3 = Math.max(fArr8[1], fArr8[3]);
                                            float[] fArr9 = photoViewer.O8;
                                            imageReceiver4 = imageReceiver3;
                                            rectF.set(min7, min9, max2, Math.max(max3, Math.max(fArr9[5], fArr9[7])));
                                            f42 = photoViewer.K8[1].d(photoViewer.L8.intersect(photoViewer.M8));
                                        } else {
                                            i7 = g0;
                                            f20 = f15;
                                            imageReceiver4 = imageReceiver3;
                                            f21 = f16;
                                            f22 = f17;
                                            f23 = f18;
                                            f42 = 1.0f;
                                        }
                                        if (photoViewer.N3 >= 1.0f || (d2 = photoViewer.E4.d(photoViewer.B4)) == null) {
                                            f43 = 0.0f;
                                        } else {
                                            canvas.save();
                                            xl0Var2.h.setShader(null);
                                            xl0Var2.h.setAlpha((int) me4.z(1.0f, photoViewer.N3, f42 * 255.0f * f11, f8));
                                            canvas.scale(d2.getWidth() / (d2.getWidth() - 3.0f), d2.getHeight() / (d2.getHeight() - 3.0f));
                                            canvas.translate((-f24) / 2.0f, (-f65) / 2.0f);
                                            canvas.scale((f24 * 1.0f) / d2.getWidth(), (f65 * 1.0f) / d2.getHeight());
                                            if (z) {
                                                canvas.clipRect(0, 0, d2.getWidth(), d2.getHeight());
                                            }
                                            f43 = 0.0f;
                                            canvas.drawBitmap(d2, 0.0f, 0.0f, xl0Var2.h);
                                            canvas.restore();
                                        }
                                        if (photoViewer.N3 > f43 && (b3 = photoViewer.c0.b()) != null) {
                                            canvas.save();
                                            xl0Var2.h.setShader(null);
                                            xl0Var2.h.setAlpha((int) (f42 * 255.0f * f11 * photoViewer.N3 * f8));
                                            canvas.scale(b3.getWidth() / (b3.getWidth() - 3.0f), b3.getHeight() / (b3.getHeight() - 3.0f));
                                            canvas.translate((-f24) / 2.0f, (-f65) / 2.0f);
                                            canvas.scale((f24 * 1.0f) / b3.getWidth(), (f65 * 1.0f) / b3.getHeight());
                                            if (z) {
                                                canvas.clipRect(0, 0, b3.getWidth(), b3.getHeight());
                                            }
                                            canvas.drawBitmap(b3, 0.0f, 0.0f, xl0Var2.h);
                                            canvas.restore();
                                        }
                                        z5 = true;
                                        isEmpty = arrayList.isEmpty();
                                        xe8 xe8Var = photoViewer.W4;
                                        d43 d43Var2 = photoViewer.E1;
                                        if (!isEmpty) {
                                            byte b7 = photoViewer.t4;
                                            if (b7 != 3 && (i14 = photoViewer.n6) != 3) {
                                                if (photoViewer.d2 != 1) {
                                                    int i26 = photoViewer.o6 != null ? -1 : -1;
                                                    if (b7 != 0) {
                                                        if (b7 != 1) {
                                                        }
                                                    }
                                                } else if (i14 != 0) {
                                                    if (b7 != 3) {
                                                    }
                                                }
                                                if (z6) {
                                                    if (!arrayList.isEmpty()) {
                                                        if (photoViewer.t4 == 1 || photoViewer.d2 == 1) {
                                                            z7 = d43Var2.h;
                                                        } else {
                                                            jp6 jp6Var4 = xe8Var.c;
                                                            if (jp6Var4 != null && jp6Var4.l) {
                                                                z7 = true;
                                                            }
                                                        }
                                                        if (z7) {
                                                            f28 = 1.0f;
                                                            z8 = false;
                                                        } else {
                                                            canvas.save();
                                                            f28 = 1.0f;
                                                            canvas.scale(-1.0f, 1.0f);
                                                            z8 = true;
                                                        }
                                                        if (f5 > 0.0f) {
                                                            if (!z8) {
                                                                canvas.save();
                                                                z8 = true;
                                                            }
                                                            canvas.scale(f28 - (f5 * 2.0f), f28);
                                                            canvas.skew(0.0f, me4.z(f28, f5, 4.0f * f5, 0.25f));
                                                        }
                                                        ne8Var = photoViewer.g0;
                                                        if (ne8Var != null || ne8Var.n.getVisibility() == 0) {
                                                            if (z3) {
                                                                f29 = f26;
                                                                f30 = 1.0f;
                                                            } else {
                                                                f29 = f26;
                                                                photoViewer.N8.preTranslate((-f24) / 2.0f, (-f29) / 2.0f);
                                                                float[] fArr10 = photoViewer.O8;
                                                                fArr10[0] = 0.0f;
                                                                fArr10[1] = 0.0f;
                                                                fArr10[2] = f24;
                                                                fArr10[3] = 0.0f;
                                                                fArr10[4] = f24;
                                                                fArr10[5] = f29;
                                                                fArr10[6] = 0.0f;
                                                                fArr10[7] = f29;
                                                                photoViewer.N8.mapPoints(fArr10);
                                                                RectF rectF2 = photoViewer.M8;
                                                                float[] fArr11 = photoViewer.O8;
                                                                float min10 = Math.min(fArr11[0], fArr11[2]);
                                                                float[] fArr12 = photoViewer.O8;
                                                                float min11 = Math.min(min10, Math.min(fArr12[4], fArr12[6]));
                                                                float[] fArr13 = photoViewer.O8;
                                                                float min12 = Math.min(fArr13[1], fArr13[3]);
                                                                float[] fArr14 = photoViewer.O8;
                                                                float min13 = Math.min(min12, Math.min(fArr14[5], fArr14[7]));
                                                                float[] fArr15 = photoViewer.O8;
                                                                float max4 = Math.max(fArr15[0], fArr15[2]);
                                                                float[] fArr16 = photoViewer.O8;
                                                                float max5 = Math.max(max4, Math.max(fArr16[4], fArr16[6]));
                                                                float[] fArr17 = photoViewer.O8;
                                                                float max6 = Math.max(fArr17[1], fArr17[3]);
                                                                float[] fArr18 = photoViewer.O8;
                                                                rectF2.set(min11, min13, max5, Math.max(max6, Math.max(fArr18[5], fArr18[7])));
                                                                f30 = photoViewer.K8[1].d(photoViewer.L8.intersect(photoViewer.M8));
                                                            }
                                                            b2 = photoViewer.c0.b();
                                                            if (b2 == null) {
                                                                b2 = photoViewer.E4.d(photoViewer.B4);
                                                            }
                                                            if (b2 != null) {
                                                                xl0Var2 = xl0Var;
                                                                xl0Var2.h.setShader(null);
                                                                f8 = f27;
                                                                xl0Var2.h.setAlpha((int) mqb.C(f25, 255.0f, f30, f8));
                                                                canvas.scale(b2.getWidth() / (b2.getWidth() - 3.0f), b2.getHeight() / (b2.getHeight() - 3.0f));
                                                                canvas.translate((-f24) / 2.0f, (-f29) / 2.0f);
                                                                canvas.scale((f24 * 1.0f) / b2.getWidth(), (f29 * 1.0f) / b2.getHeight());
                                                                if (z) {
                                                                    canvas.clipRect(0, 0, b2.getWidth(), b2.getHeight());
                                                                }
                                                                canvas.drawBitmap(b2, 0.0f, 0.0f, xl0Var2.h);
                                                                if (z8) {
                                                                    canvas.restore();
                                                                }
                                                                z6 = true;
                                                            }
                                                        }
                                                        xl0Var2 = xl0Var;
                                                        f8 = f27;
                                                        if (z8) {
                                                        }
                                                        z6 = true;
                                                    }
                                                    z7 = false;
                                                    if (z7) {
                                                    }
                                                    if (f5 > 0.0f) {
                                                    }
                                                    ne8Var = photoViewer.g0;
                                                    if (ne8Var != null) {
                                                    }
                                                    if (z3) {
                                                    }
                                                    b2 = photoViewer.c0.b();
                                                    if (b2 == null) {
                                                    }
                                                    if (b2 != null) {
                                                    }
                                                    xl0Var2 = xl0Var;
                                                    f8 = f27;
                                                    if (z8) {
                                                    }
                                                    z6 = true;
                                                } else {
                                                    xl0Var2 = xl0Var;
                                                    f8 = f27;
                                                }
                                                canvas.restore();
                                            }
                                            int i27 = d43Var2.i;
                                            if (i27 == 90 || i27 == 270) {
                                                i8 = i23;
                                                i10 = i24;
                                            } else {
                                                i10 = i23;
                                                i8 = i24;
                                            }
                                            z6 = z5;
                                            int i28 = photoViewer.d2;
                                            f25 = f11;
                                            if (i28 != 1) {
                                                f27 = f8;
                                                if (b7 != 3) {
                                                }
                                                f31 = 1.0f;
                                                float f66 = d43Var2.j;
                                                float f67 = d43Var2.k;
                                                f32 = i8;
                                                f26 = f65;
                                                f33 = 1.0f - f31;
                                                int z12 = (int) mqb.z(1.0f - f66, f33, f66, f32);
                                                f34 = i10;
                                                int i29 = (int) ((((1.0f - f67) * f33) + f67) * f34);
                                                f35 = z12;
                                                f36 = f20 / f35;
                                                f37 = i29;
                                                if (f36 * f37 > f23) {
                                                    f36 = f23 / f37;
                                                }
                                                if (i28 != 1 && ((b7 != 1 || photoViewer.n6 == 0) && xe8Var.c != null)) {
                                                    float f68 = f35 * f36;
                                                    float f69 = f37 * f36;
                                                    if (f22 * f62 > f23) {
                                                        f22 = f63;
                                                    }
                                                    float A = me4.A((f21 * f22) / f19, f68, f33, f68);
                                                    float A2 = me4.A((f62 * f22) / f19, f69, f33, f69);
                                                    canvas.clipRect((-A) / 2.0f, (-A2) / 2.0f, A / 2.0f, A2 / 2.0f);
                                                }
                                                i11 = photoViewer.d2;
                                                if (i11 != 1 || d43Var2.a) {
                                                    if (photoViewer.t4 != 1 || i11 == 1) {
                                                        textureView = photoViewer.C2;
                                                        if (textureView != null) {
                                                            textureView.setScaleX(d43Var2.h ? -1.0f : 1.0f);
                                                            ze8 ze8Var = photoViewer.F2;
                                                            if (ze8Var != null) {
                                                                ze8Var.setScaleX(photoViewer.C2.getScaleX());
                                                            }
                                                        }
                                                        float A3 = d43Var2.f / me4.A(d43Var2.l, 1.0f, f33, 1.0f);
                                                        f38 = f20 / f32;
                                                        if (f38 * f34 > f23) {
                                                            f38 = f23 / f34;
                                                        }
                                                        float f70 = (f38 / min5) * A3;
                                                        if (photoViewer.d2 == 1) {
                                                            if (photoViewer.t4 == 3 || (i12 = photoViewer.n6) == 3) {
                                                                f70 /= ((d43Var2.m - 1.0f) * f33) + 1.0f;
                                                            } else if (i12 == 0) {
                                                                f70 /= d43Var2.m;
                                                            }
                                                        }
                                                        f39 = f70;
                                                    } else {
                                                        TextureView textureView2 = photoViewer.C2;
                                                        if (textureView2 != null) {
                                                            jp6 jp6Var5 = xe8Var.c;
                                                            textureView2.setScaleX((jp6Var5 == null || !jp6Var5.l) ? 1.0f : -1.0f);
                                                            ze8 ze8Var2 = photoViewer.F2;
                                                            if (ze8Var2 != null) {
                                                                ze8Var2.setScaleX(photoViewer.C2.getScaleX());
                                                            }
                                                        }
                                                        jp6 jp6Var6 = xe8Var.c;
                                                        float f71 = jp6Var6 != null ? jp6Var6.c : 1.0f;
                                                        f39 = ((f36 / min5) / me4.A(f71, 1.0f, f33, 1.0f)) * f71;
                                                    }
                                                    float f72 = f39;
                                                    canvas.translate(d43Var2.d * f31, d43Var2.e * f31);
                                                    canvas.scale(f72, f72);
                                                    canvas.translate(mqb.C(d43Var2.b, f32, min5, f31), mqb.C(d43Var2.c, f34, min5, f31));
                                                    if (z3) {
                                                        photoViewer.N8.preTranslate(d43Var2.d * f31, d43Var2.e * f31);
                                                        photoViewer.N8.preScale(f72, f72);
                                                        photoViewer.N8.preTranslate(mqb.C(d43Var2.b, f32, min5, f31), mqb.C(d43Var2.c, f34, min5, f31));
                                                    }
                                                    f40 = d43Var2.g + i27;
                                                    if (f40 > 180.0f) {
                                                        f40 -= 360.0f;
                                                    }
                                                    if (photoViewer.d2 == 1 || !(photoViewer.t4 == 3 || photoViewer.n6 == 3)) {
                                                        float f73 = f40 * f31;
                                                        canvas.rotate(f73);
                                                        if (z3) {
                                                            photoViewer.N8.preRotate(f73);
                                                        }
                                                    } else {
                                                        canvas.rotate(f40);
                                                        if (z3) {
                                                            photoViewer.N8.preRotate(f40);
                                                        }
                                                    }
                                                }
                                                if (z6) {
                                                }
                                                canvas.restore();
                                            } else {
                                                f27 = f8;
                                            }
                                            if (photoViewer.o6 == null || (i13 = photoViewer.n6) == -1) {
                                                if (b7 == 2 || b7 == 3) {
                                                    f31 = 0.0f;
                                                    float f662 = d43Var2.j;
                                                    float f672 = d43Var2.k;
                                                    f32 = i8;
                                                    f26 = f65;
                                                    f33 = 1.0f - f31;
                                                    int z122 = (int) mqb.z(1.0f - f662, f33, f662, f32);
                                                    f34 = i10;
                                                    int i292 = (int) ((((1.0f - f672) * f33) + f672) * f34);
                                                    f35 = z122;
                                                    f36 = f20 / f35;
                                                    f37 = i292;
                                                    if (f36 * f37 > f23) {
                                                    }
                                                    if (i28 != 1) {
                                                        float f682 = f35 * f36;
                                                        float f692 = f37 * f36;
                                                        if (f22 * f62 > f23) {
                                                        }
                                                        float A4 = me4.A((f21 * f22) / f19, f682, f33, f682);
                                                        float A22 = me4.A((f62 * f22) / f19, f692, f33, f692);
                                                        canvas.clipRect((-A4) / 2.0f, (-A22) / 2.0f, A4 / 2.0f, A22 / 2.0f);
                                                    }
                                                    i11 = photoViewer.d2;
                                                    if (i11 != 1) {
                                                    }
                                                    if (photoViewer.t4 != 1) {
                                                    }
                                                    textureView = photoViewer.C2;
                                                    if (textureView != null) {
                                                    }
                                                    float A32 = d43Var2.f / me4.A(d43Var2.l, 1.0f, f33, 1.0f);
                                                    f38 = f20 / f32;
                                                    if (f38 * f34 > f23) {
                                                    }
                                                    float f702 = (f38 / min5) * A32;
                                                    if (photoViewer.d2 == 1) {
                                                    }
                                                    f39 = f702;
                                                    float f722 = f39;
                                                    canvas.translate(d43Var2.d * f31, d43Var2.e * f31);
                                                    canvas.scale(f722, f722);
                                                    canvas.translate(mqb.C(d43Var2.b, f32, min5, f31), mqb.C(d43Var2.c, f34, min5, f31));
                                                    if (z3) {
                                                    }
                                                    f40 = d43Var2.g + i27;
                                                    if (f40 > 180.0f) {
                                                    }
                                                    if (photoViewer.d2 == 1) {
                                                    }
                                                    float f732 = f40 * f31;
                                                    canvas.rotate(f732);
                                                    if (z3) {
                                                    }
                                                    if (z6) {
                                                    }
                                                    canvas.restore();
                                                }
                                                f31 = 1.0f;
                                                float f6622 = d43Var2.j;
                                                float f6722 = d43Var2.k;
                                                f32 = i8;
                                                f26 = f65;
                                                f33 = 1.0f - f31;
                                                int z1222 = (int) mqb.z(1.0f - f6622, f33, f6622, f32);
                                                f34 = i10;
                                                int i2922 = (int) ((((1.0f - f6722) * f33) + f6722) * f34);
                                                f35 = z1222;
                                                f36 = f20 / f35;
                                                f37 = i2922;
                                                if (f36 * f37 > f23) {
                                                }
                                                if (i28 != 1) {
                                                }
                                                i11 = photoViewer.d2;
                                                if (i11 != 1) {
                                                }
                                                if (photoViewer.t4 != 1) {
                                                }
                                                textureView = photoViewer.C2;
                                                if (textureView != null) {
                                                }
                                                float A322 = d43Var2.f / me4.A(d43Var2.l, 1.0f, f33, 1.0f);
                                                f38 = f20 / f32;
                                                if (f38 * f34 > f23) {
                                                }
                                                float f7022 = (f38 / min5) * A322;
                                                if (photoViewer.d2 == 1) {
                                                }
                                                f39 = f7022;
                                                float f7222 = f39;
                                                canvas.translate(d43Var2.d * f31, d43Var2.e * f31);
                                                canvas.scale(f7222, f7222);
                                                canvas.translate(mqb.C(d43Var2.b, f32, min5, f31), mqb.C(d43Var2.c, f34, min5, f31));
                                                if (z3) {
                                                }
                                                f40 = d43Var2.g + i27;
                                                if (f40 > 180.0f) {
                                                }
                                                if (photoViewer.d2 == 1) {
                                                }
                                                float f7322 = f40 * f31;
                                                canvas.rotate(f7322);
                                                if (z3) {
                                                }
                                                if (z6) {
                                                }
                                                canvas.restore();
                                            } else {
                                                if (b7 != 1 && i13 != 1) {
                                                    float f74 = photoViewer.k6;
                                                    f31 = i13 == 0 ? f74 : 1.0f - f74;
                                                    float f66222 = d43Var2.j;
                                                    float f67222 = d43Var2.k;
                                                    f32 = i8;
                                                    f26 = f65;
                                                    f33 = 1.0f - f31;
                                                    int z12222 = (int) mqb.z(1.0f - f66222, f33, f66222, f32);
                                                    f34 = i10;
                                                    int i29222 = (int) ((((1.0f - f67222) * f33) + f67222) * f34);
                                                    f35 = z12222;
                                                    f36 = f20 / f35;
                                                    f37 = i29222;
                                                    if (f36 * f37 > f23) {
                                                    }
                                                    if (i28 != 1) {
                                                    }
                                                    i11 = photoViewer.d2;
                                                    if (i11 != 1) {
                                                    }
                                                    if (photoViewer.t4 != 1) {
                                                    }
                                                    textureView = photoViewer.C2;
                                                    if (textureView != null) {
                                                    }
                                                    float A3222 = d43Var2.f / me4.A(d43Var2.l, 1.0f, f33, 1.0f);
                                                    f38 = f20 / f32;
                                                    if (f38 * f34 > f23) {
                                                    }
                                                    float f70222 = (f38 / min5) * A3222;
                                                    if (photoViewer.d2 == 1) {
                                                    }
                                                    f39 = f70222;
                                                    float f72222 = f39;
                                                    canvas.translate(d43Var2.d * f31, d43Var2.e * f31);
                                                    canvas.scale(f72222, f72222);
                                                    canvas.translate(mqb.C(d43Var2.b, f32, min5, f31), mqb.C(d43Var2.c, f34, min5, f31));
                                                    if (z3) {
                                                    }
                                                    f40 = d43Var2.g + i27;
                                                    if (f40 > 180.0f) {
                                                    }
                                                    if (photoViewer.d2 == 1) {
                                                    }
                                                    float f73222 = f40 * f31;
                                                    canvas.rotate(f73222);
                                                    if (z3) {
                                                    }
                                                    if (z6) {
                                                    }
                                                    canvas.restore();
                                                }
                                                f31 = 1.0f;
                                                float f662222 = d43Var2.j;
                                                float f672222 = d43Var2.k;
                                                f32 = i8;
                                                f26 = f65;
                                                f33 = 1.0f - f31;
                                                int z122222 = (int) mqb.z(1.0f - f662222, f33, f662222, f32);
                                                f34 = i10;
                                                int i292222 = (int) ((((1.0f - f672222) * f33) + f672222) * f34);
                                                f35 = z122222;
                                                f36 = f20 / f35;
                                                f37 = i292222;
                                                if (f36 * f37 > f23) {
                                                }
                                                if (i28 != 1) {
                                                }
                                                i11 = photoViewer.d2;
                                                if (i11 != 1) {
                                                }
                                                if (photoViewer.t4 != 1) {
                                                }
                                                textureView = photoViewer.C2;
                                                if (textureView != null) {
                                                }
                                                float A32222 = d43Var2.f / me4.A(d43Var2.l, 1.0f, f33, 1.0f);
                                                f38 = f20 / f32;
                                                if (f38 * f34 > f23) {
                                                }
                                                float f702222 = (f38 / min5) * A32222;
                                                if (photoViewer.d2 == 1) {
                                                }
                                                f39 = f702222;
                                                float f722222 = f39;
                                                canvas.translate(d43Var2.d * f31, d43Var2.e * f31);
                                                canvas.scale(f722222, f722222);
                                                canvas.translate(mqb.C(d43Var2.b, f32, min5, f31), mqb.C(d43Var2.c, f34, min5, f31));
                                                if (z3) {
                                                }
                                                f40 = d43Var2.g + i27;
                                                if (f40 > 180.0f) {
                                                }
                                                if (photoViewer.d2 == 1) {
                                                }
                                                float f732222 = f40 * f31;
                                                canvas.rotate(f732222);
                                                if (z3) {
                                                }
                                                if (z6) {
                                                }
                                                canvas.restore();
                                            }
                                        }
                                        z6 = z5;
                                        f25 = f11;
                                        f26 = f65;
                                        f27 = f8;
                                        if (z6) {
                                        }
                                        canvas.restore();
                                    }
                                }
                            } else {
                                f41 = o3;
                            }
                            min = Math.min(f15 / q3, f18 / f41);
                            f24 = q3 * min;
                            f65 = min * f41;
                            f19 = f14;
                            if (photoViewer.s1) {
                            }
                        }
                        z5 = false;
                        isEmpty = arrayList.isEmpty();
                        xe8 xe8Var2 = photoViewer.W4;
                        d43 d43Var22 = photoViewer.E1;
                        if (!isEmpty) {
                        }
                        z6 = z5;
                        f25 = f11;
                        f26 = f65;
                        f27 = f8;
                        if (z6) {
                        }
                        canvas.restore();
                    } else {
                        i7 = g0;
                        i6 = i5;
                        imageReceiver4 = imageReceiver3;
                        f13 = 2.0f;
                        z6 = false;
                    }
                    if (!z6 && photoViewer.i0.getVisibility() == 0) {
                        canvas.save();
                        if (photoViewer.u2) {
                            canvas.translate((photoViewer.w0() / 2) - (photoViewer.r0() / 2), 0.0f);
                        }
                        canvas.translate(photoViewer.i0.getX(), photoViewer.i0.getY());
                        canvas.scale(photoViewer.i0.getScaleX(), photoViewer.i0.getScaleY(), photoViewer.i0.getPivotX(), photoViewer.i0.getPivotY());
                        b4 = photoViewer.E4.b(photoViewer.i0.getBitmapHolder());
                        if (b4 != null) {
                            canvas.save();
                            xl0Var2.h.setShader(null);
                            xl0Var2.h.setAlpha((int) (f8 * 255.0f));
                            canvas.scale((photoViewer.i0.getWidth() * 1.0f) / b4.getWidth(), (photoViewer.i0.getHeight() * 1.0f) / b4.getHeight());
                            canvas.scale(b4.getWidth() / (b4.getWidth() - 3.0f), b4.getHeight() / (b4.getHeight() - 3.0f), b4.getWidth() / f13, b4.getHeight() / f13);
                            canvas.drawBitmap(b4, 0.0f, 0.0f, xl0Var2.h);
                            if (z) {
                                canvas.clipRect(0, 0, b4.getWidth(), b4.getHeight());
                            }
                            canvas.restore();
                        }
                        canvas.restore();
                    }
                    imageReceiver5 = imageReceiver4;
                    if (imageReceiver5 == photoViewer.A4) {
                        float e2 = z3 ? photoViewer.K8[0].e(true, 1.0f) : 1.0f;
                        if (imageReceiver5 != null && imageReceiver5.B()) {
                            canvas.save();
                            canvas.translate(i7 / 2, i6 / 2);
                            int i30 = i7;
                            float f75 = i30;
                            canvas.translate(((-(((photoViewer.Z5 + 1.0f) * f75) + gl.M(30.0f))) / f13) + f52, 0.0f);
                            int q4 = imageReceiver5.q();
                            int o4 = imageReceiver5.o();
                            if (!photoViewer.G4 && (jp6Var = photoViewer.H1) != null) {
                                d43 d43Var3 = photoViewer.F1;
                                if (d43Var3.a) {
                                    i15 = i6;
                                    photoViewer.d(canvas, i30, i15, q4, o4, f7, d43Var3, jp6Var);
                                    float f76 = q4;
                                    float f77 = o4;
                                    float min14 = Math.min(f75 / f76, i15 / f77);
                                    int i31 = (int) (f76 * min14);
                                    int i32 = (int) (f77 * min14);
                                    if (!arrayList.isEmpty()) {
                                        z9 = false;
                                    } else if (photoViewer.t4 == 1 || photoViewer.d2 == 1) {
                                        z9 = photoViewer.F1.h;
                                    } else {
                                        jp6 jp6Var7 = photoViewer.H1;
                                        z9 = jp6Var7 != null && jp6Var7.l;
                                    }
                                    if (z9) {
                                        canvas.scale(-1.0f, 1.0f);
                                    }
                                    d3 = photoViewer.D4.d(imageReceiver5);
                                    if (d3 != null) {
                                        xl0Var2.h.setShader(null);
                                        xl0Var2.h.setAlpha((int) (f8 * 255.0f * e2));
                                        canvas.scale(d3.getWidth() / (d3.getWidth() - 3.0f), d3.getHeight() / (d3.getHeight() - 3.0f));
                                        canvas.translate((-i31) / 2, (-i32) / 2);
                                        canvas.scale((i31 * 1.0f) / d3.getWidth(), (i32 * 1.0f) / d3.getHeight());
                                        if (z) {
                                            canvas.clipRect(0, 0, d3.getWidth(), d3.getHeight());
                                        }
                                        canvas.drawBitmap(d3, 0.0f, 0.0f, xl0Var2.h);
                                    }
                                    canvas.restore();
                                }
                            }
                            i15 = i6;
                            float f762 = q4;
                            float f772 = o4;
                            float min142 = Math.min(f75 / f762, i15 / f772);
                            int i312 = (int) (f762 * min142);
                            int i322 = (int) (f772 * min142);
                            if (!arrayList.isEmpty()) {
                            }
                            if (z9) {
                            }
                            d3 = photoViewer.D4.d(imageReceiver5);
                            if (d3 != null) {
                            }
                            canvas.restore();
                        }
                    }
                    canvas.restoreToCount(i4);
                    if (i2 != 0) {
                        xl0Var2.h.setColor(i2);
                        xl0Var2.h.setAlpha((int) (gl.S1(0.7f, 1.0f, f8) * r0.getAlpha()));
                        canvas.drawPaint(xl0Var2.h);
                        return;
                    }
                    return;
                }
            }
            f10 = f52;
            f11 = 1.0f;
            f12 = 0.0f;
            if (photoViewer.I3) {
            }
            if (photoViewer.B4.B()) {
            }
            canvas.save();
            int i202 = g0 / 2;
            int i212 = i5 / 2;
            f13 = 2.0f;
            canvas.translate(photoViewer.Y(photoViewer.t4) + i202, photoViewer.Z(photoViewer.t4) + i212);
            float f602 = f4 + 0.0f;
            canvas.translate(f10, f602);
            f14 = f7 - f12;
            canvas.scale(f14, f14);
            float f612 = f6;
            canvas.rotate(f612);
            if (z3) {
            }
            if (photoViewer.t4 == 3) {
                int e03 = photoViewer.e0(0, true);
                he8 he8Var2 = photoViewer.M1;
                int i222 = gl.q.y;
                Typeface typeface2 = gl.a;
                gl.M(20.0f);
                photoViewer.M1.getClass();
                float e022 = (((e03 - he8Var2.X1) - photoViewer.e0(0, false)) / 2.0f) * 1.0f;
                canvas.translate(0.0f, e022);
                if (z3) {
                }
            }
            if (!z4) {
            }
            q = photoViewer.B4.q();
            o = photoViewer.B4.o();
            f15 = g0;
            f16 = q;
            f17 = f15 / f16;
            f18 = i5;
            i6 = i5;
            float f622 = o;
            float f632 = f18 / f622;
            int i232 = o;
            float min52 = Math.min(f17, f632);
            int i242 = q;
            int i252 = (int) (f622 * min52);
            float f642 = (int) (f16 * min52);
            float f652 = i252;
            if (photoViewer.B3) {
            }
            i7 = g0;
            f19 = f14;
            f20 = f15;
            imageReceiver4 = imageReceiver3;
            f21 = f16;
            f22 = f17;
            f23 = f18;
            f24 = f642;
            z5 = false;
            isEmpty = arrayList.isEmpty();
            xe8 xe8Var22 = photoViewer.W4;
            d43 d43Var222 = photoViewer.E1;
            if (!isEmpty) {
            }
            z6 = z5;
            f25 = f11;
            f26 = f652;
            f27 = f8;
            if (z6) {
            }
            canvas.restore();
            if (!z6) {
                canvas.save();
                if (photoViewer.u2) {
                }
                canvas.translate(photoViewer.i0.getX(), photoViewer.i0.getY());
                canvas.scale(photoViewer.i0.getScaleX(), photoViewer.i0.getScaleY(), photoViewer.i0.getPivotX(), photoViewer.i0.getPivotY());
                b4 = photoViewer.E4.b(photoViewer.i0.getBitmapHolder());
                if (b4 != null) {
                }
                canvas.restore();
            }
            imageReceiver5 = imageReceiver4;
            if (imageReceiver5 == photoViewer.A4) {
            }
            canvas.restoreToCount(i4);
            if (i2 != 0) {
            }
        }
        imageReceiver = null;
        imageReceiver2 = photoViewer.C4;
        ArrayList arrayList22 = photoViewer.f7;
        if (imageReceiver != imageReceiver2) {
        }
        if (!photoViewer.Q6) {
        }
        f10 = f52;
        f11 = 1.0f;
        f12 = 0.0f;
        if (photoViewer.I3) {
        }
        if (photoViewer.B4.B()) {
        }
        canvas.save();
        int i2022 = g0 / 2;
        int i2122 = i5 / 2;
        f13 = 2.0f;
        canvas.translate(photoViewer.Y(photoViewer.t4) + i2022, photoViewer.Z(photoViewer.t4) + i2122);
        float f6022 = f4 + 0.0f;
        canvas.translate(f10, f6022);
        f14 = f7 - f12;
        canvas.scale(f14, f14);
        float f6122 = f6;
        canvas.rotate(f6122);
        if (z3) {
        }
        if (photoViewer.t4 == 3) {
        }
        if (!z4) {
        }
        q = photoViewer.B4.q();
        o = photoViewer.B4.o();
        f15 = g0;
        f16 = q;
        f17 = f15 / f16;
        f18 = i5;
        i6 = i5;
        float f6222 = o;
        float f6322 = f18 / f6222;
        int i2322 = o;
        float min522 = Math.min(f17, f6322);
        int i2422 = q;
        int i2522 = (int) (f6222 * min522);
        float f6422 = (int) (f16 * min522);
        float f6522 = i2522;
        if (photoViewer.B3) {
        }
        i7 = g0;
        f19 = f14;
        f20 = f15;
        imageReceiver4 = imageReceiver3;
        f21 = f16;
        f22 = f17;
        f23 = f18;
        f24 = f6422;
        z5 = false;
        isEmpty = arrayList.isEmpty();
        xe8 xe8Var222 = photoViewer.W4;
        d43 d43Var2222 = photoViewer.E1;
        if (!isEmpty) {
        }
        z6 = z5;
        f25 = f11;
        f26 = f6522;
        f27 = f8;
        if (z6) {
        }
        canvas.restore();
        if (!z6) {
        }
        imageReceiver5 = imageReceiver4;
        if (imageReceiver5 == photoViewer.A4) {
        }
        canvas.restoreToCount(i4);
        if (i2 != 0) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:380:0x026c, code lost:
    
        if (y57.n1(((y57) r3.get(0)).k).webpage.url != null) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:697:0x0a83, code lost:
    
        if (r5 == null) goto L543;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0fb1  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:701:0x0a98  */
    /* JADX WARN: Removed duplicated region for block: B:704:0x0aa7  */
    /* JADX WARN: Removed duplicated region for block: B:710:0x0a9e  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x066f  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0f95  */
    /* JADX WARN: Type inference failed for: r15v19 */
    /* JADX WARN: Type inference failed for: r15v20, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v21 */
    /* JADX WARN: Type inference failed for: r1v39, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r6v51, types: [cf8] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P1(boolean z, boolean z2, boolean z3, int i) {
        int i2;
        int i3;
        CharSequence charSequence;
        boolean z4;
        y57 y57Var;
        CharSequence charSequence2;
        String L0;
        y57 y57Var2;
        boolean z5;
        ArrayList arrayList;
        Integer num;
        boolean z6;
        boolean z7;
        jp6 jp6Var;
        boolean z8;
        int i4;
        boolean z9;
        boolean z10;
        long j;
        long j2;
        boolean z11;
        boolean z12;
        boolean z13;
        jp6 jp6Var2;
        CharSequence charSequence3;
        int i5;
        boolean z14;
        int i6;
        rp6 rp6Var;
        boolean z15;
        int i7;
        boolean z16;
        jp6 jp6Var3;
        boolean z17;
        boolean z18;
        boolean z19;
        int i8;
        boolean z20;
        int i10;
        y57 y57Var3;
        String str;
        float f;
        boolean z21;
        TLRPC.Photo photo;
        Integer num2;
        int i11;
        TLRPC.Photo photo2;
        String str2;
        boolean z22;
        cv1 cv1Var;
        ef8 ef8Var;
        String str3;
        int i12;
        boolean z23;
        float f2;
        boolean z24;
        int i13;
        PorterDuffColorFilter porterDuffColorFilter;
        ef8 ef8Var2;
        TLRPC.User h;
        TLRPC.Chat e;
        String str4;
        int i14;
        TLRPC.Photo photo3;
        ArrayList arrayList2;
        String str5;
        r7c r7cVar;
        ArrayList arrayList3;
        boolean z25;
        CharSequence E1;
        TLRPC.Message message;
        int i15;
        String L02;
        CharSequence charSequence4;
        ?? r15;
        int i16;
        boolean z26;
        int i17;
        int e1;
        int i18;
        boolean z27;
        int i19;
        TLRPC.Message message2;
        TLRPC.Message message3;
        PhotoViewer photoViewer = this;
        boolean z28 = z2;
        if (z || photoViewer.P4 != i || z3) {
            int i20 = photoViewer.P4;
            int i21 = 0;
            boolean z29 = i >= i20;
            photoViewer.P4 = i;
            photoViewer.o0(i);
            if (z28) {
                TransitionSet transitionSet = new TransitionSet();
                transitionSet.addTransition(new Fade());
                transitionSet.addTransition(new ChangeBounds());
                transitionSet.setOrdering(0);
                transitionSet.setDuration(220L);
                transitionSet.setInterpolator((TimeInterpolator) t43.f);
                TransitionManager.beginDelayedTransition(photoViewer.I0, transitionSet);
            }
            photoViewer.p0.u(23);
            photoViewer.Q4 = false;
            ArrayList arrayList4 = photoViewer.X6;
            float f3 = 0.0f;
            long j3 = 0;
            if (arrayList4.isEmpty()) {
                ArrayList arrayList5 = photoViewer.d7;
                if (arrayList5.isEmpty()) {
                    ArrayList arrayList6 = photoViewer.Z6;
                    if (arrayList6.isEmpty()) {
                        ArrayList arrayList7 = photoViewer.f7;
                        if (arrayList7.isEmpty()) {
                            i2 = i;
                            bf8 bf8Var = photoViewer.i7;
                            if (bf8Var != null) {
                                int j4 = bf8Var.j();
                                int i22 = photoViewer.P4;
                                if (i22 < 0 || i22 >= j4) {
                                    return;
                                }
                                photoViewer.p0.u(19);
                                photoViewer.p0.u(20);
                                photoViewer.l2 = !ce7.s1(photoViewer.U).E2(photoViewer.D5) && ((y57Var2 = photoViewer.S4) == null || !y57Var2.y2()) && !photoViewer.M0(photoViewer.i7);
                                TL_iv.PageBlock pageBlock = photoViewer.i7.get(photoViewer.P4);
                                CharSequence i23 = photoViewer.i7.i(photoViewer.P4);
                                boolean a = photoViewer.i7.a(photoViewer.P4);
                                if (a) {
                                    boolean z30 = photoViewer.l2;
                                    r7 r7Var = photoViewer.p0;
                                    if (z30) {
                                        r7Var.R(10);
                                    } else {
                                        r7Var.u(10);
                                    }
                                    photoViewer.p0.m();
                                    boolean z31 = photoViewer.s2;
                                    a8 a8Var = photoViewer.w0;
                                    if (z31) {
                                        photoViewer.R1(a8Var, true, true);
                                    } else {
                                        a8Var.setEnabled(false);
                                        photoViewer.Q1(0.5f, photoViewer.w0, true, true);
                                        photoViewer.I0();
                                    }
                                } else {
                                    photoViewer.p0.u(10);
                                    photoViewer.R1(photoViewer.w0, false, true);
                                }
                                if (photoViewer.j0.getVisibility() != 8) {
                                    photoViewer.j0.setVisibility(8);
                                }
                                photoViewer.j0.setTag(null);
                                cf8 cf8Var = photoViewer.O;
                                if (cf8Var != null) {
                                    cf8Var.d(j4 > 1, true);
                                    photoViewer.O.a(photoViewer.P4 + 1, j4);
                                }
                                if (photoViewer.k2 != null || (!photoViewer.i7.a(i2) && photoViewer.i7.e(i2))) {
                                    i3 = 8;
                                    photoViewer.u0.setVisibility(8);
                                    photoViewer.v0.setVisibility(8);
                                    boolean z32 = photoViewer.l2;
                                    r7 r7Var2 = photoViewer.p0;
                                    if (z32) {
                                        r7Var2.R(12);
                                    } else {
                                        r7Var2.u(12);
                                    }
                                    photoViewer.p0.m();
                                    L0 = sc6.L0(2131753956);
                                } else {
                                    L0 = j4 == 1 ? a ? sc6.L0(2131753918) : sc6.L0(2131753933) : null;
                                    photoViewer.u0.setVisibility(photoViewer.l2 ? 0 : 8);
                                    photoViewer.v0.setVisibility(photoViewer.l2 ? 0 : 8);
                                    photoViewer.p0.u(12);
                                    photoViewer.p0.m();
                                    i3 = 8;
                                }
                                photoViewer.m1.b();
                                photoViewer.i7.h(pageBlock);
                                charSequence = L0;
                                y57Var = null;
                                charSequence2 = i23;
                                z4 = z28;
                            } else {
                                i3 = 8;
                                charSequence = null;
                                photoViewer.p0.u(19);
                                photoViewer.p0.u(20);
                                z4 = z28;
                                y57Var = null;
                                charSequence2 = null;
                            }
                        } else {
                            if (i < 0 || i >= arrayList7.size()) {
                                return;
                            }
                            photoViewer.p0.u(19);
                            photoViewer.p0.u(20);
                            Object obj = arrayList7.get(i);
                            if (obj instanceof TLRPC.BotInlineResult) {
                                TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj;
                                photoViewer.X4 = botInlineResult;
                                TLRPC.Document document = botInlineResult.document;
                                z16 = document != null ? y57.J4(document) : botInlineResult.content instanceof TLRPC.TL_webDocument ? botInlineResult.type.equals(MediaStreamTrack.VIDEO_TRACK_KIND) : false;
                                arrayList = arrayList7;
                                i2 = i;
                                z14 = z28;
                                z17 = false;
                                z18 = false;
                                z19 = false;
                                charSequence2 = null;
                                jp6Var3 = null;
                                charSequence3 = null;
                            } else {
                                boolean z33 = obj instanceof rp6;
                                if (z33) {
                                    rp6 rp6Var2 = (rp6) obj;
                                    photoViewer.d5 = rp6Var2.I;
                                    z6 = rp6Var2.d();
                                    z7 = rp6Var2.b;
                                    long j5 = rp6Var2.m;
                                    photoViewer.e5 = j5;
                                    num = 1;
                                    long j6 = rp6Var2.P;
                                    i4 = rp6Var2.E;
                                    arrayList = arrayList7;
                                    z10 = z33;
                                    j = j5;
                                    z9 = false;
                                    jp6Var = rp6Var2.A;
                                    z8 = rp6Var2.c();
                                    j2 = j6;
                                } else {
                                    arrayList = arrayList7;
                                    num = 1;
                                    if (obj instanceof vp6) {
                                        vp6 vp6Var = (vp6) obj;
                                        photoViewer.d5 = vp6Var.g();
                                        photoViewer.e5 = 0L;
                                        jp6Var = vp6Var.A;
                                        j3 = 0;
                                        z6 = false;
                                        if (vp6Var.H) {
                                            z7 = false;
                                            z8 = false;
                                            i4 = 0;
                                            z9 = true;
                                            z10 = z33;
                                            j = j3;
                                            j2 = j;
                                        } else {
                                            z7 = false;
                                        }
                                    } else {
                                        z6 = false;
                                        z7 = false;
                                        jp6Var = null;
                                    }
                                    z8 = false;
                                    i4 = 0;
                                    z9 = false;
                                    z10 = z33;
                                    j = j3;
                                    j2 = j;
                                }
                                int i24 = photoViewer.d2;
                                long j7 = j;
                                if (i24 == 11 && z6) {
                                    z12 = false;
                                    z11 = false;
                                } else {
                                    z11 = z6;
                                    z12 = z7;
                                }
                                if (z12) {
                                    boolean z34 = !photoViewer.s1 ? false : z28;
                                    if (i24 != -1) {
                                        photoViewer.s1 = true;
                                    }
                                    if (z10) {
                                        rp6 rp6Var3 = (rp6) obj;
                                        fhc fhcVar = rp6Var3.s;
                                        if (fhcVar != null) {
                                            boolean z35 = fhcVar.t;
                                            float f4 = fhcVar.d;
                                            f2 = fhcVar.e;
                                            f3 = f4;
                                            z23 = z35;
                                            i12 = fhcVar.f;
                                            str3 = rp6Var3.g;
                                        } else {
                                            str3 = null;
                                            i12 = -1;
                                            z23 = false;
                                            f2 = 1.0f;
                                        }
                                        TLRPC.Photo photo4 = rp6Var3.e;
                                        String str6 = str3;
                                        y57Var3 = rp6Var3.f;
                                        i10 = i12;
                                        str = str6;
                                        z21 = z23;
                                        f = f2;
                                        photo = photo4;
                                    } else {
                                        i10 = -1;
                                        y57Var3 = null;
                                        str = null;
                                        f = 1.0f;
                                        z21 = false;
                                        photo = null;
                                    }
                                    if (i24 != -1) {
                                        y57 y57Var4 = y57Var3;
                                        String str7 = str;
                                        jp6Var2 = jp6Var;
                                        float f5 = f3;
                                        TLRPC.Photo photo5 = photo;
                                        charSequence3 = null;
                                        z13 = z10;
                                        photoViewer.v1(photoViewer.d5, j7, z21, f5, f, i10, j2);
                                        if (photoViewer.i2) {
                                            photoViewer.m2(false, z28);
                                            photoViewer.Y7.setVisibility(8);
                                            photoViewer.a1.setVisibility(8);
                                            photoViewer.a1.setTag(null);
                                            photoViewer.d1.setVisibility(8);
                                            photoViewer.d1.setTag(null);
                                            photoViewer.Z0.setVisibility(8);
                                            photoViewer.Z0.setTag(null);
                                            photoViewer.c1.setVisibility(8);
                                            photoViewer.c1.setTag(null);
                                            photoViewer.b1.setVisibility(8);
                                            photoViewer.b1.setTag(null);
                                            gl.R3(1.0f, photoViewer.f1, false, z28);
                                            gl.R3(1.0f, photoViewer.g1, false, z28);
                                            gl.R3(1.0f, photoViewer.h1, false, z28);
                                            photoViewer.k1.setVisibility(8);
                                        } else {
                                            photoViewer.m2(!z11, z28);
                                            int i25 = photoViewer.d2;
                                            if (i25 == 1 || i25 == 11) {
                                                num2 = num;
                                                i11 = 0;
                                                photoViewer.Y7.setVisibility(0);
                                                photoViewer.a1.setVisibility(8);
                                                photoViewer.a1.setTag(null);
                                                photoViewer.c1.setVisibility(0);
                                                photoViewer.c1.setTag(num2);
                                                photoViewer.b1.setVisibility(0);
                                                photoViewer.b1.setTag(num2);
                                                gl.R3(1.0f, photoViewer.f1, false, z28);
                                                gl.R3(1.0f, photoViewer.g1, false, z28);
                                                gl.R3(1.0f, photoViewer.h1, false, z28);
                                                photoViewer.k1.setVisibility(8);
                                            } else {
                                                photoViewer.Y7.setVisibility(8);
                                                photoViewer.a1.setVisibility(0);
                                                num2 = num;
                                                photoViewer.a1.setTag(num2);
                                                photoViewer.c1.setVisibility(8);
                                                photoViewer.c1.setTag(null);
                                                photoViewer.b1.setVisibility(8);
                                                photoViewer.b1.setTag(null);
                                                gl.R3(1.0f, photoViewer.f1, (photoViewer.e2 || z11) ? false : true, z28);
                                                gl.R3(1.0f, photoViewer.g1, !photoViewer.e2 && z11 && ((ef8Var = photoViewer.d) == null || ef8Var.O()), z28);
                                                if (z11) {
                                                    photoViewer.g1.a(!photoViewer.U0(), true);
                                                }
                                                md8 md8Var = photoViewer.h1;
                                                if (!photoViewer.e2 && !z11 && (cv1Var = photoViewer.k4) != null) {
                                                    if (!cec.D(cv1Var.h())) {
                                                        if (fd2.V(photoViewer.k4.e())) {
                                                            if (i4 < 20) {
                                                                photo2 = photo5;
                                                                str2 = str7;
                                                                if (photo2 == null) {
                                                                }
                                                                z22 = true;
                                                                gl.R3(1.0f, md8Var, z22, z28);
                                                                md8 md8Var2 = photoViewer.h1;
                                                                if (photo2 != null) {
                                                                    md8Var2.a(photo2, y57Var4);
                                                                } else {
                                                                    md8Var2.setImage(str2);
                                                                }
                                                                photoViewer.k1.setVisibility((!photoViewer.e2 || photoViewer.f2) ? 8 : 0);
                                                                i11 = 0;
                                                            }
                                                        }
                                                    }
                                                    photo2 = photo5;
                                                    str2 = str7;
                                                    z22 = true;
                                                    gl.R3(1.0f, md8Var, z22, z28);
                                                    md8 md8Var22 = photoViewer.h1;
                                                    if (photo2 != null) {
                                                    }
                                                    photoViewer.k1.setVisibility((!photoViewer.e2 || photoViewer.f2) ? 8 : 0);
                                                    i11 = 0;
                                                }
                                                photo2 = photo5;
                                                str2 = str7;
                                                z22 = false;
                                                gl.R3(1.0f, md8Var, z22, z28);
                                                md8 md8Var222 = photoViewer.h1;
                                                if (photo2 != null) {
                                                }
                                                photoViewer.k1.setVisibility((!photoViewer.e2 || photoViewer.f2) ? 8 : 0);
                                                i11 = 0;
                                            }
                                            photoViewer.d1.setVisibility(i11);
                                            photoViewer.d1.setTag(num2);
                                            photoViewer.Z0.setVisibility(i11);
                                            photoViewer.Z0.setTag(num2);
                                        }
                                    } else {
                                        z13 = z10;
                                        jp6Var2 = jp6Var;
                                        charSequence3 = null;
                                    }
                                    if (z11 && z13) {
                                        photoViewer.k1.setVisibility((photoViewer.e2 || photoViewer.f2 || photoViewer.d2 == 10) ? 8 : 0);
                                        photoViewer.k1.setPhotoState(z8);
                                    }
                                    i2 = i;
                                    z14 = z34;
                                    i5 = 1;
                                } else {
                                    z13 = z10;
                                    jp6Var2 = jp6Var;
                                    Integer num3 = num;
                                    charSequence3 = null;
                                    photoViewer.m2(false, z28);
                                    photoViewer.Y7.setVisibility(8);
                                    gl.R3(1.0f, photoViewer.f1, false, z28);
                                    gl.R3(1.0f, photoViewer.g1, false, z28);
                                    gl.R3(1.0f, photoViewer.h1, false, z28);
                                    boolean z36 = photoViewer.s1 ? false : z28;
                                    photoViewer.s1 = false;
                                    if (!z13 || (z15 = (rp6Var = (rp6) obj).b)) {
                                        i2 = i;
                                        photoViewer.k1.setVisibility(8);
                                    } else {
                                        if (z15 || (i7 = photoViewer.d2) == 11 || i7 == 10) {
                                            i2 = i;
                                        } else {
                                            i2 = i;
                                            if ((photoViewer.O4 == i2 ? photoViewer.k0() : rp6Var.s) == null) {
                                                photoViewer.k1.setVisibility((photoViewer.e2 || photoViewer.f2) ? 8 : 0);
                                                photoViewer.k1.setPhotoState(z8);
                                            }
                                        }
                                        photoViewer.k1.setVisibility(8);
                                    }
                                    if (z9 || (i6 = photoViewer.d2) == 10 || photoViewer.i2) {
                                        photoViewer.Z0.setVisibility(8);
                                        photoViewer.Z0.setTag(null);
                                        photoViewer.a1.setVisibility(8);
                                        photoViewer.c1.setVisibility(8);
                                        photoViewer.b1.setVisibility(8);
                                        photoViewer.d1.setVisibility(8);
                                        photoViewer.d1.setTag(null);
                                    } else {
                                        if (i6 == 4 || i6 == 5) {
                                            photoViewer.Z0.setVisibility(8);
                                            photoViewer.Z0.setTag(null);
                                            photoViewer.d1.setVisibility(8);
                                            photoViewer.d1.setTag(null);
                                        } else {
                                            photoViewer.Z0.setVisibility(0);
                                            photoViewer.Z0.setTag(num3);
                                            photoViewer.d1.setVisibility(0);
                                            photoViewer.d1.setTag(num3);
                                        }
                                        photoViewer.a1.setVisibility(photoViewer.d2 != 1 ? 0 : 8);
                                        photoViewer.c1.setVisibility(photoViewer.d2 != 1 ? 8 : 0);
                                        photoViewer.b1.setVisibility(photoViewer.d2 != 1 ? 8 : 0);
                                    }
                                    if (z28) {
                                        photoViewer.G.k();
                                    }
                                    ef8 ef8Var3 = photoViewer.d;
                                    String B = ef8Var3 != null ? ef8Var3.B(photoViewer.P4) : null;
                                    i5 = 1;
                                    photoViewer.N.a(B != null ? B : "", true);
                                    z14 = z36;
                                }
                                if (z13) {
                                    rp6 rp6Var4 = (rp6) obj;
                                    photoViewer.l5 = rp6Var4.B == 0 && rp6Var4.D == j3 && arrayList.size() == i5;
                                    charSequence2 = photoViewer.u7 ? photoViewer.v7 : rp6Var4.a;
                                    i8 = rp6Var4.x;
                                    z20 = rp6Var4.u;
                                    z18 = rp6Var4.v;
                                    z17 = rp6Var4.w;
                                } else if (obj instanceof vp6) {
                                    vp6 vp6Var2 = (vp6) obj;
                                    charSequence2 = vp6Var2.I;
                                    i8 = vp6Var2.x;
                                    z20 = vp6Var2.u;
                                    z18 = vp6Var2.v;
                                    z17 = vp6Var2.w;
                                } else {
                                    charSequence2 = charSequence3;
                                    z16 = z12;
                                    jp6Var3 = jp6Var2;
                                    z17 = false;
                                    z18 = false;
                                    z19 = false;
                                    i21 = 0;
                                }
                                i21 = i8;
                                z19 = z20;
                                z16 = z12;
                                jp6Var3 = jp6Var2;
                            }
                            if (photoViewer.j0.getVisibility() != 8) {
                                photoViewer.j0.setVisibility(8);
                            }
                            photoViewer.j0.setTag(charSequence3);
                            cf8 cf8Var2 = photoViewer.O;
                            if (cf8Var2 != null) {
                                cf8Var2.d(false, z28);
                            }
                            CharSequence L03 = photoViewer.l5 ? z16 ? sc6.L0(2131753918) : sc6.L0(2131753933) : charSequence3;
                            cv1 cv1Var2 = photoViewer.k4;
                            if (cv1Var2 != null) {
                                z24 = z14;
                                if (cv1Var2.g4 == 3) {
                                    long e7 = cv1Var2.e7();
                                    cv1 cv1Var3 = photoViewer.k4;
                                    if (e7 >= j3) {
                                        h = cv1Var3.getMessagesController().X1(Long.valueOf(e7));
                                        e = null;
                                    } else {
                                        e = cv1Var3.getMessagesController().M0(Long.valueOf(-e7));
                                        h = null;
                                    }
                                } else {
                                    h = cv1Var2.h();
                                    e = photoViewer.k4.e();
                                }
                                if (e != null) {
                                    L03 = e.title;
                                } else if (cec.D(h)) {
                                    L03 = sc6.L0(photoViewer.k4.g4 == 3 ? 2131748049 : 2131745621);
                                } else {
                                    L03 = cec.u(h) ? sc6.L0(2131754237) : cec.r(h);
                                }
                            } else {
                                z24 = z14;
                            }
                            if (L03 == null && (ef8Var2 = photoViewer.d) != null) {
                                L03 = ef8Var2.d0(photoViewer.P4);
                            }
                            int i26 = photoViewer.d2;
                            if (i26 == 0 || i26 == 4 || ((i26 == 2 || i26 == 5) && arrayList.size() > 1)) {
                                photoViewer.O0.a(photoViewer.d.w(photoViewer.P4));
                            }
                            photoViewer.E2(obj);
                            PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(photoViewer.y0(pqb.qg), PorterDuff.Mode.MULTIPLY);
                            photoViewer.V1.setIsVideo(z16);
                            photoViewer.V1.setTimer(i21);
                            photoViewer.W1.setIsVideo(z16);
                            photoViewer.W1.setTimer(i21);
                            photoViewer.Z0.setColorFilter(z18 ? porterDuffColorFilter2 : null);
                            photoViewer.a1.setColorFilter(z17 ? porterDuffColorFilter2 : null);
                            photoViewer.d1.setColorFilter(z19 ? porterDuffColorFilter2 : null);
                            boolean z37 = photoViewer.l5;
                            ImageView imageView = photoViewer.b1;
                            if (z37) {
                                if (jp6Var3 != null) {
                                    boolean z38 = photoViewer.s1;
                                    boolean z39 = jp6Var3.l;
                                    if (!z38 ? z39 : !z39) {
                                        porterDuffColorFilter = porterDuffColorFilter2;
                                        imageView.setColorFilter(porterDuffColorFilter);
                                    }
                                }
                                porterDuffColorFilter = null;
                                imageView.setColorFilter(porterDuffColorFilter);
                            } else {
                                imageView.setColorFilter((jp6Var3 == null || !jp6Var3.l) ? null : porterDuffColorFilter2);
                            }
                            ImageView imageView2 = photoViewer.c1;
                            if (jp6Var3 == null || jp6Var3.k == 0) {
                                porterDuffColorFilter2 = null;
                            }
                            imageView2.setColorFilter(porterDuffColorFilter2);
                            photoViewer.Q4 = photoViewer.j2 && ((i13 = photoViewer.d2) == 0 || i13 == 2 || i13 == -1);
                            charSequence = L03;
                            z4 = z24;
                            y57Var = null;
                            i3 = 8;
                        }
                        z5 = false;
                    } else {
                        if (i < 0 || i >= arrayList6.size()) {
                            return;
                        }
                        photoViewer.p0.u(19);
                        photoViewer.p0.u(20);
                        if (!photoViewer.z5 || photoViewer.e7.isEmpty()) {
                            photoViewer.p0.u(15);
                            photoViewer.p0.u(14);
                            photoViewer.p0.u(7);
                        } else {
                            photoViewer.p0.R(15);
                            boolean L04 = photoViewer.L0();
                            r7 r7Var3 = photoViewer.p0;
                            if (L04) {
                                r7Var3.u(14);
                            } else {
                                r7Var3.R(14);
                            }
                            if (photoViewer.y5 <= 0) {
                                TLRPC.Chat M0 = ce7.s1(photoViewer.U).M0(Long.valueOf(-photoViewer.y5));
                                if (!photoViewer.L0() && !y57.r(photoViewer.U, false, (TLRPC.Message) photoViewer.c7.get(i), M0)) {
                                    photoViewer.p0.u(7);
                                }
                            }
                            photoViewer.p0.R(7);
                        }
                        long j8 = photoViewer.y5;
                        if (j8 != 0) {
                            str4 = fg3.k(pdc.t0, j8);
                            io5 io5Var = (io5) arrayList6.get(i);
                            if (io5Var == null || (photo3 = io5Var.l) == null) {
                                photoViewer.N.a("", z28);
                            } else {
                                photoViewer.N.a(sc6.x(photo3.date, true), z28);
                            }
                            photoViewer.p0.R(23);
                        } else {
                            str4 = null;
                        }
                        ld7 ld7Var = photoViewer.r2;
                        if (ld7Var != null) {
                            ld7Var.b(i, z29);
                        }
                        cf8 cf8Var3 = photoViewer.O;
                        if (cf8Var3 != null) {
                            cf8Var3.d(arrayList6.size() > 1, true);
                            photoViewer.O.a(photoViewer.P4 + 1, arrayList6.size());
                        }
                        String str8 = photoViewer.e4;
                        if (str8 != null) {
                            str4 = str8;
                        } else if (photoViewer.A5) {
                            str4 = sc6.L0(2131753933);
                        }
                        boolean z40 = photoViewer.y5 != 0 && ce7.s1(photoViewer.U).E2(photoViewer.y5);
                        a8 a8Var2 = photoViewer.u0;
                        if (z40) {
                            a8Var2.setVisibility(8);
                            photoViewer.v0.setVisibility(8);
                        } else {
                            a8Var2.setVisibility(0);
                            photoViewer.v0.setVisibility(0);
                        }
                        photoViewer.l2 = !z40;
                        photoViewer.p0.R(9);
                        photoViewer.p0.m();
                        photoViewer.m1.b();
                        photoViewer.Q4 = photoViewer.j2 && ((i14 = photoViewer.d2) == 0 || i14 == 2 || i14 == -1);
                        i2 = i;
                        charSequence = str4;
                        z4 = z28;
                        z5 = false;
                        y57Var = null;
                        charSequence2 = null;
                    }
                } else {
                    photoViewer.l2 = false;
                    photoViewer.p0.R(7);
                    photoViewer.u0.setVisibility(8);
                    photoViewer.v0.setVisibility(8);
                    photoViewer.p0.u(19);
                    photoViewer.p0.u(20);
                    cf8 cf8Var4 = photoViewer.O;
                    if (cf8Var4 != null) {
                        cf8Var4.d(arrayList5.size() > 1, true);
                        photoViewer.O.a(photoViewer.P4 + 1, arrayList5.size());
                    }
                    photoViewer.N.c("");
                    photoViewer.N.a("", z28);
                    y57Var = null;
                    charSequence = null;
                    z4 = z28;
                    z5 = false;
                    i3 = 8;
                    i2 = i;
                    charSequence2 = null;
                }
                boolean z41 = (!photoViewer.Q4 && photoViewer.p2 == null) || photoViewer.d2 == 11;
                photoViewer.R4 = z41;
                photoViewer.G.setBackgroundColor((photoViewer.f2 && !z41 && photoViewer.p2 == null) ? 2130706432 : 0);
                photoViewer.o();
                photoViewer.N.b(photoViewer.R4);
                View view = photoViewer.k0;
                if (photoViewer.R4 || photoViewer.d2 == 11) {
                    i3 = 0;
                }
                view.setVisibility(i3);
                if (photoViewer.t4 == 0) {
                    View view2 = photoViewer.k0;
                    boolean z42 = photoViewer.R4;
                    int i27 = photoViewer.d2;
                    view2.setBackgroundColor(z42 ? i27 == 11 ? 1711276032 : 0 : i27 == 11 ? -16777216 : 2130706432);
                }
                if (charSequence != null) {
                    df8 df8Var = photoViewer.N;
                    if (z28) {
                        if (i20 == i2) {
                            df8Var.d(charSequence, true, true);
                        } else {
                            df8Var.d(charSequence, false, i20 > i2);
                        }
                    } else {
                        df8Var.c(charSequence);
                    }
                }
                photoViewer.J1(y57Var, charSequence2, z5, z4);
            }
            int i28 = photoViewer.P4;
            if (i28 < 0 || i28 >= arrayList4.size()) {
                return;
            }
            y57 y57Var5 = (y57) arrayList4.get(photoViewer.P4);
            y57Var5.f6(false);
            boolean D3 = y57Var5.D3();
            boolean G4 = y57Var5.G4();
            CharSequence b = vh4.b(y57Var5, photoViewer.P5 && !photoViewer.Q5);
            if (y57Var5.Z3() || y57Var5.q4() || (message3 = y57Var5.k) == null) {
                arrayList2 = arrayList4;
                str5 = null;
            } else {
                arrayList2 = arrayList4;
                str5 = sc6.s(message3.date, false);
            }
            photoViewer.N.a(str5, z28);
            boolean z310 = y57Var5.z3();
            boolean z43 = ce7.s1(photoViewer.U).E2(y57Var5.A0()) || ((message2 = y57Var5.k) != null && message2.noforwards) || y57Var5.y2();
            if (!G4 || D3) {
                photoViewer.j0.setVisibility(8);
                photoViewer.j0.setTag(null);
            } else {
                photoViewer.j0.setVisibility(0);
                photoViewer.j0.setTag(1);
            }
            if (z310) {
                z4 = z2;
                photoViewer.R1(photoViewer.E0, false, z4);
                photoViewer.R1(photoViewer.D0, false, z4);
                photoViewer.p0.u(7);
                photoViewer.p0.u(10);
                E1 = y57.n1(y57Var5.k).description;
                photoViewer.l2 = false;
                photoViewer.p0.u(19);
                photoViewer.p0.u(20);
                z5 = false;
                arrayList3 = arrayList2;
            } else {
                z4 = z2;
                r7c r7cVar2 = ce7.s1(photoViewer.U).j4;
                if (i20 != photoViewer.P4) {
                    photoViewer.m5 = false;
                    photoViewer.n5 = null;
                }
                if (r7cVar2.r()) {
                    r7cVar = r7cVar2;
                    photoViewer = this;
                    r7cVar.j(y57Var5, new ip2((Object) this, i, (Object) r7cVar, (Object) y57Var5, (byte) 5));
                } else {
                    r7cVar = r7cVar2;
                }
                if (r7cVar.r() && r7cVar.a(y57Var5, photoViewer.n5)) {
                    boolean z44 = photoViewer.m5;
                    r7 r7Var4 = photoViewer.p0;
                    if (z44) {
                        r7Var4.R(20);
                        photoViewer.p0.u(19);
                    } else {
                        r7Var4.R(19);
                        photoViewer.p0.u(20);
                    }
                } else {
                    photoViewer.p0.u(19);
                    photoViewer.p0.u(20);
                }
                photoViewer.l2 = !z43;
                if (y57Var5.L3() && photoViewer.l2 && !fg3.B(y57Var5.A0())) {
                    photoViewer.p0.R(12);
                }
                cv1 cv1Var4 = photoViewer.k4;
                if (y57Var5.s(null, cv1Var4 != null && cv1Var4.W7()) && photoViewer.w == 0) {
                    photoViewer.p0.R(7);
                } else {
                    photoViewer.p0.u(7);
                }
                photoViewer.p0.m();
                boolean z45 = !D3 && (y57Var5.F0() == null || y57Var5.x() || y57Var5.t1().startsWith("video/")) && !photoViewer.s4 && (((i15 = y57Var5.k.ttl) == 0 || i15 >= 3600) && !z43 && photoViewer.j() && !photoViewer.P5);
                if (photoViewer.s4) {
                    photoViewer.p0.R(10);
                    photoViewer.R1(photoViewer.D0, false, false);
                    photoViewer.R1(photoViewer.w0, true, false);
                    arrayList3 = arrayList2;
                } else if (!G4 || D3) {
                    arrayList3 = arrayList2;
                    photoViewer.s0.setVisibility(8);
                    photoViewer.q0.setVisibility(8);
                    photoViewer.A0.setVisibility(8);
                    photoViewer.p0.u(10);
                    photoViewer.p0.m();
                    boolean z46 = photoViewer.w0.getVisibility() == 0;
                    boolean z47 = y57Var5.o2() && !fg3.B(y57Var5.A0());
                    if (z46) {
                        photoViewer.R1(photoViewer.w0, false, (z47 || z45) ? false : true);
                    }
                    photoViewer.R1(photoViewer.D0, z45, (!z4 || z46 || z47) ? false : true);
                    photoViewer.R1(photoViewer.E0, z47, !z46);
                } else {
                    if (z43) {
                        if (photoViewer.w != 0) {
                            arrayList3 = arrayList2;
                            if (y57.n1(((y57) arrayList3.get(0)).k).webpage != null) {
                            }
                        } else if (y57.n1(y57Var5.k).webpage == null || y57.n1(y57Var5.k).webpage.url == null) {
                            arrayList3 = arrayList2;
                        }
                        photoViewer.p0.u(10);
                        z25 = photoViewer.E0.getVisibility() != 0;
                        if (z25) {
                            photoViewer.R1(photoViewer.E0, false, false);
                        }
                        if (z43) {
                            boolean z48 = photoViewer.s2;
                            a8 a8Var3 = photoViewer.w0;
                            if (z48) {
                                photoViewer.R1(a8Var3, true, !z25 && photoViewer.D0.getAlpha() <= 0.0f);
                            } else {
                                a8Var3.setEnabled(false);
                                photoViewer.Q1(0.5f, photoViewer.w0, true, !z25 && photoViewer.D0.getAlpha() <= 0.0f);
                                photoViewer.I0();
                            }
                        } else {
                            photoViewer.R1(photoViewer.w0, false, true);
                        }
                        photoViewer.R1(photoViewer.D0, false, false);
                        if (y57Var5.o2() || fg3.B(y57Var5.A0())) {
                            photoViewer.p0.u(13);
                        } else {
                            photoViewer.p0.R(13);
                        }
                        photoViewer.p0.m();
                    }
                    arrayList3 = arrayList2;
                    photoViewer.p0.R(10);
                    if (photoViewer.E0.getVisibility() != 0) {
                    }
                    if (z25) {
                    }
                    if (z43) {
                    }
                    photoViewer.R1(photoViewer.D0, false, false);
                    if (y57Var5.o2()) {
                    }
                    photoViewer.p0.u(13);
                    photoViewer.p0.m();
                }
                E1 = ce7.s1(y57Var5.K1).E1(y57Var5.k.restriction_reason);
                if (TextUtils.isEmpty(E1)) {
                    if (!photoViewer.m5 || (message = y57Var5.k) == null || message.translatedText == null || !TextUtils.equals(message.translatedToLanguage, i6c.H0())) {
                        E1 = y57Var5.z;
                        z5 = photoViewer.m5;
                    } else {
                        E1 = s1(y57Var5);
                    }
                }
                z5 = false;
            }
            if (photoViewer.k2 != null) {
                photoViewer.u0.setVisibility(8);
                photoViewer.v0.setVisibility(8);
                photoViewer.p0.u(9);
                photoViewer.R1(photoViewer.D0, false, z4);
                cv1 cv1Var5 = photoViewer.k4;
                if (!y57Var5.s(null, cv1Var5 != null && cv1Var5.W7())) {
                    photoViewer.p0.u(7);
                }
                photoViewer.l2 = !z43;
            }
            if (y57Var5.q4()) {
                cf8 cf8Var5 = photoViewer.O;
                if (cf8Var5 != null) {
                    cf8Var5.d(false, z4);
                }
            } else {
                cv1 cv1Var6 = photoViewer.k4;
                if (cv1Var6 != null && cv1Var6.g4 == 5) {
                    cf8 cf8Var6 = photoViewer.O;
                    if (cf8Var6 != null) {
                        cf8Var6.d(false, z4);
                    }
                } else if (photoViewer.G5 && (photoViewer.E5 != null || !TextUtils.isEmpty(photoViewer.F5))) {
                    cf8 cf8Var7 = photoViewer.O;
                    if (cf8Var7 != null) {
                        cf8Var7.d(true, z4);
                        photoViewer.O.a(photoViewer.P4 + 1, arrayList3.size());
                    }
                } else if (photoViewer.I5 + photoViewer.K5 == 0 || photoViewer.M5) {
                    if (photoViewer.w == 0 && (y57.n1(y57Var5.k) instanceof TLRPC.TL_messageMediaWebPage)) {
                        cf8 cf8Var8 = photoViewer.O;
                        if (cf8Var8 != null) {
                            cf8Var8.d(false, z4);
                        }
                        L02 = photoViewer.s4 ? "YouTube" : y57Var5.x() ? sc6.L0(2131753960) : y57Var5.D3() ? sc6.L0(2131753947) : y57Var5.G4() ? sc6.L0(2131753918) : y57Var5.q3() ? sc6.L0(2131753956) : sc6.L0(2131753933);
                    } else if (z310) {
                        cf8 cf8Var9 = photoViewer.O;
                        if (cf8Var9 != null) {
                            cf8Var9.d(false, z4);
                        }
                        L02 = y57.n1(y57Var5.k).title;
                    } else if (y57Var5.G4()) {
                        cf8 cf8Var10 = photoViewer.O;
                        if (cf8Var10 != null) {
                            cf8Var10.d(false, z4);
                        }
                        L02 = sc6.L0(2131753918);
                    } else if (y57Var5.q3()) {
                        cf8 cf8Var11 = photoViewer.O;
                        if (cf8Var11 != null) {
                            cf8Var11.d(false, z4);
                        }
                        L02 = sc6.L0(2131753956);
                    } else if (y57Var5.F0() != null) {
                        cf8 cf8Var12 = photoViewer.O;
                        if (cf8Var12 != null) {
                            cf8Var12.d(false, z4);
                        }
                        L02 = sc6.L0(2131753960);
                    }
                    charSequence4 = L02;
                    if ((fg3.B(photoViewer.D5) && !photoViewer.s4) || z43) {
                        photoViewer.R1(photoViewer.C0, false, false);
                    }
                    if (!photoViewer.s4 || (((i19 = y57Var5.k.ttl) != 0 && i19 < 3600) || z43)) {
                        photoViewer.l2 = false;
                        photoViewer.u0.setVisibility(8);
                        photoViewer.v0.setVisibility(8);
                        photoViewer.p0.u(9);
                        photoViewer.R1(photoViewer.D0, false, z4);
                    } else {
                        photoViewer.l2 = true;
                        photoViewer.u0.setVisibility(0);
                        photoViewer.v0.setVisibility(0);
                        photoViewer.p0.R(9);
                    }
                    photoViewer.m1.b();
                    charSequence = charSequence4;
                    z28 = z4;
                    i2 = i;
                    charSequence2 = E1;
                    y57Var = y57Var5;
                } else {
                    boolean z49 = photoViewer.P5;
                    boolean[] zArr = photoViewer.O5;
                    if (z49) {
                        if (arrayList3.size() + photoViewer.J5 < photoViewer.I5 + photoViewer.K5 && !photoViewer.N5 && photoViewer.P4 > arrayList3.size() - 5) {
                            if (arrayList3.isEmpty()) {
                                e1 = 0;
                                i17 = 1;
                            } else {
                                i17 = 1;
                                e1 = ((y57) b00.g(1, arrayList3)).e1();
                            }
                            if (!zArr[0] || photoViewer.H5 == 0) {
                                i18 = e1;
                                z27 = false;
                            } else {
                                i18 = (arrayList3.isEmpty() || ((y57) b00.g(i17, arrayList3)).A0() == photoViewer.H5) ? e1 : 0;
                                z27 = true;
                            }
                            if (!photoViewer.d.a0()) {
                                ot6.d0(photoViewer.U).Q0(!z27 ? photoViewer.D5 : photoViewer.H5, 40, i18, 0, photoViewer.B5, photoViewer.C5, 1, photoViewer.c, 0, photoViewer.E5, null);
                                photoViewer.N5 = true;
                            }
                        }
                        if (photoViewer.J5 > 0 && photoViewer.P4 < 5 && !arrayList3.isEmpty()) {
                            int e12 = ((y57) arrayList3.get(0)).e1();
                            if (!photoViewer.d.a0()) {
                                ot6.d0(photoViewer.U).Q0(photoViewer.D5, 40, 0, e12, photoViewer.B5, photoViewer.C5, 1, photoViewer.c, 0, photoViewer.E5, null);
                                photoViewer.N5 = true;
                            }
                        }
                        cf8 cf8Var13 = photoViewer.O;
                        if (cf8Var13 != null) {
                            cf8Var13.d(photoViewer.Q5, z4);
                            cf8 cf8Var14 = photoViewer.O;
                            int i29 = photoViewer.I5 + photoViewer.K5;
                            cf8Var14.a(i29 - (photoViewer.J5 + photoViewer.P4), i29);
                        }
                    } else {
                        if (arrayList3.size() >= photoViewer.I5 + photoViewer.K5 || photoViewer.N5 || photoViewer.P4 >= 5) {
                            r15 = 1;
                        } else {
                            int e13 = arrayList3.isEmpty() ? 0 : ((y57) arrayList3.get(0)).e1();
                            if (!zArr[0] || photoViewer.H5 == 0) {
                                i16 = e13;
                                z26 = false;
                            } else {
                                i16 = (arrayList3.isEmpty() || ((y57) arrayList3.get(0)).A0() == photoViewer.H5) ? e13 : 0;
                                z26 = true;
                            }
                            ot6.d0(photoViewer.U).Q0(!z26 ? photoViewer.D5 : photoViewer.H5, 80, i16, 0, photoViewer.B5, photoViewer.C5, 1, photoViewer.c, 0, photoViewer.E5, null);
                            r15 = 1;
                            photoViewer.N5 = true;
                        }
                        ?? r6 = photoViewer.O;
                        if (r6 != 0) {
                            r6.d(r15, z4);
                            photoViewer.O.a(((photoViewer.I5 + photoViewer.K5) - arrayList3.size()) + photoViewer.P4 + r15, photoViewer.I5 + photoViewer.K5);
                        }
                    }
                }
            }
            charSequence4 = b;
            if (fg3.B(photoViewer.D5)) {
                photoViewer.R1(photoViewer.C0, false, false);
                if (photoViewer.s4) {
                }
                photoViewer.l2 = false;
                photoViewer.u0.setVisibility(8);
                photoViewer.v0.setVisibility(8);
                photoViewer.p0.u(9);
                photoViewer.R1(photoViewer.D0, false, z4);
                photoViewer.m1.b();
                charSequence = charSequence4;
                z28 = z4;
                i2 = i;
                charSequence2 = E1;
                y57Var = y57Var5;
            }
            photoViewer.R1(photoViewer.C0, false, false);
            if (photoViewer.s4) {
            }
            photoViewer.l2 = false;
            photoViewer.u0.setVisibility(8);
            photoViewer.v0.setVisibility(8);
            photoViewer.p0.u(9);
            photoViewer.R1(photoViewer.D0, false, z4);
            photoViewer.m1.b();
            charSequence = charSequence4;
            z28 = z4;
            i2 = i;
            charSequence2 = E1;
            y57Var = y57Var5;
            i3 = 8;
            if (photoViewer.Q4) {
            }
            photoViewer.R4 = z41;
            photoViewer.G.setBackgroundColor((photoViewer.f2 && !z41 && photoViewer.p2 == null) ? 2130706432 : 0);
            photoViewer.o();
            photoViewer.N.b(photoViewer.R4);
            View view3 = photoViewer.k0;
            if (photoViewer.R4) {
            }
            i3 = 0;
            view3.setVisibility(i3);
            if (photoViewer.t4 == 0) {
            }
            if (charSequence != null) {
            }
            photoViewer.J1(y57Var, charSequence2, z5, z4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:75:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x010c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P2() {
        boolean z;
        boolean z2;
        float f;
        float f2;
        int i;
        if (this.G == null) {
            return;
        }
        ArrayList arrayList = null;
        if (this.e8 == 0) {
            this.N.a(null, true);
            return;
        }
        if (!this.I4) {
            this.k1.a(Math.min(this.j8, this.k8), this.p8 && this.e8 > 1, this.r);
        }
        this.I0.requestLayout();
        this.y8 = (long) Math.ceil((this.X7.getRightProgress() - this.X7.getLeftProgress()) * this.n8);
        this.t8 = this.X7.getLeftProgress();
        this.u8 = this.X7.getRightProgress();
        int i2 = this.g8;
        int i3 = (i2 == 90 || i2 == 270) ? this.k8 : this.j8;
        int i4 = this.g8;
        int i5 = (i4 == 90 || i4 == 270) ? this.j8 : this.k8;
        xe8 xe8Var = this.W4;
        if (xe8Var.b != null) {
            ArrayList arrayList2 = xe8Var.f;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                arrayList = this.W4.f;
            }
        } else {
            ArrayList arrayList3 = xe8Var.e;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                arrayList = this.W4.e;
            }
        }
        xe8 xe8Var2 = this.W4;
        String str = xe8Var2.b;
        if (str == null) {
            str = xe8Var2.a;
        }
        if (this.q8 && this.t8 == 0.0f && this.g8 == 0 && this.j8 == this.h8 && this.k8 == this.i8) {
            xe8 xe8Var3 = this.W4;
            if (xe8Var3.c == null && arrayList == null && str == null && xe8Var3.d == null && this.d2 != 1) {
                z = false;
                z2 = this.r;
                int i6 = this.d2;
                if (z2) {
                    boolean z3 = i6 == 1;
                    if (z) {
                        long j = (long) ((this.y8 / this.n8) * ((z3 ? 0L : this.v8) + this.w8));
                        this.x8 = j + ((j / 32768) << 4);
                    } else {
                        float f3 = this.z8;
                        float f4 = this.y8 / this.n8;
                        long j2 = (long) (f3 * f4);
                        this.x8 = j2;
                        if (z3) {
                            this.x8 = j2 - ((long) (f4 * this.v8));
                        }
                    }
                } else {
                    if (i6 == 1) {
                        long j3 = this.y8;
                        i = j3 <= 2000 ? 2600000 : j3 <= 5000 ? 2200000 : 1560000;
                    } else {
                        i = 921600;
                    }
                    long j4 = (long) ((this.y8 / 1000.0f) * (i / 8));
                    this.x8 = j4 + ((j4 / 32768) << 4);
                }
                f = this.t8;
                if (f != 0.0f) {
                    this.r8 = -1L;
                } else {
                    this.r8 = ((long) (f * this.n8)) * 1000;
                }
                f2 = this.u8;
                if (f2 != 1.0f) {
                    this.s8 = -1L;
                } else {
                    this.s8 = ((long) (f2 * this.n8)) * 1000;
                }
                this.I8 = me4.y(String.format("%dx%d", Integer.valueOf(i3), Integer.valueOf(i5)), ", ", me4.y(gl.h0((int) (this.y8 / 1000), false, false), ", ~", gl.j0(this.x8, false, false)));
                this.G.k();
                if (this.e4 != null) {
                    this.N.a(this.r ? sc6.M0(2131744999, "SoundMuted") : this.I8, true);
                    return;
                }
                return;
            }
        }
        z = true;
        z2 = this.r;
        int i62 = this.d2;
        if (z2) {
        }
        f = this.t8;
        if (f != 0.0f) {
        }
        f2 = this.u8;
        if (f2 != 1.0f) {
        }
        this.I8 = me4.y(String.format("%dx%d", Integer.valueOf(i3), Integer.valueOf(i5)), ", ", me4.y(gl.h0((int) (this.y8 / 1000), false, false), ", ~", gl.j0(this.x8, false, false)));
        this.G.k();
        if (this.e4 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Q(Canvas canvas, float f, float f2) {
        boolean z;
        boolean z2;
        ne8 ne8Var;
        boolean z3;
        Matrix matrix;
        a6b a6bVar;
        af8 af8Var;
        lm lmVar;
        x5b[] x5bVarArr;
        if (!this.f7.isEmpty()) {
            if (this.t4 == 1 || this.d2 == 1) {
                z = this.E1.h;
            } else {
                jp6 jp6Var = this.W4.c;
                if (jp6Var != null && jp6Var.l) {
                    z = true;
                }
            }
            if (z) {
                z2 = false;
            } else {
                canvas.save();
                canvas.scale(-1.0f, 1.0f);
                z2 = true;
            }
            if (f > 0.0f) {
                if (!z2) {
                    canvas.save();
                    z2 = true;
                }
                canvas.scale(1.0f - (2.0f * f), 1.0f);
                canvas.skew(0.0f, me4.z(1.0f, f, 4.0f * f, 0.25f));
            }
            ne8Var = this.g0;
            if (ne8Var != null || ne8Var.n.getVisibility() == 0) {
                z3 = this.K4;
                matrix = this.L4;
                if (!z3) {
                    ImageReceiver imageReceiver = this.B4;
                    matrix.preTranslate(imageReceiver.L0, imageReceiver.M0);
                }
                this.o5.h(canvas, false, this.f0, this.n6 == -1);
                this.B4.setAlpha(f2);
                this.B4.h(canvas, null);
                this.o5.h(canvas, true, this.f0, this.n6 == -1);
                a6bVar = this.o5;
                ImageReceiver imageReceiver2 = this.B4;
                af8Var = this.f0;
                lmVar = a6bVar.b;
                lmVar.a = af8Var;
                if ((a6bVar.O == null || lmVar.c > 0.0f) && af8Var != null) {
                    a6bVar.g0 = imageReceiver2.N0;
                    a6bVar.h0 = imageReceiver2.O0;
                    a6bVar.f0.set(matrix);
                    float f3 = (a6bVar.R + a6bVar.S) % 1.0f;
                    float d = lmVar.d(a6bVar.O == null);
                    canvas.drawColor(pqb.p1(d, 1342177280));
                    x5bVarArr = a6bVar.I;
                    if (x5bVarArr != null) {
                        for (x5b x5bVar : x5bVarArr) {
                            if (x5bVar != null) {
                                x5bVar.b(canvas, f3, d, af8Var);
                            }
                        }
                    }
                    af8Var.invalidate();
                }
                this.K4 = true;
            }
            if (z2) {
                return;
            }
            canvas.restore();
            return;
        }
        z = false;
        if (z) {
        }
        if (f > 0.0f) {
        }
        ne8Var = this.g0;
        if (ne8Var != null) {
        }
        z3 = this.K4;
        matrix = this.L4;
        if (!z3) {
        }
        this.o5.h(canvas, false, this.f0, this.n6 == -1);
        this.B4.setAlpha(f2);
        this.B4.h(canvas, null);
        this.o5.h(canvas, true, this.f0, this.n6 == -1);
        a6bVar = this.o5;
        ImageReceiver imageReceiver22 = this.B4;
        af8Var = this.f0;
        lmVar = a6bVar.b;
        lmVar.a = af8Var;
        if (a6bVar.O == null) {
        }
        a6bVar.g0 = imageReceiver22.N0;
        a6bVar.h0 = imageReceiver22.O0;
        a6bVar.f0.set(matrix);
        float f32 = (a6bVar.R + a6bVar.S) % 1.0f;
        float d2 = lmVar.d(a6bVar.O == null);
        canvas.drawColor(pqb.p1(d2, 1342177280));
        x5bVarArr = a6bVar.I;
        if (x5bVarArr != null) {
        }
        af8Var.invalidate();
        this.K4 = true;
        if (z2) {
        }
    }

    public final void Q1(float f, View view, boolean z, boolean z2) {
        HashMap hashMap = this.L0;
        Boolean bool = (Boolean) hashMap.get(view);
        if (bool == null || bool.booleanValue() != z) {
            hashMap.put(view, Boolean.valueOf(z));
            view.animate().cancel();
            float f2 = (z ? 1.0f : 0.0f) * f;
            if (!z2 || bool == null) {
                view.setVisibility(z ? 0 : 8);
                view.setAlpha(f2);
                D2();
            } else {
                if (z) {
                    view.setVisibility(0);
                }
                view.animate().alpha(f2).setDuration(100L).setUpdateListener(new wb8(this, (byte) 4)).setInterpolator(new LinearInterpolator()).withEndAction(new zs6((Object) this, z, (Object) view, (byte) 12)).start();
            }
        }
    }

    public final void Q2() {
        int[] iArr = this.m3;
        Arrays.fill(iArr, 0);
        int[] iArr2 = this.n3;
        Arrays.fill(iArr2, 0);
        bic bicVar = this.G2;
        if (bicVar != null) {
            long max = Math.max(0L, bicVar.S());
            long max2 = Math.max(0L, this.G2.U());
            if (!this.G8 && this.W7.getVisibility() == 0) {
                max2 = (long) ((this.X7.getRightProgress() - this.X7.getLeftProgress()) * max2);
                max = (long) (max - (this.X7.getLeftProgress() * max2));
                if (max > max2) {
                    max = max2;
                }
            }
            long j = max / 1000;
            long j2 = max2 / 1000;
            iArr[0] = (int) (j / 60);
            iArr[1] = (int) (j % 60);
            iArr2[0] = (int) (j2 / 60);
            iArr2[1] = (int) (j2 % 60);
        } else {
            ne8 ne8Var = this.g0;
            if (ne8Var != null && ne8Var.y) {
                long max3 = Math.max(0, ne8Var.getCurrentPosition());
                long max4 = Math.max(0, this.g0.getVideoDuration());
                if (!this.G8 && this.W7.getVisibility() == 0) {
                    max4 = (long) ((this.X7.getRightProgress() - this.X7.getLeftProgress()) * max4);
                    max3 = (long) (max3 - (this.X7.getLeftProgress() * max4));
                    if (max3 > max4) {
                        max3 = max4;
                    }
                }
                long j3 = max3 / 1000;
                long j4 = max4 / 1000;
                iArr[0] = (int) (j3 / 60);
                iArr[1] = (int) (j3 % 60);
                iArr2[0] = (int) (j4 / 60);
                iArr2[1] = (int) (j4 % 60);
            }
        }
        int i = iArr[0];
        String X = i >= 60 ? X(i / 60, i % 60, iArr[1]) : W(i, iArr[1]);
        int i2 = iArr2[0];
        String X2 = i2 >= 60 ? X(i2 / 60, i2 % 60, iArr2[1]) : W(i2, iArr2[1]);
        this.o3.l(X + " / " + X2, false);
        if (Objects.equals(this.j3, X2)) {
            return;
        }
        this.j3 = X2;
        this.i3.requestLayout();
    }

    public final void R(Canvas canvas) {
        float d;
        if (this.R4) {
            if (kha.Z) {
                byte b = this.m4;
                d = this.J8.d(b == 0 || b == 2 || b == 3);
            } else {
                d = 1.0f;
            }
            if (d <= 0.0f) {
                return;
            }
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + ((int) (gl.m * 1.5f));
            int height = this.Q0.getHeight() + gl.n + (this.V1.getVisibility() == 0 ? gl.M(20.0f) + (this.V1.getEditTextHeightClosedKeyboard() / 2) : 0);
            if (this.L7 == null) {
                this.L7 = new Path();
                Paint paint = new Paint(1);
                this.M7 = paint;
                PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
                paint.setXfermode(new PorterDuffXfermode(mode));
                Paint paint2 = new Paint(1);
                this.N7 = paint2;
                paint2.setXfermode(new PorterDuffXfermode(mode));
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                this.O7 = new LinearGradient(0.0f, 0.0f, 0.0f, 16.0f, new int[]{-16777216, 0}, new float[]{0.0f, 1.0f}, tileMode);
                this.P7 = new LinearGradient(0.0f, 0.0f, 0.0f, 16.0f, new int[]{0, -16777216}, new float[]{0.0f, 1.0f}, tileMode);
                this.Q7 = new Matrix();
                this.R7 = new Matrix();
                this.M7.setShader(this.O7);
                this.N7.setShader(this.P7);
            }
            canvas.saveLayerAlpha(0.0f, 0.0f, this.f0.getWidth(), this.f0.getHeight() + gl.n, (int) (d * (this.M0.getAlpha() - 127) * 2.007874f), 31);
            this.L7.rewind();
            Path path = this.L7;
            float width = this.f0.getWidth();
            float f = currentActionBarHeight;
            Path.Direction direction = Path.Direction.CW;
            path.addRect(0.0f, 0.0f, width, f, direction);
            this.L7.addRect(0.0f, (this.f0.getHeight() + gl.n) - height, this.f0.getWidth(), this.f0.getHeight() + gl.n, direction);
            canvas.clipPath(this.L7);
            canvas.drawColor(-16777216);
            P(canvas, this.d0, 0, 0, true, true, false);
            canvas.save();
            this.Q7.reset();
            this.Q7.postScale(1.0f, f / 16.0f);
            this.O7.setLocalMatrix(this.Q7);
            this.M7.setAlpha(ep7.l3);
            canvas.drawRect(0.0f, 0.0f, this.f0.getWidth(), f, this.M7);
            this.R7.reset();
            this.R7.postScale(1.0f, height / 16.0f);
            this.R7.postTranslate(0.0f, (this.f0.getHeight() - height) + gl.n);
            this.P7.setLocalMatrix(this.R7);
            this.N7.setAlpha(ep7.Q2);
            canvas.drawRect(0.0f, (this.f0.getHeight() + gl.n) - height, this.f0.getWidth(), this.f0.getHeight() + gl.n, this.N7);
            canvas.restore();
            canvas.restore();
        }
    }

    public final void R1(View view, boolean z, boolean z2) {
        Q1(1.0f, view, z, z2);
    }

    public final void R2() {
        jic jicVar = this.q3;
        int M = (gl.M(2.0f) + ((jic.S / 2) + (jicVar.f ? jicVar.d : jicVar.b))) - (this.s3.getMeasuredWidth() / 2);
        int M2 = gl.M(10.0f);
        int measuredWidth = (this.i3.getMeasuredWidth() - gl.M(10.0f)) - (this.s3.getMeasuredWidth() / 2);
        zd8 zd8Var = this.s3;
        if (M < M2) {
            zd8Var.setPivotX(Utilities.i((zd8Var.getMeasuredWidth() / 2.0f) - (M2 - M), this.s3.getMeasuredWidth(), 0.0f));
            M = M2;
        } else if (M >= measuredWidth) {
            zd8Var.setPivotX(Utilities.i((zd8Var.getMeasuredWidth() / 2.0f) + (M - measuredWidth), this.s3.getMeasuredWidth(), 0.0f));
            M = measuredWidth;
        } else {
            zd8Var.setPivotX(zd8Var.getMeasuredWidth() / 2.0f);
        }
        this.s3.setTranslationX(M);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void S(float f, float f2, float f3, float f4, Canvas canvas) {
        float f5;
        float f6;
        float alpha;
        boolean z;
        kd8[] kd8VarArr;
        n1a n1aVar;
        ImageView[] imageViewArr;
        ld8 ld8Var;
        bic bicVar;
        boolean z2 = true;
        boolean z3 = !this.s1 || (((ld8Var = this.X7) == null || !ld8Var.r) && ((this.d2 != 1 || this.H2) && !(((bicVar = this.G2) != null && bicVar.c0()) || this.n6 == 5 || this.t4 == 5)));
        if (this.I4 && (U0() || this.S4 != null)) {
            z3 = false;
        }
        if (this.Y0.getVisibility() != 0 && this.x == null) {
            z2 = false;
        }
        if (z3) {
            if (!this.Q6) {
                float f7 = -f;
                float f8 = this.E6;
                if (f7 > f8) {
                    f5 = f8 + f;
                    f6 = f2 == 1.0f ? f3 : 0.0f;
                    alpha = !z2 ? (1.0f - this.Y0.getAlpha()) * f4 : f4;
                    z = this.B3;
                    kd8VarArr = this.X0;
                    if (!z) {
                        alpha *= this.G.getAlpha();
                    } else if (kd8VarArr[0].h == 4) {
                        f6 += (1.0f - this.G.getAlpha()) * gl.O(8.0f);
                    }
                    n1aVar = this.B1;
                    if (n1aVar != null || !n1aVar.a()) {
                        canvas.save();
                        canvas.translate(f5, f6);
                        kd8 kd8Var = kd8VarArr[0];
                        kd8Var.o = 1.0f;
                        kd8Var.e(0, alpha, false);
                        kd8VarArr[0].c(canvas);
                        if (this.K && this.z3) {
                            imageViewArr = this.y3;
                            if (imageViewArr[0].getTag() == null) {
                                ImageView imageView = imageViewArr[0];
                                imageView.setAlpha(Math.min(imageView.getAlpha(), f4));
                            }
                        }
                        canvas.restore();
                    }
                }
            }
            f5 = 0.0f;
            if (f2 == 1.0f) {
            }
            if (!z2) {
            }
            z = this.B3;
            kd8VarArr = this.X0;
            if (!z) {
            }
            n1aVar = this.B1;
            if (n1aVar != null) {
            }
            canvas.save();
            canvas.translate(f5, f6);
            kd8 kd8Var2 = kd8VarArr[0];
            kd8Var2.o = 1.0f;
            kd8Var2.e(0, alpha, false);
            kd8VarArr[0].c(canvas);
            if (this.K) {
                imageViewArr = this.y3;
                if (imageViewArr[0].getTag() == null) {
                }
            }
            canvas.restore();
        }
        if (!z2 || this.B3) {
            return;
        }
        canvas.save();
        canvas.translate(this.Y0.getLeft() + f, (f3 / f2) + this.Y0.getTop());
        this.Y0.draw(canvas);
        canvas.restore();
    }

    public final void S1(boolean z, boolean z2) {
        if (this.s0.getVisibility() != 0) {
            this.x0.f.t("", z, true);
        } else {
            float abs = Math.abs(this.u1 - 1.0f);
            mh2 mh2Var = this.x0;
            if (abs < 0.001f) {
                mh2Var.f.t("", z, true);
            } else {
                mh2Var.f.t(lra.a(this.u1).concat("x"), z, true);
            }
        }
        this.s0.e(z, this.u1);
        drb drbVar = this.J0;
        float f = this.u1;
        a8[] a8VarArr = (a8[]) drbVar.b;
        for (int i = 0; i < a8VarArr.length; i++) {
            if (!z2 || ((i != 0 || Math.abs(f - 0.2f) >= 0.01f) && ((i != 1 || Math.abs(f - 0.5f) >= 0.1f) && ((i != 2 || Math.abs(f - 1.0f) >= 0.1f) && ((i != 3 || Math.abs(f - 1.5f) >= 0.1f) && (i != 4 || Math.abs(f - 2.0f) >= 0.1f)))))) {
                a8VarArr[i].d(-328966, -328966);
            } else {
                a8VarArr[i].d(-9718023, -9718023);
            }
        }
    }

    public final void S2() {
        int s;
        if (this.e8 > 0) {
            if (this.d8 >= this.e8) {
                this.d8 = this.e8 - 1;
            }
            if (this.d2 == 1) {
                float max = Math.max(800.0f / this.h8, 800.0f / this.i8);
                this.j8 = Math.round((this.h8 * max) / 2.0f) << 1;
                this.k8 = Math.round((this.i8 * max) / 2.0f) << 1;
            } else {
                Size h = h();
                this.j8 = h.getWidth();
                this.k8 = h.getHeight();
            }
            if (this.l8 != 0) {
                if (this.d2 == 1) {
                    this.l8 = 1560000;
                    s = this.l8;
                } else if (this.j8 == this.h8 && this.k8 == this.i8) {
                    this.l8 = this.m8;
                    s = MediaController.s(this.j8, this.k8, this.l8, false);
                } else {
                    this.l8 = MediaController.T(this.i8, this.h8, this.m8, this.k8, this.j8);
                    s = MediaController.s(this.j8, this.k8, this.l8, false);
                }
                this.w8 = (long) (((s / 8) * this.n8) / 1000.0f);
            }
        }
    }

    public final boolean T0() {
        return this.I4 && U0() && this.d2 != 1;
    }

    public final void T1(Activity activity, org.telegram.ui.ActionBar.e eVar, kqb kqbVar) {
        boolean z;
        g36 g36Var = this.r7;
        if (g36Var != null) {
            g36Var.a();
            this.r7 = null;
        }
        this.r7 = LaunchActivity.c0();
        Activity parentActivity = activity != null ? activity : eVar.getParentActivity();
        byte b = 0;
        pqb.J(parentActivity, false);
        this.w2 = kqbVar;
        this.l4 = eVar;
        int i = pdc.t0;
        this.U = i;
        this.B4.d = i;
        this.A4.d = i;
        this.C4.d = i;
        od8 od8Var = this.V1;
        if (od8Var != null) {
            od8Var.setAccount(i);
            this.V1.f.k(false);
        }
        pd8 pd8Var = this.W1;
        if (pd8Var != null) {
            pd8Var.setAccount(this.U);
            this.W1.f.k(false);
        }
        a6b a6bVar = this.o5;
        if (a6bVar != null) {
            a6bVar.setCurrentAccount(this.U);
        }
        if (this.E == parentActivity || parentActivity == null) {
            G2();
            return;
        }
        this.s = parentActivity instanceof BubbleActivity;
        this.E = parentActivity;
        this.F = new ContextThemeWrapper(this.E, R.style.Theme_TMessages);
        this.z1 = ViewConfiguration.get(this.E).getScaledTouchSlop();
        byte b2 = 3;
        byte b3 = 1;
        if (d9 == null) {
            d9 = new Drawable[]{this.E.getDrawable(R.drawable.circle_big), this.E.getDrawable(R.drawable.cancel_big), this.E.getDrawable(R.drawable.load_big)};
        }
        this.U6 = new Scroller(parentActivity);
        z zVar = new z(this, parentActivity);
        this.h0 = zVar;
        zVar.setBackground(this.M0);
        this.h0.setFocusable(false);
        ClippingImageView clippingImageView = new ClippingImageView(parentActivity);
        this.i0 = clippingImageView;
        clippingImageView.O = this.j4;
        clippingImageView.L = false;
        clippingImageView.N = false;
        this.h0.addView(clippingImageView, que.c(40.0f, 40));
        af8 af8Var = new af8(this, parentActivity, parentActivity);
        this.f0 = af8Var;
        af8Var.setFocusable(false);
        VideoFramesRewinder videoFramesRewinder = this.b4;
        if (videoFramesRewinder != null) {
            videoFramesRewinder.setParentView(this.f0);
        }
        this.f0.setClipChildren(true);
        this.f0.setClipToPadding(true);
        this.h0.setClipChildren(false);
        this.h0.setClipToPadding(false);
        tl0 tl0Var = new tl0(this.f0);
        this.c0 = tl0Var;
        tl0Var.a = true;
        this.Y = new vc8(this);
        this.b0 = new za9();
        this.a0 = new za9();
        vc8 vc8Var = this.Y;
        ll0 ll0Var = new ll0(vc8Var, vc8Var, vc8Var);
        this.Z = ll0Var;
        ll0Var.e(new plc(this.f0), this.f0);
        this.Z.g = this.b0;
        this.d0 = new xl0(this.c0, this.f0);
        this.h0.addView(this.f0, que.e(-1, -1, 51));
        af8 af8Var2 = this.f0;
        fc8 fc8Var = new fc8(this);
        WeakHashMap weakHashMap = zjc.a;
        rjc.i(af8Var2, fc8Var);
        this.f0.setSystemUiVisibility(1792);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.e0 = layoutParams;
        layoutParams.height = -1;
        layoutParams.format = -3;
        layoutParams.width = -1;
        layoutParams.gravity = 51;
        layoutParams.type = 99;
        gl.m(layoutParams);
        this.e0.flags = -2147286784;
        nz7 nz7Var = new nz7(this.E);
        this.x4 = nz7Var;
        nz7Var.setVideoPosition(new fc8(this));
        this.f0.addView(this.x4, que.c(-2.0f, -2));
        nz7 nz7Var2 = new nz7(this.E);
        this.y4 = nz7Var2;
        this.f0.addView(nz7Var2, que.c(-2.0f, -2));
        nz7 nz7Var3 = new nz7(this.E);
        this.z4 = nz7Var3;
        this.f0.addView(nz7Var3, que.c(-2.0f, -2));
        x10 x10Var = new x10(b2, parentActivity, this);
        this.G = x10Var;
        x10Var.setOverlayTitleAnimation(true);
        this.G.setTitleColor(-1);
        this.G.setSubtitleColor(-1);
        this.G.setBackgroundColor(2130706432);
        this.G.setOccupyStatusBar(!this.s);
        this.G.G(1090519039, false);
        this.G.H(-1, false);
        this.G.setBackButtonImage(R.drawable.ic_ab_back);
        ImageView backButton = this.G.getBackButton();
        this.H = backButton;
        this.I = backButton.getBackground();
        this.J = null;
        df8 df8Var = new df8(parentActivity);
        this.N = df8Var;
        this.G.addView(df8Var, que.e(-1, -1, ep7.D1));
        this.f0.addView(this.G, que.c(-2.0f, -1));
        cf8 cf8Var = new cf8(parentActivity);
        this.O = cf8Var;
        this.f0.addView(cf8Var, que.e(-1, -2, 55));
        this.G.setActionBarMenuOnItemClick(new fd8(this, kqbVar));
        r6 u = this.G.u();
        this.B0 = u;
        u.setOnLayoutListener(new yb8(this, (byte) 19));
        r7 a = this.B0.a(26, R.drawable.menu_delete_old);
        this.F0 = a;
        a.setContentDescription(sc6.L0(2131751555));
        g1f.a(this.F0);
        R1(this.F0, false, false);
        r7 a2 = this.B0.a(11, R.drawable.msg_mask);
        this.E0 = a2;
        a2.setContentDescription(sc6.L0(2131748425));
        r7 a3 = this.B0.a(18, R.drawable.msg_header_draw);
        this.D0 = a3;
        a3.setContentDescription(sc6.L0(2131754805));
        byte b4 = 4;
        r7 a4 = this.B0.a(4, R.drawable.msg_header_share);
        this.C0 = a4;
        a4.setContentDescription(sc6.L0(2131750539));
        r6 r6Var = this.B0;
        mh2 mh2Var = new mh2(this.F, R.drawable.video_settings, new g63());
        this.x0 = mh2Var;
        r7 d = r6Var.d(1, mh2Var);
        this.q0 = d;
        this.x0.setCallback(d.getIconView());
        this.q0.getPopupLayout().setSwipeBackForegroundColor(-14540254);
        this.q0.getPopupLayout().c = true;
        this.q0.getPopupLayout().setFitItems(true);
        this.q0.setMenuXOffset(gl.M(3.0f));
        v7 v7Var = new v7(this.F, kqbVar);
        this.s0 = v7Var;
        byte b5 = 5;
        v7Var.setStops(new float[]{0.5f, 1.0f, 1.5f, 2.0f, 2.5f});
        this.s0.setMinimumWidth(gl.M(196.0f));
        this.s0.setDrawShadow(false);
        this.s0.setBackgroundColor(-14540254);
        this.s0.setTextColor(-1);
        this.s0.setLabel(sc6.L0(2131743231));
        this.s0.setOnValueChange(new gc8(this, (byte) 1));
        this.q0.getPopupLayout().a(this.s0, que.o(-1, 44));
        j8 a5 = this.q0.a(-1);
        this.A0 = a5;
        a5.setColor(-15198184);
        ActionBarPopupWindow$ActionBarPopupWindowLayout popupLayout = this.q0.getPopupLayout();
        drb drbVar = new drb(this.F, new fc8(this));
        this.J0 = drbVar;
        popupLayout.addView(drbVar);
        LinearLayout linearLayout = new LinearLayout(this.F);
        this.y0 = linearLayout;
        linearLayout.setOrientation(1);
        this.q0.getPopupLayout().addView(this.y0);
        a8 e = this.q0.e(22, R.drawable.menu_video_loop, sc6.L0(2131743232));
        this.t0 = e;
        e.setSelectorColor(268435455);
        o10 o10Var = new o10(this, this.F, b3);
        this.H0 = o10Var;
        try {
            o10Var.setRouteSelector(kd1.c(this.F).a());
            z = true;
        } catch (Exception e2) {
            yc4.f(e2);
            z = false;
        }
        this.H0.setVisibility(4);
        if (z) {
            a8 e3 = this.q0.e(24, R.drawable.menu_video_chromecast, sc6.L0(2131743236));
            this.G0 = e3;
            e3.f(false);
            this.G0.setSelectorColor(268435455);
            this.G0.addView(this.H0, 0, que.c(-1.0f, -1));
        }
        this.q0.I(-115203550);
        this.q0.setOnMenuDismiss(new ec8(this, (byte) 9));
        r7 a6 = this.B0.a(0, R.drawable.media_more);
        this.p0 = a6;
        a6.setContentDescription(sc6.L0(2131754834));
        this.p0.setOnClickListener(new mc8(this, b4));
        this.p0.setOnMenuDismiss(new ec8(this, (byte) 10));
        this.p0.getPopupLayout().setSwipeBackForegroundColor(-14540254);
        this.p0.getPopupLayout().c = true;
        this.p0.getPopupLayout().setFitItems(true);
        this.K0 = new lh2(this.F, this.p0.getPopupLayout().getSwipeBack(), new fc8(this));
        a8 i2 = this.p0.i(R.drawable.msg_gallery, null, sc6.L0(2131745649), this.K0.a);
        i2.d(-328966, -328966);
        this.u0 = i2;
        i2.setOnClickListener(new mc8(this, b5));
        j8 a7 = this.p0.a(-1);
        this.v0 = a7;
        a7.setColor(-15198184);
        this.p0.e(10, R.drawable.msg_openin, sc6.L0(2131747515)).d(-328966, -328966);
        a8 e4 = this.p0.e(6, R.drawable.menu_video_pip, sc6.L0(2131746941));
        e4.d(-328966, -328966);
        this.w0 = e4;
        y96 y96Var = new y96(false);
        this.p7 = y96Var;
        a8 f = this.p0.f(y96Var, sc6.L0(2131743235), ep7.J1, true, 0);
        this.o7 = f;
        f.d(-328966, -328966);
        this.o7.setItemHeight(56);
        this.o7.setSelectorColor(268435455);
        this.o7.setRightIcon(R.drawable.msg_settings);
        this.o7.setSubtext(sc6.L0(2131743234));
        this.o7.getRightIcon().setBackground(pqb.e0(536870911, 1));
        int i3 = (sc6.a0 ? 3 : 5) | 16;
        ImageView rightIcon = this.o7.getRightIcon();
        boolean z2 = sc6.a0;
        rightIcon.setLayoutParams(que.d(40, 40.0f, i3, z2 ? 4.0f : 0.0f, 0.0f, z2 ? 0.0f : 4.0f, 0.0f));
        View view = new View(this.F);
        view.setBackgroundColor(536870911);
        boolean z3 = sc6.a0;
        FrameLayout.LayoutParams d2 = que.d(-1, 28.0f, i3, z3 ? 52.0f : 0.0f, 0.0f, z3 ? 0.0f : 52.0f, 0.0f);
        d2.width = 1;
        view.setLayoutParams(d2);
        this.o7.addView(view);
        View[] viewArr = {this.o7.getTextView(), this.o7.getSubtextView()};
        int i4 = 0;
        for (int i5 = 2; i4 < i5; i5 = 2) {
            View view2 = viewArr[i4];
            if (view2 != null) {
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) view2.getLayoutParams();
                layoutParams2.leftMargin = sc6.a0 ? gl.M(60.0f) : 0;
                layoutParams2.rightMargin = sc6.a0 ? 0 : gl.M(60.0f);
                view2.setLayoutParams(layoutParams2);
            }
            i4++;
        }
        this.o7.getRightIcon().setContentDescription(sc6.L0(2131744932));
        byte b6 = 7;
        this.o7.getRightIcon().setOnClickListener(new mc8(this, b6));
        this.p0.u(ep7.J1);
        a8 e5 = this.p0.e(3, R.drawable.msg_media, sc6.L0(2131745067));
        this.r0 = e5;
        e5.d(-328966, -328966);
        this.p0.e(12, R.drawable.msg_gif, sc6.L0(2131745650)).d(-328966, -328966);
        this.p0.e(5, R.drawable.msg_message, sc6.L0(2131745062)).d(-328966, -328966);
        this.p0.e(25, R.drawable.msg_sticker, sc6.L0(2131751661)).d(-328966, -328966);
        this.p0.e(21, R.drawable.menu_reply, sc6.L0(2131745982)).d(-328966, -328966);
        this.p0.e(23, R.drawable.msg_report, sc6.L0(2131745931)).d(-328966, -328966);
        this.p0.e(9, R.drawable.msg_shareout, sc6.L0(2131745179)).d(-328966, -328966);
        this.p0.e(13, R.drawable.msg_sticker, sc6.L0(2131745048)).d(-328966, -328966);
        this.p0.e(14, R.drawable.msg_openprofile, sc6.L0(2131745262)).d(-328966, -328966);
        this.p0.e(19, R.drawable.msg_translate, sc6.L0(2131743603)).d(-328966, -328966);
        this.p0.e(20, R.drawable.msg_translate, sc6.L0(2131749050)).d(-328966, -328966);
        this.p0.e(7, R.drawable.msg_delete, sc6.L0(2131751555)).d(-328966, -328966);
        byte b7 = 8;
        this.p0.e(8, R.drawable.msg_cancel, sc6.L0(2131744488)).d(-328966, -328966);
        this.p0.I(-115203550);
        this.p0.u(19);
        this.p0.u(20);
        S1(false, true);
        this.p0.setPopupItemsSelectorColor(268435455);
        this.p0.setSubMenuDelegate(new gd8(this));
        b6 b6Var = new b6(this.F, (byte) 24);
        this.j0 = b6Var;
        b6Var.setBackgroundColor(2130706432);
        this.f0.addView(this.j0, que.e(-1, 48, 83));
        View view3 = new View(this.F);
        this.k0 = view3;
        view3.setBackgroundColor(this.d2 == 11 ? -16777216 : 2130706432);
        this.h0.addView(this.k0, que.a(-1.0f, this.l0 / gl.p, 87));
        this.w1[0] = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{838860800, 0});
        this.w1[0].setShape(0);
        this.w1[1] = new GradientDrawable(GradientDrawable.Orientation.RIGHT_LEFT, new int[]{838860800, 0});
        this.w1[1].setShape(0);
        ue5 ue5Var = new ue5(this.F, gl.M(10.0f));
        this.m1 = ue5Var;
        this.f0.addView(ue5Var, que.e(-1, 68, 83));
        this.m1.setDelegate(new id8(this));
        for (int i6 = 0; i6 < 3; i6++) {
            this.y3[i6] = new ImageView(this.E);
            this.y3[i6].setImageResource(R.drawable.msg_maxvideo);
            this.y3[i6].setContentDescription(sc6.M0(2131754713, "AccSwitchToFullscreen"));
            this.y3[i6].setScaleType(ImageView.ScaleType.CENTER);
            this.y3[i6].setBackground(pqb.f0(1090519039, 1, -1));
            this.y3[i6].setVisibility(4);
            this.y3[i6].setAlpha(1.0f);
            this.f0.addView(this.y3[i6], que.c(48.0f, 48));
            this.y3[i6].setOnClickListener(new mc8(this, b7));
        }
        this.R = new jd8(null, new g63(), b);
        we8 we8Var = new we8(this.f0.getContext());
        this.R1 = we8Var;
        byte b8 = 3;
        we8Var.setFactory(new zk3(this, b8));
        this.R1.setVisibility(4);
        H1(true);
        int i7 = 0;
        while (i7 < b8) {
            this.X0[i7] = new kd8(this, this.f0);
            this.X0[i7].d(0, false, true);
            i7++;
            b8 = 3;
        }
        gi1 gi1Var = new gi1(this, this.F, kqbVar);
        this.Y0 = gi1Var;
        gi1Var.setUseSelfAlpha(true);
        this.Y0.setProgressColor(-1);
        this.Y0.setSize(gl.M(54.0f));
        this.Y0.setBackgroundResource(R.drawable.circle_big);
        this.Y0.setVisibility(4);
        this.Y0.setAlpha(0.0f);
        this.f0.addView(this.Y0, que.e(64, 64, 17));
        G();
        RadialProgressView radialProgressView = new RadialProgressView(this.E, kqbVar);
        this.V7 = radialProgressView;
        radialProgressView.setProgressColor(-1);
        this.V7.setBackgroundResource(R.drawable.circle_big);
        this.V7.setVisibility(4);
        this.f0.addView(this.V7, que.e(54, 54, 17));
        wa2 wa2Var = new wa2(this.E, (byte) 3);
        this.U7 = wa2Var;
        wa2Var.setBackgroundColor(2130706432);
        this.U7.b();
        this.U7.setTranslationY(gl.M(120.0f));
        ((TextView) this.U7.b).setText(sc6.M0(2131751311, "Done").toUpperCase());
        TextView textView = (TextView) this.U7.b;
        int i8 = pqb.qg;
        nrb.X(textView, i8, kqbVar);
        this.f0.addView(this.U7, que.e(-1, 48, 83));
        ((TextView) this.U7.d).setOnClickListener(new zb8(this, (byte) 2));
        ((TextView) this.U7.b).setOnClickListener(new zb8(this, (byte) 3));
        ihc ihcVar = new ihc(false);
        this.A1 = ihcVar;
        ihcVar.n = new e44(this, (byte) 24);
        af8 af8Var3 = this.f0;
        Objects.requireNonNull(af8Var3);
        this.B1 = new n1a(new h58(af8Var3, (byte) 10), false);
        gf8 gf8Var = new gf8(this.E, this);
        this.T7 = gf8Var;
        gf8Var.setTranslationY(gl.M(120.0f));
        this.T7.setVisibility(4);
        this.T7.setBackgroundColor(2130706432);
        this.f0.addView(this.T7, que.d(-1, 70.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
        new Paint().setColor(2130706432);
        jo0 jo0Var = new jo0(this, this.F);
        this.Q0 = jo0Var;
        this.f0.addView(jo0Var, que.e(-1, -2, 83));
        TextView textView2 = new TextView(this.f0.getContext());
        this.m0 = textView2;
        textView2.setTextSize(1, 15.0f);
        this.m0.setTypeface(gl.o());
        this.m0.setSingleLine(true);
        this.m0.setMaxLines(1);
        TextView textView3 = this.m0;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView3.setEllipsize(truncateAt);
        this.m0.setTextColor(-1);
        this.m0.setGravity(3);
        this.Q0.addView(this.m0, que.d(-1, -2.0f, 51, 20.0f, 23.0f, 84.0f, 0.0f));
        TextView textView4 = new TextView(this.f0.getContext());
        this.n0 = textView4;
        textView4.setTextSize(1, 14.0f);
        this.n0.setSingleLine(true);
        this.n0.setMaxLines(1);
        this.n0.setEllipsize(truncateAt);
        this.n0.setTextColor(-1);
        this.n0.setGravity(3);
        this.Q0.addView(this.n0, que.d(-1, -2.0f, 51, 20.0f, 46.0f, 84.0f, 0.0f));
        TextView textView5 = new TextView(this.f0.getContext());
        this.o0 = textView5;
        int i10 = pqb.Fi;
        nrb.R(textView5, gqb.e(y0(i10), 6.0f), nrb.M(i10), nrb.e(i10), kqbVar);
        TextView textView6 = this.o0;
        int i11 = pqb.Ji;
        nrb.X(textView6, i11, kqbVar);
        this.o0.setEllipsize(truncateAt);
        this.o0.setGravity(17);
        this.o0.setLines(1);
        this.o0.setSingleLine(true);
        this.o0.setText(sc6.M0(2131745261, "SetAsMyPhoto"));
        this.o0.setTextSize(1, 15.0f);
        this.o0.setTypeface(gl.o());
        this.o0.setOnClickListener(new zb8(this, b6));
        this.o0.setVisibility(8);
        this.Q0.addView(this.o0, que.d(-1, 48.0f, 51, 20.0f, 0.0f, 20.0f, 64.0f));
        ld8 ld8Var = new ld8(this.E, this);
        this.X7 = ld8Var;
        ld8Var.setDelegate(new wy0(this));
        FrameLayout frameLayout = new FrameLayout(this.E);
        this.W7 = frameLayout;
        frameLayout.setClipChildren(false);
        this.W7.addView(this.X7, que.e(-1, 54, 83));
        m2(false, false);
        this.f0.addView(this.W7, que.d(-1, 54.0f, 83, 0.0f, 8.0f, 0.0f, 0.0f));
        r7 r7Var = this.F0;
        if (r7Var != null) {
            jl0 a8 = this.Z.a(r7Var);
            a8.q(awd.i(kqbVar));
            a8.s(gl.M(20.0f));
            a8.r(gl.M(7.0f));
            r7Var.setBackground(uk0.d(a8, gl.M(54.0f), gl.M(54.0f)));
        }
        md8 md8Var = new md8(this.E, sc6.L0(2131751165));
        this.h1 = md8Var;
        jl0 a9 = this.Z.a(md8Var);
        a9.q(awd.i(kqbVar));
        md8Var.setBlurredBackgroundDrawable(a9);
        g1f.a(this.h1);
        this.h1.setOnClickListener(new zb8(this, b7));
        this.f0.addView(this.h1, que.d(-1, 32.0f, 87, 60.0f, 0.0f, 60.0f, 0.0f));
        lf8 lf8Var = new lf8(this.E, kqbVar, this.c0);
        this.p5 = lf8Var;
        ut3 ut3Var = lf8Var.c;
        jl0 a10 = this.Z.a(ut3Var);
        a10.q(awd.i(kqbVar));
        ut3Var.setBlurredBackgroundDrawable(a10);
        g1f.a(this.p5.c);
        this.p5.setVisibility(8);
        this.p5.setAlpha(0.0f);
        this.p5.setOnClose(new yb8(this, (byte) 13));
        this.f0.addView(this.p5, que.e(-1, -1, ep7.D1));
        this.p5.b.setOnClickListener(new zb8(this, (byte) 10));
        this.p5.setOnGalleryImage(new ec8(this, (byte) 4));
        c7 c7Var = new c7((byte) 3, this.E, this);
        this.f1 = c7Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        c7Var.setScaleType(scaleType);
        c7 c7Var2 = this.f1;
        el7 el7Var = new el7(this.E);
        this.e1 = el7Var;
        c7Var2.setImageDrawable(el7Var);
        this.f1.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        View view4 = this.f1;
        jl0 a11 = this.Z.a(view4);
        a11.q(awd.i(null));
        a11.r(gl.M(4.0f));
        a11.s(gl.M(16.0f));
        view4.setBackground(a11);
        g1f.a(this.f1);
        this.f0.addView(this.f1, que.d(40, 40.0f, 83, 8.0f, 0.0f, 0.0f, -4.0f));
        this.f1.setOnClickListener(new zb8(this, (byte) 11));
        wa6 wa6Var = new wa6(this.f0.getContext());
        this.g1 = wa6Var;
        wa6Var.setOnClickListener(new zb8(this, (byte) 12));
        this.f0.addView(this.g1, que.d(45, 45.0f, 83, 8.0f, 0.0f, 0.0f, -4.0f));
        Context context = this.f0.getContext();
        z zVar2 = this.h0;
        af8 af8Var4 = this.f0;
        byte b9 = 18;
        od8 od8Var2 = new od8(this, context, zVar2, af8Var4, af8Var4, kqbVar, this.c0, new yb8(this, b9));
        this.V1 = od8Var2;
        od8Var2.setBlurredBackgroundDrawableForMentions(this.Z);
        this.V1.setOnTimerChange(new ec8(this, (byte) 5));
        this.V1.setAccount(this.U);
        this.V1.setOnHeightUpdate(new ec8(this, (byte) 6));
        this.V1.setOnAddPhotoClick(new zb8(this, (byte) 13));
        ContextThemeWrapper contextThemeWrapper = this.F;
        z zVar3 = this.h0;
        af8 af8Var5 = this.f0;
        pd8 pd8Var2 = new pd8(this, contextThemeWrapper, zVar3, af8Var5, af8Var5, kqbVar, this.c0, new yb8(this, b9));
        this.W1 = pd8Var2;
        pd8Var2.setBlurredBackgroundDrawableForMentions(this.Z);
        this.W1.D(true, false);
        this.W1.setOnTimerChange(new ec8(this, (byte) 7));
        this.W1.setAccount(this.U);
        this.W1.setOnHeightUpdate(new ec8(this, (byte) 8));
        this.W1.setOnAddPhotoClick(new zb8(this, (byte) 14));
        qd8 qd8Var = new qd8(this, this.F);
        this.r5 = qd8Var;
        qd8Var.setVisibility(8);
        this.f0.addView(this.r5, que.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        a6b a6bVar2 = new a6b(this.F, kqbVar);
        this.o5 = a6bVar2;
        a6bVar2.setCurrentAccount(this.U);
        this.f0.addView(this.o5, r0.indexOfChild(this.G) - 1, que.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        se8 se8Var = new se8(this);
        this.s5 = se8Var;
        se8Var.setRad(18);
        this.s5.l();
        this.o5.setStickerCutOutBtn(this.s5);
        this.s5.setOnClickListener(new zb8(this, (byte) 15));
        this.s5.setCutOutState(false);
        this.f0.addView(this.s5, que.e(-1, 36, 17));
        LinearLayout linearLayout2 = new LinearLayout(this.E);
        this.t5 = linearLayout2;
        linearLayout2.setOrientation(0);
        se8 se8Var2 = new se8(this);
        this.u5 = se8Var2;
        se8Var2.s0 = true;
        se8Var2.setRad(18);
        this.u5.setEraseState(false);
        this.u5.setOnClickListener(new zb8(this, (byte) 16));
        this.t5.addView(this.u5, que.o(-2, 36));
        this.t5.addView(new Space(this.E), que.o(12, -1));
        se8 se8Var3 = new se8(this);
        this.v5 = se8Var3;
        se8Var3.s0 = true;
        se8Var3.setRad(18);
        this.v5.setRestoreState(false);
        this.v5.setOnClickListener(new zb8(this, (byte) 17));
        this.t5.addView(this.v5, que.o(-2, 36));
        this.f0.addView(this.t5, que.e(-2, 36, 17));
        se8 se8Var4 = new se8(this);
        this.w5 = se8Var4;
        se8Var4.setUndoState(false);
        this.w5.setRad(18);
        se8 se8Var5 = this.w5;
        se8Var5.s0 = true;
        se8Var5.setOnClickListener(new zb8(this, b9));
        this.f0.addView(this.w5, que.e(-2, 36, 17));
        se8 se8Var6 = new se8(this);
        this.x5 = se8Var6;
        se8Var6.setOutlineState(false);
        this.x5.setRad(18);
        se8 se8Var7 = this.x5;
        se8Var7.s0 = true;
        se8Var7.setOnClickListener(new zb8(this, (byte) 19));
        this.f0.addView(this.x5, que.e(-2, 36, 17));
        f2(false, false);
        k2(false, false);
        f36 f36Var = new f36((byte) 11, this.E, this);
        this.Y1 = f36Var;
        f36Var.addView(this.V1, que.e(-1, -1, 83));
        this.f0.addView(this.Y1, que.d(-1, -1.0f, 83, 0.0f, 8.0f, 0.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(this.E);
        this.Z1 = frameLayout2;
        frameLayout2.addView(this.W1, que.e(-1, -1, 51));
        this.f0.addView(this.Z1, que.d(-1, -1.0f, 51, 0.0f, 8.0f, 0.0f, 0.0f));
        FrameLayout frameLayout3 = new FrameLayout(this.E);
        this.R0 = frameLayout3;
        this.f0.addView(frameLayout3, que.d(-1, 120.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        FrameLayout frameLayout4 = new FrameLayout(this.E);
        this.S0 = frameLayout4;
        this.f0.addView(frameLayout4, que.d(-1, 120.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView7 = new TextView(this.E);
        this.Y7 = textView7;
        textView7.setSingleLine(true);
        this.Y7.setVisibility(8);
        this.Y7.setText(sc6.M0(2131752090, "ChooseCover"));
        this.Y7.setGravity(1);
        this.Y7.setTextSize(1, 14.0f);
        this.Y7.setTextColor(-7566196);
        this.f0.addView(this.Y7, que.d(-1, -2.0f, 83, 0.0f, 8.0f, 0.0f, 0.0f));
        mi3 mi3Var = new mi3(this, this.E, kqbVar);
        this.T0 = mi3Var;
        int M = gl.M(52.0f);
        int M2 = gl.M(38.0f);
        mi3Var.L = M;
        mi3Var.M = M2;
        mi3 mi3Var2 = this.T0;
        mi3Var2.t0 = true;
        jl0 a12 = this.Z.a(mi3Var2);
        a12.q(awd.i(kqbVar));
        mi3Var2.setBlurredBackgroundDrawable(a12);
        this.f0.addView(this.T0, que.d(ep7.E1, 120.0f, 85, 0.0f, 0.0f, 8.0f, 2.0f));
        this.T0.setContentDescription(sc6.M0(2131745360, "Send"));
        g1f.a(this.T0);
        this.T0.setOnClickListener(new zb8(this, (byte) 20));
        this.T0.setOnLongClickListener(new ys(this, (byte) 10));
        k95 k95Var = new k95(this.E);
        this.U0 = k95Var;
        View view5 = k95Var.b;
        jl0 a13 = this.Z.a(view5);
        a13.q(awd.i(kqbVar));
        a13.s(gl.M(18.0f));
        a13.r(gl.M(7.0f));
        view5.setBackground(a13);
        View view6 = this.U0.c;
        jl0 a14 = this.Z.a(view6);
        a14.q(awd.i(kqbVar));
        a14.s(gl.M(18.0f));
        a14.r(gl.M(7.0f));
        view6.setBackground(a14);
        this.U0.setVisibility(8);
        this.U0.b.setOnClickListener(new zb8(this, (byte) 21));
        this.U0.c.setOnClickListener(new zb8(this, (byte) 22));
        this.f0.addView(this.U0, que.e(-1, 56, 80));
        drb drbVar2 = new drb((byte) 9, this.E, this);
        this.I0 = drbVar2;
        drbVar2.setOrientation(0);
        this.I0.setPadding(gl.M(2.0f), 0, gl.M(2.0f), 0);
        View view7 = this.I0;
        jl0 a15 = this.Z.a(view7);
        a15.q(awd.i(kqbVar));
        a15.r(gl.M(2.0f));
        a15.s(gl.M(22.0f));
        view7.setBackground(a15);
        this.Q0.addView(this.I0, que.d(-2, 48.0f, 81, 0.0f, 3.0f, 63.0f, 0.0f));
        ImageView imageView = new ImageView(this.E);
        this.a1 = imageView;
        imageView.setScaleType(scaleType);
        this.a1.setImageResource(R.drawable.media_crop);
        ImageView imageView2 = this.a1;
        float M3 = gl.M(22.0f);
        int M4 = gl.M(4.0f);
        int M5 = gl.M(6.0f);
        imageView2.setBackground(pqb.W(M3, 285212671, M4, M5, M4, M5));
        this.I0.addView(this.a1, que.o(48, 48));
        this.a1.setOnClickListener(new zb8(this, (byte) 23));
        this.a1.setContentDescription(sc6.M0(2131751655, "CropImage"));
        ImageView imageView3 = new ImageView(this.E);
        this.c1 = imageView3;
        imageView3.setScaleType(scaleType);
        this.c1.setImageResource(R.drawable.msg_photo_rotate);
        ImageView imageView4 = this.c1;
        float M6 = gl.M(22.0f);
        int M7 = gl.M(4.0f);
        int M8 = gl.M(6.0f);
        imageView4.setBackground(pqb.W(M6, 285212671, M7, M8, M7, M8));
        this.I0.addView(this.c1, que.o(48, 48));
        this.c1.setOnClickListener(new zb8(this, (byte) 24));
        this.c1.setContentDescription(sc6.M0(2131754778, "AccDescrRotate"));
        ImageView imageView5 = new ImageView(this.E);
        this.b1 = imageView5;
        imageView5.setScaleType(scaleType);
        this.b1.setImageResource(R.drawable.media_flip);
        ImageView imageView6 = this.b1;
        float M9 = gl.M(22.0f);
        int M10 = gl.M(4.0f);
        int M11 = gl.M(6.0f);
        imageView6.setBackground(pqb.W(M9, 285212671, M10, M11, M10, M11));
        this.I0.addView(this.b1, que.o(48, 48));
        this.b1.setOnClickListener(new zb8(this, (byte) 25));
        this.b1.setContentDescription(sc6.M0(2131754835, "AccDescrMirror"));
        ImageView imageView7 = new ImageView(this.E);
        this.Z0 = imageView7;
        imageView7.setScaleType(scaleType);
        this.Z0.setImageResource(R.drawable.media_draw);
        ImageView imageView8 = this.Z0;
        float M12 = gl.M(22.0f);
        int M13 = gl.M(4.0f);
        int M14 = gl.M(6.0f);
        imageView8.setBackground(pqb.W(M12, 285212671, M13, M14, M13, M14));
        this.I0.addView(this.Z0, que.o(48, 48));
        this.Z0.setOnClickListener(new zb8(this, (byte) 26));
        this.Z0.setContentDescription(sc6.M0(2131754805, "AccDescrPhotoEditor"));
        zgc zgcVar = new zgc(this.E);
        this.k1 = zgcVar;
        zgcVar.setTag(1);
        zgc zgcVar2 = this.k1;
        float M15 = gl.M(22.0f);
        int M16 = gl.M(4.0f);
        int M17 = gl.M(6.0f);
        zgcVar2.setBackground(pqb.W(M15, 285212671, M16, M17, M16, M17));
        this.d8 = E1();
        this.k1.a(Math.min(this.j8, this.k8), this.p8 && this.e8 > 1, this.r);
        this.k1.setContentDescription(sc6.M0(2131754730, "AccDescrVideoQuality"));
        this.I0.addView(this.k1, que.o(48, 48));
        this.k1.setOnClickListener(new vw5(this, parentActivity, (byte) 22));
        ImageView imageView9 = new ImageView(this.E);
        this.d1 = imageView9;
        imageView9.setScaleType(scaleType);
        this.d1.setImageResource(R.drawable.media_settings);
        ImageView imageView10 = this.d1;
        float M18 = gl.M(22.0f);
        int M19 = gl.M(4.0f);
        int M20 = gl.M(6.0f);
        imageView10.setBackground(pqb.W(M18, 285212671, M19, M20, M19, M20));
        this.I0.addView(this.d1, que.o(48, 48));
        this.d1.setOnClickListener(new zb8(this, (byte) 27));
        this.d1.setContentDescription(sc6.M0(2131754806, "AccDescrPhotoAdjust"));
        wa2 wa2Var2 = new wa2(this.F, (byte) 3);
        this.V0 = wa2Var2;
        wa2Var2.setBackgroundColor(-872415232);
        this.V0.b();
        this.V0.setVisibility(8);
        this.f0.addView(this.V0, que.e(-1, 48, 83));
        ((TextView) this.V0.d).setOnClickListener(new zb8(this, (byte) 28));
        ((TextView) this.V0.b).setOnClickListener(new zb8(this, (byte) 29));
        TextView textView8 = new TextView(this.F);
        this.W0 = textView8;
        textView8.setClickable(false);
        this.W0.setVisibility(8);
        this.W0.setTextSize(1, 14.0f);
        this.W0.setTextColor(-1);
        this.W0.setGravity(17);
        this.W0.setBackgroundDrawable(pqb.e0(-12763843, 0));
        this.W0.setPadding(gl.M(20.0f), 0, gl.M(20.0f), 0);
        this.W0.setText(sc6.L0(2131751653).toUpperCase());
        this.W0.setTypeface(gl.o());
        this.V0.addView(this.W0, que.e(-2, -1, 49));
        this.W0.setOnClickListener(new mc8(this, (byte) 0));
        ov4 ov4Var = new ov4(this.f0.getContext(), this);
        this.q6 = ov4Var;
        ov4Var.v = false;
        this.r6 = true;
        ov4Var.h = this;
        fc8 fc8Var2 = new fc8(this);
        this.B4.p0(this.f0);
        ImageReceiver imageReceiver = this.B4;
        imageReceiver.l1 = (byte) 2;
        imageReceiver.K0 = true;
        imageReceiver.h1 = fc8Var2;
        this.A4.p0(this.f0);
        ImageReceiver imageReceiver2 = this.A4;
        imageReceiver2.l1 = (byte) 2;
        imageReceiver2.K0 = true;
        imageReceiver2.h1 = fc8Var2;
        this.C4.p0(this.f0);
        ImageReceiver imageReceiver3 = this.C4;
        imageReceiver3.l1 = (byte) 2;
        imageReceiver3.K0 = true;
        imageReceiver3.h1 = fc8Var2;
        int rotation = ((WindowManager) org.telegram.messenger.a.b.getSystemService("window")).getDefaultDisplay().getRotation();
        CheckBox checkBox = new CheckBox(this.f0.getContext(), R.drawable.selectphoto_large);
        this.O0 = checkBox;
        checkBox.setDrawBackground(true);
        this.O0.setHasBorder(true);
        this.O0.setSize(34);
        this.O0.setCheckOffset(gl.M(1.0f));
        this.O0.c(y0(i8), -1);
        this.O0.setVisibility(8);
        this.f0.addView(this.O0, que.d(34, 34.0f, 53, 0.0f, (rotation == 3 || rotation == 1) ? 61.0f : 71.0f, 11.0f, 0.0f));
        if (!this.s) {
            ((FrameLayout.LayoutParams) this.O0.getLayoutParams()).topMargin += gl.m;
        }
        this.O0.setOnClickListener(new mc8(this, (byte) 1));
        CounterView counterView = new CounterView(this.E);
        this.P0 = counterView;
        this.f0.addView(counterView, que.d(40, 40.0f, 53, 0.0f, (rotation == 3 || rotation == 1) ? 58.0f : 68.0f, 64.0f, 0.0f));
        if (!this.s) {
            ((FrameLayout.LayoutParams) this.P0.getLayoutParams()).topMargin += gl.m;
        }
        this.P0.setOnClickListener(new mc8(this, (byte) 2));
        jf8 jf8Var = new jf8(this.E);
        this.p1 = jf8Var;
        jf8Var.setVisibility(8);
        this.p1.setAlpha(0.0f);
        this.p1.setLayoutManager(new zr((byte) 11, 0, true));
        jf8 jf8Var2 = this.p1;
        s20 s20Var = new s20(this, this.E, (byte) 13);
        this.q1 = s20Var;
        jf8Var2.setAdapter(s20Var);
        this.f0.addView(this.p1, que.e(-1, ep7.n1, 51));
        this.p1.setOnItemClickListener(new wh4(this, (byte) 19));
        UndoView undoView = new UndoView(this.F, null, false, kqbVar);
        this.o1 = undoView;
        undoView.setAdditionalTranslationY(gl.M(112.0f));
        this.o1.h(-115203550, -1);
        this.f0.addView(this.o1, que.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        if (gl.B1()) {
            View view8 = new View(this.F);
            this.T3 = view8;
            view8.setContentDescription(sc6.M0(2131754925, "AccActionPlay"));
            this.T3.setFocusable(true);
            this.T3.setOnClickListener(new mc8(this, (byte) 3));
            this.f0.addView(this.T3, que.e(64, 64, 17));
        }
        nrb.R(this.o0, gqb.e(y0(i10), 6.0f), nrb.M(i10), nrb.e(i10), kqbVar);
        nrb.X(this.o0, i11, kqbVar);
        jd8 jd8Var = this.R;
        jd8Var.j0 = true;
        jd8Var.h0 = false;
        bpb m = jd8Var.m(this.h0.getContext());
        gl.C2(m);
        this.f0.addView(m);
        this.R.Q(this.f0);
        this.R.P();
        this.a.a(false, false);
    }

    public final boolean T2() {
        wo5 wo5Var = this.p2;
        return (wo5Var == null || !wo5Var.d || wo5Var.e) ? false : true;
    }

    public final void U(TLRPC.Document document, TLRPC.Document document2, boolean z, c cVar) {
        this.z7 = document;
        this.y7 = document2;
        this.A7 = z;
        this.B7 = false;
        this.C7 = cVar;
        this.a6 = 0.0f;
        this.e6 = 0.0f;
        if (this.o5 != null) {
            se8 se8Var = this.x5;
            if (se8Var != null) {
                se8Var.m(false, false);
            }
            this.o5.c();
            ArrayList arrayList = this.q5;
            if (arrayList != null) {
                arrayList.clear();
            }
        }
        if (this.z7 != null) {
            ArrayList arrayList2 = this.q5;
            if (arrayList2 == null) {
                this.q5 = new ArrayList();
            } else {
                arrayList2.clear();
            }
            TLRPC.Document document3 = this.z7;
            int i = this.U;
            ArrayList arrayList3 = null;
            if (document3 != null) {
                ArrayList arrayList4 = new ArrayList();
                int size = document3.attributes.size();
                for (int i2 = 0; i2 < size; i2++) {
                    TLRPC.DocumentAttribute documentAttribute = document3.attributes.get(i2);
                    if ((documentAttribute instanceof TLRPC.TL_documentAttributeCustomEmoji) || (documentAttribute instanceof TLRPC.TL_documentAttributeSticker)) {
                        TLRPC.TL_messages_stickerSet n0 = ot6.d0(i).n0(documentAttribute.stickerset, true);
                        if (n0 != null && n0.packs != null) {
                            for (int i3 = 0; i3 < n0.packs.size(); i3++) {
                                TLRPC.TL_stickerPack tL_stickerPack = n0.packs.get(i3);
                                if (tL_stickerPack.documents.contains(Long.valueOf(document3.id)) && yv3.g(tL_stickerPack.emoticon) != null) {
                                    arrayList4.add(tL_stickerPack.emoticon);
                                }
                            }
                        }
                        if (arrayList4.isEmpty()) {
                            if (!TextUtils.isEmpty(documentAttribute.alt) && yv3.g(documentAttribute.alt) != null) {
                                arrayList4.add(documentAttribute.alt);
                            }
                        }
                        arrayList3 = arrayList4;
                        break;
                    }
                }
            }
            if (arrayList3 != null) {
                this.q5.addAll(arrayList3);
            }
        }
        se8 se8Var2 = this.s5;
        if (se8Var2 != null) {
            se8Var2.setCutOutState(false);
        }
        k2(true, false);
        ImageView imageView = this.d1;
        if (imageView != null) {
            imageView.setAlpha(this.A7 ? 0.4f : 1.0f);
        }
    }

    public final boolean U0() {
        if (this.d2 == 11) {
            return true;
        }
        int i = this.O4;
        if (i < 0) {
            return false;
        }
        ArrayList arrayList = this.f7;
        if (i >= arrayList.size()) {
            return false;
        }
        ef8 ef8Var = this.d;
        if (ef8Var != null && !ef8Var.O()) {
            return true;
        }
        Object obj = arrayList.get(this.O4);
        if (obj instanceof rp6) {
            return ((rp6) obj).j();
        }
        return false;
    }

    public final void U1(s12 s12Var) {
        this.b2 = s12Var;
        g36 g36Var = this.c2;
        if (g36Var != null) {
            g36Var.a();
            this.c2 = null;
        }
        if (s12Var != null) {
            tfc tfcVar = s12Var.j1;
            if (tfcVar == null) {
                tfcVar = new tfc(s12Var.getWindow());
                s12Var.j1 = tfcVar;
            }
            this.c2 = new g36(tfcVar);
        }
    }

    public final void V() {
        og8 og8Var = this.U8;
        if (og8Var == null || !og8Var.f()) {
            this.U8 = oc3.b().k(this.c9);
        }
    }

    public final boolean V0() {
        return this.e && this.d != null;
    }

    public final void V1() {
        cv1 cv1Var;
        TLRPC.Chat chat;
        ef8 ef8Var = this.d;
        if (ef8Var != null) {
            if (ef8Var.u() != null && this.h > 0 && this.d.u().size() >= this.h && !this.d.w(this.O4)) {
                if (!this.n || (cv1Var = this.k4) == null || (chat = cv1Var.e) == null || fd2.N(chat) || !chat.slowmode_enabled) {
                    return;
                }
                ij.K(this.E, sc6.M0(2131745030, "Slowmode"), sc6.M0(2131745023, "SlowmodeSelectSendError")).o();
                return;
            }
            int D = this.d.D(this.O4, k0());
            boolean w = this.d.w(this.O4);
            this.O0.b(w, true);
            if (D >= 0) {
                s20 s20Var = this.q1;
                if (w) {
                    s20Var.i(D);
                    this.p1.B0(D);
                } else {
                    s20Var.s(D);
                    if (D == 0) {
                        this.q1.g(0);
                    }
                }
            }
            O2();
        }
    }

    public final void W0() {
        WindowManager.LayoutParams layoutParams = this.e0;
        layoutParams.flags = -2147417856;
        layoutParams.softInputMode = ep7.u4;
        try {
            ((WindowManager) this.E.getSystemService("window")).updateViewLayout(this.h0, this.e0);
        } catch (Exception e) {
            yc4.g(e, true);
        }
        this.h0.setFocusable(true);
        this.f0.setFocusable(true);
    }

    public final void W1() {
        float q = this.B4.q();
        float o = this.B4.o();
        if (q == 0.0f || o == 0.0f) {
            return;
        }
        float h0 = h0(this.t4);
        float f0 = f0();
        float min = Math.min(f0 / o, h0 / q);
        float max = Math.max(h0 / ((int) (q * min)), f0 / ((int) (o * min)));
        this.Z5 = max;
        I2(max);
    }

    public final void X0(String str, String str2, Bitmap bitmap, Bitmap bitmap2, float f, boolean z) {
        boolean z2;
        Bitmap.CompressFormat d0 = d0();
        if (bitmap == null) {
            try {
                bitmap = BitmapFactory.decodeFile(str2);
                z2 = true;
            } catch (Throwable th) {
                yc4.g(th, true);
                return;
            }
        } else {
            z2 = false;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float f2 = width;
        if (f2 > f || height > f) {
            float max = Math.max(width, height) / f;
            height = (int) (height / max);
            width = (int) (f2 / max);
        }
        Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Rect rect = new Rect(0, 0, width, height);
        Paint paint = e9;
        if (z) {
            canvas.drawBitmap(bitmap2, (Rect) null, rect, paint);
            canvas.drawBitmap(bitmap, (Rect) null, rect, paint);
        } else {
            canvas.drawBitmap(bitmap, (Rect) null, rect, paint);
            canvas.drawBitmap(bitmap2, (Rect) null, rect, paint);
        }
        FileOutputStream fileOutputStream = new FileOutputStream(new File(str));
        createBitmap.compress(d0, f == 512.0f ? 83 : 87, fileOutputStream);
        try {
            fileOutputStream.close();
        } catch (Exception e) {
            yc4.g(e, true);
        }
        if (z2) {
            bitmap.recycle();
        }
        createBitmap.recycle();
    }

    public final void X1(CharSequence charSequence) {
        df8 df8Var = this.N;
        this.e4 = (String) charSequence;
        df8Var.c(charSequence);
        t2(true, false);
    }

    public final int Y(int i) {
        if (i != 1) {
            if (i != 0) {
                if (i == 5 || i == 4 || i == 3) {
                    return 0;
                }
                return gl.M(14.0f);
            }
            if (this.d2 != 1) {
                return 0;
            }
        }
        return gl.M(16.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:130:0x0138, code lost:
    
        if (r1.exists() == false) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x0178, code lost:
    
        if (r1.exists() != false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003b, code lost:
    
        if (r1.exists() == false) goto L20;
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01e3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01ed A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Y0(boolean z) {
        int i;
        File file;
        Uri uri;
        Uri uri2;
        ArrayList arrayList;
        y57 y57Var;
        TLRPC.Document F0;
        TLRPC.MessageMedia messageMedia;
        y57 y57Var2 = this.S4;
        String[] strArr = this.b5;
        if (y57Var2 == null && this.X4 == null && ((this.i7 == null || strArr[0] == null) && this.d2 != -1)) {
            return;
        }
        this.Q3 = false;
        if (y57Var2 != null) {
            String str = y57Var2.k.attachPath;
            if (str != null && str.length() != 0) {
                file = new File(this.S4.k.attachPath);
            }
            file = null;
            if (file == null) {
                ArrayList arrayList2 = new ArrayList();
                y57 y57Var3 = this.S4;
                TLRPC.Message message = y57Var3.k;
                if (message == null || (messageMedia = message.media) == null || (F0 = messageMedia.document) == null) {
                    F0 = y57Var3.F0();
                } else {
                    arrayList2.addAll(messageMedia.alt_documents);
                }
                if (arrayList2.size() + (F0 != null ? 1 : 0) <= 1) {
                    if (F0 != null) {
                        tc4.H(this.U);
                        file = tc4.K(F0, null, false, true);
                    } else {
                        int size = arrayList2.size();
                        int i2 = this.U;
                        if (size == 1) {
                            tc4.H(i2);
                            file = tc4.K((TLObject) arrayList2.get(0), null, false, true);
                        } else {
                            tc4.H(i2);
                            file = tc4.N(this.S4.k, false, true);
                        }
                    }
                    if (file == null || !file.exists()) {
                        if (F0 != null) {
                            tc4.H(this.U);
                            file = tc4.K(F0, null, true, true);
                        } else if (arrayList2.size() == 1) {
                            tc4.H(this.U);
                            file = tc4.K((TLObject) arrayList2.get(0), null, true, true);
                        } else {
                            file = null;
                        }
                    }
                }
                if (file != null && file.exists()) {
                    arrayList = null;
                } else if (y57.K4(this.S4.k) && ((this.S4.D2(true) || kha.x0) && !fg3.B(y57.B0(this.S4.k)) && this.S4.B())) {
                    int G = tc4.H(this.S4.K1).G(this.S4);
                    arrayList = new ArrayList();
                    arrayList.addAll(bic.X(this.U, F0, arrayList2, G, true));
                    this.Q3 = true;
                    v(0, false);
                    file = null;
                } else {
                    file = null;
                    arrayList = null;
                }
                uri2 = null;
                if (file != null && uri2 == null && arrayList == null) {
                    uri2 = Uri.fromFile(file);
                }
                if (uri2 == null || arrayList != null) {
                    if (this.B5 != 1 && (y57Var = this.S4) != null && !y57Var.x()) {
                        gl.r2(this.S4, this.E, null);
                        return;
                    }
                    y57 y57Var4 = this.S4;
                    t1(arrayList, uri2, true, false, null, y57Var4 == null && y57Var4.D3(), 0L);
                    this.I3 = true;
                }
                if (z) {
                    if (this.S4 != null) {
                        boolean T = tc4.H(this.U).T(strArr[0]);
                        int i3 = this.U;
                        if (T) {
                            tc4.H(i3).g(this.S4.F0());
                        } else {
                            tc4.H(i3).Y(this.S4.F0(), this.S4, 1, 0);
                        }
                    } else {
                        TLRPC.BotInlineResult botInlineResult = this.X4;
                        if (botInlineResult != null) {
                            if (botInlineResult.document != null) {
                                boolean T2 = tc4.H(this.U).T(strArr[0]);
                                int i4 = this.U;
                                if (T2) {
                                    tc4.H(i4).g(this.X4.document);
                                } else {
                                    tc4.H(i4).Y(this.X4.document, this.S4, 1, 0);
                                }
                            } else if (botInlineResult.content instanceof TLRPC.TL_webDocument) {
                                if (ho5.z().C.containsKey(this.X4.content.url)) {
                                    ho5.z().c(this.X4.content.url);
                                } else {
                                    ho5.z().H(this.U, this.X4.content.url, "mp4");
                                }
                            }
                        } else if (this.i7 != null) {
                            boolean T3 = tc4.H(this.U).T(strArr[0]);
                            int i5 = this.U;
                            if (T3) {
                                tc4.H(i5).g((TLRPC.Document) this.i7.d(this.O4));
                            } else {
                                tc4.H(i5).Y((TLRPC.Document) this.i7.d(this.O4), this.i7.g(), 1, 1);
                            }
                        }
                    }
                    Drawable drawable = this.B4.n0;
                    if (drawable instanceof ew7) {
                        ((ew7) drawable).a();
                        return;
                    }
                    return;
                }
                return;
            }
            uri2 = null;
        } else {
            TLRPC.BotInlineResult botInlineResult2 = this.X4;
            if (botInlineResult2 == null) {
                bf8 bf8Var = this.i7;
                if (bf8Var != null) {
                    TLObject d = bf8Var.d(this.O4);
                    if (d instanceof TLRPC.Document) {
                        File b = this.i7.b(this.O4);
                        if (b == null || b.exists()) {
                            uri = null;
                        } else {
                            uri = de4.j(this.U, this.i7.g(), (TLRPC.Document) d);
                            this.Q3 = true;
                        }
                        uri2 = uri;
                        file = b;
                        arrayList = null;
                        if (file != null) {
                            uri2 = Uri.fromFile(file);
                        }
                        if (uri2 == null) {
                        }
                        if (this.B5 != 1) {
                        }
                        y57 y57Var42 = this.S4;
                        t1(arrayList, uri2, true, false, null, y57Var42 == null && y57Var42.D3(), 0L);
                        this.I3 = true;
                    }
                    return;
                }
                if (this.d2 == -1) {
                    ArrayList arrayList3 = this.f7;
                    if (!arrayList3.isEmpty() && (i = this.O4) >= 0 && i < arrayList3.size()) {
                        Object obj = arrayList3.get(this.O4);
                        if (obj instanceof rp6) {
                            file = new File(((rp6) obj).I);
                            uri2 = null;
                        }
                    }
                }
                file = null;
                uri2 = null;
            } else if (botInlineResult2.document != null) {
                tc4.H(this.U);
                file = tc4.J(this.X4.document);
            } else {
                if (botInlineResult2.content instanceof TLRPC.TL_webDocument) {
                    file = new File(tc4.A(4), Utilities.a(this.X4.content.url) + "." + ho5.x(this.X4.content.url, "mp4"));
                }
                file = null;
                uri2 = null;
            }
        }
        arrayList = uri2;
        if (file != null) {
        }
        if (uri2 == null) {
        }
        if (this.B5 != 1) {
        }
        y57 y57Var422 = this.S4;
        t1(arrayList, uri2, true, false, null, y57Var422 == null && y57Var422.D3(), 0L);
        this.I3 = true;
    }

    public final void Y1(boolean z, boolean z2) {
        if (this.l3 != z) {
            b6 b6Var = this.j0;
            if (z) {
                b6Var.setTag(1);
            } else {
                b6Var.setTag(null);
            }
            ValueAnimator valueAnimator = this.k3;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.l3 = z;
            if (z2) {
                if (z) {
                    this.i3.setVisibility(0);
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.i3.getAlpha(), z ? 1.0f : 0.0f);
                ofFloat.setDuration(200L);
                ofFloat.addUpdateListener(new wb8(this, r3));
                ofFloat.addListener(new ee8(this, z, r3));
                this.k3 = ofFloat;
                ofFloat.start();
            } else {
                this.i3.setVisibility(z ? (byte) 0 : (byte) 8);
                this.i3.setAlpha(z ? 1.0f : 0.0f);
            }
            if (this.l2 && this.i7 == null) {
                r7 r7Var = this.p0;
                if (z) {
                    r7Var.S(9);
                } else {
                    r7Var.u(9);
                }
            }
        }
    }

    public final int Z(int i) {
        int M;
        if (i >= 0) {
            if (i == 1 || (i == 0 && this.d2 == 1)) {
                M = gl.M(16.0f);
                if (!this.s) {
                    r0 = gl.m;
                }
            } else {
                if (i == 3 && this.M1 != null) {
                    return this.M1.getAdditionalTop() + gl.M(8.0f) + (this.s ? 0 : gl.m);
                }
                if (i != 0 && i != 4 && i != 5) {
                    M = gl.M(14.0f);
                    if (!this.s) {
                        r0 = gl.m;
                    }
                }
            }
            return M + r0;
        }
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:444:0x0a78, code lost:
    
        if (r2 == 2) goto L459;
     */
    /* JADX WARN: Code restructure failed: missing block: B:445:0x0a8e, code lost:
    
        r52 = r0;
        r53 = r4;
        r54 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:608:0x0ac0, code lost:
    
        if (r1.n6 != 3) goto L475;
     */
    /* JADX WARN: Code restructure failed: missing block: B:723:0x0a80, code lost:
    
        if (r9 == (-1)) goto L453;
     */
    /* JADX WARN: Code restructure failed: missing block: B:729:0x0a8c, code lost:
    
        if (r9 == r8) goto L459;
     */
    /* JADX WARN: Code restructure failed: missing block: B:750:0x09f5, code lost:
    
        if (r1.d2 == 1) goto L419;
     */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0539  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x05c2  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x05e1  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0611  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x079b  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x07c3  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x07c5  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0f9a  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0ff9  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x1014  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x1038  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x10e8  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x113f  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x1146  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x11c2  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x10d8  */
    /* JADX WARN: Removed duplicated region for block: B:397:0x0808  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x08bc  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x08fd A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:426:0x0a1c  */
    /* JADX WARN: Removed duplicated region for block: B:436:0x0a5e  */
    /* JADX WARN: Removed duplicated region for block: B:449:0x0c9a  */
    /* JADX WARN: Removed duplicated region for block: B:455:0x0cdc  */
    /* JADX WARN: Removed duplicated region for block: B:460:0x0cf0  */
    /* JADX WARN: Removed duplicated region for block: B:464:0x0d1e  */
    /* JADX WARN: Removed duplicated region for block: B:467:0x0d2b  */
    /* JADX WARN: Removed duplicated region for block: B:511:0x0e45  */
    /* JADX WARN: Removed duplicated region for block: B:521:0x0e82  */
    /* JADX WARN: Removed duplicated region for block: B:528:0x0e9d  */
    /* JADX WARN: Removed duplicated region for block: B:536:0x0eb0  */
    /* JADX WARN: Removed duplicated region for block: B:540:0x0eca  */
    /* JADX WARN: Removed duplicated region for block: B:550:0x0eef  */
    /* JADX WARN: Removed duplicated region for block: B:578:0x0f7d A[EDGE_INSN: B:578:0x0f7d->B:579:0x0f7d BREAK  A[LOOP:1: B:548:0x0eea->B:563:0x0f79], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:589:0x0e76  */
    /* JADX WARN: Removed duplicated region for block: B:591:0x0d0b  */
    /* JADX WARN: Removed duplicated region for block: B:594:0x0cc1  */
    /* JADX WARN: Removed duplicated region for block: B:621:0x0b0e  */
    /* JADX WARN: Removed duplicated region for block: B:624:0x0b19 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:635:0x0b5b  */
    /* JADX WARN: Removed duplicated region for block: B:645:0x0b80 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:664:0x0c18  */
    /* JADX WARN: Removed duplicated region for block: B:667:0x0c28  */
    /* JADX WARN: Removed duplicated region for block: B:670:0x0c3e  */
    /* JADX WARN: Removed duplicated region for block: B:673:0x0c55  */
    /* JADX WARN: Removed duplicated region for block: B:676:0x0c5d  */
    /* JADX WARN: Removed duplicated region for block: B:685:0x0c79  */
    /* JADX WARN: Removed duplicated region for block: B:689:0x0bbc  */
    /* JADX WARN: Removed duplicated region for block: B:698:0x0be8  */
    /* JADX WARN: Removed duplicated region for block: B:701:0x0bf1  */
    /* JADX WARN: Removed duplicated region for block: B:732:0x0c83  */
    /* JADX WARN: Removed duplicated region for block: B:757:0x0814  */
    /* JADX WARN: Removed duplicated region for block: B:778:0x06c2  */
    /* JADX WARN: Removed duplicated region for block: B:782:0x05dc  */
    /* JADX WARN: Removed duplicated region for block: B:786:0x0663  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Z0(Canvas canvas) {
        Canvas canvas2;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        int i;
        float f10;
        int i2;
        kd8[] kd8VarArr;
        float f11;
        Canvas canvas3;
        float f12;
        ArrayList arrayList;
        long j;
        long j2;
        float f13;
        ImageView[] imageViewArr;
        float f14;
        float f15;
        float f16;
        boolean z;
        boolean z2;
        boolean z3;
        float f17;
        Matrix matrix;
        ge8 ge8Var;
        a6b a6bVar;
        float f18;
        float f19;
        float f20;
        ArrayList arrayList2;
        float f21;
        int i3;
        float f22;
        float f23;
        float f24;
        float f25;
        int i4;
        float f26;
        Matrix matrix2;
        float f27;
        float f28;
        ImageView[] imageViewArr2;
        float f29;
        float f30;
        Canvas canvas4;
        ArrayList arrayList3;
        boolean z4;
        int q;
        int o;
        boolean z5;
        int i5;
        int i6;
        float f31;
        float f32;
        int i7;
        float f33;
        float f34;
        int i8;
        int i10;
        byte b;
        float f35;
        float f36;
        boolean z6;
        float f37;
        float f38;
        Canvas canvas5;
        float f39;
        byte b2;
        long j3;
        float f40;
        int i11;
        GradientDrawable[] gradientDrawableArr;
        Canvas canvas6;
        float f41;
        float f42;
        float f43;
        int i12;
        float f44;
        float f45;
        float f46;
        float f47;
        int i13;
        int i14;
        float f48;
        float f49;
        float f50;
        float f51;
        float f52;
        int i15;
        float f53;
        float f54;
        int i16;
        int i17;
        TextureView textureView;
        float f55;
        float f56;
        float f57;
        int i18;
        float f58;
        int i19;
        int i20;
        boolean z7;
        int i21;
        boolean z8;
        ImageReceiver imageReceiver;
        int i22;
        Drawable drawable;
        int i23;
        float f59;
        byte b3;
        int i24;
        boolean z9;
        nz7 nz7Var;
        jp6 jp6Var;
        boolean z10;
        de8 de8Var;
        byte b4;
        float f60;
        float f61;
        float f62;
        float f63;
        float f64;
        float f65;
        n1a n1aVar;
        boolean z11;
        int i25;
        int i26;
        nz7 nz7Var2;
        jp6 jp6Var2;
        float f66;
        int i27;
        int i28;
        de8 de8Var2;
        PhotoViewer photoViewer = this;
        if (a()) {
            RenderNode renderNode = photoViewer.P8;
            if (renderNode == null) {
                renderNode = new RenderNode("photo viewer");
                photoViewer.P8 = renderNode;
            }
            renderNode.setPosition(0, 0, canvas.getWidth(), canvas.getHeight() + gl.n);
            canvas2 = photoViewer.P8.beginRecording();
        } else {
            canvas2 = canvas;
        }
        org.telegram.ui.ActionBar.e eVar = photoViewer.l4;
        float f67 = 1.0f;
        if (eVar != null && eVar.getFragmentView() != null) {
            if (!photoViewer.U6.isFinished() && photoViewer.U6.computeScrollOffset()) {
                if (photoViewer.U6.getStartX() < photoViewer.E6 && photoViewer.U6.getStartX() > photoViewer.D6) {
                    photoViewer.W5 = photoViewer.U6.getCurrX();
                }
                if (photoViewer.U6.getStartY() < photoViewer.G6 && photoViewer.U6.getStartY() > photoViewer.F6) {
                    photoViewer.X5 = photoViewer.U6.getCurrY();
                }
                photoViewer.H0();
                photoViewer.f0.invalidate();
            }
            float abs = Math.abs(photoViewer.X5) / (photoViewer.f0() / 2.0f);
            float f68 = photoViewer.l6;
            if (f68 != 0.0f) {
                abs = me4.A(1.0f, abs, f68, abs);
            }
            float i29 = ((1.0f - Utilities.i(abs, 1.0f, 0.0f)) * 0.1f) + 1.0f;
            if (!l96.e(32768)) {
                i29 = 1.0f;
            }
            View fragmentView = photoViewer.l4.getFragmentView();
            if (fragmentView.getScaleX() != i29 || fragmentView.getScaleY() != i29) {
                fragmentView.setPivotX(fragmentView.getWidth() / 2.0f);
                fragmentView.setPivotY(fragmentView.getHeight() / 2.0f);
                fragmentView.setScaleX(i29);
                fragmentView.setScaleY(i29);
            }
            s12 s12Var = photoViewer.b2;
            if (s12Var != null) {
                ex0 ex0Var = s12Var.c;
                if (ex0Var.getScaleX() != i29 || ex0Var.getScaleY() != i29) {
                    ex0Var.setPivotX(ex0Var.getWidth() / 2.0f);
                    ex0Var.setPivotY(ex0Var.getHeight() / 2.0f);
                    ex0Var.setScaleX(i29);
                    ex0Var.setScaleY(i29);
                }
            }
            byte b5 = photoViewer.m4;
            if (b5 == 1 || b5 == 2 || b5 == 3 || photoViewer.B3) {
                photoViewer.f0.invalidate();
            }
        }
        byte b6 = photoViewer.m4;
        if (b6 == 1) {
            if (photoViewer.u2) {
                canvas.save();
                canvas.translate((photoViewer.r0() / 2.0f) - (photoViewer.w0() / 2.0f), 0.0f);
            }
            if (photoViewer.i0 != null) {
                canvas.save();
                ck9.n(canvas.getHeight(), 2.0f, photoViewer.i0.getCenterY(), photoViewer.i0.getCenterX() - (canvas.getWidth() / 2.0f), canvas);
                float animationProgress = photoViewer.i0.getAnimationProgress();
                f67 = photoViewer.m4 == 1 ? animationProgress : 1.0f - animationProgress;
                canvas.scale(f67, f67, canvas.getWidth() / 2.0f, canvas.getHeight() / 2.0f);
            }
            photoViewer.S(0.0f, 1.0f, 0.0f, f67, canvas);
            Canvas canvas7 = canvas;
            if (photoViewer.i0 != null) {
                canvas7.restore();
            }
            if (photoViewer.u2) {
                canvas7.restore();
            }
            if (photoViewer.i0 != null && canvas2 != canvas7) {
                canvas2.save();
                canvas2.translate(photoViewer.i0.getX(), photoViewer.i0.getY());
                canvas2.scale(photoViewer.i0.getScaleX(), photoViewer.i0.getScaleY());
                photoViewer.i0.draw(canvas2);
                canvas2.restore();
            }
            if (a()) {
                photoViewer.P8.endRecording();
            } else {
                canvas7 = canvas2;
            }
            photoViewer.R(canvas7);
            return;
        }
        if (b6 == 3 || !(photoViewer.e || b6 == 2 || photoViewer.B3)) {
            if (a()) {
                photoViewer.P8.endRecording();
                canvas.drawRenderNode(photoViewer.P8);
                return;
            }
            return;
        }
        if (photoViewer.u2) {
            canvas2.save();
            canvas2.translate((photoViewer.r0() / 2) - (photoViewer.w0() / 2), 0.0f);
        }
        long currentTimeMillis = System.currentTimeMillis();
        long j4 = currentTimeMillis - photoViewer.O3;
        if (j4 > 20) {
            j4 = 17;
        }
        photoViewer.O3 = currentTimeMillis;
        AnimatorSet animatorSet = photoViewer.o6;
        long j5 = j4;
        ArrayList arrayList4 = photoViewer.f7;
        if (animatorSet != null) {
            if (!photoViewer.U6.isFinished()) {
                photoViewer.U6.abortAnimation();
            }
            float f69 = photoViewer.Z5;
            f2 = -1.0f;
            float f70 = photoViewer.d6;
            f = 2.0f;
            float f71 = photoViewer.k6;
            float f72 = ((f70 - f69) * f71) + f69;
            float f73 = photoViewer.a6;
            float A = me4.A(photoViewer.e6, f73, f71, f73);
            float f74 = photoViewer.W5;
            f5 = me4.A(photoViewer.b6, f74, f71, f74);
            float f75 = photoViewer.X5;
            float A2 = me4.A(photoViewer.c6, f75, f71, f75);
            float A3 = me4.A(photoViewer.f6, 0.0f, f71, 0.0f);
            f3 = (f70 == 1.0f && f69 == 1.0f && f74 == 0.0f) ? A2 : -1.0f;
            photoViewer.I2(f72);
            photoViewer.f0.invalidate();
            f4 = A;
            f7 = A2;
            f6 = f72;
            f8 = A3;
        } else {
            f = 2.0f;
            f2 = -1.0f;
            if (photoViewer.m6 != 0) {
                photoViewer.W5 = photoViewer.b6;
                photoViewer.X5 = photoViewer.c6;
                float f76 = photoViewer.d6;
                photoViewer.Z5 = f76;
                photoViewer.a6 = photoViewer.e6;
                photoViewer.m6 = 0L;
                photoViewer.I2(f76);
                photoViewer.Q6 = false;
            }
            if (!photoViewer.U6.isFinished() && photoViewer.U6.computeScrollOffset()) {
                if (photoViewer.U6.getStartX() < photoViewer.E6 && photoViewer.U6.getStartX() > photoViewer.D6) {
                    photoViewer.W5 = photoViewer.U6.getCurrX();
                }
                if (photoViewer.U6.getStartY() < photoViewer.G6 && photoViewer.U6.getStartY() > photoViewer.F6) {
                    photoViewer.X5 = photoViewer.U6.getCurrY();
                }
                photoViewer.H0();
                photoViewer.f0.invalidate();
            }
            if (photoViewer.S6 != 0) {
                photoViewer.m2 = false;
                if (!arrayList4.isEmpty() && (i = photoViewer.O4) >= 0 && i < arrayList4.size()) {
                    Object obj = arrayList4.get(photoViewer.O4);
                    if (obj instanceof kp6) {
                        ((kp6) obj).s = photoViewer.k0();
                    }
                }
                byte b7 = photoViewer.S6;
                if (b7 == 1) {
                    gl.d3(new yb8(photoViewer, (byte) 7));
                } else if (b7 == 2) {
                    gl.d3(new yb8(photoViewer, (byte) 8));
                }
                photoViewer.S6 = (byte) 0;
            }
            float f77 = photoViewer.Z5;
            float f78 = photoViewer.a6;
            f3 = photoViewer.X5;
            f4 = f78;
            f5 = photoViewer.W5;
            f6 = f77;
            f7 = f3;
            f8 = 0.0f;
            if (photoViewer.K6) {
                f3 = -1.0f;
            }
        }
        float f79 = f7 + photoViewer.Y5;
        if (photoViewer.t4 == 3) {
            f79 += photoViewer.M1.X1 / f;
        }
        float f80 = f79;
        ne8 ne8Var = photoViewer.g0;
        if (ne8Var != null) {
            ne8Var.setTranslationY(f80);
        }
        boolean z12 = photoViewer.K;
        ImageView[] imageViewArr3 = photoViewer.y3;
        if (z12) {
            boolean z13 = photoViewer.z3;
            if (f6 <= 1.0001f) {
                if (!z13 && imageViewArr3[0].getTag() == null) {
                    imageViewArr3[0].animate().alpha(1.0f).setDuration(120L).setListener(new wd8(photoViewer, (byte) 8)).start();
                    imageViewArr3[0].setTag(1);
                    photoViewer.z3 = true;
                }
            } else if (z13) {
                imageViewArr3[0].animate().alpha(0.0f).setDuration(120L).setListener(new wd8(photoViewer, (byte) 9)).start();
                imageViewArr3[0].setTag(1);
                photoViewer.z3 = false;
            }
        }
        float f81 = f3;
        int g0 = photoViewer.g0();
        int f0 = photoViewer.f0();
        if (photoViewer.I3 && (de8Var2 = photoViewer.z2) != null && de8Var2.getVisibility() == 0) {
            f0 = photoViewer.A0();
        }
        byte b8 = photoViewer.m4;
        if (b8 != 2 && b8 != 4 && !photoViewer.B3 && !photoViewer.J3) {
            byte b9 = photoViewer.t4;
            BackgroundDrawable backgroundDrawable = photoViewer.M0;
            if (b9 != 0 || (i28 = photoViewer.d2) == 1 || i28 == 11 || photoViewer.Z5 != 1.0f || f81 == f2 || photoViewer.Q6) {
                backgroundDrawable.setAlpha(ep7.d4);
            } else {
                float f82 = g0 / 4.0f;
                backgroundDrawable.setAlpha((int) Math.max(127.0f, (1.0f - (Math.min(Math.abs(f81), f82) / f82)) * 255.0f));
            }
        } else if (b8 == 4) {
            canvas2.drawColor(-16777216);
        }
        photoViewer.r1 = null;
        if (photoViewer.t4 == 0 && (i27 = photoViewer.d2) != 1 && i27 != 11) {
            if (photoViewer.Z5 >= 1.0f && !photoViewer.Q6 && !photoViewer.J6) {
                if (f5 > photoViewer.E6 + gl.M(5.0f)) {
                    photoViewer.r1 = photoViewer.A4;
                } else if (f5 < photoViewer.D6 - gl.M(5.0f)) {
                    photoViewer.r1 = photoViewer.C4;
                } else {
                    photoViewer.m1.setMoveProgress(0.0f);
                }
            }
            photoViewer.I6 = photoViewer.r1 != null;
        }
        for (int i30 = 0; i30 < 3; i30++) {
            if (i30 != 1) {
                if (i30 == 2) {
                    f66 = ((-photoViewer.f0.getMeasuredWidth()) - gl.M(15.0f)) + (f5 - photoViewer.E6);
                } else {
                    float f83 = photoViewer.D6;
                    if (f5 < f83) {
                        f66 = f5 - f83;
                    }
                }
                imageViewArr3[i30].setTranslationX((f66 + photoViewer.f0.getMeasuredWidth()) - gl.M(48.0f));
            }
            f66 = 0.0f;
            imageViewArr3[i30].setTranslationX((f66 + photoViewer.f0.getMeasuredWidth()) - gl.M(48.0f));
        }
        ImageReceiver imageReceiver2 = photoViewer.r1;
        ImageReceiver imageReceiver3 = photoViewer.C4;
        kd8[] kd8VarArr2 = photoViewer.X0;
        if (imageReceiver2 == imageReceiver3) {
            if (!photoViewer.Q6) {
                float f84 = photoViewer.D6;
                if (f5 < f84) {
                    f61 = Math.min(1.0f, (f84 - f5) / g0);
                    f60 = (-g0) - (gl.M(30.0f) / 2);
                    f62 = (1.0f - f61) * 0.3f;
                    if (photoViewer.r1.B()) {
                        f10 = f5;
                        i2 = f0;
                        kd8VarArr = kd8VarArr2;
                        f11 = f4;
                        f63 = f80;
                        arrayList = arrayList4;
                        j = j5;
                        j2 = 0;
                        f13 = f8;
                        imageViewArr = imageViewArr3;
                        f64 = f61;
                        canvas3 = canvas2;
                        f65 = f60;
                    } else {
                        canvas2.save();
                        canvas2.translate(g0 / 2, f0 / 2);
                        canvas2.translate((gl.M(30.0f) / 2) + g0 + f60, 0.0f);
                        float f85 = 1.0f - f62;
                        canvas2.scale(f85, f85);
                        int q2 = photoViewer.r1.q();
                        int o2 = photoViewer.r1.o();
                        float f86 = f61;
                        int i31 = f0;
                        if (photoViewer.J4 || (jp6Var2 = photoViewer.I1) == null) {
                            canvas3 = canvas2;
                            j = j5;
                            j2 = 0;
                            f65 = f60;
                        } else {
                            float f87 = f60;
                            d43 d43Var = photoViewer.G1;
                            if (d43Var.a) {
                                Canvas canvas8 = canvas2;
                                f65 = f87;
                                canvas3 = canvas8;
                                j = j5;
                                j2 = 0;
                                f13 = f8;
                                imageViewArr = imageViewArr3;
                                f64 = f86;
                                kd8VarArr = kd8VarArr2;
                                photoViewer = this;
                                photoViewer.d(canvas3, g0, i31, q2, o2, 1.0f, d43Var, jp6Var2);
                                float f88 = q2;
                                float f89 = o2;
                                float min = Math.min(g0 / f88, i31 / f89);
                                int i32 = (int) (f88 * min);
                                int i33 = (int) (f89 * min);
                                if (arrayList4.isEmpty()) {
                                    i2 = i31;
                                    if (photoViewer.t4 == 1 || photoViewer.d2 == 1) {
                                        z11 = photoViewer.G1.h;
                                    } else {
                                        jp6 jp6Var3 = photoViewer.I1;
                                        if (jp6Var3 != null && jp6Var3.l) {
                                            z11 = true;
                                        }
                                    }
                                    if (z11) {
                                        canvas3.scale(-1.0f, 1.0f);
                                    }
                                    photoViewer.r1.setAlpha(f64);
                                    i25 = (-i32) / 2;
                                    f11 = f4;
                                    f10 = f5;
                                    i26 = (-i33) / 2;
                                    arrayList = arrayList4;
                                    f63 = f80;
                                    photoViewer.r1.i0(i25, i26, i32, i33);
                                    photoViewer.r1.g(canvas3);
                                    nz7Var2 = photoViewer.z4;
                                    if (nz7Var2 != null && nz7Var2.getVisibility() == 0) {
                                        canvas3.clipRect(i25, i26, i32 / 2, i33 / 2);
                                        if (photoViewer.z4.getMeasuredWidth() == q2 || photoViewer.z4.getMeasuredHeight() != o2) {
                                            photoViewer.z4.measure(View.MeasureSpec.makeMeasureSpec(q2, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(o2, TLObject.FLAG_30));
                                            photoViewer.z4.layout(0, 0, q2, o2);
                                        }
                                        canvas3.scale(min, min);
                                        canvas3.translate((-q2) / 2, (-o2) / 2);
                                        photoViewer.z4.setAlpha(1.0f);
                                        photoViewer.z4.draw(canvas3);
                                    }
                                    canvas3.restore();
                                } else {
                                    i2 = i31;
                                }
                                z11 = false;
                                if (z11) {
                                }
                                photoViewer.r1.setAlpha(f64);
                                i25 = (-i32) / 2;
                                f11 = f4;
                                f10 = f5;
                                i26 = (-i33) / 2;
                                arrayList = arrayList4;
                                f63 = f80;
                                photoViewer.r1.i0(i25, i26, i32, i33);
                                photoViewer.r1.g(canvas3);
                                nz7Var2 = photoViewer.z4;
                                if (nz7Var2 != null) {
                                    canvas3.clipRect(i25, i26, i32 / 2, i33 / 2);
                                    if (photoViewer.z4.getMeasuredWidth() == q2) {
                                    }
                                    photoViewer.z4.measure(View.MeasureSpec.makeMeasureSpec(q2, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(o2, TLObject.FLAG_30));
                                    photoViewer.z4.layout(0, 0, q2, o2);
                                    canvas3.scale(min, min);
                                    canvas3.translate((-q2) / 2, (-o2) / 2);
                                    photoViewer.z4.setAlpha(1.0f);
                                    photoViewer.z4.draw(canvas3);
                                }
                                canvas3.restore();
                            } else {
                                Canvas canvas9 = canvas2;
                                f65 = f87;
                                canvas3 = canvas9;
                                photoViewer = this;
                                j = j5;
                                j2 = 0;
                            }
                        }
                        f13 = f8;
                        imageViewArr = imageViewArr3;
                        f64 = f86;
                        kd8VarArr = kd8VarArr2;
                        float f882 = q2;
                        float f892 = o2;
                        float min2 = Math.min(g0 / f882, i31 / f892);
                        int i322 = (int) (f882 * min2);
                        int i332 = (int) (f892 * min2);
                        if (arrayList4.isEmpty()) {
                        }
                        z11 = false;
                        if (z11) {
                        }
                        photoViewer.r1.setAlpha(f64);
                        i25 = (-i322) / 2;
                        f11 = f4;
                        f10 = f5;
                        i26 = (-i332) / 2;
                        arrayList = arrayList4;
                        f63 = f80;
                        photoViewer.r1.i0(i25, i26, i322, i332);
                        photoViewer.r1.g(canvas3);
                        nz7Var2 = photoViewer.z4;
                        if (nz7Var2 != null) {
                        }
                        canvas3.restore();
                    }
                    photoViewer.m1.setMoveProgress(-f64);
                    n1aVar = photoViewer.B1;
                    if (n1aVar == null && n1aVar.a()) {
                        f12 = f63;
                    } else {
                        canvas3.save();
                        canvas3.translate(f65, f63 / f6);
                        f12 = f63;
                        canvas3.translate((((photoViewer.Z5 + 1.0f) * g0) + gl.M(30.0f)) / f, (-f12) / f6);
                        kd8 kd8Var = kd8VarArr[1];
                        kd8Var.o = 1.0f - f62;
                        kd8Var.e(0, f64, false);
                        kd8VarArr[1].c(canvas3);
                        if (photoViewer.K) {
                            imageViewArr[1].setAlpha(f64);
                        }
                        canvas3.restore();
                    }
                }
            }
            f60 = f5;
            f61 = 1.0f;
            f62 = 0.0f;
            if (photoViewer.r1.B()) {
            }
            photoViewer.m1.setMoveProgress(-f64);
            n1aVar = photoViewer.B1;
            if (n1aVar == null) {
            }
            canvas3.save();
            canvas3.translate(f65, f63 / f6);
            f12 = f63;
            canvas3.translate((((photoViewer.Z5 + 1.0f) * g0) + gl.M(30.0f)) / f, (-f12) / f6);
            kd8 kd8Var2 = kd8VarArr[1];
            kd8Var2.o = 1.0f - f62;
            kd8Var2.e(0, f64, false);
            kd8VarArr[1].c(canvas3);
            if (photoViewer.K) {
            }
            canvas3.restore();
        } else {
            f10 = f5;
            i2 = f0;
            kd8VarArr = kd8VarArr2;
            f11 = f4;
            canvas3 = canvas2;
            f12 = f80;
            arrayList = arrayList4;
            j = j5;
            j2 = 0;
            f13 = f8;
            imageViewArr = imageViewArr3;
            if (photoViewer.K) {
                imageViewArr[1].setAlpha(0.0f);
            }
        }
        if (!photoViewer.Q6) {
            float f90 = photoViewer.E6;
            if (f10 > f90 && (((b4 = photoViewer.t4) == 0 || b4 == 4) && photoViewer.d2 != 1)) {
                float min3 = Math.min(1.0f, (f10 - f90) / g0);
                f16 = min3 * 0.3f;
                f15 = 1.0f - min3;
                f14 = photoViewer.E6;
                z = (photoViewer.I3 || (de8Var = photoViewer.z2) == null || de8Var.getVisibility() != 0) ? false : true;
                if (photoViewer.I4 || photoViewer.G2 == null || photoViewer.d2 == 11) {
                    z2 = z;
                    z3 = false;
                    f17 = 1.0f;
                } else if (photoViewer.U0()) {
                    z3 = true;
                    f17 = 1.0f;
                    z2 = false;
                } else {
                    f17 = (photoViewer.G2.S() > j2 || photoViewer.G2.c0()) ? photoViewer.G2.U() > j2 ? Utilities.l(((photoViewer.G2.U() - 90) - r12) / 500.0f) : 1.0f : 0.0f;
                    if (f17 <= 0.0f) {
                        z3 = false;
                        z10 = false;
                    } else if (f17 < 1.0f) {
                        z10 = z;
                        z3 = true;
                    } else {
                        z10 = z;
                        z3 = false;
                    }
                    z2 = z10;
                }
                if (!z2) {
                    photoViewer.Z8 = false;
                }
                photoViewer.K4 = false;
                matrix = photoViewer.L4;
                matrix.reset();
                ge8Var = photoViewer.O1;
                if (ge8Var != null && !photoViewer.P1 && ge8Var.getRenderView() != null) {
                    f15 = photoViewer.O1.getRenderView().getAlpha() <= 0.99f ? 0.0f : 1.0f;
                }
                if (!photoViewer.B4.B() || (z2 && photoViewer.H3)) {
                    a6bVar = photoViewer.o5;
                    if (a6bVar == null && a6bVar.j0) {
                        try {
                            arrayList2 = arrayList;
                            try {
                                z8 = ((rp6) arrayList2.get(photoViewer.O4)).w;
                            } catch (Exception unused) {
                                z8 = false;
                                if (z8) {
                                }
                                canvas3.save();
                                f21 = g0;
                                float f91 = f21 / f;
                                i3 = i2;
                                float f92 = i3;
                                float f93 = f92 / f;
                                canvas3.translate(f91 + photoViewer.Y(photoViewer.t4), f93 + photoViewer.Z(photoViewer.t4));
                                matrix.preTranslate(f91 + photoViewer.Y(photoViewer.t4), f93 + photoViewer.Z(photoViewer.t4));
                                float f94 = f12 + 0.0f;
                                canvas3.translate(f14, f94);
                                matrix.preTranslate(f14, f94);
                                f22 = f6 - f16;
                                canvas3.scale(f22, f22);
                                matrix.preScale(f22, f22);
                                canvas3.rotate(f19);
                                matrix.preRotate(f19);
                                if (photoViewer.t4 == 3) {
                                }
                                f23 = f14;
                                if (photoViewer.B3) {
                                }
                                f24 = f22;
                                f25 = f21;
                                i4 = i3;
                                f26 = f20;
                                matrix2 = matrix;
                                f27 = f19;
                                f28 = f13;
                                imageViewArr2 = imageViewArr;
                                f29 = f;
                                f30 = 1.0f;
                                canvas4 = canvas3;
                                arrayList3 = arrayList2;
                                z4 = z3;
                                if (!z2) {
                                }
                                q = photoViewer.B4.q();
                                o = photoViewer.B4.o();
                                float f95 = q;
                                float f96 = f25 / f95;
                                float f97 = o;
                                float f98 = f92 / f97;
                                float min4 = Math.min(f96, f98);
                                int i34 = (int) (f95 * min4);
                                z5 = z4;
                                int i35 = (int) (f97 * min4);
                                int i36 = o;
                                if (arrayList3.isEmpty()) {
                                }
                                i8 = i7;
                                i10 = i36;
                                f34 = 1.0f;
                                b = photoViewer.t4;
                                if (b == 3) {
                                }
                                f35 = f26;
                                if (z5) {
                                }
                                f36 = f31;
                                canvas4.save();
                                if (f28 <= 0.0f) {
                                }
                                int i37 = i6;
                                float f99 = (-i37) / 2;
                                int i38 = i5;
                                float f100 = (-i38) / 2;
                                canvas4.translate(f99, f100);
                                if (!z2) {
                                }
                                canvas4.scale(min4, min4);
                                if (z2) {
                                }
                                if (z6) {
                                }
                                if (photoViewer.x4.getVisibility() == 0) {
                                }
                                canvas5.restore();
                                if (z5) {
                                }
                                canvas5.restore();
                                i11 = 0;
                                while (true) {
                                    gradientDrawableArr = photoViewer.w1;
                                    if (i11 < gradientDrawableArr.length) {
                                    }
                                    i11++;
                                }
                                canvas6 = canvas5;
                                f15 = f40;
                                f41 = 1.0f;
                                f42 = f6;
                                f43 = f32;
                                i12 = g0;
                                f44 = f23;
                                photoViewer.S(f44, f42, f43, f15, canvas6);
                                float f101 = f42;
                                float f102 = f43;
                                float f103 = f15;
                                Canvas canvas10 = canvas6;
                                imageReceiver = photoViewer.r1;
                                if (imageReceiver == photoViewer.A4) {
                                }
                                i22 = photoViewer.v3;
                                if (i22 != 0) {
                                }
                                if (photoViewer.u2) {
                                }
                                if (photoViewer.z2 != null) {
                                }
                                if (a()) {
                                }
                                photoViewer.R(canvas10);
                            }
                        } catch (Exception unused2) {
                            arrayList2 = arrayList;
                        }
                        if (z8) {
                            int M = g0 - gl.M(20.0f);
                            photoViewer.o5.k0.reset();
                            photoViewer.o5.k0.postTranslate(-0.5f, -0.5f);
                            float f104 = M;
                            photoViewer.o5.k0.postScale(f104, f104);
                            float f105 = 1.0f / f6;
                            photoViewer.o5.k0.postScale(f105, f105);
                            f20 = f10;
                            f18 = 20.0f;
                            photoViewer.o5.k0.postTranslate((-f20) / f6, (-f12) / f6);
                            f19 = f11;
                            photoViewer.o5.k0.postRotate(-f19);
                            photoViewer.o5.o();
                        } else {
                            photoViewer.o5.getClass();
                            f18 = 20.0f;
                            f19 = f11;
                            f20 = f10;
                        }
                    } else {
                        f18 = 20.0f;
                        f19 = f11;
                        f20 = f10;
                        arrayList2 = arrayList;
                    }
                    canvas3.save();
                    f21 = g0;
                    float f912 = f21 / f;
                    i3 = i2;
                    float f922 = i3;
                    float f932 = f922 / f;
                    canvas3.translate(f912 + photoViewer.Y(photoViewer.t4), f932 + photoViewer.Z(photoViewer.t4));
                    matrix.preTranslate(f912 + photoViewer.Y(photoViewer.t4), f932 + photoViewer.Z(photoViewer.t4));
                    float f942 = f12 + 0.0f;
                    canvas3.translate(f14, f942);
                    matrix.preTranslate(f14, f942);
                    f22 = f6 - f16;
                    canvas3.scale(f22, f22);
                    matrix.preScale(f22, f22);
                    canvas3.rotate(f19);
                    matrix.preRotate(f19);
                    if (photoViewer.t4 == 3 || photoViewer.M1 == null) {
                        f23 = f14;
                    } else {
                        int e0 = photoViewer.e0(0, true);
                        he8 he8Var = photoViewer.M1;
                        int i39 = gl.q.y;
                        Typeface typeface = gl.a;
                        gl.M(f18);
                        photoViewer.M1.getClass();
                        float e02 = (((e0 - he8Var.X1) - photoViewer.e0(0, false)) / f) * 1.0f;
                        canvas3.translate(0.0f, e02);
                        f23 = f14;
                        photoViewer.M1.getClass();
                        matrix.preTranslate(0.0f, e02);
                    }
                    if (!photoViewer.B3 || (z2 && ((photoViewer.H3 || photoViewer.I3) && photoViewer.M3 && photoViewer.N3 == 1.0f))) {
                        f24 = f22;
                        f25 = f21;
                        i4 = i3;
                        f26 = f20;
                        matrix2 = matrix;
                        f27 = f19;
                        f28 = f13;
                        imageViewArr2 = imageViewArr;
                        f29 = f;
                        f30 = 1.0f;
                        canvas4 = canvas3;
                        arrayList3 = arrayList2;
                    } else {
                        Bitmap bitmap = photoViewer.N4;
                        if (bitmap == null || !photoViewer.s1) {
                            f24 = f22;
                            f25 = f21;
                            i4 = i3;
                            f26 = f20;
                            matrix2 = matrix;
                            f27 = f19;
                            f28 = f13;
                            imageViewArr2 = imageViewArr;
                            f29 = f;
                            f30 = 1.0f;
                            canvas4 = canvas3;
                            arrayList3 = arrayList2;
                            photoViewer.B4.setAlpha(f15);
                            int q3 = photoViewer.B4.q();
                            int o3 = photoViewer.B4.o();
                            float i0 = (photoViewer.s1 && photoViewer.t4 == 0 && photoViewer.d2 == 1) ? photoViewer.i0(false) : Math.min(f25 / q3, f922 / o3);
                            photoViewer.B4.i0((-r0) / 2, (-r2) / 2, (int) (q3 * i0), (int) (o3 * i0));
                            if (photoViewer.s1) {
                                if (photoViewer.I4) {
                                    z7 = photoViewer.U0() ? true : true;
                                }
                                photoViewer.B4.g(canvas4);
                                photoViewer.K4 = z7;
                            }
                            z4 = true;
                            if (!z2 && photoViewer.H3 && photoViewer.I3) {
                                View view = photoViewer.E2 ? photoViewer.D2 : photoViewer.C2;
                                q = view.getMeasuredWidth();
                                o = view.getMeasuredHeight();
                            } else {
                                q = photoViewer.B4.q();
                                o = photoViewer.B4.o();
                            }
                            float f952 = q;
                            float f962 = f25 / f952;
                            float f972 = o;
                            float f982 = f922 / f972;
                            float min42 = Math.min(f962, f982);
                            int i342 = (int) (f952 * min42);
                            z5 = z4;
                            int i352 = (int) (f972 * min42);
                            int i362 = o;
                            if (arrayList3.isEmpty()) {
                                byte b10 = photoViewer.t4;
                                f32 = f12;
                                i7 = q;
                                if (b10 == 3 || (i20 = photoViewer.n6) == 3) {
                                    f33 = f17;
                                } else {
                                    f33 = f17;
                                    if (photoViewer.d2 != 1) {
                                        int i40 = photoViewer.o6 != null ? -1 : -1;
                                        if (b10 != 0) {
                                            if (b10 != 4) {
                                                if (b10 != 1) {
                                                }
                                            }
                                        }
                                    } else if (i20 != 0) {
                                    }
                                }
                                d43 d43Var2 = photoViewer.E1;
                                int i41 = d43Var2.i;
                                if (i41 == 90 || i41 == 270) {
                                    f47 = f952;
                                    i13 = i7;
                                    i14 = i362;
                                } else {
                                    f47 = f952;
                                    i14 = i7;
                                    i13 = i362;
                                }
                                int i42 = photoViewer.d2;
                                if (i42 != 1) {
                                    f48 = f982;
                                    if (b10 != 3) {
                                    }
                                    f49 = f30;
                                    float f106 = d43Var2.j;
                                    i5 = i352;
                                    float f107 = d43Var2.k;
                                    f50 = i14;
                                    i6 = i342;
                                    f51 = f30 - f49;
                                    int z14 = (int) mqb.z(f30 - f106, f51, f106, f50);
                                    f52 = i13;
                                    i15 = (int) ((((f30 - f107) * f51) + f107) * f52);
                                    f31 = f15;
                                    float f108 = z14;
                                    f53 = f25 / f108;
                                    f54 = i15;
                                    if (f53 * f54 > f922) {
                                        f53 = f922 / f54;
                                    }
                                    xe8 xe8Var = photoViewer.W4;
                                    if (i42 != 1 || ((b10 == 1 && photoViewer.n6 != 0) || xe8Var.c == null)) {
                                        i16 = i15;
                                    } else {
                                        float f109 = f108 * f53;
                                        float f110 = f54 * f53;
                                        float f111 = f962 * f972 > f922 ? f48 : f962;
                                        float f112 = f111;
                                        float f113 = (f47 * f111) / f24;
                                        float f114 = f972 * f112;
                                        i16 = i15;
                                        float A4 = me4.A(f113, f109, f51, f109);
                                        float A5 = me4.A(f114 / f24, f110, f51, f110);
                                        canvas4.clipRect((-A4) / f29, (-A5) / f29, A4 / f29, A5 / f29);
                                    }
                                    i17 = photoViewer.d2;
                                    if (i17 != 1 || d43Var2.a) {
                                        if (photoViewer.t4 != 1 || i17 == 1) {
                                            textureView = photoViewer.C2;
                                            if (textureView != null) {
                                                textureView.setScaleX(d43Var2.h ? -1.0f : 1.0f);
                                                ze8 ze8Var = photoViewer.F2;
                                                if (ze8Var != null) {
                                                    ze8Var.setScaleX(photoViewer.C2.getScaleX());
                                                }
                                            }
                                            float A6 = d43Var2.f / me4.A(d43Var2.l, 1.0f, f51, 1.0f);
                                            f55 = f25 / f50;
                                            if (f55 * f52 > f922) {
                                                f55 = f922 / f52;
                                            }
                                            float f115 = (f55 / min42) * A6;
                                            if (photoViewer.d2 == 1) {
                                                if (photoViewer.t4 == 3 || (i18 = photoViewer.n6) == 3) {
                                                    f57 = ((d43Var2.m - 1.0f) * f51) + 1.0f;
                                                } else if (i18 == 0) {
                                                    f57 = d43Var2.m;
                                                }
                                                f115 /= f57;
                                            }
                                            f56 = f115;
                                        } else {
                                            TextureView textureView2 = photoViewer.C2;
                                            if (textureView2 != null) {
                                                jp6 jp6Var4 = xe8Var.c;
                                                textureView2.setScaleX((jp6Var4 == null || !jp6Var4.l) ? 1.0f : -1.0f);
                                                ze8 ze8Var2 = photoViewer.F2;
                                                if (ze8Var2 != null) {
                                                    ze8Var2.setScaleX(photoViewer.C2.getScaleX());
                                                }
                                            }
                                            jp6 jp6Var5 = xe8Var.c;
                                            float f116 = jp6Var5 != null ? jp6Var5.c : 1.0f;
                                            f56 = ((f53 / min42) / me4.A(f116, 1.0f, f51, 1.0f)) * f116;
                                        }
                                        canvas4.translate(d43Var2.d * f49, d43Var2.e * f49);
                                        if (!photoViewer.K4) {
                                            matrix2.preTranslate(d43Var2.d * f49, d43Var2.e * f49);
                                        }
                                        canvas4.scale(f56, f56);
                                        if (!photoViewer.K4) {
                                            matrix2.preScale(f56, f56);
                                        }
                                        canvas4.translate(mqb.C(d43Var2.b, f50, min42, f49), mqb.C(d43Var2.c, f52, min42, f49));
                                        if (!photoViewer.K4) {
                                            matrix2.preTranslate(mqb.C(d43Var2.b, f50, min42, f49), mqb.C(d43Var2.c, f52, min42, f49));
                                        }
                                        f58 = d43Var2.g + i41;
                                        if (f58 > 180.0f) {
                                            f58 -= 360.0f;
                                        }
                                        if (photoViewer.d2 == 1 || !(photoViewer.t4 == 3 || photoViewer.n6 == 3)) {
                                            float f117 = f58 * f49;
                                            canvas4.rotate(f117);
                                            if (!photoViewer.K4) {
                                                matrix2.preRotate(f117);
                                            }
                                        } else {
                                            canvas4.rotate(f58);
                                            if (!photoViewer.K4) {
                                                matrix2.preRotate(f58);
                                            }
                                        }
                                    } else {
                                        TextureView textureView3 = photoViewer.C2;
                                        if (textureView3 != null) {
                                            float f118 = f30;
                                            textureView3.setScaleX(f118);
                                            photoViewer.C2.setScaleY(f118);
                                            ze8 ze8Var3 = photoViewer.F2;
                                            if (ze8Var3 != null) {
                                                ze8Var3.setScaleX(f118);
                                                photoViewer.F2.setScaleY(f118);
                                            }
                                        }
                                    }
                                    f34 = f53;
                                    i8 = z14;
                                    i10 = i16;
                                    b = photoViewer.t4;
                                    if (b == 3) {
                                        he8 he8Var2 = photoViewer.M1;
                                        he8Var2.x0(f6, f26, (he8Var2.getRenderView().getScaleX() * (photoViewer.d2 == 1 ? gl.m / f29 : 0.0f)) + f32, i8 * f34, i10 * f34);
                                    } else if (b == 4) {
                                        float f119 = f32;
                                        photoViewer.O1.b(f6, f26, f119, f27, i8 * f34, i10 * f34);
                                        f35 = f26;
                                        f32 = f119;
                                        if (z5 || photoViewer.E2) {
                                            f36 = f31;
                                        } else {
                                            f36 = f31;
                                            photoViewer.Q(canvas4, f28, f36);
                                        }
                                        canvas4.save();
                                        if (f28 <= 0.0f) {
                                            canvas4.save();
                                            canvas4.scale(1.0f - (f28 * f29), 1.0f);
                                            canvas4.skew(0.0f, me4.z(1.0f, f28, f28 * 4.0f, 0.25f));
                                            z6 = true;
                                        } else {
                                            z6 = false;
                                        }
                                        int i372 = i6;
                                        float f992 = (-i372) / 2;
                                        int i382 = i5;
                                        float f1002 = (-i382) / 2;
                                        canvas4.translate(f992, f1002);
                                        if (!z2 || photoViewer.x4.getVisibility() == 0) {
                                            canvas4.scale(min42, min42);
                                        }
                                        if (z2) {
                                            f37 = min42;
                                            f38 = f28;
                                            canvas5 = canvas4;
                                            f39 = 0.0f;
                                            b2 = 2;
                                            j3 = j;
                                            f40 = f36;
                                        } else {
                                            if (!photoViewer.M3 && ((photoViewer.E2 && photoViewer.S) || (photoViewer.H3 && photoViewer.I3))) {
                                                photoViewer.M3 = true;
                                                photoViewer.N3 = 0.0f;
                                                photoViewer.O3 = System.currentTimeMillis();
                                                photoViewer.f0.getMeasuredHeight();
                                            }
                                            TextureView textureView4 = photoViewer.C2;
                                            if (textureView4 != null) {
                                                textureView4.setAlpha(photoViewer.N3 * f36 * f33);
                                            }
                                            TextureView textureView5 = photoViewer.C2;
                                            if (textureView5 instanceof bhc) {
                                                f39 = 0.0f;
                                                ((bhc) textureView5).a(((g0 - i372) / f29) + photoViewer.Y(photoViewer.t4) + f23, ((i4 - i382) / f29) + photoViewer.Z(photoViewer.t4) + f32 + 0.0f, i372, i382);
                                            } else {
                                                f39 = 0.0f;
                                            }
                                            SurfaceView surfaceView = photoViewer.D2;
                                            if (surfaceView != null && photoViewer.v3 == 0 && !photoViewer.F3 && !photoViewer.L3 && !photoViewer.B3 && surfaceView.getVisibility() != 0) {
                                                photoViewer.D2.setVisibility(0);
                                            }
                                            photoViewer.K2(f912 + photoViewer.Y(photoViewer.t4) + f23, f932 + photoViewer.Z(photoViewer.t4) + f32 + f39, i372 * f24, i382 * f24);
                                            if (!photoViewer.E2 || photoViewer.S) {
                                                photoViewer.z2.draw(canvas4);
                                                VideoFramesRewinder videoFramesRewinder = photoViewer.b4;
                                                if (videoFramesRewinder != null) {
                                                    videoFramesRewinder.draw(canvas4, photoViewer.z2.getWidth(), photoViewer.z2.getHeight());
                                                }
                                            }
                                            if (photoViewer.E2) {
                                                f46 = 1.0f;
                                                if (f36 != 1.0f) {
                                                    Paint paint = photoViewer.T;
                                                    if (paint == null) {
                                                        paint = new Paint();
                                                        photoViewer.T = paint;
                                                    }
                                                    paint.setAlpha((int) ((1.0f - f36) * 255.0f));
                                                    f38 = f28;
                                                    f37 = min42;
                                                    canvas5 = canvas4;
                                                    b2 = 2;
                                                    f40 = f36;
                                                    canvas5.drawRect(-1.0f, -1.0f, photoViewer.z2.getWidth() + 1.0f, photoViewer.z2.getHeight() + 1.0f, photoViewer.T);
                                                    if (photoViewer.M3) {
                                                        float f120 = photoViewer.N3;
                                                        if (f120 < f46) {
                                                            j3 = j;
                                                            photoViewer.N3 = (j3 / (photoViewer.U2 ? 100.0f : 200.0f)) + f120;
                                                            photoViewer.f0.invalidate();
                                                            photoViewer.H0();
                                                            if (photoViewer.N3 > 1.0f) {
                                                                photoViewer.N3 = 1.0f;
                                                            }
                                                            photoViewer.x4.setAlpha(f40);
                                                        }
                                                    }
                                                    j3 = j;
                                                    photoViewer.x4.setAlpha(f40);
                                                } else {
                                                    f37 = min42;
                                                    f38 = f28;
                                                    canvas5 = canvas4;
                                                    b2 = 2;
                                                }
                                            } else {
                                                f37 = min42;
                                                f38 = f28;
                                                canvas5 = canvas4;
                                                b2 = 2;
                                                f46 = 1.0f;
                                            }
                                            f40 = f36;
                                            if (photoViewer.M3) {
                                            }
                                            j3 = j;
                                            photoViewer.x4.setAlpha(f40);
                                        }
                                        if (z6) {
                                            canvas5.restore();
                                            canvas5.translate(f992, f1002);
                                            if (z2 || photoViewer.x4.getVisibility() == 0) {
                                                canvas5.scale(f37, f37);
                                            }
                                        }
                                        if (photoViewer.x4.getVisibility() == 0 && (photoViewer.s1 || photoViewer.t4 != b2 || photoViewer.n6 != -1)) {
                                            if (photoViewer.d2 != 11) {
                                                canvas5.clipRect(0, 0, photoViewer.x4.getMeasuredWidth(), photoViewer.x4.getMeasuredHeight());
                                            }
                                            photoViewer.x4.draw(canvas5);
                                        }
                                        canvas5.restore();
                                        if (z5 && photoViewer.E2) {
                                            f45 = photoViewer.N3;
                                            if (f45 == 1.0f || f33 < 1.0f) {
                                                photoViewer.Q(canvas5, f38, Math.max(1.0f - f45, 1.0f - f33) * f40);
                                            }
                                        }
                                        canvas5.restore();
                                        i11 = 0;
                                        while (true) {
                                            gradientDrawableArr = photoViewer.w1;
                                            if (i11 < gradientDrawableArr.length) {
                                                break;
                                            }
                                            boolean[] zArr = photoViewer.x1;
                                            boolean z15 = zArr[i11];
                                            float[] fArr = photoViewer.y1;
                                            if (z15 || fArr[i11] != f39) {
                                                gradientDrawableArr[i11].setAlpha((int) (fArr[i11] * 255.0f));
                                                if (i11 == 0) {
                                                    gradientDrawableArr[i11].setBounds(0, 0, photoViewer.f0.getMeasuredWidth() / 5, photoViewer.f0.getMeasuredHeight());
                                                } else {
                                                    gradientDrawableArr[i11].setBounds(photoViewer.f0.getMeasuredWidth() - (photoViewer.f0.getMeasuredWidth() / 5), 0, photoViewer.f0.getMeasuredWidth(), photoViewer.f0.getMeasuredHeight());
                                                }
                                                gradientDrawableArr[i11].draw(canvas5);
                                            }
                                            if (zArr[i11]) {
                                                float f121 = fArr[i11];
                                                if (f121 < 1.0f) {
                                                    float f122 = (j3 / 180.0f) + f121;
                                                    fArr[i11] = f122;
                                                    if (f122 > 1.0f) {
                                                        fArr[i11] = 1.0f;
                                                    }
                                                    photoViewer.f0.invalidate();
                                                }
                                            } else {
                                                float f123 = fArr[i11];
                                                if (f123 > f39) {
                                                    float f124 = f123 - (j3 / 180.0f);
                                                    fArr[i11] = f124;
                                                    if (f124 < f39) {
                                                        fArr[i11] = f39;
                                                    }
                                                    photoViewer.f0.invalidate();
                                                }
                                            }
                                            i11++;
                                        }
                                        canvas6 = canvas5;
                                        f15 = f40;
                                        f41 = 1.0f;
                                        f42 = f6;
                                        f43 = f32;
                                        i12 = g0;
                                        f44 = f23;
                                    }
                                    f35 = f26;
                                    if (z5) {
                                    }
                                    f36 = f31;
                                    canvas4.save();
                                    if (f28 <= 0.0f) {
                                    }
                                    int i3722 = i6;
                                    float f9922 = (-i3722) / 2;
                                    int i3822 = i5;
                                    float f10022 = (-i3822) / 2;
                                    canvas4.translate(f9922, f10022);
                                    if (!z2) {
                                    }
                                    canvas4.scale(min42, min42);
                                    if (z2) {
                                    }
                                    if (z6) {
                                    }
                                    if (photoViewer.x4.getVisibility() == 0) {
                                        if (photoViewer.d2 != 11) {
                                        }
                                        photoViewer.x4.draw(canvas5);
                                    }
                                    canvas5.restore();
                                    if (z5) {
                                        f45 = photoViewer.N3;
                                        if (f45 == 1.0f) {
                                        }
                                        photoViewer.Q(canvas5, f38, Math.max(1.0f - f45, 1.0f - f33) * f40);
                                    }
                                    canvas5.restore();
                                    i11 = 0;
                                    while (true) {
                                        gradientDrawableArr = photoViewer.w1;
                                        if (i11 < gradientDrawableArr.length) {
                                        }
                                        i11++;
                                    }
                                    canvas6 = canvas5;
                                    f15 = f40;
                                    f41 = 1.0f;
                                    f42 = f6;
                                    f43 = f32;
                                    i12 = g0;
                                    f44 = f23;
                                } else {
                                    f48 = f982;
                                }
                                if (photoViewer.o6 == null || (i19 = photoViewer.n6) == -1) {
                                    if (b10 == 2 || b10 == 3) {
                                        f49 = 0.0f;
                                        float f1062 = d43Var2.j;
                                        i5 = i352;
                                        float f1072 = d43Var2.k;
                                        f50 = i14;
                                        i6 = i342;
                                        f51 = f30 - f49;
                                        int z142 = (int) mqb.z(f30 - f1062, f51, f1062, f50);
                                        f52 = i13;
                                        i15 = (int) ((((f30 - f1072) * f51) + f1072) * f52);
                                        f31 = f15;
                                        float f1082 = z142;
                                        f53 = f25 / f1082;
                                        f54 = i15;
                                        if (f53 * f54 > f922) {
                                        }
                                        xe8 xe8Var2 = photoViewer.W4;
                                        if (i42 != 1) {
                                        }
                                        i16 = i15;
                                        i17 = photoViewer.d2;
                                        if (i17 != 1) {
                                        }
                                        if (photoViewer.t4 != 1) {
                                        }
                                        textureView = photoViewer.C2;
                                        if (textureView != null) {
                                        }
                                        float A62 = d43Var2.f / me4.A(d43Var2.l, 1.0f, f51, 1.0f);
                                        f55 = f25 / f50;
                                        if (f55 * f52 > f922) {
                                        }
                                        float f1152 = (f55 / min42) * A62;
                                        if (photoViewer.d2 == 1) {
                                        }
                                        f56 = f1152;
                                        canvas4.translate(d43Var2.d * f49, d43Var2.e * f49);
                                        if (!photoViewer.K4) {
                                        }
                                        canvas4.scale(f56, f56);
                                        if (!photoViewer.K4) {
                                        }
                                        canvas4.translate(mqb.C(d43Var2.b, f50, min42, f49), mqb.C(d43Var2.c, f52, min42, f49));
                                        if (!photoViewer.K4) {
                                        }
                                        f58 = d43Var2.g + i41;
                                        if (f58 > 180.0f) {
                                        }
                                        if (photoViewer.d2 == 1) {
                                        }
                                        float f1172 = f58 * f49;
                                        canvas4.rotate(f1172);
                                        if (!photoViewer.K4) {
                                        }
                                        f34 = f53;
                                        i8 = z142;
                                        i10 = i16;
                                        b = photoViewer.t4;
                                        if (b == 3) {
                                        }
                                        f35 = f26;
                                        if (z5) {
                                        }
                                        f36 = f31;
                                        canvas4.save();
                                        if (f28 <= 0.0f) {
                                        }
                                        int i37222 = i6;
                                        float f99222 = (-i37222) / 2;
                                        int i38222 = i5;
                                        float f100222 = (-i38222) / 2;
                                        canvas4.translate(f99222, f100222);
                                        if (!z2) {
                                        }
                                        canvas4.scale(min42, min42);
                                        if (z2) {
                                        }
                                        if (z6) {
                                        }
                                        if (photoViewer.x4.getVisibility() == 0) {
                                        }
                                        canvas5.restore();
                                        if (z5) {
                                        }
                                        canvas5.restore();
                                        i11 = 0;
                                        while (true) {
                                            gradientDrawableArr = photoViewer.w1;
                                            if (i11 < gradientDrawableArr.length) {
                                            }
                                            i11++;
                                        }
                                        canvas6 = canvas5;
                                        f15 = f40;
                                        f41 = 1.0f;
                                        f42 = f6;
                                        f43 = f32;
                                        i12 = g0;
                                        f44 = f23;
                                    }
                                    f49 = f30;
                                    float f10622 = d43Var2.j;
                                    i5 = i352;
                                    float f10722 = d43Var2.k;
                                    f50 = i14;
                                    i6 = i342;
                                    f51 = f30 - f49;
                                    int z1422 = (int) mqb.z(f30 - f10622, f51, f10622, f50);
                                    f52 = i13;
                                    i15 = (int) ((((f30 - f10722) * f51) + f10722) * f52);
                                    f31 = f15;
                                    float f10822 = z1422;
                                    f53 = f25 / f10822;
                                    f54 = i15;
                                    if (f53 * f54 > f922) {
                                    }
                                    xe8 xe8Var22 = photoViewer.W4;
                                    if (i42 != 1) {
                                    }
                                    i16 = i15;
                                    i17 = photoViewer.d2;
                                    if (i17 != 1) {
                                    }
                                    if (photoViewer.t4 != 1) {
                                    }
                                    textureView = photoViewer.C2;
                                    if (textureView != null) {
                                    }
                                    float A622 = d43Var2.f / me4.A(d43Var2.l, 1.0f, f51, 1.0f);
                                    f55 = f25 / f50;
                                    if (f55 * f52 > f922) {
                                    }
                                    float f11522 = (f55 / min42) * A622;
                                    if (photoViewer.d2 == 1) {
                                    }
                                    f56 = f11522;
                                    canvas4.translate(d43Var2.d * f49, d43Var2.e * f49);
                                    if (!photoViewer.K4) {
                                    }
                                    canvas4.scale(f56, f56);
                                    if (!photoViewer.K4) {
                                    }
                                    canvas4.translate(mqb.C(d43Var2.b, f50, min42, f49), mqb.C(d43Var2.c, f52, min42, f49));
                                    if (!photoViewer.K4) {
                                    }
                                    f58 = d43Var2.g + i41;
                                    if (f58 > 180.0f) {
                                    }
                                    if (photoViewer.d2 == 1) {
                                    }
                                    float f11722 = f58 * f49;
                                    canvas4.rotate(f11722);
                                    if (!photoViewer.K4) {
                                    }
                                    f34 = f53;
                                    i8 = z1422;
                                    i10 = i16;
                                    b = photoViewer.t4;
                                    if (b == 3) {
                                    }
                                    f35 = f26;
                                    if (z5) {
                                    }
                                    f36 = f31;
                                    canvas4.save();
                                    if (f28 <= 0.0f) {
                                    }
                                    int i372222 = i6;
                                    float f992222 = (-i372222) / 2;
                                    int i382222 = i5;
                                    float f1002222 = (-i382222) / 2;
                                    canvas4.translate(f992222, f1002222);
                                    if (!z2) {
                                    }
                                    canvas4.scale(min42, min42);
                                    if (z2) {
                                    }
                                    if (z6) {
                                    }
                                    if (photoViewer.x4.getVisibility() == 0) {
                                    }
                                    canvas5.restore();
                                    if (z5) {
                                    }
                                    canvas5.restore();
                                    i11 = 0;
                                    while (true) {
                                        gradientDrawableArr = photoViewer.w1;
                                        if (i11 < gradientDrawableArr.length) {
                                        }
                                        i11++;
                                    }
                                    canvas6 = canvas5;
                                    f15 = f40;
                                    f41 = 1.0f;
                                    f42 = f6;
                                    f43 = f32;
                                    i12 = g0;
                                    f44 = f23;
                                } else {
                                    if (b10 != 1 && i19 != 1) {
                                        f49 = photoViewer.k6;
                                        if (i19 != 0) {
                                            f49 = f30 - f49;
                                        }
                                        float f106222 = d43Var2.j;
                                        i5 = i352;
                                        float f107222 = d43Var2.k;
                                        f50 = i14;
                                        i6 = i342;
                                        f51 = f30 - f49;
                                        int z14222 = (int) mqb.z(f30 - f106222, f51, f106222, f50);
                                        f52 = i13;
                                        i15 = (int) ((((f30 - f107222) * f51) + f107222) * f52);
                                        f31 = f15;
                                        float f108222 = z14222;
                                        f53 = f25 / f108222;
                                        f54 = i15;
                                        if (f53 * f54 > f922) {
                                        }
                                        xe8 xe8Var222 = photoViewer.W4;
                                        if (i42 != 1) {
                                        }
                                        i16 = i15;
                                        i17 = photoViewer.d2;
                                        if (i17 != 1) {
                                        }
                                        if (photoViewer.t4 != 1) {
                                        }
                                        textureView = photoViewer.C2;
                                        if (textureView != null) {
                                        }
                                        float A6222 = d43Var2.f / me4.A(d43Var2.l, 1.0f, f51, 1.0f);
                                        f55 = f25 / f50;
                                        if (f55 * f52 > f922) {
                                        }
                                        float f115222 = (f55 / min42) * A6222;
                                        if (photoViewer.d2 == 1) {
                                        }
                                        f56 = f115222;
                                        canvas4.translate(d43Var2.d * f49, d43Var2.e * f49);
                                        if (!photoViewer.K4) {
                                        }
                                        canvas4.scale(f56, f56);
                                        if (!photoViewer.K4) {
                                        }
                                        canvas4.translate(mqb.C(d43Var2.b, f50, min42, f49), mqb.C(d43Var2.c, f52, min42, f49));
                                        if (!photoViewer.K4) {
                                        }
                                        f58 = d43Var2.g + i41;
                                        if (f58 > 180.0f) {
                                        }
                                        if (photoViewer.d2 == 1) {
                                        }
                                        float f117222 = f58 * f49;
                                        canvas4.rotate(f117222);
                                        if (!photoViewer.K4) {
                                        }
                                        f34 = f53;
                                        i8 = z14222;
                                        i10 = i16;
                                        b = photoViewer.t4;
                                        if (b == 3) {
                                        }
                                        f35 = f26;
                                        if (z5) {
                                        }
                                        f36 = f31;
                                        canvas4.save();
                                        if (f28 <= 0.0f) {
                                        }
                                        int i3722222 = i6;
                                        float f9922222 = (-i3722222) / 2;
                                        int i3822222 = i5;
                                        float f10022222 = (-i3822222) / 2;
                                        canvas4.translate(f9922222, f10022222);
                                        if (!z2) {
                                        }
                                        canvas4.scale(min42, min42);
                                        if (z2) {
                                        }
                                        if (z6) {
                                        }
                                        if (photoViewer.x4.getVisibility() == 0) {
                                        }
                                        canvas5.restore();
                                        if (z5) {
                                        }
                                        canvas5.restore();
                                        i11 = 0;
                                        while (true) {
                                            gradientDrawableArr = photoViewer.w1;
                                            if (i11 < gradientDrawableArr.length) {
                                            }
                                            i11++;
                                        }
                                        canvas6 = canvas5;
                                        f15 = f40;
                                        f41 = 1.0f;
                                        f42 = f6;
                                        f43 = f32;
                                        i12 = g0;
                                        f44 = f23;
                                    }
                                    f49 = f30;
                                    float f1062222 = d43Var2.j;
                                    i5 = i352;
                                    float f1072222 = d43Var2.k;
                                    f50 = i14;
                                    i6 = i342;
                                    f51 = f30 - f49;
                                    int z142222 = (int) mqb.z(f30 - f1062222, f51, f1062222, f50);
                                    f52 = i13;
                                    i15 = (int) ((((f30 - f1072222) * f51) + f1072222) * f52);
                                    f31 = f15;
                                    float f1082222 = z142222;
                                    f53 = f25 / f1082222;
                                    f54 = i15;
                                    if (f53 * f54 > f922) {
                                    }
                                    xe8 xe8Var2222 = photoViewer.W4;
                                    if (i42 != 1) {
                                    }
                                    i16 = i15;
                                    i17 = photoViewer.d2;
                                    if (i17 != 1) {
                                    }
                                    if (photoViewer.t4 != 1) {
                                    }
                                    textureView = photoViewer.C2;
                                    if (textureView != null) {
                                    }
                                    float A62222 = d43Var2.f / me4.A(d43Var2.l, 1.0f, f51, 1.0f);
                                    f55 = f25 / f50;
                                    if (f55 * f52 > f922) {
                                    }
                                    float f1152222 = (f55 / min42) * A62222;
                                    if (photoViewer.d2 == 1) {
                                    }
                                    f56 = f1152222;
                                    canvas4.translate(d43Var2.d * f49, d43Var2.e * f49);
                                    if (!photoViewer.K4) {
                                    }
                                    canvas4.scale(f56, f56);
                                    if (!photoViewer.K4) {
                                    }
                                    canvas4.translate(mqb.C(d43Var2.b, f50, min42, f49), mqb.C(d43Var2.c, f52, min42, f49));
                                    if (!photoViewer.K4) {
                                    }
                                    f58 = d43Var2.g + i41;
                                    if (f58 > 180.0f) {
                                    }
                                    if (photoViewer.d2 == 1) {
                                    }
                                    float f1172222 = f58 * f49;
                                    canvas4.rotate(f1172222);
                                    if (!photoViewer.K4) {
                                    }
                                    f34 = f53;
                                    i8 = z142222;
                                    i10 = i16;
                                    b = photoViewer.t4;
                                    if (b == 3) {
                                    }
                                    f35 = f26;
                                    if (z5) {
                                    }
                                    f36 = f31;
                                    canvas4.save();
                                    if (f28 <= 0.0f) {
                                    }
                                    int i37222222 = i6;
                                    float f99222222 = (-i37222222) / 2;
                                    int i38222222 = i5;
                                    float f100222222 = (-i38222222) / 2;
                                    canvas4.translate(f99222222, f100222222);
                                    if (!z2) {
                                    }
                                    canvas4.scale(min42, min42);
                                    if (z2) {
                                    }
                                    if (z6) {
                                    }
                                    if (photoViewer.x4.getVisibility() == 0) {
                                    }
                                    canvas5.restore();
                                    if (z5) {
                                    }
                                    canvas5.restore();
                                    i11 = 0;
                                    while (true) {
                                        gradientDrawableArr = photoViewer.w1;
                                        if (i11 < gradientDrawableArr.length) {
                                        }
                                        i11++;
                                    }
                                    canvas6 = canvas5;
                                    f15 = f40;
                                    f41 = 1.0f;
                                    f42 = f6;
                                    f43 = f32;
                                    i12 = g0;
                                    f44 = f23;
                                }
                            } else {
                                i5 = i352;
                                i6 = i342;
                                f31 = f15;
                                f32 = f12;
                                i7 = q;
                                f33 = f17;
                            }
                            i8 = i7;
                            i10 = i362;
                            f34 = 1.0f;
                            b = photoViewer.t4;
                            if (b == 3) {
                            }
                            f35 = f26;
                            if (z5) {
                            }
                            f36 = f31;
                            canvas4.save();
                            if (f28 <= 0.0f) {
                            }
                            int i372222222 = i6;
                            float f992222222 = (-i372222222) / 2;
                            int i382222222 = i5;
                            float f1002222222 = (-i382222222) / 2;
                            canvas4.translate(f992222222, f1002222222);
                            if (!z2) {
                            }
                            canvas4.scale(min42, min42);
                            if (z2) {
                            }
                            if (z6) {
                            }
                            if (photoViewer.x4.getVisibility() == 0) {
                            }
                            canvas5.restore();
                            if (z5) {
                            }
                            canvas5.restore();
                            i11 = 0;
                            while (true) {
                                gradientDrawableArr = photoViewer.w1;
                                if (i11 < gradientDrawableArr.length) {
                                }
                                i11++;
                            }
                            canvas6 = canvas5;
                            f15 = f40;
                            f41 = 1.0f;
                            f42 = f6;
                            f43 = f32;
                            i12 = g0;
                            f44 = f23;
                        } else {
                            int width = bitmap.getWidth();
                            int i43 = (-width) / 2;
                            int i44 = (-photoViewer.N4.getHeight()) / 2;
                            f30 = 1.0f;
                            if (f15 < 1.0f) {
                                f27 = f19;
                                Canvas canvas11 = canvas3;
                                imageViewArr2 = imageViewArr;
                                f24 = f22;
                                i4 = i3;
                                f29 = f;
                                matrix2 = matrix;
                                f25 = f21;
                                arrayList3 = arrayList2;
                                f28 = f13;
                                i21 = i43;
                                f26 = f20;
                                canvas4 = canvas11;
                                canvas4.saveLayerAlpha(i43, i44, i43 + width, r7 + i44, (int) (f15 * 255.0f), 31);
                            } else {
                                f24 = f22;
                                i4 = i3;
                                f26 = f20;
                                matrix2 = matrix;
                                f27 = f19;
                                f28 = f13;
                                imageViewArr2 = imageViewArr;
                                f29 = f;
                                canvas4 = canvas3;
                                f25 = f21;
                                i21 = i43;
                                arrayList3 = arrayList2;
                            }
                            canvas4.drawBitmap(photoViewer.N4, i21, i44, photoViewer.M4);
                            if (f15 < 1.0f) {
                                canvas4.restore();
                            }
                        }
                    }
                    z4 = z3;
                    if (!z2) {
                    }
                    q = photoViewer.B4.q();
                    o = photoViewer.B4.o();
                    float f9522 = q;
                    float f9622 = f25 / f9522;
                    float f9722 = o;
                    float f9822 = f922 / f9722;
                    float min422 = Math.min(f9622, f9822);
                    int i3422 = (int) (f9522 * min422);
                    z5 = z4;
                    int i3522 = (int) (f9722 * min422);
                    int i3622 = o;
                    if (arrayList3.isEmpty()) {
                    }
                    i8 = i7;
                    i10 = i3622;
                    f34 = 1.0f;
                    b = photoViewer.t4;
                    if (b == 3) {
                    }
                    f35 = f26;
                    if (z5) {
                    }
                    f36 = f31;
                    canvas4.save();
                    if (f28 <= 0.0f) {
                    }
                    int i3722222222 = i6;
                    float f9922222222 = (-i3722222222) / 2;
                    int i3822222222 = i5;
                    float f10022222222 = (-i3822222222) / 2;
                    canvas4.translate(f9922222222, f10022222222);
                    if (!z2) {
                    }
                    canvas4.scale(min422, min422);
                    if (z2) {
                    }
                    if (z6) {
                    }
                    if (photoViewer.x4.getVisibility() == 0) {
                    }
                    canvas5.restore();
                    if (z5) {
                    }
                    canvas5.restore();
                    i11 = 0;
                    while (true) {
                        gradientDrawableArr = photoViewer.w1;
                        if (i11 < gradientDrawableArr.length) {
                        }
                        i11++;
                    }
                    canvas6 = canvas5;
                    f15 = f40;
                    f41 = 1.0f;
                    f42 = f6;
                    f43 = f32;
                    i12 = g0;
                    f44 = f23;
                } else {
                    canvas6 = canvas3;
                    i12 = g0;
                    f43 = f12;
                    imageViewArr2 = imageViewArr;
                    f29 = f;
                    f42 = f6;
                    i4 = i2;
                    arrayList3 = arrayList;
                    f41 = 1.0f;
                    b2 = 2;
                    f39 = 0.0f;
                    f44 = f14;
                    f35 = f10;
                }
                photoViewer.S(f44, f42, f43, f15, canvas6);
                float f1012 = f42;
                float f1022 = f43;
                float f1032 = f15;
                Canvas canvas102 = canvas6;
                imageReceiver = photoViewer.r1;
                if (imageReceiver == photoViewer.A4) {
                    if (imageReceiver.B()) {
                        canvas102.save();
                        canvas102.translate(i12 / 2, i4 / 2);
                        float f125 = i12;
                        canvas102.translate(((-(((photoViewer.Z5 + f41) * f125) + gl.M(30.0f))) / f29) + f35, f39);
                        int q4 = photoViewer.r1.q();
                        int o4 = photoViewer.r1.o();
                        if (!photoViewer.G4 && (jp6Var = photoViewer.H1) != null) {
                            d43 d43Var3 = photoViewer.F1;
                            if (d43Var3.a) {
                                i23 = i12;
                                i24 = i4;
                                photoViewer.d(canvas102, i23, i24, q4, o4, f1012, d43Var3, jp6Var);
                                float f126 = q4;
                                float f127 = o4;
                                float min5 = Math.min(f125 / f126, i24 / f127);
                                int i45 = (int) (f126 * min5);
                                int i46 = (int) (f127 * min5);
                                if (!arrayList3.isEmpty()) {
                                    if (photoViewer.t4 == 1 || photoViewer.d2 == 1) {
                                        z9 = photoViewer.F1.h;
                                    } else {
                                        jp6 jp6Var6 = photoViewer.H1;
                                        if (jp6Var6 != null && jp6Var6.l) {
                                            z9 = true;
                                        }
                                    }
                                    if (z9) {
                                        canvas102.scale(-1.0f, f41);
                                    }
                                    photoViewer.r1.setAlpha(f41);
                                    int i47 = (-i45) / b2;
                                    int i48 = (-i46) / b2;
                                    b3 = b2;
                                    photoViewer.r1.i0(i47, i48, i45, i46);
                                    photoViewer.r1.g(canvas102);
                                    nz7Var = photoViewer.y4;
                                    if (nz7Var == null && nz7Var.getVisibility() == 0) {
                                        canvas102.clipRect(i47, i48, i45 / 2, i46 / 2);
                                        if (photoViewer.y4.getMeasuredWidth() != q4 || photoViewer.y4.getMeasuredHeight() != o4) {
                                            photoViewer.y4.measure(View.MeasureSpec.makeMeasureSpec(q4, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(o4, TLObject.FLAG_30));
                                            photoViewer.y4.layout(0, 0, q4, o4);
                                        }
                                        canvas102.scale(min5, min5);
                                        canvas102.translate((-q4) / 2, (-o4) / 2);
                                        f59 = 1.0f;
                                        photoViewer.y4.setAlpha(1.0f);
                                        photoViewer.y4.draw(canvas102);
                                    } else {
                                        f59 = 1.0f;
                                    }
                                    canvas102.restore();
                                }
                                z9 = false;
                                if (z9) {
                                }
                                photoViewer.r1.setAlpha(f41);
                                int i472 = (-i45) / b2;
                                int i482 = (-i46) / b2;
                                b3 = b2;
                                photoViewer.r1.i0(i472, i482, i45, i46);
                                photoViewer.r1.g(canvas102);
                                nz7Var = photoViewer.y4;
                                if (nz7Var == null) {
                                }
                                f59 = 1.0f;
                                canvas102.restore();
                            }
                        }
                        i23 = i12;
                        i24 = i4;
                        float f1262 = q4;
                        float f1272 = o4;
                        float min52 = Math.min(f125 / f1262, i24 / f1272);
                        int i452 = (int) (f1262 * min52);
                        int i462 = (int) (f1272 * min52);
                        if (!arrayList3.isEmpty()) {
                        }
                        z9 = false;
                        if (z9) {
                        }
                        photoViewer.r1.setAlpha(f41);
                        int i4722 = (-i452) / b2;
                        int i4822 = (-i462) / b2;
                        b3 = b2;
                        photoViewer.r1.i0(i4722, i4822, i452, i462);
                        photoViewer.r1.g(canvas102);
                        nz7Var = photoViewer.y4;
                        if (nz7Var == null) {
                        }
                        f59 = 1.0f;
                        canvas102.restore();
                    } else {
                        i23 = i12;
                        f59 = f41;
                        b3 = b2;
                    }
                    photoViewer.m1.setMoveProgress(f59 - f1032);
                    n1a n1aVar2 = photoViewer.B1;
                    if (n1aVar2 == null || !n1aVar2.a()) {
                        canvas102.save();
                        canvas102.translate(f35, f1022 / f1012);
                        canvas102.translate((-(((photoViewer.Z5 + 1.0f) * i23) + gl.M(30.0f))) / f29, (-f1022) / f1012);
                        kd8 kd8Var3 = kd8VarArr[b3];
                        kd8Var3.o = 1.0f;
                        kd8Var3.e(0, 1.0f, false);
                        kd8VarArr[b3].c(canvas102);
                        if (photoViewer.K) {
                            imageViewArr2[b3].setAlpha(1.0f);
                        }
                        canvas102.restore();
                    }
                } else {
                    byte b11 = b2;
                    if (photoViewer.K) {
                        imageViewArr2[b11].setAlpha(0.0f);
                    }
                }
                i22 = photoViewer.v3;
                if (i22 != 0) {
                    int i49 = i22 - 1;
                    photoViewer.v3 = i49;
                    if (i49 == 0) {
                        pg8 pg8Var = photoViewer.w3;
                        if (pg8Var != null && !photoViewer.E2) {
                            try {
                                og8 og8Var = photoViewer.U8;
                                photoViewer.C3 = og8Var != null ? og8Var.d() : pg8Var.getBitmap();
                                drawable = null;
                            } catch (Throwable th) {
                                Bitmap bitmap2 = photoViewer.C3;
                                if (bitmap2 != null) {
                                    bitmap2.recycle();
                                    drawable = null;
                                    photoViewer.C3 = null;
                                } else {
                                    drawable = null;
                                }
                                yc4.f(th);
                            }
                            Bitmap bitmap3 = photoViewer.C3;
                            ImageView imageView = photoViewer.x3;
                            if (bitmap3 != null) {
                                imageView.setVisibility(0);
                                photoViewer.x3.setImageBitmap(photoViewer.C3);
                            } else {
                                imageView.setImageDrawable(drawable);
                            }
                        }
                        if (photoViewer.U8 != null) {
                            photoViewer.B();
                        }
                    } else {
                        photoViewer.f0.invalidate();
                    }
                }
                if (photoViewer.u2) {
                    canvas102.restore();
                }
                if (photoViewer.z2 != null) {
                    int measuredHeight = ((int) ((f1012 - 1.0f) * r0.getMeasuredHeight())) / 2;
                    ihc ihcVar = photoViewer.A1;
                    if (ihcVar.j) {
                        int i50 = (int) (f1022 / f1012);
                        ihcVar.setBounds(photoViewer.z2.getLeft(), (photoViewer.z2.getTop() - measuredHeight) + i50, photoViewer.z2.getRight(), photoViewer.z2.getBottom() + measuredHeight + i50);
                        photoViewer.A1.draw(canvas102);
                    }
                    if (photoViewer.B1.a()) {
                        photoViewer.B1.setBounds(photoViewer.z2.getLeft(), (int) ((photoViewer.G.getAlpha() * gl.M(90.0f)) + gl.m), photoViewer.z2.getRight(), photoViewer.z2.getBottom() + measuredHeight + ((int) (f1022 / f1012)));
                        photoViewer.B1.draw(canvas102);
                    }
                }
                if (a()) {
                    photoViewer.P8.endRecording();
                    canvas.drawRenderNode(photoViewer.P8);
                    canvas102 = canvas;
                }
                photoViewer.R(canvas102);
            }
        }
        f14 = f10;
        f15 = 1.0f;
        f16 = 0.0f;
        if (photoViewer.I3) {
        }
        if (photoViewer.I4) {
        }
        z2 = z;
        z3 = false;
        f17 = 1.0f;
        if (!z2) {
        }
        photoViewer.K4 = false;
        matrix = photoViewer.L4;
        matrix.reset();
        ge8Var = photoViewer.O1;
        if (ge8Var != null) {
            if (photoViewer.O1.getRenderView().getAlpha() <= 0.99f) {
            }
        }
        if (photoViewer.B4.B()) {
        }
        a6bVar = photoViewer.o5;
        if (a6bVar == null) {
        }
        f18 = 20.0f;
        f19 = f11;
        f20 = f10;
        arrayList2 = arrayList;
        canvas3.save();
        f21 = g0;
        float f9122 = f21 / f;
        i3 = i2;
        float f9222 = i3;
        float f9322 = f9222 / f;
        canvas3.translate(f9122 + photoViewer.Y(photoViewer.t4), f9322 + photoViewer.Z(photoViewer.t4));
        matrix.preTranslate(f9122 + photoViewer.Y(photoViewer.t4), f9322 + photoViewer.Z(photoViewer.t4));
        float f9422 = f12 + 0.0f;
        canvas3.translate(f14, f9422);
        matrix.preTranslate(f14, f9422);
        f22 = f6 - f16;
        canvas3.scale(f22, f22);
        matrix.preScale(f22, f22);
        canvas3.rotate(f19);
        matrix.preRotate(f19);
        if (photoViewer.t4 == 3) {
        }
        f23 = f14;
        if (photoViewer.B3) {
        }
        f24 = f22;
        f25 = f21;
        i4 = i3;
        f26 = f20;
        matrix2 = matrix;
        f27 = f19;
        f28 = f13;
        imageViewArr2 = imageViewArr;
        f29 = f;
        f30 = 1.0f;
        canvas4 = canvas3;
        arrayList3 = arrayList2;
        z4 = z3;
        if (!z2) {
        }
        q = photoViewer.B4.q();
        o = photoViewer.B4.o();
        float f95222 = q;
        float f96222 = f25 / f95222;
        float f97222 = o;
        float f98222 = f9222 / f97222;
        float min4222 = Math.min(f96222, f98222);
        int i34222 = (int) (f95222 * min4222);
        z5 = z4;
        int i35222 = (int) (f97222 * min4222);
        int i36222 = o;
        if (arrayList3.isEmpty()) {
        }
        i8 = i7;
        i10 = i36222;
        f34 = 1.0f;
        b = photoViewer.t4;
        if (b == 3) {
        }
        f35 = f26;
        if (z5) {
        }
        f36 = f31;
        canvas4.save();
        if (f28 <= 0.0f) {
        }
        int i37222222222 = i6;
        float f99222222222 = (-i37222222222) / 2;
        int i38222222222 = i5;
        float f100222222222 = (-i38222222222) / 2;
        canvas4.translate(f99222222222, f100222222222);
        if (!z2) {
        }
        canvas4.scale(min4222, min4222);
        if (z2) {
        }
        if (z6) {
        }
        if (photoViewer.x4.getVisibility() == 0) {
        }
        canvas5.restore();
        if (z5) {
        }
        canvas5.restore();
        i11 = 0;
        while (true) {
            gradientDrawableArr = photoViewer.w1;
            if (i11 < gradientDrawableArr.length) {
            }
            i11++;
        }
        canvas6 = canvas5;
        f15 = f40;
        f41 = 1.0f;
        f42 = f6;
        f43 = f32;
        i12 = g0;
        f44 = f23;
        photoViewer.S(f44, f42, f43, f15, canvas6);
        float f10122 = f42;
        float f10222 = f43;
        float f10322 = f15;
        Canvas canvas1022 = canvas6;
        imageReceiver = photoViewer.r1;
        if (imageReceiver == photoViewer.A4) {
        }
        i22 = photoViewer.v3;
        if (i22 != 0) {
        }
        if (photoViewer.u2) {
        }
        if (photoViewer.z2 != null) {
        }
        if (a()) {
        }
        photoViewer.R(canvas1022);
    }

    public final boolean Z1(int i) {
        bf8 bf8Var = this.i7;
        if (bf8Var == null) {
            return false;
        }
        if (!bf8Var.a(i) && !this.i7.e(i)) {
            return false;
        }
        boolean z = kha.a;
        if (!l96.e(1024)) {
            return false;
        }
        File b = this.i7.b(i);
        if (b == null || !b.exists()) {
            return kha.x0 && (this.i7.d(i) instanceof TLRPC.Document);
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0022, code lost:
    
        if ((r4 & 4) == 0) goto L12;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0030 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0031 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int a0(boolean z) {
        xe8 xe8Var = this.W4;
        ArrayList arrayList = xe8Var.e;
        if (arrayList == null) {
            return 0;
        }
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            dhc dhcVar = (dhc) xe8Var.e.get(i2);
            if (dhcVar.a == 0) {
                byte b = dhcVar.b;
                if ((b & 1) == 0) {
                }
                i++;
                if (!z) {
                    return i;
                }
            }
            if (dhcVar.k.isEmpty()) {
                continue;
            }
            i++;
            if (!z) {
            }
        }
        return i;
    }

    public final void a1() {
        Activity activity = this.E;
        if (activity instanceof LaunchActivity) {
            ((LaunchActivity) activity).a1.remove(this.t1);
        }
        org.telegram.ui.ActionBar.e eVar = this.l4;
        if (eVar == null || eVar.getFragmentView() == null) {
            return;
        }
        this.l6 = 1.0f;
        View fragmentView = this.l4.getFragmentView();
        fragmentView.setScaleX(1.0f);
        fragmentView.setScaleY(1.0f);
        s12 s12Var = this.b2;
        if (s12Var != null) {
            ex0 ex0Var = s12Var.c;
            ex0Var.setScaleX(1.0f);
            ex0Var.setScaleY(1.0f);
        }
    }

    public final void b(float f, float f2, float f3, boolean z) {
        if (this.Z5 == f && this.W5 == f2 && this.X5 == f3) {
            return;
        }
        this.Q6 = z;
        this.d6 = f;
        this.b6 = f2;
        this.c6 = f3;
        this.m6 = System.currentTimeMillis();
        AnimatorSet animatorSet = new AnimatorSet();
        this.o6 = animatorSet;
        animatorSet.playTogether(ObjectAnimator.ofFloat(this, rn.g, 0.0f, 1.0f));
        this.o6.setInterpolator(this.s6);
        this.o6.setDuration(250L);
        this.o6.addListener(new wd8(this, (byte) 7));
        this.o6.start();
    }

    public final ClippingImageView[] b0(ff8 ff8Var) {
        int i = (gl.P1() || ff8Var == null || ff8Var.m == null) ? 0 : 1;
        ClippingImageView[] clippingImageViewArr = new ClippingImageView[i + 1];
        clippingImageViewArr[0] = this.i0;
        if (i != 0) {
            gja gjaVar = ff8Var.m;
            clippingImageViewArr[1] = gjaVar;
            gjaVar.setAdditionalTranslationY(ff8Var.n);
        }
        return clippingImageViewArr;
    }

    public final void b1(ClickableSpan clickableSpan, TextView textView) {
        if (textView == null || !(clickableSpan instanceof URLSpan)) {
            clickableSpan.onClick(textView);
            return;
        }
        String url = ((URLSpan) clickableSpan).getURL();
        if (url.startsWith(MediaStreamTrack.VIDEO_TRACK_KIND)) {
            if (this.G2 == null || this.S4 == null) {
                return;
            }
            int intValue = Utilities.z(url).intValue();
            if (this.G2.U() == -9223372036854775807L) {
                this.a3 = intValue / ((float) this.S4.L0());
                return;
            }
            long j = intValue * 1000;
            this.G2.o0(j);
            this.q3.h(true, j / this.G2.U());
            this.r3.invalidate();
            return;
        }
        if (url.startsWith("#")) {
            if (this.E instanceof LaunchActivity) {
                dk3 dk3Var = new dk3(null);
                dk3Var.p2 = url;
                ((LaunchActivity) this.E).u0(dk3Var, false, true);
                A(false, false);
                return;
            }
            return;
        }
        if (this.k4 == null || !((clickableSpan instanceof zac) || gl.E3(url))) {
            clickableSpan.onClick(textView);
        } else {
            ij.n0(this.k4, url, true, true);
        }
    }

    public final void b2(AlertDialog$Builder alertDialog$Builder) {
        if (this.E != null) {
            try {
                hd hdVar = this.Q1;
                if (hdVar != null) {
                    hdVar.dismiss();
                    this.Q1 = null;
                }
            } catch (Exception e) {
                yc4.g(e, true);
            }
            try {
                hd o = alertDialog$Builder.o();
                this.Q1 = o;
                o.setCanceledOnTouchOutside(true);
                this.Q1.setOnDismissListener(new o1(this, (byte) 29));
            } catch (Exception e2) {
                yc4.g(e2, true);
            }
        }
    }

    public final void c() {
        int i;
        TLRPC.EncryptedChat encryptedChat;
        if (!V0() || this.d == null || (i = this.O4) < 0) {
            return;
        }
        ArrayList arrayList = this.f7;
        if (i < arrayList.size()) {
            Object obj = arrayList.get(this.O4);
            CharSequence text = c0().getText();
            CharSequence[] charSequenceArr = {text};
            if (this.u7 && !TextUtils.equals(this.v7, text) && this.d.S(this.O4) != 0 && this.d.G() > 0) {
                this.u7 = false;
            }
            ot6 d0 = ot6.d0(this.U);
            cv1 cv1Var = this.k4;
            ArrayList Y = d0.Y(charSequenceArr, cv1Var != null && ((encryptedChat = cv1Var.h) == null || gl.X0(encryptedChat.layer) >= 101), true);
            CharSequence charSequence = charSequenceArr[0];
            this.v7 = charSequence;
            if (obj instanceof rp6) {
                rp6 rp6Var = (rp6) obj;
                rp6Var.a = charSequence;
                rp6Var.n = Y;
            } else if (obj instanceof vp6) {
                vp6 vp6Var = (vp6) obj;
                vp6Var.I = charSequence;
                vp6Var.n = Y;
            }
            if (text.length() != 0 && !this.d.w(this.O4)) {
                V1();
            }
            ef8 ef8Var = this.d;
            if (ef8Var != null) {
                ef8Var.f(text);
            }
        }
    }

    public final wb1 c0() {
        ef8 ef8Var = this.d;
        return (ef8Var == null || !ef8Var.z()) ? this.V1 : this.W1;
    }

    public final void c1(ff8 ff8Var) {
        if (this.v2) {
            w1(true);
        }
        y57 y57Var = this.S4;
        if (y57Var != null && !y57Var.P) {
            tc4.H(this.U).g(this.S4.F0());
        }
        byte b = 0;
        this.e = false;
        this.f = false;
        this.h2 = false;
        this.r4 = true;
        this.S4 = null;
        this.X4 = null;
        this.Y4 = null;
        this.Z4 = null;
        this.a5 = null;
        this.h5 = null;
        this.d5 = null;
        this.r2 = null;
        VideoAds videoAds = this.T4;
        if (videoAds != null) {
            videoAds.stop();
            this.T4 = null;
        }
        if (this.i3 != null) {
            Y1(false, false);
        }
        ie8 ie8Var = this.U1;
        if (ie8Var != null) {
            ie8Var.scrollTo(0, 0);
        }
        this.d2 = 0;
        this.e2 = false;
        this.f2 = false;
        this.g2 = false;
        this.i2 = false;
        lo5 lo5Var = this.i5;
        if (lo5Var != null) {
            lo5Var.a();
            this.i5 = null;
        }
        this.b2 = null;
        g36 g36Var = this.c2;
        if (g36Var != null) {
            g36Var.a();
            this.c2 = null;
        }
        km kmVar = this.k2;
        if (kmVar != null) {
            kmVar.w(this.f0);
            this.k2 = null;
        }
        for (int i = 0; i < 3; i++) {
            kd8 kd8Var = this.X0[i];
            if (kd8Var != null) {
                kd8Var.d(-1, false, true);
            }
        }
        x1(0);
        ld8 ld8Var = this.X7;
        if (ld8Var != null) {
            ld8Var.a();
        }
        this.o1.d(0, false);
        this.B4.g0(null);
        this.E4.a();
        this.A4.g0(null);
        this.D4.a();
        this.C4.g0(null);
        this.F4.a();
        this.f0.post(new bc8(this, ff8Var, b));
        ef8 ef8Var = this.d;
        if (ef8Var != null) {
            ef8Var.F();
        }
        ue5 ue5Var = this.m1;
        ue5Var.d.clear();
        ue5Var.e.clear();
        ue5Var.c.clear();
        ef8 ef8Var2 = this.d;
        if (ef8Var2 != null) {
            ef8Var2.C();
        }
        this.d = null;
        this.q1.f();
        this.i7 = null;
        this.r4 = false;
        this.t8 = 0.0f;
        this.u8 = 1.0f;
        if (ff8Var != null) {
            ff8Var.a.v0(true, true);
        }
        cv1 cv1Var = this.k4;
        if (cv1Var != null) {
            cv1Var.getFragmentView().invalidate();
        }
        Bitmap bitmap = this.N4;
        if (bitmap != null) {
            bitmap.recycle();
            this.N4 = null;
        }
    }

    public final boolean c2(FrameLayout frameLayout) {
        org.telegram.ui.ActionBar.e eVar = this.l4;
        if (!(eVar instanceof cv1) || !fd2.V(((cv1) eVar).e)) {
            return false;
        }
        w21 f = new e31(frameLayout, this.w2).f(ce7.s1(this.U).l4.p1.f(), new nc8(this, (byte) 3));
        f.w = new nc8(this, (byte) 4);
        this.s7 = f.j();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0111  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(Canvas canvas, int i, int i2, int i3, int i4, float f, d43 d43Var, jp6 jp6Var) {
        float f2;
        byte b;
        float f3;
        int i5;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        int i6;
        byte b2;
        float f10;
        float f11;
        float f12;
        int i7;
        float f13;
        float f14;
        float f15;
        byte b3;
        float f16 = i;
        int i8 = i3;
        float f17 = i8;
        float f18 = f16 / f17;
        float f19 = i2;
        int i10 = i4;
        float f20 = i10;
        float f21 = f19 / f20;
        float min = Math.min(f18, f21);
        int i11 = d43Var.i;
        if (i11 != 90 && i11 != 270) {
            i10 = i8;
            i8 = i10;
        }
        int i12 = this.d2;
        if (i12 == 1 || !((b3 = this.t4) == 3 || this.n6 == 3)) {
            if (this.o6 == null || (i5 = this.n6) == -1) {
                f2 = f17;
                b = this.t4;
                if (b == 2 || b == 3) {
                    f3 = 0.0f;
                }
            } else {
                byte b4 = this.t4;
                f2 = f17;
                if (b4 == 1 || i5 == 1) {
                    f3 = 1.0f;
                } else {
                    f3 = this.k6;
                    if (i5 != 0) {
                        f3 = 1.0f - f3;
                    }
                }
                b = b4;
            }
            float f22 = d43Var.j;
            float f23 = d43Var.k;
            float f24 = i10;
            f4 = 1.0f - f3;
            int z = (int) mqb.z(1.0f - f22, f4, f22, f24);
            f5 = i8;
            int i13 = (int) ((((1.0f - f23) * f4) + f23) * f5);
            f6 = z;
            f7 = f16 / f6;
            f8 = i13;
            if (f7 * f8 > f19) {
                f7 = f19 / f8;
            }
            if (i12 != 1 && ((b != 1 || this.n6 == 0) && jp6Var != null)) {
                float f25 = f6 * f7;
                float f26 = f8 * f7;
                if (f18 * f20 <= f19) {
                    f21 = f18;
                }
                float A = me4.A((f2 * f21) / f, f25, f4, f25);
                float A2 = me4.A((f21 * f20) / f, f26, f4, f26);
                canvas.clipRect((-A) / 2.0f, (-A2) / 2.0f, A / 2.0f, A2 / 2.0f);
            }
            i6 = this.d2;
            if (i6 != 1 || d43Var.a) {
                b2 = this.t4;
                if (b2 != 1 || i6 == 1) {
                    float A3 = d43Var.f / me4.A(d43Var.l, 1.0f, f4, 1.0f);
                    f10 = f16 / f24;
                    if (f10 * f5 > f19) {
                        f10 = f19 / f5;
                    }
                    float f27 = (f10 / min) * A3;
                    if (i6 == 1) {
                        if (b2 == 3 || (i7 = this.n6) == 3) {
                            f12 = ((d43Var.m - 1.0f) * f4) + 1.0f;
                        } else if (i7 == 0) {
                            f12 = d43Var.m;
                        }
                        f27 /= f12;
                    }
                    f11 = f27;
                } else {
                    if (jp6Var != null) {
                        f14 = jp6Var.c;
                        f15 = 1.0f;
                    } else {
                        f14 = 1.0f;
                        f15 = 1.0f;
                    }
                    f11 = ((f7 / min) / me4.A(f14, f15, f4, f15)) * f14;
                }
                float f28 = f11;
                canvas.translate(d43Var.d * f3, d43Var.e * f3);
                canvas.scale(f28, f28);
                canvas.translate(mqb.C(d43Var.b, f24, min, f3), mqb.C(d43Var.c, f5, min, f3));
                f13 = d43Var.g + i11;
                if (f13 > 180.0f) {
                    f13 -= 360.0f;
                }
                if (this.d2 == 1 || !(this.t4 == 3 || this.n6 == 3)) {
                    canvas.rotate(f13 * f3);
                } else {
                    canvas.rotate(f13);
                }
            }
            int[] iArr = this.S7;
            iArr[0] = z;
            iArr[1] = i13;
        }
        b = b3;
        f2 = f17;
        f3 = 1.0f;
        float f222 = d43Var.j;
        float f232 = d43Var.k;
        float f242 = i10;
        f4 = 1.0f - f3;
        int z2 = (int) mqb.z(1.0f - f222, f4, f222, f242);
        f5 = i8;
        int i132 = (int) ((((1.0f - f232) * f4) + f232) * f5);
        f6 = z2;
        f7 = f16 / f6;
        f8 = i132;
        if (f7 * f8 > f19) {
        }
        if (i12 != 1) {
            float f252 = f6 * f7;
            float f262 = f8 * f7;
            if (f18 * f20 <= f19) {
            }
            float A4 = me4.A((f2 * f21) / f, f252, f4, f252);
            float A22 = me4.A((f21 * f20) / f, f262, f4, f262);
            canvas.clipRect((-A4) / 2.0f, (-A22) / 2.0f, A4 / 2.0f, A22 / 2.0f);
        }
        i6 = this.d2;
        if (i6 != 1) {
        }
        b2 = this.t4;
        if (b2 != 1) {
        }
        float A32 = d43Var.f / me4.A(d43Var.l, 1.0f, f4, 1.0f);
        f10 = f16 / f242;
        if (f10 * f5 > f19) {
        }
        float f272 = (f10 / min) * A32;
        if (i6 == 1) {
        }
        f11 = f272;
        float f282 = f11;
        canvas.translate(d43Var.d * f3, d43Var.e * f3);
        canvas.scale(f282, f282);
        canvas.translate(mqb.C(d43Var.b, f242, min, f3), mqb.C(d43Var.c, f5, min, f3));
        f13 = d43Var.g + i11;
        if (f13 > 180.0f) {
        }
        if (this.d2 == 1) {
        }
        canvas.rotate(f13 * f3);
        int[] iArr2 = this.S7;
        iArr2[0] = z2;
        iArr2[1] = i132;
    }

    public final Bitmap.CompressFormat d0() {
        return this.d2 == 11 ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG;
    }

    /* JADX WARN: Code restructure failed: missing block: B:191:0x0514, code lost:
    
        if (r2 != 5) goto L199;
     */
    /* JADX WARN: Removed duplicated region for block: B:213:0x09ee  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0c31  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0c48 A[Catch: Exception -> 0x0c5f, TryCatch #0 {Exception -> 0x0c5f, blocks: (B:295:0x0c3b, B:297:0x0c48, B:298:0x0c53, B:300:0x0c57), top: B:294:0x0c3b }] */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0c57 A[Catch: Exception -> 0x0c5f, TRY_LEAVE, TryCatch #0 {Exception -> 0x0c5f, blocks: (B:295:0x0c3b, B:297:0x0c48, B:298:0x0c53, B:300:0x0c57), top: B:294:0x0c3b }] */
    /* JADX WARN: Removed duplicated region for block: B:304:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0c36  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0bb6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d1(y57 y57Var, TLRPC.FileLocation fileLocation, io5 io5Var, io5 io5Var2, ArrayList arrayList, ArrayList arrayList2, List list, int i, ff8 ff8Var) {
        float f;
        boolean z;
        int i2;
        ob1 ob1Var;
        ob1 ob1Var2;
        ef8 ef8Var;
        int i3;
        ArrayList arrayList3;
        cv1 cv1Var;
        io5 io5Var3;
        ImageView imageView;
        y57 y57Var2;
        TLRPC.BotInlineResult botInlineResult;
        bf8 bf8Var;
        int i4;
        cv1 cv1Var2;
        ef8 ef8Var2;
        g41 g41Var;
        bic bicVar;
        y57 y57Var3;
        ef8 ef8Var3;
        cv1 cv1Var3;
        boolean z2;
        TLRPC.MessageAction messageAction;
        int i5;
        ne8 ne8Var;
        TLRPC.WebPage webPage;
        String str;
        TLRPC.Message message;
        int i6 = i;
        this.c = ConnectionsManager.generateClassGuid();
        this.e4 = null;
        this.f4 = false;
        this.S4 = null;
        this.Y4 = null;
        this.Z4 = null;
        this.a5 = null;
        this.d5 = null;
        this.e5 = 0L;
        this.h5 = null;
        this.l5 = false;
        this.X4 = null;
        this.B8 = 0.0f;
        this.A8 = 0L;
        this.O4 = -1;
        String[] strArr = this.b5;
        strArr[0] = null;
        strArr[1] = null;
        strArr[2] = null;
        this.y5 = 0L;
        this.z5 = false;
        this.I5 = 0;
        this.K5 = 0;
        this.t4 = (byte) 0;
        c0().M.b(this.t4 != 0);
        sy5 sy5Var = this.L1;
        if (sy5Var != null) {
            sy5Var.b(this.t4 != 3);
        }
        this.L5 = true;
        this.M5 = false;
        this.N5 = false;
        boolean[] zArr = this.O5;
        zArr[0] = false;
        zArr[1] = this.H5 == 0;
        this.P5 = false;
        this.Q5 = false;
        this.j2 = false;
        this.f0.setTag(1);
        this.Y2 = false;
        this.s1 = false;
        this.X6.clear();
        this.Z6.clear();
        this.b7.clear();
        this.a7.clear();
        this.c7.clear();
        this.e7.clear();
        this.d7.clear();
        this.f7.clear();
        VideoAds videoAds = this.T4;
        if (videoAds != null) {
            videoAds.stop();
            this.T4 = null;
        }
        tl0 tl0Var = this.c0;
        if (tl0Var != null) {
            tl0Var.e();
        }
        this.G.setElevation(0.0f);
        for (int i7 = 0; i7 < 2; i7++) {
            this.Y6[i7].clear();
            this.W6[i7].clear();
        }
        this.V6.clear();
        this.g7 = null;
        this.f0.setPadding(0, 0, 0, 0);
        lo5 lo5Var = this.i5;
        if (lo5Var != null) {
            lo5Var.a();
        }
        this.i5 = ff8Var != null ? ff8Var.e : null;
        this.A5 = ff8Var != null && ff8Var.l;
        this.B5 = (byte) 0;
        this.r0.setText(sc6.M0(2131745067, "ShowAllMedia"));
        R1(this.C0, false, false);
        R1(this.w0, false, true);
        ia8 ia8Var = this.D1;
        if (ia8Var != null) {
            ia8Var.setSubtitle(null);
        }
        this.G.setBackgroundColor(this.f2 ? 0 : 2130706432);
        o();
        this.j0.setVisibility(8);
        this.j0.setTag(0);
        cf8 cf8Var = this.O;
        if (cf8Var != null) {
            cf8Var.d(false, false);
        }
        if (this.d2 != 11 && this.o5 != null) {
            this.A7 = false;
            ImageView imageView2 = this.d1;
            if (imageView2 != null) {
                imageView2.setAlpha(1.0f);
            }
            se8 se8Var = this.x5;
            if (se8Var != null) {
                se8Var.m(false, false);
            }
            this.o5.c();
            ArrayList arrayList4 = this.q5;
            if (arrayList4 != null) {
                arrayList4.clear();
            }
        }
        this.j0.setTranslationY(0.0f);
        this.R1.setTranslationY(0.0f);
        R1(this.D0, false, false);
        gf8 gf8Var = this.T7;
        if (gf8Var != null) {
            gf8Var.setVisibility(4);
            this.U7.setVisibility(4);
            this.T7.setTag(null);
        }
        AnimatorSet animatorSet = this.Z7;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.Z7 = null;
        }
        this.r6 = true;
        this.q6.h = this;
        this.l2 = false;
        this.w = 0;
        this.p0.u(3);
        this.p0.u(5);
        this.p0.u(25);
        this.p0.u(21);
        this.p0.u(23);
        this.p0.u(9);
        this.p0.u(10);
        this.p0.u(12);
        this.p0.u(13);
        this.p0.u(15);
        this.p0.u(14);
        this.p0.u(7);
        this.p0.u(8);
        this.s0.setVisibility(8);
        this.A0.setVisibility(8);
        this.q0.setVisibility(8);
        this.G.setTranslationY(0.0f);
        this.r2 = null;
        this.O0.setAlpha(1.0f);
        this.O0.setTranslationY(0.0f);
        this.O0.setVisibility(8);
        this.G.setTitleRightMargin(0);
        this.P0.setAlpha(1.0f);
        this.P0.setTranslationY(0.0f);
        this.P0.setVisibility(8);
        D2();
        this.Q0.setVisibility(8);
        this.T0.setVisibility(8);
        this.o0.setVisibility(8);
        this.T0.setTranslationY(0.0f);
        this.Q0.setAlpha(1.0f);
        this.T0.setAlpha(1.0f);
        this.Q0.setTranslationY(0.0f);
        this.Z0.setVisibility(8);
        this.Z0.setTag(null);
        this.a1.setVisibility(8);
        this.d1.setVisibility(8);
        this.d1.setTag(null);
        this.V1.E(false, false);
        this.V1.D(false, false);
        this.W1.E(false, false);
        this.c1.setVisibility(8);
        this.b1.setVisibility(8);
        this.Q0.getLayoutParams().height = -2;
        this.n0.setVisibility(8);
        this.m0.setVisibility(8);
        m2(false, false);
        f2(false, false);
        k2(false, false);
        this.Y7.setVisibility(8);
        this.k1.setVisibility(8);
        gl.R3(1.0f, this.f1, false, false);
        gl.R3(1.0f, this.g1, false, false);
        gl.R3(1.0f, this.h1, false, false);
        this.N.a(null, true);
        R1(this.E0, false, true);
        this.r = false;
        wa6 wa6Var = this.g1;
        if (wa6Var != null) {
            wa6Var.a(true, false);
        }
        ld8 ld8Var = this.X7;
        if (ld8Var != null) {
            ld8Var.setAlpha(1.0f);
        }
        el7 el7Var = this.e1;
        el7Var.e = false;
        el7Var.d.f(false, true);
        el7Var.invalidateSelf();
        this.V0.setVisibility(8);
        this.R1.setTag(null);
        this.R1.setVisibility(4);
        ia8 ia8Var2 = this.D1;
        if (ia8Var2 != null) {
            ia8Var2.setVisibility(8);
        }
        ab8 ab8Var = this.J1;
        if (ab8Var != null) {
            ab8Var.setVisibility(8);
        }
        for (int i8 = 0; i8 < 3; i8++) {
            kd8 kd8Var = this.X0[i8];
            if (kd8Var != null) {
                kd8Var.d(-1, false, true);
            }
        }
        ue5 ue5Var = this.m1;
        if (ue5Var != null) {
            ue5Var.d();
            this.m1.setAnimateBackground(!org.telegram.messenger.a.r());
        }
        ef8 ef8Var4 = this.d;
        if (ef8Var4 != null && ef8Var4.x() > 0) {
            this.I5 = this.d.x();
        }
        if (y57Var != null) {
            this.u1 = org.telegram.messenger.a.b.getSharedPreferences("playback_speed", 0).getFloat("speed" + y57Var.A0() + "_" + y57Var.e1(), 1.0f);
        } else {
            this.u1 = 1.0f;
        }
        S1(false, true);
        this.a.a(this.g2, false);
        boolean z3 = y57Var != null && (ce7.s1(this.U).E2(y57Var.A0()) || (((message = y57Var.k) != null && message.noforwards) || y57Var.y2()));
        try {
            if (y57Var != null && arrayList == null) {
                TLRPC.Message message2 = y57Var.k;
                if (message2 != null && (y57.n1(message2) instanceof TLRPC.TL_messageMediaWebPage) && y57.n1(y57Var.k).webpage != null && (str = (webPage = y57.n1(y57Var.k).webpage).site_name) != null) {
                    String lowerCase = str.toLowerCase();
                    if (lowerCase.equals("instagram") || lowerCase.equals("twitter") || "telegram_album".equals(webPage.type)) {
                        TextUtils.isEmpty(webPage.author);
                        if (webPage.cached_page instanceof TL_iv.TL_page) {
                            for (int i10 = 0; i10 < webPage.cached_page.blocks.size() && !(webPage.cached_page.blocks.get(i10) instanceof TL_iv.pageBlockAuthorDate); i10++) {
                            }
                        }
                        ArrayList l2 = y57Var.l2();
                        if (!l2.isEmpty()) {
                            this.w = y57Var.e1();
                            this.M5 = false;
                            this.X6.addAll(l2);
                            this.I5 = this.X6.size();
                            int indexOf = this.X6.indexOf(y57Var);
                            if (indexOf < 0) {
                                indexOf = 0;
                            }
                            K1(indexOf);
                        }
                    }
                }
                if (y57Var.x()) {
                    this.B5 = (byte) 1;
                    this.r0.setText(sc6.M0(2131745069, "ShowAllFiles"));
                } else if (y57Var.q3()) {
                    this.B5 = (byte) 5;
                    this.r0.setText(sc6.M0(2131745068, "ShowAllGIFs"));
                }
                if (this.s4 && ((ne8Var = this.g0) == null || !ne8Var.y)) {
                    this.j0.setTag(null);
                    this.j0.setVisibility(8);
                }
                if (this.w == 0) {
                    this.X6.add(y57Var);
                    this.p0.Q(25, (z3 || !y57Var.Q3() || y57Var.D3()) ? false : true);
                    int i11 = 0;
                    if (y57Var.T != 0) {
                        this.M5 = false;
                    } else if (this.k2 != null) {
                        this.M5 = false;
                        if (y57Var.w() && !z3) {
                            R1(this.C0, true, false);
                        }
                    } else if (!y57Var.r1 && !y57Var.Z3() && !y57Var.q4() && !(y57.n1(y57Var.k) instanceof TLRPC.TL_messageMediaInvoice) && !(y57.n1(y57Var.k) instanceof TLRPC.TL_messageMediaWebPage) && ((messageAction = y57Var.k.action) == null || (messageAction instanceof TLRPC.TL_messageActionEmpty))) {
                        this.M5 = true;
                        this.Y6[0].put(y57Var.e1(), y57Var);
                        cv1 cv1Var4 = this.k4;
                        if (cv1Var4 != null) {
                            i5 = (cv1Var4.j8() || (r2 = this.k4.g4) == 3) ? 5 : 5;
                            i11 = 0;
                            R1(this.C0, !z3, false);
                        }
                        this.p0.R(i5);
                        long A0 = y57Var.A0();
                        boolean B = A0 < 0 ? fd2.B(ce7.s1(y57Var.K1).M0(Long.valueOf(-A0))) : true;
                        r7 r7Var = this.p0;
                        if (B) {
                            r7Var.R(21);
                        } else {
                            r7Var.u(21);
                        }
                        this.p0.R(3);
                        i11 = 0;
                        R1(this.C0, !z3, false);
                    } else if (this.s4 && y57Var.T == 0) {
                        i11 = 0;
                        R1(this.C0, true, false);
                    } else {
                        i11 = 0;
                    }
                    K1(i11);
                }
            } else if (arrayList2 != null) {
                this.d7.addAll(arrayList2);
                K1(i6);
            } else if (fileLocation != null) {
                long j = ff8Var != null ? ff8Var.f : 0L;
                this.y5 = j;
                this.z5 = ff8Var != null && ff8Var.p;
                if (io5Var != null || j == 0) {
                    io5Var3 = io5Var;
                } else {
                    int i12 = this.U;
                    io5Var3 = j > 0 ? io5.m(this.U, 0, ce7.s1(i12).X1(Long.valueOf(this.y5))) : io5.m(this.U, 0, ce7.s1(i12).M0(Long.valueOf(-this.y5)));
                }
                if (io5Var3 == null) {
                    return;
                }
                this.Z6.add(io5Var3);
                this.a7.add(io5Var2 != null ? io5Var2 : io5Var3);
                this.g7 = io5Var3;
                this.b7.add(Long.valueOf(ff8Var != null ? ff8Var.g : 0L));
                this.c7.add(null);
                this.e7.add(new TLRPC.TL_photoEmpty());
                this.l2 = true;
                this.p0.u(3);
                this.p0.R(9);
                K1(0);
                if (this.d2 == 1) {
                    if (T2()) {
                        this.o0.setVisibility(0);
                    } else {
                        this.T0.setVisibility(0);
                    }
                    this.T0.setTranslationY(0.0f);
                    this.T0.setAlpha(1.0f);
                    View view = this.k0;
                    if (view != null) {
                        view.setVisibility(0);
                        this.k0.setAlpha(1.0f);
                    }
                    this.j0.setVisibility(8);
                    this.j0.setTag(null);
                    this.f0.setTag(null);
                }
            } else {
                if (arrayList != null) {
                    while (i3 < arrayList.size()) {
                        y57 y57Var4 = (y57) arrayList.get(i3);
                        if (i3 != i6) {
                            i3 = y57Var4.x3() ? i3 + 1 : 0;
                        } else {
                            i6 = this.X6.size();
                        }
                        this.X6.add(y57Var4);
                    }
                    int i13 = 0;
                    while (true) {
                        int size = this.X6.size();
                        arrayList3 = this.X6;
                        if (i13 >= size) {
                            break;
                        }
                        y57 y57Var5 = (y57) arrayList3.get(i13);
                        this.Y6[y57Var5.A0() == this.D5 ? (char) 0 : (char) 1].put(y57Var5.e1(), y57Var5);
                        i13++;
                    }
                    y57 y57Var6 = (y57) arrayList3.get(i6);
                    this.p0.Q(25, !z3 && y57Var6.Q3());
                    if (y57Var6.r1 || y57Var6.Z3() || y57Var6.q4() || ((cv1Var = this.k4) != null && cv1Var.j8())) {
                        this.I5 = this.X6.size();
                    } else {
                        this.P5 = this.k4 == null;
                        if (this.l4 instanceof ProfileActivity) {
                            this.Q5 = true;
                        }
                        if (ff8Var != null) {
                            this.J5 = ff8Var.q;
                        }
                        this.p0.R(5);
                        long A02 = y57Var6.A0();
                        boolean B2 = A02 < 0 ? fd2.B(ce7.s1(y57Var6.K1).M0(Long.valueOf(-A02))) : true;
                        r7 r7Var2 = this.p0;
                        if (B2) {
                            r7Var2.R(21);
                        } else {
                            r7Var2.u(21);
                        }
                        if (y57Var6.w() && !z3) {
                            R1(this.C0, true, false);
                        }
                        if (y57Var6.x()) {
                            this.B5 = (byte) 1;
                            this.r0.setText(sc6.M0(2131745069, "ShowAllFiles"));
                        } else if (y57Var6.q3()) {
                            this.B5 = (byte) 5;
                            this.r0.setText(sc6.M0(2131745068, "ShowAllGIFs"));
                        }
                    }
                    K1(i6);
                    f = 1.0f;
                } else if (list != null) {
                    int i14 = this.d2;
                    if (i14 != -1 && !this.e2 && !this.f2 && ((i14 == 0 || i14 == 4 || ((i14 == 2 || i14 == 5) && list.size() > 1)) && !this.f4)) {
                        this.O0.setVisibility(0);
                        this.P0.setVisibility(0);
                        D2();
                    }
                    od8 od8Var = this.V1;
                    int i15 = this.d2;
                    od8Var.C(i15 != -1 && (i15 == 2 || i15 == 5) && this.d.h());
                    pd8 pd8Var = this.W1;
                    int i16 = this.d2;
                    pd8Var.C(i16 != -1 && (i16 == 2 || i16 == 5) && this.d.h());
                    this.p0.setVisibility(8);
                    this.p0.Q(25, false);
                    this.f7.addAll(list);
                    Object obj = this.f7.get(i6);
                    int i17 = this.d2;
                    if (i17 == -1 || !(obj instanceof rp6)) {
                        boolean z4 = obj instanceof TLRPC.BotInlineResult;
                        ImageView imageView3 = this.a1;
                        if (z4) {
                            imageView3.setVisibility(8);
                            this.c1.setVisibility(8);
                            this.b1.setVisibility(8);
                        } else {
                            imageView3.setVisibility((!(obj instanceof vp6) || ((vp6) obj).H) ? 8 : 0);
                            this.c1.setVisibility(8);
                            this.b1.setVisibility(8);
                            if (this.a1.getVisibility() == 0) {
                                z = true;
                            }
                        }
                        z = false;
                    } else {
                        if (i17 == 10) {
                            this.a1.setVisibility(8);
                            this.c1.setVisibility(8);
                            this.b1.setVisibility(8);
                        } else if (this.i2) {
                            this.a1.setVisibility(8);
                            this.c1.setVisibility(8);
                            this.b1.setVisibility(8);
                            this.n0.setVisibility(0);
                            this.m0.setVisibility(0);
                            this.Q0.getLayoutParams().height = gl.M(84.0f);
                        } else {
                            boolean z5 = ((rp6) obj).b;
                            ImageView imageView4 = this.a1;
                            if (z5) {
                                imageView4.setVisibility(8);
                                this.c1.setVisibility(8);
                                this.b1.setVisibility(8);
                                this.j0.setVisibility(0);
                                this.j0.setTag(1);
                                this.j0.setTranslationY(-gl.M(48.0f));
                            } else {
                                imageView4.setVisibility(i17 != 1 ? 0 : 8);
                                this.c1.setVisibility(this.d2 != 1 ? 8 : 0);
                                this.b1.setVisibility(this.d2 != 1 ? 8 : 0);
                            }
                        }
                        z = !this.i2;
                    }
                    this.j2 = z && ((ef8Var = this.d) == null || ef8Var.y());
                    if (this.k4 != null && (ob1Var2 = this.V1.N) != null) {
                        ob1Var2.getAdapter().V(this.k4.r8);
                        this.V1.N.getAdapter().f0 = this.k4.e != null;
                        this.V1.N.getAdapter().g0 = false;
                    }
                    if (this.k4 == null || (ob1Var = this.W1.N) == null) {
                        i2 = 0;
                    } else {
                        ob1Var.getAdapter().V(this.k4.r8);
                        this.W1.N.getAdapter().f0 = this.k4.e != null;
                        i2 = 0;
                        this.W1.N.getAdapter().g0 = false;
                    }
                    if (this.d2 != -1) {
                        if (!this.g2) {
                            this.Q0.setVisibility(i2);
                        }
                        if (T2()) {
                            this.o0.setVisibility(i2);
                        } else if (!this.g2) {
                            this.T0.setVisibility(i2);
                            this.T0.setTranslationY(0.0f);
                            this.T0.setAlpha(1.0f);
                        }
                        View view2 = this.k0;
                        if (view2 == null || (this.R4 && this.d2 != 11)) {
                            f = 1.0f;
                        } else {
                            view2.setVisibility(0);
                            f = 1.0f;
                            this.k0.setAlpha(1.0f);
                        }
                        this.j0.setVisibility(8);
                        this.j0.setTag(null);
                        this.f0.setTag(null);
                    } else {
                        f = 1.0f;
                    }
                    K1(i6);
                    int i18 = this.d2;
                    if (i18 == 1) {
                        this.Z0.setVisibility(0);
                        this.d1.setVisibility(0);
                    } else if (i18 == 4 || i18 == 5) {
                        this.Z0.setVisibility(8);
                        this.d1.setVisibility(8);
                    } else {
                        ImageView imageView5 = this.Z0;
                        imageView5.setVisibility(imageView5.getTag() != null ? 0 : 8);
                        ImageView imageView6 = this.d1;
                        imageView6.setVisibility(imageView6.getTag() != null ? 0 : 8);
                    }
                    O2();
                } else {
                    f = 1.0f;
                    K1(i6);
                }
                imageView = this.d1;
                if (imageView != null) {
                    imageView.setAlpha(this.A7 ? 0.4f : f);
                }
                this.r2 = null;
                if (this.k2 == null && !this.A5) {
                    if (this.D5 != 0 || this.I5 != 0 || (y57Var3 = this.S4) == null || y57Var3.r1) {
                        if (this.y5 != 0 && this.d.s()) {
                            this.r2 = ce7.s1(this.U).U0(this.y5);
                            ep7.f(this.U).k(ep7.g3, this.r2);
                        }
                    } else if (this.G5 && (cv1Var3 = this.k4) != null) {
                        ArrayList Q6 = cv1Var3.Q6();
                        if (Q6 != null) {
                            this.X6.clear();
                            for (int i19 = 0; i19 < Q6.size(); i19++) {
                                y57 y57Var7 = (y57) Q6.get(i19);
                                if (ot6.h0(y57Var7.k) == this.B5 && !y57Var7.x3()) {
                                    this.X6.add(y57Var7);
                                    this.Y6[0].put(y57Var7.e1(), y57Var7);
                                }
                            }
                            Collections.sort(this.X6, new sn7((byte) 6));
                            this.O4 = -1;
                            for (int i20 = 0; i20 < this.X6.size(); i20++) {
                                if (this.X6.get(i20) == this.S4 || ((y57) this.X6.get(i20)).e1() == this.S4.e1()) {
                                    this.O4 = i20;
                                }
                            }
                            if (this.O4 < 0) {
                                this.O4 = this.X6.size();
                                this.X6.add(this.S4);
                                z2 = false;
                                this.Y6[0].put(this.S4.e1(), this.S4);
                            } else {
                                z2 = false;
                            }
                            M1();
                            cf8 cf8Var2 = this.O;
                            if (cf8Var2 != null) {
                                cf8Var2.d(true, z2);
                                this.O.b(this.O4 + 1, this.X6.size(), z2);
                            }
                        } else {
                            z2 = false;
                        }
                        this.L5 = z2;
                    } else if (ot6.h0(y57Var3.k) == this.B5 && ((ef8Var3 = this.d) == null || !ef8Var3.K())) {
                        ot6.d0(this.U).f0(this.B5, this.c, this.D5, this.C5, true);
                        if (this.H5 != 0) {
                            ot6.d0(this.U).f0(this.B5, this.c, this.H5, this.C5, true);
                        }
                    }
                }
                y57Var2 = this.S4;
                if (!(y57Var2 == null && y57Var2.G4()) && (((botInlineResult = this.X4) == null || !(botInlineResult.type.equals(MediaStreamTrack.VIDEO_TRACK_KIND) || y57.J4(this.X4.document))) && ((bf8Var = this.i7) == null || !(bf8Var.a(i6) || this.i7.e(i6))))) {
                    i4 = -1;
                    if (this.d2 == -1 || !((rp6) this.f7.get(i6)).b) {
                        if (!this.f7.isEmpty()) {
                            Object obj2 = this.f7.get(i6);
                            cv1 cv1Var5 = this.k4;
                            TLRPC.User h = cv1Var5 != null ? cv1Var5.h() : null;
                            boolean z6 = !this.i2 && (!((cv1Var2 = this.k4) == null || cv1Var2.y() || this.k4.W7() || h == null || h.bot || cec.D(h) || ((g41Var = this.k4.Y1) != null && g41Var.E3 != null)) || (this.k4 == null && (ef8Var2 = this.d) != null && ef8Var2.i()));
                            ef8 ef8Var5 = this.d;
                            if (ef8Var5 != null && ef8Var5.V() != null) {
                                z6 = false;
                            }
                            if (obj2 instanceof TLRPC.BotInlineResult) {
                                z6 = false;
                            } else if (z6 && (obj2 instanceof vp6)) {
                                z6 = !((vp6) obj2).H;
                            }
                            this.V1.E(z6, true);
                            this.W1.E(z6, true);
                        }
                        s();
                        bic bicVar2 = this.G2;
                        this.t7 = bicVar2 != null ? bicVar2.T() : i4;
                        fo.b(0);
                        if (th2.t().w()) {
                            th2.t().T(j0());
                        }
                        bicVar = this.G2;
                        if (bicVar != null) {
                            fo.z(bicVar.c0());
                            return;
                        }
                        return;
                    }
                } else {
                    i4 = -1;
                }
                this.Y2 = true;
                Y0(false);
                s();
                bic bicVar22 = this.G2;
                this.t7 = bicVar22 != null ? bicVar22.T() : i4;
                fo.b(0);
                if (th2.t().w()) {
                }
                bicVar = this.G2;
                if (bicVar != null) {
                }
            }
            fo.b(0);
            if (th2.t().w()) {
            }
            bicVar = this.G2;
            if (bicVar != null) {
            }
        } catch (Exception e) {
            yc4.f(e);
            return;
        }
        f = 1.0f;
        imageView = this.d1;
        if (imageView != null) {
        }
        this.r2 = null;
        if (this.k2 == null) {
            if (this.D5 != 0) {
            }
            if (this.y5 != 0) {
                this.r2 = ce7.s1(this.U).U0(this.y5);
                ep7.f(this.U).k(ep7.g3, this.r2);
            }
        }
        y57Var2 = this.S4;
        if (y57Var2 == null) {
        }
        i4 = -1;
        if (this.d2 == -1) {
        }
        if (!this.f7.isEmpty()) {
        }
        s();
        bic bicVar222 = this.G2;
        this.t7 = bicVar222 != null ? bicVar222.T() : i4;
    }

    public final void d2() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.w2, this.E);
        String M0 = sc6.M0(R.string.AppName, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        alertDialog$Builder.j(sc6.M0(2131747550, "OK"), null);
        y57 y57Var = this.S4;
        if (y57Var != null && y57.K4(y57Var.k) && tc4.H(this.S4.K1).T(this.b5[0])) {
            hdVar.U = sc6.M0(2131746923, null);
        } else {
            hdVar.U = sc6.M0(2131746937, null);
        }
        b2(alertDialog$Builder);
    }

    /* JADX WARN: Code restructure failed: missing block: B:413:0x065c, code lost:
    
        if (y57.B0(((y57) b00.g(1, r22.V6)).k) != r22.H5) goto L370;
     */
    /* JADX WARN: Code restructure failed: missing block: B:414:0x069d, code lost:
    
        r1 = 1;
        r11 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:439:0x069b, code lost:
    
        if (y57.B0(((y57) r22.V6.get(0)).k) != r22.H5) goto L370;
     */
    @Override // ap7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList arrayList;
        SparseArray[] sparseArrayArr;
        int i3;
        y57 y57Var;
        int i4;
        int e1;
        int i5;
        char c;
        TLRPC.Chat M0;
        TLRPC.User user;
        io5 m;
        ArrayList<TLRPC.PhotoSize> arrayList2;
        int i6;
        long j;
        y57 y57Var2;
        TLRPC.Document F0;
        y57 y57Var3;
        TLRPC.BotInlineResult botInlineResult;
        bf8 bf8Var;
        float f = 1.0f;
        int i7 = 3;
        int i8 = 2;
        boolean z = true;
        int i10 = 0;
        r7 = false;
        boolean z2 = false;
        if (i == ep7.Z1) {
            String str = (String) objArr[0];
            for (int i11 = 0; i11 < 3; i11++) {
                String str2 = this.b5[i11];
                if (str2 != null && str2.equals(str)) {
                    if (i11 == 0 || ((i11 == 1 && this.r1 == this.C4) || (i11 == 2 && this.r1 == this.A4))) {
                        z2 = true;
                    }
                    this.X0[i11].f(z2, 1.0f);
                    v(i11, true);
                    return;
                }
            }
            return;
        }
        if (i == ep7.u3) {
            A(false, false);
            return;
        }
        if (i == ep7.Y1) {
            String str3 = (String) objArr[0];
            int i12 = 0;
            while (i12 < 3) {
                String str4 = this.b5[i12];
                if (str4 != null && str4.equals(str3)) {
                    boolean z3 = i12 == 0 || (i12 == 1 && this.r1 == this.C4) || (i12 == 2 && this.r1 == this.A4);
                    this.X0[i12].f(z3, 1.0f);
                    v(i12, z3);
                    if (this.G2 == null && i12 == 0 && (((y57Var3 = this.S4) != null && y57.K4(y57Var3.k)) || (((botInlineResult = this.X4) != null && (botInlineResult.type.equals(MediaStreamTrack.VIDEO_TRACK_KIND) || y57.J4(this.X4.document))) || ((bf8Var = this.i7) != null && (bf8Var.a(this.O4) || this.i7.e(this.O4)))))) {
                        Y0(false);
                    }
                    if (i12 != 0 || this.G2 == null) {
                        return;
                    }
                    this.g5 = true;
                    return;
                }
                i12++;
            }
            return;
        }
        if (i == ep7.X1) {
            String str5 = (String) objArr[0];
            int i13 = 0;
            while (i13 < i7) {
                String str6 = this.b5[i13];
                if (str6 != null && str6.equals(str5)) {
                    float min = Math.min(f, ((Long) objArr[1]).longValue() / ((Long) objArr[2]).longValue());
                    this.X0[i13].f(i13 == 0 || (i13 == 1 && this.r1 == this.C4) || (i13 == 2 && this.r1 == this.A4), min);
                    if (i13 == 0 && this.G2 != null && this.q3 != null) {
                        if (this.g5) {
                            i6 = i7;
                            j = -9223372036854775807L;
                        } else {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            j = -9223372036854775807L;
                            if (Math.abs(elapsedRealtime - this.S3) >= 500) {
                                float f2 = this.a3;
                                if (f2 == 0.0f) {
                                    long U = this.G2.U();
                                    i6 = i7;
                                    long S = this.G2.S();
                                    f2 = (U < 0 || U == -9223372036854775807L || S < 0) ? 0.0f : S / U;
                                } else {
                                    i6 = i7;
                                }
                                f = this.Q3 ? tc4.H(this.U).u(this.b5[0], f2) : 1.0f;
                                this.S3 = elapsedRealtime;
                            } else {
                                i6 = i7;
                                f = -1.0f;
                            }
                        }
                        if (f != -1.0f) {
                            this.q3.f(f);
                            this.V8 = f;
                            this.r3.invalidate();
                        }
                        if (this.Q3 && this.E != null && !this.f3 && this.G2 != null && (y57Var2 = this.S4) != null && (F0 = y57Var2.F0()) != null && this.S4.L0() >= 20.0d) {
                            boolean z4 = F0.size >= 2147483648L;
                            if ((vq3.q(this.U).l() & 4) != 0 && min < 0.9f) {
                                long j2 = F0.size;
                                if (j2 * min >= 5242880.0f || (min >= 0.5f && j2 >= 2097152)) {
                                    if (Math.abs(SystemClock.elapsedRealtime() - this.g3) >= (z4 ? 10000 : 3000)) {
                                        if (this.G2.U() == j) {
                                            Toast.makeText(this.E, sc6.M0(2131743242, null), 1).show();
                                        }
                                        this.f3 = true;
                                    }
                                }
                            }
                        }
                        i13++;
                        i7 = i6;
                        f = 1.0f;
                    }
                }
                i6 = i7;
                i13++;
                i7 = i6;
                f = 1.0f;
            }
            return;
        }
        if (i == ep7.g3) {
            ld7 ld7Var = (ld7) objArr[0];
            if (this.y5 == ld7Var.a) {
                this.r2 = ld7Var;
                ArrayList arrayList3 = new ArrayList(ld7Var.b);
                if (this.y5 > 0) {
                    TLRPC.UserFull Y1 = ce7.s1(this.U).Y1(this.y5);
                    TLRPC.User X1 = ce7.s1(this.U).X1(Long.valueOf(this.y5));
                    if (Y1 != null) {
                        TLRPC.Photo photo = Y1.personal_photo;
                        if (photo instanceof TLRPC.TL_photo) {
                            arrayList3.add(0, photo);
                        }
                    }
                    if (X1 != null && X1.self && cec.s(Y1)) {
                        arrayList3.add(Y1.fallback_photo);
                    }
                }
                this.Z6.clear();
                this.b7.clear();
                this.a7.clear();
                this.c7.clear();
                this.e7.clear();
                int i14 = -1;
                for (int i15 = 0; i15 < arrayList3.size(); i15++) {
                    TLRPC.Photo photo2 = (TLRPC.Photo) arrayList3.get(i15);
                    if (photo2 == null || (photo2 instanceof TLRPC.TL_photoEmpty) || (arrayList2 = photo2.sizes) == null) {
                        this.Z6.add(null);
                        this.b7.add(null);
                        this.a7.add(null);
                        this.c7.add(null);
                        this.e7.add(null);
                    } else {
                        TLRPC.PhotoSize x = tc4.x(arrayList2, 640, false, null, false);
                        TLRPC.VideoSize y = photo2.video_sizes.isEmpty() ? null : tc4.y(1000, photo2.video_sizes);
                        if (x != null) {
                            if (i14 == -1 && this.Y4 != null) {
                                int i16 = 0;
                                while (true) {
                                    if (i16 >= photo2.sizes.size()) {
                                        break;
                                    }
                                    TLRPC.FileLocation fileLocation = photo2.sizes.get(i16).location;
                                    if (fileLocation != null) {
                                        int i17 = fileLocation.local_id;
                                        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = this.Y4.f;
                                        if (i17 == tL_fileLocationToBeDeprecated.local_id && fileLocation.volume_id == tL_fileLocationToBeDeprecated.volume_id) {
                                            i14 = this.Z6.size();
                                            break;
                                        }
                                    }
                                    i16++;
                                }
                            }
                            if (i14 == -1 && this.Y4 != null) {
                                int i18 = 0;
                                while (true) {
                                    if (i18 >= photo2.video_sizes.size()) {
                                        break;
                                    }
                                    TLRPC.FileLocation fileLocation2 = photo2.video_sizes.get(i18).location;
                                    if (fileLocation2 != null) {
                                        int i19 = fileLocation2.local_id;
                                        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated2 = this.Y4.f;
                                        if (i19 == tL_fileLocationToBeDeprecated2.local_id && fileLocation2.volume_id == tL_fileLocationToBeDeprecated2.volume_id) {
                                            i14 = this.Z6.size();
                                            break;
                                        }
                                    }
                                    i18++;
                                }
                            }
                            int i20 = photo2.dc_id;
                            if (i20 != 0) {
                                TLRPC.FileLocation fileLocation3 = x.location;
                                fileLocation3.dc_id = i20;
                                fileLocation3.file_reference = photo2.file_reference;
                            }
                            io5 i21 = io5.i(x, photo2);
                            io5 j3 = y != null ? io5.j(y, photo2) : i21;
                            if (i21 != null) {
                                this.Z6.add(i21);
                                this.b7.add(j3 != null ? Long.valueOf(j3.r) : null);
                                this.a7.add(j3);
                                this.c7.add(null);
                                this.e7.add(photo2);
                            }
                        }
                    }
                }
                boolean isEmpty = this.e7.isEmpty();
                r7 r7Var = this.p0;
                if (isEmpty) {
                    r7Var.u(7);
                } else {
                    r7Var.S(7);
                }
                this.M5 = false;
                this.O4 = -1;
                if (i14 != -1) {
                    K1(i14);
                    return;
                }
                long j4 = this.y5;
                int i22 = this.U;
                if (j4 > 0) {
                    user = ce7.s1(i22).X1(Long.valueOf(this.y5));
                    M0 = null;
                } else {
                    M0 = ce7.s1(i22).M0(Long.valueOf(-this.y5));
                    user = null;
                }
                if (user != null) {
                    m = io5.m(this.U, 0, user);
                } else if (M0 == null) {
                    return;
                } else {
                    m = io5.m(this.U, 0, M0);
                }
                if (m != null) {
                    if (!this.Z6.isEmpty() && this.Z6.get(0) != null && ((io5) this.Z6.get(0)).s == m.s) {
                        this.Z6.remove(0);
                        this.e7.remove(0);
                        this.b7.remove(0);
                        this.a7.remove(0);
                        this.c7.remove(0);
                    }
                    this.Z6.add(0, m);
                    this.e7.add(0, new TLRPC.TL_photoEmpty());
                    ArrayList arrayList4 = this.b7;
                    io5 io5Var = this.Z4;
                    arrayList4.add(0, io5Var != null ? Long.valueOf(io5Var.r) : null);
                    this.a7.add(0, this.Z4);
                    this.c7.add(0, null);
                    K1(0);
                    return;
                }
                return;
            }
            return;
        }
        if (i == ep7.W) {
            long longValue = ((Long) objArr[0]).longValue();
            long longValue2 = ((Long) objArr[1]).longValue();
            if (this.C5 == longValue2) {
                if (longValue == this.D5 || longValue == this.H5) {
                    y57 y57Var4 = this.S4;
                    if (y57Var4 == null || ot6.h0(y57Var4.k) == this.B5) {
                        if (longValue == this.D5) {
                            this.I5 = ((Integer) objArr[2]).intValue();
                        } else {
                            this.K5 = ((Integer) objArr[2]).intValue();
                        }
                        if (this.M5 && this.L5) {
                            this.L5 = false;
                            this.N5 = true;
                            ot6.d0(this.U).Q0(this.D5, 20, 0, 0, this.B5, longValue2, 1, this.c, 0, this.E5, null);
                            return;
                        } else {
                            if (this.X6.isEmpty()) {
                                return;
                            }
                            P1(true, true, false, this.P4);
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (i == ep7.V) {
            long longValue3 = ((Long) objArr[0]).longValue();
            int intValue = ((Integer) objArr[3]).intValue();
            long j5 = this.D5;
            if ((longValue3 == j5 || longValue3 == this.H5) && intValue == this.c) {
                this.N5 = false;
                char c2 = longValue3 == j5 ? (char) 0 : (char) 1;
                ArrayList arrayList5 = (ArrayList) objArr[2];
                this.O5[c2 == true ? 1 : 0] = ((Boolean) objArr[5]).booleanValue();
                boolean booleanValue = ((Boolean) objArr[6]).booleanValue();
                if (!this.M5) {
                    int i23 = 0;
                    for (int i24 = 0; i24 < arrayList5.size(); i24++) {
                        y57 y57Var5 = (y57) arrayList5.get(booleanValue ? (arrayList5.size() - 1) - i24 : i24);
                        if (this.Y6[c2 == true ? 1 : 0].indexOfKey(y57Var5.e1()) < 0) {
                            i23++;
                            boolean z5 = this.P5;
                            ArrayList arrayList6 = this.X6;
                            if (!z5) {
                                arrayList6.add(0, y57Var5);
                            } else if (booleanValue) {
                                arrayList6.add(0, y57Var5);
                                int i25 = this.J5 - 1;
                                this.J5 = i25;
                                this.O4++;
                                if (i25 < 0) {
                                    this.J5 = 0;
                                }
                            } else {
                                arrayList6.add(y57Var5);
                            }
                            this.Y6[c2 == true ? 1 : 0].put(y57Var5.e1(), y57Var5);
                        }
                    }
                    if (this.P5) {
                        if (i23 != 0 || booleanValue) {
                            return;
                        }
                        this.I5 = this.X6.size() + this.J5;
                        this.K5 = 0;
                        return;
                    }
                    if (i23 == 0) {
                        this.I5 = this.X6.size();
                        this.K5 = 0;
                        return;
                    } else {
                        int i26 = this.O4;
                        this.O4 = -1;
                        K1(i26 + i23);
                        return;
                    }
                }
                if ((arrayList5.isEmpty() && (c2 != 0 || this.H5 == 0)) || (i4 = this.O4) < 0 || i4 >= this.X6.size()) {
                    this.M5 = false;
                    return;
                }
                y57 y57Var6 = (y57) this.X6.get(this.O4);
                int i27 = -1;
                int i28 = 0;
                for (int i29 = 0; i29 < arrayList5.size(); i29++) {
                    y57 y57Var7 = (y57) arrayList5.get(i29);
                    if (!y57Var7.x3() && this.W6[c2 == true ? 1 : 0].indexOfKey(y57Var7.e1()) < 0) {
                        this.W6[c2 == true ? 1 : 0].put(y57Var7.e1(), y57Var7);
                        boolean z6 = this.P5;
                        ArrayList arrayList7 = this.V6;
                        if (z6) {
                            arrayList7.add(y57Var7);
                            if (y57Var7.e1() == y57Var6.e1()) {
                                i27 = i28;
                            }
                            i28++;
                        } else {
                            i28++;
                            arrayList7.add(0, y57Var7);
                            if (y57Var7.e1() == y57Var6.e1()) {
                                i27 = arrayList5.size() - i28;
                            }
                        }
                    }
                }
                if (i28 == 0 && (c2 != 0 || this.H5 == 0)) {
                    this.I5 = this.X6.size();
                    this.K5 = 0;
                }
                if (i27 != -1) {
                    this.X6.clear();
                    this.X6.addAll(this.V6);
                    for (int i30 = 0; i30 < 2; i30++) {
                        this.Y6[i30] = this.W6[i30].clone();
                        this.W6[i30].clear();
                    }
                    this.V6.clear();
                    this.M5 = false;
                    this.O4 = -1;
                    if (i27 >= this.X6.size()) {
                        i27 = this.X6.size() - 1;
                    }
                    K1(i27);
                    return;
                }
                boolean z7 = this.P5;
                ArrayList arrayList8 = this.V6;
                if (z7) {
                    e1 = arrayList8.isEmpty() ? 0 : ((y57) b00.g(1, this.V6)).e1();
                    if (c2 == 0 && this.O5[c2 == true ? 1 : 0] && this.H5 != 0) {
                        if (!this.V6.isEmpty()) {
                        }
                        i5 = e1;
                        c = 1;
                    }
                    i5 = e1;
                    c = c2;
                } else {
                    e1 = arrayList8.isEmpty() ? 0 : ((y57) this.V6.get(0)).e1();
                    if (c2 == 0 && this.O5[c2 == true ? 1 : 0] && this.H5 != 0) {
                        if (!this.V6.isEmpty()) {
                        }
                        i5 = e1;
                        c = 1;
                    }
                    i5 = e1;
                    c = c2;
                }
                if (this.O5[c]) {
                    return;
                }
                this.N5 = true;
                ot6.d0(this.U).Q0(c == 0 ? this.D5 : this.H5, 40, i5, 0, this.B5, this.C5, 1, this.c, 0, this.E5, null);
                return;
            }
            return;
        }
        if (i == ep7.l4) {
            we8 we8Var = this.R1;
            if (we8Var != null) {
                we8Var.getCurrentView().invalidate();
                we8Var.getNextView().invalidate();
                return;
            }
            return;
        }
        if (i == ep7.c2) {
            y57 y57Var8 = (y57) objArr[0];
            if (this.F8) {
                this.F8 = false;
                this.V7.setVisibility(4);
                t1(this.U4, this.V4, false, false, this.W4.d, false, 0L);
                return;
            } else if (this.E8) {
                w1(false);
                this.E8 = !MediaController.z().k0(this.D8, true, true, false);
                return;
            } else {
                if (y57Var8 == this.D8) {
                    this.H8 = false;
                    this.V7.setVisibility(4);
                    return;
                }
                return;
            }
        }
        if (i == ep7.b2) {
            if (((y57) objArr[0]) == this.D8) {
                String str7 = (String) objArr[1];
                long longValue4 = ((Long) objArr[3]).longValue();
                this.X0[0].f(true, ((Float) objArr[4]).floatValue());
                if (longValue4 != 0) {
                    this.H8 = false;
                    this.X0[0].f(true, 1.0f);
                    this.X0[0].d(3, true, true);
                    t1(null, Uri.fromFile(new File(str7)), false, true, this.W4.d, false, 0L);
                    return;
                }
                return;
            }
            return;
        }
        if (i == ep7.m0) {
            if (this.D5 == ((Long) objArr[0]).longValue()) {
                ArrayList arrayList9 = (ArrayList) objArr[1];
                int i31 = 0;
                boolean z8 = false;
                while (i31 < arrayList9.size()) {
                    y57 y57Var9 = (y57) arrayList9.get(i31);
                    if (y57Var9 != null) {
                        if (this.X6 != null) {
                            i3 = 0;
                            while (i3 < this.X6.size()) {
                                y57Var = (y57) this.X6.get(i3);
                                if (y57Var != null && y57.B0(y57Var.k) == y57.B0(y57Var9.k) && y57Var.e1() == y57Var9.e1()) {
                                    break;
                                } else {
                                    i3++;
                                }
                            }
                        }
                        i3 = -1;
                        y57Var = null;
                        if (y57Var != null) {
                            this.X6.set(i3, y57Var9);
                            if (this.O4 == i3) {
                                z8 = true;
                            }
                        }
                    }
                    i31++;
                    z8 = z8;
                }
                if (z8) {
                    L1(false, true, true, this.O4);
                    return;
                }
                return;
            }
            return;
        }
        if (i == ep7.y1) {
            if (this.D5 == ((Long) objArr[0]).longValue()) {
                A(true, false);
                return;
            }
            return;
        }
        if (i != ep7.v || ((Boolean) objArr[2]).booleanValue()) {
            return;
        }
        long longValue5 = ((Long) objArr[1]).longValue();
        ArrayList arrayList10 = (ArrayList) objArr[0];
        int i32 = 0;
        boolean z9 = false;
        boolean z10 = false;
        while (i32 < i8) {
            if (i32 == 0) {
                arrayList = this.X6;
                sparseArrayArr = this.Y6;
            } else {
                arrayList = this.V6;
                sparseArrayArr = this.W6;
            }
            if (!arrayList.isEmpty()) {
                int i33 = i10;
                while (i33 < i8) {
                    if (sparseArrayArr[i33].size() > 0 && ((y57) sparseArrayArr[i33].valueAt(i10)).k.peer_id.channel_id == longValue5) {
                        int size = arrayList10.size();
                        int i34 = i10;
                        while (i34 < size) {
                            int intValue2 = ((Integer) arrayList10.get(i34)).intValue();
                            boolean z11 = z;
                            y57 y57Var10 = (y57) sparseArrayArr[i33].get(((Integer) arrayList10.get(i34)).intValue());
                            if (y57Var10 != null) {
                                sparseArrayArr[i33].remove(intValue2);
                                arrayList.remove(y57Var10);
                                if (i33 == 0) {
                                    this.I5--;
                                } else {
                                    this.K5--;
                                }
                                if (y57Var10 == this.S4) {
                                    z10 = z11;
                                }
                                z9 = z11;
                            }
                            i34++;
                            z = z11;
                        }
                    }
                    i33++;
                    z = z;
                    i8 = 2;
                    i10 = 0;
                }
            }
            i32++;
            z = z;
            i8 = 2;
            i10 = 0;
        }
        boolean z12 = z;
        if (z9) {
            if (z10 && this == k9) {
                L();
                return;
            }
            if (this.X6.isEmpty()) {
                A(false, z12);
                return;
            }
            int i35 = this.O4;
            this.O4 = -1;
            if (i35 >= this.X6.size()) {
                i35 = this.X6.size() - 1;
            }
            K1(i35);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x07e2  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0a41  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0a68  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0bf6  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0c52  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0c4a  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0c04  */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v19 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v20 */
    /* JADX WARN: Type inference failed for: r13v21 */
    /* JADX WARN: Type inference failed for: r13v22 */
    /* JADX WARN: Type inference failed for: r13v25 */
    /* JADX WARN: Type inference failed for: r13v26 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e() {
        Bitmap[] bitmapArr;
        float f;
        float f2;
        float f3;
        Bitmap n;
        int[] iArr;
        ArrayList arrayList;
        List<TLRPC.InputDocument> list;
        boolean z;
        tp6 tp6Var;
        String str;
        View view;
        ?? r13;
        boolean z2;
        byte b;
        int i;
        ef8 ef8Var;
        boolean z3;
        boolean z4;
        boolean z5;
        Bitmap bitmap;
        Bitmap createBitmap;
        long j;
        boolean z6;
        Bitmap G;
        int q;
        int o;
        Bitmap bitmap2;
        boolean z7;
        Bitmap bitmap3;
        Bitmap bitmap4;
        String str2;
        boolean z8;
        boolean z9;
        String str3;
        boolean z10;
        int i2;
        int i3;
        Canvas canvas;
        Bitmap[] bitmapArr2;
        boolean z11;
        int i4;
        int i5;
        sz5 sz5Var;
        q44 q44Var;
        PointF pointF;
        boolean z12;
        ArrayList arrayList2;
        Canvas canvas2;
        boolean z13;
        CharSequence charSequence;
        PhotoViewer photoViewer = this;
        int i6 = photoViewer.O4;
        if (i6 >= 0) {
            ArrayList arrayList3 = photoViewer.f7;
            if (i6 >= arrayList3.size() || !(arrayList3.get(photoViewer.O4) instanceof kp6)) {
                return;
            }
            Bitmap[] bitmapArr3 = new Bitmap[1];
            kp6 kp6Var = (kp6) arrayList3.get(photoViewer.O4);
            byte b2 = photoViewer.t4;
            byte b3 = 2;
            if (b2 == 1 || (b2 == 0 && photoViewer.d2 == 1)) {
                bitmapArr = bitmapArr3;
                f = 1000.0f;
                f2 = 2.0f;
                f3 = 1.0f;
                k43 k43Var = photoViewer.D1.b;
                RectF rectF = k43Var.O;
                CropAreaView cropAreaView = k43Var.a;
                if (k43Var.M != null) {
                    cropAreaView.d(rectF);
                    int ceil = (int) Math.ceil(k43.n(rectF, k43Var.P));
                    int ceil2 = (int) Math.ceil(r4 / cropAreaView.getAspectRatio());
                    float cropWidth = ceil / cropAreaView.getCropWidth();
                    if (kp6Var.j != null) {
                        Bitmap createBitmap2 = Bitmap.createBitmap(ceil, ceil2, Bitmap.Config.ARGB_8888);
                        Canvas canvas3 = new Canvas(createBitmap2);
                        String g = k43.g(kp6Var.j);
                        if (kp6Var.k != null) {
                            new File(kp6Var.k).delete();
                            kp6Var.k = null;
                        }
                        kp6Var.k = g;
                        ArrayList arrayList4 = kp6Var.p;
                        if (arrayList4 == null || arrayList4.isEmpty()) {
                            kp6Var.q = null;
                        } else {
                            kp6Var.q = new ArrayList(kp6Var.p.size());
                            int size = kp6Var.p.size();
                            for (int i7 = 0; i7 < size; i7++) {
                                kp6Var.q.add(((dhc) kp6Var.p.get(i7)).a());
                            }
                        }
                        k43Var.getContext();
                        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.PNG;
                        Matrix matrix = k43Var.M.k;
                        int currentWidth = k43Var.getCurrentWidth();
                        int currentHeight = k43Var.getCurrentHeight();
                        i43 i43Var = k43Var.M;
                        k43.b(g, canvas3, createBitmap2, matrix, currentWidth, currentHeight, i43Var.e, i43Var.i, (int) i43Var.h, cropWidth, kp6Var.q);
                    }
                    jp6 jp6Var = kp6Var.A;
                    if (jp6Var == null) {
                        jp6Var = new jp6();
                        kp6Var.A = jp6Var;
                    }
                    k43Var.a(jp6Var);
                }
                if (kp6Var.A == null && photoViewer.t4 != 1) {
                    return;
                }
                if (photoViewer.s1) {
                    if (!TextUtils.isEmpty(kp6Var.i)) {
                        n = ho5.G(kp6Var.i, null, T(kp6Var), T(kp6Var), true);
                    } else if (kp6Var.d() && !TextUtils.isEmpty(kp6Var.a())) {
                        n = ho5.G(kp6Var.a(), null, T(kp6Var), T(kp6Var), true);
                    } else if (photoViewer.d2 == 1) {
                        int[] iArr2 = new int[1];
                        iArr = iArr2;
                        n = eaa.r(kp6Var.a(), photoViewer.A8 / 1000, iArr2, true);
                    } else {
                        n = eaa.r(kp6Var.a(), (long) (photoViewer.X7.getLeftProgress() * photoViewer.G2.U() * 1000.0f), null, false);
                        z = false;
                        arrayList = null;
                        list = null;
                        iArr = null;
                        tp6Var = null;
                    }
                    arrayList = null;
                    list = null;
                    iArr = null;
                    tp6Var = null;
                    z = false;
                } else {
                    n = photoViewer.B4.n();
                    ImageReceiver imageReceiver = photoViewer.B4;
                    iArr = new int[]{imageReceiver.V, imageReceiver.W};
                }
                arrayList = null;
                list = null;
                tp6Var = null;
                z = false;
            } else if (b2 == 2) {
                Bitmap bitmap5 = photoViewer.J1.getBitmap();
                a6b a6bVar = photoViewer.o5;
                f = 1000.0f;
                int i8 = photoViewer.B4.V;
                n = a6bVar.f(bitmap5);
                tp6Var = photoViewer.J1.getSavedFilterState();
                bitmapArr = bitmapArr3;
                z = false;
                arrayList = null;
                list = null;
                iArr = null;
                f2 = 2.0f;
                f3 = 1.0f;
            } else {
                f = 1000.0f;
                if (b2 == 3) {
                    int i10 = photoViewer.d2;
                    ArrayList arrayList5 = (i10 == 0 || i10 == 1 || i10 == 11 || i10 == 2) ? new ArrayList() : null;
                    boolean a = photoViewer.M1.p0.a();
                    f2 = 2.0f;
                    he8 he8Var = photoViewer.M1;
                    f3 = 1.0f;
                    int i11 = he8Var.z1;
                    sz5 sz5Var2 = he8Var.J0;
                    Bitmap c = he8Var.G0.c(false, false);
                    he8Var.Z0 = BigInteger.ONE;
                    if (c != null) {
                        int i12 = 0;
                        for (int i13 = 0; i13 < sz5Var2.getChildCount(); i13++) {
                            if (sz5Var2.getChildAt(i13) instanceof q44) {
                                i12++;
                            }
                        }
                        if (i12 > 0) {
                            int childCount = sz5Var2.getChildCount();
                            int i14 = 0;
                            Canvas canvas4 = null;
                            while (i14 < childCount) {
                                byte b4 = b3;
                                View childAt = sz5Var2.getChildAt(i14);
                                if (childAt instanceof q44) {
                                    q44 q44Var2 = (q44) childAt;
                                    PointF position = q44Var2.getPosition();
                                    if (!(q44Var2 instanceof mc1)) {
                                        if (arrayList5 != null) {
                                            dhc dhcVar = new dhc();
                                            canvas = canvas4;
                                            bitmapArr2 = bitmapArr3;
                                            if (q44Var2 instanceof hob) {
                                                dhcVar.a = (byte) 1;
                                                hob hobVar = (hob) q44Var2;
                                                CharSequence text = hobVar.getText();
                                                if (text instanceof Spanned) {
                                                    Spanned spanned = (Spanned) text;
                                                    charSequence = text;
                                                    z11 = a;
                                                    i4 = childCount;
                                                    gm[] gmVarArr = (gm[]) spanned.getSpans(0, charSequence.length(), gm.class);
                                                    if (gmVarArr != null) {
                                                        int i15 = 0;
                                                        while (i15 < gmVarArr.length) {
                                                            gm gmVar = gmVarArr[i15];
                                                            gm[] gmVarArr2 = gmVarArr;
                                                            TLRPC.Document document = gmVar.document;
                                                            int i16 = i14;
                                                            sz5 sz5Var3 = sz5Var2;
                                                            if (document == null) {
                                                                document = vl.e(i11, gmVar.getDocumentId());
                                                            }
                                                            if (document != null) {
                                                                vl.g(i11).e(document);
                                                            }
                                                            chc chcVar = new chc();
                                                            PointF pointF2 = position;
                                                            int i17 = i15;
                                                            chcVar.document_id = gmVar.getDocumentId();
                                                            chcVar.document = document;
                                                            chcVar.offset = spanned.getSpanStart(gmVar);
                                                            chcVar.length = spanned.getSpanEnd(gmVar) - chcVar.offset;
                                                            tc4.H(i11);
                                                            chcVar.a = tc4.K(document, null, true, true).getAbsolutePath();
                                                            boolean K2 = y57.K2(chcVar.document, true);
                                                            if (K2 || y57.N4(chcVar.document)) {
                                                                chcVar.c = (byte) (chcVar.c | (K2 ? (byte) 1 : (byte) 4));
                                                            }
                                                            dhcVar.k.add(chcVar);
                                                            if (document != null) {
                                                                BigInteger valueOf = BigInteger.valueOf(5000L);
                                                                he8Var.Z0 = he8Var.Z0.multiply(valueOf).divide(he8Var.Z0.gcd(valueOf));
                                                            }
                                                            i15 = i17 + 1;
                                                            position = pointF2;
                                                            gmVarArr = gmVarArr2;
                                                            sz5Var2 = sz5Var3;
                                                            i14 = i16;
                                                        }
                                                    }
                                                    i5 = i14;
                                                    sz5Var = sz5Var2;
                                                    pointF = position;
                                                    dhcVar.k.isEmpty();
                                                } else {
                                                    charSequence = text;
                                                    z11 = a;
                                                    i4 = childCount;
                                                    i5 = i14;
                                                    sz5Var = sz5Var2;
                                                    pointF = position;
                                                }
                                                dhcVar.j = charSequence.toString();
                                                dhcVar.b = (byte) hobVar.getType();
                                                dhcVar.l = hobVar.getSwatch().a;
                                                dhcVar.m = hobVar.getTextSize();
                                                dhcVar.n = hobVar.getTypeface();
                                                dhcVar.p = hobVar.getAlign();
                                            } else {
                                                z11 = a;
                                                i4 = childCount;
                                                i5 = i14;
                                                sz5Var = sz5Var2;
                                                pointF = position;
                                                if (q44Var2 instanceof l6b) {
                                                    dhcVar.a = (byte) 0;
                                                    l6b l6bVar = (l6b) q44Var2;
                                                    cpa baseSize = l6bVar.getBaseSize();
                                                    dhcVar.f = baseSize.a;
                                                    dhcVar.g = baseSize.b;
                                                    dhcVar.B = l6bVar.getSticker();
                                                    dhcVar.C = l6bVar.getParentObject();
                                                    TLRPC.Document sticker = l6bVar.getSticker();
                                                    tc4.H(pdc.t0);
                                                    dhcVar.j = tc4.K(sticker, null, true, true).getAbsolutePath();
                                                    if (y57.K2(sticker, true) || y57.N4(sticker)) {
                                                        boolean K22 = y57.K2(sticker, true);
                                                        dhcVar.b = (byte) (dhcVar.b | (K22 ? (byte) 1 : (byte) 4));
                                                        long duration = K22 ? l6bVar.getDuration() : 5000L;
                                                        if (duration != 0) {
                                                            BigInteger valueOf2 = BigInteger.valueOf(duration);
                                                            he8Var.Z0 = he8Var.Z0.multiply(valueOf2).divide(he8Var.Z0.gcd(valueOf2));
                                                        }
                                                    }
                                                    if (l6bVar.v0) {
                                                        dhcVar.b = (byte) (dhcVar.b | 2);
                                                    }
                                                } else if (q44Var2 instanceof vb8) {
                                                    vb8 vb8Var = (vb8) q44Var2;
                                                    dhcVar.a = b4;
                                                    cpa baseSize2 = vb8Var.getBaseSize();
                                                    dhcVar.f = baseSize2.a;
                                                    dhcVar.g = baseSize2.b;
                                                    dhcVar.j = vb8Var.q(i11);
                                                    if (vb8Var.v0) {
                                                        dhcVar.b = (byte) (dhcVar.b | b4);
                                                    }
                                                    z13 = false;
                                                    arrayList5.add(dhcVar);
                                                    float scaleX = childAt.getScaleX();
                                                    float scaleY = childAt.getScaleY();
                                                    float x = childAt.getX();
                                                    float y = childAt.getY();
                                                    dhcVar.q = childAt.getWidth();
                                                    dhcVar.r = childAt.getHeight();
                                                    z12 = z13;
                                                    dhcVar.f = (childAt.getWidth() * scaleX) / sz5Var.getMeasuredWidth();
                                                    dhcVar.g = (childAt.getHeight() * scaleY) / sz5Var.getMeasuredHeight();
                                                    dhcVar.c = ((((1.0f - scaleX) * childAt.getWidth()) / 2.0f) + x) / sz5Var.getMeasuredWidth();
                                                    dhcVar.d = ((((1.0f - scaleY) * childAt.getHeight()) / 2.0f) + y) / sz5Var.getMeasuredHeight();
                                                    q44Var = q44Var2;
                                                    dhcVar.e = (float) ((-childAt.getRotation()) * 0.017453292519943295d);
                                                    dhcVar.y = ((childAt.getWidth() / 2.0f) + x) / sz5Var.getMeasuredWidth();
                                                    dhcVar.z = ((childAt.getHeight() / 2.0f) + y) / sz5Var.getMeasuredHeight();
                                                    dhcVar.w = dhcVar.q / sz5Var.getMeasuredWidth();
                                                    dhcVar.x = dhcVar.r / sz5Var.getMeasuredHeight();
                                                    dhcVar.v = scaleX;
                                                    if (bitmapArr2[0] == null) {
                                                        bitmapArr2[0] = Bitmap.createBitmap(c.getWidth(), c.getHeight(), c.getConfig());
                                                        Canvas canvas5 = new Canvas(bitmapArr2[0]);
                                                        canvas5.drawBitmap(c, 0.0f, 0.0f, (Paint) null);
                                                        canvas = canvas5;
                                                    }
                                                } else {
                                                    canvas4 = canvas;
                                                    i14 = i5 + 1;
                                                    arrayList5 = arrayList5;
                                                    bitmapArr3 = bitmapArr2;
                                                    a = z11;
                                                    childCount = i4;
                                                    sz5Var2 = sz5Var;
                                                    b3 = 2;
                                                }
                                            }
                                            z13 = true;
                                            arrayList5.add(dhcVar);
                                            float scaleX2 = childAt.getScaleX();
                                            float scaleY2 = childAt.getScaleY();
                                            float x2 = childAt.getX();
                                            float y2 = childAt.getY();
                                            dhcVar.q = childAt.getWidth();
                                            dhcVar.r = childAt.getHeight();
                                            z12 = z13;
                                            dhcVar.f = (childAt.getWidth() * scaleX2) / sz5Var.getMeasuredWidth();
                                            dhcVar.g = (childAt.getHeight() * scaleY2) / sz5Var.getMeasuredHeight();
                                            dhcVar.c = ((((1.0f - scaleX2) * childAt.getWidth()) / 2.0f) + x2) / sz5Var.getMeasuredWidth();
                                            dhcVar.d = ((((1.0f - scaleY2) * childAt.getHeight()) / 2.0f) + y2) / sz5Var.getMeasuredHeight();
                                            q44Var = q44Var2;
                                            dhcVar.e = (float) ((-childAt.getRotation()) * 0.017453292519943295d);
                                            dhcVar.y = ((childAt.getWidth() / 2.0f) + x2) / sz5Var.getMeasuredWidth();
                                            dhcVar.z = ((childAt.getHeight() / 2.0f) + y2) / sz5Var.getMeasuredHeight();
                                            dhcVar.w = dhcVar.q / sz5Var.getMeasuredWidth();
                                            dhcVar.x = dhcVar.r / sz5Var.getMeasuredHeight();
                                            dhcVar.v = scaleX2;
                                            if (bitmapArr2[0] == null) {
                                            }
                                        } else {
                                            canvas = canvas4;
                                            bitmapArr2 = bitmapArr3;
                                            z11 = a;
                                            i4 = childCount;
                                            i5 = i14;
                                            sz5Var = sz5Var2;
                                            q44Var = q44Var2;
                                            pointF = position;
                                            z12 = false;
                                        }
                                        Canvas canvas6 = new Canvas(c);
                                        int i18 = 0;
                                        while (i18 < 2) {
                                            Canvas canvas7 = i18 == 0 ? canvas6 : canvas;
                                            if (canvas7 == null || (i18 == 0 && z12)) {
                                                arrayList2 = arrayList5;
                                                canvas2 = canvas6;
                                            } else {
                                                canvas7.save();
                                                canvas7.translate(pointF.x, pointF.y);
                                                canvas7.scale(childAt.getScaleX(), childAt.getScaleY());
                                                canvas7.rotate(childAt.getRotation());
                                                canvas7.translate((-q44Var.getWidth()) / 2.0f, (-q44Var.getHeight()) / 2.0f);
                                                if (!(childAt instanceof hob) || childAt.getHeight() <= 0 || childAt.getWidth() <= 0) {
                                                    arrayList2 = arrayList5;
                                                    canvas2 = canvas6;
                                                    childAt.draw(canvas7);
                                                } else {
                                                    int width = childAt.getWidth();
                                                    int height = childAt.getHeight();
                                                    Bitmap.Config config = Bitmap.Config.ARGB_8888;
                                                    Bitmap a2 = nc1.a(width, height);
                                                    Canvas canvas8 = new Canvas(a2);
                                                    childAt.draw(canvas8);
                                                    arrayList2 = arrayList5;
                                                    canvas2 = canvas6;
                                                    canvas7.drawBitmap(a2, (Rect) null, new Rect(0, 0, a2.getWidth(), a2.getHeight()), (Paint) null);
                                                    try {
                                                        canvas8.setBitmap(null);
                                                    } catch (Exception e) {
                                                        yc4.g(e, true);
                                                    }
                                                    a2.recycle();
                                                }
                                                canvas7.restore();
                                            }
                                            i18++;
                                            arrayList5 = arrayList2;
                                            canvas6 = canvas2;
                                        }
                                        canvas4 = canvas;
                                        i14 = i5 + 1;
                                        arrayList5 = arrayList5;
                                        bitmapArr3 = bitmapArr2;
                                        a = z11;
                                        childCount = i4;
                                        sz5Var2 = sz5Var;
                                        b3 = 2;
                                    } else if (arrayList5 != null) {
                                        ((mc1) q44Var2).y(sz5Var2.getMeasuredWidth(), sz5Var2.getMeasuredHeight(), arrayList5);
                                    }
                                }
                                canvas = canvas4;
                                bitmapArr2 = bitmapArr3;
                                z11 = a;
                                i4 = childCount;
                                i5 = i14;
                                sz5Var = sz5Var2;
                                canvas4 = canvas;
                                i14 = i5 + 1;
                                arrayList5 = arrayList5;
                                bitmapArr3 = bitmapArr2;
                                a = z11;
                                childCount = i4;
                                sz5Var2 = sz5Var;
                                b3 = 2;
                            }
                        }
                    }
                    bitmapArr = bitmapArr3;
                    z = a;
                    List<TLRPC.InputDocument> masks = photoViewer.M1.getMasks();
                    photoViewer.M1.J0.removeAllViews();
                    list = masks;
                    n = c;
                    arrayList = arrayList5;
                    iArr = null;
                    tp6Var = null;
                } else {
                    bitmapArr = bitmapArr3;
                    f2 = 2.0f;
                    f3 = 1.0f;
                    if (b2 == 4) {
                        Bitmap bitmap6 = photoViewer.O1.getBitmap();
                        photoViewer.B4.f0(bitmap6);
                        photoViewer.f(bitmap6);
                        photoViewer.u5.m(false, true);
                        photoViewer.v5.m(false, true);
                        a6b a6bVar2 = photoViewer.o5;
                        if (a6bVar2 != null) {
                            int i19 = photoViewer.B4.V - a6bVar2.K;
                            if (i19 == 0) {
                                x5b x5bVar = a6bVar2.F;
                                if (x5bVar != null) {
                                    x5bVar.e = a6bVar2.e(0, 0, bitmap6, true);
                                    x5b x5bVar2 = a6bVar2.F;
                                    x5bVar2.g = x5bVar2.g();
                                    a6b.d(a6bVar2.F, a6bVar2.U, a6bVar2.V);
                                    return;
                                }
                                return;
                            }
                            int width2 = bitmap6.getWidth();
                            int height2 = bitmap6.getHeight();
                            if ((i19 / 90) % 2 != 0) {
                                i3 = width2;
                                i2 = height2;
                            } else {
                                i2 = width2;
                                i3 = height2;
                            }
                            Bitmap createBitmap3 = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
                            Canvas canvas9 = new Canvas(createBitmap3);
                            canvas9.translate((-width2) / 2.0f, (-height2) / 2.0f);
                            canvas9.rotate(i19);
                            canvas9.translate(i2 / 2.0f, i3 / 2.0f);
                            canvas9.drawBitmap(bitmap6, 0.0f, 0.0f, new Paint(3));
                            a6b a6bVar3 = photoViewer.o5;
                            x5b x5bVar3 = a6bVar3.F;
                            if (x5bVar3 != null) {
                                x5bVar3.e = a6bVar3.e(0, 0, createBitmap3, true);
                                x5b x5bVar4 = a6bVar3.F;
                                x5bVar4.g = x5bVar4.g();
                                a6b.d(a6bVar3.F, a6bVar3.U, a6bVar3.V);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    n = null;
                    arrayList = null;
                    list = null;
                    iArr = null;
                    tp6Var = null;
                    z = false;
                }
            }
            if (n != null) {
                if (kp6Var.c != null) {
                    new File(kp6Var.c).delete();
                    str = null;
                    kp6Var.c = null;
                } else {
                    str = null;
                }
                if (kp6Var.h != null) {
                    new File(kp6Var.h).delete();
                    kp6Var.h = str;
                }
                byte b5 = photoViewer.t4;
                xe8 xe8Var = photoViewer.W4;
                if (b5 == 1 || (b5 == 0 && photoViewer.d2 == 1)) {
                    view = null;
                    r13 = 0;
                    r13 = 0;
                    r13 = 0;
                    r13 = 0;
                    jp6 jp6Var2 = kp6Var.A;
                    xe8Var.c = jp6Var2;
                    xe8Var.b = kp6Var.k;
                    xe8Var.f = kp6Var.q;
                    if (jp6Var2 != null) {
                        Bitmap D = D(n, jp6Var2, iArr, true);
                        if (kp6Var.j != null) {
                            Bitmap decodeFile = BitmapFactory.decodeFile(kp6Var.l);
                            Bitmap D2 = D(decodeFile, kp6Var.A, null, false);
                            if (!photoViewer.s1 || kp6Var.d()) {
                                if (photoViewer.B0()) {
                                    TLRPC.PhotoSize V = ho5.V(D, photoViewer.d0(), gl.Z0(false), gl.Z0(false), 87);
                                    tc4.H(photoViewer.U);
                                    String file = tc4.L(V, true).toString();
                                    photoViewer.f5 = file;
                                    kp6Var.h = file;
                                } else {
                                    String x0 = x0();
                                    kp6Var.h = x0;
                                    photoViewer.X0(x0, null, D2, D, gl.Z0(false), true);
                                }
                            }
                            String x02 = x0();
                            kp6Var.c = x02;
                            photoViewer = this;
                            photoViewer.X0(x02, null, D2, D, 512.0f, true);
                            if (D2 != null) {
                                D2.recycle();
                            }
                            if (decodeFile != null) {
                                decodeFile.recycle();
                            }
                        } else {
                            if (!photoViewer.s1 || kp6Var.d()) {
                                TLRPC.PhotoSize V2 = ho5.V(D, photoViewer.d0(), gl.Z0(false), gl.Z0(false), 87);
                                tc4.H(photoViewer.U);
                                String file2 = tc4.L(V2, true).toString();
                                photoViewer.f5 = file2;
                                kp6Var.h = file2;
                            }
                            TLRPC.PhotoSize T = ho5.T(D, 512.0f, 512.0f, 70, 101, 101);
                            tc4.H(photoViewer.U);
                            kp6Var.c = tc4.L(T, true).toString();
                        }
                        if (photoViewer.t4 == 0 && photoViewer.s1) {
                            n.recycle();
                            n = D;
                        }
                    }
                } else if (b5 == 2) {
                    if (kp6Var.i != null) {
                        new File(kp6Var.i).delete();
                    }
                    TLRPC.PhotoSize V3 = ho5.V(n, photoViewer.d0(), gl.Z0(true), gl.Z0(true), 87);
                    tc4.H(photoViewer.U);
                    kp6Var.i = tc4.K(V3, null, true, true).toString();
                    jp6 jp6Var3 = kp6Var.A;
                    Bitmap D3 = jp6Var3 != null ? D(n, jp6Var3, null, true) : n;
                    String str4 = kp6Var.j;
                    if (str4 == null) {
                        if (!photoViewer.s1 || kp6Var.d()) {
                            TLRPC.PhotoSize V4 = ho5.V(D3, photoViewer.d0(), gl.Z0(false), gl.Z0(false), 87);
                            tc4.H(photoViewer.U);
                            str3 = null;
                            z10 = true;
                            String file3 = tc4.K(V4, null, true, true).toString();
                            photoViewer.f5 = file3;
                            kp6Var.h = file3;
                        } else {
                            str3 = null;
                            z10 = true;
                        }
                        TLRPC.PhotoSize V5 = ho5.V(D3, photoViewer.d0(), 512.0f, 512.0f, 83);
                        tc4.H(photoViewer.U);
                        kp6Var.c = tc4.K(V5, str3, z10, z10).toString();
                        view = null;
                        z9 = false;
                        bitmap3 = D3;
                    } else {
                        String str5 = kp6Var.l;
                        Bitmap bitmap7 = str4.equals(str5) ? photoViewer.x4.getBitmap() : null;
                        jp6 jp6Var4 = kp6Var.A;
                        if (jp6Var4 != null) {
                            if (bitmap7 == null) {
                                Bitmap decodeFile2 = BitmapFactory.decodeFile(kp6Var.l);
                                view = null;
                                Bitmap D4 = D(decodeFile2, kp6Var.A, null, false);
                                decodeFile2.recycle();
                                bitmap7 = D4;
                            } else {
                                view = null;
                                bitmap7 = D(bitmap7, jp6Var4, null, false);
                            }
                            z7 = true;
                        } else {
                            view = null;
                            z7 = false;
                        }
                        if (!photoViewer.s1 || kp6Var.d()) {
                            if (photoViewer.B0()) {
                                TLRPC.PhotoSize V6 = ho5.V(D3, photoViewer.d0(), gl.Z0(false), gl.Z0(false), 87);
                                tc4.H(photoViewer.U);
                                String file4 = tc4.L(V6, true).toString();
                                photoViewer.f5 = file4;
                                kp6Var.h = file4;
                            } else {
                                bitmap3 = D3;
                                String x03 = x0();
                                kp6Var.h = x03;
                                bitmap4 = bitmap7;
                                str2 = str5;
                                z8 = false;
                                photoViewer.X0(x03, str2, bitmap4, bitmap3, gl.Z0(false), true);
                                String x04 = x0();
                                kp6Var.c = x04;
                                photoViewer = this;
                                photoViewer.X0(x04, str2, bitmap4, bitmap3, 512.0f, true);
                                z9 = z8;
                                if (z7) {
                                    bitmap4.recycle();
                                    z9 = z8;
                                }
                            }
                        }
                        bitmap4 = bitmap7;
                        str2 = str5;
                        z8 = false;
                        bitmap3 = D3;
                        String x042 = x0();
                        kp6Var.c = x042;
                        photoViewer = this;
                        photoViewer.X0(x042, str2, bitmap4, bitmap3, 512.0f, true);
                        z9 = z8;
                        if (z7) {
                        }
                    }
                    r13 = z9;
                    if (kp6Var.A != null) {
                        bitmap3.recycle();
                        r13 = z9;
                    }
                } else {
                    view = null;
                    r13 = 0;
                    r13 = 0;
                    r13 = 0;
                    r13 = 0;
                    r13 = 0;
                    r13 = 0;
                    r13 = 0;
                    r13 = 0;
                    if (b5 == 3) {
                        if (kp6Var.j != null) {
                            new File(kp6Var.j).delete();
                            if (!kp6Var.j.equals(kp6Var.l)) {
                                new File(kp6Var.l).delete();
                            }
                        }
                        Bitmap.CompressFormat compressFormat2 = Bitmap.CompressFormat.PNG;
                        TLRPC.PhotoSize V7 = ho5.V(n, compressFormat2, gl.Z0(false), gl.Z0(false), 87);
                        kp6Var.r = list != null ? new ArrayList(list) : null;
                        tc4.H(photoViewer.U);
                        String file5 = tc4.L(V7, true).toString();
                        xe8Var.a = file5;
                        kp6Var.j = file5;
                        nz7 nz7Var = photoViewer.x4;
                        ArrayList arrayList6 = (arrayList == null || arrayList.isEmpty()) ? null : arrayList;
                        xe8Var.e = arrayList6;
                        kp6Var.p = arrayList6;
                        nz7Var.b(arrayList6, photoViewer.s1, true, photoViewer.d2 != 11);
                        long lcm = photoViewer.M1.getLcm();
                        xe8Var.g = lcm;
                        kp6Var.t = lcm;
                        if (kp6Var.p == null || (bitmap2 = bitmapArr[0]) == null) {
                            kp6Var.l = kp6Var.j;
                        } else {
                            TLRPC.PhotoSize V8 = ho5.V(bitmap2, compressFormat2, gl.Z0(false), gl.Z0(false), 87);
                            tc4.H(photoViewer.U);
                            kp6Var.l = tc4.L(V8, true).toString();
                        }
                        photoViewer.x4.setBitmap(n);
                        jp6 jp6Var5 = kp6Var.A;
                        if (jp6Var5 != null && jp6Var5.C) {
                            String g2 = k43.g(xe8Var.a);
                            if (xe8Var.b != null) {
                                new File(xe8Var.b).delete();
                                xe8Var.b = null;
                            }
                            xe8Var.b = g2;
                            ArrayList arrayList7 = xe8Var.e;
                            if (arrayList7 == null || arrayList7.isEmpty()) {
                                xe8Var.f = null;
                            } else {
                                xe8Var.f = new ArrayList(xe8Var.e.size());
                                int size2 = xe8Var.e.size();
                                for (int i20 = 0; i20 < size2; i20++) {
                                    xe8Var.f.add(((dhc) xe8Var.e.get(i20)).a());
                                }
                            }
                            jp6 jp6Var6 = kp6Var.A;
                            Bitmap createBitmap4 = Bitmap.createBitmap(jp6Var6.s, jp6Var6.t, Bitmap.Config.ARGB_8888);
                            Canvas canvas10 = new Canvas(createBitmap4);
                            if (photoViewer.s1) {
                                bhc bhcVar = (bhc) photoViewer.C2;
                                q = bhcVar.getVideoWidth();
                                o = bhcVar.getVideoHeight();
                            } else {
                                q = photoViewer.B4.q();
                                o = photoViewer.B4.o();
                            }
                            int i21 = o;
                            int i22 = q;
                            Bitmap.CompressFormat compressFormat3 = Bitmap.CompressFormat.PNG;
                            jp6 jp6Var7 = kp6Var.A;
                            k43.b(g2, canvas10, createBitmap4, jp6Var7.r, i22, i21, jp6Var7.m, jp6Var7.d, jp6Var7.k, jp6Var7.o, xe8Var.f);
                            createBitmap4.recycle();
                            kp6Var.k = xe8Var.b;
                            kp6Var.q = xe8Var.f;
                        }
                        Bitmap bitmap8 = bitmapArr[0];
                        if (bitmap8 == null) {
                            bitmap8 = n;
                        }
                        jp6 jp6Var8 = kp6Var.A;
                        if (jp6Var8 == null || !jp6Var8.C) {
                            z4 = false;
                        } else {
                            bitmap8 = D(bitmap8, jp6Var8, null, false);
                            z4 = true;
                        }
                        Bitmap bitmap9 = bitmap8;
                        if (photoViewer.s1) {
                            String str6 = kp6Var.i;
                            if (str6 != null) {
                                z6 = true;
                                G = ho5.G(str6, null, T(kp6Var), T(kp6Var), true);
                            } else if (!kp6Var.d() || TextUtils.isEmpty(kp6Var.a())) {
                                G = eaa.r(kp6Var.a(), (long) (photoViewer.X7.getLeftProgress() * photoViewer.G2.U() * f), null, false);
                                z6 = true;
                            } else {
                                z6 = true;
                                G = ho5.G(kp6Var.a(), null, T(kp6Var), T(kp6Var), true);
                            }
                            jp6 jp6Var9 = kp6Var.A;
                            createBitmap = jp6Var9 != null ? D(G, jp6Var9, null, z6) : G;
                            if (kp6Var.A != null) {
                                G.recycle();
                            }
                        } else {
                            ImageReceiver imageReceiver2 = photoViewer.B4;
                            int[] iArr3 = {imageReceiver2.V, imageReceiver2.W};
                            if (kp6Var.A != null) {
                                bitmap = D(imageReceiver2.n(), kp6Var.A, iArr3, true);
                                z5 = true;
                            } else {
                                Bitmap n2 = imageReceiver2.n();
                                if (iArr3[0] != 0) {
                                    Matrix matrix2 = new Matrix();
                                    matrix2.postRotate(iArr3[0]);
                                    int i23 = iArr3[1];
                                    float f4 = f3;
                                    if (i23 == 1) {
                                        matrix2.postScale(-1.0f, f4);
                                    } else if (i23 == 2) {
                                        matrix2.postScale(f4, -1.0f);
                                    }
                                    createBitmap = Bitmap.createBitmap(n2, 0, 0, n2.getWidth(), n2.getHeight(), matrix2, true);
                                } else {
                                    z5 = false;
                                    bitmap = n2;
                                }
                            }
                            if (photoViewer.s1 || kp6Var.d()) {
                                if (photoViewer.B0()) {
                                    String x05 = x0();
                                    kp6Var.h = x05;
                                    photoViewer.X0(x05, null, bitmap, bitmap9, gl.Z0(false), false);
                                } else {
                                    TLRPC.PhotoSize V9 = ho5.V(bitmap, photoViewer.d0(), gl.Z0(false), gl.Z0(false), 87);
                                    tc4.H(photoViewer.U);
                                    String file6 = tc4.L(V9, true).toString();
                                    photoViewer.f5 = file6;
                                    kp6Var.h = file6;
                                }
                            }
                            String x06 = x0();
                            kp6Var.c = x06;
                            photoViewer = this;
                            photoViewer.X0(x06, null, bitmap, bitmap9, 512.0f, false);
                            if (z4 && bitmap9 != null) {
                                bitmap9.recycle();
                            }
                            if (z5 && bitmap != null) {
                                bitmap.recycle();
                            }
                            if (photoViewer.d2 == 1 && photoViewer.G2 != null && photoViewer.s1 && photoViewer.a0(false) == 1 && photoViewer.X7.getLeftProgress() <= 0.0f && photoViewer.X7.getRightProgress() >= 1.0f) {
                                j = kp6Var.t;
                                long U = photoViewer.G2.U();
                                while (j < 3000 && j < U) {
                                    j += kp6Var.t;
                                }
                                photoViewer.X7.setRightProgress(Math.min(1.0f, j / U));
                            }
                        }
                        bitmap = createBitmap;
                        z5 = true;
                        if (photoViewer.s1) {
                        }
                        if (photoViewer.B0()) {
                        }
                        String x062 = x0();
                        kp6Var.c = x062;
                        photoViewer = this;
                        photoViewer.X0(x062, null, bitmap, bitmap9, 512.0f, false);
                        if (z4) {
                            bitmap9.recycle();
                        }
                        if (z5) {
                            bitmap.recycle();
                        }
                        if (photoViewer.d2 == 1) {
                            j = kp6Var.t;
                            long U2 = photoViewer.G2.U();
                            while (j < 3000) {
                                j += kp6Var.t;
                            }
                            photoViewer.X7.setRightProgress(Math.min(1.0f, j / U2));
                        }
                    }
                }
                kha.x();
                if (tp6Var != null) {
                    xe8Var.d = tp6Var;
                    kp6Var.o = tp6Var;
                    if (photoViewer.s1 && photoViewer.I4 && photoViewer.U0()) {
                        TextureView textureView = photoViewer.C2;
                        if (textureView instanceof bhc) {
                            z2 = true;
                            ((bhc) textureView).setDelegate(new jc8(tp6Var, true ? 1 : 0));
                            b = photoViewer.t4;
                            if (b != z2) {
                                kp6Var.w = z2;
                                nrb.s(photoViewer.a1, pqb.qg, photoViewer.w2, PorterDuff.Mode.MULTIPLY);
                            } else if (b == 2) {
                                kp6Var.u = z2;
                                nrb.s(photoViewer.d1, pqb.qg, photoViewer.w2, PorterDuff.Mode.MULTIPLY);
                            } else if (b == 3) {
                                if (z) {
                                    kp6Var.v = z2;
                                    nrb.s(photoViewer.Z0, pqb.qg, photoViewer.w2, PorterDuff.Mode.MULTIPLY);
                                } else if (photoViewer.d2 == 11) {
                                    kp6Var.v = z2;
                                }
                            }
                            i = photoViewer.d2;
                            if ((i != 0 || i == 4) && (ef8Var = photoViewer.d) != null) {
                                ef8Var.X(photoViewer.O4);
                                if (!photoViewer.d.w(photoViewer.O4)) {
                                    photoViewer.V1();
                                }
                            }
                            boolean z14 = true;
                            if (photoViewer.t4 == 1) {
                                photoViewer.Z5 = Math.max(photoViewer.D1.getRectSizeX() / photoViewer.h0(photoViewer.t4), photoViewer.D1.getRectSizeY() / photoViewer.f0());
                                photoViewer.W5 = ((photoViewer.D1.getRectSizeX() / f2) + photoViewer.D1.getRectX()) - (photoViewer.h0(photoViewer.t4) / 2);
                                photoViewer.X5 = ((photoViewer.D1.getRectSizeY() / f2) + photoViewer.D1.getRectY()) - (photoViewer.f0() / 2);
                                z14 = true;
                                photoViewer.Q6 = true;
                                photoViewer.D1.a();
                            }
                            photoViewer.B4.p0(view);
                            photoViewer.j5 = z14;
                            z3 = photoViewer.s1;
                            byte b6 = photoViewer.t4;
                            if (!z3 ? b6 == 2 : !(b6 != z14 && ((b6 != 0 || photoViewer.d2 != z14) && (b6 != 2 || !photoViewer.I4 || !photoViewer.U0())))) {
                                photoViewer.B4.f0(n);
                                photoViewer.B4.o0(r13, r13, true);
                                photoViewer.E4.a();
                                photoViewer.f0.requestLayout();
                            }
                            photoViewer.j5 = r13;
                            photoViewer.B4.p0(photoViewer.f0);
                        }
                    }
                }
                z2 = true;
                b = photoViewer.t4;
                if (b != z2) {
                }
                i = photoViewer.d2;
                if (i != 0) {
                }
                ef8Var.X(photoViewer.O4);
                if (!photoViewer.d.w(photoViewer.O4)) {
                }
                boolean z142 = true;
                if (photoViewer.t4 == 1) {
                }
                photoViewer.B4.p0(view);
                photoViewer.j5 = z142;
                z3 = photoViewer.s1;
                byte b62 = photoViewer.t4;
                if (!z3) {
                    photoViewer.B4.f0(n);
                    photoViewer.B4.o0(r13, r13, true);
                    photoViewer.E4.a();
                    photoViewer.f0.requestLayout();
                }
                photoViewer.j5 = r13;
                photoViewer.B4.p0(photoViewer.f0);
            }
        }
    }

    public final int e0(int i, boolean z) {
        int measuredHeight;
        int additionalTop;
        boolean z2;
        if (z || (z2 = this.s)) {
            measuredHeight = this.f0.getMeasuredHeight();
        } else {
            measuredHeight = (gl.n - this.t2.bottom) + gl.q.y;
            if ((i == 0 || i == 4 || i == 5) && this.d2 != 1 && !z2) {
                measuredHeight += gl.m;
            }
        }
        if ((i == 0 && this.d2 == 1) || i == 1) {
            additionalTop = gl.M(144.0f);
        } else if (i == 2) {
            additionalTop = gl.M(214.0f);
        } else {
            if (i != 3) {
                return measuredHeight;
            }
            additionalTop = this.M1.getAdditionalTop() + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + this.M1.getAdditionalBottom() + gl.M(48.0f);
        }
        return measuredHeight - additionalTop;
    }

    public final void e1() {
        if (this.E == null || !this.l2) {
            return;
        }
        try {
            y57 y57Var = this.S4;
            boolean z = false;
            File file = null;
            file = null;
            file = null;
            if (y57Var != null) {
                boolean K4 = y57.K4(y57Var.k);
                if (!TextUtils.isEmpty(this.S4.k.attachPath)) {
                    File file2 = new File(this.S4.k.attachPath);
                    if (file2.exists()) {
                        file = file2;
                    }
                }
                if (file == null) {
                    tc4.H(this.U);
                    file = tc4.N(this.S4.k, false, true);
                }
                z = K4;
            } else if (this.Z4 != null) {
                tc4.H(this.U);
                io5 io5Var = this.Z4;
                File K = tc4.K(io5Var == null ? null : io5Var.f, n0(io5Var), this.y5 != 0 || this.A5, true);
                if (K == null || !K.exists()) {
                    tc4.H(this.U);
                    io5 io5Var2 = this.Z4;
                    file = tc4.K(io5Var2 != null ? io5Var2.f : null, n0(io5Var2), false, true);
                } else {
                    file = K;
                }
            } else {
                bf8 bf8Var = this.i7;
                if (bf8Var != null) {
                    file = bf8Var.b(this.O4);
                }
            }
            if (file != null && !file.exists()) {
                file = new File(tc4.A(4), file.getName());
            }
            if (file == null || !file.exists()) {
                d2();
                return;
            }
            Intent intent = new Intent("android.intent.action.SEND");
            if (z) {
                intent.setType("video/mp4");
            } else {
                y57 y57Var2 = this.S4;
                if (y57Var2 != null) {
                    intent.setType(y57Var2.t1());
                } else {
                    intent.setType("image/jpeg");
                }
            }
            if (Build.VERSION.SDK_INT >= 24) {
                try {
                    Activity activity = this.E;
                    org.telegram.messenger.a.d();
                    intent.putExtra("android.intent.extra.STREAM", FileProvider.c(activity, "org.telegram.messenger.beta.provider", file));
                    intent.setFlags(1);
                } catch (Exception unused) {
                    intent.putExtra("android.intent.extra.STREAM", Uri.fromFile(file));
                }
            } else {
                intent.putExtra("android.intent.extra.STREAM", Uri.fromFile(file));
            }
            this.E.startActivityForResult(Intent.createChooser(intent, sc6.M0(2131745179, "ShareFile")), 500);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    public final void e2(final wb1 wb1Var, boolean z, boolean z2, final float[] fArr) {
        ef8 ef8Var = this.d;
        float M = gl.M((ef8Var == null || !ef8Var.l()) ? 58.0f : 175.0f) * (wb1Var == this.W1 ? -1.0f : 1.0f);
        final byte b = 1;
        final byte b2 = 0;
        if (!z2) {
            wb1Var.animate().setListener(null).cancel();
            wb1Var.setVisibility(z ? 0 : 8);
            if (z) {
                M = 0.0f;
            }
            wb1Var.setTranslationY(M);
            float alpha = this.Q0.getAlpha();
            float f = z ? 1.0f : 0.0f;
            fArr[0] = f;
            wb1Var.setAlpha(alpha * f);
        } else if (z) {
            if (wb1Var.getTag() == null) {
                if (wb1Var.getVisibility() != 0) {
                    wb1Var.setVisibility(0);
                    wb1Var.setAlpha(this.Q0.getAlpha());
                    wb1Var.setTranslationY(M);
                }
                wb1Var.animate().translationY(0.0f).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: qc8
                    public final /* synthetic */ PhotoViewer b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b3 = b2;
                        float[] fArr2 = fArr;
                        wb1 wb1Var2 = wb1Var;
                        PhotoViewer photoViewer = this.b;
                        switch (b3) {
                            case 0:
                                Drawable[] drawableArr = PhotoViewer.d9;
                                float alpha2 = photoViewer.Q0.getAlpha();
                                float animatedFraction = valueAnimator.getAnimatedFraction();
                                fArr2[0] = animatedFraction;
                                wb1Var2.setAlpha(alpha2 * animatedFraction);
                                if (wb1Var2 == photoViewer.V1) {
                                    FrameLayout frameLayout = photoViewer.W7;
                                    if (frameLayout != null) {
                                        frameLayout.setTranslationY(photoViewer.Q0.getTranslationY() - (photoViewer.V1.getAlpha() * b00.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                                    }
                                    photoViewer.f1.setTranslationY(photoViewer.V1.getAlpha() * (-b00.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                                    photoViewer.g1.setTranslationY(photoViewer.V1.getAlpha() * (-b00.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                                    photoViewer.h1.setTranslationY(photoViewer.V1.getAlpha() * (-b00.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                                }
                                photoViewer.H0();
                                break;
                            default:
                                Drawable[] drawableArr2 = PhotoViewer.d9;
                                float alpha3 = photoViewer.Q0.getAlpha();
                                float animatedFraction2 = 1.0f - valueAnimator.getAnimatedFraction();
                                fArr2[0] = animatedFraction2;
                                wb1Var2.setAlpha(alpha3 * animatedFraction2);
                                if (wb1Var2 == photoViewer.V1) {
                                    FrameLayout frameLayout2 = photoViewer.W7;
                                    if (frameLayout2 != null) {
                                        frameLayout2.setTranslationY(photoViewer.Q0.getTranslationY() - (photoViewer.V1.getAlpha() * b00.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                                    }
                                    photoViewer.f1.setTranslationY(photoViewer.V1.getAlpha() * (-b00.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                                    photoViewer.g1.setTranslationY(photoViewer.V1.getAlpha() * (-b00.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                                    photoViewer.h1.setTranslationY(photoViewer.V1.getAlpha() * (-b00.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                                }
                                photoViewer.H0();
                                break;
                        }
                    }
                }).setDuration(420L).setInterpolator(t43.h).start();
            }
        } else if (wb1Var.getTag() != null) {
            wb1Var.animate().translationY(M).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: qc8
                public final /* synthetic */ PhotoViewer b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b3 = b;
                    float[] fArr2 = fArr;
                    wb1 wb1Var2 = wb1Var;
                    PhotoViewer photoViewer = this.b;
                    switch (b3) {
                        case 0:
                            Drawable[] drawableArr = PhotoViewer.d9;
                            float alpha2 = photoViewer.Q0.getAlpha();
                            float animatedFraction = valueAnimator.getAnimatedFraction();
                            fArr2[0] = animatedFraction;
                            wb1Var2.setAlpha(alpha2 * animatedFraction);
                            if (wb1Var2 == photoViewer.V1) {
                                FrameLayout frameLayout = photoViewer.W7;
                                if (frameLayout != null) {
                                    frameLayout.setTranslationY(photoViewer.Q0.getTranslationY() - (photoViewer.V1.getAlpha() * b00.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                                }
                                photoViewer.f1.setTranslationY(photoViewer.V1.getAlpha() * (-b00.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                                photoViewer.g1.setTranslationY(photoViewer.V1.getAlpha() * (-b00.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                                photoViewer.h1.setTranslationY(photoViewer.V1.getAlpha() * (-b00.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                            }
                            photoViewer.H0();
                            break;
                        default:
                            Drawable[] drawableArr2 = PhotoViewer.d9;
                            float alpha3 = photoViewer.Q0.getAlpha();
                            float animatedFraction2 = 1.0f - valueAnimator.getAnimatedFraction();
                            fArr2[0] = animatedFraction2;
                            wb1Var2.setAlpha(alpha3 * animatedFraction2);
                            if (wb1Var2 == photoViewer.V1) {
                                FrameLayout frameLayout2 = photoViewer.W7;
                                if (frameLayout2 != null) {
                                    frameLayout2.setTranslationY(photoViewer.Q0.getTranslationY() - (photoViewer.V1.getAlpha() * b00.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                                }
                                photoViewer.f1.setTranslationY(photoViewer.V1.getAlpha() * (-b00.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                                photoViewer.g1.setTranslationY(photoViewer.V1.getAlpha() * (-b00.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                                photoViewer.h1.setTranslationY(photoViewer.V1.getAlpha() * (-b00.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                            }
                            photoViewer.H0();
                            break;
                    }
                }
            }).setDuration(420L).setInterpolator(t43.h).withEndAction(new tb1(wb1Var, (byte) 1)).start();
        }
        wb1Var.setTag(z ? 1 : null);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0115  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(Bitmap bitmap) {
        Bitmap bitmap2;
        boolean z;
        Bitmap createBitmap;
        byte b;
        jp6 jp6Var;
        Bitmap bitmap3;
        PhotoViewer photoViewer;
        PhotoViewer photoViewer2;
        Bitmap bitmap4;
        Bitmap bitmap5;
        kp6 kp6Var = (kp6) this.f7.get(this.O4);
        ImageReceiver imageReceiver = this.B4;
        int[] iArr = {imageReceiver.V, imageReceiver.W};
        jp6 jp6Var2 = kp6Var.A;
        if (jp6Var2 != null) {
            createBitmap = D(bitmap, jp6Var2, iArr, true);
        } else {
            if (iArr[0] == 0) {
                bitmap2 = bitmap;
                z = false;
                b = this.t4;
                if ((b != 0 || b == 4) && this.d2 == 11 && !this.s1) {
                    jp6Var = kp6Var.A;
                    String str = kp6Var.j;
                    if (jp6Var != null) {
                        bitmap3 = bitmap2;
                        if (str != null) {
                            Bitmap decodeFile = BitmapFactory.decodeFile(kp6Var.l);
                            if (B0()) {
                                TLRPC.PhotoSize V = ho5.V(bitmap3, d0(), gl.Z0(false), gl.Z0(false), 87);
                                tc4.H(this.U);
                                String file = tc4.K(V, null, true, true).toString();
                                this.f5 = file;
                                kp6Var.h = file;
                                photoViewer = this;
                            } else {
                                String x0 = x0();
                                kp6Var.h = x0;
                                photoViewer = this;
                                photoViewer.X0(x0, null, bitmap3, decodeFile, gl.Z0(false), false);
                            }
                            String x02 = x0();
                            kp6Var.c = x02;
                            photoViewer.X0(x02, null, bitmap3, decodeFile, 512.0f, false);
                        } else {
                            TLRPC.PhotoSize V2 = ho5.V(bitmap3, d0(), gl.Z0(false), gl.Z0(false), 87);
                            tc4.H(this.U);
                            String file2 = tc4.K(V2, null, true, true).toString();
                            this.f5 = file2;
                            kp6Var.h = file2;
                            TLRPC.PhotoSize T = ho5.T(bitmap3, 512.0f, 512.0f, 70, 101, 101);
                            bitmap3 = bitmap3;
                            tc4.H(this.U);
                            kp6Var.c = tc4.K(T, null, true, true).toString();
                        }
                    } else if (str != null) {
                        Bitmap D = D(BitmapFactory.decodeFile(kp6Var.l), kp6Var.A, null, false);
                        if (B0()) {
                            TLRPC.PhotoSize V3 = ho5.V(bitmap2, d0(), gl.Z0(false), gl.Z0(false), 87);
                            tc4.H(this.U);
                            String file3 = tc4.K(V3, null, true, true).toString();
                            this.f5 = file3;
                            kp6Var.h = file3;
                            Bitmap bitmap6 = bitmap2;
                            photoViewer2 = this;
                            bitmap4 = D;
                            bitmap5 = bitmap6;
                        } else {
                            String x03 = x0();
                            kp6Var.h = x03;
                            Bitmap bitmap7 = bitmap2;
                            photoViewer2 = this;
                            photoViewer2.X0(x03, null, D, bitmap7, gl.Z0(false), true);
                            bitmap4 = D;
                            bitmap5 = bitmap7;
                        }
                        String x04 = x0();
                        kp6Var.c = x04;
                        Bitmap bitmap8 = bitmap5;
                        photoViewer2.X0(x04, null, bitmap4, bitmap8, 512.0f, true);
                        bitmap3 = bitmap8;
                    } else {
                        TLRPC.PhotoSize V4 = ho5.V(bitmap2, d0(), gl.Z0(false), gl.Z0(false), 87);
                        tc4.H(this.U);
                        String file4 = tc4.K(V4, null, true, true).toString();
                        this.f5 = file4;
                        kp6Var.h = file4;
                        TLRPC.PhotoSize T2 = ho5.T(bitmap2, 512.0f, 512.0f, 70, 101, 101);
                        bitmap3 = bitmap2;
                        tc4.H(this.U);
                        kp6Var.c = tc4.K(T2, null, true, true).toString();
                    }
                } else {
                    bitmap3 = bitmap2;
                }
                if (z || bitmap3 == null) {
                }
                bitmap3.recycle();
                return;
            }
            Matrix matrix = new Matrix();
            matrix.postRotate(iArr[0]);
            int i = iArr[1];
            if (i == 1) {
                matrix.postScale(-1.0f, 1.0f);
            } else if (i == 2) {
                matrix.postScale(1.0f, -1.0f);
            }
            createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        }
        bitmap2 = createBitmap;
        z = true;
        b = this.t4;
        if (b != 0) {
        }
        jp6Var = kp6Var.A;
        String str2 = kp6Var.j;
        if (jp6Var != null) {
        }
        if (z) {
        }
    }

    public final int f0() {
        return e0(this.t4, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:109:0x01ee, code lost:
    
        if (r3 > ((gl.M(100.0f) + f0()) / 2.0f)) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x01f4, code lost:
    
        if (r4 != false) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x01f6, code lost:
    
        if (r10 <= 0) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x01f8, code lost:
    
        if (r10 > 3) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x01fa, code lost:
    
        Y0(true);
        v(0, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0200, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0201, code lost:
    
        if (r10 == 3) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0203, code lost:
    
        if (r10 != 4) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x020b, code lost:
    
        if (r17.X0[0].p == false) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x020d, code lost:
    
        r17.H2 = true;
        B2();
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0212, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x01f2, code lost:
    
        if (r17.I4 != false) goto L102;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f1(MotionEvent motionEvent) {
        ne8 ne8Var;
        y57 y57Var;
        y57 y57Var2;
        if (this.R6) {
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (this.O0.getVisibility() != 0 && kha.q0 && this.d2 != 11) {
            if (y > gl.M(40.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + gl.m) {
                if (x < Math.min(135, this.f0.getMeasuredWidth() / 8)) {
                    if (this.A4.D()) {
                        p2(-1, true);
                        return true;
                    }
                } else if (x > this.f0.getMeasuredWidth() - r4 && this.C4.D()) {
                    p2(1, true);
                    return true;
                }
            }
        }
        y57 y57Var3 = this.S4;
        if (y57Var3 == null || !y57Var3.q4() || x < (h0(this.t4) - this.B4.N0) / 2.0f || x > (h0(this.t4) + this.B4.N0) / 2.0f || y < (f0() - this.B4.O0) / 2.0f || y > (f0() + this.B4.O0) / 2.0f) {
            ne8 ne8Var2 = this.g0;
            if (ne8Var2 != null && ne8Var2.y && this.K) {
                WebView webView = ne8Var2.getWebView();
                if (x >= webView.getX() && x <= webView.getX() + webView.getWidth() && y >= webView.getY() && y <= webView.getY() + webView.getHeight()) {
                    MotionEvent obtain = MotionEvent.obtain(motionEvent);
                    obtain.setAction(0);
                    obtain.offsetLocation(-webView.getX(), -webView.getY());
                    webView.dispatchTouchEvent(obtain);
                    obtain.setAction(1);
                    webView.dispatchTouchEvent(obtain);
                    obtain.recycle();
                    A1();
                    return true;
                }
            }
            if (this.f0.getTag() != null) {
                de8 de8Var = this.z2;
                boolean z = (de8Var != null && de8Var.getVisibility() == 0) || ((ne8Var = this.g0) != null && ne8Var.y);
                if (this.B5 != 1 || (y57Var2 = this.S4) == null) {
                    kd8 kd8Var = this.X0[0];
                    if (kd8Var != null && this.f0 != null) {
                        int i = kd8Var.h;
                        if (x >= (h0(this.t4) - gl.M(100.0f)) / 2.0f) {
                            if (x <= (gl.M(100.0f) + h0(this.t4)) / 2.0f && y >= (f0() - gl.M(100.0f)) / 2.0f) {
                            }
                        }
                    }
                } else if (!y57Var2.x()) {
                    float f0 = (f0() - gl.M(360.0f)) / 2.0f;
                    if (y >= f0 && y <= f0 + gl.M(360.0f)) {
                        Y0(true);
                        return true;
                    }
                }
                ne8 ne8Var3 = this.g0;
                if ((ne8Var3 == null || !ne8Var3.y || ne8Var3.H || !this.K) && ((y57Var = this.S4) == null || !y57Var.q4())) {
                    t2(!this.K, true);
                    return true;
                }
            } else {
                int i2 = this.d2;
                if (i2 == 0 || i2 == 4) {
                    if (!this.s1) {
                        this.O0.performClick();
                        return true;
                    }
                    bic bicVar = this.G2;
                    if (bicVar != null && !this.r && i2 != 1) {
                        bicVar.A0(1.0f);
                    }
                    this.H2 = true;
                    B2();
                    return true;
                }
                TLRPC.BotInlineResult botInlineResult = this.X4;
                if (botInlineResult != null && (botInlineResult.type.equals(MediaStreamTrack.VIDEO_TRACK_KIND) || y57.J4(this.X4.document))) {
                    int i3 = this.X0[0].h;
                    if (i3 > 0 && i3 <= 3 && x >= (h0(this.t4) - gl.M(100.0f)) / 2.0f) {
                        if (x <= (gl.M(100.0f) + h0(this.t4)) / 2.0f && y >= (f0() - gl.M(100.0f)) / 2.0f) {
                            if (y <= (gl.M(100.0f) + f0()) / 2.0f) {
                                Y0(true);
                                v(0, true);
                                return true;
                            }
                        }
                    }
                } else if (this.d2 == 2 && this.s1) {
                    this.H2 = true;
                    B2();
                }
            }
        } else {
            org.telegram.ui.ActionBar.e eVar = this.l4;
            if (eVar instanceof cv1) {
                ((cv1) eVar).Y9(this.S4, true, true);
            }
            A(true, false);
            String str = this.S4.T0;
            if (str != null) {
                Context context = LaunchActivity.H1;
                if (context == null) {
                    context = this.F;
                }
                n01.t(context, Uri.parse(str), true, false, false, null, null, false, ce7.s1(this.U).l4.I2.f, false, false);
                return true;
            }
        }
        return true;
    }

    public final void f2(boolean z, boolean z2) {
        ef8 ef8Var = this.d;
        boolean z3 = false;
        boolean z4 = ef8Var != null && ef8Var.z();
        e2(this.V1, z && !z4, z2, this.D7);
        pd8 pd8Var = this.W1;
        if (z && z4) {
            z3 = true;
        }
        e2(pd8Var, z3, z2, this.E7);
    }

    public final void g(Canvas canvas) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        jp6 jp6Var;
        if (this.o6 != null) {
            f5 = gl.S1(0.0f, this.f6, this.k6);
            f = gl.S1(this.Z5, this.d6, this.k6);
            f2 = gl.S1(this.a6, this.e6, this.k6);
            f3 = gl.S1(this.X5, this.c6, this.k6);
            f4 = gl.S1(this.W5, this.b6, this.k6);
        } else {
            f = this.Z5;
            f2 = this.a6;
            f3 = this.X5;
            f4 = this.W5;
            if (this.m6 != 0) {
                f4 = this.b6;
                f3 = this.c6;
                f = this.d6;
            }
            f5 = 0.0f;
        }
        int h0 = h0(this.t4);
        int f0 = f0();
        canvas.translate(Y(this.t4), Z(this.t4));
        canvas.translate(f4, f3 + 0.0f);
        canvas.scale(f, f);
        canvas.rotate(f2);
        int q = this.B4.q();
        int o = this.B4.o();
        float f10 = h0;
        float f11 = q;
        float f12 = f10 / f11;
        float f13 = f0;
        float f14 = o;
        float f15 = f13 / f14;
        float min = Math.min(f12, f15);
        d43 d43Var = this.E1;
        int i = d43Var.i;
        if (i == 90 || i == 270) {
            o = q;
            q = o;
        }
        float f16 = d43Var.j;
        float f17 = d43Var.k;
        float f18 = q;
        float f19 = o;
        float f20 = f;
        int i2 = (int) ((((1.0f - f17) * 0.0f) + f17) * f19);
        float f21 = (int) ((((1.0f - f16) * 0.0f) + f16) * f18);
        float f22 = f10 / f21;
        float f23 = i2;
        if (f22 * f23 > f13) {
            f22 = f13 / f23;
        }
        int i3 = this.d2;
        float f24 = f22;
        xe8 xe8Var = this.W4;
        if (i3 != 1 && ((this.t4 != 1 || this.n6 == 0) && xe8Var.c != null)) {
            float f25 = f21 * f24;
            float f26 = f23 * f24;
            if (f12 * f14 > f13) {
                f12 = f15;
            }
            float A = me4.A((f11 * f12) / f20, f25, 0.0f, f25);
            float A2 = me4.A((f14 * f12) / f20, f26, 0.0f, f26);
            canvas.clipRect((-A) / 2.0f, (-A2) / 2.0f, A / 2.0f, A2 / 2.0f);
        }
        if (this.d2 == 1 || d43Var.a) {
            TextureView textureView = this.C2;
            if (textureView != null) {
                jp6 jp6Var2 = xe8Var.c;
                textureView.setScaleX((jp6Var2 == null || !jp6Var2.l) ? 1.0f : -1.0f);
                ze8 ze8Var = this.F2;
                if (ze8Var != null) {
                    ze8Var.setScaleX(this.C2.getScaleX());
                }
            }
            jp6 jp6Var3 = xe8Var.c;
            if (jp6Var3 != null) {
                f6 = jp6Var3.c;
                f7 = 1.0f;
            } else {
                f6 = 1.0f;
                f7 = 1.0f;
            }
            float A3 = ((f24 / min) / me4.A(f6, f7, 0.0f, f7)) * f6;
            canvas.translate(d43Var.d * f7, d43Var.e * f7);
            canvas.scale(A3, A3);
            canvas.translate(mqb.C(d43Var.b, f18, min, f7), mqb.C(d43Var.c, f19, min, f7));
            float f27 = d43Var.g + i;
            if (f27 > 180.0f) {
                f27 -= 360.0f;
            }
            canvas.rotate(f27);
        }
        if (this.f7.isEmpty() || (jp6Var = xe8Var.c) == null || !jp6Var.l) {
            f8 = 1.0f;
        } else {
            f8 = 1.0f;
            canvas.scale(-1.0f, 1.0f);
        }
        if (f5 > 0.0f) {
            canvas.scale(f8 - (2.0f * f5), f8);
            canvas.skew(0.0f, me4.z(f8, f5, 4.0f * f5, 0.25f));
        }
    }

    public final int g0() {
        return h0(this.t4);
    }

    public final void g1() {
        Activity activity;
        if (gl.G1(this.E)) {
            return;
        }
        if (gl.E || (Build.VERSION.SDK_INT >= 24 && (activity = this.E) != null && activity.isInMultiWindowMode())) {
            yc4.b("PhotoViewer: onStop in multi-window mode, keep playing");
            return;
        }
        if (this.G2 == null) {
            ne8 ne8Var = this.g0;
            if (ne8Var == null || !ne8Var.y || !ne8Var.H) {
                return;
            }
        } else if (!this.P3) {
            return;
        }
        p1();
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x002d, code lost:
    
        if (r3.b.a() != false) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g2(boolean z, boolean z2) {
        a6b a6bVar;
        boolean z3 = true;
        if (z && (a6bVar = this.o5) != null) {
            if (a6bVar.H) {
                x5b[] x5bVarArr = a6bVar.I;
                if (x5bVarArr != null) {
                    for (x5b x5bVar : x5bVarArr) {
                        if (x5bVar != null && x5bVar.e != null) {
                            break;
                        }
                    }
                }
                ge8 ge8Var = this.O1;
                if (ge8Var != null) {
                }
            }
            se8 se8Var = this.w5;
            if (z2) {
                se8Var.animate().setListener(null).cancel();
                this.w5.setVisibility(z3 ? 0 : 8);
                this.w5.setAlpha(z3 ? 1.0f : 0.0f);
                this.w5.setScaleX(z3 ? 1.0f : 0.8f);
                this.w5.setScaleY(z3 ? 1.0f : 0.8f);
            } else if (z3) {
                if (se8Var.getTag() == null) {
                    this.w5.animate().setListener(null).cancel();
                    if (this.w5.getVisibility() != 0) {
                        this.w5.setVisibility(0);
                        km8.t(this.w5.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f), t43.h, 400L);
                    }
                }
            } else if (se8Var.getTag() != null) {
                this.w5.animate().setListener(null).cancel();
                km8.t(this.w5.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new dg4(this.w5)), t43.h, 400L);
            }
            this.w5.setTag(!z3 ? r1 : null);
            se8 se8Var2 = this.u5;
            if (z2) {
                se8Var2.animate().setListener(null).cancel();
                this.u5.setVisibility(z ? 0 : 8);
                this.u5.setAlpha(z ? 1.0f : 0.0f);
                this.u5.setScaleX(z ? 1.0f : 0.8f);
                this.u5.setScaleY(z ? 1.0f : 0.8f);
                this.v5.animate().setListener(null).cancel();
                this.v5.setVisibility(z ? 0 : 8);
                this.v5.setAlpha(z ? 1.0f : 0.0f);
                this.v5.setScaleX(z ? 1.0f : 0.8f);
                this.v5.setScaleY(z ? 1.0f : 0.8f);
            } else if (z) {
                if (se8Var2.getTag() == null) {
                    this.u5.animate().setListener(null).cancel();
                    this.v5.animate().setListener(null).cancel();
                    if (this.u5.getVisibility() != 0) {
                        this.u5.setVisibility(0);
                        ViewPropertyAnimator scaleY = this.u5.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f);
                        t43 t43Var = t43.h;
                        km8.t(scaleY, t43Var, 400L);
                        this.v5.setVisibility(0);
                        this.v5.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setInterpolator(t43Var).setDuration(400L).start();
                    }
                }
            } else if (se8Var2.getTag() != null) {
                this.u5.animate().setListener(null).cancel();
                ViewPropertyAnimator listener = this.u5.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new dg4(this.u5));
                t43 t43Var2 = t43.h;
                km8.t(listener, t43Var2, 400L);
                this.v5.animate().setListener(null).cancel();
                this.v5.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new dg4(this.v5)).setInterpolator(t43Var2).setDuration(400L).start();
            }
            this.u5.setTag(z ? 1 : null);
        }
        z3 = false;
        se8 se8Var3 = this.w5;
        if (z2) {
        }
        this.w5.setTag(!z3 ? r1 : null);
        se8 se8Var22 = this.u5;
        if (z2) {
        }
        this.u5.setTag(z ? 1 : null);
    }

    public float getAnimationValue() {
        return this.k6;
    }

    public final Size h() {
        int round;
        int i;
        if (this.e8 == 1) {
            return new Size(this.h8, this.i8);
        }
        int i2 = this.d8;
        float f = (i2 != 0 ? i2 != 1 ? i2 != 2 ? 1920.0f : 1280.0f : 854.0f : 480.0f) / (this.h8 > this.i8 ? this.h8 : this.i8);
        if (this.d8 != this.e8 - 1 || f < 1.0f) {
            int round2 = Math.round((this.h8 * f) / 2.0f) << 1;
            round = Math.round((this.i8 * f) / 2.0f) << 1;
            i = round2;
        } else {
            i = this.h8;
            round = this.i8;
        }
        int i3 = i % 4;
        if (i3 != 0 || round % 4 != 0) {
            i = (i - i3) - (round % 4);
        }
        return new Size(i, round);
    }

    public final int h0(int i) {
        int M;
        int width = this.f0.getWidth();
        if (i != 1) {
            if (i != 0) {
                if (i == 4 || i == 5 || i == 3) {
                    return width;
                }
                M = gl.M(28.0f);
                return width - M;
            }
            if (this.d2 != 1) {
                return width;
            }
        }
        M = gl.M(32.0f);
        return width - M;
    }

    /* JADX WARN: Code restructure failed: missing block: B:240:0x031c, code lost:
    
        if (r6.getVisibility() == 0) goto L407;
     */
    /* JADX WARN: Code restructure failed: missing block: B:276:0x055b, code lost:
    
        if (r1 > r3) goto L274;
     */
    /* JADX WARN: Code restructure failed: missing block: B:280:0x0568, code lost:
    
        if (r2 > r3) goto L279;
     */
    /* JADX WARN: Code restructure failed: missing block: B:289:0x058b, code lost:
    
        if (r3 > r4) goto L287;
     */
    /* JADX WARN: Code restructure failed: missing block: B:293:0x059a, code lost:
    
        if (r3 > r4) goto L292;
     */
    /* JADX WARN: Code restructure failed: missing block: B:345:0x06c2, code lost:
    
        if (r3 > r4) goto L346;
     */
    /* JADX WARN: Code restructure failed: missing block: B:349:0x06d1, code lost:
    
        if (r3 > r4) goto L351;
     */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0461  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h1(MotionEvent motionEvent) {
        float f;
        int i;
        float f2;
        int i2;
        int i3;
        ge8 ge8Var;
        he8 he8Var;
        this.I7 = motionEvent.getX();
        if (this.t4 == 3 && this.m6 != 0 && (motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 5)) {
            if (motionEvent.getPointerCount() >= 2) {
                AnimatorSet animatorSet = this.o6;
                if (animatorSet != null) {
                    float f3 = this.Z5;
                    float f4 = this.d6 - f3;
                    float f5 = this.k6;
                    float f6 = (f4 * f5) + f3;
                    float f7 = this.W5;
                    float A = me4.A(this.b6, f7, f5, f7);
                    float f8 = this.X5;
                    float A2 = me4.A(this.c6, f8, f5, f8);
                    float f10 = this.a6;
                    float f11 = ((this.e6 - f10) * f5) + f10;
                    animatorSet.cancel();
                    this.Z5 = f6;
                    this.W5 = A;
                    this.X5 = A2;
                    this.m6 = 0L;
                    this.a6 = f11;
                    I2(f6);
                    this.Q6 = false;
                    this.f0.invalidate();
                }
            }
            return true;
        }
        if (this.m4 == 0 && this.m6 == 0) {
            vb2 vb2Var = this.a4;
            if (vb2Var.rewindCount <= 0) {
                yd8 yd8Var = this.c4;
                if (yd8Var.rewinding) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        yd8Var.cancelRewind();
                        return false;
                    }
                    if (motionEvent.getAction() == 2) {
                        yd8Var.setX(motionEvent.getX());
                        return true;
                    }
                }
                byte b = this.t4;
                if (b == 2) {
                    this.J1.h(motionEvent);
                    return true;
                }
                if (b != 1 && (b == 3 || this.d2 != 1)) {
                    if (c0().f.e || (c0().p0 && this.e && this.m4 == 0)) {
                        if (motionEvent.getAction() == 1) {
                            y(true);
                        }
                    } else {
                        if (this.t4 == 0 && this.d2 != 1 && motionEvent.getPointerCount() == 1 && this.q6.a(motionEvent) && this.N6) {
                            this.N6 = false;
                            this.K6 = false;
                            this.J6 = false;
                            u(false);
                            return true;
                        }
                        b0c b0cVar = this.n1;
                        if (b0cVar != null) {
                            ibb ibbVar = b0cVar.d;
                            if (b0cVar.c) {
                                ViewPropertyAnimator viewPropertyAnimator = b0cVar.b;
                                if (viewPropertyAnimator != null) {
                                    viewPropertyAnimator.setListener(null);
                                    b0cVar.b.cancel();
                                    b0cVar.b = null;
                                }
                                gl.r(ibbVar);
                                ibbVar.run();
                            }
                            b0cVar.c = false;
                        }
                        int actionMasked = motionEvent.getActionMasked();
                        yb8 yb8Var = this.K7;
                        if (actionMasked == 0 || motionEvent.getActionMasked() == 5) {
                            this.R6 = false;
                            if (!this.U6.isFinished()) {
                                this.U6.abortAnimation();
                            }
                            if (!this.U5 && !this.I6) {
                                if (this.H6 && motionEvent.getPointerCount() == 2) {
                                    if (this.L6 == 1) {
                                        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                                        this.M1.h(obtain);
                                        obtain.recycle();
                                        this.L6 = (byte) 2;
                                    } else if (this.M6 == 1) {
                                        MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                                        this.O1.a(obtain2);
                                        obtain2.recycle();
                                        this.M6 = (byte) 2;
                                    }
                                    this.t6 = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                                    this.u6 = (float) Math.atan2(motionEvent.getY(1) - motionEvent.getY(0), motionEvent.getX(1) - motionEvent.getX(0));
                                    this.v6 = this.Z5;
                                    this.w6 = this.a6;
                                    this.x6 = (motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f;
                                    float y = (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f;
                                    this.y6 = y;
                                    this.z6 = this.W5;
                                    this.A6 = this.X5;
                                    this.J6 = true;
                                    this.K6 = false;
                                    if (this.t4 == 3 || this.d2 == 11) {
                                        this.B6 = this.x6;
                                        this.C6 = y;
                                        this.U5 = false;
                                        this.P6 = false;
                                    }
                                    E0();
                                    VelocityTracker velocityTracker = this.T6;
                                    if (velocityTracker != null) {
                                        velocityTracker.clear();
                                    }
                                } else if (motionEvent.getPointerCount() == 1) {
                                    byte b2 = this.t4;
                                    Rect rect = this.j7;
                                    if (b2 == 3) {
                                        if (this.L6 == 0) {
                                            View view = this.M1.getView();
                                            view.getHitRect(rect);
                                            if (rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                                                MotionEvent obtain3 = MotionEvent.obtain(motionEvent);
                                                obtain3.offsetLocation(-view.getX(), -view.getY());
                                                this.M1.h(obtain3);
                                                obtain3.recycle();
                                                this.L6 = (byte) 1;
                                            }
                                        }
                                    } else if (b2 != 4) {
                                        this.B6 = motionEvent.getX();
                                        float y2 = motionEvent.getY();
                                        this.C6 = y2;
                                        this.V5 = y2;
                                        this.U5 = false;
                                        this.P6 = true;
                                        VelocityTracker velocityTracker2 = this.T6;
                                        if (velocityTracker2 != null) {
                                            velocityTracker2.clear();
                                        }
                                    } else if (this.M6 == 0) {
                                        ge8 ge8Var2 = this.O1;
                                        ge8Var2.getHitRect(rect);
                                        if (rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                                            MotionEvent obtain4 = MotionEvent.obtain(motionEvent);
                                            obtain4.offsetLocation(-ge8Var2.getX(), -ge8Var2.getY());
                                            this.O1.a(obtain4);
                                            obtain4.recycle();
                                            this.M6 = (byte) 1;
                                        }
                                    }
                                }
                            }
                            if (motionEvent.getActionMasked() != 0) {
                                gl.r(yb8Var);
                                return false;
                            }
                            this.J7 = motionEvent.getX();
                            gl.e3(yb8Var, 300L);
                            return false;
                        }
                        float f12 = 3.0f;
                        float f13 = 1.0f;
                        float f14 = 0.0f;
                        if (motionEvent.getActionMasked() == 2) {
                            if (Math.abs(this.J7 - this.I7) > gl.e) {
                                gl.r(yb8Var);
                            }
                            if (this.H6 && motionEvent.getPointerCount() == 2 && !this.U5 && this.J6 && !this.I6) {
                                this.R6 = true;
                                if (this.t4 == 3 || this.d2 == 11) {
                                    float x = (motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f;
                                    float y3 = (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f;
                                    float f15 = this.B6 - x;
                                    float f16 = this.C6 - y3;
                                    this.B6 = x;
                                    this.C6 = y3;
                                    float f17 = this.W5;
                                    if (f17 < this.D6 || f17 > this.E6) {
                                        f15 /= 3.0f;
                                    }
                                    float f18 = this.X5;
                                    if (f18 < this.F6 || f18 > this.G6) {
                                        f16 /= 3.0f;
                                    }
                                    this.z6 = ((this.x6 - (h0(this.t4) / 2)) - (((this.x6 - (h0(this.t4) / 2)) - this.W5) / (this.Z5 / this.v6))) - f15;
                                    this.A6 = ((this.y6 - (f0() / 2)) - (((this.y6 - (f0() / 2)) - this.X5) / (this.Z5 / this.v6))) - f16;
                                    this.x6 = x;
                                    this.y6 = y3;
                                }
                                if (this.d2 == 11 && this.t4 == 0) {
                                    this.a6 = (float) ((((Math.atan2(motionEvent.getY(1) - motionEvent.getY(0), motionEvent.getX(1) - motionEvent.getX(0)) - this.u6) / 3.141592653589793d) * 180.0d) + this.w6);
                                }
                                this.Z5 = (((float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0))) / this.t6) * this.v6;
                                this.W5 = ck9.x(this.Z5, this.v6, (this.x6 - (h0(this.t4) / 2)) - this.z6, this.x6 - (h0(this.t4) / 2));
                                float f0 = this.y6 - (f0() / 2);
                                float f02 = (this.y6 - (f0() / 2)) - this.A6;
                                float f19 = this.Z5;
                                this.X5 = ck9.x(f19, this.v6, f02, f0);
                                I2(f19);
                                H0();
                                this.f0.invalidate();
                                return false;
                            }
                            if (motionEvent.getPointerCount() == 1) {
                                if (this.L6 == 1 && (he8Var = this.M1) != null) {
                                    View view2 = he8Var.getView();
                                    MotionEvent obtain5 = MotionEvent.obtain(motionEvent);
                                    obtain5.offsetLocation(-view2.getX(), -view2.getY());
                                    this.M1.h(obtain5);
                                    obtain5.recycle();
                                    return true;
                                }
                                if (this.M6 == 1 && (ge8Var = this.O1) != null) {
                                    MotionEvent obtain6 = MotionEvent.obtain(motionEvent);
                                    obtain6.offsetLocation(-ge8Var.getX(), -ge8Var.getY());
                                    this.O1.a(obtain6);
                                    obtain6.recycle();
                                    return true;
                                }
                                VelocityTracker velocityTracker3 = this.T6;
                                if (velocityTracker3 != null) {
                                    velocityTracker3.addMovement(motionEvent);
                                }
                                float abs = Math.abs(motionEvent.getX() - this.B6);
                                float abs2 = Math.abs(motionEvent.getY() - this.V5);
                                float f20 = this.z1;
                                if (abs > f20 || abs2 > f20) {
                                    this.R6 = true;
                                    E0();
                                    gl.r(yb8Var);
                                    gf8 gf8Var = this.T7;
                                    if (gf8Var != null) {
                                    }
                                }
                                if (this.d.T() && this.t4 == 0 && (i3 = this.d2) != 1 && i3 != 11 && this.P6 && !this.U5 && this.Z5 == 1.0f && abs2 >= gl.M(30.0f) && abs2 / 2.0f > abs) {
                                    this.U5 = true;
                                    E0();
                                    this.K6 = false;
                                    this.V5 = motionEvent.getY();
                                    if (this.K && this.f0.getTag() != null) {
                                        t2(false, true);
                                        return true;
                                    }
                                    if (this.Q0.getVisibility() == 0) {
                                        t2(false, true);
                                        A2(false, true);
                                        w2(false);
                                        return true;
                                    }
                                } else {
                                    if (this.U5) {
                                        this.X5 = motionEvent.getY() - this.V5;
                                        this.f0.invalidate();
                                        return false;
                                    }
                                    if (this.O6 || this.m6 != 0) {
                                        this.O6 = false;
                                        this.B6 = motionEvent.getX();
                                        this.C6 = motionEvent.getY();
                                        return false;
                                    }
                                    float x2 = this.B6 - motionEvent.getX();
                                    float y4 = this.C6 - motionEvent.getY();
                                    if (this.K6 || this.t4 != 0 || this.d2 == 11 || ((this.Z5 == 1.0f && Math.abs(y4) + gl.M(12.0f) < Math.abs(x2)) || this.Z5 != 1.0f)) {
                                        if (!this.K6) {
                                            this.K6 = true;
                                            this.P6 = false;
                                            E0();
                                            x2 = 0.0f;
                                            y4 = 0.0f;
                                        }
                                        this.B6 = motionEvent.getX();
                                        this.C6 = motionEvent.getY();
                                        I2(this.Z5);
                                        if ((this.W5 < this.D6 && (this.t4 != 0 || !this.C4.D())) || (this.W5 > this.E6 && (this.t4 != 0 || !this.A4.D()))) {
                                            x2 /= 3.0f;
                                        }
                                        float f21 = this.G6;
                                        if (f21 == 0.0f) {
                                            f2 = this.F6;
                                            if (f2 == 0.0f && this.t4 == 0 && (i2 = this.d2) != 1 && i2 != 11) {
                                                float f22 = this.X5;
                                                float f23 = f22 - y4;
                                                if (f23 < f2) {
                                                    this.X5 = f2;
                                                    f21 = f2;
                                                    this.W5 -= x2;
                                                    if (this.Z5 == 1.0f || this.t4 != 0 || this.d2 == 11) {
                                                        this.X5 = f21 - f14;
                                                    }
                                                    H0();
                                                    this.f0.invalidate();
                                                    return false;
                                                }
                                                if (f23 > f21) {
                                                    this.X5 = f21;
                                                    this.W5 -= x2;
                                                    if (this.Z5 == 1.0f) {
                                                    }
                                                    this.X5 = f21 - f14;
                                                    H0();
                                                    this.f0.invalidate();
                                                    return false;
                                                }
                                                f21 = f22;
                                                f14 = y4;
                                                this.W5 -= x2;
                                                if (this.Z5 == 1.0f) {
                                                }
                                                this.X5 = f21 - f14;
                                                H0();
                                                this.f0.invalidate();
                                                return false;
                                            }
                                        }
                                        f2 = this.X5;
                                        if (f2 < this.F6 || f2 > f21) {
                                            f14 = y4 / 3.0f;
                                            f21 = f2;
                                            this.W5 -= x2;
                                            if (this.Z5 == 1.0f) {
                                            }
                                            this.X5 = f21 - f14;
                                            H0();
                                            this.f0.invalidate();
                                            return false;
                                        }
                                        f21 = f2;
                                        f14 = y4;
                                        this.W5 -= x2;
                                        if (this.Z5 == 1.0f) {
                                        }
                                        this.X5 = f21 - f14;
                                        H0();
                                        this.f0.invalidate();
                                        return false;
                                    }
                                }
                            }
                        } else if (motionEvent.getActionMasked() == 3 || motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 6) {
                            E0();
                            gl.r(yb8Var);
                            if (this.L6 == 1) {
                                he8 he8Var2 = this.M1;
                                if (he8Var2 != null) {
                                    View view3 = he8Var2.getView();
                                    MotionEvent obtain7 = MotionEvent.obtain(motionEvent);
                                    obtain7.offsetLocation(-view3.getX(), -view3.getY());
                                    this.M1.h(obtain7);
                                    obtain7.recycle();
                                }
                                this.L6 = (byte) 0;
                                this.M6 = (byte) 0;
                                return true;
                            }
                            if (this.M6 == 1) {
                                ge8 ge8Var3 = this.O1;
                                if (ge8Var3 != null) {
                                    MotionEvent obtain8 = MotionEvent.obtain(motionEvent);
                                    obtain8.offsetLocation(-ge8Var3.getX(), -ge8Var3.getY());
                                    this.O1.a(obtain8);
                                    obtain8.recycle();
                                }
                                this.L6 = (byte) 0;
                                this.M6 = (byte) 0;
                                return true;
                            }
                            this.L6 = (byte) 0;
                            this.M6 = (byte) 0;
                            if (this.J6) {
                                this.O6 = true;
                                if (this.d2 == 11) {
                                    f12 = 10.0f;
                                    f13 = 0.33f;
                                }
                                float f24 = this.Z5;
                                if (f24 < f13) {
                                    I2(f13);
                                    b(f13, 0.0f, 0.0f, true);
                                } else if (f24 > f12) {
                                    float x3 = ck9.x(f12, this.v6, (this.x6 - (h0(this.t4) / 2)) - this.z6, this.x6 - (h0(this.t4) / 2));
                                    float x4 = ck9.x(f12, this.v6, (this.y6 - (f0() / 2)) - this.A6, this.y6 - (f0() / 2));
                                    I2(f12);
                                    float f25 = this.D6;
                                    if (x3 >= f25) {
                                        f25 = this.E6;
                                    }
                                    x3 = f25;
                                    float f26 = this.F6;
                                    if (x4 >= f26) {
                                        f26 = this.G6;
                                    }
                                    x4 = f26;
                                    b(f12, x3, x4, true);
                                } else {
                                    u(true);
                                    if (this.t4 == 3) {
                                        float f27 = this.W5;
                                        float f28 = this.X5;
                                        I2(this.Z5);
                                        float f29 = this.W5;
                                        float f30 = this.D6;
                                        if (f29 >= f30) {
                                            f30 = this.E6;
                                        }
                                        f27 = f30;
                                        float f31 = this.X5;
                                        float f32 = this.F6;
                                        if (f31 >= f32) {
                                            f32 = this.G6;
                                        }
                                        f28 = f32;
                                        b(this.Z5, f27, f28, false);
                                    }
                                }
                                this.J6 = false;
                                this.K6 = false;
                                return false;
                            }
                            if (this.U5) {
                                if (Math.abs(this.V5 - motionEvent.getY()) > f0() / 6.0f) {
                                    A(true, false);
                                } else {
                                    if (this.Q0.getVisibility() == 0) {
                                        t2(true, true);
                                        w2(true);
                                    }
                                    b(1.0f, 0.0f, 0.0f, false);
                                }
                                this.U5 = false;
                                return false;
                            }
                            if (this.K6) {
                                float f33 = this.W5;
                                float f34 = this.X5;
                                I2(this.Z5);
                                this.K6 = false;
                                this.P6 = true;
                                VelocityTracker velocityTracker4 = this.T6;
                                if (velocityTracker4 == null || this.Z5 != 1.0f) {
                                    f = 0.0f;
                                } else {
                                    velocityTracker4.computeCurrentVelocity(1000);
                                    f = this.T6.getXVelocity();
                                }
                                if (this.t4 == 0 && (i = this.d2) != 1 && i != 11) {
                                    if ((this.W5 < this.D6 - (h0(r4) / 3) || f < (-gl.M(650.0f))) && this.C4.D()) {
                                        float f35 = this.Z5;
                                        if (f35 != 1.0f) {
                                            float h0 = (h0(this.t4) - this.B4.N0) / 2.0f;
                                            float f36 = this.Z5;
                                            f14 = h0 * f36;
                                            f35 = f36;
                                        }
                                        this.S6 = (byte) 1;
                                        b(f35, ((this.D6 - h0(this.t4)) - f14) - (gl.M(30.0f) / 2), this.X5, false);
                                        return true;
                                    }
                                    if ((this.W5 > this.E6 + (h0(this.t4) / 3) || f > gl.M(650.0f)) && this.A4.D()) {
                                        float f37 = this.Z5;
                                        if (f37 != 1.0f) {
                                            float h02 = (h0(this.t4) - this.B4.N0) / 2.0f;
                                            float f38 = this.Z5;
                                            f14 = h02 * f38;
                                            f37 = f38;
                                        }
                                        this.S6 = (byte) 2;
                                        b(f37, this.E6 + h0(this.t4) + f14 + (gl.M(30.0f) / 2), this.X5, false);
                                        return true;
                                    }
                                }
                                float f39 = this.W5;
                                float f40 = this.D6;
                                if (f39 >= f40) {
                                    f40 = this.E6;
                                }
                                f33 = f40;
                                float f41 = this.X5;
                                float f42 = this.F6;
                                if (f41 >= f42) {
                                    f42 = this.G6;
                                }
                                f34 = f42;
                                b(this.Z5, f33, f34, false);
                                return false;
                            }
                        }
                    }
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                vb2Var.cancelRewind();
                return false;
            }
            return true;
        }
        return false;
    }

    public final void h2(boolean z) {
        TextureView textureView;
        if (z && this.H3 && this.I3 && !this.F3 && (textureView = this.C2) != null) {
            this.N4 = textureView.getBitmap();
        }
        if (z) {
            this.f8 = this.d8;
        }
        AnimatorSet animatorSet = this.Z7;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.Z7 = new AnimatorSet();
        byte b = 3;
        if (z) {
            if (this.R4) {
                this.k0.setVisibility(0);
                this.k0.setAlpha(this.d2 == 11 ? 1.0f : 0.0f);
                this.k0.setBackgroundColor(this.d2 == 11 ? 1711276032 : 2130706432);
            }
            this.T7.setTag(1);
            AnimatorSet animatorSet2 = this.Z7;
            jo0 jo0Var = this.Q0;
            Property property = View.TRANSLATION_Y;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(jo0Var, (Property<jo0, Float>) property, 0.0f, this.V1.getEditTextHeight() + jo0Var.getHeight() + (this.s1 ? gl.M(58.0f) : 0));
            jo0 jo0Var2 = this.Q0;
            Property property2 = View.ALPHA;
            animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(jo0Var2, (Property<jo0, Float>) property2, 0.0f), ObjectAnimator.ofFloat(this.T0, (Property<mi3, Float>) property, 0.0f, gl.M(158.0f)), ObjectAnimator.ofFloat(this.k0, (Property<View, Float>) property2, this.R4 ? 0.0f : 1.0f, 1.0f));
        } else {
            this.T7.setTag(null);
            AnimatorSet animatorSet3 = this.Z7;
            gf8 gf8Var = this.T7;
            Property property3 = View.TRANSLATION_Y;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(gf8Var, (Property<gf8, Float>) property3, 0.0f, gl.M(166.0f)), ObjectAnimator.ofFloat(this.U7, (Property<wa2, Float>) property3, 0.0f, gl.M(166.0f)), ObjectAnimator.ofFloat(this.k0, (Property<View, Float>) View.ALPHA, 1.0f, this.R4 ? 0.0f : 1.0f));
        }
        this.Z7.addListener(new ee8(this, z, b));
        this.Z7.setDuration(200L);
        this.Z7.setInterpolator(gl.G);
        this.Z7.start();
        if (this.f1.getVisibility() == 0) {
            this.f1.animate().scaleX(z ? 0.25f : 1.0f).scaleY(z ? 0.25f : 1.0f).alpha(z ? 0.0f : 1.0f).setDuration(200L);
        }
        if (this.g1.getVisibility() == 0) {
            this.g1.animate().scaleX(z ? 0.25f : 1.0f).scaleY(z ? 0.25f : 1.0f).alpha(z ? 0.0f : 1.0f).setDuration(200L);
        }
        if (this.h1.getVisibility() == 0) {
            this.h1.animate().scaleX(z ? 0.25f : 1.0f).scaleY(z ? 0.25f : 1.0f).alpha(z ? 0.0f : 1.0f).setDuration(200L);
        }
    }

    public final boolean i(MotionEvent motionEvent) {
        ne8 ne8Var;
        if (this.G2 != null || ((ne8Var = this.g0) != null && ne8Var.y)) {
            boolean z = motionEvent.getX() >= ((float) ((h0(this.t4) / 3) << 1));
            long l0 = l0();
            long z0 = z0();
            if (l0 != -9223372036854775807L && z0 > 15000 && (!z || z0 - l0 > 10000)) {
                return true;
            }
        }
        return false;
    }

    public final float i0(boolean z) {
        int q;
        int o;
        ImageReceiver imageReceiver = this.B4;
        if (z) {
            q = imageReceiver.o();
            o = this.B4.q();
        } else {
            q = imageReceiver.q();
            o = this.B4.o();
        }
        float min = Math.min(this.D1.getMeasuredWidth(), (this.D1.getMeasuredHeight() - gl.M(64.0f)) - (!this.s ? gl.m : 0)) - (gl.M(16.0f) << 1);
        return Math.max(min / q, min / o);
    }

    public final void i1() {
        final File file;
        final y57 y57Var;
        final boolean z;
        final boolean z2;
        final boolean z3;
        if (j()) {
            y57 y57Var2 = this.S4;
            File file2 = null;
            if (y57Var2 != null) {
                boolean z4 = y57Var2.t() && !this.S4.U2();
                boolean z5 = z4 && this.S4.O3();
                boolean K4 = y57.K4(this.S4.k);
                if (!TextUtils.isEmpty(this.S4.k.attachPath)) {
                    File file3 = new File(this.S4.k.attachPath);
                    if (file3.exists()) {
                        file2 = file3;
                    }
                }
                if (file2 == null) {
                    tc4.H(this.U);
                    file2 = tc4.N(this.S4.k, false, true);
                }
                y57Var = y57Var2;
                file = file2;
                z2 = z4;
                z3 = z5;
                z = K4;
            } else {
                file = null;
                y57Var = null;
                z = false;
                z2 = false;
                z3 = false;
            }
            if (file == null || !file.exists()) {
                d2();
                return;
            }
            this.h7 = new a0(this, this.O4, new ArrayList(this.X6), this.d);
            re8 re8Var = new re8();
            re8Var.c = false;
            u2(false, true, re8Var);
            gl.e3(new Runnable() { // from class: org.telegram.ui.q
                @Override // java.lang.Runnable
                public final void run() {
                    Drawable[] drawableArr = PhotoViewer.d9;
                    PhotoViewer photoViewer = PhotoViewer.this;
                    photoViewer.getClass();
                    File file4 = file;
                    Pair M0 = gl.M0(file4);
                    int i = photoViewer.V3;
                    photoViewer.V3 = i - 1;
                    String absolutePath = file4.getAbsolutePath();
                    boolean z6 = z;
                    rp6 rp6Var = new rp6(i, absolutePath, z6 ? 0 : ((Integer) M0.first).intValue(), z6, 0, 0);
                    rp6Var.n(M0);
                    photoViewer.d2 = 2;
                    photoViewer.v2 = false;
                    photoViewer.d = new me8(photoViewer, photoViewer.d, y57Var, rp6Var, z2, z3);
                    photoViewer.q1.f();
                    if (photoViewer.T6 == null) {
                        photoViewer.T6 = VelocityTracker.obtain();
                    }
                    photoViewer.G7 = (byte) 3;
                    photoViewer.A2(false, false);
                    photoViewer.t2(true, false);
                    cv1 cv1Var = photoViewer.k4;
                    if (cv1Var == null || cv1Var.a0 == null || !cv1Var.X7()) {
                        photoViewer.W0();
                    } else {
                        photoViewer.k4.a0.U();
                    }
                    photoViewer.M0.setAlpha(ep7.d4);
                    photoViewer.f0.setAlpha(1.0f);
                    photoViewer.d1(null, null, null, null, null, null, Collections.singletonList(rp6Var), 0, null);
                    photoViewer.Q0.setTranslationY(gl.M(photoViewer.s1 ? 154.0f : 96.0f));
                    photoViewer.T0.setTranslationY(gl.M(photoViewer.s1 ? 154.0f : 96.0f));
                    photoViewer.G.setTranslationY(-r11.getHeight());
                    photoViewer.R1.setTranslationY(gl.M(photoViewer.s1 ? 154.0f : 96.0f));
                    photoViewer.F();
                    photoViewer.q2();
                    photoViewer.G7 = (byte) 0;
                }
            }, re8Var.a);
        }
    }

    public final void i2() {
        long a;
        if (this.E != null) {
            cv1 cv1Var = this.k4;
            if (cv1Var != null) {
                a = cv1Var.a();
            } else {
                ef8 ef8Var = this.d;
                if (ef8Var == null) {
                    return;
                } else {
                    a = ef8Var.a();
                }
            }
            long j = a;
            ij.H(this.E, j, -1L, 0, false, new fc8(this), null, new fj(-1, -14342875, 520093695, -1, -115203550, 620756991, pqb.w0(null, pqb.Ji, false), pqb.w0(null, pqb.Fi, false), pqb.w0(null, pqb.Hi, false)), null);
        }
    }

    public final boolean j() {
        cv1 cv1Var = this.k4;
        if (cv1Var == null) {
            return false;
        }
        if (cv1Var.f != null) {
            return true;
        }
        TLRPC.Chat chat = cv1Var.e;
        if (chat == null || fd2.r0(chat)) {
            return false;
        }
        return fd2.p(this.k4.e) || fd2.u(this.k4.e);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final yh2 j0() {
        String str;
        y57 y57Var = this.S4;
        if (y57Var != null) {
            TLRPC.Document F0 = y57Var.F0();
            String I0 = this.S4.I0();
            if (TextUtils.isEmpty(I0)) {
                I0 = this.S4.S0();
            }
            long B0 = y57.B0(this.S4.k);
            boolean D = fg3.D(B0);
            int i = pdc.t0;
            if (D) {
                TLRPC.User X1 = ce7.s1(i).X1(Long.valueOf(B0));
                if (X1 != null) {
                    str = uv2.m(0, X1.first_name, X1.last_name);
                    if (y57.R3(this.S4.k)) {
                        bic bicVar = this.G2;
                        if (bicVar != null) {
                            return bicVar.Q(uv6.p(new StringBuilder(), F0 != null ? F0.id : this.S4.e1(), ""), str, I0);
                        }
                    } else {
                        tc4.H(this.S4.K1);
                        File N = tc4.N(this.S4.k, false, true);
                        if (N != null && N.exists()) {
                            wh2 wh2Var = new wh2("image/jpeg", Uri.parse("file://" + N.getAbsolutePath()), "/photo_" + this.S4.e1());
                            wh2Var.e = str;
                            wh2Var.f = I0;
                            return new yh2(new xh2(wh2Var));
                        }
                    }
                }
                str = null;
                if (y57.R3(this.S4.k)) {
                }
            } else {
                TLRPC.Chat M0 = ce7.s1(i).M0(Long.valueOf(-B0));
                if (M0 != null) {
                    str = M0.title;
                    if (y57.R3(this.S4.k)) {
                    }
                }
                str = null;
                if (y57.R3(this.S4.k)) {
                }
            }
        }
        return null;
    }

    public final void j1(ArrayList arrayList, int i, d28 d28Var) {
        m1(null, null, null, null, null, arrayList, null, i, d28Var, null, 0L, 0L, 0L, true, null, null);
    }

    public final void j2(ArrayList arrayList) {
        boolean z;
        bic bicVar;
        y57 y57Var;
        boolean z2;
        af8 af8Var = this.f0;
        this.e0.softInputMode = 48;
        try {
            ((WindowManager) this.E.getSystemService("window")).updateViewLayout(this.h0, this.e0);
        } catch (Exception e) {
            yc4.g(e, true);
        }
        cv1 cv1Var = this.k4;
        if (cv1Var == null || cv1Var.a0 == null || cv1Var.getFragmentView() == null) {
            z = false;
        } else {
            pr1 pr1Var = this.k4.a0;
            if (pr1Var.o3) {
                pr1Var.h2();
                z2 = true;
            } else {
                z2 = false;
            }
            gl.h3(this.k4.getParentActivity(), this.c);
            this.k4.getFragmentView().requestLayout();
            z = z2;
        }
        String str = null;
        Integer valueOf = (arrayList.size() != 1 || (bicVar = this.G2) == null || bicVar.S() <= 1500 || (y57Var = this.S4) == null || !y57.K4(y57Var.k)) ? null : Integer.valueOf((int) (this.G2.S() / 1000));
        if (arrayList.size() == 1) {
            y57 y57Var2 = (y57) arrayList.get(0);
            String K = fd2.K(ce7.s1(this.U).M0(Long.valueOf(-y57.B0(y57Var2.k))), false);
            if (!TextUtils.isEmpty(K)) {
                StringBuilder sb = new StringBuilder("https://");
                uv6.u(sb, ce7.s1(this.U).N2, "/", K, "/");
                sb.append(y57Var2.e1());
                str = sb.toString();
            }
        }
        td8 td8Var = new td8(this, this.E, this.k4, arrayList, str, valueOf, af8Var, z);
        td8Var.w0(false);
        td8Var.getWindow().setSoftInputMode(48);
        gl.e3(new b48(this, td8Var, (byte) 8), 250L);
        td8Var.show();
    }

    public final void k() {
        AnimatorSet animatorSet;
        View view = this.A2;
        if (view != null) {
            view.animate().setListener(null).cancel();
            this.A2.setAlpha(0.0f);
        }
        AnimatorSet animatorSet2 = this.B2;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
            this.B2 = null;
        }
        ia8 ia8Var = this.D1;
        if (ia8Var == null || (animatorSet = ia8Var.s) == null) {
            return;
        }
        animatorSet.cancel();
        ia8Var.s = null;
        ia8Var.f = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:120:0x02df, code lost:
    
        if (r10 != null) goto L153;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final fhc k0() {
        int i;
        jp6 jp6Var;
        long j;
        MediaCodec mediaCodec = null;
        r10 = null;
        ArrayList arrayList = null;
        mediaCodec = null;
        if (!this.s1 && B0() && this.B4.q() > 0) {
            int i2 = this.d2;
            float f = i2 == 1 ? 800.0f : i2 == 11 ? 500.0f : 854.0f;
            fhc fhcVar = new fhc();
            fhcVar.a = 0L;
            fhcVar.d = 0.0f;
            fhcVar.b = Math.min(3000L, this.W4.g);
            while (true) {
                j = fhcVar.b;
                if (j <= 0 || j >= 1000) {
                    break;
                }
                fhcVar.b = j << 1;
            }
            fhcVar.e = j;
            fhcVar.f = this.d8;
            fhcVar.g = 0;
            fhcVar.o = this.f5;
            long j2 = fhcVar.b;
            fhcVar.q = (int) ((j2 / 1000.0f) * 115200.0f);
            fhcVar.r = j2;
            fhcVar.n = 30;
            fhcVar.v = j2;
            xe8 xe8Var = this.W4;
            fhcVar.A = xe8Var.d;
            String str = xe8Var.b;
            if (str != null) {
                fhcVar.B = str;
                ArrayList arrayList2 = xe8Var.f;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    arrayList = this.W4.f;
                }
                fhcVar.G = arrayList;
            } else {
                fhcVar.B = xe8Var.a;
                fhcVar.G = xe8Var.e;
            }
            fhcVar.I = true;
            int q = this.B4.q();
            int o = this.B4.o();
            jp6 jp6Var2 = this.W4.c;
            if (jp6Var2 != null) {
                int i3 = jp6Var2.k;
                if (i3 == 90 || i3 == 270) {
                    o = q;
                    q = o;
                }
                q = (int) (q * jp6Var2.e);
                o = (int) (o * jp6Var2.f);
            }
            int i4 = this.d2;
            if (i4 == 1 || i4 == 11) {
                q = o;
            }
            float f2 = q;
            float f3 = o;
            float max = Math.max(f2 / f, f3 / f);
            if (max < 1.0f) {
                max = 1.0f;
            }
            int i5 = (int) (f2 / max);
            int i6 = (int) (f3 / max);
            if (i5 % 16 != 0) {
                i5 = Math.max(1, Math.round(i5 / 16.0f)) << 4;
            }
            if (i6 % 16 != 0) {
                i6 = Math.max(1, Math.round(i6 / 16.0f)) << 4;
            }
            fhcVar.k = i5;
            fhcVar.h = i5;
            fhcVar.l = i6;
            fhcVar.i = i6;
            fhcVar.m = -1;
            fhcVar.t = true;
            fhcVar.c = 0L;
            return fhcVar;
        }
        if (!this.s1 || ((this.V4 == null && this.U4 == null) || this.e8 == 0)) {
            return null;
        }
        fhc fhcVar2 = new fhc();
        fhcVar2.a = this.r8;
        fhcVar2.b = this.s8;
        fhcVar2.d = this.t8;
        fhcVar2.e = this.u8;
        fhcVar2.f = this.d8;
        fhcVar2.g = this.g8;
        fhcVar2.h = this.h8;
        fhcVar2.i = this.i8;
        fhcVar2.m = this.l8;
        fhcVar2.o = this.d5;
        fhcVar2.p = this.e5;
        long j3 = this.x8;
        if (j3 == 0) {
            j3 = 1;
        }
        fhcVar2.q = j3;
        fhcVar2.r = this.y8;
        fhcVar2.n = this.o8;
        fhcVar2.v = (long) (this.n8 * 1000.0f);
        xe8 xe8Var2 = this.W4;
        fhcVar2.A = xe8Var2.d;
        String str2 = xe8Var2.b;
        if (str2 != null) {
            fhcVar2.B = str2;
            ArrayList arrayList3 = xe8Var2.f;
            fhcVar2.G = (arrayList3 == null || arrayList3.isEmpty()) ? null : this.W4.f;
        } else {
            fhcVar2.B = xe8Var2.a;
            ArrayList arrayList4 = xe8Var2.e;
            fhcVar2.G = (arrayList4 == null || arrayList4.isEmpty()) ? null : this.W4.e;
        }
        if (this.d2 == 1 || this.r || !(this.k1.getTag() == null || (fhcVar2.k == this.h8 && fhcVar2.l == this.i8))) {
            if (this.r || this.d2 == 1) {
                this.d8 = 1;
                S2();
            }
            fhcVar2.k = this.j8;
            fhcVar2.l = this.k8;
            if (!this.r && this.d2 != 1) {
                r5 = this.l8;
            }
            fhcVar2.m = r5;
        } else {
            fhcVar2.k = this.h8;
            fhcVar2.l = this.i8;
            fhcVar2.m = this.r ? -1 : this.m8;
        }
        jp6 jp6Var3 = this.W4.c;
        fhcVar2.H = jp6Var3;
        if (jp6Var3 != null) {
            fhcVar2.g += jp6Var3.k;
            while (true) {
                i = fhcVar2.g;
                if (i < 360) {
                    break;
                }
                fhcVar2.g = i - 360;
            }
            if (i == 90 || i == 270) {
                jp6Var = fhcVar2.H;
                jp6Var.i = (int) (fhcVar2.k * jp6Var.f);
                jp6Var.j = (int) (fhcVar2.l * jp6Var.e);
            } else {
                jp6Var = fhcVar2.H;
                jp6Var.i = (int) (fhcVar2.k * jp6Var.e);
                jp6Var.j = (int) (fhcVar2.l * jp6Var.f);
            }
            if (this.d2 == 1) {
                int i7 = jp6Var.i;
                int i8 = 800;
                if (i7 > 800) {
                    jp6Var.i = 800;
                    i7 = 800;
                }
                int i10 = jp6Var.j;
                if (i10 > 800) {
                    jp6Var.j = 800;
                } else {
                    i8 = i10;
                }
                int min = Math.min(i7, i8);
                jp6Var.j = min;
                jp6Var.i = min;
            }
            if (g11.a) {
                StringBuilder sb = new StringBuilder("original transformed w = ");
                sb.append(fhcVar2.H.i);
                sb.append(" h = ");
                sb.append(fhcVar2.H.j);
                sb.append(" r = ");
                b00.q(fhcVar2.g, sb);
            }
            jp6 jp6Var4 = fhcVar2.H;
            int i11 = jp6Var4.i;
            int i12 = jp6Var4.j;
            int[] iArr = {i11, i12};
            try {
                mediaCodec = MediaCodec.createEncoderByType("video/avc");
                MediaCodecInfo.VideoCapabilities videoCapabilities = mediaCodec.getCodecInfo().getCapabilitiesForType("video/avc").getVideoCapabilities();
                Range<Integer> supportedWidths = videoCapabilities.getSupportedWidths();
                Range<Integer> supportedHeights = videoCapabilities.getSupportedHeights();
                iArr[0] = Math.max(supportedWidths.getLower().intValue(), Math.round(i11 / 16.0f) << 4);
                iArr[1] = Math.max(supportedHeights.getLower().intValue(), Math.round(i12 / 16.0f) << 4);
            } catch (Exception unused) {
            } catch (Throwable th) {
                if (mediaCodec != null) {
                    try {
                        mediaCodec.release();
                    } catch (Exception unused2) {
                    }
                }
                throw th;
            }
            try {
                mediaCodec.release();
            } catch (Exception unused3) {
            }
            jp6 jp6Var5 = fhcVar2.H;
            jp6Var5.i = iArr[0];
            jp6Var5.j = iArr[1];
            if (g11.a) {
                StringBuilder sb2 = new StringBuilder("fixed transformed w = ");
                sb2.append(fhcVar2.H.i);
                sb2.append(" h = ");
                b00.q(fhcVar2.H.j, sb2);
            }
        }
        if (this.d2 == 1) {
            fhcVar2.c = this.A8;
            fhcVar2.j = this.m8;
        }
        fhcVar2.t = this.r || this.d2 == 1;
        return fhcVar2;
    }

    public final void k1(TLRPC.FileLocation fileLocation, io5 io5Var, ye8 ye8Var) {
        m1(null, fileLocation, io5Var, null, null, null, null, 0, ye8Var, null, 0L, 0L, 0L, true, null, null);
    }

    public final void k2(boolean z, boolean z2) {
        a6b a6bVar = this.o5;
        if (!z2) {
            a6bVar.animate().setListener(null).cancel();
            this.o5.setVisibility(z ? 0 : 8);
            this.o5.setAlpha(this.Q0.getAlpha());
            this.r5.animate().setListener(null).cancel();
            this.r5.setVisibility(z ? 0 : 8);
            this.r5.setAlpha(z ? 1.0f : 0.0f);
        } else if (z) {
            if (a6bVar.getTag() == null) {
                this.o5.animate().setListener(null).cancel();
                this.r5.animate().setListener(null).cancel();
                if (this.o5.getVisibility() != 0) {
                    this.o5.setVisibility(0);
                    this.o5.animate().alpha(1.0f).start();
                    this.r5.setVisibility(0);
                    this.r5.animate().alpha(1.0f).start();
                }
            }
        } else if (a6bVar.getTag() != null) {
            this.o5.animate().setListener(null).cancel();
            this.o5.animate().alpha(0.0f).setListener(new dg4(this.o5)).start();
            this.r5.animate().setListener(null).cancel();
            this.r5.animate().alpha(0.0f).setListener(new dg4(this.r5)).start();
        }
        this.o5.setTag(z ? r1 : null);
        boolean z3 = (!z || this.s5.o0 == 1 || this.A7) ? false : true;
        se8 se8Var = this.s5;
        if (!z2) {
            se8Var.animate().setListener(null).cancel();
            this.s5.setVisibility(z3 ? 0 : 8);
            this.s5.setAlpha(z3 ? 1.0f : 0.0f);
        } else if (z3) {
            if (se8Var.getTag() == null) {
                this.s5.animate().setListener(null).cancel();
                if (this.s5.getVisibility() != 0) {
                    this.s5.setVisibility(0);
                }
                this.s5.animate().alpha(1.0f).start();
            }
        } else if (se8Var.getTag() != null) {
            this.s5.animate().setListener(null).cancel();
            this.s5.animate().alpha(0.0f).setListener(new dg4(this.s5)).start();
        }
        this.s5.setTag(z3 ? r1 : null);
        g2(z && this.s5.o0 == 1 && !this.A7, z2);
        this.o5.setOutlineVisible(z && this.s5.o0 == 1 && this.x5.u0 && !this.u5.u0 && !this.v5.u0);
        boolean z4 = z && this.s5.o0 == 1 && !this.u5.u0 && !this.v5.u0;
        se8 se8Var2 = this.x5;
        if (!z2) {
            se8Var2.animate().setListener(null).cancel();
            this.x5.setVisibility(z4 ? 0 : 8);
            this.x5.setAlpha(z4 ? 1.0f : 0.0f);
            this.x5.setScaleX(z4 ? 1.0f : 0.8f);
            this.x5.setScaleY(z4 ? 1.0f : 0.8f);
        } else if (z4) {
            if (se8Var2.getTag() == null) {
                this.x5.animate().setListener(null).cancel();
                if (this.x5.getVisibility() != 0) {
                    this.x5.setVisibility(0);
                }
                km8.t(this.x5.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f), t43.h, 400L);
            }
        } else if (se8Var2.getTag() != null) {
            this.x5.animate().setListener(null).cancel();
            km8.t(this.x5.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new dg4(this.x5)), t43.h, 400L);
        }
        this.x5.setTag(z4 ? 1 : null);
    }

    public final void l() {
        if (this.d2 == 11) {
            se8 se8Var = this.s5;
            if (se8Var.o0 == 2) {
                se8Var.setCutOutState(true);
                g2(true, true);
                this.o5.g();
                this.f0.invalidate();
            }
        }
    }

    public final long l0() {
        ne8 ne8Var = this.g0;
        if (ne8Var != null && ne8Var.y) {
            return ne8Var.getCurrentPosition();
        }
        bic bicVar = this.G2;
        if (bicVar == null) {
            return 0L;
        }
        return bicVar.S();
    }

    public final boolean l1(y57 y57Var, cv1 cv1Var, long j, long j2, long j3, ye8 ye8Var) {
        return m1(y57Var, null, null, null, null, null, null, 0, ye8Var, cv1Var, j, j2, j3, true, null, null);
    }

    public final void l2(boolean z) {
        ne8 ne8Var;
        byte b = 1;
        Object tag = this.s3.getTag();
        if (z) {
            if (tag != null) {
                return;
            }
            if (!this.s3.s && ((ne8Var = this.g0) == null || !ne8Var.y || ne8Var.w.isEmpty())) {
                this.u3 = true;
                return;
            }
        } else if (tag == null) {
            return;
        }
        AnimatorSet animatorSet = this.t3;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.s3.setTag(z ? 1 : null);
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.t3 = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.s3, (Property<zd8, Float>) View.ALPHA, z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.s3, (Property<zd8, Float>) View.SCALE_X, z ? 1.0f : 0.5f), ObjectAnimator.ofFloat(this.s3, (Property<zd8, Float>) View.SCALE_Y, z ? 1.0f : 0.5f), ObjectAnimator.ofFloat(this.s3, (Property<zd8, Float>) View.TRANSLATION_Y, z ? 0.0f : gl.M(12.0f)));
        this.t3.setDuration(380L);
        this.t3.setInterpolator(t43.h);
        this.t3.addListener(new wd8(this, b));
        this.t3.start();
    }

    public final void m() {
        Runnable runnable = this.I2;
        if (runnable != null) {
            gl.r(runnable);
            this.I2 = null;
        }
    }

    public final TLObject m0(int i, long[] jArr) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.d7;
        if (!arrayList.isEmpty()) {
            if (i >= arrayList.size()) {
                return null;
            }
            if (jArr != null) {
                jArr[0] = ((z0a) arrayList.get(i)).b.size;
            }
            return (TLObject) arrayList.get(i);
        }
        ArrayList arrayList2 = this.Z6;
        if (!arrayList2.isEmpty()) {
            if (i >= arrayList2.size()) {
                return null;
            }
            if (jArr != null) {
                ArrayList arrayList3 = this.b7;
                if (arrayList3.get(i) != null) {
                    jArr[0] = ((Long) arrayList3.get(i)).longValue();
                }
            }
            ArrayList arrayList4 = this.a7;
            if (arrayList4.get(i) != null) {
                return ((io5) arrayList4.get(i)).f;
            }
            return null;
        }
        ArrayList arrayList5 = this.X6;
        if (arrayList5.isEmpty() || i >= arrayList5.size()) {
            return null;
        }
        y57 y57Var = (y57) arrayList5.get(i);
        TLRPC.Message message = y57Var.k;
        if (message instanceof TLRPC.TL_messageService) {
            TLRPC.MessageAction messageAction = message.action;
            if (messageAction instanceof TLRPC.TL_messageActionUserUpdatedPhoto) {
                return messageAction.newUserPhoto.photo_big;
            }
            TLRPC.PhotoSize x = tc4.x(y57Var.p0, gl.Z0(false), false, null, false);
            if (x != null) {
                if (jArr != null) {
                    long j = x.size;
                    jArr[0] = j;
                    if (j == 0) {
                        jArr[0] = -1;
                    }
                }
                return x;
            }
            if (jArr != null) {
                jArr[0] = -1;
            }
        } else {
            TLRPC.MessageMedia messageMedia = y57Var.a1;
            if (messageMedia != null) {
                TLRPC.Document document = messageMedia.document;
                if (document != null) {
                    TLRPC.PhotoSize x2 = tc4.x(document.thumbs, 90, false, null, false);
                    if (jArr != null) {
                        long j2 = x2.size;
                        jArr[0] = j2;
                        if (j2 == 0) {
                            jArr[0] = -1;
                        }
                    }
                    return x2;
                }
                TLRPC.Photo photo = messageMedia.photo;
                if (photo != null) {
                    TLRPC.PhotoSize x3 = tc4.x(photo.sizes, gl.Z0(false), false, null, true);
                    if (x3 != null) {
                        if (jArr != null) {
                            long j3 = x3.size;
                            jArr[0] = j3;
                            if (j3 == 0) {
                                jArr[0] = -1;
                            }
                        }
                        return x3;
                    }
                    if (jArr != null) {
                        jArr[0] = -1;
                    }
                }
            } else if (((y57.n1(message) instanceof TLRPC.TL_messageMediaPhoto) && y57.n1(y57Var.k).photo != null) || ((y57.n1(y57Var.k) instanceof TLRPC.TL_messageMediaWebPage) && y57.n1(y57Var.k).webpage != null)) {
                TLRPC.PhotoSize x4 = tc4.x(y57Var.p0, gl.Z0(true), false, null, true);
                if (x4 != null) {
                    if (jArr != null) {
                        long j4 = x4.size;
                        jArr[0] = j4;
                        if (j4 == 0) {
                            jArr[0] = -1;
                        }
                    }
                    return x4;
                }
                if (jArr != null) {
                    jArr[0] = -1;
                }
            } else {
                if (y57.n1(y57Var.k) instanceof TLRPC.TL_messageMediaInvoice) {
                    return ((TLRPC.TL_messageMediaInvoice) y57.n1(y57Var.k)).photo;
                }
                if (y57Var.F0() != null && y57.W2(y57Var.F0())) {
                    TLRPC.PhotoSize x5 = tc4.x(y57Var.F0().thumbs, 90, false, null, false);
                    if (jArr != null) {
                        long j5 = x5.size;
                        jArr[0] = j5;
                        if (j5 == 0) {
                            jArr[0] = -1;
                        }
                    }
                    return x5;
                }
            }
        }
        return null;
    }

    public final boolean m1(y57 y57Var, TLRPC.FileLocation fileLocation, io5 io5Var, io5 io5Var2, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, int i, ef8 ef8Var, cv1 cv1Var, long j, long j2, long j3, boolean z, bf8 bf8Var, Integer num) {
        TLRPC.Message message;
        ef8 ef8Var2;
        lt1 lt1Var;
        lt1 lt1Var2;
        lt1 lt1Var3;
        OnBackInvokedDispatcher findOnBackInvokedDispatcher;
        PhotoViewer photoViewer = this;
        if (photoViewer.E != null && !photoViewer.e && ((ef8Var != null || !photoViewer.p()) && (y57Var != null || fileLocation != null || arrayList != null || arrayList3 != null || arrayList2 != null || io5Var != null || bf8Var != null))) {
            ff8 M = ef8Var.M(y57Var, fileLocation, i, true, false);
            WindowManager windowManager = (WindowManager) photoViewer.E.getSystemService("window");
            if (photoViewer.R5) {
                try {
                    windowManager.removeView(photoViewer.h0);
                    photoViewer.a1();
                } catch (Exception unused) {
                }
            }
            try {
                WindowManager.LayoutParams layoutParams = photoViewer.e0;
                layoutParams.type = 99;
                layoutParams.flags = -2147286784;
                if ((cv1Var == null || cv1Var.h == null) && ((photoViewer.y5 == 0 || !ce7.s1(photoViewer.U).E2(photoViewer.y5)) && ((y57Var == null || (!ce7.s1(photoViewer.U).E2(y57.B0(y57Var.k)) && ((message = y57Var.k) == null || !message.noforwards))) && ((y57Var == null || !y57Var.y2()) && !photoViewer.M0(bf8Var))))) {
                    photoViewer.e0.flags &= -8193;
                    gl.g2();
                } else {
                    photoViewer.e0.flags |= TLObject.FLAG_13;
                    gl.g2();
                }
                photoViewer.e0.softInputMode = ep7.u4;
                photoViewer.h0.setFocusable(false);
                photoViewer.f0.setFocusable(false);
                windowManager.addView(photoViewer.h0, photoViewer.e0);
                Activity activity = photoViewer.E;
                if (activity instanceof LaunchActivity) {
                    ((LaunchActivity) activity).a1.add(photoViewer.t1);
                }
                byte b = 2;
                if (Build.VERSION.SDK_INT >= 33 && (findOnBackInvokedDispatcher = photoViewer.h0.findOnBackInvokedDispatcher()) != null) {
                    findOnBackInvokedDispatcher.registerOnBackInvokedCallback(0, new uo(photoViewer, b));
                }
                photoViewer.u7 = false;
                photoViewer.v2 = false;
                photoViewer.P = true;
                photoViewer.Q = false;
                photoViewer.z3 = true;
                photoViewer.E2 = false;
                photoViewer.k4 = cv1Var;
                photoViewer.s4 = num != null;
                md8 md8Var = photoViewer.h1;
                if (md8Var != null) {
                    md8Var.setImage((Bitmap) null);
                }
                photoViewer.N.c("");
                photoViewer.N.a("", false);
                cf8 cf8Var = photoViewer.O;
                if (cf8Var != null) {
                    cf8Var.b(0, 0, false);
                    photoViewer.O.d(false, false);
                }
                photoViewer.G.setTitleScrollNonFitText(false);
                hba hbaVar = photoViewer.H7;
                if (hbaVar != null) {
                    hbaVar.a();
                    photoViewer.H7 = null;
                }
                hba hbaVar2 = (hba) new ou0(ep7.f(photoViewer.U), photoViewer).b;
                hbaVar2.e(ep7.l4);
                hbaVar2.b(ep7.Z1);
                hbaVar2.b(ep7.Y1);
                hbaVar2.b(ep7.u3);
                hbaVar2.b(ep7.X1);
                hbaVar2.b(ep7.W);
                hbaVar2.b(ep7.V);
                hbaVar2.b(ep7.g3);
                hbaVar2.b(ep7.v);
                hbaVar2.b(ep7.c2);
                hbaVar2.b(ep7.b2);
                hbaVar2.b(ep7.m0);
                hbaVar2.b(ep7.y1);
                photoViewer.H7 = hbaVar2;
                photoViewer.d = ef8Var;
                photoViewer.H5 = j2;
                photoViewer.D5 = j;
                photoViewer.E5 = (cv1Var == null || (lt1Var3 = cv1Var.D0) == null || !lt1Var3.O) ? null : cv1Var.F3;
                photoViewer.F5 = (cv1Var == null || (lt1Var2 = cv1Var.D0) == null || !lt1Var2.O) ? null : cv1Var.I3;
                photoViewer.G5 = (cv1Var == null || (lt1Var = cv1Var.D0) == null || !lt1Var.O) ? false : true;
                photoViewer.C5 = j3;
                photoViewer.q1.f();
                photoViewer.i7 = bf8Var;
                photoViewer.p2 = null;
                if (photoViewer.T6 == null) {
                    photoViewer.T6 = VelocityTracker.obtain();
                }
                photoViewer.e = true;
                photoViewer.f = true;
                photoViewer.A2(false, false);
                photoViewer.m2 = !z;
                if (!z) {
                    photoViewer.t2(false, false);
                } else if (photoViewer.d2 == 1) {
                    photoViewer.C();
                    photoViewer.t2(false, false);
                } else {
                    photoViewer.t2(true, false);
                }
                photoViewer.h0.setClipChildren(false);
                photoViewer.k0.setVisibility(0);
                photoViewer.e3 = 0.0f;
                photoViewer.V2 = false;
                photoViewer.U2 = false;
                if (M != null) {
                    photoViewer.r4 = true;
                    photoViewer.m4 = (byte) 1;
                    if (y57Var != null) {
                        int i2 = y57Var.K1;
                        km m = M.o ? M.a.m() : null;
                        photoViewer.k2 = m;
                        if (m != null) {
                            if (y57.K4(y57Var.k)) {
                                ImageReceiver imageReceiver = M.a;
                                imageReceiver.u0 = false;
                                imageReceiver.x0();
                                if (MediaController.z().H(y57Var)) {
                                    photoViewer.e3 = y57Var.b0;
                                }
                                photoViewer.V2 = photoViewer.S2 == null && !tc4.H(i2).U(y57Var.F0(), true) && (photoViewer.k2.s() || !tc4.H(i2).U(y57Var.F0(), false));
                                photoViewer.k2 = null;
                            } else if (y57Var.l2().size() > 1) {
                                photoViewer.k2 = null;
                            }
                        }
                    } else if (bf8Var != null) {
                        km m2 = M.o ? M.a.m() : null;
                        photoViewer.k2 = m2;
                        if (m2 != null && bf8Var.a(i)) {
                            ImageReceiver imageReceiver2 = M.a;
                            imageReceiver2.u0 = false;
                            imageReceiver2.x0();
                            TLObject d = bf8Var.d(i);
                            TLRPC.Document document = d instanceof TLRPC.Document ? (TLRPC.Document) d : null;
                            photoViewer.V2 = photoViewer.S2 == null && document != null && !tc4.H(photoViewer.U).U(document, true) && (photoViewer.k2.s() || !tc4.H(photoViewer.U).U(document, false));
                            photoViewer.k2 = null;
                        }
                    }
                    photoViewer.d1(y57Var, fileLocation, io5Var, io5Var2, arrayList, arrayList2, arrayList3, i, M);
                    if (photoViewer.d2 == 1) {
                        photoViewer.D1.setVisibility(0);
                        photoViewer.D1.setAlpha(0.0f);
                        photoViewer.D1.setFreeform(false);
                    }
                    ImageReceiver imageReceiver3 = M.a;
                    RectF rectF = imageReceiver3.Q0;
                    float f = rectF.left;
                    float f2 = rectF.top;
                    int i3 = imageReceiver3.V;
                    km m3 = imageReceiver3.m();
                    int i4 = m3 != null ? m3.d[2] : 0;
                    if (i4 != 0) {
                        i3 = i4;
                    }
                    ClippingImageView[] b0 = photoViewer.b0(M);
                    photoViewer.l6 = 1.0f;
                    for (int i5 = 0; i5 < b0.length; i5++) {
                        ClippingImageView clippingImageView = b0[i5];
                        boolean z2 = M.r;
                        clippingImageView.O = photoViewer.j4;
                        clippingImageView.L = true;
                        clippingImageView.N = z2;
                        clippingImageView.setVisibility(0);
                        b0[i5].setRadius(M.h);
                        ClippingImageView clippingImageView2 = b0[i5];
                        int i6 = M.a.W;
                        clippingImageView2.e = i3;
                        clippingImageView2.f = i6;
                        clippingImageView2.setImageBitmap(M.e);
                    }
                    photoViewer.F0();
                    if (photoViewer.d2 == 1) {
                        photoViewer.D1.setAspectRatio(1.0f);
                    }
                    ViewGroup.LayoutParams layoutParams2 = photoViewer.i0.getLayoutParams();
                    layoutParams2.width = (int) rectF.width();
                    int height = (int) rectF.height();
                    layoutParams2.height = height;
                    if (layoutParams2.width <= 0) {
                        layoutParams2.width = 100;
                    }
                    if (height <= 0) {
                        layoutParams2.height = 100;
                    }
                    for (int i7 = 0; i7 < b0.length; i7++) {
                        if (b0.length > 1 || M.r) {
                            b0[i7].setAlpha(0.0f);
                        } else {
                            b0[i7].setAlpha(1.0f);
                        }
                        b0[i7].setPivotX(0.0f);
                        b0[i7].setPivotY(0.0f);
                        b0[i7].setScaleX(M.k);
                        b0[i7].setScaleY(M.k);
                        b0[i7].setTranslationX((rectF.left * M.k) + M.b);
                        b0[i7].setTranslationY((rectF.top * M.k) + M.c);
                        b0[i7].setLayoutParams(layoutParams2);
                    }
                    photoViewer = this;
                    photoViewer.h0.getViewTreeObserver().addOnPreDrawListener(new v(this, b0, layoutParams2, f, M, f2, ef8Var, arrayList3, num));
                } else {
                    if (arrayList3 != null && photoViewer.d2 != 3 && ((ef8Var2 = photoViewer.d) == null || !ef8Var2.P())) {
                        photoViewer.W0();
                    }
                    photoViewer.f0.setAlpha(1.0f);
                    photoViewer.d1(y57Var, fileLocation, io5Var, io5Var2, arrayList, arrayList2, arrayList3, i, M);
                    photoViewer.F0();
                    photoViewer.I1();
                    cv1 cv1Var2 = photoViewer.k4;
                    if (cv1Var2 != null) {
                        cv1Var2.h6();
                        UndoView undoView = cv1Var2.N3;
                        if (undoView != null) {
                            undoView.d(1, false);
                        }
                        photoViewer.k4.getFragmentView().invalidate();
                    }
                    photoViewer.h0.getViewTreeObserver().addOnPreDrawListener(new x(photoViewer, ef8Var, num));
                }
                AccessibilityManager accessibilityManager = (AccessibilityManager) photoViewer.E.getSystemService("accessibility");
                if (accessibilityManager.isTouchExplorationEnabled()) {
                    AccessibilityEvent obtain = AccessibilityEvent.obtain();
                    obtain.setEventType(TLObject.FLAG_14);
                    obtain.getText().add(sc6.M0(2131754804, "AccDescrPhotoViewer"));
                    accessibilityManager.sendAccessibilityEvent(obtain);
                }
                return true;
            } catch (Exception e) {
                yc4.g(e, true);
            }
        }
        return false;
    }

    public final void m2(boolean z, boolean z2) {
        FrameLayout frameLayout = this.W7;
        if (!z2) {
            frameLayout.animate().setListener(null).cancel();
            this.W7.setVisibility(z ? 0 : 8);
            this.X7.setTranslationY(0.0f);
            this.W7.setAlpha(this.Q0.getAlpha());
        } else if (z) {
            if (frameLayout.getTag() == null) {
                if (this.W7.getVisibility() != 0) {
                    this.W7.setVisibility(0);
                    this.W7.setAlpha(this.Q0.getAlpha());
                    this.X7.setTranslationY(gl.M(58.0f));
                }
                ObjectAnimator objectAnimator = this.F7;
                if (objectAnimator != null) {
                    objectAnimator.removeAllListeners();
                    this.F7.cancel();
                }
                ld8 ld8Var = this.X7;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ld8Var, (Property<ld8, Float>) View.TRANSLATION_Y, ld8Var.getTranslationY(), 0.0f);
                this.F7 = ofFloat;
                ofFloat.setDuration(220L);
                this.F7.setInterpolator(t43.f);
                this.F7.start();
            }
        } else if (frameLayout.getTag() != null) {
            ObjectAnimator objectAnimator2 = this.F7;
            if (objectAnimator2 != null) {
                objectAnimator2.removeAllListeners();
                this.F7.cancel();
            }
            ld8 ld8Var2 = this.X7;
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(ld8Var2, (Property<ld8, Float>) View.TRANSLATION_Y, ld8Var2.getTranslationY(), gl.M(58.0f));
            this.F7 = ofFloat2;
            ofFloat2.addListener(new dg4(this.W7));
            this.F7.setDuration(220L);
            this.F7.setInterpolator(t43.f);
            this.F7.start();
        }
        FrameLayout frameLayout2 = this.W7;
        if (frameLayout2 != null && frameLayout2.getVisibility() != 8) {
            this.W7.setTranslationY(this.Q0.getTranslationY() - (this.V1.getAlpha() * b00.d(46.0f, this.V1.getEditTextHeight(), 0)));
        }
        this.W7.setTag(z ? 1 : null);
    }

    public final void n() {
        TextureView textureView;
        if (this.a8 == -1 || (textureView = this.C2) == null) {
            return;
        }
        this.a8 = -1L;
        this.A2.animate().alpha(1.0f).setInterpolator(t43.j).setDuration(85L).setListener(new v5(this, textureView.getBitmap(), (byte) 29)).start();
    }

    public final boolean n1(ArrayList arrayList, int i, long j, long j2, long j3, ef8 ef8Var) {
        return m1((y57) arrayList.get(i), null, null, null, arrayList, null, null, i, ef8Var, null, j, j2, j3, true, null, null);
    }

    public final void n2() {
        bic bicVar;
        if (!this.s1 || (bicVar = this.G2) == null || bicVar.c0() || T0()) {
            return;
        }
        if (!this.r || this.d2 == 1) {
            this.G2.A0(0.0f);
        }
        this.H2 = false;
        B2();
    }

    public final void o() {
        r6 r6Var = this.B0;
        if (r6Var != null) {
            r6Var.setTranslationX(this.g2 ? -gl.M(4.0f) : 0.0f);
        }
        r7 r7Var = this.F0;
        if (r7Var != null) {
            R1(r7Var, this.g2, false);
        }
        boolean z = this.f2;
        if (z && this.J == null) {
            jl0 c = this.Z.c(this.H, null, false);
            c.q(awd.i(this.w2));
            c.s(gl.M(20.0f));
            c.r(gl.M(7.0f));
            int M = gl.M(54.0f);
            int M2 = gl.M(54.0f);
            Matrix matrix = uk0.a;
            this.J = new tk0(M, M2, c);
        }
        ImageView imageView = this.H;
        if (z) {
            g1f.a(imageView);
            this.H.setBackground(this.J);
        } else {
            imageView.setStateListAnimator(null);
            this.H.setBackground(this.I);
        }
    }

    public final String o0(int i) {
        TLRPC.WebDocument webDocument;
        TLRPC.PhotoSize x;
        TLRPC.PhotoSize x2;
        TLRPC.PhotoSize x3;
        if (i >= 0) {
            ArrayList arrayList = this.d7;
            if (arrayList.isEmpty()) {
                ArrayList arrayList2 = this.Z6;
                boolean isEmpty = arrayList2.isEmpty();
                ArrayList arrayList3 = this.X6;
                if (isEmpty && arrayList3.isEmpty()) {
                    ArrayList arrayList4 = this.f7;
                    if (arrayList4.isEmpty()) {
                        bf8 bf8Var = this.i7;
                        if (bf8Var != null) {
                            return bf8Var.c(i);
                        }
                    } else if (i < arrayList4.size()) {
                        Object obj = arrayList4.get(i);
                        if (obj instanceof vp6) {
                            vp6 vp6Var = (vp6) obj;
                            TLRPC.PhotoSize photoSize = vp6Var.L;
                            if (photoSize != null) {
                                return tc4.s(null, photoSize);
                            }
                            TLRPC.Document document = vp6Var.J;
                            if (document != null) {
                                return tc4.s(null, document);
                            }
                            return Utilities.a(vp6Var.C) + "." + ho5.x(vp6Var.C, "jpg");
                        }
                        if (obj instanceof TLRPC.BotInlineResult) {
                            TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj;
                            TLRPC.Document document2 = botInlineResult.document;
                            if (document2 != null) {
                                return tc4.s(null, document2);
                            }
                            TLRPC.Photo photo = botInlineResult.photo;
                            if (photo != null) {
                                return tc4.s(null, tc4.x(photo.sizes, gl.Z0(false), false, null, false));
                            }
                            if (botInlineResult.content instanceof TLRPC.TL_webDocument) {
                                StringBuilder sb = new StringBuilder();
                                sb.append(Utilities.a(botInlineResult.content.url));
                                sb.append(".");
                                TLRPC.WebDocument webDocument2 = botInlineResult.content;
                                sb.append(ho5.x(webDocument2.url, tc4.I(webDocument2.mime_type)));
                                return sb.toString();
                            }
                        }
                    }
                } else if (arrayList2.isEmpty()) {
                    if (i < arrayList3.size()) {
                        TLRPC.Message message = ((y57) arrayList3.get(i)).k;
                        Pattern pattern = tc4.J;
                        if (message == null) {
                            return "";
                        }
                        if (message instanceof TLRPC.TL_messageService) {
                            TLRPC.Photo photo2 = message.action.photo;
                            if (photo2 == null) {
                                return "";
                            }
                            ArrayList<TLRPC.PhotoSize> arrayList5 = photo2.sizes;
                            return (arrayList5.size() <= 0 || (x3 = tc4.x(arrayList5, gl.Z0(false), false, null, false)) == null) ? "" : tc4.s(null, x3);
                        }
                        if (y57.n1(message) instanceof TLRPC.TL_messageMediaDocument) {
                            return tc4.s(null, y57.n1(message).document);
                        }
                        if (y57.n1(message) instanceof TLRPC.TL_messageMediaPhoto) {
                            ArrayList<TLRPC.PhotoSize> arrayList6 = y57.n1(message).photo.sizes;
                            return (arrayList6.size() <= 0 || (x2 = tc4.x(arrayList6, gl.Z0(true), false, null, true)) == null) ? "" : tc4.s(null, x2);
                        }
                        if (y57.n1(message) instanceof TLRPC.TL_messageMediaWebPage) {
                            if (y57.n1(message).webpage.document != null) {
                                return tc4.s(null, y57.n1(message).webpage.document);
                            }
                            if (y57.n1(message).webpage.photo == null) {
                                return "";
                            }
                            ArrayList<TLRPC.PhotoSize> arrayList7 = y57.n1(message).webpage.photo.sizes;
                            return (arrayList7.size() <= 0 || (x = tc4.x(arrayList7, gl.Z0(false), false, null, false)) == null) ? "" : tc4.s(null, x);
                        }
                        if (!(y57.n1(message) instanceof TLRPC.TL_messageMediaInvoice) || (webDocument = ((TLRPC.TL_messageMediaInvoice) y57.n1(message)).webPhoto) == null) {
                            return "";
                        }
                        return Utilities.a(webDocument.url) + "." + ho5.x(webDocument.url, tc4.I(webDocument.mime_type));
                    }
                } else if (i < arrayList2.size()) {
                    io5 io5Var = (io5) arrayList2.get(i);
                    io5 io5Var2 = (io5) this.a7.get(i);
                    if (io5Var != null) {
                        if (io5Var2 == null || io5Var2 == io5Var) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(io5Var.f.volume_id);
                            sb2.append("_");
                            return ck9.l(sb2, io5Var.f.local_id, ".jpg");
                        }
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(io5Var2.f.volume_id);
                        sb3.append("_");
                        return ck9.l(sb3, io5Var2.f.local_id, ".mp4");
                    }
                }
            } else if (i < arrayList.size()) {
                z0a z0aVar = (z0a) arrayList.get(i);
                StringBuilder sb4 = new StringBuilder();
                sb4.append(z0aVar.b.dc_id);
                sb4.append("_");
                return uv6.p(sb4, z0aVar.b.id, ".jpg");
            }
        }
        return null;
    }

    public final void o1(ArrayList arrayList, int i, int i2, boolean z, ef8 ef8Var, cv1 cv1Var) {
        hn hnVar;
        int i3 = i2;
        this.i2 = z;
        mi3 mi3Var = this.T0;
        if (mi3Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) mi3Var.getLayoutParams();
            if (i3 == 4 || i3 == 5) {
                this.T0.setResourceId(R.drawable.send_plane_24);
                layoutParams.bottomMargin = gl.M(1.0f);
            } else if (i3 == 13 || i3 == 14 || i3 == 1 || i3 == 3 || i3 == 10 || i3 == 11) {
                this.T0.setResourceId(R.drawable.floating_check);
                this.T0.setPadding(0, gl.M(1.0f), 0, 0);
                layoutParams.bottomMargin = gl.M(1.0f);
            } else {
                this.T0.setResourceId(R.drawable.send_plane_24);
                layoutParams.bottomMargin = gl.M(1.0f);
            }
            this.T0.setLayoutParams(layoutParams);
        }
        if (i3 != 11 && this.o5 != null) {
            this.A7 = false;
            ImageView imageView = this.d1;
            if (imageView != null) {
                imageView.setAlpha(1.0f);
            }
            se8 se8Var = this.x5;
            if (se8Var != null) {
                se8Var.m(false, false);
            }
            this.o5.c();
            ArrayList arrayList2 = this.q5;
            if (arrayList2 != null) {
                arrayList2.clear();
            }
        }
        boolean z2 = this.e;
        BackgroundDrawable backgroundDrawable = this.M0;
        if (z2 && this.d2 != i3 && i3 == 1) {
            this.d2 = i3;
            this.v2 = false;
            this.N.c("");
            this.N.a("", false);
            this.d = ef8Var;
            this.H5 = 0L;
            this.D5 = 0L;
            this.q1.f();
            this.i7 = null;
            if (this.T6 == null) {
                this.T6 = VelocityTracker.obtain();
            }
            this.e = true;
            this.f = true;
            A2(false, false);
            this.m2 = false;
            C();
            t2(false, false);
            this.e3 = 0.0f;
            this.V2 = false;
            this.U2 = false;
            W0();
            backgroundDrawable.setAlpha(ep7.d4);
            this.f0.setAlpha(1.0f);
            d1(null, null, null, null, null, null, arrayList, i, null);
            F0();
            I1();
            return;
        }
        if (!z2 || this.d2 == i3 || i3 != 11) {
            this.d2 = i3;
            if (i3 == 12) {
                this.d2 = 0;
                this.e2 = true;
                i3 = 0;
            }
            boolean z3 = i3 == 14;
            this.g2 = z3;
            if (i3 == 13 || z3) {
                this.d2 = 0;
                this.f2 = true;
            }
            this.a.a(z3, false);
            if (this.d2 == 11) {
                this.k0.setBackgroundColor(-16777216);
            }
            df8 df8Var = this.N;
            if (df8Var != null && (hnVar = df8Var.d) != null) {
                hnVar.setVisibility(this.f2 ? 8 : 0);
            }
            m1(null, null, null, null, null, null, arrayList, i, ef8Var, cv1Var, 0L, 0L, 0L, true, null, null);
            return;
        }
        this.d2 = i3;
        this.v2 = false;
        this.N.c("");
        this.N.a("", false);
        this.d = ef8Var;
        this.H5 = 0L;
        this.D5 = 0L;
        this.q1.f();
        this.i7 = null;
        if (this.T6 == null) {
            this.T6 = VelocityTracker.obtain();
        }
        this.e = true;
        this.f = true;
        A2(false, false);
        this.e3 = 0.0f;
        this.V2 = false;
        this.U2 = false;
        W0();
        backgroundDrawable.setAlpha(ep7.d4);
        this.f0.setAlpha(1.0f);
        d1(null, null, null, null, null, null, arrayList, i, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:501:0x0088, code lost:
    
        if (r37.d2 == 11) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0273, code lost:
    
        if (r3 == 1) goto L167;
     */
    /* JADX WARN: Removed duplicated region for block: B:108:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0402  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o2(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        String str;
        tp6 tp6Var;
        int i7;
        Bitmap decodeFile;
        Bitmap bitmap;
        int i8;
        int i10;
        byte b;
        nz7 nz7Var;
        bhc bhcVar;
        jp6 jp6Var;
        int i11;
        boolean z;
        byte b2;
        int i12;
        int i13;
        int i14;
        boolean z2;
        float min;
        float f;
        jp6 jp6Var2;
        int i15;
        if (this.t4 != i) {
            boolean z3 = this.s1;
            if (z3) {
                kd8[] kd8VarArr = this.X0;
                if (kd8VarArr[0].h != 3 && !z3 && (this.B4.n() == null || kd8VarArr[0].h != -1)) {
                    return;
                }
            }
            if (this.p6 == null && this.o6 == null && !K0()) {
                ef8 ef8Var = this.d;
                if (ef8Var != null && (this.t4 == 0 || i == 0)) {
                    ef8Var.j();
                }
                this.h0.setClipChildren(i == 2);
                int i16 = 2130706432;
                int color = this.k0.getBackground() instanceof ColorDrawable ? ((ColorDrawable) this.k0.getBackground()).getColor() : 2130706432;
                if (i == 1) {
                    i16 = -872415232;
                } else {
                    if (i != 3) {
                        if (i == 0 && this.R4 && this.h7 == null) {
                            i16 = this.d2 == 11 ? 1711276032 : 0;
                        }
                    }
                    i16 = -16777216;
                }
                f2(this.Q4 && this.h7 == null && i == 0, true);
                k2((i == 0 || i == 4 || (i == 3 && this.A7)) && this.d2 == 11, true);
                this.k0.setVisibility(i != 2 ? 0 : 4);
                this.n6 = i;
                if (this.t4 == 0) {
                    cf8 cf8Var = this.O;
                    this.w7 = cf8Var != null && cf8Var.isShown();
                }
                cf8 cf8Var2 = this.O;
                if (cf8Var2 != null) {
                    cf8Var2.d(i == 0 && this.w7, true);
                }
                xe8 xe8Var = this.W4;
                d43 d43Var = this.E1;
                if (i == 0) {
                    Bitmap n = this.B4.n();
                    he8 he8Var = this.M1;
                    if (he8Var != null) {
                        he8Var.setDrawShadow(false);
                    }
                    byte b3 = this.t4;
                    if (b3 == 4 || b3 == 5) {
                        this.m6 = System.currentTimeMillis();
                        float f2 = this.X5;
                        this.h6 = f2;
                        this.c6 = f2;
                        float f3 = this.W5;
                        this.g6 = f3;
                        this.b6 = f3;
                        float f4 = this.a6;
                        this.j6 = f4;
                        this.e6 = f4;
                        this.f6 = 0.0f;
                        float f5 = this.Z5;
                        this.i6 = f5;
                        this.d6 = f5;
                    } else if (n != null) {
                        int q = this.B4.q();
                        int o = this.B4.o();
                        byte b4 = this.t4;
                        if (b4 == 3) {
                            if (this.d2 == 1) {
                                int i17 = d43Var.i;
                                if (i17 == 90 || i17 == 270) {
                                    o = q;
                                    q = o;
                                }
                            } else {
                                jp6 jp6Var3 = xe8Var.c;
                                if (jp6Var3 != null) {
                                    int i18 = jp6Var3.k;
                                    if (i18 == 90 || i18 == 270) {
                                        o = q;
                                        q = o;
                                    }
                                    q = (int) (q * jp6Var3.e);
                                    o = (int) (o * jp6Var3.f);
                                }
                            }
                            float f6 = q;
                            float f7 = o;
                            float min2 = Math.min(h0(0) / f6, e0(0, false) / f7);
                            f = Math.min(h0(3) / f6, e0(3, false) / f7);
                            min = min2;
                            z2 = false;
                        } else {
                            if (b4 != 1 && (jp6Var2 = xe8Var.c) != null && ((i15 = jp6Var2.k) == 90 || i15 == 270)) {
                                float f8 = o;
                                float g0 = g0() / f8;
                                float f10 = q;
                                if (g0 * f10 > f0()) {
                                    g0 = f0() / f10;
                                }
                                this.Z5 = 1.0f / (g0 / Math.min(g0() / f10, f0() / f8));
                            } else if (this.d2 == 1 && ((i13 = d43Var.i) == 90 || i13 == 270)) {
                                float f11 = o;
                                float g02 = g0() / f11;
                                float f12 = q;
                                if (g02 * f12 > f0()) {
                                    g02 = f0() / f12;
                                }
                                this.Z5 = 1.0f / ((((d43Var.f / d43Var.l) * g02) / Math.min(g0() / f12, f0() / f11)) / d43Var.m);
                            }
                            jp6 jp6Var4 = xe8Var.c;
                            if (jp6Var4 != null) {
                                int i19 = jp6Var4.k;
                                if (i19 == 90 || i19 == 270) {
                                    o = q;
                                    q = o;
                                }
                                q = (int) (q * jp6Var4.e);
                                o = (int) (o * jp6Var4.f);
                            } else if (this.d2 == 1 && ((i14 = d43Var.i) == 90 || i14 == 270)) {
                                o = q;
                                q = o;
                            }
                            float f13 = q;
                            float f14 = o;
                            float min3 = Math.min(g0() / f13, f0() / f14);
                            if (this.d2 == 1) {
                                int i20 = d43Var.i;
                                min = i0(i20 == 90 || i20 == 270);
                                f = min3;
                                z2 = false;
                            } else {
                                z2 = false;
                                min = Math.min(h0(0) / f13, e0(0, false) / f14);
                                f = min3;
                            }
                        }
                        if (this.t4 == 4) {
                            this.u5.m(z2, true);
                            this.v5.m(z2, true);
                        }
                        if (this.d2 == 11) {
                            byte b5 = this.t4;
                            byte b6 = (b5 == 3 || b5 == 2) ? (byte) 1 : (byte) 1;
                            this.m6 = System.currentTimeMillis();
                            this.b6 = this.g6;
                            byte b7 = this.t4;
                            if (b7 == b6) {
                                this.c6 = this.h6 + gl.M(56.0f);
                            } else if (b7 == 3) {
                                float M = this.h6 + gl.M(44.0f);
                                this.c6 = M;
                                if (this.M1 != null) {
                                    float additionalTop = M - (r4.getAdditionalTop() / 2.0f);
                                    this.c6 = additionalTop;
                                    this.c6 = (this.M1.getAdditionalBottom() / 2.0f) + additionalTop;
                                }
                            } else if (b7 == 2) {
                                this.c6 = this.h6 + gl.M(93.0f);
                            }
                            if (!this.s) {
                                this.c6 -= gl.m / 2;
                            }
                            this.d6 = (min / f) * this.i6;
                            this.e6 = this.j6;
                            this.f6 = 0.0f;
                            this.m6 = System.currentTimeMillis();
                            this.Q6 = true;
                        }
                        this.d6 = y1() * (min / f);
                        this.b6 = 0.0f;
                        this.W5 = (r0() / 2) - (w0() / 2);
                        int i21 = this.d2;
                        byte b8 = this.t4;
                        if (i21 != 1) {
                            if (b8 == 1) {
                                this.c6 = gl.M(56.0f);
                            } else if (b8 == 2) {
                                this.c6 = gl.M(93.0f);
                            } else if (b8 == 3) {
                                float M2 = gl.M(44.0f);
                                this.c6 = M2;
                                if (this.M1 != null) {
                                    float additionalTop2 = M2 - (r4.getAdditionalTop() / 2.0f);
                                    this.c6 = additionalTop2;
                                    this.c6 = (this.M1.getAdditionalBottom() / 2.0f) + additionalTop2;
                                }
                            }
                            if (!this.s) {
                                this.c6 -= gl.m / 2;
                            }
                        } else if (b8 == 2) {
                            this.c6 = gl.M(36.0f);
                        } else if (b8 == 3) {
                            float f15 = -gl.M(12.0f);
                            this.c6 = f15;
                            if (this.M1 != null) {
                                this.c6 = f15 - (r4.getAdditionalTop() / 2.0f);
                            }
                        }
                        this.m6 = System.currentTimeMillis();
                        this.Q6 = true;
                    } else {
                        z = false;
                        this.u2 = z;
                        this.o6 = new AnimatorSet();
                        ArrayList arrayList = new ArrayList(4);
                        b2 = this.t4;
                        byte b9 = 1;
                        if (b2 != 1) {
                            arrayList.add(ObjectAnimator.ofFloat(this.V0, (Property<wa2, Float>) View.TRANSLATION_Y, gl.M(48.0f)));
                            arrayList.add(ObjectAnimator.ofFloat(this, rn.g, 0.0f, 1.0f));
                            arrayList.add(ObjectAnimator.ofFloat(this.D1, (Property<ia8, Float>) View.ALPHA, 0.0f));
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                            ofFloat.addUpdateListener(new wb8(this, b9));
                            arrayList.add(ofFloat);
                            i12 = 2;
                        } else {
                            byte b10 = 2;
                            if (b2 == 2) {
                                this.J1.b();
                                arrayList.add(ObjectAnimator.ofFloat(this.J1.getToolsView(), (Property<FrameLayout, Float>) View.TRANSLATION_Y, gl.M(186.0f)));
                                ta8 curveControl = this.J1.getCurveControl();
                                Property property = View.ALPHA;
                                arrayList.add(ObjectAnimator.ofFloat(curveControl, (Property<ta8, Float>) property, 0.0f));
                                arrayList.add(ObjectAnimator.ofFloat(this.J1.getBlurControl(), (Property<ra8, Float>) property, 0.0f));
                                i12 = 2;
                                arrayList.add(ObjectAnimator.ofFloat(this, rn.g, 0.0f, 1.0f));
                            } else {
                                if (b2 == 3) {
                                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.M1.getOffsetTranslationY(), gl.M(126.0f));
                                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, -gl.M(12.0f));
                                    ofFloat2.addUpdateListener(new wb8(this, b10));
                                    ofFloat3.addUpdateListener(new wb8(this, (byte) 3));
                                    this.x4.c();
                                    this.f0.invalidate();
                                    this.M1.C0();
                                    arrayList.add(ofFloat2);
                                    arrayList.add(ofFloat3);
                                    arrayList.add(ObjectAnimator.ofFloat(this, rn.g, 0.0f, 1.0f));
                                    this.M1.o0(true);
                                } else if (b2 == 4) {
                                    arrayList.add(ObjectAnimator.ofFloat(this.O1.r, (Property<FrameLayout, Float>) View.TRANSLATION_Y, gl.M(18.0f)));
                                    FrameLayout frameLayout = this.O1.r;
                                    Property property2 = View.ALPHA;
                                    arrayList.add(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property2, 0.0f));
                                    arrayList.add(ObjectAnimator.ofFloat(this.O1.x, (Property<dz7, Float>) View.TRANSLATION_X, gl.M(-18.0f)));
                                    arrayList.add(ObjectAnimator.ofFloat(this.O1.x, (Property<dz7, Float>) property2, 0.0f));
                                } else if (b2 == 5) {
                                    this.p5.setVisibility(0);
                                    i12 = 2;
                                    arrayList.add(ObjectAnimator.ofFloat(this.p5, (Property<lf8, Float>) View.ALPHA, 1.0f, 0.0f));
                                }
                                i12 = 2;
                            }
                        }
                        View view = this.k0;
                        ArgbEvaluator argbEvaluator = new ArgbEvaluator();
                        Integer valueOf = Integer.valueOf(color);
                        Integer valueOf2 = Integer.valueOf(i16);
                        Object[] objArr = new Object[i12];
                        objArr[0] = valueOf;
                        objArr[1] = valueOf2;
                        arrayList.add(ObjectAnimator.ofObject(view, "backgroundColor", argbEvaluator, objArr));
                        this.o6.playTogether(arrayList);
                        this.o6.setDuration(200L);
                        this.o6.addListener(new s(this, i));
                        this.o6.start();
                    }
                    z = false;
                    this.u2 = z;
                    this.o6 = new AnimatorSet();
                    ArrayList arrayList2 = new ArrayList(4);
                    b2 = this.t4;
                    byte b92 = 1;
                    if (b2 != 1) {
                    }
                    View view2 = this.k0;
                    ArgbEvaluator argbEvaluator2 = new ArgbEvaluator();
                    Integer valueOf3 = Integer.valueOf(color);
                    Integer valueOf22 = Integer.valueOf(i16);
                    Object[] objArr2 = new Object[i12];
                    objArr2[0] = valueOf3;
                    objArr2[1] = valueOf22;
                    arrayList2.add(ObjectAnimator.ofObject(view2, "backgroundColor", argbEvaluator2, objArr2));
                    this.o6.playTogether(arrayList2);
                    this.o6.setDuration(200L);
                    this.o6.addListener(new s(this, i));
                    this.o6.start();
                } else {
                    if (i == 1) {
                        n2();
                        C();
                        this.J2 = d43Var.a;
                        this.K2 = d43Var.b;
                        this.L2 = d43Var.c;
                        this.O2 = d43Var.f;
                        this.P2 = d43Var.g;
                        this.R2 = d43Var.i;
                        this.M2 = d43Var.j;
                        this.N2 = d43Var.k;
                        this.Q2 = d43Var.h;
                        CropAreaView cropAreaView = this.D1.b.a;
                        cropAreaView.f(true, false);
                        cropAreaView.setDimVisibility(true);
                        cropAreaView.invalidate();
                        ((TextView) this.V0.b).setText(sc6.L0(2131751656));
                        nrb.X((TextView) this.V0.b, pqb.qg, this.w2);
                        this.p6 = new AnimatorSet();
                        ArrayList arrayList3 = new ArrayList();
                        jo0 jo0Var = this.Q0;
                        Property property3 = View.TRANSLATION_Y;
                        arrayList3.add(ObjectAnimator.ofFloat(jo0Var, (Property<jo0, Float>) property3, 0.0f, this.V1.getEditTextHeight() + jo0Var.getHeight() + (this.s1 ? gl.M(58.0f) : 0)));
                        jo0 jo0Var2 = this.Q0;
                        Property property4 = View.ALPHA;
                        arrayList3.add(ObjectAnimator.ofFloat(jo0Var2, (Property<jo0, Float>) property4, 0.0f));
                        a6b a6bVar = this.o5;
                        if (a6bVar != null) {
                            arrayList3.add(ObjectAnimator.ofFloat(a6bVar, (Property<a6b, Float>) property4, 0.0f));
                        }
                        qd8 qd8Var = this.r5;
                        if (qd8Var != null) {
                            arrayList3.add(ObjectAnimator.ofFloat(qd8Var, (Property<qd8, Float>) property4, 0.0f));
                        }
                        arrayList3.add(ObjectAnimator.ofFloat(this.T0, (Property<mi3, Float>) property3, 0.0f, gl.M(this.s1 ? 154.0f : 96.0f)));
                        arrayList3.add(ObjectAnimator.ofFloat(this.G, (Property<x10, Float>) property3, 0.0f, -r4.getHeight()));
                        arrayList3.add(ObjectAnimator.ofObject(this.k0, "backgroundColor", new ArgbEvaluator(), Integer.valueOf(color), Integer.valueOf(i16)));
                        if (this.j2) {
                            arrayList3.add(ObjectAnimator.ofFloat(this.R1, (Property<we8, Float>) property3, 0.0f, gl.M(this.s1 ? 154.0f : 96.0f)));
                        }
                        int i22 = this.d2;
                        if (i22 == 0 || i22 == 4) {
                            i11 = 2;
                            arrayList3.add(ObjectAnimator.ofFloat(this.O0, (Property<CheckBox, Float>) property4, 1.0f, 0.0f));
                            arrayList3.add(ObjectAnimator.ofFloat(this.P0, (Property<CounterView, Float>) property4, 1.0f, 0.0f));
                        } else {
                            i11 = 2;
                        }
                        if (this.p1.getVisibility() == 0) {
                            float[] fArr = new float[i11];
                            // fill-array-data instruction
                            fArr[0] = 1.0f;
                            fArr[1] = 0.0f;
                            arrayList3.add(ObjectAnimator.ofFloat(this.p1, (Property<jf8, Float>) property4, fArr));
                        }
                        if (this.f1.getTag() != null) {
                            float[] fArr2 = new float[i11];
                            // fill-array-data instruction
                            fArr2[0] = 1.0f;
                            fArr2[1] = 0.0f;
                            arrayList3.add(ObjectAnimator.ofFloat(this.f1, (Property<c7, Float>) property4, fArr2));
                        }
                        if (this.g1.getTag() != null) {
                            float[] fArr3 = new float[i11];
                            // fill-array-data instruction
                            fArr3[0] = 1.0f;
                            fArr3[1] = 0.0f;
                            arrayList3.add(ObjectAnimator.ofFloat(this.g1, (Property<wa6, Float>) property4, fArr3));
                        }
                        if (this.h1.getTag() != null) {
                            float[] fArr4 = new float[i11];
                            // fill-array-data instruction
                            fArr4[0] = 1.0f;
                            fArr4[1] = 0.0f;
                            arrayList3.add(ObjectAnimator.ofFloat(this.h1, (Property<md8, Float>) property4, fArr4));
                        }
                        View view3 = this.k0;
                        if (view3 != null) {
                            arrayList3.add(ObjectAnimator.ofFloat(view3, (Property<View, Float>) property4, 1.0f));
                        }
                        this.p6.playTogether(arrayList3);
                        this.p6.setDuration(200L);
                        this.p6.addListener(new t(this, i));
                        this.p6.start();
                    } else {
                        ArrayList arrayList4 = this.f7;
                        if (i == 2) {
                            boolean z4 = (!this.s1 || this.C2 == null || (this.I4 && U0())) ? false : true;
                            if (z4) {
                                n2();
                            }
                            if (this.J1 == null) {
                                if (arrayList4.isEmpty()) {
                                    str = null;
                                    tp6Var = null;
                                    i7 = 0;
                                } else {
                                    Object obj = arrayList4.get(this.O4);
                                    i7 = obj instanceof rp6 ? ((rp6) obj).J : 0;
                                    kp6 kp6Var = (kp6) obj;
                                    tp6 tp6Var2 = kp6Var.o;
                                    str = kp6Var.a();
                                    tp6Var = tp6Var2;
                                }
                                if (z4) {
                                    i8 = i7;
                                    bitmap = null;
                                } else {
                                    if (tp6Var == null) {
                                        a6b a6bVar2 = this.o5;
                                        decodeFile = a6bVar2.M ? a6bVar2.getSourceBitmap() : this.B4.n();
                                        i7 = this.B4.V;
                                    } else {
                                        decodeFile = BitmapFactory.decodeFile(str);
                                    }
                                    bitmap = decodeFile;
                                    i8 = i7;
                                }
                                if (this.d2 == 1) {
                                    i10 = 1;
                                } else if (z4 || (b = this.v4) == 2) {
                                    i10 = 2;
                                } else {
                                    i10 = b == 1 ? 1 : 0;
                                }
                                Bitmap segmentedDarkMaskImage = this.o5.getSegmentedDarkMaskImage();
                                Activity activity = this.E;
                                if (z4) {
                                    bhcVar = (bhc) this.C2;
                                    nz7Var = null;
                                } else {
                                    nz7Var = this.x4;
                                    bhcVar = null;
                                }
                                ab8 ab8Var = new ab8(activity, bhcVar, bitmap, segmentedDarkMaskImage, i8, tp6Var, nz7Var, i10, !z4 && (((jp6Var = xe8Var.c) != null && jp6Var.l) || d43Var.h), true, null, this.w2);
                                this.J1 = ab8Var;
                                this.f0.addView(ab8Var, que.c(-1.0f, -1));
                                this.J1.getDoneTextView().setOnClickListener(new zb8(this, (byte) 0));
                                this.J1.getCancelTextView().setOnClickListener(new zb8(this, (byte) 1));
                                this.J1.getToolsView().setTranslationY(gl.M(186.0f));
                            }
                            this.p6 = new AnimatorSet();
                            ArrayList arrayList5 = new ArrayList();
                            jo0 jo0Var3 = this.Q0;
                            Property property5 = View.TRANSLATION_Y;
                            arrayList5.add(ObjectAnimator.ofFloat(jo0Var3, (Property<jo0, Float>) property5, 0.0f, this.V1.getEditTextHeight() + jo0Var3.getHeight() + (this.s1 ? gl.M(58.0f) : 0)));
                            jo0 jo0Var4 = this.Q0;
                            Property property6 = View.ALPHA;
                            arrayList5.add(ObjectAnimator.ofFloat(jo0Var4, (Property<jo0, Float>) property6, 0.0f));
                            a6b a6bVar3 = this.o5;
                            if (a6bVar3 != null) {
                                arrayList5.add(ObjectAnimator.ofFloat(a6bVar3, (Property<a6b, Float>) property6, 0.0f));
                            }
                            qd8 qd8Var2 = this.r5;
                            if (qd8Var2 != null) {
                                arrayList5.add(ObjectAnimator.ofFloat(qd8Var2, (Property<qd8, Float>) property6, 0.0f));
                            }
                            arrayList5.add(ObjectAnimator.ofFloat(this.T0, (Property<mi3, Float>) property5, 0.0f, gl.M(this.s1 ? 154.0f : 96.0f)));
                            arrayList5.add(ObjectAnimator.ofFloat(this.G, (Property<x10, Float>) property5, 0.0f, -r4.getHeight()));
                            int i23 = this.d2;
                            if (i23 == 0 || i23 == 4) {
                                arrayList5.add(ObjectAnimator.ofFloat(this.O0, (Property<CheckBox, Float>) property6, 1.0f, 0.0f));
                                arrayList5.add(ObjectAnimator.ofFloat(this.P0, (Property<CounterView, Float>) property6, 1.0f, 0.0f));
                            } else if (i23 == 1) {
                                arrayList5.add(ObjectAnimator.ofFloat(this.D1, (Property<ia8, Float>) property6, 1.0f, 0.0f));
                            }
                            if (this.p1.getVisibility() == 0) {
                                arrayList5.add(ObjectAnimator.ofFloat(this.p1, (Property<jf8, Float>) property6, 1.0f, 0.0f));
                            }
                            if (this.f1.getTag() != null) {
                                arrayList5.add(ObjectAnimator.ofFloat(this.f1, (Property<c7, Float>) property6, 1.0f, 0.0f));
                            }
                            if (this.g1.getTag() != null) {
                                arrayList5.add(ObjectAnimator.ofFloat(this.g1, (Property<wa6, Float>) property6, 1.0f, 0.0f));
                            }
                            if (this.h1.getTag() != null) {
                                arrayList5.add(ObjectAnimator.ofFloat(this.h1, (Property<md8, Float>) property6, 1.0f, 0.0f));
                            }
                            arrayList5.add(ObjectAnimator.ofObject(this.k0, "backgroundColor", new ArgbEvaluator(), Integer.valueOf(color), Integer.valueOf(i16)));
                            this.p6.playTogether(arrayList5);
                            this.p6.setDuration(200L);
                            this.p6.addListener(new u(this, i));
                            this.p6.start();
                        } else if (i == 3) {
                            n2();
                            F();
                            this.p6 = new AnimatorSet();
                            ArrayList arrayList6 = new ArrayList();
                            jo0 jo0Var5 = this.Q0;
                            Property property7 = View.TRANSLATION_Y;
                            arrayList6.add(ObjectAnimator.ofFloat(jo0Var5, (Property<jo0, Float>) property7, this.V1.getEditTextHeight() + jo0Var5.getHeight() + (this.s1 ? gl.M(58.0f) : 0)));
                            jo0 jo0Var6 = this.Q0;
                            Property property8 = View.ALPHA;
                            arrayList6.add(ObjectAnimator.ofFloat(jo0Var6, (Property<jo0, Float>) property8, 0.0f));
                            a6b a6bVar4 = this.o5;
                            if (a6bVar4 != null) {
                                arrayList6.add(ObjectAnimator.ofFloat(a6bVar4, (Property<a6b, Float>) property8, this.A7 ? 1.0f : 0.0f));
                            }
                            qd8 qd8Var3 = this.r5;
                            if (qd8Var3 != null) {
                                arrayList6.add(ObjectAnimator.ofFloat(qd8Var3, (Property<qd8, Float>) property8, this.A7 ? 1.0f : 0.0f));
                            }
                            arrayList6.add(ObjectAnimator.ofFloat(this.T0, (Property<mi3, Float>) property7, gl.M(this.s1 ? 154.0f : 96.0f)));
                            arrayList6.add(ObjectAnimator.ofFloat(this.G, (Property<x10, Float>) property7, -r3.getHeight()));
                            arrayList6.add(ObjectAnimator.ofObject(this.k0, "backgroundColor", new ArgbEvaluator(), Integer.valueOf(color), Integer.valueOf(i16)));
                            if (this.j2) {
                                i5 = 1;
                                arrayList6.add(ObjectAnimator.ofFloat(this.R1, (Property<we8, Float>) property7, gl.M(this.s1 ? 154.0f : 96.0f)));
                            } else {
                                i5 = 1;
                            }
                            int i24 = this.d2;
                            if (i24 == 0 || i24 == 4) {
                                i6 = 2;
                                arrayList6.add(ObjectAnimator.ofFloat(this.O0, (Property<CheckBox, Float>) property8, 1.0f, 0.0f));
                                arrayList6.add(ObjectAnimator.ofFloat(this.P0, (Property<CounterView, Float>) property8, 1.0f, 0.0f));
                            } else if (i24 == i5) {
                                i6 = 2;
                                arrayList6.add(ObjectAnimator.ofFloat(this.D1, (Property<ia8, Float>) property8, 1.0f, 0.0f));
                            } else {
                                i6 = 2;
                            }
                            if (this.p1.getVisibility() == 0) {
                                float[] fArr5 = new float[i6];
                                // fill-array-data instruction
                                fArr5[0] = 1.0f;
                                fArr5[1] = 0.0f;
                                arrayList6.add(ObjectAnimator.ofFloat(this.p1, (Property<jf8, Float>) property8, fArr5));
                            }
                            if (this.f1.getTag() != null) {
                                float[] fArr6 = new float[i6];
                                // fill-array-data instruction
                                fArr6[0] = 1.0f;
                                fArr6[1] = 0.0f;
                                arrayList6.add(ObjectAnimator.ofFloat(this.f1, (Property<c7, Float>) property8, fArr6));
                            }
                            if (this.g1.getTag() != null) {
                                float[] fArr7 = new float[i6];
                                // fill-array-data instruction
                                fArr7[0] = 1.0f;
                                fArr7[1] = 0.0f;
                                arrayList6.add(ObjectAnimator.ofFloat(this.g1, (Property<wa6, Float>) property8, fArr7));
                            }
                            if (this.h1.getTag() != null) {
                                float[] fArr8 = new float[i6];
                                // fill-array-data instruction
                                fArr8[0] = 1.0f;
                                fArr8[1] = 0.0f;
                                arrayList6.add(ObjectAnimator.ofFloat(this.h1, (Property<md8, Float>) property8, fArr8));
                            }
                            this.p6.playTogether(arrayList6);
                            this.p6.setDuration(200L);
                            this.p6.addListener(new wd8(this, (byte) 2));
                            this.p6.start();
                        } else if (i == 4) {
                            E();
                            this.p6 = new AnimatorSet();
                            ArrayList arrayList7 = new ArrayList();
                            jo0 jo0Var7 = this.Q0;
                            Property property9 = View.TRANSLATION_Y;
                            arrayList7.add(ObjectAnimator.ofFloat(jo0Var7, (Property<jo0, Float>) property9, this.V1.getEditTextHeight() + jo0Var7.getHeight() + (this.s1 ? gl.M(58.0f) : 0)));
                            jo0 jo0Var8 = this.Q0;
                            Property property10 = View.ALPHA;
                            arrayList7.add(ObjectAnimator.ofFloat(jo0Var8, (Property<jo0, Float>) property10, 0.0f));
                            a6b a6bVar5 = this.o5;
                            if (a6bVar5 != null) {
                                arrayList7.add(ObjectAnimator.ofFloat(a6bVar5, (Property<a6b, Float>) property10, 1.0f));
                            }
                            qd8 qd8Var4 = this.r5;
                            if (qd8Var4 != null) {
                                arrayList7.add(ObjectAnimator.ofFloat(qd8Var4, (Property<qd8, Float>) property10, 1.0f));
                            }
                            arrayList7.add(ObjectAnimator.ofFloat(this.T0, (Property<mi3, Float>) property9, gl.M(this.s1 ? 154.0f : 96.0f)));
                            arrayList7.add(ObjectAnimator.ofFloat(this.G, (Property<x10, Float>) property9, -r4.getHeight()));
                            arrayList7.add(ObjectAnimator.ofObject(this.k0, "backgroundColor", new ArgbEvaluator(), Integer.valueOf(color), Integer.valueOf(i16)));
                            if (this.j2) {
                                i3 = 1;
                                arrayList7.add(ObjectAnimator.ofFloat(this.R1, (Property<we8, Float>) property9, gl.M(this.s1 ? 154.0f : 96.0f)));
                            } else {
                                i3 = 1;
                            }
                            int i25 = this.d2;
                            if (i25 == 0 || i25 == 4) {
                                i4 = 2;
                                arrayList7.add(ObjectAnimator.ofFloat(this.O0, (Property<CheckBox, Float>) property10, 1.0f, 0.0f));
                                arrayList7.add(ObjectAnimator.ofFloat(this.P0, (Property<CounterView, Float>) property10, 1.0f, 0.0f));
                            } else if (i25 == i3) {
                                i4 = 2;
                                arrayList7.add(ObjectAnimator.ofFloat(this.D1, (Property<ia8, Float>) property10, 1.0f, 0.0f));
                            } else {
                                i4 = 2;
                            }
                            if (this.p1.getVisibility() == 0) {
                                float[] fArr9 = new float[i4];
                                // fill-array-data instruction
                                fArr9[0] = 1.0f;
                                fArr9[1] = 0.0f;
                                arrayList7.add(ObjectAnimator.ofFloat(this.p1, (Property<jf8, Float>) property10, fArr9));
                            }
                            if (this.f1.getTag() != null) {
                                float[] fArr10 = new float[i4];
                                // fill-array-data instruction
                                fArr10[0] = 1.0f;
                                fArr10[1] = 0.0f;
                                arrayList7.add(ObjectAnimator.ofFloat(this.f1, (Property<c7, Float>) property10, fArr10));
                            }
                            if (this.g1.getTag() != null) {
                                float[] fArr11 = new float[i4];
                                // fill-array-data instruction
                                fArr11[0] = 1.0f;
                                fArr11[1] = 0.0f;
                                arrayList7.add(ObjectAnimator.ofFloat(this.g1, (Property<wa6, Float>) property10, fArr11));
                            }
                            if (this.h1.getTag() != null) {
                                float[] fArr12 = new float[i4];
                                // fill-array-data instruction
                                fArr12[0] = 1.0f;
                                fArr12[1] = 0.0f;
                                arrayList7.add(ObjectAnimator.ofFloat(this.h1, (Property<md8, Float>) property10, fArr12));
                            }
                            this.p6.playTogether(arrayList7);
                            this.p6.setDuration(200L);
                            this.p6.addListener(new fe8(this, i, (byte) 0));
                            this.p6.start();
                        } else if (i == 5) {
                            if (this.p5.b.a() || (i2 = this.O4) < 0 || i2 >= arrayList4.size() || !(arrayList4.get(this.O4) instanceof rp6)) {
                                return;
                            }
                            rp6 rp6Var = (rp6) arrayList4.get(this.O4);
                            this.p6 = new AnimatorSet();
                            ArrayList arrayList8 = new ArrayList();
                            jo0 jo0Var9 = this.Q0;
                            Property property11 = View.TRANSLATION_Y;
                            arrayList8.add(ObjectAnimator.ofFloat(jo0Var9, (Property<jo0, Float>) property11, this.V1.getEditTextHeight() + jo0Var9.getHeight() + (this.s1 ? gl.M(58.0f) : 0)));
                            jo0 jo0Var10 = this.Q0;
                            Property property12 = View.ALPHA;
                            arrayList8.add(ObjectAnimator.ofFloat(jo0Var10, (Property<jo0, Float>) property12, 0.0f));
                            arrayList8.add(ObjectAnimator.ofFloat(this.T0, (Property<mi3, Float>) property11, gl.M(this.s1 ? 154.0f : 96.0f)));
                            arrayList8.add(ObjectAnimator.ofFloat(this.G, (Property<x10, Float>) property11, -r4.getHeight()));
                            arrayList8.add(ObjectAnimator.ofObject(this.k0, "backgroundColor", new ArgbEvaluator(), Integer.valueOf(color), Integer.valueOf(i16)));
                            int i26 = this.d2;
                            if (i26 == 0 || i26 == 4) {
                                arrayList8.add(ObjectAnimator.ofFloat(this.O0, (Property<CheckBox, Float>) property12, 1.0f, 0.0f));
                                arrayList8.add(ObjectAnimator.ofFloat(this.P0, (Property<CounterView, Float>) property12, 1.0f, 0.0f));
                            } else if (i26 == 1) {
                                arrayList8.add(ObjectAnimator.ofFloat(this.D1, (Property<ia8, Float>) property12, 1.0f, 0.0f));
                            }
                            if (this.p1.getVisibility() == 0) {
                                arrayList8.add(ObjectAnimator.ofFloat(this.p1, (Property<jf8, Float>) property12, 1.0f, 0.0f));
                            }
                            if (this.f1.getTag() != null) {
                                arrayList8.add(ObjectAnimator.ofFloat(this.f1, (Property<c7, Float>) property12, 1.0f, 0.0f));
                            }
                            if (this.g1.getTag() != null) {
                                arrayList8.add(ObjectAnimator.ofFloat(this.g1, (Property<wa6, Float>) property12, 1.0f, 0.0f));
                            }
                            if (this.h1.getTag() != null) {
                                arrayList8.add(ObjectAnimator.ofFloat(this.h1, (Property<md8, Float>) property12, 1.0f, 0.0f));
                            }
                            this.p5.setVisibility(0);
                            arrayList8.add(ObjectAnimator.ofFloat(this.p5, (Property<lf8, Float>) property12, 0.0f, 1.0f));
                            this.p6.playTogether(arrayList8);
                            this.p6.setDuration(200L);
                            this.p6.addListener(new fe8(this, i, (byte) 1));
                            this.p6.start();
                            p1();
                            this.p5.a(rp6Var, this.G2, this.w2);
                        }
                    }
                }
                af8 af8Var = this.f0;
                if (af8Var != null) {
                    af8Var.X();
                }
            }
        }
    }

    @Override // nv4
    public final boolean onDown(MotionEvent motionEvent) {
        if (!this.N6 && this.O0.getVisibility() != 0) {
            boolean[] zArr = this.x1;
            if (!zArr[0] && !zArr[1]) {
                float x = motionEvent.getX();
                if (x < Math.min(135, this.f0.getMeasuredWidth() / 8)) {
                    if (this.A4.D()) {
                        zArr[0] = true;
                        this.f0.invalidate();
                        return false;
                    }
                } else if (x > this.f0.getMeasuredWidth() - r3 && this.C4.D()) {
                    zArr[1] = true;
                    this.f0.invalidate();
                }
            }
        }
        return false;
    }

    @Override // nv4
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        if (this.Z5 == 1.0f || this.d2 == 11) {
            return false;
        }
        this.U6.abortAnimation();
        this.U6.fling(Math.round(this.W5), Math.round(this.X5), Math.round(f), Math.round(f2), (int) this.D6, (int) this.E6, (int) this.F6, (int) this.G6);
        this.f0.postInvalidate();
        return false;
    }

    @Override // nv4
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0072  */
    @Override // nv4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        boolean z;
        if (!this.H6 && !this.r6) {
            return f1(motionEvent);
        }
        af8 af8Var = this.f0;
        if (af8Var != null && af8Var.getTag() != null && this.X0[0] != null) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (x >= (h0(this.t4) - gl.M(100.0f)) / 2.0f) {
                if (x <= (gl.M(100.0f) + h0(this.t4)) / 2.0f && y >= (f0() - gl.M(100.0f)) / 2.0f) {
                    if (y <= (gl.M(100.0f) + f0()) / 2.0f) {
                        z = f1(motionEvent);
                        if (z) {
                            this.R6 = true;
                            return true;
                        }
                    }
                }
            }
            z = false;
            if (z) {
            }
        }
        return false;
    }

    public final boolean p() {
        if (this.m4 != 0) {
            H0();
            if (Math.abs(this.n4 - System.currentTimeMillis()) >= 500) {
                Runnable runnable = this.o4;
                if (runnable != null) {
                    runnable.run();
                    this.o4 = null;
                }
                this.m4 = (byte) 0;
            }
        }
        return this.m4 != 0;
    }

    public final io5 p0(int i, long[] jArr) {
        if (i >= 0) {
            ArrayList arrayList = this.d7;
            if (arrayList.isEmpty()) {
                ArrayList arrayList2 = this.Z6;
                if (arrayList2.isEmpty()) {
                    ArrayList arrayList3 = this.X6;
                    if (!arrayList3.isEmpty() && i < arrayList3.size()) {
                        y57 y57Var = (y57) arrayList3.get(i);
                        TLRPC.Message message = y57Var.k;
                        if (!(message instanceof TLRPC.TL_messageService)) {
                            TLRPC.MessageMedia messageMedia = y57Var.a1;
                            if (messageMedia != null) {
                                TLRPC.Document document = messageMedia.document;
                                if (document != null) {
                                    return io5.b(document);
                                }
                                TLRPC.Photo photo = messageMedia.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize x = tc4.x(photo.sizes, gl.Z0(false), false, null, true);
                                    if (x != null) {
                                        if (jArr != null) {
                                            long j = x.size;
                                            jArr[0] = j;
                                            if (j == 0) {
                                                jArr[0] = -1;
                                            }
                                        }
                                        return io5.f(x, y57Var.a1.photo);
                                    }
                                    if (jArr != null) {
                                        jArr[0] = -1;
                                        return null;
                                    }
                                }
                            } else if ((!(y57.n1(message) instanceof TLRPC.TL_messageMediaPhoto) || y57.n1(y57Var.k).photo == null) && (!(y57.n1(y57Var.k) instanceof TLRPC.TL_messageMediaWebPage) || y57.n1(y57Var.k).webpage == null)) {
                                if (y57.n1(y57Var.k) instanceof TLRPC.TL_messageMediaInvoice) {
                                    return io5.p(g0d.c(((TLRPC.TL_messageMediaInvoice) y57.n1(y57Var.k)).webPhoto));
                                }
                                if (y57Var.F0() != null) {
                                    TLRPC.Document F0 = y57Var.F0();
                                    if (this.B5 == 5) {
                                        return io5.b(F0);
                                    }
                                    if (y57.W2(y57Var.F0())) {
                                        TLRPC.PhotoSize x2 = tc4.x(F0.thumbs, 90, false, null, false);
                                        if (jArr != null) {
                                            long j2 = x2.size;
                                            jArr[0] = j2;
                                            if (j2 == 0) {
                                                jArr[0] = -1;
                                            }
                                        }
                                        return io5.c(x2, F0);
                                    }
                                }
                            } else {
                                if (y57.t3(y57Var.k)) {
                                    return io5.b(y57Var.F0());
                                }
                                TLRPC.PhotoSize x3 = tc4.x(y57Var.p0, gl.Z0(true), false, null, true);
                                if (x3 != null) {
                                    if (jArr != null) {
                                        long j3 = x3.size;
                                        jArr[0] = j3;
                                        if (j3 == 0) {
                                            jArr[0] = -1;
                                        }
                                    }
                                    return io5.f(x3, y57Var.n0);
                                }
                                if (jArr != null) {
                                    jArr[0] = -1;
                                    return null;
                                }
                            }
                        } else if (!(message.action instanceof TLRPC.TL_messageActionUserUpdatedPhoto)) {
                            TLRPC.PhotoSize x4 = tc4.x(y57Var.p0, gl.Z0(false), false, null, false);
                            if (x4 != null) {
                                if (jArr != null) {
                                    long j4 = x4.size;
                                    jArr[0] = j4;
                                    if (j4 == 0) {
                                        jArr[0] = -1;
                                    }
                                }
                                return io5.f(x4, y57Var.n0);
                            }
                            if (jArr != null) {
                                jArr[0] = -1;
                                return null;
                            }
                        }
                    }
                } else if (i < arrayList2.size()) {
                    if (jArr != null) {
                        ArrayList arrayList4 = this.b7;
                        if (arrayList4.get(i) != null) {
                            jArr[0] = ((Long) arrayList4.get(i)).longValue();
                        }
                    }
                    return (io5) this.a7.get(i);
                }
            } else if (i < arrayList.size()) {
                if (jArr != null) {
                    jArr[0] = ((z0a) arrayList.get(i)).b.size;
                }
                z0a z0aVar = (z0a) arrayList.get(i);
                if (z0aVar == null) {
                    return null;
                }
                io5 io5Var = new io5();
                io5Var.h = z0aVar;
                return io5Var;
            }
        }
        return null;
    }

    public final void p1() {
        bic bicVar = this.G2;
        if (bicVar != null) {
            bicVar.f0();
            return;
        }
        ne8 ne8Var = this.g0;
        if (ne8Var != null) {
            ne8Var.e();
        }
    }

    public final void p2(int i, boolean z) {
        if (this.S4 != null) {
            w1(false);
            tc4.H(this.U).g(this.S4.F0());
        } else if (this.h5 != null) {
            TLObject d = this.i7.d(this.O4);
            if (d instanceof TLRPC.Document) {
                w1(false);
                tc4.H(this.U).g((TLRPC.Document) d);
            }
        }
        ue5 ue5Var = this.m1;
        if (ue5Var != null) {
            ue5Var.setAnimateBackground(true);
        }
        this.Y2 = false;
        L1(z, true, false, this.O4 + i);
        if (a2(this.S4) || Z1(this.O4)) {
            this.Y2 = true;
            Y0(true);
            v(0, true);
        }
        s();
        try {
            fo.b(0);
            if (th2.t().w()) {
                th2.t().T(j0());
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    public final void q(boolean z) {
        if (z) {
            pg8 pg8Var = this.w3;
            if (pg8Var != null) {
                pg8Var.getViewTreeObserver().addOnPreDrawListener(new fb(this, (byte) 9));
                this.w3.invalidate();
                return;
            }
            return;
        }
        if (this.G3 == 2) {
            ImageView imageView = this.x3;
            if (imageView != null && !this.X8) {
                imageView.setVisibility(4);
                this.x3.setImageDrawable(null);
                Bitmap bitmap = this.C3;
                if (bitmap != null) {
                    bitmap.recycle();
                    this.C3 = null;
                }
            }
            this.L3 = false;
            View view = this.E2 ? this.D2 : this.C2;
            de8 de8Var = this.z2;
            if (de8Var != null) {
                int[] iArr = this.A3;
                de8Var.getLocationInWindow(iArr);
                byte b = 1;
                iArr[1] = (int) (iArr[1] - this.f0.getTranslationY());
                ImageView imageView2 = this.x3;
                Rect rect = this.t2;
                if (imageView2 != null) {
                    imageView2.setTranslationX(imageView2.getTranslationX() + rect.left);
                }
                if (view != null) {
                    view.setTranslationX((view.getTranslationX() + rect.left) - this.z2.getX());
                }
                ze8 ze8Var = this.F2;
                if (ze8Var != null) {
                    ze8Var.setTranslationX(view.getTranslationX());
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new wb8(this, (byte) 5));
                float x = this.E2 ? 0.0f : iArr[0] - this.z2.getX();
                float y = this.E2 ? 0.0f : iArr[1] - this.z2.getY();
                AnimatorSet animatorSet = new AnimatorSet();
                ArrayList arrayList = new ArrayList();
                arrayList.add(ofFloat);
                ImageView imageView3 = this.x3;
                Property property = View.SCALE_X;
                arrayList.add(ObjectAnimator.ofFloat(imageView3, (Property<ImageView, Float>) property, 1.0f));
                ImageView imageView4 = this.x3;
                Property property2 = View.SCALE_Y;
                arrayList.add(ObjectAnimator.ofFloat(imageView4, (Property<ImageView, Float>) property2, 1.0f));
                ImageView imageView5 = this.x3;
                Property property3 = View.TRANSLATION_X;
                arrayList.add(ObjectAnimator.ofFloat(imageView5, (Property<ImageView, Float>) property3, this.E2 ? 0.0f : iArr[0]));
                ImageView imageView6 = this.x3;
                Property property4 = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(imageView6, (Property<ImageView, Float>) property4, this.E2 ? 0.0f : iArr[1]));
                arrayList.add(ObjectAnimator.ofFloat(view, (Property<View, Float>) property, 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(view, (Property<View, Float>) property3, x));
                arrayList.add(ObjectAnimator.ofFloat(view, (Property<View, Float>) property4, y));
                arrayList.add(ObjectAnimator.ofInt(this.M0, rn.d, ep7.d4));
                ze8 ze8Var2 = this.F2;
                if (ze8Var2 != null) {
                    arrayList.add(ObjectAnimator.ofFloat(ze8Var2, (Property<ze8, Float>) property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(this.F2, (Property<ze8, Float>) property2, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(this.F2, (Property<ze8, Float>) property3, x));
                    arrayList.add(ObjectAnimator.ofFloat(this.F2, (Property<ze8, Float>) property4, y));
                }
                t0(false);
                view.getWidth();
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new kk(this, view, (byte) 18));
                arrayList.add(ofFloat2);
                animatorSet.playTogether(arrayList);
                DecelerateInterpolator decelerateInterpolator = new DecelerateInterpolator();
                animatorSet.setInterpolator(decelerateInterpolator);
                animatorSet.setDuration(250L);
                SurfaceView surfaceView = this.D2;
                if (surfaceView != null) {
                    surfaceView.setVisibility(0);
                }
                animatorSet.addListener(new vd8(this, view, b));
                animatorSet.start();
                re8 re8Var = new re8();
                re8Var.c = false;
                re8Var.d = false;
                re8Var.a = (short) 250;
                re8Var.b = decelerateInterpolator;
                u2(true, true, re8Var);
                this.G3 = (byte) 0;
            }
        }
    }

    public final void q1(boolean z) {
        j49 y;
        xe8 xe8Var = this.W4;
        ArrayList arrayList = xe8Var.e;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                dhc dhcVar = (dhc) xe8Var.e.get(i);
                if (dhcVar.a == 0 && (dhcVar.b & 1) != 0) {
                    View view = dhcVar.I;
                    if ((view instanceof de0) && (y = ((de0) view).getImageReceiver().y()) != null) {
                        if (z) {
                            y.start();
                        } else {
                            y.stop();
                        }
                    }
                }
            }
        }
    }

    public final void q2() {
        float f;
        int i;
        this.p6 = null;
        byte b = 8;
        this.Q0.setVisibility(8);
        this.T0.setVisibility(8);
        this.o0.setVisibility(8);
        this.f1.setVisibility(8);
        this.g1.setVisibility(8);
        this.h1.setVisibility(8);
        ia8 ia8Var = this.D1;
        if (ia8Var != null) {
            ia8Var.setVisibility(4);
        }
        this.p1.setVisibility(8);
        this.p1.setAlpha(0.0f);
        this.p1.setTranslationY(-gl.M(10.0f));
        this.P0.setRotationX(0.0f);
        this.p1.setEnabled(false);
        this.L = false;
        if (this.j2) {
            this.R1.setVisibility(4);
        }
        int i2 = this.d2;
        if (i2 == 0 || i2 == 4 || ((i2 == 2 || i2 == 5) && this.f7.size() > 1)) {
            this.O0.setVisibility(8);
            this.P0.setVisibility(8);
            D2();
        }
        f2(false, true);
        k2(false, true);
        Bitmap n = this.B4.n();
        float f2 = this.Z5;
        if (this.d2 == 11) {
            this.h6 = this.X5;
            this.g6 = this.W5;
            this.i6 = f2;
            this.j6 = this.a6;
            this.e6 = 0.0f;
        }
        byte b2 = 3;
        xe8 xe8Var = this.W4;
        if (n != null) {
            int q = this.B4.q();
            int o = this.B4.o();
            if (this.d2 == 1) {
                float M = gl.M(12.0f);
                this.c6 = M;
                f = 0.0f;
                if (this.M1 != null) {
                    this.c6 = (r4.getAdditionalTop() / 2.0f) + M;
                }
                int i3 = this.E1.i;
                if (i3 == 90 || i3 == 270) {
                    i = q;
                    q = o;
                    float f3 = q;
                    float f4 = i;
                    this.d6 = z1(false) * (Math.min(h0(3) / f3, e0(3, false) / f4) / Math.min(h0(this.t4) / f3, f0() / f4));
                    Rect rect = this.t2;
                    this.b6 = (rect.left / 2) - (rect.right / 2);
                    this.m6 = System.currentTimeMillis();
                    this.Q6 = true;
                }
                i = o;
                float f32 = q;
                float f42 = i;
                this.d6 = z1(false) * (Math.min(h0(3) / f32, e0(3, false) / f42) / Math.min(h0(this.t4) / f32, f0() / f42));
                Rect rect2 = this.t2;
                this.b6 = (rect2.left / 2) - (rect2.right / 2);
                this.m6 = System.currentTimeMillis();
                this.Q6 = true;
            } else {
                f = 0.0f;
                float f5 = (-gl.M(44.0f)) + (!this.s ? gl.m / 2 : 0);
                this.c6 = f5;
                if (this.M1 != null) {
                    float additionalTop = (r13.getAdditionalTop() / 2.0f) + f5;
                    this.c6 = additionalTop;
                    this.c6 = additionalTop - (this.M1.getAdditionalBottom() / 2.0f);
                }
                jp6 jp6Var = xe8Var.c;
                if (jp6Var != null) {
                    int i4 = jp6Var.k;
                    if (i4 == 90 || i4 == 270) {
                        o = q;
                        q = o;
                    }
                    q = (int) (q * jp6Var.e);
                    i = (int) (o * jp6Var.f);
                    float f322 = q;
                    float f422 = i;
                    this.d6 = z1(false) * (Math.min(h0(3) / f322, e0(3, false) / f422) / Math.min(h0(this.t4) / f322, f0() / f422));
                    Rect rect22 = this.t2;
                    this.b6 = (rect22.left / 2) - (rect22.right / 2);
                    this.m6 = System.currentTimeMillis();
                    this.Q6 = true;
                }
                i = o;
                float f3222 = q;
                float f4222 = i;
                this.d6 = z1(false) * (Math.min(h0(3) / f3222, e0(3, false) / f4222) / Math.min(h0(this.t4) / f3222, f0() / f4222));
                Rect rect222 = this.t2;
                this.b6 = (rect222.left / 2) - (rect222.right / 2);
                this.m6 = System.currentTimeMillis();
                this.Q6 = true;
            }
        } else {
            f = 0.0f;
        }
        he8 he8Var = this.M1;
        if (he8Var != null) {
            he8Var.setDrawShadow(this.d2 == 11 && (xe8Var == null || xe8Var.c == null));
        }
        this.h0.setClipChildren(true);
        this.k0.setVisibility(4);
        this.o6 = new AnimatorSet();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(gl.M(126.0f), f);
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(-gl.M(12.0f), f);
        ofFloat.addUpdateListener(new wb8(this, (byte) 7));
        ofFloat2.addUpdateListener(new wb8(this, b));
        this.o6.playTogether(ObjectAnimator.ofFloat(this, rn.g, 0.0f, 1.0f), ofFloat, ofFloat2);
        this.M1.o0(true);
        this.o6.setDuration(200L);
        this.o6.addListener(new wd8(this, b2));
        this.o6.start();
    }

    public final void r() {
        ff8 ff8Var = this.c5;
        if (ff8Var != null) {
            ff8Var.a.v0(true, true);
        }
        ef8 ef8Var = this.d;
        ff8 ff8Var2 = null;
        if (ef8Var != null) {
            y57 y57Var = this.S4;
            io5 io5Var = this.Y4;
            ff8Var2 = ef8Var.M(y57Var, io5Var != null ? io5Var.f : null, this.O4, false, false);
        }
        this.c5 = ff8Var2;
        if (ff8Var2 == null || ff8Var2.s) {
            return;
        }
        ff8Var2.a.v0(false, true);
    }

    public final int r0() {
        return this.t2.left;
    }

    public final void r1() {
        bic bicVar = this.G2;
        if (bicVar != null) {
            bicVar.g0();
            return;
        }
        ne8 ne8Var = this.g0;
        if (ne8Var != null) {
            ne8Var.f();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0222  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r2() {
        float translationX;
        float translationY;
        float translationY2;
        AnimatorSet animatorSet;
        rc8 rc8Var;
        byte b;
        boolean z;
        cv1 cv1Var;
        if (this.G2 == null || !this.H3 || this.F3 || this.L3 || this.J3) {
            return;
        }
        if (k9 != null) {
            k9.L();
        }
        byte b2 = 0;
        this.m2 = false;
        k9 = j9;
        j9 = null;
        this.L3 = true;
        this.e = false;
        this.f = false;
        gl.r(this.y2);
        ff8 ff8Var = this.c5;
        if (ff8Var != null) {
            ImageReceiver imageReceiver = ff8Var.a;
            if (!imageReceiver.R0) {
                imageReceiver.v0(true, true);
                km m = this.c5.a.m();
                if (m != null) {
                    Bitmap m2 = m.m();
                    if (m2 != null) {
                        try {
                            if (this.E2) {
                                Bitmap createBitmap = Bitmap.createBitmap(m2);
                                gl.A0(this.D2, createBitmap, new b48(m, createBitmap, (byte) 11));
                            } else {
                                Bitmap bitmap = this.C2.getBitmap(m2.getWidth(), m2.getHeight());
                                new Canvas(m2).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                                bitmap.recycle();
                            }
                        } catch (Throwable th) {
                            yc4.g(th, true);
                        }
                    }
                    m.y(this.G2.S(), true, false);
                    ImageReceiver imageReceiver2 = this.c5.a;
                    imageReceiver2.u0 = true;
                    imageReceiver2.w0(false);
                }
            }
        }
        this.B3 = true;
        i89 t0 = t0(true);
        View view = this.E2 ? this.D2 : this.C2;
        float width = t0.c / view.getWidth();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        if (this.E2) {
            translationX = view.getTranslationX() + this.z2.getLeft();
            translationY = view.getTranslationY() + this.z2.getTop() + this.X5;
            translationY2 = this.x3.getTranslationY() + this.z2.getTop() + this.X5;
        } else {
            translationX = view.getTranslationX();
            translationY = this.X5 + view.getTranslationY();
            translationY2 = this.X5 + this.x3.getTranslationY();
        }
        final float f = translationX;
        final float f2 = translationY2;
        final float f3 = t0.a;
        final float x = (f3 - this.z2.getX()) + this.t2.left;
        final float f4 = t0.b;
        final float y = f4 - this.z2.getY();
        ud8 ud8Var = new ud8(ofFloat, width, b2);
        AnimatorSet animatorSet2 = new AnimatorSet();
        rc8 rc8Var2 = new rc8(this, view, ud8Var, f2, translationY, animatorSet2);
        final float f5 = translationY;
        final View view2 = view;
        if (this.D2 != null) {
            this.G2.d.V(false);
            if (this.E2) {
                int width2 = this.D2.getWidth();
                int height = this.D2.getHeight();
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                Bitmap a = nc1.a(width2, height);
                boolean[] zArr = new boolean[1];
                SurfaceView surfaceView = this.D2;
                animatorSet = animatorSet2;
                b = 5;
                sz6 sz6Var = new sz6(this, a, zArr, rc8Var2, (byte) 22);
                rc8Var = rc8Var2;
                gl.A0(surfaceView, a, sz6Var);
                gl.e3(new a88(this, zArr, rc8Var, b), 600L);
                z = true;
                rc8 rc8Var3 = rc8Var;
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: sc8
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        Drawable[] drawableArr = PhotoViewer.d9;
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        PhotoViewer photoViewer = PhotoViewer.this;
                        ImageView imageView = photoViewer.x3;
                        float f6 = f;
                        if (imageView != null) {
                            float f7 = 1.0f - floatValue;
                            imageView.setTranslationX((f3 * floatValue) + (f6 * f7));
                            photoViewer.x3.setTranslationY((f4 * floatValue) + (f2 * f7));
                            photoViewer.x3.invalidateOutline();
                        }
                        float f8 = 1.0f - floatValue;
                        float f10 = (x * floatValue) + (f6 * f8);
                        View view3 = view2;
                        view3.setTranslationX(f10);
                        view3.setTranslationY((y * floatValue) + (f5 * f8));
                        view3.invalidateOutline();
                        ze8 ze8Var = photoViewer.F2;
                        if (ze8Var != null) {
                            ze8Var.setTranslationX(view3.getTranslationX());
                            photoViewer.F2.setTranslationY(view3.getTranslationY());
                            photoViewer.F2.setScaleX(view3.getScaleX());
                            photoViewer.F2.setScaleY(view3.getScaleY());
                            photoViewer.F2.invalidateOutline();
                        }
                    }
                });
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new wb8(this, (byte) 14));
                ImageView imageView = this.x3;
                Property property = View.SCALE_X;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, width);
                ImageView imageView2 = this.x3;
                Property property2 = View.SCALE_Y;
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property2, width);
                ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) property, width);
                ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) property2, width);
                ObjectAnimator ofInt = ObjectAnimator.ofInt(this.M0, rn.d, 0);
                Animator[] animatorArr = new Animator[7];
                animatorArr[0] = ofFloat2;
                animatorArr[1] = ofFloat3;
                animatorArr[2] = ofFloat4;
                animatorArr[3] = ofFloat5;
                animatorArr[4] = ofFloat6;
                animatorArr[b] = ofInt;
                animatorArr[6] = ofFloat;
                AnimatorSet animatorSet3 = animatorSet;
                animatorSet3.playTogether(animatorArr);
                animatorSet3.setInterpolator(new DecelerateInterpolator());
                animatorSet3.setDuration(250L);
                animatorSet3.addListener(new vd8(this, view2, b2));
                if (!z) {
                    rc8Var3.run();
                }
                re8 re8Var = new re8();
                re8Var.c = false;
                re8Var.d = false;
                re8Var.a = (short) 250;
                re8Var.b = new DecelerateInterpolator();
                u2(false, true, re8Var);
                cv1Var = this.k4;
                if (cv1Var != null || cv1Var.getFragmentView() == null) {
                }
                this.k4.getFragmentView().invalidate();
                return;
            }
            animatorSet = animatorSet2;
            rc8Var = rc8Var2;
            b = 5;
            this.x3.setVisibility(0);
            this.D2.setVisibility(4);
        } else {
            animatorSet = animatorSet2;
            rc8Var = rc8Var2;
            b = 5;
        }
        z = false;
        rc8 rc8Var32 = rc8Var;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: sc8
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                Drawable[] drawableArr = PhotoViewer.d9;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                PhotoViewer photoViewer = PhotoViewer.this;
                ImageView imageView3 = photoViewer.x3;
                float f6 = f;
                if (imageView3 != null) {
                    float f7 = 1.0f - floatValue;
                    imageView3.setTranslationX((f3 * floatValue) + (f6 * f7));
                    photoViewer.x3.setTranslationY((f4 * floatValue) + (f2 * f7));
                    photoViewer.x3.invalidateOutline();
                }
                float f8 = 1.0f - floatValue;
                float f10 = (x * floatValue) + (f6 * f8);
                View view3 = view2;
                view3.setTranslationX(f10);
                view3.setTranslationY((y * floatValue) + (f5 * f8));
                view3.invalidateOutline();
                ze8 ze8Var = photoViewer.F2;
                if (ze8Var != null) {
                    ze8Var.setTranslationX(view3.getTranslationX());
                    photoViewer.F2.setTranslationY(view3.getTranslationY());
                    photoViewer.F2.setScaleX(view3.getScaleX());
                    photoViewer.F2.setScaleY(view3.getScaleY());
                    photoViewer.F2.invalidateOutline();
                }
            }
        });
        ValueAnimator ofFloat22 = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat22.addUpdateListener(new wb8(this, (byte) 14));
        ImageView imageView3 = this.x3;
        Property property3 = View.SCALE_X;
        ObjectAnimator ofFloat32 = ObjectAnimator.ofFloat(imageView3, (Property<ImageView, Float>) property3, width);
        ImageView imageView22 = this.x3;
        Property property22 = View.SCALE_Y;
        ObjectAnimator ofFloat42 = ObjectAnimator.ofFloat(imageView22, (Property<ImageView, Float>) property22, width);
        ObjectAnimator ofFloat52 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) property3, width);
        ObjectAnimator ofFloat62 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) property22, width);
        ObjectAnimator ofInt2 = ObjectAnimator.ofInt(this.M0, rn.d, 0);
        Animator[] animatorArr2 = new Animator[7];
        animatorArr2[0] = ofFloat22;
        animatorArr2[1] = ofFloat32;
        animatorArr2[2] = ofFloat42;
        animatorArr2[3] = ofFloat52;
        animatorArr2[4] = ofFloat62;
        animatorArr2[b] = ofInt2;
        animatorArr2[6] = ofFloat;
        AnimatorSet animatorSet32 = animatorSet;
        animatorSet32.playTogether(animatorArr2);
        animatorSet32.setInterpolator(new DecelerateInterpolator());
        animatorSet32.setDuration(250L);
        animatorSet32.addListener(new vd8(this, view2, b2));
        if (!z) {
        }
        re8 re8Var2 = new re8();
        re8Var2.c = false;
        re8Var2.d = false;
        re8Var2.a = (short) 250;
        re8Var2.b = new DecelerateInterpolator();
        u2(false, true, re8Var2);
        cv1Var = this.k4;
        if (cv1Var != null) {
        }
    }

    public final void s() {
        y57 y57Var;
        TextureView textureView;
        TextureView textureView2;
        y57 y57Var2;
        ArrayList arrayList = this.X6;
        boolean isEmpty = arrayList.isEmpty();
        ImageView[] imageViewArr = this.y3;
        if (isEmpty || ((y57Var = this.S4) != null && y57Var.q4())) {
            for (int i = 0; i < 3; i++) {
                imageViewArr[i].setVisibility(4);
            }
            return;
        }
        int i2 = 0;
        while (i2 < 3) {
            int i3 = this.O4;
            if (i2 == 1) {
                i3++;
            } else if (i2 == 2) {
                i3--;
            }
            if (i3 < 0 || i3 >= arrayList.size()) {
                imageViewArr[i2].setVisibility(4);
            } else {
                y57 y57Var3 = (y57) arrayList.get(i3);
                if (y57.K4(y57Var3.k) || y57Var3.d5()) {
                    boolean z = y57Var3.d5() && (y57Var2 = this.S4) != null && y57Var2.e1() == y57Var3.e1();
                    int measuredWidth = z ? y57Var3.k.media.webpage.embed_width : (i2 != 0 || (textureView = this.C2) == null) ? 0 : textureView.getMeasuredWidth();
                    int measuredHeight = z ? y57Var3.k.media.webpage.embed_height : (i2 != 0 || (textureView2 = this.C2) == null) ? 0 : textureView2.getMeasuredHeight();
                    TLRPC.Document F0 = y57Var3.F0();
                    if (F0 != null) {
                        int size = F0.attributes.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 >= size) {
                                break;
                            }
                            TLRPC.DocumentAttribute documentAttribute = F0.attributes.get(i4);
                            if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                                measuredWidth = documentAttribute.w;
                                measuredHeight = documentAttribute.h;
                                break;
                            }
                            i4++;
                        }
                    }
                    Point point = gl.q;
                    if (point.y > point.x && measuredWidth > measuredHeight) {
                        if (imageViewArr[i2].getVisibility() != 0) {
                            imageViewArr[i2].setVisibility(0);
                        }
                        if (this.K) {
                            imageViewArr[i2].setAlpha(1.0f);
                        }
                        ((FrameLayout.LayoutParams) imageViewArr[i2].getLayoutParams()).topMargin = ((this.f0.getMeasuredHeight() + ((int) (measuredHeight / (measuredWidth / this.f0.getMeasuredWidth())))) / 2) - gl.M(48.0f);
                    } else if (imageViewArr[i2].getVisibility() != 4) {
                        imageViewArr[i2].setVisibility(4);
                    }
                    AnimatorSet animatorSet = this.o6;
                    float f = this.W5;
                    if (animatorSet != null) {
                        f += (this.b6 - f) * this.k6;
                    }
                    float f2 = 0.0f;
                    if (i2 != 1) {
                        if (i2 == 2) {
                            f2 = (f - this.E6) + ((-point.x) - gl.M(15.0f));
                        } else {
                            float f3 = this.D6;
                            if (f < f3) {
                                f2 = f - f3;
                            }
                        }
                    }
                    imageViewArr[i2].setTranslationX((f2 + point.x) - gl.M(48.0f));
                } else {
                    imageViewArr[i2].setVisibility(4);
                }
            }
            i2++;
        }
    }

    public final TLRPC.Document s0() {
        int i;
        if (this.W5 != 0.0f || this.X5 != 0.0f || (i = this.O4) < 0) {
            return null;
        }
        ArrayList arrayList = this.f7;
        if (i >= arrayList.size()) {
            return null;
        }
        Object obj = arrayList.get(this.O4);
        if (!(obj instanceof kp6)) {
            return null;
        }
        kp6 kp6Var = (kp6) obj;
        if (kp6Var.v || kp6Var.w || kp6Var.u) {
            return null;
        }
        return this.z7;
    }

    public final void s2() {
        AtomicInteger atomicInteger;
        n17 e;
        n17 e2;
        n17 e3;
        if (V0()) {
            this.T8 = true;
            bic bicVar = this.G2;
            if (bicVar != null) {
                bicVar.s0(fo.w() || this.r);
            }
            if (this.G2 != null && fo.w() && ((atomicInteger = fo.b) == null || atomicInteger.get() <= 0)) {
                dc9 e4 = fo.e();
                long a = e4 == null ? -1L : e4.a();
                if (a >= 0 && Math.abs(this.G2.S() - a) > 1000) {
                    this.G2.o0(a);
                }
                dc9 e5 = fo.e();
                boolean m = e5 == null ? false : !fo.a ? !e5.l() : e5.m();
                bic bicVar2 = this.G2;
                if (m) {
                    bicVar2.g0();
                } else {
                    bicVar2.f0();
                }
                if (this.F != null) {
                    float g = fo.g();
                    dc9 e6 = fo.e();
                    float f = 0.5f;
                    if (Math.abs(g - ((e6 == null || (e3 = e6.e()) == null) ? 0.5f : (float) e3.r)) > 0.05f) {
                        AudioManager audioManager = (AudioManager) this.F.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
                        int streamMaxVolume = audioManager.getStreamMaxVolume(3);
                        int streamMinVolume = Build.VERSION.SDK_INT >= 28 ? audioManager.getStreamMinVolume(3) : 0;
                        float f2 = streamMaxVolume - streamMinVolume;
                        dc9 e7 = fo.e();
                        if (e7 != null && (e2 = e7.e()) != null) {
                            f = (float) e2.r;
                        }
                        int i = streamMinVolume + ((int) (f * f2));
                        if (i != audioManager.getStreamVolume(3)) {
                            audioManager.setStreamVolume(3, i, 1);
                        }
                    }
                }
                dc9 e8 = fo.e();
                float f3 = 1.0f;
                if (e8 != null && (e = e8.e()) != null) {
                    f3 = (float) e.d;
                }
                x(true, false, f3);
            }
            mh2 mh2Var = this.x0;
            if (mh2Var != null) {
                mh2Var.a(fo.w());
            }
            this.T8 = false;
        }
    }

    public void setAnimationValue(float f) {
        this.k6 = f;
        this.f0.invalidate();
        H0();
    }

    @Override // b94
    public final void t(int i, float f, float f2, c94 c94Var) {
        if (i == 0) {
            float f3 = 1.0f - f;
            this.U0.setTranslationY(gl.M(36.0f) * f3);
            this.U0.setAlpha(f);
            this.U0.setVisibility(f > 0.0f ? 0 : 8);
            if (this.g2) {
                this.Q0.setVisibility(f < 1.0f ? 0 : 8);
                this.Q0.setAlpha(f3);
                this.Q0.setTranslationY(gl.M(36.0f) * f);
                this.T0.setVisibility(f < 1.0f ? 0 : 8);
                this.T0.setAlpha(f3);
                this.T0.setTranslationY(gl.M(36.0f) * f);
            }
        }
    }

    public final i89 t0(boolean z) {
        og8 og8Var;
        um4 um4Var;
        RectF rectF = new RectF();
        if (z || (og8Var = this.U8) == null || (um4Var = og8Var.e) == null) {
            gd8 gd8Var = this.c9;
            um4.k(rectF, gd8Var.U(), gd8Var.q0());
        } else {
            um4Var.g(rectF);
        }
        i89 i89Var = new i89();
        i89Var.a = rectF.left;
        i89Var.b = rectF.top;
        i89Var.c = rectF.width();
        i89Var.d = rectF.height();
        return i89Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t1(ArrayList arrayList, Uri uri, boolean z, boolean z2, tp6 tp6Var, boolean z3, long j) {
        boolean z4;
        float f;
        Boolean bool;
        bf8 bf8Var;
        boolean z5;
        y57 y57Var;
        TLRPC.BotInlineResult botInlineResult;
        bf8 bf8Var2;
        y57 y57Var2;
        yhc yhcVar;
        boolean z6;
        if (!z2) {
            this.V4 = uri;
            this.U4 = arrayList;
        }
        if (this.E == null) {
            return;
        }
        boolean z7 = false;
        z7 = false;
        this.f3 = false;
        this.g3 = SystemClock.elapsedRealtime();
        this.g5 = false;
        this.S3 = 0L;
        byte b = 1;
        this.R3 = true;
        this.G8 = z2;
        w1(false);
        if (this.f7.isEmpty()) {
            I(null);
        }
        float f2 = 0.0f;
        if (this.x3 == null) {
            ImageView imageView = new ImageView(this.E);
            this.x3 = imageView;
            imageView.setBackgroundColor(-65536);
            this.x3.setPivotX(0.0f);
            this.x3.setPivotY(0.0f);
            this.x3.setVisibility(4);
            this.f0.addView(this.x3);
        }
        s();
        if (this.W3 == null) {
            lv3 lv3Var = new lv3(b, org.telegram.messenger.a.b, this);
            this.W3 = lv3Var;
            boolean canDetectOrientation = lv3Var.canDetectOrientation();
            lv3 lv3Var2 = this.W3;
            if (canDetectOrientation) {
                lv3Var2.enable();
            } else {
                lv3Var2.disable();
                this.W3 = null;
            }
        }
        this.H3 = false;
        this.I3 = false;
        this.M3 = false;
        this.W2 = false;
        this.X2 = false;
        this.b8 = -1L;
        this.a8 = -1L;
        this.c8 = -1L;
        this.S = false;
        og8 og8Var = this.U8;
        if (og8Var != null && og8Var.c == 0) {
            this.U8 = null;
            og8Var.h();
        }
        if (this.G2 == null) {
            bic bicVar = this.S2;
            if (bicVar != null) {
                this.G2 = bicVar;
                this.S2 = null;
                this.U2 = true;
                M2(this.G2.d.h(), bicVar.d.s());
                z6 = false;
            } else {
                ae8 ae8Var = new ae8(this, z7 ? (byte) 1 : (byte) 0);
                this.G2 = ae8Var;
                ae8Var.i0 = new yb8(this, z7 ? (byte) 1 : (byte) 0);
                z6 = true;
            }
            TextureView textureView = this.C2;
            if (textureView != null) {
                this.G2.z0(textureView);
            } else {
                SurfaceView surfaceView = this.D2;
                if (surfaceView != null) {
                    this.G2.y0(surfaceView);
                }
            }
            ze8 ze8Var = this.F2;
            if (ze8Var != null) {
                ze8Var.c = false;
                ze8Var.d = false;
                if (ze8Var.b) {
                    ze8Var.a++;
                    ze8Var.b = false;
                }
                ze8Var.setImageResource(android.R.color.transparent);
            }
            this.G2.K = new o31((Object) this, (byte) 9);
            z4 = z6;
        } else {
            z4 = false;
        }
        if (!this.f7.isEmpty()) {
            I(tp6Var);
        }
        this.N3 = 0.0f;
        TextureView textureView2 = this.C2;
        if (textureView2 != null) {
            textureView2.setAlpha(0.0f);
        }
        SurfaceView surfaceView2 = this.D2;
        if (surfaceView2 != null) {
            surfaceView2.setVisibility(4);
        }
        nz7 nz7Var = this.x4;
        if (nz7Var != null) {
            nz7Var.setAlpha(this.N3);
        }
        this.b3 = null;
        this.c3 = null;
        this.d3 = 0L;
        if (z4) {
            this.a3 = this.e3;
            this.q3.h(false, 0.0f);
            ld8 ld8Var = this.X7;
            ld8Var.setProgress(ld8Var.getLeftProgress());
            this.q3.f(0.0f);
            y57 y57Var3 = this.S4;
            if (y57Var3 != null) {
                int L0 = (int) y57Var3.L0();
                String V0 = this.S4.V0();
                if (!TextUtils.isEmpty(V0)) {
                    if (L0 >= 10) {
                        hf8 hf8Var = (hf8) f9.get(V0);
                        y57 y57Var4 = this.S4;
                        if (y57Var4.c0 < 0.0f && hf8Var != null) {
                            float f3 = hf8Var.a;
                            if (f3 > 0.0f && f3 < 0.999f) {
                                y57Var4.c0 = f3;
                                this.q3.h(false, f3);
                            }
                        }
                        this.c3 = V0;
                    }
                    if (L0 >= 300) {
                        if (this.S4.c0 < 0.0f) {
                            float f4 = org.telegram.messenger.a.b.getSharedPreferences("media_saved_pos", 0).getFloat(V0, -1.0f);
                            if (f4 > 0.0f && f4 < 0.999f) {
                                this.S4.c0 = f4;
                                this.q3.h(false, f4);
                            }
                        }
                        this.b3 = V0;
                    }
                }
            }
            bic bicVar2 = this.G2;
            if (arrayList != null) {
                y57 y57Var5 = this.S4;
                int i = bic.k0;
                if (y57Var5 != null) {
                    long B0 = y57.B0(y57Var5.k);
                    int e1 = y57Var5.e1();
                    String string = org.telegram.messenger.a.b.getSharedPreferences("media_saved_pos", 0).getString(B0 + "_" + e1 + "q2", "");
                    if (!TextUtils.isEmpty(string)) {
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList.get(i2);
                            i2++;
                            yhcVar = (yhc) obj;
                            StringBuilder sb = new StringBuilder();
                            f = f2;
                            sb.append(yhcVar.b);
                            sb.append("x");
                            sb.append(yhcVar.c);
                            sb.append(yhcVar.a ? "s" : "");
                            if (TextUtils.equals(string, sb.toString())) {
                                break;
                            } else {
                                f2 = f;
                            }
                        }
                    }
                }
                f = f2;
                yhcVar = null;
                bicVar2.j0(arrayList, yhcVar);
            } else {
                f = 0.0f;
                bicVar2.h0(j, uri, "other");
            }
            L2();
            b74 b74Var = this.G2.d;
            if (b74Var != null) {
                ce8 ce8Var = new ce8(this);
                b74Var.y1();
                oi8 U0 = b74Var.U0(b74Var.x);
                yye.p(!U0.f);
                U0.c = (byte) 7;
                yye.p(!U0.f);
                U0.d = ce8Var;
                U0.b();
            }
            N2();
            this.G2.t0(z);
            if (!this.s4) {
                V();
            }
        } else {
            f = 0.0f;
        }
        y57 y57Var6 = this.S4;
        int i3 = bic.k0;
        if (y57Var6 != null) {
            SharedPreferences sharedPreferences = org.telegram.messenger.a.b.getSharedPreferences("media_saved_pos", 0);
            String str = y57.B0(y57Var6.k) + "_" + y57Var6.e1() + "loop";
            if (sharedPreferences.contains(str)) {
                bool = Boolean.valueOf(sharedPreferences.getBoolean(str, false));
                if (!z3) {
                    this.Z2 = false;
                    z5 = false;
                } else if (bool != null) {
                    z5 = bool.booleanValue();
                    this.Z2 = z5;
                } else {
                    y57 y57Var7 = this.S4;
                    z5 = (y57Var7 != null && y57Var7.L0() <= 30.0d) || ((bf8Var = this.i7) != null && bf8Var.e(this.O4));
                    this.Z2 = z5;
                }
                this.i3.c(z5);
                this.G2.r0(this.Z2);
                this.t0.f(this.Z2);
                this.t0.setSelectorColor(!this.Z2 ? 259241196 : 268435455);
                y57Var = this.S4;
                if (y57Var != null) {
                    float f5 = y57Var.c0;
                    if (f5 >= f) {
                        this.a3 = f5;
                        y57Var.c0 = -1.0f;
                    }
                }
                botInlineResult = this.X4;
                if (botInlineResult == null && (botInlineResult.type.equals(MediaStreamTrack.VIDEO_TRACK_KIND) || y57.J4(this.X4.document))) {
                    this.j0.setVisibility(0);
                    this.j0.setPadding(0, 0, gl.M(84.0f), 0);
                    this.Q0.setVisibility(8);
                } else {
                    this.j0.setPadding(0, 0, 0, 0);
                }
                if (this.i7 != null) {
                    this.j0.setVisibility(0);
                }
                bf8Var2 = this.i7;
                if (bf8Var2 == null && bf8Var2.e(this.O4) && !this.i7.a(this.O4)) {
                    Y1(false, true);
                } else {
                    if (!this.s1 && !z3) {
                        z7 = true;
                    }
                    Y1(z7, true);
                }
                if (!this.s1) {
                    int i4 = this.Y2 ? 3000 : 1000;
                    nd8 nd8Var = this.y2;
                    if (!J0() && ((y57Var2 = this.S4) == null || !y57Var2.q4())) {
                        gl.r(nd8Var);
                        gl.e3(nd8Var, i4);
                    }
                }
                if (this.S4 != null) {
                    this.G2.u0(this.u1);
                }
                this.G8 = z2;
            }
        }
        bool = null;
        if (!z3) {
        }
        this.i3.c(z5);
        this.G2.r0(this.Z2);
        this.t0.f(this.Z2);
        this.t0.setSelectorColor(!this.Z2 ? 259241196 : 268435455);
        y57Var = this.S4;
        if (y57Var != null) {
        }
        botInlineResult = this.X4;
        if (botInlineResult == null) {
        }
        this.j0.setPadding(0, 0, 0, 0);
        if (this.i7 != null) {
        }
        bf8Var2 = this.i7;
        if (bf8Var2 == null) {
        }
        if (!this.s1) {
            z7 = true;
        }
        Y1(z7, true);
        if (!this.s1) {
        }
        if (this.S4 != null) {
        }
        this.G8 = z2;
    }

    public final void t2(boolean z, boolean z2) {
        u2(z, z2, re8.e);
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0015, code lost:
    
        if (r2 > r3) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0024, code lost:
    
        if (r2 > r3) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u(boolean z) {
        float f = this.W5;
        float f2 = this.X5;
        I2(this.Z5);
        float f3 = this.W5;
        float f4 = this.D6;
        if (f3 >= f4) {
            f4 = this.E6;
        }
        f = f4;
        float f5 = this.X5;
        float f6 = this.F6;
        if (f5 >= f6) {
            f6 = this.G6;
        }
        f2 = f6;
        b(this.Z5, f, f2, z);
    }

    public final RenderNode u0(ColorMatrix colorMatrix) {
        RenderNode renderNode;
        if (this.P8 == null) {
            renderNode = null;
        } else {
            renderNode = this.Q8;
            if (renderNode == null) {
                xk1.p();
                renderNode = new RenderNode("pv_s_blur_false");
                float a = dr3.a(gl.M(40.0f), 6.0f);
                renderNode.setRenderEffect(RenderEffect.createBlurEffect(a, a, Shader.TileMode.CLAMP));
                this.Q8 = renderNode;
            }
            int ceil = (int) Math.ceil(this.P8.getWidth() / 6.0f);
            int ceil2 = (int) Math.ceil(this.P8.getHeight() / 6.0f);
            if ((!renderNode.hasDisplayList()) | renderNode.setPosition(0, 0, ceil, ceil2)) {
                RecordingCanvas beginRecording = renderNode.beginRecording();
                beginRecording.save();
                beginRecording.scale(ceil / this.P8.getWidth(), ceil2 / this.P8.getHeight());
                beginRecording.drawRenderNode(this.P8);
                beginRecording.restore();
                renderNode.endRecording();
            }
        }
        if (renderNode == null) {
            return null;
        }
        hhb hhbVar = this.R8;
        hhbVar.a = 0L;
        hhbVar.b = false;
        for (float f : colorMatrix.getArray()) {
            hhbVar.c(f);
        }
        hhbVar.a(0L);
        long j = hhbVar.b ? -1L : hhbVar.a;
        RenderNode renderNode2 = (RenderNode) this.S8.f(j);
        if (renderNode2 == null) {
            xk1.p();
            RenderNode renderNode3 = new RenderNode("pv_mat_" + j + "_false");
            renderNode3.setRenderEffect(RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(colorMatrix)));
            renderNode2 = renderNode3;
        }
        if ((!renderNode2.hasDisplayList()) | renderNode2.setPosition(0, 0, renderNode.getWidth(), renderNode.getHeight())) {
            renderNode2.beginRecording().drawRenderNode(renderNode);
            renderNode2.endRecording();
        }
        return renderNode2;
    }

    public final void u1() {
        a6b a6bVar = this.o5;
        if (a6bVar == null || this.d2 != 11) {
            return;
        }
        if (this.A7) {
            a6bVar.c();
        } else {
            a6bVar.m(this.B4.n(), this.B4.V, h0(this.t4), f0(), new ec8(this, (byte) 0));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x012d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u2(boolean z, boolean z2, re8 re8Var) {
        float f;
        int i;
        cf8 cf8Var;
        ie8 ie8Var;
        float f2;
        boolean z3;
        int i2;
        b6 b6Var;
        cf8 cf8Var2;
        View view;
        boolean z4;
        Property property;
        boolean z5;
        ie8 ie8Var2;
        boolean z6;
        if (this.t4 == 0) {
            int i3 = this.n6;
            if (i3 == 0 || i3 == -1) {
                AnimatorSet animatorSet = this.M;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                if (z) {
                    this.G.setVisibility(0);
                    if (this.j0.getTag() != null) {
                        this.j0.setVisibility(0);
                    }
                    if (this.R1.getTag() != null) {
                        this.R1.setVisibility(0);
                        zd8 zd8Var = this.s3;
                        if (zd8Var != null) {
                            zd8Var.requestLayout();
                        }
                    }
                }
                this.K = z;
                ne8 ne8Var = this.g0;
                if (ne8Var != null) {
                    ne8Var.setTouchDisabled(z);
                }
                if (re8Var.c) {
                    H2(z);
                }
                if (this.l3 && this.P3 && z) {
                    A1();
                } else {
                    gl.r(this.y2);
                }
                if (!z) {
                    w21.d(this.f0);
                }
                float O = gl.O(24.0f);
                this.i3.c(re8Var.d && this.Z2);
                kf8 kf8Var = this.i3;
                boolean z7 = re8Var.d;
                if (kf8Var.c != z7) {
                    kf8Var.c = z7;
                    if (!z7) {
                        kf8Var.setTranslationY(0.0f);
                    }
                    kf8Var.a(kf8Var.a);
                }
                kd8[] kd8VarArr = this.X0;
                ImageView[] imageViewArr = this.y3;
                if (!z2) {
                    x10 x10Var = this.G;
                    if (z) {
                        wb1 c0 = c0();
                        pd8 pd8Var = this.W1;
                        if (c0 != pd8Var || pd8Var.M.c()) {
                            f = 1.0f;
                            x10Var.setAlpha(f);
                            if (imageViewArr[0].getTranslationX() != 0.0f && this.z3) {
                                imageViewArr[0].setAlpha(!z ? 1.0f : 0.0f);
                            }
                            for (i = 0; i < 3; i++) {
                                imageViewArr[i].setTranslationY(z ? 0.0f : O);
                            }
                            this.G.setTranslationY(!z ? 0.0f : -O);
                            cf8Var = this.O;
                            if (cf8Var != null) {
                                cf8Var.setAlpha(z ? 1.0f : 0.0f);
                                this.O.setTranslationY(z ? 0.0f : -O);
                            }
                            this.j0.setAlpha(!z ? 1.0f : 0.0f);
                            this.j0.setTranslationY(!z ? 0.0f : O);
                            this.k0.setAlpha(!z ? 1.0f : 0.0f);
                            this.m1.setAlpha((z || this.G7 == 3) ? 0.0f : 1.0f);
                            this.m1.setTranslationY((z || this.G7 == 3) ? O : 0.0f);
                            if (!this.j2 && (ie8Var = this.U1) != null) {
                                ie8Var.setAlpha(!z ? 1.0f : 0.0f);
                                ie8 ie8Var3 = this.U1;
                                if (z) {
                                    O = 0.0f;
                                }
                                ie8Var3.setTranslationY(O);
                            }
                            this.i3.b(!z ? 1.0f : 0.0f);
                            if (this.f1.getTag() != null) {
                                this.f1.setAlpha(z ? 1.0f : 0.0f);
                            }
                            if (this.g1.getTag() != null) {
                                this.g1.setAlpha(z ? 1.0f : 0.0f);
                            }
                            if (this.l3 || !this.P3) {
                                return;
                            }
                            kd8VarArr[0].e(1, z ? 1.0f : 0.0f, false);
                            return;
                        }
                    }
                    f = 0.0f;
                    x10Var.setAlpha(f);
                    if (imageViewArr[0].getTranslationX() != 0.0f) {
                        imageViewArr[0].setAlpha(!z ? 1.0f : 0.0f);
                    }
                    while (i < 3) {
                    }
                    this.G.setTranslationY(!z ? 0.0f : -O);
                    cf8Var = this.O;
                    if (cf8Var != null) {
                    }
                    this.j0.setAlpha(!z ? 1.0f : 0.0f);
                    this.j0.setTranslationY(!z ? 0.0f : O);
                    this.k0.setAlpha(!z ? 1.0f : 0.0f);
                    this.m1.setAlpha((z || this.G7 == 3) ? 0.0f : 1.0f);
                    this.m1.setTranslationY((z || this.G7 == 3) ? O : 0.0f);
                    if (!this.j2) {
                        ie8Var.setAlpha(!z ? 1.0f : 0.0f);
                        ie8 ie8Var32 = this.U1;
                        if (z) {
                        }
                        ie8Var32.setTranslationY(O);
                    }
                    this.i3.b(!z ? 1.0f : 0.0f);
                    if (this.f1.getTag() != null) {
                    }
                    if (this.g1.getTag() != null) {
                    }
                    if (this.l3) {
                        return;
                    } else {
                        return;
                    }
                }
                ArrayList arrayList = new ArrayList();
                x10 x10Var2 = this.G;
                Property property2 = View.ALPHA;
                if (z) {
                    wb1 c02 = c0();
                    pd8 pd8Var2 = this.W1;
                    if (c02 != pd8Var2 || pd8Var2.M.c()) {
                        f2 = 1.0f;
                        arrayList.add(ObjectAnimator.ofFloat(x10Var2, (Property<x10, Float>) property2, f2));
                        z3 = re8Var.d;
                        x10 x10Var3 = this.G;
                        if (z3) {
                            x10Var3.setTranslationY(0.0f);
                        } else {
                            arrayList.add(ObjectAnimator.ofFloat(x10Var3, (Property<x10, Float>) View.TRANSLATION_Y, z ? 0.0f : -O));
                        }
                        if (this.z3) {
                            arrayList.add(ObjectAnimator.ofFloat(imageViewArr[0], (Property<ImageView, Float>) property2, z ? 1.0f : 0.0f));
                        }
                        for (i2 = 1; i2 < 3; i2++) {
                            imageViewArr[i2].setTranslationY(z ? 0.0f : O);
                        }
                        if (re8Var.d) {
                            imageViewArr[0].setTranslationY(0.0f);
                        } else {
                            arrayList.add(ObjectAnimator.ofFloat(imageViewArr[0], (Property<ImageView, Float>) View.TRANSLATION_Y, z ? 0.0f : O));
                        }
                        b6Var = this.j0;
                        if (b6Var != null) {
                            arrayList.add(ObjectAnimator.ofFloat(b6Var, (Property<b6, Float>) View.ALPHA, z ? 1.0f : 0.0f));
                            boolean z8 = re8Var.d;
                            b6 b6Var2 = this.j0;
                            if (z8) {
                                arrayList.add(ObjectAnimator.ofFloat(b6Var2, (Property<b6, Float>) View.TRANSLATION_Y, z ? 0.0f : O));
                            } else {
                                b6Var2.setTranslationY(0.0f);
                            }
                        }
                        cf8Var2 = this.O;
                        if (cf8Var2 != null) {
                            arrayList.add(ObjectAnimator.ofFloat(cf8Var2, (Property<cf8, Float>) View.ALPHA, z ? 1.0f : 0.0f));
                            boolean z9 = re8Var.d;
                            cf8 cf8Var3 = this.O;
                            if (z9) {
                                arrayList.add(ObjectAnimator.ofFloat(cf8Var3, (Property<cf8, Float>) View.TRANSLATION_Y, z ? 0.0f : -O));
                            } else {
                                cf8Var3.setTranslationY(0.0f);
                            }
                        }
                        view = this.k0;
                        if (view != null) {
                            arrayList.add(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, z ? 1.0f : 0.0f));
                        }
                        z4 = this.l3;
                        kf8 kf8Var2 = this.i3;
                        if (z4) {
                            kf8Var2.b(z ? 1.0f : 0.0f);
                        } else {
                            arrayList.add(ObjectAnimator.ofFloat(kf8Var2, (Property<kf8, Float>) i9, z ? 1.0f : 0.0f));
                        }
                        ue5 ue5Var = this.m1;
                        property = View.ALPHA;
                        arrayList.add(ObjectAnimator.ofFloat(ue5Var, (Property<ue5, Float>) property, !z ? 1.0f : 0.0f));
                        byte b = 2;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ofFloat.addUpdateListener(new pc8());
                        arrayList.add(ofFloat);
                        z5 = re8Var.d;
                        ue5 ue5Var2 = this.m1;
                        if (z5) {
                            ue5Var2.setTranslationY(0.0f);
                        } else {
                            arrayList.add(ObjectAnimator.ofFloat(ue5Var2, (Property<ue5, Float>) View.TRANSLATION_Y, z ? 0.0f : O));
                        }
                        if (!this.j2 && (ie8Var2 = this.U1) != null) {
                            arrayList.add(ObjectAnimator.ofFloat(ie8Var2, (Property<ie8, Float>) property, !z ? 1.0f : 0.0f));
                            z6 = re8Var.d;
                            ie8 ie8Var4 = this.U1;
                            if (z6) {
                                ie8Var4.setTranslationY(0.0f);
                            } else {
                                Property property3 = View.TRANSLATION_Y;
                                if (z) {
                                    O = 0.0f;
                                }
                                arrayList.add(ObjectAnimator.ofFloat(ie8Var4, (Property<ie8, Float>) property3, O));
                            }
                        }
                        if (this.l3 && this.P3) {
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(kd8VarArr[0].m[1], !z ? 1.0f : 0.0f);
                            ofFloat2.addUpdateListener(new wb8(this, (byte) 13));
                            arrayList.add(ofFloat2);
                        }
                        if (this.f1.getTag() != null) {
                            arrayList.add(ObjectAnimator.ofFloat(this.f1, (Property<c7, Float>) property, z ? 1.0f : 0.0f));
                        }
                        if (this.g1.getTag() != null) {
                            arrayList.add(ObjectAnimator.ofFloat(this.g1, (Property<wa6, Float>) property, z ? 1.0f : 0.0f));
                        }
                        if (this.h1.getTag() != null) {
                            arrayList.add(ObjectAnimator.ofFloat(this.h1, (Property<md8, Float>) property, z ? 1.0f : 0.0f));
                        }
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        this.M = animatorSet2;
                        animatorSet2.playTogether(arrayList);
                        this.M.setDuration(re8Var.a);
                        this.M.setInterpolator(re8Var.b);
                        this.M.addListener(new ee8(this, z, b));
                        this.M.start();
                    }
                }
                f2 = 0.0f;
                arrayList.add(ObjectAnimator.ofFloat(x10Var2, (Property<x10, Float>) property2, f2));
                z3 = re8Var.d;
                x10 x10Var32 = this.G;
                if (z3) {
                }
                if (this.z3) {
                }
                while (i2 < 3) {
                }
                if (re8Var.d) {
                }
                b6Var = this.j0;
                if (b6Var != null) {
                }
                cf8Var2 = this.O;
                if (cf8Var2 != null) {
                }
                view = this.k0;
                if (view != null) {
                }
                z4 = this.l3;
                kf8 kf8Var22 = this.i3;
                if (z4) {
                }
                ue5 ue5Var3 = this.m1;
                property = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(ue5Var3, (Property<ue5, Float>) property, !z ? 1.0f : 0.0f));
                byte b2 = 2;
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat3.addUpdateListener(new pc8());
                arrayList.add(ofFloat3);
                z5 = re8Var.d;
                ue5 ue5Var22 = this.m1;
                if (z5) {
                }
                if (!this.j2) {
                    arrayList.add(ObjectAnimator.ofFloat(ie8Var2, (Property<ie8, Float>) property, !z ? 1.0f : 0.0f));
                    z6 = re8Var.d;
                    ie8 ie8Var42 = this.U1;
                    if (z6) {
                    }
                }
                if (this.l3) {
                    ValueAnimator ofFloat22 = ValueAnimator.ofFloat(kd8VarArr[0].m[1], !z ? 1.0f : 0.0f);
                    ofFloat22.addUpdateListener(new wb8(this, (byte) 13));
                    arrayList.add(ofFloat22);
                }
                if (this.f1.getTag() != null) {
                }
                if (this.g1.getTag() != null) {
                }
                if (this.h1.getTag() != null) {
                }
                AnimatorSet animatorSet22 = new AnimatorSet();
                this.M = animatorSet22;
                animatorSet22.playTogether(arrayList);
                this.M.setDuration(re8Var.a);
                this.M.setInterpolator(re8Var.b);
                this.M.addListener(new ee8(this, z, b2));
                this.M.start();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v26, types: [y57] */
    /* JADX WARN: Type inference failed for: r7v29 */
    /* JADX WARN: Type inference failed for: r7v30 */
    /* JADX WARN: Type inference failed for: r7v32 */
    public final void v(final int i, final boolean z) {
        boolean z2;
        final boolean z3;
        final boolean z4;
        boolean z5;
        final File file;
        final ka8 ka8Var;
        final ?? r7;
        ka8 ka8Var2;
        File file2;
        File K;
        File K2;
        boolean z6;
        km kmVar;
        int i2 = this.O4;
        byte b = 2;
        int i3 = i == 1 ? i2 + 1 : i == 2 ? i2 - 1 : i2;
        byte b2 = 3;
        if (this.b5[i] == null) {
            if (!this.f7.isEmpty() && i3 >= 0 && i3 < this.f7.size()) {
                Object obj = this.f7.get(i3);
                if (obj instanceof rp6) {
                    rp6 rp6Var = (rp6) obj;
                    if (rp6Var.b && (!rp6Var.d() || (!rp6Var.j() && this.d2 != 11))) {
                        this.X0[i].d(3, z, true);
                        return;
                    }
                }
            }
            this.X0[i].d(-1, z, true);
            return;
        }
        boolean s = (i == 0 && i2 == 0 && (kmVar = this.k2) != null) ? kmVar.s() : false;
        File file3 = null;
        if (this.S4 == null) {
            if (this.X4 == null) {
                if (this.Y4 != null) {
                    if (i3 < 0 || i3 >= this.a7.size()) {
                        this.X0[i].d(-1, z, true);
                        return;
                    }
                    io5 io5Var = (io5) this.a7.get(i3);
                    if (io5Var != null) {
                        tc4.H(this.U);
                        K = tc4.K(io5Var.f, n0(io5Var), false, true);
                        tc4.H(this.U);
                        K2 = tc4.K(io5Var.f, n0(io5Var), true, true);
                    } else {
                        K2 = null;
                        K = null;
                    }
                } else if (this.a5 != null) {
                    if (i3 < 0 || i3 >= this.d7.size()) {
                        this.X0[i].d(-1, z, true);
                        return;
                    }
                    z0a z0aVar = (z0a) this.d7.get(i3);
                    tc4.H(this.U);
                    K = tc4.K(z0aVar, null, true, true);
                    tc4.H(this.U);
                    K2 = tc4.K(z0aVar, null, false, true);
                } else if (this.d5 != null) {
                    file2 = new File(tc4.A(3), this.b5[i]);
                    file = new File(tc4.A(4), this.b5[i]);
                    z3 = false;
                    z4 = false;
                    z5 = false;
                } else {
                    bf8 bf8Var = this.i7;
                    if (bf8Var != null) {
                        File b3 = bf8Var.b(i3);
                        boolean z7 = this.i7.a(i3) || this.i7.e(i3);
                        z3 = z7 && kha.x0 && (this.i7.d(i3) instanceof TLRPC.Document);
                        z5 = Z1(i3);
                        z4 = z7;
                        file = null;
                        ka8Var2 = null;
                        file3 = b3;
                        z2 = false;
                        ka8Var = ka8Var2;
                        r7 = ka8Var2;
                    } else {
                        z2 = false;
                        z3 = false;
                        z4 = false;
                        z5 = false;
                        file = null;
                        ka8Var = null;
                        r7 = 0;
                    }
                }
                z3 = false;
                z4 = false;
                z5 = false;
                r7 = 0;
                file3 = K;
                ka8Var = null;
                file = K2;
                z2 = false;
            } else {
                if (i3 < 0 || i3 >= this.f7.size()) {
                    this.X0[i].d(-1, z, true);
                    return;
                }
                TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) this.f7.get(i3);
                if (botInlineResult.type.equals(MediaStreamTrack.VIDEO_TRACK_KIND) || y57.J4(botInlineResult.document)) {
                    if (botInlineResult.document != null) {
                        tc4.H(this.U);
                        file2 = tc4.J(botInlineResult.document);
                    } else if (botInlineResult.content instanceof TLRPC.TL_webDocument) {
                        file2 = new File(tc4.A(4), Utilities.a(botInlineResult.content.url) + "." + ho5.x(botInlineResult.content.url, "mp4"));
                    } else {
                        file2 = null;
                    }
                    z6 = true;
                } else {
                    if (botInlineResult.document != null) {
                        file2 = new File(tc4.A(3), this.b5[i]);
                    } else if (botInlineResult.photo != null) {
                        file2 = new File(tc4.A(0), this.b5[i]);
                    } else {
                        z6 = false;
                        file2 = null;
                    }
                    z6 = false;
                }
                z4 = z6;
                z3 = false;
                z5 = false;
                file = new File(tc4.A(4), this.b5[i]);
            }
            ka8Var2 = null;
            file3 = file2;
            z2 = z5;
            ka8Var = ka8Var2;
            r7 = ka8Var2;
        } else {
            if (i3 < 0 || i3 >= this.X6.size()) {
                this.X0[i].d(-1, z, true);
                return;
            }
            y57 y57Var = (y57) this.X6.get(i3);
            z5 = a2(y57Var);
            if (this.B5 == 1 && !y57Var.x()) {
                this.X0[i].d(-1, z, true);
                return;
            }
            File file4 = !TextUtils.isEmpty(y57Var.k.attachPath) ? new File(y57Var.k.attachPath) : null;
            ka8 ka8Var3 = ((y57.n1(y57Var.k) instanceof TLRPC.TL_messageMediaWebPage) && y57.n1(y57Var.k).webpage != null && y57.n1(y57Var.k).webpage.document == null) ? new ka8(this, m0(i3, null), b) : new ka8(this, y57Var.k, b2);
            if (y57.K4(y57Var.k)) {
                file = null;
                file3 = file4;
                z3 = (kha.x0 && y57Var.B() && !fg3.B(y57.B0(y57Var.k))) || y57Var.D2(true);
                z2 = false;
                ka8Var = ka8Var3;
                r7 = y57Var;
                z4 = true;
            } else {
                z2 = false;
                file = null;
                ka8Var = ka8Var3;
                file3 = file4;
                r7 = y57Var;
                z3 = false;
                z4 = false;
            }
        }
        boolean z8 = ((i == 0 && this.k5) || !z5) ? z2 : true;
        final boolean z9 = s;
        final File file5 = file3;
        final boolean z10 = z8;
        Utilities.e.c(new Runnable() { // from class: ac8
            @Override // java.lang.Runnable
            public final void run() {
                y57 y57Var2;
                cv1 cv1Var;
                TLRPC.Document F0;
                Drawable[] drawableArr = PhotoViewer.d9;
                boolean z11 = z9;
                final File file6 = file5;
                if (!z11 && file6 != null) {
                    z11 = file6.exists();
                }
                File file7 = file;
                ka8 ka8Var4 = ka8Var;
                File file8 = null;
                if (file7 == null && ka8Var4 != null) {
                    file7 = ka8Var4.e();
                } else if (ka8Var4 != null) {
                    file8 = ka8Var4.e();
                }
                final File file9 = file7;
                if (!z11 && file9 != null) {
                    z11 = file9.exists();
                }
                if (!z11 && file8 != null) {
                    z11 = file8.exists();
                }
                final boolean z12 = z11;
                final PhotoViewer photoViewer = PhotoViewer.this;
                final int i4 = i;
                final boolean z13 = z3;
                if (!z12 && i4 != 0 && (y57Var2 = r7) != null && z13 && vq3.q(photoViewer.U).b(y57Var2.k) != 0 && (((cv1Var = photoViewer.k4) == null || cv1Var.h == null) && !y57.Q5(y57Var2.k) && (F0 = y57Var2.F0()) != null)) {
                    tc4.H(photoViewer.U).Y(F0, y57Var2, 0, 10);
                }
                final boolean z14 = z4;
                final boolean z15 = z10;
                final boolean z16 = z;
                gl.d3(new Runnable() { // from class: ic8
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z17;
                        Drawable[] drawableArr2 = PhotoViewer.d9;
                        PhotoViewer photoViewer2 = PhotoViewer.this;
                        String[] strArr = photoViewer2.b5;
                        kd8[] kd8VarArr = photoViewer2.X0;
                        int i5 = i4;
                        File file10 = file6;
                        boolean z18 = z14;
                        boolean z19 = z16;
                        boolean z20 = true;
                        if (!(file10 == null && file9 == null) && ((z17 = z12) || z13)) {
                            if (i5 != 0 || !photoViewer2.P3) {
                                if (!z18 || (z15 && !(i5 == 0 && photoViewer2.X2))) {
                                    kd8VarArr[i5].d(-1, z19, true);
                                } else {
                                    kd8VarArr[i5].d(3, z19, true);
                                }
                            }
                            if (i5 == 0 && !photoViewer2.p0.y()) {
                                if (z17) {
                                    photoViewer2.p0.u(8);
                                } else {
                                    boolean T = tc4.H(photoViewer2.U).T(strArr[i5]);
                                    r7 r7Var = photoViewer2.p0;
                                    if (T) {
                                        r7Var.S(8);
                                    } else {
                                        r7Var.u(8);
                                    }
                                }
                            }
                        } else {
                            if (!z18) {
                                kd8VarArr[i5].d(0, z19, true);
                            } else if (tc4.H(photoViewer2.U).T(strArr[i5])) {
                                kd8VarArr[i5].d(1, false, true);
                            } else {
                                kd8VarArr[i5].d(2, false, true);
                            }
                            Float s2 = ho5.z().s(strArr[i5]);
                            if (s2 == null) {
                                s2 = Float.valueOf(0.0f);
                            }
                            kd8VarArr[i5].f(false, s2.floatValue());
                        }
                        if (i5 == 0) {
                            if (photoViewer2.s4 || (photoViewer2.f7.isEmpty() && (strArr[0] == null || kd8VarArr[0].h == 0))) {
                                z20 = false;
                            }
                            photoViewer2.H6 = z20;
                        }
                    }
                });
            }
        });
    }

    public final void v1(String str, long j, boolean z, float f, float f2, int i, long j2) {
        int parseInt;
        if (this.C8 != null) {
            Utilities.e.a(this.C8);
            this.C8 = null;
        }
        ld8 ld8Var = this.X7;
        ld8Var.a();
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        ld8Var.E = mediaMetadataRetriever;
        boolean z2 = true;
        ld8Var.x = j > 0;
        ld8Var.d = f;
        ld8Var.e = f2;
        float f3 = ld8Var.s;
        if (f3 < f) {
            ld8Var.s = f;
        } else if (f3 > f2) {
            ld8Var.s = f2;
        }
        try {
            if (j > 0) {
                File file = new File(str);
                ParcelFileDescriptor open = ParcelFileDescriptor.open(file, TLObject.FLAG_28);
                ld8Var.y = open;
                ld8Var.E.setDataSource(open.getFileDescriptor(), j, file.length() - j);
            } else {
                mediaMetadataRetriever.setDataSource(str);
            }
            String extractMetadata = ld8Var.E.extractMetadata(9);
            if (extractMetadata != null) {
                ld8Var.a = Long.parseLong(extractMetadata);
            }
            String extractMetadata2 = ld8Var.E.extractMetadata(18);
            if (extractMetadata2 != null) {
                ld8Var.b = Integer.parseInt(extractMetadata2);
            }
            String extractMetadata3 = ld8Var.E.extractMetadata(19);
            if (extractMetadata3 != null) {
                ld8Var.c = Integer.parseInt(extractMetadata3);
            }
            String extractMetadata4 = ld8Var.E.extractMetadata(24);
            if (extractMetadata4 != null && ((parseInt = Integer.parseInt(extractMetadata4)) == 90 || parseInt == 270)) {
                int i2 = ld8Var.b;
                ld8Var.b = ld8Var.c;
                ld8Var.c = i2;
            }
            if (ld8Var.x) {
                ld8Var.f = (float) ((j2 / 1000.0d) / ld8Var.a);
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
        ld8Var.invalidate();
        this.D8 = null;
        if (!z && this.d2 != 1) {
            z2 = false;
        }
        this.r = z2;
        this.e8 = -1;
        this.g8 = 0;
        this.o8 = 25;
        this.z8 = new File(str).length();
        dp3 dp3Var = Utilities.e;
        pe8 pe8Var = new pe8(this, str, j, i);
        this.C8 = pe8Var;
        dp3Var.c(pe8Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v2() {
        int i;
        int i2;
        float f;
        boolean z;
        ef8 ef8Var = this.d;
        if (ef8Var == null || !ef8Var.l()) {
            return;
        }
        c();
        wb1 c0 = c0();
        this.d.E(!r1.z());
        f2(true, true);
        wb1 c02 = c0();
        boolean z2 = this.d.z();
        if (c0 != c02) {
            mb1 mb1Var = c0.f;
            mb1Var.k(true);
            c02.setText(gm.cloneSpans(c0.getText()));
            mb1 mb1Var2 = c02.f;
            mb1Var2.getEditText().setAllowTextEntitiesIntersection(mb1Var.getEditText().getAllowTextEntitiesIntersection());
            if (mb1Var.getEditText().isFocused()) {
                mb1Var2.getEditText().requestFocus();
                mb1Var2.getEditText().setSelection(mb1Var.getEditText().getSelectionStart(), mb1Var.getEditText().getSelectionEnd());
            }
            ob1 ob1Var = c0.N;
            if (ob1Var != null) {
                gl.C2(ob1Var);
                c0.N = null;
            }
            ViewPropertyAnimator animate = this.G.animate();
            if (this.K) {
                wb1 c03 = c0();
                pd8 pd8Var = this.W1;
                if (c03 != pd8Var || !pd8Var.M.c()) {
                    f = 1.0f;
                    animate.alpha(f).start();
                    if (this.Q0.getVisibility() == 0) {
                        if (this.K) {
                            wb1 c04 = c0();
                            pd8 pd8Var2 = this.W1;
                            if (c04 != pd8Var2 || !pd8Var2.M.c()) {
                                z = true;
                                z2(z);
                            }
                        }
                        z = false;
                        z2(z);
                    }
                }
            }
            f = 0.0f;
            animate.alpha(f).start();
            if (this.Q0.getVisibility() == 0) {
            }
        }
        if (ce7.s1(this.U).Y3.getInt("movecaptionhint", 0) >= 24) {
            boolean z3 = g11.a;
        } else {
            SharedPreferences sharedPreferences = ce7.s1(this.U).Y3;
            sharedPreferences.edit().putInt("movecaptionhint", sharedPreferences.getInt("movecaptionhint", 0) + 1).apply();
            e31 e31Var = new e31(z2 ? this.S0 : this.R0, new g63());
            if (z2) {
                i = R.raw.caption_up;
                i2 = 2131748067;
            } else {
                i = R.raw.caption_down;
                i2 = 2131748069;
            }
            w21 I = e31Var.I(i, sc6.M0(i2, null), sc6.M0(z2 ? 2131748066 : 2131748068, null));
            a21 a21Var = I.e;
            if (a21Var instanceof t21) {
                m49 m49Var = ((t21) a21Var).a;
                m49Var.setScaleX(0.8f);
                m49Var.setScaleY(0.8f);
            }
            I.k(!z2);
        }
        od8 od8Var = this.V1;
        if (od8Var != null) {
            mb1 mb1Var3 = od8Var.f;
            mb1Var3.d();
            mb1Var3.k(true);
        }
    }

    public final void w(int i) {
        bic bicVar = this.G2;
        if (bicVar != null && bicVar.d != null && i != bicVar.e0) {
            bicVar.e0 = i;
            ArrayList arrayList = bicVar.O;
            bicVar.v0(false, (arrayList == null || i < 0 || i >= arrayList.size()) ? null : (yhc) bicVar.O.get(i));
        }
        if (i == -1) {
            bic.n0(null, this.S4);
        } else {
            bic bicVar2 = this.G2;
            if (bicVar2 != null) {
                bic.n0(bicVar2.Z(i), this.S4);
            }
        }
        N2();
        this.q0.U(null, null);
        try {
            fo.b(0);
            if (th2.t().w()) {
                th2.t().T(j0());
            }
            bic bicVar3 = this.G2;
            if (bicVar3 != null) {
                fo.z(bicVar3.c0());
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    public final int w0() {
        return this.t2.right;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void w1(boolean z) {
        this.l7 = null;
        gl.r(this.n7);
        cic cicVar = this.k7;
        if (cicVar != null) {
            cicVar.a(this.U, null);
        }
        D0();
        int i = 0;
        Object[] objArr = 0;
        this.E2 = false;
        og8 og8Var = this.U8;
        if (og8Var != null && og8Var.c == 0) {
            this.U8 = null;
            og8Var.h();
        }
        bic bicVar = this.G2;
        HashMap hashMap = f9;
        nd8 nd8Var = this.y2;
        if (bicVar != null) {
            m();
            gl.r(this.x2);
            gl.r(nd8Var);
            if (this.c3 != null) {
                float S = this.G2.S() / this.G2.U();
                String str = this.c3;
                SystemClock.elapsedRealtime();
                hashMap.put(str, new hf8(S));
                y57 y57Var = this.S4;
                if (y57Var != null) {
                    y57Var.l3 = Float.valueOf(S);
                }
            }
            this.G2.l0();
            this.G2 = null;
        } else {
            this.X2 = false;
        }
        if (this.g0 != null) {
            gl.r(nd8Var);
            if (this.c3 != null) {
                float l0 = l0() / z0();
                String str2 = this.c3;
                SystemClock.elapsedRealtime();
                hashMap.put(str2, new hf8(l0));
                y57 y57Var2 = this.S4;
                if (y57Var2 != null) {
                    y57Var2.l3 = Float.valueOf(l0);
                }
            }
        }
        lv3 lv3Var = this.W3;
        if (lv3Var != null) {
            lv3Var.disable();
            this.W3 = null;
        }
        this.s3.a();
        x2(false, false);
        this.s2 = false;
        this.U2 = false;
        if (this.w0.isEnabled()) {
            this.w0.setEnabled(false);
            this.w0.animate().alpha(0.5f).setDuration(175L).withEndAction(null).start();
        }
        if (this.h3) {
            try {
                this.E.getWindow().clearFlags(128);
                this.h3 = false;
            } catch (Exception e) {
                yc4.g(e, true);
            }
        }
        de8 de8Var = this.z2;
        if (de8Var != null) {
            try {
                this.f0.removeView(de8Var);
            } catch (Throwable unused) {
            }
            this.z2 = null;
        }
        k();
        this.A2 = null;
        TextureView textureView = this.C2;
        if (textureView != null) {
            if (textureView instanceof bhc) {
                bhc bhcVar = (bhc) textureView;
                og4 og4Var = bhcVar.b;
                if (og4Var != null) {
                    og4Var.postRunnable(new mg4(og4Var, objArr == true ? 1 : 0));
                }
                bhcVar.a = null;
            }
            this.C2 = null;
        }
        this.c0.e();
        if (this.D2 != null) {
            this.D2 = null;
        }
        if (this.P3) {
            this.P3 = false;
            gl.r(this.h4);
        }
        if (!z && !this.G8 && !this.H8) {
            Y1(false, true);
        }
        kd8 kd8Var = this.X0[0];
        while (true) {
            float[] fArr = kd8Var.n;
            if (i >= fArr.length) {
                kd8Var.a();
                return;
            } else {
                kd8Var.m[i] = 1.0f;
                fArr[i] = 1.0f;
                i++;
            }
        }
    }

    public final void w2(boolean z) {
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        float O = gl.O(24.0f);
        jo0 jo0Var = this.Q0;
        Property property = View.ALPHA;
        arrayList.add(ObjectAnimator.ofFloat(jo0Var, (Property<jo0, Float>) property, z ? 1.0f : 0.0f));
        jo0 jo0Var2 = this.Q0;
        Property property2 = View.TRANSLATION_Y;
        arrayList.add(ObjectAnimator.ofFloat(jo0Var2, (Property<jo0, Float>) property2, z ? 0.0f : O));
        a6b a6bVar = this.o5;
        if (a6bVar != null) {
            arrayList.add(ObjectAnimator.ofFloat(a6bVar, (Property<a6b, Float>) property, z ? 1.0f : 0.0f));
        }
        if (this.o5 != null) {
            arrayList.add(ObjectAnimator.ofFloat(this.r5, (Property<qd8, Float>) property, z ? 1.0f : 0.0f));
        }
        arrayList.add(ObjectAnimator.ofFloat(this.T0, (Property<mi3, Float>) property, z ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(this.T0, (Property<mi3, Float>) property2, z ? 0.0f : O));
        int i = this.d2;
        if (i == 0 || i == 4) {
            arrayList.add(ObjectAnimator.ofFloat(this.O0, (Property<CheckBox, Float>) property, z ? 1.0f : 0.0f));
            arrayList.add(ObjectAnimator.ofFloat(this.O0, (Property<CheckBox, Float>) property2, z ? 0.0f : -O));
            arrayList.add(ObjectAnimator.ofFloat(this.P0, (Property<CounterView, Float>) property, z ? 1.0f : 0.0f));
            arrayList.add(ObjectAnimator.ofFloat(this.P0, (Property<CounterView, Float>) property2, z ? 0.0f : -O));
        }
        animatorSet.playTogether(arrayList);
        animatorSet.setDuration(200L);
        animatorSet.start();
        if (z || !K0()) {
            return;
        }
        y(true);
        mb1 mb1Var = this.V1.f;
        if (mb1Var.e) {
            mb1Var.k(true);
        }
        mb1 mb1Var2 = this.W1.f;
        if (mb1Var2.e) {
            mb1Var2.k(true);
        }
        this.V1.f.d();
        this.W1.f.d();
    }

    public final void x(boolean z, boolean z2, float f) {
        if (f != this.u1) {
            this.u1 = f;
            if (this.S4 != null) {
                SharedPreferences sharedPreferences = org.telegram.messenger.a.b.getSharedPreferences("playback_speed", 0);
                if (Math.abs(this.u1 - 1.0f) < 0.001f) {
                    sharedPreferences.edit().remove("speed" + y57.B0(this.S4.k) + "_" + this.S4.e1()).commit();
                } else {
                    sharedPreferences.edit().putFloat("speed" + y57.B0(this.S4.k) + "_" + this.S4.e1(), this.u1).commit();
                }
            }
            bic bicVar = this.G2;
            if (bicVar != null) {
                bicVar.u0(this.u1);
            }
            ne8 ne8Var = this.g0;
            if (ne8Var != null) {
                ne8Var.setPlaybackSpeed(this.u1);
            }
        }
        S1(true, z);
        if (z2) {
            this.q0.U(null, null);
        }
    }

    public final void x1(int i) {
        if (this.D8 != null) {
            MediaController.z().d(this.D8);
        }
        boolean z = this.H8 && !this.E8;
        this.H8 = false;
        this.F8 = false;
        this.V7.setVisibility(4);
        if (i != 1) {
            this.E8 = false;
            this.X0[0].d(3, false, true);
            if (i == 2) {
                t1(this.U4, this.V4, false, false, this.W4.d, false, 0L);
                this.G2.o0((long) (this.X7.getLeftProgress() * this.n8));
            }
        } else if (this.k8 == this.i8 && this.j8 == this.h8) {
            this.E8 = false;
            kd8 kd8Var = this.X0[0];
            kd8Var.f(kd8Var.h == 0 || kd8Var.k == 0, 0.0f);
            this.X0[0].d(3, false, true);
            if (z) {
                this.F8 = true;
            } else {
                t1(this.U4, this.V4, false, false, this.W4.d, false, 0L);
                this.G2.o0((long) (this.X7.getLeftProgress() * this.n8));
            }
        } else {
            w1(false);
            if (this.D8 == null) {
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.id = 0;
                tL_message.message = "";
                tL_message.media = new TLRPC.TL_messageMediaEmpty();
                tL_message.action = new TLRPC.TL_messageActionEmpty();
                tL_message.dialog_id = this.D5;
                y57 y57Var = new y57(pdc.t0, tL_message, false, false);
                this.D8 = y57Var;
                y57Var.k.attachPath = new File(tc4.A(4), "video_preview.mp4").getAbsolutePath();
                this.D8.r0 = new fhc();
                fhc fhcVar = this.D8.r0;
                fhcVar.g = this.g8;
                fhcVar.h = this.h8;
                this.D8.r0.i = this.i8;
                fhc fhcVar2 = this.D8.r0;
                fhcVar2.n = this.o8;
                Uri uri = this.V4;
                if (uri == null) {
                    fhcVar2.o = uri.getPath();
                } else {
                    fhcVar2.o = uri.getPath();
                }
            }
            fhc fhcVar3 = this.D8.r0;
            long j = this.r8;
            fhcVar3.a = j;
            long j2 = this.s8;
            fhcVar3.b = j2;
            if (j == -1) {
                j = 0;
            }
            if (j2 == -1) {
                j2 = (long) (this.n8 * 1000.0f);
            }
            if (j2 - j > 5000000) {
                fhcVar3.b = j + 5000000;
            }
            fhcVar3.m = this.l8;
            this.D8.r0.k = this.j8;
            this.D8.r0.l = this.k8;
            fhc fhcVar4 = this.D8.r0;
            fhcVar4.X = true;
            fhcVar4.v = (long) (this.n8 * 1000.0f);
            if (!MediaController.z().k0(this.D8, true, true, true)) {
                this.E8 = true;
            }
            this.H8 = true;
            kd8 kd8Var2 = this.X0[0];
            kd8Var2.f(kd8Var2.h == 0 || kd8Var2.k == 0, 0.0f);
            this.X0[0].d(0, false, true);
        }
        this.f0.invalidate();
    }

    public final void x2(boolean z, boolean z2) {
        yb8 yb8Var = this.y;
        gl.r(yb8Var);
        if (!z2) {
            AnimatorSet animatorSet = this.x;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.x = null;
            }
            this.Y0.setAlpha(z ? 1.0f : 0.0f);
            this.Y0.setVisibility(z ? 0 : 4);
            return;
        }
        y2(z);
        AnimatorSet animatorSet2 = this.x;
        if (!z) {
            if (animatorSet2 != null) {
                animatorSet2.cancel();
                y2(false);
                return;
            }
            return;
        }
        if (animatorSet2 != null) {
            animatorSet2.cancel();
            this.x = null;
        }
        if (!this.R3) {
            gl.e3(yb8Var, 500L);
        } else {
            this.R3 = false;
            y2(true);
        }
    }

    public final void y(boolean z) {
        int i = this.O4;
        if (i < 0 || i >= this.f7.size() || !K0()) {
            return;
        }
        if (z) {
            c();
        }
        c0().p();
    }

    public final int y0(int i) {
        kqb kqbVar = this.w2;
        return kqbVar != null ? kqbVar.h(i) : pqb.w0(null, i, false);
    }

    public final float y1() {
        return z1(true);
    }

    public final void y2(boolean z) {
        if (z) {
            this.Y0.setVisibility(0);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        this.x = animatorSet;
        animatorSet.playTogether(ObjectAnimator.ofFloat(this.Y0, (Property<gi1, Float>) View.ALPHA, z ? 1.0f : 0.0f));
        this.x.setDuration(200L);
        this.x.addListener(new ee8(this, z, (byte) 1));
        this.x.start();
    }

    public final void z() {
        he8 he8Var = this.M1;
        Activity activity = this.E;
        yb8 yb8Var = new yb8(this, (byte) 1);
        if (he8Var.v1) {
            he8Var.y0(false);
            return;
        }
        if (he8Var.U1) {
            he8Var.i0(true);
            return;
        }
        if (he8Var.D0 && he8Var.C0 != null) {
            he8Var.t0(null, true);
            return;
        }
        if (!he8Var.p0.a()) {
            yb8Var.run();
            return;
        }
        if (activity == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, he8Var.A1, activity);
        String M0 = sc6.M0(2131746997, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.U = M0;
        hdVar.S = sc6.M0(2131751362, null);
        alertDialog$Builder.j(sc6.M0(2131747299, null), new b15((Object) yb8Var, (byte) 17));
        alertDialog$Builder.g(sc6.M0(2131752562, null), null);
        b2(alertDialog$Builder);
    }

    public final long z0() {
        ne8 ne8Var = this.g0;
        if (ne8Var != null && ne8Var.y) {
            return ne8Var.getVideoDuration();
        }
        bic bicVar = this.G2;
        if (bicVar == null) {
            return 0L;
        }
        return bicVar.U();
    }

    public final float z1(boolean z) {
        int i;
        if (this.d2 != 11) {
            return 1.0f;
        }
        int h0 = h0(this.t4);
        if (h0 == 0) {
            h0 = gl.q.x;
        }
        float A = b00.A(20.0f, h0, 1) / h0;
        if (z) {
            int q = this.B4.q();
            int o = this.B4.o();
            if ((q <= 1 || o <= 1) && (i = this.O4) >= 0) {
                ArrayList arrayList = this.f7;
                if (i < arrayList.size()) {
                    Object obj = arrayList.get(this.O4);
                    if (obj instanceof rp6) {
                        rp6 rp6Var = (rp6) obj;
                        q = rp6Var.F;
                        o = rp6Var.G;
                        if ((rp6Var.J / 90) % 2 != 0) {
                            o = q;
                            q = o;
                        }
                    }
                }
            }
            if (q > 1 && o > 1 && q > o) {
                return (q / o) * A;
            }
        }
        return A;
    }

    public final void z2(boolean z) {
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        float O = gl.O(24.0f);
        int i = this.d2;
        if (i == 0 || i == 4) {
            CheckBox checkBox = this.O0;
            Property property = View.ALPHA;
            arrayList.add(ObjectAnimator.ofFloat(checkBox, (Property<CheckBox, Float>) property, z ? 1.0f : 0.0f));
            CheckBox checkBox2 = this.O0;
            Property property2 = View.TRANSLATION_Y;
            arrayList.add(ObjectAnimator.ofFloat(checkBox2, (Property<CheckBox, Float>) property2, z ? 0.0f : -O));
            arrayList.add(ObjectAnimator.ofFloat(this.P0, (Property<CounterView, Float>) property, z ? 1.0f : 0.0f));
            arrayList.add(ObjectAnimator.ofFloat(this.P0, (Property<CounterView, Float>) property2, z ? 0.0f : -O));
        }
        animatorSet.playTogether(arrayList);
        animatorSet.setDuration(200L);
        animatorSet.start();
    }

    @Override // nv4
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override // b94
    public final void v0(float f, int i) {
    }
}
