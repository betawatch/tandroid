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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class mc4 extends FrameLayout implements ry5 {
    public static final /* synthetic */ int R0 = 0;
    public final Rect A0;
    public final hc4[] B0;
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
    public final tc4 J;
    public float J0;
    public final cc4 K;
    public final Paint K0;
    public final ld L;
    public final TextPaint L0;
    public final ArrayList M;
    public Drawable M0;
    public final ArrayList N;
    public final zb4 N0;
    public final ArrayList O;
    public boolean O0;
    public ic4 P;
    public boolean P0;
    public k97 Q;
    public boolean Q0;
    public ArrayList R;
    public ArrayList S;
    public boolean T;
    public boolean U;
    public boolean V;
    public boolean W;
    public final int a;
    public int a0;
    public final nvb b;
    public boolean b0;
    public final gf0 c;
    public int c0;
    public final gc4[] d;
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
    public final tm s;
    public float s0;
    public float t0;
    public float u0;
    public float v0;
    public final TextView w;
    public boolean w0;
    public final lc4 x;
    public float x0;
    public final lc4 y;
    public float y0;
    public boolean z0;

    /* JADX WARN: Multi-variable type inference failed */
    public mc4(int i, nvb nvbVar, Context context) {
        super(context);
        this.d = new gc4[3];
        this.e = new TextView[3];
        this.f = new boolean[3];
        this.M = new ArrayList();
        this.N = new ArrayList();
        this.O = new ArrayList();
        this.f0 = 1.0f;
        this.l0 = 1.0f;
        this.A0 = new Rect();
        this.B0 = new hc4[4];
        int i2 = 0;
        this.G0 = new int[0];
        this.H0 = new int[0];
        this.I0 = new String[0];
        final byte b = 1;
        this.K0 = new Paint(1);
        this.L0 = new TextPaint(1);
        this.N0 = new zb4(this, (byte) 0);
        this.a = i;
        this.b = nvbVar;
        setWillNotDraw(false);
        gf0 gf0Var = new gf0(context);
        this.c = gf0Var;
        gf0Var.setRoundRadius(ul.M(8.0f));
        addView(gf0Var);
        int i3 = svb.G6;
        TextView textView = new TextView(context);
        z(textView, 15, i3);
        this.h = textView;
        yt7.i(textView);
        textView.setTypeface(ul.o());
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        addView(textView);
        int i4 = svb.q9;
        TextView textView2 = new TextView(context);
        z(textView2, 13, i4);
        this.n = textView2;
        textView2.setSingleLine(true);
        addView(textView2);
        TextView textView3 = new TextView(context);
        z(textView3, 13, i4);
        this.r = textView3;
        textView3.setSingleLine(true);
        textView3.setCompoundDrawablePadding(ul.M(3.0f));
        Drawable mutate = context.getDrawable(R.drawable.msg_views).mutate();
        this.H = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(svb.w0(i4, nvbVar), PorterDuff.Mode.SRC_IN));
        mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
        textView3.setCompoundDrawables(mutate, null, null, null);
        addView(textView3);
        lc4 lc4Var = new lc4(i4, nvbVar, context);
        this.x = lc4Var;
        lc4Var.setSingleLine(true);
        lc4Var.setEllipsize(truncateAt);
        addView(lc4Var);
        lc4 lc4Var2 = new lc4(svb.y6, nvbVar, context);
        this.y = lc4Var2;
        lc4Var2.setMaxLines(2);
        lc4Var2.setEllipsize(truncateAt);
        int i5 = svb.J6;
        lc4Var2.setLinkTextColor(svb.w0(i5, nvbVar));
        addView(lc4Var2);
        tm tmVar = new tm(context);
        tmVar.setCacheType(26);
        z(tmVar, 15, svb.g9);
        this.s = tmVar;
        yt7.i(tmVar);
        tmVar.setMaxLines(3);
        tmVar.setEllipsize(truncateAt);
        tmVar.setGravity(8388659);
        addView(tmVar);
        b6 b6Var = new b6(context, (byte) 13);
        this.I = b6Var;
        final tc4 tc4Var = new tc4(context, nvbVar);
        this.J = tc4Var;
        tc4Var.setMonoCopier(new ac4(this));
        final Object[] objArr = 0 == true ? 1 : 0;
        tc4Var.setOnLinkPressListener(new cb6(this) { // from class: bc4
            public final /* synthetic */ mc4 b;

            {
                this.b = this;
            }

            @Override // cb6
            public final void a(ClickableSpan clickableSpan) {
                k97 k97Var;
                String url;
                byte b2 = objArr;
                mc4 mc4Var = this.b;
                switch (b2) {
                    case 0:
                        ic4 ic4Var = mc4Var.P;
                        if (ic4Var != null && (k97Var = mc4Var.Q) != null) {
                            if (!((mr7) ic4Var).X1(k97Var, clickableSpan)) {
                                ((mr7) mc4Var.P).s3.f(tc4Var, mc4Var.Q, mc4Var.R, clickableSpan, false);
                                break;
                            }
                        } else {
                            clickableSpan.onClick(mc4Var.J);
                            break;
                        }
                        break;
                    default:
                        if (mc4Var.P != null && mc4Var.Q != null) {
                            tc4 tc4Var2 = tc4Var;
                            tc4Var2.performHapticFeedback(0);
                            ic4 ic4Var2 = mc4Var.P;
                            k97 k97Var2 = mc4Var.Q;
                            ArrayList arrayList = mc4Var.R;
                            mr7 mr7Var = (mr7) ic4Var2;
                            rr7 rr7Var = mr7Var.F3;
                            or7 or7Var = (or7) rr7Var.W.get(rr7.z1(mr7Var.o3, k97Var2));
                            if (!(or7Var != null ? or7Var.b() : rr7Var.V.b())) {
                                hs7 hs7Var = mr7Var.s3;
                                rr7 rr7Var2 = hs7Var.a;
                                if (clickableSpan != null && rr7Var2.getParentActivity() != null) {
                                    if (!(clickableSpan instanceof fgc)) {
                                        if (!(clickableSpan instanceof rr4)) {
                                            if (!(clickableSpan instanceof cgc)) {
                                                if ((clickableSpan instanceof URLSpan) && (url = ((URLSpan) clickableSpan).getURL()) != null) {
                                                    if (!url.startsWith("tel:")) {
                                                        hs7Var.k(tc4Var2, k97Var2, arrayList, clickableSpan, url);
                                                        break;
                                                    } else {
                                                        hs7Var.l(tc4Var2, clickableSpan, url.substring(4));
                                                        break;
                                                    }
                                                }
                                            } else {
                                                String url2 = ((cgc) clickableSpan).getURL();
                                                if (url2 != null) {
                                                    if (!url2.startsWith("tel:")) {
                                                        if (!url2.startsWith("tonaddress:")) {
                                                            if (!url2.startsWith("card:")) {
                                                                if (!url2.startsWith("/") && !url2.startsWith(MediaStreamTrack.VIDEO_TRACK_KIND) && !url2.startsWith(MediaStreamTrack.AUDIO_TRACK_KIND)) {
                                                                    if (!url2.startsWith("@")) {
                                                                        hs7Var.k(tc4Var2, k97Var2, arrayList, clickableSpan, url2);
                                                                        break;
                                                                    } else {
                                                                        String substring = url2.substring(1);
                                                                        hu1 d = hs7Var.d(tc4Var2, clickableSpan);
                                                                        TLObject c2 = hs7Var.a().c2(substring);
                                                                        wn1 wn1Var = new wn1(hs7Var, d, tc4Var2, substring, clickableSpan, (byte) 7);
                                                                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(rr7Var2.getCurrentAccount());
                                                                        TL_account.checkUsername checkusername = new TL_account.checkUsername();
                                                                        checkusername.username = substring;
                                                                        d.b = new bv2(connectionsManager, connectionsManager.sendRequest(checkusername, new po0((Object) hs7Var, (Object) c2, (Object) wn1Var, (Object) substring, (Object) connectionsManager, (Object) d, (byte) 3)), (byte) 2);
                                                                        d.d();
                                                                        break;
                                                                    }
                                                                }
                                                            } else {
                                                                hs7Var.i(tc4Var2, clickableSpan, url2.substring(5));
                                                                break;
                                                            }
                                                        } else {
                                                            hs7Var.m(tc4Var2, clickableSpan, url2.substring(11));
                                                            break;
                                                        }
                                                    } else {
                                                        hs7Var.l(tc4Var2, clickableSpan, url2.substring(4));
                                                        break;
                                                    }
                                                }
                                            }
                                        } else {
                                            rr4 rr4Var = (rr4) clickableSpan;
                                            hs7Var.j(tc4Var2, k97Var2, arrayList, rr4Var, rr4Var.b);
                                            break;
                                        }
                                    } else if (!hs7Var.c(k97Var2, clickableSpan)) {
                                        hs7Var.f(tc4Var2, k97Var2, arrayList, clickableSpan, true);
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                }
            }
        });
        tc4Var.setOnLinkLongPressListener(new cb6(this) { // from class: bc4
            public final /* synthetic */ mc4 b;

            {
                this.b = this;
            }

            @Override // cb6
            public final void a(ClickableSpan clickableSpan) {
                k97 k97Var;
                String url;
                byte b2 = b;
                mc4 mc4Var = this.b;
                switch (b2) {
                    case 0:
                        ic4 ic4Var = mc4Var.P;
                        if (ic4Var != null && (k97Var = mc4Var.Q) != null) {
                            if (!((mr7) ic4Var).X1(k97Var, clickableSpan)) {
                                ((mr7) mc4Var.P).s3.f(tc4Var, mc4Var.Q, mc4Var.R, clickableSpan, false);
                                break;
                            }
                        } else {
                            clickableSpan.onClick(mc4Var.J);
                            break;
                        }
                        break;
                    default:
                        if (mc4Var.P != null && mc4Var.Q != null) {
                            tc4 tc4Var2 = tc4Var;
                            tc4Var2.performHapticFeedback(0);
                            ic4 ic4Var2 = mc4Var.P;
                            k97 k97Var2 = mc4Var.Q;
                            ArrayList arrayList = mc4Var.R;
                            mr7 mr7Var = (mr7) ic4Var2;
                            rr7 rr7Var = mr7Var.F3;
                            or7 or7Var = (or7) rr7Var.W.get(rr7.z1(mr7Var.o3, k97Var2));
                            if (!(or7Var != null ? or7Var.b() : rr7Var.V.b())) {
                                hs7 hs7Var = mr7Var.s3;
                                rr7 rr7Var2 = hs7Var.a;
                                if (clickableSpan != null && rr7Var2.getParentActivity() != null) {
                                    if (!(clickableSpan instanceof fgc)) {
                                        if (!(clickableSpan instanceof rr4)) {
                                            if (!(clickableSpan instanceof cgc)) {
                                                if ((clickableSpan instanceof URLSpan) && (url = ((URLSpan) clickableSpan).getURL()) != null) {
                                                    if (!url.startsWith("tel:")) {
                                                        hs7Var.k(tc4Var2, k97Var2, arrayList, clickableSpan, url);
                                                        break;
                                                    } else {
                                                        hs7Var.l(tc4Var2, clickableSpan, url.substring(4));
                                                        break;
                                                    }
                                                }
                                            } else {
                                                String url2 = ((cgc) clickableSpan).getURL();
                                                if (url2 != null) {
                                                    if (!url2.startsWith("tel:")) {
                                                        if (!url2.startsWith("tonaddress:")) {
                                                            if (!url2.startsWith("card:")) {
                                                                if (!url2.startsWith("/") && !url2.startsWith(MediaStreamTrack.VIDEO_TRACK_KIND) && !url2.startsWith(MediaStreamTrack.AUDIO_TRACK_KIND)) {
                                                                    if (!url2.startsWith("@")) {
                                                                        hs7Var.k(tc4Var2, k97Var2, arrayList, clickableSpan, url2);
                                                                        break;
                                                                    } else {
                                                                        String substring = url2.substring(1);
                                                                        hu1 d = hs7Var.d(tc4Var2, clickableSpan);
                                                                        TLObject c2 = hs7Var.a().c2(substring);
                                                                        wn1 wn1Var = new wn1(hs7Var, d, tc4Var2, substring, clickableSpan, (byte) 7);
                                                                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(rr7Var2.getCurrentAccount());
                                                                        TL_account.checkUsername checkusername = new TL_account.checkUsername();
                                                                        checkusername.username = substring;
                                                                        d.b = new bv2(connectionsManager, connectionsManager.sendRequest(checkusername, new po0((Object) hs7Var, (Object) c2, (Object) wn1Var, (Object) substring, (Object) connectionsManager, (Object) d, (byte) 3)), (byte) 2);
                                                                        d.d();
                                                                        break;
                                                                    }
                                                                }
                                                            } else {
                                                                hs7Var.i(tc4Var2, clickableSpan, url2.substring(5));
                                                                break;
                                                            }
                                                        } else {
                                                            hs7Var.m(tc4Var2, clickableSpan, url2.substring(11));
                                                            break;
                                                        }
                                                    } else {
                                                        hs7Var.l(tc4Var2, clickableSpan, url2.substring(4));
                                                        break;
                                                    }
                                                }
                                            }
                                        } else {
                                            rr4 rr4Var = (rr4) clickableSpan;
                                            hs7Var.j(tc4Var2, k97Var2, arrayList, rr4Var, rr4Var.b);
                                            break;
                                        }
                                    } else if (!hs7Var.c(k97Var2, clickableSpan)) {
                                        hs7Var.f(tc4Var2, k97Var2, arrayList, clickableSpan, true);
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                }
            }
        });
        tc4Var.setTextSize(1, fma.R0);
        qwb.X(tc4Var, i3, nvbVar);
        tc4Var.setLinkTextColor(svb.w0(i5, nvbVar));
        tc4Var.setIncludeFontPadding(false);
        tc4Var.setGravity(8388659);
        yt7.i(tc4Var);
        b6Var.addView(tc4Var);
        addView(b6Var);
        int i6 = svb.n6;
        TextView textView4 = new TextView(context);
        z(textView4, 15, i6);
        this.w = textView4;
        textView4.setText(fg6.M0(2131745012, null));
        textView4.setSingleLine(true);
        addView(textView4);
        ld ldVar = new ld((byte) 20, context, (Object) this);
        this.L = ldVar;
        cc4 cc4Var = new cc4(context, (byte) 0);
        this.K = cc4Var;
        cc4Var.setHorizontalScrollBarEnabled(false);
        cc4Var.setLayoutDirection(0);
        cc4Var.addView(ldVar, new FrameLayout.LayoutParams(-2, -1));
        cc4Var.setVisibility(4);
        cc4Var.setOnScrollChangeListener(new vv(this, b));
        addView(cc4Var);
        int i7 = 0;
        while (true) {
            gc4[] gc4VarArr = this.d;
            if (i7 >= gc4VarArr.length) {
                break;
            }
            gc4 gc4Var = new gc4(context);
            gc4VarArr[i7] = gc4Var;
            gc4Var.setRoundRadius(ul.M(8.0f));
            gc4Var.getImageReceiver().l1 = (byte) 1;
            addView(gc4Var);
            i7++;
        }
        while (true) {
            TextView[] textViewArr = this.e;
            if (i2 >= textViewArr.length) {
                this.L0.setTextSize(ul.M(12.0f));
                this.L0.setTypeface(ul.o());
                this.L0.setColor(-1);
                a();
                return;
            }
            TextView ec4Var = new ec4(context);
            z(ec4Var, 12, svb.G6);
            ec4Var.setTextColor(-1);
            ec4Var.setGravity(17);
            textViewArr[i2] = ec4Var;
            addView(ec4Var);
            i2++;
        }
    }

    public static String E(k97 k97Var) {
        TLRPC.Document F0 = k97Var.F0();
        if (k97.L4(k97Var.k) && F0 != null) {
            ArrayList<TLRPC.DocumentAttribute> arrayList = F0.attributes;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i);
                i++;
                TLRPC.DocumentAttribute documentAttribute2 = documentAttribute;
                if (documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo) {
                    return ul.h0((int) documentAttribute2.duration, false, false);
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
            spannableStringBuilder.setSpan(new jc4(textPaint.getFontMetricsInt(), i), 0, spannableStringBuilder.length(), 18);
            charSequence2 = spannableStringBuilder;
        }
        return charSequence2;
    }

    public static SpannableStringBuilder G(CharSequence charSequence, TextPaint textPaint, float f, int i) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("￼ ");
        ro2 ro2Var = new ro2(R.drawable.msg_translate, 0);
        ro2Var.c(Math.round(textPaint.getTextSize() * 1.15f));
        ro2Var.s = f;
        if (i != 0) {
            ro2Var.y = i;
        }
        spannableStringBuilder.setSpan(ro2Var, 0, 1, 33);
        spannableStringBuilder.append(charSequence);
        return spannableStringBuilder;
    }

    public static float c(k97 k97Var) {
        int i;
        int i2;
        TLRPC.Document F0 = k97Var.F0();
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
            TLRPC.Photo s = s(k97Var);
            ArrayList<TLRPC.PhotoSize> arrayList2 = s != null ? s.sizes : F0 != null ? F0.thumbs : null;
            TLRPC.PhotoSize x = arrayList2 != null ? df4.x(arrayList2, ul.Z0(false), false, null, false) : null;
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
        return ul.M(fma.R0 + 44);
    }

    public static int n() {
        return fg6.a0 ? ul.M(14.0f) : l();
    }

    public static boolean o(k97 k97Var) {
        if (k97Var.I1 != null) {
            return true;
        }
        if (s(k97Var) != null) {
            return !r0.sizes.isEmpty();
        }
        TLRPC.Document F0 = k97Var.F0();
        return (F0 == null || F0.thumbs.isEmpty()) ? false : true;
    }

    public static TLRPC.Photo s(k97 k97Var) {
        TLRPC.WebPage webPage;
        TLRPC.Message message = k97Var.k;
        if (message != null && message.rich_message != null) {
            return k97.D1(message);
        }
        TLRPC.MessageMedia o1 = k97.o1(message);
        TLRPC.Photo photo = o1 != null ? o1.photo : null;
        return (photo != null || o1 == null || (webPage = o1.webpage) == null) ? photo : webPage.photo;
    }

    public static int t() {
        return Math.max(11, fma.R0 - 1);
    }

    public static float u(float f, float f2, float f3) {
        return Math.max(0.0f, Math.min(1.0f, (f - f2) / (f3 - f2)));
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean y(gf0 gf0Var, k97 k97Var, int i, boolean z, String str, boolean z2) {
        BitmapDrawable bitmapDrawable;
        sr5 sr5Var;
        sr5 sr5Var2;
        boolean z3;
        String str2;
        String o;
        String str3;
        BitmapDrawable bitmapDrawable2 = k97Var.I1;
        TLRPC.Photo s = s(k97Var);
        TLRPC.Document F0 = k97Var.F0();
        sr5 sr5Var3 = null;
        if (s != null) {
            TLRPC.PhotoSize x = df4.x(s.sizes, i, z, null, true);
            sr5 i2 = x != null ? sr5.i(x, s) : null;
            if (bitmapDrawable2 == null) {
                bitmapDrawable2 = rr5.i(s.sizes);
            }
            TLRPC.PhotoSize x2 = (z2 || i > ul.M(72.0f)) ? df4.x(s.sizes, ul.M(72.0f), true, null, true) : df4.x(s.sizes, 40, false, null, false);
            if (x2 != null && x2 != x) {
                sr5Var3 = sr5.i(x2, s);
            }
            z3 = i > ul.M(72.0f) && x2 != null && x2.w >= 90;
            bitmapDrawable = bitmapDrawable2;
            sr5Var = i2;
        } else {
            if (F0 == null) {
                bitmapDrawable = bitmapDrawable2;
                sr5Var = null;
                sr5Var2 = null;
                z3 = false;
                if (sr5Var != null && bitmapDrawable == null && sr5Var2 == null) {
                    return false;
                }
                if (!z2) {
                    o = "72_72";
                    str2 = str;
                } else {
                    if (z3) {
                        str2 = str;
                        str3 = str2;
                        gf0Var.a.Z(sr5Var, str2, sr5Var2, str3, bitmapDrawable, 0L, null, k97Var, 1);
                        gf0Var.f();
                        return true;
                    }
                    str2 = str;
                    o = xg4.o(str2, "_b");
                }
                str3 = o;
                gf0Var.a.Z(sr5Var, str2, sr5Var2, str3, bitmapDrawable, 0L, null, k97Var, 1);
                gf0Var.f();
                return true;
            }
            TLRPC.PhotoSize x3 = df4.x(F0.thumbs, i, z, null, true);
            sr5 c = x3 != null ? sr5.c(x3, F0) : null;
            if (bitmapDrawable2 == null) {
                bitmapDrawable2 = rr5.i(F0.thumbs);
            }
            TLRPC.PhotoSize x4 = (z2 || i > ul.M(72.0f)) ? df4.x(F0.thumbs, ul.M(72.0f), true, null, true) : df4.x(F0.thumbs, 40, false, null, false);
            if (x4 != null && x4 != x3) {
                sr5Var3 = sr5.c(x4, F0);
            }
            z3 = i > ul.M(72.0f) && x4 != null && x4.w >= 90;
            bitmapDrawable = bitmapDrawable2;
            sr5Var = c;
        }
        sr5Var2 = sr5Var3;
        if (sr5Var != null) {
        }
        if (!z2) {
        }
        str3 = o;
        gf0Var.a.Z(sr5Var, str2, sr5Var2, str3, bitmapDrawable, 0L, null, k97Var, 1);
        gf0Var.f();
        return true;
    }

    public final float A(float f, float f2) {
        float f3 = this.l0;
        return f3 >= 1.0f ? f2 : ul.T1(f, f2, f3);
    }

    public final void B() {
        k97 k97Var;
        ic4 ic4Var = this.P;
        if (ic4Var == null || (k97Var = this.Q) == null) {
            return;
        }
        mr7 mr7Var = (mr7) ic4Var;
        rr7 rr7Var = mr7Var.F3;
        or7 or7Var = (or7) rr7Var.W.get(rr7.z1(mr7Var.o3, k97Var));
        if (or7Var == null) {
            or7Var = rr7Var.V;
        }
        float f = or7Var.a;
        mr7 mr7Var2 = (mr7) this.P;
        or7 or7Var2 = (or7) mr7Var2.F3.X.get(rr7.z1(mr7Var2.o3, this.Q));
        float f2 = or7Var2 != null ? or7Var2.a : 0.0f;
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
                if (k97.L4(((k97) arrayList.get(i)).k)) {
                    ImageReceiver imageReceiver = ((gf0) arrayList2.get(i)).getImageReceiver();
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
        zb4 zb4Var = this.N0;
        ul.r(zb4Var);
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
                if (k97.L4(((k97) arrayList.get(i2)).k)) {
                    ym m = ((gf0) arrayList2.get(i2)).getImageReceiver().m();
                    if (m != null && (i = m.d[4]) > 0) {
                        ((ec4) this.N.get(i2)).d(ul.h0(Math.max(0, (i - m.o()) / 1000), false, false));
                    }
                    z = true;
                }
                i2++;
            }
            if (z) {
                ul.f3(zb4Var, 250L);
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
            lc4 lc4Var = this.y;
            lc4 lc4Var2 = this.x;
            if (z4) {
                this.n0 = this.r0;
                this.o0 = this.s0;
                this.p0 = this.t0;
                this.q0 = this.u0;
                this.y0 = A(this.y0, this.x0);
                w();
                hc4[] hc4VarArr = this.B0;
                if (z3) {
                    hc4VarArr[0] = hc4.a(this.s);
                    hc4 a = hc4.a(this.I);
                    hc4VarArr[1] = a;
                    if (a != null) {
                        a.c = true;
                    }
                }
                hc4VarArr[2] = hc4.a(lc4Var2);
                hc4VarArr[3] = hc4.a(lc4Var);
            }
            boolean z5 = lc4Var.getVisibility() == 0;
            boolean z6 = lc4Var2.getVisibility() == 0;
            if (z3) {
                f();
            }
            g();
            this.w0 = z4 && !z5 && lc4Var.getVisibility() == 0;
            this.z0 = z4 && !z6 && lc4Var2.getVisibility() == 0;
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
            ofFloat.addUpdateListener(new lt1(this, (byte) 29));
            this.m0.addListener(new ji2(this, (byte) 22));
            boolean z7 = this.w0 || this.z0;
            this.m0.setDuration(z7 ? 380L : 320L);
            this.m0.setInterpolator(z7 ? n63.f : n63.h);
            this.m0.start();
            requestLayout();
        }
    }

    public final void a() {
        int i = this.F0;
        int i2 = fma.R0;
        if (i == i2) {
            return;
        }
        this.F0 = i2;
        float f = (((i2 * 2.0f) + 13.0f) / 3.0f) * 0.8666667f;
        this.h.setTextSize(1, f10.z(i2, 2.0f, 13.0f, 3.0f));
        this.n.setTextSize(1, f);
        TextView textView = this.r;
        textView.setTextSize(1, f);
        float f2 = f / 13.0f;
        Drawable drawable = this.H;
        drawable.setBounds(0, 0, Math.round(drawable.getIntrinsicWidth() * f2), Math.round(drawable.getIntrinsicHeight() * f2));
        textView.setCompoundDrawables(drawable, null, null, null);
        this.s.setTextSize(1, t());
        this.J.setTextSize(1, fma.R0);
        this.w.setTextSize(1, t());
        this.x.setTextSize(1, f);
        this.y.setTextSize(1, fma.R0 - 1);
    }

    public final void b(boolean z) {
        int M = ul.M(8.0f);
        gc4[] gc4VarArr = this.d;
        if (!z) {
            gc4VarArr[0].getImageReceiver().r0(M, 0, 0, M);
            gc4VarArr[1].getImageReceiver().r0(0, M, 0, 0);
            gc4VarArr[2].getImageReceiver().r0(0, 0, M, 0);
        } else {
            for (gc4 gc4Var : gc4VarArr) {
                gc4Var.setRoundRadius(M);
            }
        }
    }

    @Override // ry5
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
        boolean z = fg6.a0;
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
        int i = svb.Di;
        nvb nvbVar = this.b;
        int w0 = svb.w0(i, nvbVar);
        Paint paint = this.K0;
        paint.setColor(w0);
        float f6 = height;
        canvas.drawRect(f2, 0.0f, f, f6, paint);
        if (this.M0 == null) {
            Drawable mutate = getContext().getDrawable(R.drawable.news_compact).mutate();
            this.M0 = mutate;
            mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        String M0 = fg6.M0(2131747987, null);
        float min = Math.min(1.0f, f4 / ul.M(88.0f));
        if (z) {
            f3 = 2.0f;
            M = width - (ul.M(88.0f) / 2.0f);
        } else {
            f3 = 2.0f;
            M = ul.M(88.0f) / 2.0f;
        }
        float f7 = f6 / f3;
        canvas.save();
        canvas.clipRect(f2, 0.0f, f, f6);
        float T1 = ul.T1(0.6f, 1.0f, min) * (min >= 1.0f ? 1.1f : 1.0f);
        int M2 = ul.M(24.0f);
        canvas.save();
        canvas.scale(T1, T1, M, f7 - ul.M(8.0f));
        float f8 = M2 / f3;
        this.M0.setBounds((int) (M - f8), (int) ((f7 - ul.M(8.0f)) - f8), (int) (M + f8), (int) ((f7 - ul.M(8.0f)) + f8));
        int i2 = (int) (min * 255.0f);
        this.M0.setAlpha(i2);
        this.M0.draw(canvas);
        canvas.restore();
        TextPaint textPaint = this.L0;
        textPaint.setAlpha(i2);
        canvas.drawText(M0, M - (textPaint.measureText(M0) / f3), f7 + ul.M(18.0f), textPaint);
        canvas.restore();
        canvas.save();
        if (z) {
            f4 = -f4;
        }
        canvas.translate(f4, 0.0f);
        paint.setColor(svb.w0(svb.d6, nvbVar));
        canvas.drawRect(0.0f, 0.0f, width, f6, paint);
        super.dispatchDraw(canvas);
        k(canvas);
        j(canvas);
        canvas.restore();
    }

    @Override // ry5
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
        nvb nvbVar;
        float f;
        ArrayList<TLRPC.MessageEntity> arrayList2;
        CharSequence charSequence3;
        ?? r6;
        boolean isEmpty;
        tc4 tc4Var;
        CharSequence m;
        CharSequence F;
        CharSequence x1;
        ArrayList<TLRPC.MessageEntity> arrayList3;
        Object[] objArr;
        int i10;
        boolean o;
        k97 k97Var = this.Q;
        TLRPC.Message message = k97Var.k;
        long B0 = k97.B0(message);
        ArrayList arrayList4 = k97Var.a2;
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
        if (!z3 || message.media == null || k97Var.G3()) {
            i = -1;
        } else {
            ArrayList arrayList6 = this.S;
            TLRPC.MessageMedia messageMedia = k97Var.k.media;
            i = ((messageMedia instanceof TLRPC.TL_messageMediaPoll) || (messageMedia instanceof TLRPC.TL_messageMediaToDo) || (messageMedia instanceof TLRPC.TL_messageMediaGame) || (messageMedia instanceof TLRPC.TL_messageMediaInvoice)) ? svb.o9 : (k97Var.D != 14 || (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) || (arrayList6 != null && arrayList6.size() > 1)) ? svb.p9 : svb.o9;
        }
        if (TextUtils.isEmpty(str)) {
            ArrayList arrayList7 = this.S;
            if (arrayList7 == null || arrayList7.size() <= 1) {
                charSequence = k97Var.D == 14 ? f10.j("🎧 \u2068", k97Var.x1(true), " - ", k97Var.z1(true), "\u2069") : k97Var.v;
            } else {
                int size = arrayList7.size();
                boolean z4 = false;
                int i11 = 0;
                while (i11 < size) {
                    Object obj = arrayList7.get(i11);
                    i11++;
                    k97 k97Var2 = (k97) obj;
                    z4 |= k97.L4(k97Var2.k) || k97Var2.h4();
                }
                charSequence = fg6.G(arrayList7.size(), z4 ? "Media" : "Photos", new Object[0]);
            }
        } else {
            charSequence = str;
        }
        if (charSequence == null) {
            charSequence = "";
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(charSequence);
        boolean isEmpty2 = TextUtils.isEmpty(str);
        tm tmVar = this.s;
        if (!isEmpty2 && arrayList5 != null && !arrayList5.isEmpty() && spannableStringBuilder2.length() == str.length()) {
            k97.C5(spannableStringBuilder2, arrayList5, tmVar.getPaint().getFontMetricsInt(), false);
        }
        if (!z3 && k97Var.z != null) {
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
                    if (o((k97) obj2)) {
                        o = true;
                        break;
                    }
                }
            } else {
                o = o(k97Var);
            }
            if (!o) {
                i2 = 0;
                spannableStringBuilder2.insert(0, (CharSequence) (k97.L4(k97Var.k) ? "📹 " : k97.R4(k97Var.k) ? "🎤 " : k97Var.J3() ? "🎧 " : k97.S3(k97Var.k) ? "🖼 " : "📎 "));
                vx3[] vx3VarArr = (vx3[]) spannableStringBuilder2.getSpans(i2, spannableStringBuilder2.length(), vx3.class);
                length = vx3VarArr.length;
                for (i3 = i2; i3 < length; i3++) {
                    spannableStringBuilder2.removeSpan(vx3VarArr[i3]);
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
                    k97.b(spannableStringBuilder, arrayList5, false, true, false, false, 0);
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
                    if ((obj3 instanceof ClickableSpan) || (obj3 instanceof bgc) || (obj3 instanceof TypefaceSpan) || (obj3 instanceof em2) || (obj3 instanceof am2) || (obj3 instanceof s89) || (obj3 instanceof ParagraphStyle)) {
                        arrayList3 = arrayList5;
                        objArr = spans;
                        i10 = length2;
                        spannableStringBuilder.removeSpan(obj3);
                    } else if ((obj3 instanceof vfc) || ((obj3 instanceof StyleSpan) && ((StyleSpan) obj3).getStyle() == 1)) {
                        arrayList3 = arrayList5;
                        objArr = spans;
                        i10 = length2;
                        spannableStringBuilder.removeSpan(obj3);
                    } else {
                        if (obj3 instanceof kub) {
                            jub jubVar = ((kub) obj3).b;
                            arrayList3 = arrayList5;
                            if (jubVar.b() == ul.o()) {
                                int spanStart = spannableStringBuilder.getSpanStart(obj3);
                                int spanEnd = spannableStringBuilder.getSpanEnd(obj3);
                                objArr = spans;
                                int spanFlags = spannableStringBuilder.getSpanFlags(obj3);
                                i10 = length2;
                                jub jubVar2 = new jub(jubVar);
                                jubVar2.a &= -2;
                                spannableStringBuilder.removeSpan(obj3);
                                if (jubVar2.a != 0) {
                                    spannableStringBuilder.setSpan(new kub(jubVar2, 0), spanStart, spanEnd, spanFlags);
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
                nvb nvbVar2 = this.b;
                i8 = i5;
                if (i8 < 0) {
                    i9 = 0;
                    spannableStringBuilder.setSpan(new lr4(i8, nvbVar2), 0, spannableStringBuilder.length(), 33);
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
                    charSequence2 = ul.x1(spannableStringBuilder, arrayList4, nvbVar2);
                }
                charSequence2 = spannableStringBuilder;
                tmVar.setText(F(t() != 15 ? Math.max(ul.M(1.0f), (int) (ul.M(19.0f) - tmVar.getPaint().getFontSpacing())) : ul.M(1.0f), tmVar.getPaint(), yx3.m(charSequence2, tmVar.getPaint().getFontMetricsInt(), false, null, 0)));
                this.f0 = 1.0f;
                if (TextUtils.isEmpty(str)) {
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(str);
                    r6 = 0;
                    nvbVar = nvbVar2;
                    arrayList2 = arrayList9;
                    k97.b(spannableStringBuilder3, arrayList2, false, true, false, false, 0);
                    charSequence3 = spannableStringBuilder3;
                    f = 1.0f;
                } else {
                    nvbVar = nvbVar2;
                    f = 1.0f;
                    Object obj4 = null;
                    arrayList2 = arrayList9;
                    if (!z || this.O.isEmpty()) {
                        charSequence3 = k97Var.v;
                        r6 = obj4;
                        if (i8 >= 0) {
                            r6 = obj4;
                            if (!TextUtils.isEmpty(charSequence3)) {
                                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(charSequence3);
                                spannableStringBuilder4.setSpan(new lr4(i8, nvbVar), 0, spannableStringBuilder4.length(), 33);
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
                if (!isEmpty && arrayList4 != null && !arrayList4.isEmpty() && (x1 = ul.x1(charSequence3, arrayList4, nvbVar)) != null) {
                    charSequence3 = x1;
                }
                boolean z5 = this.U;
                tc4Var = this.J;
                m = !z5 ? yx3.m(charSequence3, tc4Var.getPaint().getFontMetricsInt(), false, r6, 0) : r6;
                if (this.U && !TextUtils.isEmpty(str) && arrayList2 != null && !arrayList2.isEmpty() && m.length() == str.length()) {
                    m = k97.C5(m, arrayList2, tc4Var.getPaint().getFontMetricsInt(), false);
                }
                tc4Var.setAccentColor(this.c0);
                F = !this.U ? F(ul.M(f), tc4Var.getPaint(), new SpannableStringBuilder(m)) : r6;
                boolean z6 = (!message.noforwards || qh7.s1(this.a).E2(B0)) ? z2 : false;
                tc4Var.T = false;
                tc4Var.U = false;
                tc4Var.b0 = 0;
                if (F != null) {
                    tc4Var.a0 = r6;
                    tc4Var.setText((CharSequence) r6);
                } else {
                    SpannableStringBuilder spannableStringBuilder5 = F instanceof SpannableStringBuilder ? (SpannableStringBuilder) F : new SpannableStringBuilder(F);
                    for (em2 em2Var : (em2[]) spannableStringBuilder5.getSpans(0, spannableStringBuilder5.length(), em2.class)) {
                        int spanStart2 = spannableStringBuilder5.getSpanStart(em2Var);
                        int spanEnd2 = spannableStringBuilder5.getSpanEnd(em2Var);
                        if (spanStart2 >= 0 && spanEnd2 > spanStart2) {
                            spannableStringBuilder5.setSpan(new pc4(em2Var, spanStart2 == 0 ? z2 : false, (spanEnd2 >= spannableStringBuilder5.length() || spanEnd2 + 1 >= spannableStringBuilder5.length()) ? z2 : false, z6, tc4Var.getPaint()), spanStart2, spanEnd2, 33);
                        }
                    }
                    for (t89 t89Var : (t89[]) spannableStringBuilder5.getSpans(0, spannableStringBuilder5.length(), t89.class)) {
                        int spanStart3 = spannableStringBuilder5.getSpanStart(t89Var);
                        int spanEnd3 = spannableStringBuilder5.getSpanEnd(t89Var);
                        if (spanStart3 >= 0 && spanEnd3 > spanStart3) {
                            t89Var.b = false;
                            spannableStringBuilder5.setSpan(new sc4(ul.M(fma.R0 - 2)), spanStart3, spanEnd3, 33);
                        }
                    }
                    tc4Var.a0 = spannableStringBuilder5;
                    tc4Var.e(spannableStringBuilder5);
                    tc4Var.requestLayout();
                }
                tc4Var.setAlpha(f);
            }
        }
        i2 = 0;
        vx3[] vx3VarArr2 = (vx3[]) spannableStringBuilder2.getSpans(i2, spannableStringBuilder2.length(), vx3.class);
        length = vx3VarArr2.length;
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
        nvb nvbVar22 = this.b;
        i8 = i5;
        if (i8 < 0) {
        }
        if (arrayList4 != null) {
        }
        z2 = true;
        charSequence2 = spannableStringBuilder;
        tmVar.setText(F(t() != 15 ? Math.max(ul.M(1.0f), (int) (ul.M(19.0f) - tmVar.getPaint().getFontSpacing())) : ul.M(1.0f), tmVar.getPaint(), yx3.m(charSequence2, tmVar.getPaint().getFontMetricsInt(), false, null, 0)));
        this.f0 = 1.0f;
        if (TextUtils.isEmpty(str)) {
        }
        isEmpty = TextUtils.isEmpty(charSequence3);
        this.U = !isEmpty;
        if (!isEmpty) {
            charSequence3 = x1;
        }
        boolean z52 = this.U;
        tc4Var = this.J;
        if (!z52) {
        }
        if (this.U) {
            m = k97.C5(m, arrayList2, tc4Var.getPaint().getFontMetricsInt(), false);
        }
        tc4Var.setAccentColor(this.c0);
        if (!this.U) {
        }
        if (message.noforwards) {
        }
        tc4Var.T = false;
        tc4Var.U = false;
        tc4Var.b0 = 0;
        if (F != null) {
        }
        tc4Var.setAlpha(f);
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
        lc4 lc4Var;
        SpannableStringBuilder G;
        String F0;
        int i2 = this.E;
        String str = this.F;
        String A0 = (str == null || "?".equals(str) || (F0 = jbc.F0(str, null, null, true)) == null) ? null : jbc.A0(F0);
        String M0 = i2 == 1 ? fg6.M0(2131747930, null) : i2 == 2 ? A0 != null ? A0 : "" : null;
        boolean z2 = i2 == 1;
        lc4 lc4Var2 = this.x;
        if (lc4Var2.O != z2) {
            lc4Var2.O = z2;
            lc4Var2.invalidate();
        }
        lc4Var2.setText(M0 == null ? null : G(M0, lc4Var2.getPaint(), ul.M(1.0f), 0));
        this.x0 = i2 != 2 ? 0.0f : 1.0f;
        lc4Var2.setVisibility(M0 == null ? 8 : 0);
        if (i2 == 1) {
            charSequence = fg6.M0(2131747931, null);
        } else {
            if (i2 == 2 || i2 == 3) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (i2 == 2) {
                    String str2 = this.F;
                    if (A0 == null) {
                        a0 = fg6.M0(2131747934, null);
                    } else {
                        boolean[] zArr = new boolean[1];
                        String F02 = jbc.F0(str2, null, zArr, true);
                        a0 = (!zArr[0] || F02 == null) ? fg6.a0(null, null, 2131747932, A0) : fg6.a0(null, null, 2131747933, F02);
                    }
                    spannableStringBuilder.append((CharSequence) a0);
                    spannableStringBuilder.append((CharSequence) " ");
                }
                String M02 = fg6.M0(i2 == 2 ? 2131745007 : 2131747949, null);
                int length = spannableStringBuilder.length();
                spannableStringBuilder.append((CharSequence) M02);
                int w0 = i2 == 3 ? svb.w0(svb.J6, this.b) : 0;
                spannableStringBuilder.setSpan(new e41(this, (byte) 5), length, spannableStringBuilder.length(), 33);
                i = w0;
                charSequence = spannableStringBuilder;
                z = i2 == 1;
                lc4Var = this.y;
                if (lc4Var.O != z) {
                    lc4Var.O = z;
                    lc4Var.invalidate();
                }
                G = charSequence != null ? G(charSequence, lc4Var.getPaint(), 0.0f, i) : null;
                if (i != 0 && er8.A(G)) {
                    for (ClickableSpan clickableSpan : (ClickableSpan[]) G.getSpans(0, G.length(), ClickableSpan.class)) {
                        G.setSpan(clickableSpan, 0, G.getSpanEnd(clickableSpan), 33);
                    }
                }
                if (!TextUtils.equals(lc4Var.getText(), G != null ? G : "")) {
                    lc4Var.b.e(false);
                }
                lc4Var.setText(G);
                lc4Var.setVisibility(charSequence == null ? 8 : 0);
            }
            charSequence = null;
        }
        i = 0;
        if (i2 == 1) {
        }
        lc4Var = this.y;
        if (lc4Var.O != z) {
        }
        if (charSequence != null) {
        }
        if (i != 0) {
            while (r5 < r2) {
            }
        }
        if (!TextUtils.equals(lc4Var.getText(), G != null ? G : "")) {
        }
        lc4Var.setText(G);
        lc4Var.setVisibility(charSequence == null ? 8 : 0);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateDefaultLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    public ArrayList<k97> getMedia() {
        return this.O;
    }

    public k97 getMessage() {
        return this.Q;
    }

    public int getMorphHeight() {
        return Math.round(ul.W1(this.d0, this.g0, this.h0));
    }

    public float getProgress() {
        return this.d0;
    }

    public float getShowMoreBottom() {
        TextView textView = this.w;
        return (textView.getScaleY() * textView.getMeasuredHeight()) + textView.getY();
    }

    public final boolean h(k97 k97Var) {
        if (!k97.L4(k97Var.k) || k97Var.h4()) {
            return false;
        }
        boolean z = fma.a;
        if (!wc6.e(1024) || k97Var.y3() || k97Var.u2()) {
            return false;
        }
        if (k97Var.z0 || k97Var.y0) {
            return true;
        }
        return k97Var.B() && ss3.q(this.a).d(k97Var);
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
        float W1 = ul.W1(this.d0, ul.M(14.0f), l());
        if (fg6.a0) {
            canvas.drawLine(0.0f, getHeight() - 1, getWidth() - W1, getHeight() - 1, svb.j0);
        } else {
            canvas.drawLine(W1, getHeight() - 1, getWidth(), getHeight() - 1, svb.j0);
        }
    }

    public final void k(Canvas canvas) {
        if (this.l0 < 1.0f) {
            for (hc4 hc4Var : this.B0) {
                if (hc4Var != null) {
                    Paint paint = hc4Var.d;
                    Bitmap bitmap = hc4Var.b;
                    View view = hc4Var.a;
                    if (hc4Var.e > 0.0f && !bitmap.isRecycled()) {
                        canvas.save();
                        canvas.translate(view.getLeft(), view.getTop());
                        canvas.concat(view.getMatrix());
                        paint.setAlpha((int) (Math.min(1.0f, hc4Var.e) * 255.0f));
                        if (hc4Var.c) {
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
        ul.r(this.N0);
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
        lc4 lc4Var;
        float f3;
        float A;
        hc4 hc4Var;
        hc4 hc4Var2;
        int i5;
        hc4 hc4Var3;
        hc4 hc4Var4;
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
        boolean z6 = fg6.a0;
        int round = Math.round(((((fma.R0 * 2.0f) + 13.0f) / 3.0f) * 16.0f) / 15.0f);
        int i11 = fma.R0 + 20;
        float f7 = round;
        int M3 = ul.M(f7);
        View view = this.n;
        int measuredHeight = view.getMeasuredHeight();
        TextView textView = this.h;
        float max = (Math.max(M3, Math.max(measuredHeight, Math.round(textView.getMeasuredHeight() * 0.8666667f))) / 2.0f) + ul.M(10.0f);
        float M4 = ul.M(12.0f);
        int M5 = ul.M(20.0f);
        int measuredHeight2 = textView.getMeasuredHeight();
        int measuredHeight3 = view.getMeasuredHeight();
        View view2 = this.r;
        float T1 = ul.T1(max, (Math.max(M5, Math.max(measuredHeight2, Math.max(measuredHeight3, view2.getMeasuredHeight()))) / 2.0f) + M4, f6);
        float f8 = i11;
        int M6 = ul.M(f8) / 2;
        gf0 gf0Var = this.c;
        gf0Var.setRoundRadius(M6);
        r(gf0Var, ul.M(14.0f), ul.T1(max - (ul.M(f7) / 2.0f), ul.M(12.0f), f6), ul.T1(f7, f8, f6) / f8);
        float T12 = ul.T1(0.8666667f, 1.0f, this.d0);
        float measuredWidth2 = textView.getMeasuredWidth() * T12;
        int M7 = ul.M(round + 20);
        int l = l();
        textView.setTextColor(qo2.f(f6, svb.w0(svb.G6, this.b), this.c0));
        float W1 = ul.W1(f6, M7, l);
        r(textView, W1, T1 - ((textView.getMeasuredHeight() * T12) / 2.0f), T12);
        float m = m(2);
        if (this.z0) {
            float f9 = this.l0;
            if (f9 < 1.0f) {
                f2 = ul.T1(0.6f, 1.0f, f9);
                f = u(this.l0, 0.0f, 0.6f);
                lc4Var = this.x;
                int measuredHeight4 = lc4Var.getMeasuredHeight();
                int measuredWidth3 = lc4Var.getMeasuredWidth();
                r(lc4Var, W1 + measuredWidth2 + ul.M(6.0f), T1 - ((measuredHeight4 * f2) / 2.0f), f2);
                if (this.l0 >= 1.0f) {
                    f3 = T1;
                    int ceil = (int) Math.ceil(Math.max(0.0f, this.u0 - ul.M(6.0f)) / f2);
                    boolean z7 = fg6.a0;
                    Rect rect = this.A0;
                    if (z7) {
                        rect.set(measuredWidth3 - ceil, 0, measuredWidth3, measuredHeight4);
                    } else {
                        rect.set(0, 0, ceil, measuredHeight4);
                    }
                    lc4Var.setClipBounds(rect);
                } else {
                    f3 = T1;
                    if (lc4Var.getClipBounds() != null) {
                        lc4Var.setClipBounds(null);
                    }
                }
                float u = 1.0f - u(f6, 0.0f, 0.5f);
                lc4Var.setAlpha(f * u);
                A = A(this.y0, this.x0);
                if (lc4Var.T != A) {
                    lc4Var.T = A;
                    lc4Var.e();
                }
                hc4[] hc4VarArr = this.B0;
                hc4Var = hc4VarArr[2];
                if (hc4Var != null) {
                    hc4Var.e = (1.0f - this.l0) * u;
                }
                float T13 = ul.T1(M7 + measuredWidth2 + ul.M(6.0f) + this.u0, (measuredWidth - ul.M(14.0f)) - view.getMeasuredWidth(), f6);
                float measuredHeight5 = f3 - (view.getMeasuredHeight() / 2.0f);
                r(view, T13, measuredHeight5, 1.0f);
                float T14 = ul.T1(0.7f, 1.0f, f6);
                r(view2, (T13 - ul.M(10.0f)) - view2.getMeasuredWidth(), ((view.getMeasuredHeight() - view2.getMeasuredHeight()) / 2.0f) + measuredHeight5, 1.0f);
                view2.setPivotX(!fg6.a0 ? 0.0f : view2.getMeasuredWidth());
                view2.setPivotY(view2.getMeasuredHeight() / 2.0f);
                view2.setScaleX(T14);
                view2.setScaleY(T14);
                view2.setAlpha(f6);
                float W12 = ul.W1(f6, ul.M(14.0f), l);
                float W13 = ul.W1(f6, this.i0, this.j0);
                float u2 = u(f6, 0.0f, 0.6f);
                float u3 = u(f6, 0.3f, 1.0f);
                float T15 = ul.T1(1.0f, fma.R0 / t(), f6);
                View view3 = this.s;
                r(view3, W12, W13, T15);
                view3.setVisibility(u2 >= 1.0f ? 0 : 4);
                float f10 = 1.0f - u2;
                view3.setAlpha(m(0) * this.f0 * f10);
                hc4Var2 = hc4VarArr[0];
                if (hc4Var2 != null) {
                    hc4Var2.e = (1.0f - this.l0) * this.f0 * f10;
                }
                float T16 = ul.T1(t() / fma.R0, 1.0f, f6);
                float W14 = ul.W1(f6, this.i0, this.k0);
                i5 = 3;
                float m2 = m(3);
                if (this.w0) {
                    float f11 = this.l0;
                    if (f11 < 1.0f) {
                        W14 = ez6.B(this.v0, this.t0, T16, W14);
                        m2 = u(f11, 0.2f, 1.0f);
                    }
                }
                View view4 = this.y;
                r(view4, W12, W14, T16);
                view4.setAlpha(m2 * u3);
                hc4Var3 = hc4VarArr[3];
                if (hc4Var3 != null) {
                    hc4Var3.e = (1.0f - this.l0) * u3;
                }
                View view5 = this.I;
                r(view5, W12, W13, T16);
                tc4 tc4Var = this.J;
                tc4Var.layout(0, 0, tc4Var.getMeasuredWidth(), tc4Var.getMeasuredHeight());
                view5.setAlpha(m(1) * u3);
                hc4Var4 = hc4VarArr[1];
                if (hc4Var4 != null) {
                    hc4Var4.e = (1.0f - this.l0) * u3;
                }
                view5.setVisibility((this.U || u3 <= 0.0f) ? 4 : 0);
                boolean z8 = this.D0 >= this.C0;
                f4 = 4.0f;
                float M8 = ((ul.M(4.0f) + view5.getMeasuredHeight()) * T16) + W13;
                View view6 = this.w;
                r(view6, W12, M8, 1.0f);
                float f12 = !z8 ? (1.0f - this.e0) * u3 : 0.0f;
                view6.setAlpha(f12);
                view6.setVisibility(f12 <= 0.0f ? 0 : 4);
                int measuredHeight6 = view5.getMeasuredHeight() + (!z8 ? Math.round((1.0f - this.e0) * (ul.M(4.0f) + Math.max(ul.M(20.0f), view6.getMeasuredHeight()))) : 0);
                z2 = this.U;
                int i12 = this.j0;
                f5 = 8.0f;
                if (z2) {
                    M = ul.M(4.0f);
                } else {
                    i12 += measuredHeight6;
                    M = ul.M(8.0f);
                }
                int i13 = M + i12;
                cc4 cc4Var = this.K;
                cc4Var.layout(0, i13, measuredWidth, cc4Var.getMeasuredHeight() + i13);
                z3 = f6 <= 0.0f && !this.O.isEmpty();
                cc4Var.setVisibility(z3 ? 0 : 4);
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
                    ec4 ec4Var = (ec4) arrayList2.get(i6);
                    float f13 = f5;
                    boolean z9 = i6 < this.a0 && p(i6);
                    float f14 = f4;
                    if (i6 < this.a0 && i6 < textViewArr.length) {
                        boolean[] zArr = this.f;
                        if (z9 != zArr[i6]) {
                            zArr[i6] = z9;
                            if (z9) {
                                z5 = false;
                                if (ec4Var.b) {
                                    ec4Var.c(false, false);
                                    ec4Var.c(true, true);
                                }
                            } else {
                                ((ec4) textViewArr[i6]).a(ec4Var);
                                z5 = false;
                                ((ec4) textViewArr[i6]).c(false, true);
                                ec4Var.c(false, false);
                            }
                            if (!this.O0 && i6 >= this.a0) {
                                ec4Var.c(z5, true);
                            }
                            ((gf0) arrayList.get(i6)).setAlpha(i6 >= this.a0 ? p(i6) ? 1.0f : 0.0f : f6);
                            ((TextView) arrayList2.get(i6)).setAlpha(i6 >= this.a0 ? p(i6) ? 1.0f : 0.0f : f6);
                            i6++;
                            f5 = f13;
                            f4 = f14;
                        }
                    }
                    z5 = false;
                    if (!this.O0) {
                        ec4Var.c(z5, true);
                    }
                    ((gf0) arrayList.get(i6)).setAlpha(i6 >= this.a0 ? p(i6) ? 1.0f : 0.0f : f6);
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
                gc4[] gc4VarArr = this.d;
                if (f6 > 0.0f) {
                    for (int i14 = 0; i14 < this.a0; i14++) {
                        gc4VarArr[i14].setRoundRadius(Math.round(ul.W1(f6, ul.M(f15), ul.M(10.0f))));
                    }
                }
                if (z6) {
                    i7 = 2;
                    M2 = (measuredWidth - ul.M(11.0f)) - (this.a0 == 2 ? ul.M(100.0f) : ul.M(72.0f));
                } else {
                    M2 = ul.M(11.0f);
                    i7 = 2;
                }
                int M9 = ul.M(10.0f);
                int M10 = ul.M(72.0f);
                int E = er8.E(2.0f, ul.M(72.0f), i7);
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
                        y = to9.y(52.0f, i8, M2);
                    }
                    if (f6 > 0.0f && i8 < this.G0.length) {
                        y = ul.T1(y, (n() + this.G0[i8]) - cc4Var.getScrollX(), f6);
                        f17 = ul.T1(f17, i13, f6);
                    }
                    gc4 gc4Var = gc4VarArr[i8];
                    int round2 = Math.round(y);
                    int round3 = Math.round(f17);
                    int i15 = M2;
                    gc4Var.layout(round2, round3, gc4Var.getMeasuredWidth() + round2, gc4Var.getMeasuredHeight() + round3);
                    gc4Var.setAlpha(p(i8) ? 0.0f : 1.0f);
                    float u4 = u(f6, 0.2f, 1.0f);
                    if (gc4Var.I != u4) {
                        gc4Var.I = u4;
                        if (gc4Var.H) {
                            gc4Var.invalidate();
                        }
                    }
                    i8++;
                    M2 = i15;
                    i5 = 3;
                }
                float W15 = ul.W1(f6, ul.M(f16), ul.M(6.0f));
                i10 = 0;
                while (i10 < textViewArr.length) {
                    TextView textView2 = textViewArr[i10];
                    gc4 gc4Var2 = gc4VarArr[i10];
                    int round4 = Math.round(gc4Var2.getRight() - W15);
                    int round5 = Math.round(gc4Var2.getBottom() - W15);
                    textView2.layout(round4 - textView2.getMeasuredWidth(), round5 - ul.M(16.0f), round4, round5);
                    textView2.setAlpha((i10 >= this.a0 || p(i10)) ? 0.0f : this.a0 <= 2 ? 1.0f : u(f6, 0.4f, 1.0f));
                    i10++;
                }
            }
        }
        f = m;
        f2 = 1.0f;
        lc4Var = this.x;
        int measuredHeight42 = lc4Var.getMeasuredHeight();
        int measuredWidth32 = lc4Var.getMeasuredWidth();
        r(lc4Var, W1 + measuredWidth2 + ul.M(6.0f), T1 - ((measuredHeight42 * f2) / 2.0f), f2);
        if (this.l0 >= 1.0f) {
        }
        float u5 = 1.0f - u(f6, 0.0f, 0.5f);
        lc4Var.setAlpha(f * u5);
        A = A(this.y0, this.x0);
        if (lc4Var.T != A) {
        }
        hc4[] hc4VarArr2 = this.B0;
        hc4Var = hc4VarArr2[2];
        if (hc4Var != null) {
        }
        float T132 = ul.T1(M7 + measuredWidth2 + ul.M(6.0f) + this.u0, (measuredWidth - ul.M(14.0f)) - view.getMeasuredWidth(), f6);
        float measuredHeight52 = f3 - (view.getMeasuredHeight() / 2.0f);
        r(view, T132, measuredHeight52, 1.0f);
        float T142 = ul.T1(0.7f, 1.0f, f6);
        r(view2, (T132 - ul.M(10.0f)) - view2.getMeasuredWidth(), ((view.getMeasuredHeight() - view2.getMeasuredHeight()) / 2.0f) + measuredHeight52, 1.0f);
        view2.setPivotX(!fg6.a0 ? 0.0f : view2.getMeasuredWidth());
        view2.setPivotY(view2.getMeasuredHeight() / 2.0f);
        view2.setScaleX(T142);
        view2.setScaleY(T142);
        view2.setAlpha(f6);
        float W122 = ul.W1(f6, ul.M(14.0f), l);
        float W132 = ul.W1(f6, this.i0, this.j0);
        float u22 = u(f6, 0.0f, 0.6f);
        float u32 = u(f6, 0.3f, 1.0f);
        float T152 = ul.T1(1.0f, fma.R0 / t(), f6);
        View view32 = this.s;
        r(view32, W122, W132, T152);
        view32.setVisibility(u22 >= 1.0f ? 0 : 4);
        float f102 = 1.0f - u22;
        view32.setAlpha(m(0) * this.f0 * f102);
        hc4Var2 = hc4VarArr2[0];
        if (hc4Var2 != null) {
        }
        float T162 = ul.T1(t() / fma.R0, 1.0f, f6);
        float W142 = ul.W1(f6, this.i0, this.k0);
        i5 = 3;
        float m22 = m(3);
        if (this.w0) {
        }
        View view42 = this.y;
        r(view42, W122, W142, T162);
        view42.setAlpha(m22 * u32);
        hc4Var3 = hc4VarArr2[3];
        if (hc4Var3 != null) {
        }
        View view52 = this.I;
        r(view52, W122, W132, T162);
        tc4 tc4Var2 = this.J;
        tc4Var2.layout(0, 0, tc4Var2.getMeasuredWidth(), tc4Var2.getMeasuredHeight());
        view52.setAlpha(m(1) * u32);
        hc4Var4 = hc4VarArr2[1];
        if (hc4Var4 != null) {
        }
        view52.setVisibility((this.U || u32 <= 0.0f) ? 4 : 0);
        if (this.D0 >= this.C0) {
        }
        f4 = 4.0f;
        float M82 = ((ul.M(4.0f) + view52.getMeasuredHeight()) * T162) + W132;
        View view62 = this.w;
        r(view62, W122, M82, 1.0f);
        if (!z8) {
        }
        view62.setAlpha(f12);
        view62.setVisibility(f12 <= 0.0f ? 0 : 4);
        int measuredHeight62 = view52.getMeasuredHeight() + (!z8 ? Math.round((1.0f - this.e0) * (ul.M(4.0f) + Math.max(ul.M(20.0f), view62.getMeasuredHeight()))) : 0);
        z2 = this.U;
        int i122 = this.j0;
        f5 = 8.0f;
        if (z2) {
        }
        int i132 = M + i122;
        cc4 cc4Var2 = this.K;
        cc4Var2.layout(0, i132, measuredWidth, cc4Var2.getMeasuredHeight() + i132);
        if (f6 <= 0.0f) {
        }
        cc4Var2.setVisibility(z3 ? 0 : 4);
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
        gc4[] gc4VarArr2 = this.d;
        if (f6 > 0.0f) {
        }
        if (z6) {
        }
        int M92 = ul.M(10.0f);
        int M102 = ul.M(72.0f);
        int E2 = er8.E(2.0f, ul.M(72.0f), i7);
        i8 = 0;
        while (true) {
            i9 = this.a0;
            if (i8 < i9) {
            }
            i8++;
            M2 = i15;
            i5 = 3;
        }
        float W152 = ul.W1(f6, ul.M(f162), ul.M(6.0f));
        i10 = 0;
        while (i10 < textViewArr.length) {
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        int size = View.MeasureSpec.getSize(i);
        float f = this.d0;
        int M2 = size - (this.T ? (this.a0 == 2 ? ul.M(100.0f) : ul.M(72.0f)) + ul.M(40.0f) : ul.M(25.0f));
        int l = (size - l()) - ul.M(14.0f);
        TextView textView = this.n;
        int ceil = (int) Math.ceil(textView.getPaint().measureText(textView.getText().toString()));
        TextView textView2 = this.r;
        textView2.measure(0, 0);
        textView.measure(0, 0);
        int M3 = textView2.getVisibility() == 8 ? 0 : ul.M(10.0f) + textView2.getMeasuredWidth();
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(ul.M(140.0f), TLObject.FLAG_31);
        lc4 lc4Var = this.x;
        lc4Var.measure(makeMeasureSpec, 0);
        this.u0 = A(this.q0, lc4Var.getVisibility() == 8 ? 0.0f : ul.M(6.0f) + lc4Var.getMeasuredWidth());
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.max(0, (int) (ul.W1(f, ez6.x(Math.round(((((fma.R0 * 2.0f) + 13.0f) / 3.0f) * 16.0f) / 15.0f) + 12, M2, ceil) - Math.round(this.u0), ((l - ceil) - M3) - ul.M(8.0f)) / ul.T1(0.8666667f, 1.0f, this.d0))), TLObject.FLAG_31);
        TextView textView3 = this.h;
        textView3.measure(makeMeasureSpec2, 0);
        this.i0 = ul.M(5.0f) + ul.M(10.0f) + Math.max(ul.M(Math.round(((((fma.R0 * 2.0f) + 13.0f) / 3.0f) * 16.0f) / 15.0f)), Math.max(textView.getMeasuredHeight(), Math.round(textView3.getMeasuredHeight() * 0.8666667f)));
        this.j0 = ul.M(4.0f) + ul.M(12.0f) + Math.max(ul.M(20.0f), Math.max(textView3.getMeasuredHeight(), Math.max(textView.getMeasuredHeight(), textView2.getMeasuredHeight())));
        int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(l, TLObject.FLAG_31);
        lc4 lc4Var2 = this.y;
        lc4Var2.measure(makeMeasureSpec3, 0);
        float M4 = lc4Var2.getVisibility() == 8 ? 0.0f : ul.M(6.0f) + lc4Var2.getMeasuredHeight();
        this.v0 = M4;
        float A = A(this.p0, M4);
        this.t0 = A;
        int i3 = this.j0;
        this.k0 = i3;
        this.j0 = Math.round(A) + i3;
        int i4 = TLObject.FLAG_30;
        this.s.measure(View.MeasureSpec.makeMeasureSpec(M2, TLObject.FLAG_30), 0);
        this.r0 = A(this.n0, r12.getMeasuredHeight());
        int E = er8.E(2.0f, ul.M(72.0f), 2);
        this.g0 = Math.max(ul.M(11.0f) + Math.round(this.r0) + this.i0, this.T ? ul.M(94.0f) : 0);
        int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(l, TLObject.FLAG_30);
        tc4 tc4Var = this.J;
        tc4Var.measure(makeMeasureSpec4, 0);
        this.C0 = this.U ? tc4Var.getMeasuredHeight() : 0;
        Layout layout = tc4Var.getLayout();
        int lineBottom = (layout == null || layout.getLineCount() <= 10) ? this.C0 : layout.getLineBottom(9);
        this.D0 = lineBottom;
        boolean z = lineBottom < this.C0;
        float A2 = A(this.o0, Math.round(ul.W1(this.e0, lineBottom, r13)));
        this.s0 = A2;
        int round = Math.round(A2);
        this.I.measure(View.MeasureSpec.makeMeasureSpec(l, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(round, TLObject.FLAG_30));
        this.w.measure(0, 0);
        int round2 = z ? Math.round((1.0f - this.e0) * (ul.M(4.0f) + Math.max(ul.M(20.0f), r9.getMeasuredHeight()))) : 0;
        ArrayList arrayList = this.O;
        int size2 = arrayList.size();
        if (this.G0.length != size2) {
            this.G0 = new int[size2];
            this.H0 = new int[size2];
        }
        if (size2 == 0) {
            this.E0 = 0;
        } else if (size2 == 1) {
            float c = c((k97) arrayList.get(0));
            float f2 = l;
            float min = Math.min(f2 / c, Math.min(ul.M(420.0f), 1.25f * f2));
            this.H0[0] = (int) Math.min(f2, c * min);
            this.E0 = (int) Math.max(min, ul.M(120.0f));
        } else {
            float f3 = l;
            this.E0 = (int) Math.min(ul.M(220.0f), 0.75f * f3);
            int i5 = 0;
            int i6 = 0;
            while (i5 < size2) {
                float c2 = c((k97) arrayList.get(i5));
                this.G0[i5] = i6;
                int[] iArr = this.H0;
                float f4 = this.E0;
                iArr[i5] = (int) Math.min(f3, Math.max(f4 * 0.5f, Math.min(f4 * 1.6f, f4 * c2)));
                i6 = to9.w(4.0f, this.H0[i5], i6);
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
                M = ul.M(8.0f);
            } else {
                M = ul.M(4.0f);
            }
            i9 = M + i8 + this.E0;
        }
        this.h0 = ez6.e(12.0f, i9, ul.M(fma.R0 + 44));
        int M5 = ul.M(fma.R0 + 20);
        this.c.measure(View.MeasureSpec.makeMeasureSpec(M5, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(M5, TLObject.FLAG_30));
        int i11 = 0;
        while (true) {
            gc4[] gc4VarArr = this.d;
            if (i11 >= gc4VarArr.length) {
                break;
            }
            int i12 = this.a0;
            int M6 = i12 >= 3 ? E : i12 == 2 ? ul.M(48.0f) : ul.M(72.0f);
            int M7 = (this.a0 < 3 || i11 <= 0) ? ul.M(72.0f) : E;
            if (i11 < this.a0) {
                if (i11 < this.H0.length && f > 0.0f) {
                    M6 = Math.round(ul.W1(f, M6, r8[i11]));
                    M7 = Math.round(ul.W1(f, M7, this.E0));
                }
            }
            gc4VarArr[i11].measure(View.MeasureSpec.makeMeasureSpec(M6, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(M7, TLObject.FLAG_30));
            i11++;
        }
        for (TextView textView4 : this.e) {
            textView4.measure(View.MeasureSpec.makeMeasureSpec(this.a0 == 2 ? ul.M(40.0f) : ul.M(64.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ul.M(16.0f), TLObject.FLAG_30));
        }
        setMeasuredDimension(size, Math.round(ul.W1(f, this.g0, this.h0)));
    }

    public final boolean p(int i) {
        if (this.d0 < 1.0f) {
            return false;
        }
        ArrayList arrayList = this.M;
        return i < arrayList.size() && ((gf0) arrayList.get(i)).getImageReceiver().C();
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
            Point point = ul.q;
            int min = (int) (Math.min(point.x, point.y) / ul.p);
            strArr[i] = min + "_" + ((int) (min * 1.34f));
            k97 k97Var = (k97) arrayList.get(i);
            boolean h = h(k97Var);
            ArrayList arrayList2 = this.M;
            if (h) {
                gf0 gf0Var = (gf0) arrayList2.get(i);
                String str = this.I0[i];
                boolean z2 = this.d0 >= 1.0f ? r2 : z;
                TLRPC.Document F0 = k97Var.F0();
                sr5 sr5Var = null;
                TLRPC.PhotoSize x = df4.x(F0.thumbs, ul.Z0(z), z, null, r2);
                TLRPC.PhotoSize x2 = df4.x(F0.thumbs, 40, z, null, z);
                ImageReceiver imageReceiver = gf0Var.getImageReceiver();
                imageReceiver.x0 = r2;
                imageReceiver.u0 = z2;
                imageReceiver.M(r2);
                sr5 b = sr5.b(F0);
                sr5 c = sr5.c(x, F0);
                if (x2 != null && x2 != x) {
                    sr5Var = sr5.c(x2, F0);
                }
                imageReceiver.Y(b, "g", c, str, sr5Var, xg4.o(str, "_b"), k97Var.I1, F0.size, null, k97Var, 0);
                if (z2) {
                    imageReceiver.w0(false);
                }
            } else {
                y((gf0) arrayList2.get(i), k97Var, ul.Z0(z), false, this.I0[i], false);
            }
            i++;
            r2 = 1;
            z = false;
        }
        for (int i2 = 0; i2 < this.a0 && i2 < arrayList.size(); i2++) {
            y(this.d[i2], (k97) arrayList.get(i2), ul.Z0(false), false, this.I0[i2], true);
        }
        this.O0 = this.d0 >= 1.0f;
        C();
    }

    public final void r(View view, float f, float f2, float f3) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        view.setPivotX(fg6.a0 ? measuredWidth : 0.0f);
        view.setPivotY(0.0f);
        view.setScaleX(f3);
        view.setScaleY(f3);
        if (fg6.a0) {
            f = (getMeasuredWidth() - f) - measuredWidth;
        }
        int floor = (int) Math.floor(f);
        int floor2 = (int) Math.floor(f2);
        view.layout(floor, floor2, measuredWidth + floor, measuredHeight + floor2);
        view.setTranslationX(f - floor);
        view.setTranslationY(f2 - floor2);
    }

    public void setHost(ic4 ic4Var) {
        this.P = ic4Var;
    }

    public void setMessage(k97 k97Var) {
        x(k97Var, null);
    }

    @Override // ry5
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
        ic4 ic4Var;
        boolean z;
        TLRPC.Message message = this.Q.k;
        ic4 ic4Var2 = this.P;
        if (ic4Var2 != null) {
            mr7 mr7Var = (mr7) ic4Var2;
            if (mr7Var.o3 == 0) {
                i = mr7Var.F3.o0.k(message);
                this.E = i;
                ic4Var = this.P;
                String str = null;
                if (ic4Var != null) {
                    k97 k97Var = this.Q;
                    mr7 mr7Var2 = (mr7) ic4Var;
                    if (mr7Var2.o3 == 0) {
                        str = mr7Var2.F3.o0.j(k97Var.k);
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
        ic4Var = this.P;
        String str2 = null;
        if (ic4Var != null) {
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
            hc4[] hc4VarArr = this.B0;
            if (i >= hc4VarArr.length) {
                return;
            }
            hc4 hc4Var = hc4VarArr[i];
            if (hc4Var != null) {
                hc4Var.b.recycle();
            }
            hc4VarArr[i] = null;
            i++;
        }
    }

    public final void x(k97 k97Var, ArrayList arrayList) {
        String str;
        int i;
        int e;
        CharSequence charSequence;
        TextView[] textViewArr;
        gc4[] gc4VarArr;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int i2;
        ArrayList arrayList4 = arrayList;
        a();
        this.Q = k97Var;
        TLRPC.Message message = k97Var.k;
        long B0 = k97.B0(message);
        int i3 = this.a;
        TLObject M0 = B0 < 0 ? qh7.s1(i3).M0(Long.valueOf(-B0)) : qh7.s1(i3).X1(Long.valueOf(B0));
        uc0 uc0Var = new uc0((nvb) null);
        if (M0 instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) M0;
            uc0Var.p(chat);
            str = chat.title;
            i = se2.F(chat);
        } else if (M0 instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) M0;
            uc0Var.q(user);
            str = ijc.r(user);
            i = ijc.f(user);
        } else {
            str = "";
            i = 0;
        }
        nvb nvbVar = this.b;
        if (i < 7) {
            e = svb.w0(svb.r8[i], nvbVar);
        } else {
            hh7 hh7Var = qh7.s1(i3).H3;
            gh7 d = hh7Var != null ? hh7Var.d(i) : null;
            e = d != null ? d.e(0, nvbVar) : svb.w0(svb.r8[0], nvbVar);
        }
        this.c0 = e;
        this.c.g(M0, uc0Var);
        ArrayList arrayList5 = k97Var.a2;
        if (arrayList5 == null || arrayList5.isEmpty() || (charSequence = ul.x1(str, arrayList5, nvbVar)) == null) {
            charSequence = str;
        }
        TextView textView = this.h;
        textView.setText(yx3.m(charSequence, textView.getPaint().getFontMetricsInt(), false, null, 0));
        long j = message.date;
        long currentTimeMillis = (System.currentTimeMillis() / 1000) - j;
        String P = (currentTimeMillis < 3600 || currentTimeMillis >= 86400) ? fg6.P(j) : fg6.G((int) (currentTimeMillis / 3600), "ShortHoursAgo", new Object[0]);
        TextView textView2 = this.n;
        textView2.setText(P);
        int i4 = message.views;
        String S = i4 > 0 ? fg6.S(null, i4) : null;
        TextView textView3 = this.r;
        textView3.setText(S);
        textView3.setVisibility(message.views > 0 ? 0 : 8);
        this.S = arrayList4;
        boolean z = true;
        if (arrayList4 == null || arrayList4.size() <= 1) {
            arrayList4 = new ArrayList(1);
            arrayList4.add(k97Var);
        }
        this.R = arrayList4;
        ArrayList arrayList6 = this.O;
        arrayList6.clear();
        int size = arrayList4.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList4.get(i5);
            i5++;
            k97 k97Var2 = (k97) obj;
            if (o(k97Var2)) {
                arrayList6.add(k97Var2);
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
            ec4 ec4Var = (ec4) textViewArr[i6];
            ec4Var.c(false, false);
            ec4Var.a = null;
            this.f[i6] = false;
            i6++;
        }
        int i7 = 0;
        while (true) {
            int size2 = arrayList4.size();
            gc4VarArr = this.d;
            if (i7 >= size2 || (i2 = this.a0) >= gc4VarArr.length) {
                break;
            }
            gc4 gc4Var = gc4VarArr[i2];
            gc4Var.setImageDrawable(null);
            if (y(gc4Var, (k97) arrayList4.get(i7), ul.M(72.0f), true, "72_72", false)) {
                textViewArr[this.a0].setText(E((k97) arrayList4.get(i7)));
                boolean z2 = k97.L4(((k97) arrayList4.get(i7)).k) && !h((k97) arrayList4.get(i7));
                if (gc4Var.H != z2) {
                    gc4Var.H = z2;
                    gc4Var.invalidate();
                }
                this.a0++;
            }
            i7++;
        }
        this.T = this.a0 > 0;
        int i8 = 0;
        while (i8 < gc4VarArr.length) {
            gc4VarArr[i8].setVisibility(i8 < this.a0 ? 0 : 8);
            if (i8 >= this.a0) {
                gc4VarArr[i8].setImageDrawable(null);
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
            gc4 gc4Var2 = new gc4(getContext());
            gc4Var2.setRoundRadius(ul.M(10.0f));
            gc4Var2.getImageReceiver().l1 = (byte) 2;
            gc4Var2.getImageReceiver().h1 = new ac4(this);
            gc4Var2.setTag(Integer.valueOf(arrayList2.size()));
            arrayList2.add(gc4Var2);
            ld ldVar = this.L;
            ldVar.addView(gc4Var2);
            ec4 ec4Var2 = new ec4(getContext());
            z(ec4Var2, 12, svb.G6);
            ec4Var2.setTextColor(-1);
            ec4Var2.setGravity(17);
            ec4Var2.setTag(Integer.valueOf(arrayList3.size()));
            arrayList3.add(ec4Var2);
            ldVar.addView(ec4Var2);
        }
        int i10 = 0;
        while (i10 < arrayList2.size()) {
            gf0 gf0Var = (gf0) arrayList2.get(i10);
            TextView textView5 = (TextView) arrayList3.get(i10);
            gf0Var.setImageDrawable(null);
            boolean z4 = i10 < arrayList6.size() ? z : false;
            gf0Var.setVisibility(z4 ? 0 : 8);
            String E = z4 ? E((k97) arrayList6.get(i10)) : null;
            ec4 ec4Var3 = (ec4) textView5;
            ec4Var3.c(false, false);
            ec4Var3.a = null;
            textView5.setText(E);
            textView5.setVisibility(TextUtils.isEmpty(E) ? 8 : 0);
            gc4 gc4Var3 = (gc4) gf0Var;
            boolean z5 = z4 && k97.L4(((k97) arrayList6.get(i10)).k) && !h((k97) arrayList6.get(i10));
            if (gc4Var3.H != z5) {
                gc4Var3.H = z5;
                gc4Var3.invalidate();
            }
            i10++;
            z = true;
        }
        ul.r(this.N0);
        setContentDescription(str + ", " + ((Object) textView2.getText()) + ", " + ((Object) this.s.getText()));
        ic4 ic4Var = this.P;
        if (ic4Var != null) {
            mr7 mr7Var = (mr7) ic4Var;
            rr7 rr7Var = mr7Var.F3;
            or7 or7Var = (or7) rr7Var.W.get(rr7.z1(mr7Var.o3, k97Var));
            if (or7Var == null) {
                or7Var = rr7Var.V;
            }
            this.d0 = Math.max(0.0f, Math.min(1.0f, or7Var.a));
            mr7 mr7Var2 = (mr7) this.P;
            or7 or7Var2 = (or7) mr7Var2.F3.X.get(rr7.z1(mr7Var2.o3, k97Var));
            this.e0 = Math.max(0.0f, Math.min(1.0f, or7Var2 != null ? or7Var2.a : 0.0f));
        }
        if (this.d0 > 0.0f) {
            q();
        }
        requestLayout();
    }

    public final void z(TextView textView, int i, int i2) {
        textView.setTextSize(1, i);
        qwb.X(textView, i2, this.b);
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
