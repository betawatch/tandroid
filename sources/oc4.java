// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.text.style.ParagraphStyle;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.URLSpan;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class oc4 extends FrameLayout implements tz5 {
    public static final /* synthetic */ int R0 = 0;
    public final Rect A0;
    public final jc4[] B0;
    public int C0;
    public int D0;
    public int E;
    public int E0;
    public String F;
    public int F0;
    public boolean G;
    public int[] G0;
    public final Drawable H;
    public int[] H0;
    public final b6 I;
    public String[] I0;
    public final vc4 J;
    public float J0;
    public final fc4 K;
    public final Paint K0;
    public final jd L;
    public final TextPaint L0;
    public final ArrayList M;
    public Drawable M0;
    public final ArrayList N;
    public final cc4 N0;
    public final ArrayList O;
    public boolean O0;
    public kc4 P;
    public boolean P0;
    public ca7 Q;
    public boolean Q0;
    public ArrayList R;
    public ArrayList S;
    public boolean T;
    public boolean U;
    public boolean V;
    public boolean W;
    public final int a;
    public int a0;
    public final ewb b;
    public boolean b0;
    public final lf0 c;
    public int c0;
    public final ic4[] d;
    public float d0;
    public final TextView[] e;
    public float e0;
    public final boolean[] f;
    public float f0;
    public int g0;
    public final TextView h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public float l0;
    public ValueAnimator m0;
    public final TextView n;
    public float n0;
    public float o0;
    public float p0;
    public float q0;
    public final TextView r;
    public float r0;
    public final zm s;
    public float s0;
    public float t0;
    public float u0;
    public float v0;
    public final TextView w;
    public boolean w0;
    public final nc4 x;
    public float x0;
    public final nc4 y;
    public float y0;
    public boolean z0;

    /* JADX WARN: Multi-variable type inference failed */
    public oc4(int i, ewb ewbVar, Context context) {
        super(context);
        this.d = new ic4[3];
        this.e = new TextView[3];
        this.f = new boolean[3];
        this.M = new ArrayList();
        this.N = new ArrayList();
        this.O = new ArrayList();
        this.f0 = 1.0f;
        this.l0 = 1.0f;
        this.A0 = new Rect();
        this.B0 = new jc4[4];
        int i2 = 0;
        this.G0 = new int[0];
        this.H0 = new int[0];
        this.I0 = new String[0];
        final byte b = 1;
        this.K0 = new Paint(1);
        this.L0 = new TextPaint(1);
        this.N0 = new cc4(this, (byte) 0);
        this.a = i;
        this.b = ewbVar;
        setWillNotDraw(false);
        lf0 lf0Var = new lf0(context);
        this.c = lf0Var;
        lf0Var.setRoundRadius(am.M(8.0f));
        addView(lf0Var);
        int i3 = jwb.G6;
        TextView textView = new TextView(context);
        z(textView, 15, i3);
        this.h = textView;
        ru7.i(textView);
        textView.setTypeface(am.o());
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        addView(textView);
        int i4 = jwb.q9;
        TextView textView2 = new TextView(context);
        z(textView2, 13, i4);
        this.n = textView2;
        textView2.setSingleLine(true);
        addView(textView2);
        TextView textView3 = new TextView(context);
        z(textView3, 13, i4);
        this.r = textView3;
        textView3.setSingleLine(true);
        textView3.setCompoundDrawablePadding(am.M(3.0f));
        Drawable mutate = context.getDrawable(R.drawable.msg_views).mutate();
        this.H = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(jwb.w0(i4, ewbVar), PorterDuff.Mode.SRC_IN));
        mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
        textView3.setCompoundDrawables(mutate, null, null, null);
        addView(textView3);
        nc4 nc4Var = new nc4(i4, ewbVar, context);
        this.x = nc4Var;
        nc4Var.setSingleLine(true);
        nc4Var.setEllipsize(truncateAt);
        addView(nc4Var);
        nc4 nc4Var2 = new nc4(jwb.y6, ewbVar, context);
        this.y = nc4Var2;
        nc4Var2.setMaxLines(2);
        nc4Var2.setEllipsize(truncateAt);
        int i5 = jwb.J6;
        nc4Var2.setLinkTextColor(jwb.w0(i5, ewbVar));
        addView(nc4Var2);
        zm zmVar = new zm(context);
        zmVar.setCacheType(26);
        z(zmVar, 15, jwb.g9);
        this.s = zmVar;
        ru7.i(zmVar);
        zmVar.setMaxLines(3);
        zmVar.setEllipsize(truncateAt);
        zmVar.setGravity(8388659);
        addView(zmVar);
        b6 b6Var = new b6(context, (byte) 13);
        this.I = b6Var;
        final vc4 vc4Var = new vc4(context, ewbVar);
        this.J = vc4Var;
        vc4Var.setMonoCopier(new dc4(this));
        final Object[] objArr = 0 == true ? 1 : 0;
        vc4Var.setOnLinkPressListener(new gc6(this) { // from class: ec4
            public final /* synthetic */ oc4 b;

            {
                this.b = this;
            }

            @Override // gc6
            public final void a(ClickableSpan clickableSpan) {
                ca7 ca7Var;
                String url;
                byte b2 = objArr;
                oc4 oc4Var = this.b;
                switch (b2) {
                    case 0:
                        kc4 kc4Var = oc4Var.P;
                        if (kc4Var != null && (ca7Var = oc4Var.Q) != null) {
                            if (!((hs7) kc4Var).X1(ca7Var, clickableSpan)) {
                                ((hs7) oc4Var.P).s3.f(vc4Var, oc4Var.Q, oc4Var.R, clickableSpan, false);
                                break;
                            }
                        } else {
                            clickableSpan.onClick(oc4Var.J);
                            break;
                        }
                        break;
                    default:
                        if (oc4Var.P != null && oc4Var.Q != null) {
                            vc4 vc4Var2 = vc4Var;
                            vc4Var2.performHapticFeedback(0);
                            kc4 kc4Var2 = oc4Var.P;
                            ca7 ca7Var2 = oc4Var.Q;
                            ArrayList arrayList = oc4Var.R;
                            hs7 hs7Var = (hs7) kc4Var2;
                            ms7 ms7Var = hs7Var.F3;
                            js7 js7Var = (js7) ms7Var.W.get(ms7.E1(hs7Var.o3, ca7Var2));
                            if (!(js7Var != null ? js7Var.b() : ms7Var.V.b())) {
                                bt7 bt7Var = hs7Var.s3;
                                ms7 ms7Var2 = bt7Var.a;
                                if (clickableSpan != null && ms7Var2.getParentActivity() != null) {
                                    if (!(clickableSpan instanceof ngc)) {
                                        if (!(clickableSpan instanceof vr4)) {
                                            if (!(clickableSpan instanceof kgc)) {
                                                if ((clickableSpan instanceof URLSpan) && (url = ((URLSpan) clickableSpan).getURL()) != null) {
                                                    if (!url.startsWith("tel:")) {
                                                        bt7Var.k(vc4Var2, ca7Var2, arrayList, clickableSpan, url);
                                                        break;
                                                    } else {
                                                        bt7Var.l(vc4Var2, clickableSpan, url.substring(4));
                                                        break;
                                                    }
                                                }
                                            } else {
                                                String url2 = ((kgc) clickableSpan).getURL();
                                                if (url2 != null) {
                                                    if (!url2.startsWith("tel:")) {
                                                        if (!url2.startsWith("tonaddress:")) {
                                                            if (!url2.startsWith("card:")) {
                                                                if (!url2.startsWith("/") && !url2.startsWith(MediaStreamTrack.VIDEO_TRACK_KIND) && !url2.startsWith(MediaStreamTrack.AUDIO_TRACK_KIND)) {
                                                                    if (!url2.startsWith("@")) {
                                                                        bt7Var.k(vc4Var2, ca7Var2, arrayList, clickableSpan, url2);
                                                                        break;
                                                                    } else {
                                                                        String substring = url2.substring(1);
                                                                        iu1 d = bt7Var.d(vc4Var2, clickableSpan);
                                                                        TLObject c2 = bt7Var.a().c2(substring);
                                                                        yn1 yn1Var = new yn1(bt7Var, d, vc4Var2, substring, clickableSpan, (byte) 7);
                                                                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(ms7Var2.getCurrentAccount());
                                                                        TL_account.checkUsername checkusername = new TL_account.checkUsername();
                                                                        checkusername.username = substring;
                                                                        d.b = new ev2(connectionsManager, connectionsManager.sendRequest(checkusername, new vo0((Object) bt7Var, (Object) c2, (Object) yn1Var, (Object) substring, (Object) connectionsManager, (Object) d, (byte) 3)), (byte) 2);
                                                                        d.d();
                                                                        break;
                                                                    }
                                                                }
                                                            } else {
                                                                bt7Var.i(vc4Var2, clickableSpan, url2.substring(5));
                                                                break;
                                                            }
                                                        } else {
                                                            bt7Var.m(vc4Var2, clickableSpan, url2.substring(11));
                                                            break;
                                                        }
                                                    } else {
                                                        bt7Var.l(vc4Var2, clickableSpan, url2.substring(4));
                                                        break;
                                                    }
                                                }
                                            }
                                        } else {
                                            vr4 vr4Var = (vr4) clickableSpan;
                                            bt7Var.j(vc4Var2, ca7Var2, arrayList, vr4Var, vr4Var.b);
                                            break;
                                        }
                                    } else if (!bt7Var.c(ca7Var2, clickableSpan)) {
                                        bt7Var.f(vc4Var2, ca7Var2, arrayList, clickableSpan, true);
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                }
            }
        });
        vc4Var.setOnLinkLongPressListener(new gc6(this) { // from class: ec4
            public final /* synthetic */ oc4 b;

            {
                this.b = this;
            }

            @Override // gc6
            public final void a(ClickableSpan clickableSpan) {
                ca7 ca7Var;
                String url;
                byte b2 = b;
                oc4 oc4Var = this.b;
                switch (b2) {
                    case 0:
                        kc4 kc4Var = oc4Var.P;
                        if (kc4Var != null && (ca7Var = oc4Var.Q) != null) {
                            if (!((hs7) kc4Var).X1(ca7Var, clickableSpan)) {
                                ((hs7) oc4Var.P).s3.f(vc4Var, oc4Var.Q, oc4Var.R, clickableSpan, false);
                                break;
                            }
                        } else {
                            clickableSpan.onClick(oc4Var.J);
                            break;
                        }
                        break;
                    default:
                        if (oc4Var.P != null && oc4Var.Q != null) {
                            vc4 vc4Var2 = vc4Var;
                            vc4Var2.performHapticFeedback(0);
                            kc4 kc4Var2 = oc4Var.P;
                            ca7 ca7Var2 = oc4Var.Q;
                            ArrayList arrayList = oc4Var.R;
                            hs7 hs7Var = (hs7) kc4Var2;
                            ms7 ms7Var = hs7Var.F3;
                            js7 js7Var = (js7) ms7Var.W.get(ms7.E1(hs7Var.o3, ca7Var2));
                            if (!(js7Var != null ? js7Var.b() : ms7Var.V.b())) {
                                bt7 bt7Var = hs7Var.s3;
                                ms7 ms7Var2 = bt7Var.a;
                                if (clickableSpan != null && ms7Var2.getParentActivity() != null) {
                                    if (!(clickableSpan instanceof ngc)) {
                                        if (!(clickableSpan instanceof vr4)) {
                                            if (!(clickableSpan instanceof kgc)) {
                                                if ((clickableSpan instanceof URLSpan) && (url = ((URLSpan) clickableSpan).getURL()) != null) {
                                                    if (!url.startsWith("tel:")) {
                                                        bt7Var.k(vc4Var2, ca7Var2, arrayList, clickableSpan, url);
                                                        break;
                                                    } else {
                                                        bt7Var.l(vc4Var2, clickableSpan, url.substring(4));
                                                        break;
                                                    }
                                                }
                                            } else {
                                                String url2 = ((kgc) clickableSpan).getURL();
                                                if (url2 != null) {
                                                    if (!url2.startsWith("tel:")) {
                                                        if (!url2.startsWith("tonaddress:")) {
                                                            if (!url2.startsWith("card:")) {
                                                                if (!url2.startsWith("/") && !url2.startsWith(MediaStreamTrack.VIDEO_TRACK_KIND) && !url2.startsWith(MediaStreamTrack.AUDIO_TRACK_KIND)) {
                                                                    if (!url2.startsWith("@")) {
                                                                        bt7Var.k(vc4Var2, ca7Var2, arrayList, clickableSpan, url2);
                                                                        break;
                                                                    } else {
                                                                        String substring = url2.substring(1);
                                                                        iu1 d = bt7Var.d(vc4Var2, clickableSpan);
                                                                        TLObject c2 = bt7Var.a().c2(substring);
                                                                        yn1 yn1Var = new yn1(bt7Var, d, vc4Var2, substring, clickableSpan, (byte) 7);
                                                                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(ms7Var2.getCurrentAccount());
                                                                        TL_account.checkUsername checkusername = new TL_account.checkUsername();
                                                                        checkusername.username = substring;
                                                                        d.b = new ev2(connectionsManager, connectionsManager.sendRequest(checkusername, new vo0((Object) bt7Var, (Object) c2, (Object) yn1Var, (Object) substring, (Object) connectionsManager, (Object) d, (byte) 3)), (byte) 2);
                                                                        d.d();
                                                                        break;
                                                                    }
                                                                }
                                                            } else {
                                                                bt7Var.i(vc4Var2, clickableSpan, url2.substring(5));
                                                                break;
                                                            }
                                                        } else {
                                                            bt7Var.m(vc4Var2, clickableSpan, url2.substring(11));
                                                            break;
                                                        }
                                                    } else {
                                                        bt7Var.l(vc4Var2, clickableSpan, url2.substring(4));
                                                        break;
                                                    }
                                                }
                                            }
                                        } else {
                                            vr4 vr4Var = (vr4) clickableSpan;
                                            bt7Var.j(vc4Var2, ca7Var2, arrayList, vr4Var, vr4Var.b);
                                            break;
                                        }
                                    } else if (!bt7Var.c(ca7Var2, clickableSpan)) {
                                        bt7Var.f(vc4Var2, ca7Var2, arrayList, clickableSpan, true);
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                }
            }
        });
        vc4Var.setTextSize(1, uma.R0);
        hxb.X(vc4Var, i3, ewbVar);
        vc4Var.setLinkTextColor(jwb.w0(i5, ewbVar));
        vc4Var.setIncludeFontPadding(false);
        vc4Var.setGravity(8388659);
        ru7.i(vc4Var);
        b6Var.addView(vc4Var);
        addView(b6Var);
        int i6 = jwb.n6;
        TextView textView4 = new TextView(context);
        z(textView4, 15, i6);
        this.w = textView4;
        textView4.setText(jh6.M0(2131744989, null));
        textView4.setSingleLine(true);
        addView(textView4);
        jd jdVar = new jd((byte) 20, context, (Object) this);
        this.L = jdVar;
        fc4 fc4Var = new fc4(context, (byte) 0);
        this.K = fc4Var;
        fc4Var.setHorizontalScrollBarEnabled(false);
        fc4Var.setLayoutDirection(0);
        fc4Var.addView(jdVar, new FrameLayout.LayoutParams(-2, -1));
        fc4Var.setVisibility(4);
        fc4Var.setOnScrollChangeListener(new zv(this, b));
        addView(fc4Var);
        int i7 = 0;
        while (true) {
            ic4[] ic4VarArr = this.d;
            if (i7 >= ic4VarArr.length) {
                break;
            }
            ic4 ic4Var = new ic4(context);
            ic4VarArr[i7] = ic4Var;
            ic4Var.setRoundRadius(am.M(8.0f));
            ic4Var.getImageReceiver().l1 = (byte) 1;
            addView(ic4Var);
            i7++;
        }
        while (true) {
            TextView[] textViewArr = this.e;
            if (i2 >= textViewArr.length) {
                this.L0.setTextSize(am.M(12.0f));
                this.L0.setTypeface(am.o());
                this.L0.setColor(-1);
                a();
                return;
            }
            TextView gc4Var = new gc4(context);
            z(gc4Var, 12, jwb.G6);
            gc4Var.setTextColor(-1);
            gc4Var.setGravity(17);
            textViewArr[i2] = gc4Var;
            addView(gc4Var);
            i2++;
        }
    }

    public static String E(ca7 ca7Var) {
        TLRPC.Document F0 = ca7Var.F0();
        if (ca7.L4(ca7Var.k) && F0 != null) {
            ArrayList<TLRPC.DocumentAttribute> arrayList = F0.attributes;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i);
                i++;
                TLRPC.DocumentAttribute documentAttribute2 = documentAttribute;
                if (documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo) {
                    return am.h0((int) documentAttribute2.duration, false, false);
                }
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [android.text.Spannable] */
    public static CharSequence F(int i, TextPaint textPaint, CharSequence charSequence) {
        CharSequence charSequence2 = charSequence;
        charSequence2 = charSequence;
        if (charSequence != null && i > 0) {
            SpannableStringBuilder spannableStringBuilder = charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableStringBuilder(charSequence);
            spannableStringBuilder.setSpan(new lc4(textPaint.getFontMetricsInt(), i), 0, spannableStringBuilder.length(), 18);
            charSequence2 = spannableStringBuilder;
        }
        return charSequence2;
    }

    public static SpannableStringBuilder G(CharSequence charSequence, TextPaint textPaint, float f, int i) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("￼ ");
        wo2 wo2Var = new wo2(R.drawable.msg_translate, 0);
        wo2Var.c(Math.round(textPaint.getTextSize() * 1.15f));
        wo2Var.s = f;
        if (i != 0) {
            wo2Var.y = i;
        }
        spannableStringBuilder.setSpan(wo2Var, 0, 1, 33);
        spannableStringBuilder.append(charSequence);
        return spannableStringBuilder;
    }

    public static float c(ca7 ca7Var) {
        int i;
        int i2;
        TLRPC.Document F0 = ca7Var.F0();
        if (F0 != null) {
            ArrayList<TLRPC.DocumentAttribute> arrayList = F0.attributes;
            int size = arrayList.size();
            i = 0;
            i2 = 0;
            int i3 = 0;
            while (i3 < size) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i3);
                i3++;
                TLRPC.DocumentAttribute documentAttribute2 = documentAttribute;
                if ((documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo) || (documentAttribute2 instanceof TLRPC.TL_documentAttributeImageSize)) {
                    i = documentAttribute2.w;
                    i2 = documentAttribute2.h;
                }
            }
        } else {
            i = 0;
            i2 = 0;
        }
        if (i <= 0 || i2 <= 0) {
            TLRPC.Photo s = s(ca7Var);
            ArrayList<TLRPC.PhotoSize> arrayList2 = s != null ? s.sizes : F0 != null ? F0.thumbs : null;
            TLRPC.PhotoSize x = arrayList2 != null ? gf4.x(arrayList2, am.a1(false), false, null, false) : null;
            if (x != null) {
                i = x.w;
                i2 = x.h;
            }
        }
        if (i <= 0 || i2 <= 0) {
            return 1.0f;
        }
        return i / i2;
    }

    public static int l() {
        return am.M(uma.R0 + 44);
    }

    public static int n() {
        return jh6.a0 ? am.M(14.0f) : l();
    }

    public static boolean o(ca7 ca7Var) {
        if (ca7Var.I1 != null) {
            return true;
        }
        if (s(ca7Var) != null) {
            return !r0.sizes.isEmpty();
        }
        TLRPC.Document F0 = ca7Var.F0();
        return (F0 == null || F0.thumbs.isEmpty()) ? false : true;
    }

    public static TLRPC.Photo s(ca7 ca7Var) {
        TLRPC.WebPage webPage;
        TLRPC.Message message = ca7Var.k;
        if (message != null && message.rich_message != null) {
            return ca7.D1(message);
        }
        TLRPC.MessageMedia o1 = ca7.o1(message);
        TLRPC.Photo photo = o1 != null ? o1.photo : null;
        return (photo != null || o1 == null || (webPage = o1.webpage) == null) ? photo : webPage.photo;
    }

    public static int t() {
        return Math.max(11, uma.R0 - 1);
    }

    public static float u(float f, float f2, float f3) {
        return Math.max(0.0f, Math.min(1.0f, (f - f2) / (f3 - f2)));
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean y(lf0 lf0Var, ca7 ca7Var, int i, boolean z, String str, boolean z2) {
        BitmapDrawable bitmapDrawable;
        vs5 vs5Var;
        vs5 vs5Var2;
        boolean z3;
        String str2;
        String o;
        String str3;
        BitmapDrawable bitmapDrawable2 = ca7Var.I1;
        TLRPC.Photo s = s(ca7Var);
        TLRPC.Document F0 = ca7Var.F0();
        vs5 vs5Var3 = null;
        if (s != null) {
            TLRPC.PhotoSize x = gf4.x(s.sizes, i, z, null, true);
            vs5 i2 = x != null ? vs5.i(x, s) : null;
            if (bitmapDrawable2 == null) {
                bitmapDrawable2 = us5.i(s.sizes);
            }
            TLRPC.PhotoSize x2 = (z2 || i > am.M(72.0f)) ? gf4.x(s.sizes, am.M(72.0f), true, null, true) : gf4.x(s.sizes, 40, false, null, false);
            if (x2 != null && x2 != x) {
                vs5Var3 = vs5.i(x2, s);
            }
            z3 = i > am.M(72.0f) && x2 != null && x2.w >= 90;
            bitmapDrawable = bitmapDrawable2;
            vs5Var = i2;
        } else {
            if (F0 == null) {
                bitmapDrawable = bitmapDrawable2;
                vs5Var = null;
                vs5Var2 = null;
                z3 = false;
                if (vs5Var != null && bitmapDrawable == null && vs5Var2 == null) {
                    return false;
                }
                if (!z2) {
                    o = "72_72";
                    str2 = str;
                } else {
                    if (z3) {
                        str2 = str;
                        str3 = str2;
                        lf0Var.a.Z(vs5Var, str2, vs5Var2, str3, bitmapDrawable, 0L, null, ca7Var, 1);
                        lf0Var.f();
                        return true;
                    }
                    str2 = str;
                    o = ah4.o(str2, "_b");
                }
                str3 = o;
                lf0Var.a.Z(vs5Var, str2, vs5Var2, str3, bitmapDrawable, 0L, null, ca7Var, 1);
                lf0Var.f();
                return true;
            }
            TLRPC.PhotoSize x3 = gf4.x(F0.thumbs, i, z, null, true);
            vs5 c = x3 != null ? vs5.c(x3, F0) : null;
            if (bitmapDrawable2 == null) {
                bitmapDrawable2 = us5.i(F0.thumbs);
            }
            TLRPC.PhotoSize x4 = (z2 || i > am.M(72.0f)) ? gf4.x(F0.thumbs, am.M(72.0f), true, null, true) : gf4.x(F0.thumbs, 40, false, null, false);
            if (x4 != null && x4 != x3) {
                vs5Var3 = vs5.c(x4, F0);
            }
            z3 = i > am.M(72.0f) && x4 != null && x4.w >= 90;
            bitmapDrawable = bitmapDrawable2;
            vs5Var = c;
        }
        vs5Var2 = vs5Var3;
        if (vs5Var != null) {
        }
        if (!z2) {
        }
        str3 = o;
        lf0Var.a.Z(vs5Var, str2, vs5Var2, str3, bitmapDrawable, 0L, null, ca7Var, 1);
        lf0Var.f();
        return true;
    }

    public final float A(float f, float f2) {
        float f3 = this.l0;
        return f3 >= 1.0f ? f2 : am.U1(f, f2, f3);
    }

    public final void B() {
        ca7 ca7Var;
        kc4 kc4Var = this.P;
        if (kc4Var == null || (ca7Var = this.Q) == null) {
            return;
        }
        hs7 hs7Var = (hs7) kc4Var;
        ms7 ms7Var = hs7Var.F3;
        js7 js7Var = (js7) ms7Var.W.get(ms7.E1(hs7Var.o3, ca7Var));
        if (js7Var == null) {
            js7Var = ms7Var.V;
        }
        float f = js7Var.a;
        hs7 hs7Var2 = (hs7) this.P;
        js7 js7Var2 = (js7) hs7Var2.F3.X.get(ms7.E1(hs7Var2.o3, this.Q));
        float f2 = js7Var2 != null ? js7Var2.a : 0.0f;
        float max = Math.max(0.0f, Math.min(1.0f, f));
        float max2 = Math.max(0.0f, Math.min(1.0f, f2));
        if (this.d0 == max && this.e0 == max2) {
            return;
        }
        this.d0 = max;
        this.e0 = max2;
        boolean z = max >= 1.0f;
        if (this.V && z != this.O0) {
            this.O0 = z;
            int i = 0;
            while (true) {
                ArrayList arrayList = this.O;
                if (i >= arrayList.size()) {
                    break;
                }
                ArrayList arrayList2 = this.M;
                if (i >= arrayList2.size()) {
                    break;
                }
                if (ca7.L4(((ca7) arrayList.get(i)).k)) {
                    ImageReceiver imageReceiver = ((lf0) arrayList2.get(i)).getImageReceiver();
                    imageReceiver.u0 = z;
                    if (z) {
                        imageReceiver.w0(false);
                    } else {
                        imageReceiver.x0();
                    }
                }
                i++;
            }
            C();
        }
        requestLayout();
        invalidate();
    }

    public final void C() {
        int i;
        cc4 cc4Var = this.N0;
        am.r(cc4Var);
        if (isAttachedToWindow() && this.V && this.O0) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                ArrayList arrayList = this.O;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ArrayList arrayList2 = this.M;
                if (i2 >= arrayList2.size()) {
                    break;
                }
                if (ca7.L4(((ca7) arrayList.get(i2)).k)) {
                    en m = ((lf0) arrayList2.get(i2)).getImageReceiver().m();
                    if (m != null && (i = m.d[4]) > 0) {
                        ((gc4) this.N.get(i2)).d(am.h0(Math.max(0, (i - m.o()) / 1000), false, false));
                    }
                    z = true;
                }
                i2++;
            }
            if (z) {
                am.g3(cc4Var, 250L);
            }
        }
    }

    public final void D(boolean z) {
        if (this.Q != null) {
            int i = this.E;
            String str = this.F;
            boolean z2 = this.G;
            v();
            if (i == this.E && TextUtils.equals(str, this.F) && z2 == this.G) {
                return;
            }
            boolean z3 = z2 != this.G;
            boolean z4 = z && isAttachedToWindow() && isLaidOut() && getHeight() > 0;
            nc4 nc4Var = this.y;
            nc4 nc4Var2 = this.x;
            if (z4) {
                this.n0 = this.r0;
                this.o0 = this.s0;
                this.p0 = this.t0;
                this.q0 = this.u0;
                this.y0 = A(this.y0, this.x0);
                w();
                jc4[] jc4VarArr = this.B0;
                if (z3) {
                    jc4VarArr[0] = jc4.a(this.s);
                    jc4 a = jc4.a(this.I);
                    jc4VarArr[1] = a;
                    if (a != null) {
                        a.c = true;
                    }
                }
                jc4VarArr[2] = jc4.a(nc4Var2);
                jc4VarArr[3] = jc4.a(nc4Var);
            }
            boolean z5 = nc4Var.getVisibility() == 0;
            boolean z6 = nc4Var2.getVisibility() == 0;
            if (z3) {
                f();
            }
            g();
            this.w0 = z4 && !z5 && nc4Var.getVisibility() == 0;
            this.z0 = z4 && !z6 && nc4Var2.getVisibility() == 0;
            if (!z4) {
                i();
                requestLayout();
                return;
            }
            ValueAnimator valueAnimator = this.m0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.l0 = 0.0f;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.m0 = ofFloat;
            ofFloat.addUpdateListener(new h02(this, (byte) 28));
            this.m0.addListener(new ni2(this, (byte) 22));
            boolean z7 = this.w0 || this.z0;
            this.m0.setDuration(z7 ? 380L : 320L);
            this.m0.setInterpolator(z7 ? r63.f : r63.h);
            this.m0.start();
            requestLayout();
        }
    }

    public final void a() {
        int i = this.F0;
        int i2 = uma.R0;
        if (i == i2) {
            return;
        }
        this.F0 = i2;
        float f = (((i2 * 2.0f) + 13.0f) / 3.0f) * 0.8666667f;
        this.h.setTextSize(1, j10.z(i2, 2.0f, 13.0f, 3.0f));
        this.n.setTextSize(1, f);
        TextView textView = this.r;
        textView.setTextSize(1, f);
        float f2 = f / 13.0f;
        Drawable drawable = this.H;
        drawable.setBounds(0, 0, Math.round(drawable.getIntrinsicWidth() * f2), Math.round(drawable.getIntrinsicHeight() * f2));
        textView.setCompoundDrawables(drawable, null, null, null);
        this.s.setTextSize(1, t());
        this.J.setTextSize(1, uma.R0);
        this.w.setTextSize(1, t());
        this.x.setTextSize(1, f);
        this.y.setTextSize(1, uma.R0 - 1);
    }

    public final void b(boolean z) {
        int M = am.M(8.0f);
        ic4[] ic4VarArr = this.d;
        if (!z) {
            ic4VarArr[0].getImageReceiver().r0(M, 0, 0, M);
            ic4VarArr[1].getImageReceiver().r0(0, M, 0, 0);
            ic4VarArr[2].getImageReceiver().r0(0, 0, M, 0);
        } else {
            for (ic4 ic4Var : ic4VarArr) {
                ic4Var.setRoundRadius(M);
            }
        }
    }

    @Override // tz5
    public final void d(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        float M;
        float f4 = this.J0;
        if (f4 == 0.0f) {
            super.dispatchDraw(canvas);
            k(canvas);
            j(canvas);
            return;
        }
        boolean z = jh6.a0;
        int width = getWidth();
        int height = getHeight();
        if (z) {
            float f5 = width;
            f = f5;
            f2 = f5 - f4;
        } else {
            f = f4;
            f2 = 0.0f;
        }
        int i = jwb.Di;
        ewb ewbVar = this.b;
        int w0 = jwb.w0(i, ewbVar);
        Paint paint = this.K0;
        paint.setColor(w0);
        float f6 = height;
        canvas.drawRect(f2, 0.0f, f, f6, paint);
        if (this.M0 == null) {
            Drawable mutate = getContext().getDrawable(R.drawable.news_compact).mutate();
            this.M0 = mutate;
            mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        String M0 = jh6.M0(2131747970, null);
        float min = Math.min(1.0f, f4 / am.M(88.0f));
        if (z) {
            f3 = 2.0f;
            M = width - (am.M(88.0f) / 2.0f);
        } else {
            f3 = 2.0f;
            M = am.M(88.0f) / 2.0f;
        }
        float f7 = f6 / f3;
        canvas.save();
        canvas.clipRect(f2, 0.0f, f, f6);
        float U1 = am.U1(0.6f, 1.0f, min) * (min >= 1.0f ? 1.1f : 1.0f);
        int M2 = am.M(24.0f);
        canvas.save();
        canvas.scale(U1, U1, M, f7 - am.M(8.0f));
        float f8 = M2 / f3;
        this.M0.setBounds((int) (M - f8), (int) ((f7 - am.M(8.0f)) - f8), (int) (M + f8), (int) ((f7 - am.M(8.0f)) + f8));
        int i2 = (int) (min * 255.0f);
        this.M0.setAlpha(i2);
        this.M0.draw(canvas);
        canvas.restore();
        TextPaint textPaint = this.L0;
        textPaint.setAlpha(i2);
        canvas.drawText(M0, M - (textPaint.measureText(M0) / f3), f7 + am.M(18.0f), textPaint);
        canvas.restore();
        canvas.save();
        if (z) {
            f4 = -f4;
        }
        canvas.translate(f4, 0.0f);
        paint.setColor(jwb.w0(jwb.d6, ewbVar));
        canvas.drawRect(0.0f, 0.0f, width, f6, paint);
        super.dispatchDraw(canvas);
        k(canvas);
        j(canvas);
        canvas.restore();
    }

    @Override // tz5
    public final void e(Canvas canvas, float f) {
        this.P0 = true;
        draw(canvas);
        this.P0 = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:156:0x02ad, code lost:
    
        if (r10 != null) goto L173;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x016e A[LOOP:2: B:84:0x016c->B:85:0x016e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0195  */
    /* JADX WARN: Type inference failed for: r6v14, types: [android.text.SpannableStringBuilder, int[], java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v32 */
    /* JADX WARN: Type inference failed for: r6v33 */
    /* JADX WARN: Type inference failed for: r6v34 */
    /* JADX WARN: Type inference failed for: r6v35 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f() {
        String str;
        ArrayList<TLRPC.MessageEntity> arrayList;
        int i;
        CharSequence charSequence;
        int i2;
        int length;
        int i3;
        int i4;
        boolean z;
        SpannableStringBuilder spannableStringBuilder;
        int i5;
        int i6;
        int length2;
        int i7;
        int i8;
        int i9;
        boolean z2;
        CharSequence charSequence2;
        ewb ewbVar;
        float f;
        ArrayList<TLRPC.MessageEntity> arrayList2;
        CharSequence charSequence3;
        ?? r6;
        boolean isEmpty;
        vc4 vc4Var;
        CharSequence m;
        CharSequence F;
        CharSequence y1;
        ArrayList<TLRPC.MessageEntity> arrayList3;
        Object[] objArr;
        int i10;
        boolean o;
        ca7 ca7Var = this.Q;
        TLRPC.Message message = ca7Var.k;
        long B0 = ca7.B0(message);
        ArrayList arrayList4 = ca7Var.a2;
        if (this.G) {
            TLRPC.TL_textWithEntities tL_textWithEntities = message.translatedText;
            str = tL_textWithEntities.text;
            arrayList = tL_textWithEntities.entities;
        } else {
            str = message.message;
            arrayList = message.entities;
        }
        ArrayList<TLRPC.MessageEntity> arrayList5 = arrayList;
        boolean z3 = TextUtils.isEmpty(str) && message.rich_message == null;
        if (!z3 || message.media == null || ca7Var.G3()) {
            i = -1;
        } else {
            ArrayList arrayList6 = this.S;
            TLRPC.MessageMedia messageMedia = ca7Var.k.media;
            i = ((messageMedia instanceof TLRPC.TL_messageMediaPoll) || (messageMedia instanceof TLRPC.TL_messageMediaToDo) || (messageMedia instanceof TLRPC.TL_messageMediaGame) || (messageMedia instanceof TLRPC.TL_messageMediaInvoice)) ? jwb.o9 : (ca7Var.D != 14 || (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) || (arrayList6 != null && arrayList6.size() > 1)) ? jwb.p9 : jwb.o9;
        }
        if (TextUtils.isEmpty(str)) {
            ArrayList arrayList7 = this.S;
            if (arrayList7 == null || arrayList7.size() <= 1) {
                charSequence = ca7Var.D == 14 ? j10.j("🎧 \u2068", ca7Var.x1(true), " - ", ca7Var.z1(true), "\u2069") : ca7Var.v;
            } else {
                int size = arrayList7.size();
                boolean z4 = false;
                int i11 = 0;
                while (i11 < size) {
                    Object obj = arrayList7.get(i11);
                    i11++;
                    ca7 ca7Var2 = (ca7) obj;
                    z4 |= ca7.L4(ca7Var2.k) || ca7Var2.h4();
                }
                charSequence = jh6.G(arrayList7.size(), z4 ? "Media" : "Photos", new Object[0]);
            }
        } else {
            charSequence = str;
        }
        if (charSequence == null) {
            charSequence = "";
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(charSequence);
        boolean isEmpty2 = TextUtils.isEmpty(str);
        zm zmVar = this.s;
        if (!isEmpty2 && arrayList5 != null && !arrayList5.isEmpty() && spannableStringBuilder2.length() == str.length()) {
            ca7.D5(spannableStringBuilder2, arrayList5, zmVar.getPaint().getFontMetricsInt(), false);
        }
        if (!z3 && ca7Var.z != null) {
            ArrayList arrayList8 = this.S;
            if (arrayList8 != null && !arrayList8.isEmpty()) {
                int size2 = arrayList8.size();
                int i12 = 0;
                while (true) {
                    if (i12 >= size2) {
                        o = false;
                        break;
                    }
                    Object obj2 = arrayList8.get(i12);
                    i12++;
                    if (o((ca7) obj2)) {
                        o = true;
                        break;
                    }
                }
            } else {
                o = o(ca7Var);
            }
            if (!o) {
                i2 = 0;
                spannableStringBuilder2.insert(0, (CharSequence) (ca7.L4(ca7Var.k) ? "📹 " : ca7.R4(ca7Var.k) ? "🎤 " : ca7Var.J3() ? "🎧 " : ca7.S3(ca7Var.k) ? "🖼 " : "📎 "));
                xx3[] xx3VarArr = (xx3[]) spannableStringBuilder2.getSpans(i2, spannableStringBuilder2.length(), xx3.class);
                length = xx3VarArr.length;
                for (i3 = i2; i3 < length; i3++) {
                    spannableStringBuilder2.removeSpan(xx3VarArr[i3]);
                }
                for (i4 = 0; i4 < spannableStringBuilder2.length(); i4++) {
                    if (spannableStringBuilder2.charAt(i4) == '\n') {
                        spannableStringBuilder2.replace(i4, i4 + 1, (CharSequence) " ");
                    }
                }
                if (TextUtils.isEmpty(str)) {
                    spannableStringBuilder = spannableStringBuilder2;
                    z = z3;
                    i5 = i;
                    i6 = 0;
                    ca7.b(spannableStringBuilder, arrayList5, false, true, false, false, 0);
                } else {
                    z = z3;
                    spannableStringBuilder = spannableStringBuilder2;
                    i5 = i;
                    i6 = 0;
                }
                Object[] spans = spannableStringBuilder.getSpans(i6, spannableStringBuilder.length(), Object.class);
                length2 = spans.length;
                i7 = i6;
                while (i7 < length2) {
                    Object obj3 = spans[i7];
                    if ((obj3 instanceof ClickableSpan) || (obj3 instanceof jgc) || (obj3 instanceof TypefaceSpan) || (obj3 instanceof im2) || (obj3 instanceof em2) || (obj3 instanceof o99) || (obj3 instanceof ParagraphStyle)) {
                        arrayList3 = arrayList5;
                        objArr = spans;
                        i10 = length2;
                        spannableStringBuilder.removeSpan(obj3);
                    } else if ((obj3 instanceof dgc) || ((obj3 instanceof StyleSpan) && ((StyleSpan) obj3).getStyle() == 1)) {
                        arrayList3 = arrayList5;
                        objArr = spans;
                        i10 = length2;
                        spannableStringBuilder.removeSpan(obj3);
                    } else {
                        if (obj3 instanceof cvb) {
                            bvb bvbVar = ((cvb) obj3).b;
                            arrayList3 = arrayList5;
                            if (bvbVar.b() == am.o()) {
                                int spanStart = spannableStringBuilder.getSpanStart(obj3);
                                int spanEnd = spannableStringBuilder.getSpanEnd(obj3);
                                objArr = spans;
                                int spanFlags = spannableStringBuilder.getSpanFlags(obj3);
                                i10 = length2;
                                bvb bvbVar2 = new bvb(bvbVar);
                                bvbVar2.a &= -2;
                                spannableStringBuilder.removeSpan(obj3);
                                if (bvbVar2.a != 0) {
                                    spannableStringBuilder.setSpan(new cvb(bvbVar2, 0), spanStart, spanEnd, spanFlags);
                                }
                            }
                        } else {
                            arrayList3 = arrayList5;
                        }
                        objArr = spans;
                        i10 = length2;
                    }
                    i7++;
                    arrayList5 = arrayList3;
                    spans = objArr;
                    length2 = i10;
                }
                ArrayList<TLRPC.MessageEntity> arrayList9 = arrayList5;
                ewb ewbVar2 = this.b;
                i8 = i5;
                if (i8 < 0) {
                    i9 = 0;
                    spannableStringBuilder.setSpan(new pr4(i8, ewbVar2), 0, spannableStringBuilder.length(), 33);
                } else {
                    i9 = 0;
                }
                if (arrayList4 != null || arrayList4.isEmpty()) {
                    z2 = true;
                } else {
                    int indexOf = spannableStringBuilder.toString().toLowerCase().indexOf((String) arrayList4.get(i9));
                    if (indexOf > 40) {
                        for (int i13 = indexOf - 20; i13 < indexOf; i13++) {
                            if (Character.isWhitespace(spannableStringBuilder.charAt(i13))) {
                                z2 = true;
                                spannableStringBuilder.delete(0, i13 + 1);
                                spannableStringBuilder.insert(0, (CharSequence) "…");
                                break;
                            }
                        }
                    }
                    z2 = true;
                    charSequence2 = am.y1(spannableStringBuilder, arrayList4, ewbVar2);
                }
                charSequence2 = spannableStringBuilder;
                zmVar.setText(F(t() != 15 ? Math.max(am.M(1.0f), (int) (am.M(19.0f) - zmVar.getPaint().getFontSpacing())) : am.M(1.0f), zmVar.getPaint(), ay3.m(charSequence2, zmVar.getPaint().getFontMetricsInt(), false, null, 0)));
                this.f0 = 1.0f;
                if (TextUtils.isEmpty(str)) {
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(str);
                    r6 = 0;
                    ewbVar = ewbVar2;
                    arrayList2 = arrayList9;
                    ca7.b(spannableStringBuilder3, arrayList2, false, true, false, false, 0);
                    charSequence3 = spannableStringBuilder3;
                    f = 1.0f;
                } else {
                    ewbVar = ewbVar2;
                    f = 1.0f;
                    Object obj4 = null;
                    arrayList2 = arrayList9;
                    if (!z || this.O.isEmpty()) {
                        charSequence3 = ca7Var.v;
                        r6 = obj4;
                        if (i8 >= 0) {
                            r6 = obj4;
                            if (!TextUtils.isEmpty(charSequence3)) {
                                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(charSequence3);
                                spannableStringBuilder4.setSpan(new pr4(i8, ewbVar), 0, spannableStringBuilder4.length(), 33);
                                charSequence3 = spannableStringBuilder4;
                                r6 = obj4;
                            }
                        }
                    } else {
                        charSequence3 = null;
                        r6 = obj4;
                    }
                }
                isEmpty = TextUtils.isEmpty(charSequence3);
                this.U = !isEmpty;
                if (!isEmpty && arrayList4 != null && !arrayList4.isEmpty() && (y1 = am.y1(charSequence3, arrayList4, ewbVar)) != null) {
                    charSequence3 = y1;
                }
                boolean z5 = this.U;
                vc4Var = this.J;
                m = !z5 ? ay3.m(charSequence3, vc4Var.getPaint().getFontMetricsInt(), false, r6, 0) : r6;
                if (this.U && !TextUtils.isEmpty(str) && arrayList2 != null && !arrayList2.isEmpty() && m.length() == str.length()) {
                    m = ca7.D5(m, arrayList2, vc4Var.getPaint().getFontMetricsInt(), false);
                }
                vc4Var.setAccentColor(this.c0);
                F = !this.U ? F(am.M(f), vc4Var.getPaint(), new SpannableStringBuilder(m)) : r6;
                boolean z6 = (!message.noforwards || li7.s1(this.a).E2(B0)) ? z2 : false;
                vc4Var.T = false;
                vc4Var.U = false;
                vc4Var.b0 = 0;
                if (F != null) {
                    vc4Var.a0 = r6;
                    vc4Var.setText((CharSequence) r6);
                } else {
                    SpannableStringBuilder spannableStringBuilder5 = F instanceof SpannableStringBuilder ? (SpannableStringBuilder) F : new SpannableStringBuilder(F);
                    for (im2 im2Var : (im2[]) spannableStringBuilder5.getSpans(0, spannableStringBuilder5.length(), im2.class)) {
                        int spanStart2 = spannableStringBuilder5.getSpanStart(im2Var);
                        int spanEnd2 = spannableStringBuilder5.getSpanEnd(im2Var);
                        if (spanStart2 >= 0 && spanEnd2 > spanStart2) {
                            spannableStringBuilder5.setSpan(new rc4(im2Var, spanStart2 == 0 ? z2 : false, (spanEnd2 >= spannableStringBuilder5.length() || spanEnd2 + 1 >= spannableStringBuilder5.length()) ? z2 : false, z6, vc4Var.getPaint()), spanStart2, spanEnd2, 33);
                        }
                    }
                    for (p99 p99Var : (p99[]) spannableStringBuilder5.getSpans(0, spannableStringBuilder5.length(), p99.class)) {
                        int spanStart3 = spannableStringBuilder5.getSpanStart(p99Var);
                        int spanEnd3 = spannableStringBuilder5.getSpanEnd(p99Var);
                        if (spanStart3 >= 0 && spanEnd3 > spanStart3) {
                            p99Var.b = false;
                            spannableStringBuilder5.setSpan(new uc4(am.M(uma.R0 - 2)), spanStart3, spanEnd3, 33);
                        }
                    }
                    vc4Var.a0 = spannableStringBuilder5;
                    vc4Var.e(spannableStringBuilder5);
                    vc4Var.requestLayout();
                }
                vc4Var.setAlpha(f);
            }
        }
        i2 = 0;
        xx3[] xx3VarArr2 = (xx3[]) spannableStringBuilder2.getSpans(i2, spannableStringBuilder2.length(), xx3.class);
        length = xx3VarArr2.length;
        while (i3 < length) {
        }
        while (i4 < spannableStringBuilder2.length()) {
        }
        if (TextUtils.isEmpty(str)) {
        }
        Object[] spans2 = spannableStringBuilder.getSpans(i6, spannableStringBuilder.length(), Object.class);
        length2 = spans2.length;
        i7 = i6;
        while (i7 < length2) {
        }
        ArrayList<TLRPC.MessageEntity> arrayList92 = arrayList5;
        ewb ewbVar22 = this.b;
        i8 = i5;
        if (i8 < 0) {
        }
        if (arrayList4 != null) {
        }
        z2 = true;
        charSequence2 = spannableStringBuilder;
        zmVar.setText(F(t() != 15 ? Math.max(am.M(1.0f), (int) (am.M(19.0f) - zmVar.getPaint().getFontSpacing())) : am.M(1.0f), zmVar.getPaint(), ay3.m(charSequence2, zmVar.getPaint().getFontMetricsInt(), false, null, 0)));
        this.f0 = 1.0f;
        if (TextUtils.isEmpty(str)) {
        }
        isEmpty = TextUtils.isEmpty(charSequence3);
        this.U = !isEmpty;
        if (!isEmpty) {
            charSequence3 = y1;
        }
        boolean z52 = this.U;
        vc4Var = this.J;
        if (!z52) {
        }
        if (this.U) {
            m = ca7.D5(m, arrayList2, vc4Var.getPaint().getFontMetricsInt(), false);
        }
        vc4Var.setAccentColor(this.c0);
        if (!this.U) {
        }
        if (message.noforwards) {
        }
        vc4Var.T = false;
        vc4Var.U = false;
        vc4Var.b0 = 0;
        if (F != null) {
        }
        vc4Var.setAlpha(f);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x011b A[LOOP:0: B:41:0x0119->B:42:0x011b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g() {
        int i;
        CharSequence charSequence;
        String a0;
        boolean z;
        nc4 nc4Var;
        SpannableStringBuilder G;
        String F0;
        int i2 = this.E;
        String str = this.F;
        String A0 = (str == null || "?".equals(str) || (F0 = xbc.F0(str, null, null, true)) == null) ? null : xbc.A0(F0);
        String M0 = i2 == 1 ? jh6.M0(2131747913, null) : i2 == 2 ? A0 != null ? A0 : "" : null;
        boolean z2 = i2 == 1;
        nc4 nc4Var2 = this.x;
        if (nc4Var2.O != z2) {
            nc4Var2.O = z2;
            nc4Var2.invalidate();
        }
        nc4Var2.setText(M0 == null ? null : G(M0, nc4Var2.getPaint(), am.M(1.0f), 0));
        this.x0 = i2 != 2 ? 0.0f : 1.0f;
        nc4Var2.setVisibility(M0 == null ? 8 : 0);
        if (i2 == 1) {
            charSequence = jh6.M0(2131747914, null);
        } else {
            if (i2 == 2 || i2 == 3) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (i2 == 2) {
                    String str2 = this.F;
                    if (A0 == null) {
                        a0 = jh6.M0(2131747917, null);
                    } else {
                        boolean[] zArr = new boolean[1];
                        String F02 = xbc.F0(str2, null, zArr, true);
                        a0 = (!zArr[0] || F02 == null) ? jh6.a0(null, null, 2131747915, A0) : jh6.a0(null, null, 2131747916, F02);
                    }
                    spannableStringBuilder.append((CharSequence) a0);
                    spannableStringBuilder.append((CharSequence) " ");
                }
                String M02 = jh6.M0(i2 == 2 ? 2131744984 : 2131747932, null);
                int length = spannableStringBuilder.length();
                spannableStringBuilder.append((CharSequence) M02);
                int w0 = i2 == 3 ? jwb.w0(jwb.J6, this.b) : 0;
                spannableStringBuilder.setSpan(new j41(this, (byte) 5), length, spannableStringBuilder.length(), 33);
                i = w0;
                charSequence = spannableStringBuilder;
                z = i2 == 1;
                nc4Var = this.y;
                if (nc4Var.O != z) {
                    nc4Var.O = z;
                    nc4Var.invalidate();
                }
                G = charSequence != null ? G(charSequence, nc4Var.getPaint(), 0.0f, i) : null;
                if (i != 0 && zr8.A(G)) {
                    for (ClickableSpan clickableSpan : (ClickableSpan[]) G.getSpans(0, G.length(), ClickableSpan.class)) {
                        G.setSpan(clickableSpan, 0, G.getSpanEnd(clickableSpan), 33);
                    }
                }
                if (!TextUtils.equals(nc4Var.getText(), G != null ? G : "")) {
                    nc4Var.b.e(false);
                }
                nc4Var.setText(G);
                nc4Var.setVisibility(charSequence == null ? 8 : 0);
            }
            charSequence = null;
        }
        i = 0;
        if (i2 == 1) {
        }
        nc4Var = this.y;
        if (nc4Var.O != z) {
        }
        if (charSequence != null) {
        }
        if (i != 0) {
            while (r5 < r2) {
            }
        }
        if (!TextUtils.equals(nc4Var.getText(), G != null ? G : "")) {
        }
        nc4Var.setText(G);
        nc4Var.setVisibility(charSequence == null ? 8 : 0);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateDefaultLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    public ArrayList<ca7> getMedia() {
        return this.O;
    }

    public ca7 getMessage() {
        return this.Q;
    }

    public int getMorphHeight() {
        return Math.round(am.X1(this.d0, this.g0, this.h0));
    }

    public float getProgress() {
        return this.d0;
    }

    public float getShowMoreBottom() {
        TextView textView = this.w;
        return (textView.getScaleY() * textView.getMeasuredHeight()) + textView.getY();
    }

    public final boolean h(ca7 ca7Var) {
        if (!ca7.L4(ca7Var.k) || ca7Var.h4()) {
            return false;
        }
        boolean z = uma.a;
        if (!ae6.e(1024) || ca7Var.y3() || ca7Var.u2()) {
            return false;
        }
        if (ca7Var.z0 || ca7Var.y0) {
            return true;
        }
        return ca7Var.B() && us3.q(this.a).d(ca7Var);
    }

    public final void i() {
        ValueAnimator valueAnimator = this.m0;
        if (valueAnimator != null) {
            this.m0 = null;
            valueAnimator.cancel();
        }
        this.l0 = 1.0f;
        this.w0 = false;
        this.z0 = false;
        w();
    }

    public final void j(Canvas canvas) {
        if (!this.b0 || this.P0) {
            return;
        }
        float X1 = am.X1(this.d0, am.M(14.0f), l());
        if (jh6.a0) {
            canvas.drawLine(0.0f, getHeight() - 1, getWidth() - X1, getHeight() - 1, jwb.j0);
        } else {
            canvas.drawLine(X1, getHeight() - 1, getWidth(), getHeight() - 1, jwb.j0);
        }
    }

    public final void k(Canvas canvas) {
        if (this.l0 < 1.0f) {
            for (jc4 jc4Var : this.B0) {
                if (jc4Var != null) {
                    Paint paint = jc4Var.d;
                    Bitmap bitmap = jc4Var.b;
                    View view = jc4Var.a;
                    if (jc4Var.e > 0.0f && !bitmap.isRecycled()) {
                        canvas.save();
                        canvas.translate(view.getLeft(), view.getTop());
                        canvas.concat(view.getMatrix());
                        paint.setAlpha((int) (Math.min(1.0f, jc4Var.e) * 255.0f));
                        if (jc4Var.c) {
                            canvas.clipRect(0, 0, Math.max(bitmap.getWidth(), view.getWidth()), Math.max(view.getHeight(), 1));
                        }
                        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                        canvas.restore();
                    }
                }
            }
        }
    }

    public final float m(int i) {
        float f = this.l0;
        if (f >= 1.0f || this.B0[i] == null) {
            return 1.0f;
        }
        return f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        D(false);
        if (this.V) {
            C();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        i();
        am.r(this.N0);
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x041f A[EDGE_INSN: B:115:0x041f->B:116:0x041f BREAK  A[LOOP:0: B:70:0x0383->B:103:0x0414], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x043a  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x045e  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0514 A[EDGE_INSN: B:163:0x0514->B:164:0x0514 BREAK  A[LOOP:2: B:135:0x048f->B:157:0x050d], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0525  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0465  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0407  */
    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float f;
        float f2;
        nc4 nc4Var;
        float f3;
        float A;
        jc4 jc4Var;
        jc4 jc4Var2;
        int i5;
        jc4 jc4Var3;
        jc4 jc4Var4;
        float f4;
        boolean z2;
        float f5;
        int M;
        boolean z3;
        int i6;
        int size;
        TextView[] textViewArr;
        boolean z4;
        int i7;
        int M2;
        int i8;
        int i9;
        int i10;
        float y;
        boolean z5;
        int measuredWidth = getMeasuredWidth();
        float f6 = this.d0;
        boolean z6 = jh6.a0;
        int round = Math.round(((((uma.R0 * 2.0f) + 13.0f) / 3.0f) * 16.0f) / 15.0f);
        int i11 = uma.R0 + 20;
        float f7 = round;
        int M3 = am.M(f7);
        View view = this.n;
        int measuredHeight = view.getMeasuredHeight();
        TextView textView = this.h;
        float max = (Math.max(M3, Math.max(measuredHeight, Math.round(textView.getMeasuredHeight() * 0.8666667f))) / 2.0f) + am.M(10.0f);
        float M4 = am.M(12.0f);
        int M5 = am.M(20.0f);
        int measuredHeight2 = textView.getMeasuredHeight();
        int measuredHeight3 = view.getMeasuredHeight();
        View view2 = this.r;
        float U1 = am.U1(max, (Math.max(M5, Math.max(measuredHeight2, Math.max(measuredHeight3, view2.getMeasuredHeight()))) / 2.0f) + M4, f6);
        float f8 = i11;
        int M6 = am.M(f8) / 2;
        lf0 lf0Var = this.c;
        lf0Var.setRoundRadius(M6);
        r(lf0Var, am.M(14.0f), am.U1(max - (am.M(f7) / 2.0f), am.M(12.0f), f6), am.U1(f7, f8, f6) / f8);
        float U12 = am.U1(0.8666667f, 1.0f, this.d0);
        float measuredWidth2 = textView.getMeasuredWidth() * U12;
        int M7 = am.M(round + 20);
        int l = l();
        textView.setTextColor(vo2.f(f6, jwb.w0(jwb.G6, this.b), this.c0));
        float X1 = am.X1(f6, M7, l);
        r(textView, X1, U1 - ((textView.getMeasuredHeight() * U12) / 2.0f), U12);
        float m = m(2);
        if (this.z0) {
            float f9 = this.l0;
            if (f9 < 1.0f) {
                f2 = am.U1(0.6f, 1.0f, f9);
                f = u(this.l0, 0.0f, 0.6f);
                nc4Var = this.x;
                int measuredHeight4 = nc4Var.getMeasuredHeight();
                int measuredWidth3 = nc4Var.getMeasuredWidth();
                r(nc4Var, X1 + measuredWidth2 + am.M(6.0f), U1 - ((measuredHeight4 * f2) / 2.0f), f2);
                if (this.l0 >= 1.0f) {
                    f3 = U1;
                    int ceil = (int) Math.ceil(Math.max(0.0f, this.u0 - am.M(6.0f)) / f2);
                    boolean z7 = jh6.a0;
                    Rect rect = this.A0;
                    if (z7) {
                        rect.set(measuredWidth3 - ceil, 0, measuredWidth3, measuredHeight4);
                    } else {
                        rect.set(0, 0, ceil, measuredHeight4);
                    }
                    nc4Var.setClipBounds(rect);
                } else {
                    f3 = U1;
                    if (nc4Var.getClipBounds() != null) {
                        nc4Var.setClipBounds(null);
                    }
                }
                float u = 1.0f - u(f6, 0.0f, 0.5f);
                nc4Var.setAlpha(f * u);
                A = A(this.y0, this.x0);
                if (nc4Var.T != A) {
                    nc4Var.T = A;
                    nc4Var.e();
                }
                jc4[] jc4VarArr = this.B0;
                jc4Var = jc4VarArr[2];
                if (jc4Var != null) {
                    jc4Var.e = (1.0f - this.l0) * u;
                }
                float U13 = am.U1(M7 + measuredWidth2 + am.M(6.0f) + this.u0, (measuredWidth - am.M(14.0f)) - view.getMeasuredWidth(), f6);
                float measuredHeight5 = f3 - (view.getMeasuredHeight() / 2.0f);
                r(view, U13, measuredHeight5, 1.0f);
                float U14 = am.U1(0.7f, 1.0f, f6);
                r(view2, (U13 - am.M(10.0f)) - view2.getMeasuredWidth(), ((view.getMeasuredHeight() - view2.getMeasuredHeight()) / 2.0f) + measuredHeight5, 1.0f);
                view2.setPivotX(!jh6.a0 ? 0.0f : view2.getMeasuredWidth());
                view2.setPivotY(view2.getMeasuredHeight() / 2.0f);
                view2.setScaleX(U14);
                view2.setScaleY(U14);
                view2.setAlpha(f6);
                float X12 = am.X1(f6, am.M(14.0f), l);
                float X13 = am.X1(f6, this.i0, this.j0);
                float u2 = u(f6, 0.0f, 0.6f);
                float u3 = u(f6, 0.3f, 1.0f);
                float U15 = am.U1(1.0f, uma.R0 / t(), f6);
                View view3 = this.s;
                r(view3, X12, X13, U15);
                view3.setVisibility(u2 >= 1.0f ? 0 : 4);
                float f10 = 1.0f - u2;
                view3.setAlpha(m(0) * this.f0 * f10);
                jc4Var2 = jc4VarArr[0];
                if (jc4Var2 != null) {
                    jc4Var2.e = (1.0f - this.l0) * this.f0 * f10;
                }
                float U16 = am.U1(t() / uma.R0, 1.0f, f6);
                float X14 = am.X1(f6, this.i0, this.k0);
                i5 = 3;
                float m2 = m(3);
                if (this.w0) {
                    float f11 = this.l0;
                    if (f11 < 1.0f) {
                        X14 = xz6.B(this.v0, this.t0, U16, X14);
                        m2 = u(f11, 0.2f, 1.0f);
                    }
                }
                View view4 = this.y;
                r(view4, X12, X14, U16);
                view4.setAlpha(m2 * u3);
                jc4Var3 = jc4VarArr[3];
                if (jc4Var3 != null) {
                    jc4Var3.e = (1.0f - this.l0) * u3;
                }
                View view5 = this.I;
                r(view5, X12, X13, U16);
                vc4 vc4Var = this.J;
                vc4Var.layout(0, 0, vc4Var.getMeasuredWidth(), vc4Var.getMeasuredHeight());
                view5.setAlpha(m(1) * u3);
                jc4Var4 = jc4VarArr[1];
                if (jc4Var4 != null) {
                    jc4Var4.e = (1.0f - this.l0) * u3;
                }
                view5.setVisibility((this.U || u3 <= 0.0f) ? 4 : 0);
                boolean z8 = this.D0 >= this.C0;
                f4 = 4.0f;
                float M8 = ((am.M(4.0f) + view5.getMeasuredHeight()) * U16) + X13;
                View view6 = this.w;
                r(view6, X12, M8, 1.0f);
                float f12 = !z8 ? (1.0f - this.e0) * u3 : 0.0f;
                view6.setAlpha(f12);
                view6.setVisibility(f12 <= 0.0f ? 0 : 4);
                int measuredHeight6 = view5.getMeasuredHeight() + (!z8 ? Math.round((1.0f - this.e0) * (am.M(4.0f) + Math.max(am.M(20.0f), view6.getMeasuredHeight()))) : 0);
                z2 = this.U;
                int i12 = this.j0;
                f5 = 8.0f;
                if (z2) {
                    M = am.M(4.0f);
                } else {
                    i12 += measuredHeight6;
                    M = am.M(8.0f);
                }
                int i13 = M + i12;
                fc4 fc4Var = this.K;
                fc4Var.layout(0, i13, measuredWidth, fc4Var.getMeasuredHeight() + i13);
                z3 = f6 <= 0.0f && !this.O.isEmpty();
                fc4Var.setVisibility(z3 ? 0 : 4);
                if (z3) {
                    q();
                }
                i6 = 0;
                while (true) {
                    ArrayList arrayList = this.M;
                    size = arrayList.size();
                    textViewArr = this.e;
                    if (i6 < size) {
                        break;
                    }
                    ArrayList arrayList2 = this.N;
                    gc4 gc4Var = (gc4) arrayList2.get(i6);
                    float f13 = f5;
                    boolean z9 = i6 < this.a0 && p(i6);
                    float f14 = f4;
                    if (i6 < this.a0 && i6 < textViewArr.length) {
                        boolean[] zArr = this.f;
                        if (z9 != zArr[i6]) {
                            zArr[i6] = z9;
                            if (z9) {
                                z5 = false;
                                if (gc4Var.b) {
                                    gc4Var.c(false, false);
                                    gc4Var.c(true, true);
                                }
                            } else {
                                ((gc4) textViewArr[i6]).a(gc4Var);
                                z5 = false;
                                ((gc4) textViewArr[i6]).c(false, true);
                                gc4Var.c(false, false);
                            }
                            if (!this.O0 && i6 >= this.a0) {
                                gc4Var.c(z5, true);
                            }
                            ((lf0) arrayList.get(i6)).setAlpha(i6 >= this.a0 ? p(i6) ? 1.0f : 0.0f : f6);
                            ((TextView) arrayList2.get(i6)).setAlpha(i6 >= this.a0 ? p(i6) ? 1.0f : 0.0f : f6);
                            i6++;
                            f5 = f13;
                            f4 = f14;
                        }
                    }
                    z5 = false;
                    if (!this.O0) {
                        gc4Var.c(z5, true);
                    }
                    ((lf0) arrayList.get(i6)).setAlpha(i6 >= this.a0 ? p(i6) ? 1.0f : 0.0f : f6);
                    ((TextView) arrayList2.get(i6)).setAlpha(i6 >= this.a0 ? p(i6) ? 1.0f : 0.0f : f6);
                    i6++;
                    f5 = f13;
                    f4 = f14;
                }
                float f15 = f5;
                float f16 = f4;
                z4 = f6 <= 0.0f || this.a0 < 3;
                if (z4 != this.W) {
                    this.W = z4;
                    b(z4);
                }
                ic4[] ic4VarArr = this.d;
                if (f6 > 0.0f) {
                    for (int i14 = 0; i14 < this.a0; i14++) {
                        ic4VarArr[i14].setRoundRadius(Math.round(am.X1(f6, am.M(f15), am.M(10.0f))));
                    }
                }
                if (z6) {
                    i7 = 2;
                    M2 = (measuredWidth - am.M(11.0f)) - (this.a0 == 2 ? am.M(100.0f) : am.M(72.0f));
                } else {
                    M2 = am.M(11.0f);
                    i7 = 2;
                }
                int M9 = am.M(10.0f);
                int M10 = am.M(72.0f);
                int E = zr8.E(2.0f, am.M(72.0f), i7);
                i8 = 0;
                while (true) {
                    i9 = this.a0;
                    if (i8 < i9) {
                        break;
                    }
                    float f17 = M9;
                    if (i9 >= i5) {
                        y = i8 == 0 ? M2 : (M2 + M10) - E;
                        if (i8 == 2) {
                            f17 = (M9 + M10) - E;
                        }
                    } else {
                        y = gp9.y(52.0f, i8, M2);
                    }
                    if (f6 > 0.0f && i8 < this.G0.length) {
                        y = am.U1(y, (n() + this.G0[i8]) - fc4Var.getScrollX(), f6);
                        f17 = am.U1(f17, i13, f6);
                    }
                    ic4 ic4Var = ic4VarArr[i8];
                    int round2 = Math.round(y);
                    int round3 = Math.round(f17);
                    int i15 = M2;
                    ic4Var.layout(round2, round3, ic4Var.getMeasuredWidth() + round2, ic4Var.getMeasuredHeight() + round3);
                    ic4Var.setAlpha(p(i8) ? 0.0f : 1.0f);
                    float u4 = u(f6, 0.2f, 1.0f);
                    if (ic4Var.I != u4) {
                        ic4Var.I = u4;
                        if (ic4Var.H) {
                            ic4Var.invalidate();
                        }
                    }
                    i8++;
                    M2 = i15;
                    i5 = 3;
                }
                float X15 = am.X1(f6, am.M(f16), am.M(6.0f));
                i10 = 0;
                while (i10 < textViewArr.length) {
                    TextView textView2 = textViewArr[i10];
                    ic4 ic4Var2 = ic4VarArr[i10];
                    int round4 = Math.round(ic4Var2.getRight() - X15);
                    int round5 = Math.round(ic4Var2.getBottom() - X15);
                    textView2.layout(round4 - textView2.getMeasuredWidth(), round5 - am.M(16.0f), round4, round5);
                    textView2.setAlpha((i10 >= this.a0 || p(i10)) ? 0.0f : this.a0 <= 2 ? 1.0f : u(f6, 0.4f, 1.0f));
                    i10++;
                }
            }
        }
        f = m;
        f2 = 1.0f;
        nc4Var = this.x;
        int measuredHeight42 = nc4Var.getMeasuredHeight();
        int measuredWidth32 = nc4Var.getMeasuredWidth();
        r(nc4Var, X1 + measuredWidth2 + am.M(6.0f), U1 - ((measuredHeight42 * f2) / 2.0f), f2);
        if (this.l0 >= 1.0f) {
        }
        float u5 = 1.0f - u(f6, 0.0f, 0.5f);
        nc4Var.setAlpha(f * u5);
        A = A(this.y0, this.x0);
        if (nc4Var.T != A) {
        }
        jc4[] jc4VarArr2 = this.B0;
        jc4Var = jc4VarArr2[2];
        if (jc4Var != null) {
        }
        float U132 = am.U1(M7 + measuredWidth2 + am.M(6.0f) + this.u0, (measuredWidth - am.M(14.0f)) - view.getMeasuredWidth(), f6);
        float measuredHeight52 = f3 - (view.getMeasuredHeight() / 2.0f);
        r(view, U132, measuredHeight52, 1.0f);
        float U142 = am.U1(0.7f, 1.0f, f6);
        r(view2, (U132 - am.M(10.0f)) - view2.getMeasuredWidth(), ((view.getMeasuredHeight() - view2.getMeasuredHeight()) / 2.0f) + measuredHeight52, 1.0f);
        view2.setPivotX(!jh6.a0 ? 0.0f : view2.getMeasuredWidth());
        view2.setPivotY(view2.getMeasuredHeight() / 2.0f);
        view2.setScaleX(U142);
        view2.setScaleY(U142);
        view2.setAlpha(f6);
        float X122 = am.X1(f6, am.M(14.0f), l);
        float X132 = am.X1(f6, this.i0, this.j0);
        float u22 = u(f6, 0.0f, 0.6f);
        float u32 = u(f6, 0.3f, 1.0f);
        float U152 = am.U1(1.0f, uma.R0 / t(), f6);
        View view32 = this.s;
        r(view32, X122, X132, U152);
        view32.setVisibility(u22 >= 1.0f ? 0 : 4);
        float f102 = 1.0f - u22;
        view32.setAlpha(m(0) * this.f0 * f102);
        jc4Var2 = jc4VarArr2[0];
        if (jc4Var2 != null) {
        }
        float U162 = am.U1(t() / uma.R0, 1.0f, f6);
        float X142 = am.X1(f6, this.i0, this.k0);
        i5 = 3;
        float m22 = m(3);
        if (this.w0) {
        }
        View view42 = this.y;
        r(view42, X122, X142, U162);
        view42.setAlpha(m22 * u32);
        jc4Var3 = jc4VarArr2[3];
        if (jc4Var3 != null) {
        }
        View view52 = this.I;
        r(view52, X122, X132, U162);
        vc4 vc4Var2 = this.J;
        vc4Var2.layout(0, 0, vc4Var2.getMeasuredWidth(), vc4Var2.getMeasuredHeight());
        view52.setAlpha(m(1) * u32);
        jc4Var4 = jc4VarArr2[1];
        if (jc4Var4 != null) {
        }
        view52.setVisibility((this.U || u32 <= 0.0f) ? 4 : 0);
        if (this.D0 >= this.C0) {
        }
        f4 = 4.0f;
        float M82 = ((am.M(4.0f) + view52.getMeasuredHeight()) * U162) + X132;
        View view62 = this.w;
        r(view62, X122, M82, 1.0f);
        if (!z8) {
        }
        view62.setAlpha(f12);
        view62.setVisibility(f12 <= 0.0f ? 0 : 4);
        int measuredHeight62 = view52.getMeasuredHeight() + (!z8 ? Math.round((1.0f - this.e0) * (am.M(4.0f) + Math.max(am.M(20.0f), view62.getMeasuredHeight()))) : 0);
        z2 = this.U;
        int i122 = this.j0;
        f5 = 8.0f;
        if (z2) {
        }
        int i132 = M + i122;
        fc4 fc4Var2 = this.K;
        fc4Var2.layout(0, i132, measuredWidth, fc4Var2.getMeasuredHeight() + i132);
        if (f6 <= 0.0f) {
        }
        fc4Var2.setVisibility(z3 ? 0 : 4);
        if (z3) {
        }
        i6 = 0;
        while (true) {
            ArrayList arrayList3 = this.M;
            size = arrayList3.size();
            textViewArr = this.e;
            if (i6 < size) {
            }
            ((TextView) arrayList2.get(i6)).setAlpha(i6 >= this.a0 ? p(i6) ? 1.0f : 0.0f : f6);
            i6++;
            f5 = f13;
            f4 = f14;
        }
        float f152 = f5;
        float f162 = f4;
        if (f6 <= 0.0f) {
        }
        if (z4 != this.W) {
        }
        ic4[] ic4VarArr2 = this.d;
        if (f6 > 0.0f) {
        }
        if (z6) {
        }
        int M92 = am.M(10.0f);
        int M102 = am.M(72.0f);
        int E2 = zr8.E(2.0f, am.M(72.0f), i7);
        i8 = 0;
        while (true) {
            i9 = this.a0;
            if (i8 < i9) {
            }
            i8++;
            M2 = i15;
            i5 = 3;
        }
        float X152 = am.X1(f6, am.M(f162), am.M(6.0f));
        i10 = 0;
        while (i10 < textViewArr.length) {
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        int size = View.MeasureSpec.getSize(i);
        float f = this.d0;
        int M2 = size - (this.T ? (this.a0 == 2 ? am.M(100.0f) : am.M(72.0f)) + am.M(40.0f) : am.M(25.0f));
        int l = (size - l()) - am.M(14.0f);
        TextView textView = this.n;
        int ceil = (int) Math.ceil(textView.getPaint().measureText(textView.getText().toString()));
        TextView textView2 = this.r;
        textView2.measure(0, 0);
        textView.measure(0, 0);
        int M3 = textView2.getVisibility() == 8 ? 0 : am.M(10.0f) + textView2.getMeasuredWidth();
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(am.M(140.0f), TLObject.FLAG_31);
        nc4 nc4Var = this.x;
        nc4Var.measure(makeMeasureSpec, 0);
        this.u0 = A(this.q0, nc4Var.getVisibility() == 8 ? 0.0f : am.M(6.0f) + nc4Var.getMeasuredWidth());
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.max(0, (int) (am.X1(f, xz6.x(Math.round(((((uma.R0 * 2.0f) + 13.0f) / 3.0f) * 16.0f) / 15.0f) + 12, M2, ceil) - Math.round(this.u0), ((l - ceil) - M3) - am.M(8.0f)) / am.U1(0.8666667f, 1.0f, this.d0))), TLObject.FLAG_31);
        TextView textView3 = this.h;
        textView3.measure(makeMeasureSpec2, 0);
        this.i0 = am.M(5.0f) + am.M(10.0f) + Math.max(am.M(Math.round(((((uma.R0 * 2.0f) + 13.0f) / 3.0f) * 16.0f) / 15.0f)), Math.max(textView.getMeasuredHeight(), Math.round(textView3.getMeasuredHeight() * 0.8666667f)));
        this.j0 = am.M(4.0f) + am.M(12.0f) + Math.max(am.M(20.0f), Math.max(textView3.getMeasuredHeight(), Math.max(textView.getMeasuredHeight(), textView2.getMeasuredHeight())));
        int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(l, TLObject.FLAG_31);
        nc4 nc4Var2 = this.y;
        nc4Var2.measure(makeMeasureSpec3, 0);
        float M4 = nc4Var2.getVisibility() == 8 ? 0.0f : am.M(6.0f) + nc4Var2.getMeasuredHeight();
        this.v0 = M4;
        float A = A(this.p0, M4);
        this.t0 = A;
        int i3 = this.j0;
        this.k0 = i3;
        this.j0 = Math.round(A) + i3;
        int i4 = TLObject.FLAG_30;
        this.s.measure(View.MeasureSpec.makeMeasureSpec(M2, TLObject.FLAG_30), 0);
        this.r0 = A(this.n0, r12.getMeasuredHeight());
        int E = zr8.E(2.0f, am.M(72.0f), 2);
        this.g0 = Math.max(am.M(11.0f) + Math.round(this.r0) + this.i0, this.T ? am.M(94.0f) : 0);
        int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(l, TLObject.FLAG_30);
        vc4 vc4Var = this.J;
        vc4Var.measure(makeMeasureSpec4, 0);
        this.C0 = this.U ? vc4Var.getMeasuredHeight() : 0;
        Layout layout = vc4Var.getLayout();
        int lineBottom = (layout == null || layout.getLineCount() <= 10) ? this.C0 : layout.getLineBottom(9);
        this.D0 = lineBottom;
        boolean z = lineBottom < this.C0;
        float A2 = A(this.o0, Math.round(am.X1(this.e0, lineBottom, r13)));
        this.s0 = A2;
        int round = Math.round(A2);
        this.I.measure(View.MeasureSpec.makeMeasureSpec(l, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(round, TLObject.FLAG_30));
        this.w.measure(0, 0);
        int round2 = z ? Math.round((1.0f - this.e0) * (am.M(4.0f) + Math.max(am.M(20.0f), r9.getMeasuredHeight()))) : 0;
        ArrayList arrayList = this.O;
        int size2 = arrayList.size();
        if (this.G0.length != size2) {
            this.G0 = new int[size2];
            this.H0 = new int[size2];
        }
        if (size2 == 0) {
            this.E0 = 0;
        } else if (size2 == 1) {
            float c = c((ca7) arrayList.get(0));
            float f2 = l;
            float min = Math.min(f2 / c, Math.min(am.M(420.0f), 1.25f * f2));
            this.H0[0] = (int) Math.min(f2, c * min);
            this.E0 = (int) Math.max(min, am.M(120.0f));
        } else {
            float f3 = l;
            this.E0 = (int) Math.min(am.M(220.0f), 0.75f * f3);
            int i5 = 0;
            int i6 = 0;
            while (i5 < size2) {
                float c2 = c((ca7) arrayList.get(i5));
                this.G0[i5] = i6;
                int[] iArr = this.H0;
                float f4 = this.E0;
                iArr[i5] = (int) Math.min(f3, Math.max(f4 * 0.5f, Math.min(f4 * 1.6f, f4 * c2)));
                i6 = gp9.w(4.0f, this.H0[i5], i6);
                i5++;
                i4 = TLObject.FLAG_30;
            }
        }
        int i7 = i4;
        this.K.measure(View.MeasureSpec.makeMeasureSpec(size, i7), View.MeasureSpec.makeMeasureSpec(this.E0, i7));
        int i8 = this.j0;
        boolean z2 = this.U;
        int i9 = (z2 ? round + round2 : 0) + i8;
        if (this.E0 > 0) {
            int i10 = round + round2;
            if (z2) {
                i8 += i10;
                M = am.M(8.0f);
            } else {
                M = am.M(4.0f);
            }
            i9 = M + i8 + this.E0;
        }
        this.h0 = xz6.e(12.0f, i9, am.M(uma.R0 + 44));
        int M5 = am.M(uma.R0 + 20);
        this.c.measure(View.MeasureSpec.makeMeasureSpec(M5, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(M5, TLObject.FLAG_30));
        int i11 = 0;
        while (true) {
            ic4[] ic4VarArr = this.d;
            if (i11 >= ic4VarArr.length) {
                break;
            }
            int i12 = this.a0;
            int M6 = i12 >= 3 ? E : i12 == 2 ? am.M(48.0f) : am.M(72.0f);
            int M7 = (this.a0 < 3 || i11 <= 0) ? am.M(72.0f) : E;
            if (i11 < this.a0) {
                if (i11 < this.H0.length && f > 0.0f) {
                    M6 = Math.round(am.X1(f, M6, r8[i11]));
                    M7 = Math.round(am.X1(f, M7, this.E0));
                }
            }
            ic4VarArr[i11].measure(View.MeasureSpec.makeMeasureSpec(M6, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(M7, TLObject.FLAG_30));
            i11++;
        }
        for (TextView textView4 : this.e) {
            textView4.measure(View.MeasureSpec.makeMeasureSpec(this.a0 == 2 ? am.M(40.0f) : am.M(64.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(am.M(16.0f), TLObject.FLAG_30));
        }
        setMeasuredDimension(size, Math.round(am.X1(f, this.g0, this.h0)));
    }

    public final boolean p(int i) {
        if (this.d0 < 1.0f) {
            return false;
        }
        ArrayList arrayList = this.M;
        return i < arrayList.size() && ((lf0) arrayList.get(i)).getImageReceiver().C();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    public final void q() {
        if (this.V) {
            return;
        }
        ArrayList arrayList = this.O;
        if (arrayList.isEmpty()) {
            return;
        }
        ?? r2 = 1;
        this.V = true;
        if (this.I0.length != arrayList.size()) {
            this.I0 = new String[arrayList.size()];
        }
        boolean z = false;
        int i = 0;
        while (i < arrayList.size()) {
            String[] strArr = this.I0;
            Point point = am.q;
            int min = (int) (Math.min(point.x, point.y) / am.p);
            strArr[i] = min + "_" + ((int) (min * 1.34f));
            ca7 ca7Var = (ca7) arrayList.get(i);
            boolean h = h(ca7Var);
            ArrayList arrayList2 = this.M;
            if (h) {
                lf0 lf0Var = (lf0) arrayList2.get(i);
                String str = this.I0[i];
                boolean z2 = this.d0 >= 1.0f ? r2 : z;
                TLRPC.Document F0 = ca7Var.F0();
                vs5 vs5Var = null;
                TLRPC.PhotoSize x = gf4.x(F0.thumbs, am.a1(z), z, null, r2);
                TLRPC.PhotoSize x2 = gf4.x(F0.thumbs, 40, z, null, z);
                ImageReceiver imageReceiver = lf0Var.getImageReceiver();
                imageReceiver.x0 = r2;
                imageReceiver.u0 = z2;
                imageReceiver.M(r2);
                vs5 b = vs5.b(F0);
                vs5 c = vs5.c(x, F0);
                if (x2 != null && x2 != x) {
                    vs5Var = vs5.c(x2, F0);
                }
                imageReceiver.Y(b, "g", c, str, vs5Var, ah4.o(str, "_b"), ca7Var.I1, F0.size, null, ca7Var, 0);
                if (z2) {
                    imageReceiver.w0(false);
                }
            } else {
                y((lf0) arrayList2.get(i), ca7Var, am.a1(z), false, this.I0[i], false);
            }
            i++;
            r2 = 1;
            z = false;
        }
        for (int i2 = 0; i2 < this.a0 && i2 < arrayList.size(); i2++) {
            y(this.d[i2], (ca7) arrayList.get(i2), am.a1(false), false, this.I0[i2], true);
        }
        this.O0 = this.d0 >= 1.0f;
        C();
    }

    public final void r(View view, float f, float f2, float f3) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        view.setPivotX(jh6.a0 ? measuredWidth : 0.0f);
        view.setPivotY(0.0f);
        view.setScaleX(f3);
        view.setScaleY(f3);
        if (jh6.a0) {
            f = (getMeasuredWidth() - f) - measuredWidth;
        }
        int floor = (int) Math.floor(f);
        int floor2 = (int) Math.floor(f2);
        view.layout(floor, floor2, measuredWidth + floor, measuredHeight + floor2);
        view.setTranslationX(f - floor);
        view.setTranslationY(f2 - floor2);
    }

    public void setHost(kc4 kc4Var) {
        this.P = kc4Var;
    }

    public void setMessage(ca7 ca7Var) {
        x(ca7Var, null);
    }

    @Override // tz5
    public void setScrimHidden(boolean z) {
        if (this.Q0 != z) {
            this.Q0 = z;
            if (getParent() instanceof View) {
                ((View) getParent()).invalidate();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v() {
        int i;
        kc4 kc4Var;
        boolean z;
        TLRPC.Message message = this.Q.k;
        kc4 kc4Var2 = this.P;
        if (kc4Var2 != null) {
            hs7 hs7Var = (hs7) kc4Var2;
            if (hs7Var.o3 == 0) {
                i = hs7Var.F3.o0.k(message);
                this.E = i;
                kc4Var = this.P;
                String str = null;
                if (kc4Var != null) {
                    ca7 ca7Var = this.Q;
                    hs7 hs7Var2 = (hs7) kc4Var;
                    if (hs7Var2.o3 == 0) {
                        str = hs7Var2.F3.o0.j(ca7Var.k);
                    }
                }
                this.F = str;
                z = (this.E == 2 || message.translatedText == null || TextUtils.isEmpty(message.message) || TextUtils.isEmpty(message.translatedText.text)) ? false : true;
                this.G = z;
                if (z && this.E == 2) {
                    this.E = 0;
                    return;
                }
            }
        }
        i = 0;
        this.E = i;
        kc4Var = this.P;
        String str2 = null;
        if (kc4Var != null) {
        }
        this.F = str2;
        if (this.E == 2) {
        }
        this.G = z;
        if (z) {
        }
    }

    public final void w() {
        int i = 0;
        while (true) {
            jc4[] jc4VarArr = this.B0;
            if (i >= jc4VarArr.length) {
                return;
            }
            jc4 jc4Var = jc4VarArr[i];
            if (jc4Var != null) {
                jc4Var.b.recycle();
            }
            jc4VarArr[i] = null;
            i++;
        }
    }

    public final void x(ca7 ca7Var, ArrayList arrayList) {
        String str;
        int i;
        int e;
        CharSequence charSequence;
        TextView[] textViewArr;
        ic4[] ic4VarArr;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int i2;
        ArrayList arrayList4 = arrayList;
        a();
        this.Q = ca7Var;
        TLRPC.Message message = ca7Var.k;
        long B0 = ca7.B0(message);
        int i3 = this.a;
        TLObject M0 = B0 < 0 ? li7.s1(i3).M0(Long.valueOf(-B0)) : li7.s1(i3).X1(Long.valueOf(B0));
        zc0 zc0Var = new zc0((ewb) null);
        if (M0 instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) M0;
            zc0Var.p(chat);
            str = chat.title;
            i = ve2.F(chat);
        } else if (M0 instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) M0;
            zc0Var.q(user);
            str = rjc.r(user);
            i = rjc.f(user);
        } else {
            str = "";
            i = 0;
        }
        ewb ewbVar = this.b;
        if (i < 7) {
            e = jwb.w0(jwb.r8[i], ewbVar);
        } else {
            bi7 bi7Var = li7.s1(i3).H3;
            ai7 d = bi7Var != null ? bi7Var.d(i) : null;
            e = d != null ? d.e(0, ewbVar) : jwb.w0(jwb.r8[0], ewbVar);
        }
        this.c0 = e;
        this.c.g(M0, zc0Var);
        ArrayList arrayList5 = ca7Var.a2;
        if (arrayList5 == null || arrayList5.isEmpty() || (charSequence = am.y1(str, arrayList5, ewbVar)) == null) {
            charSequence = str;
        }
        TextView textView = this.h;
        textView.setText(ay3.m(charSequence, textView.getPaint().getFontMetricsInt(), false, null, 0));
        long j = message.date;
        long currentTimeMillis = (System.currentTimeMillis() / 1000) - j;
        String P = (currentTimeMillis < 3600 || currentTimeMillis >= 86400) ? jh6.P(j) : jh6.G((int) (currentTimeMillis / 3600), "ShortHoursAgo", new Object[0]);
        TextView textView2 = this.n;
        textView2.setText(P);
        int i4 = message.views;
        String S = i4 > 0 ? jh6.S(null, i4) : null;
        TextView textView3 = this.r;
        textView3.setText(S);
        textView3.setVisibility(message.views > 0 ? 0 : 8);
        this.S = arrayList4;
        boolean z = true;
        if (arrayList4 == null || arrayList4.size() <= 1) {
            arrayList4 = new ArrayList(1);
            arrayList4.add(ca7Var);
        }
        this.R = arrayList4;
        ArrayList arrayList6 = this.O;
        arrayList6.clear();
        int size = arrayList4.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList4.get(i5);
            i5++;
            ca7 ca7Var2 = (ca7) obj;
            if (o(ca7Var2)) {
                arrayList6.add(ca7Var2);
            }
        }
        i();
        v();
        f();
        g();
        this.a0 = 0;
        int i6 = 0;
        while (true) {
            textViewArr = this.e;
            if (i6 >= textViewArr.length) {
                break;
            }
            gc4 gc4Var = (gc4) textViewArr[i6];
            gc4Var.c(false, false);
            gc4Var.a = null;
            this.f[i6] = false;
            i6++;
        }
        int i7 = 0;
        while (true) {
            int size2 = arrayList4.size();
            ic4VarArr = this.d;
            if (i7 >= size2 || (i2 = this.a0) >= ic4VarArr.length) {
                break;
            }
            ic4 ic4Var = ic4VarArr[i2];
            ic4Var.setImageDrawable(null);
            if (y(ic4Var, (ca7) arrayList4.get(i7), am.M(72.0f), true, "72_72", false)) {
                textViewArr[this.a0].setText(E((ca7) arrayList4.get(i7)));
                boolean z2 = ca7.L4(((ca7) arrayList4.get(i7)).k) && !h((ca7) arrayList4.get(i7));
                if (ic4Var.H != z2) {
                    ic4Var.H = z2;
                    ic4Var.invalidate();
                }
                this.a0++;
            }
            i7++;
        }
        this.T = this.a0 > 0;
        int i8 = 0;
        while (i8 < ic4VarArr.length) {
            ic4VarArr[i8].setVisibility(i8 < this.a0 ? 0 : 8);
            if (i8 >= this.a0) {
                ic4VarArr[i8].setImageDrawable(null);
            }
            i8++;
        }
        boolean z3 = this.a0 < 3;
        this.W = z3;
        b(z3);
        int i9 = 0;
        while (i9 < textViewArr.length) {
            TextView textView4 = textViewArr[i9];
            textView4.setVisibility((i9 >= this.a0 || TextUtils.isEmpty(textView4.getText())) ? 8 : 0);
            i9++;
        }
        this.V = false;
        this.K.scrollTo(0, 0);
        while (true) {
            arrayList2 = this.M;
            int size3 = arrayList2.size();
            int size4 = arrayList6.size();
            arrayList3 = this.N;
            if (size3 >= size4) {
                break;
            }
            ic4 ic4Var2 = new ic4(getContext());
            ic4Var2.setRoundRadius(am.M(10.0f));
            ic4Var2.getImageReceiver().l1 = (byte) 2;
            ic4Var2.getImageReceiver().h1 = new dc4(this);
            ic4Var2.setTag(Integer.valueOf(arrayList2.size()));
            arrayList2.add(ic4Var2);
            jd jdVar = this.L;
            jdVar.addView(ic4Var2);
            gc4 gc4Var2 = new gc4(getContext());
            z(gc4Var2, 12, jwb.G6);
            gc4Var2.setTextColor(-1);
            gc4Var2.setGravity(17);
            gc4Var2.setTag(Integer.valueOf(arrayList3.size()));
            arrayList3.add(gc4Var2);
            jdVar.addView(gc4Var2);
        }
        int i10 = 0;
        while (i10 < arrayList2.size()) {
            lf0 lf0Var = (lf0) arrayList2.get(i10);
            TextView textView5 = (TextView) arrayList3.get(i10);
            lf0Var.setImageDrawable(null);
            boolean z4 = i10 < arrayList6.size() ? z : false;
            lf0Var.setVisibility(z4 ? 0 : 8);
            String E = z4 ? E((ca7) arrayList6.get(i10)) : null;
            gc4 gc4Var3 = (gc4) textView5;
            gc4Var3.c(false, false);
            gc4Var3.a = null;
            textView5.setText(E);
            textView5.setVisibility(TextUtils.isEmpty(E) ? 8 : 0);
            ic4 ic4Var3 = (ic4) lf0Var;
            boolean z5 = z4 && ca7.L4(((ca7) arrayList6.get(i10)).k) && !h((ca7) arrayList6.get(i10));
            if (ic4Var3.H != z5) {
                ic4Var3.H = z5;
                ic4Var3.invalidate();
            }
            i10++;
            z = true;
        }
        am.r(this.N0);
        setContentDescription(str + ", " + ((Object) textView2.getText()) + ", " + ((Object) this.s.getText()));
        kc4 kc4Var = this.P;
        if (kc4Var != null) {
            hs7 hs7Var = (hs7) kc4Var;
            ms7 ms7Var = hs7Var.F3;
            js7 js7Var = (js7) ms7Var.W.get(ms7.E1(hs7Var.o3, ca7Var));
            if (js7Var == null) {
                js7Var = ms7Var.V;
            }
            this.d0 = Math.max(0.0f, Math.min(1.0f, js7Var.a));
            hs7 hs7Var2 = (hs7) this.P;
            js7 js7Var2 = (js7) hs7Var2.F3.X.get(ms7.E1(hs7Var2.o3, ca7Var));
            this.e0 = Math.max(0.0f, Math.min(1.0f, js7Var2 != null ? js7Var2.a : 0.0f));
        }
        if (this.d0 > 0.0f) {
            q();
        }
        requestLayout();
    }

    public final void z(TextView textView, int i, int i2) {
        textView.setTextSize(1, i);
        hxb.X(textView, i2, this.b);
        textView.setIncludeFontPadding(false);
        textView.setElegantTextHeight(false);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 28) {
            textView.setFallbackLineSpacing(false);
        }
        if (i3 >= 35) {
            textView.setLocalePreferredLineHeightForMinimumUsed(false);
        }
        textView.setGravity(16);
    }
}
