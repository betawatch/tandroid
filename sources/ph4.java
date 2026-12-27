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
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ph4 extends FrameLayout implements v66 {
    public static final /* synthetic */ int V0 = 0;
    public boolean A0;
    public float B0;
    public float C0;
    public boolean D0;
    public final Rect E0;
    public final kh4[] F0;
    public int G0;
    public final oh4 H;
    public int H0;
    public int I;
    public int I0;
    public String J;
    public int J0;
    public boolean K;
    public int[] K0;
    public final Drawable L;
    public int[] L0;
    public final b6 M;
    public String[] M0;
    public final wh4 N;
    public float N0;
    public final gh4 O;
    public final Paint O0;
    public final me P;
    public final TextPaint P0;
    public final ArrayList Q;
    public Drawable Q0;
    public final ArrayList R;
    public final ch4 R0;
    public final ArrayList S;
    public boolean S0;
    public lh4 T;
    public boolean T0;
    public hh7 U;
    public boolean U0;
    public ArrayList V;
    public ArrayList W;
    public final int a;
    public boolean a0;
    public final bqd b;
    public boolean b0;
    public final vg0 c;
    public boolean c0;
    public final nn d;
    public boolean d0;
    public final jh4[] e;
    public int e0;
    public final TextView[] f;
    public boolean f0;
    public int g0;
    public final boolean[] h;
    public float h0;
    public float i0;
    public float j0;
    public int k0;
    public int l0;
    public int m0;
    public final TextView n;
    public int n0;
    public int o0;
    public float p0;
    public ValueAnimator q0;
    public final TextView r;
    public float r0;
    public final TextView s;
    public float s0;
    public float t0;
    public float u0;
    public float v0;
    public final zn w;
    public float w0;
    public final TextView x;
    public float x0;
    public final oh4 y;
    public float y0;
    public float z0;

    /* JADX WARN: Multi-variable type inference failed */
    public ph4(int i, bqd bqdVar, Context context) {
        super(context);
        this.e = new jh4[3];
        this.f = new TextView[3];
        this.h = new boolean[3];
        this.Q = new ArrayList();
        this.R = new ArrayList();
        this.S = new ArrayList();
        this.j0 = 1.0f;
        this.p0 = 1.0f;
        this.E0 = new Rect();
        this.F0 = new kh4[4];
        int i2 = 0;
        this.K0 = new int[0];
        this.L0 = new int[0];
        this.M0 = new String[0];
        final byte b = 1;
        this.O0 = new Paint(1);
        this.P0 = new TextPaint(1);
        this.R0 = new ch4(this, (byte) 0);
        this.a = i;
        this.b = bqdVar;
        setWillNotDraw(false);
        vg0 vg0Var = new vg0(context);
        this.c = vg0Var;
        vg0Var.setRoundRadius(an.M(8.0f));
        addView(vg0Var);
        int i3 = fqd.A6;
        TextView textView = new TextView(context);
        z(textView, 15, i3);
        this.n = textView;
        q28.i(textView);
        textView.setTypeface(an.o());
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setCompoundDrawablePadding(an.M(3.0f));
        addView(textView);
        nn nnVar = new nn(an.M(16.0f), textView);
        this.d = nnVar;
        nnVar.setBounds(0, 0, an.M(16.0f), an.M(16.0f));
        int i4 = fqd.k9;
        TextView textView2 = new TextView(context);
        z(textView2, 13, i4);
        this.r = textView2;
        textView2.setSingleLine(true);
        addView(textView2);
        TextView textView3 = new TextView(context);
        z(textView3, 13, i4);
        this.s = textView3;
        textView3.setSingleLine(true);
        textView3.setCompoundDrawablePadding(an.M(3.0f));
        Drawable mutate = context.getDrawable(R.drawable.msg_views).mutate();
        this.L = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(fqd.u0(i4, bqdVar), PorterDuff.Mode.SRC_IN));
        mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
        textView3.setCompoundDrawables(mutate, null, null, null);
        addView(textView3);
        oh4 oh4Var = new oh4(i4, bqdVar, context);
        this.y = oh4Var;
        oh4Var.setSingleLine(true);
        oh4Var.setEllipsize(truncateAt);
        addView(oh4Var);
        oh4 oh4Var2 = new oh4(fqd.s6, bqdVar, context);
        this.H = oh4Var2;
        oh4Var2.setMaxLines(2);
        oh4Var2.setEllipsize(truncateAt);
        int i5 = fqd.D6;
        oh4Var2.setLinkTextColor(fqd.u0(i5, bqdVar));
        addView(oh4Var2);
        zn znVar = new zn(context);
        znVar.setCacheType(26);
        z(znVar, 15, fqd.a9);
        this.w = znVar;
        q28.i(znVar);
        znVar.setMaxLines(3);
        znVar.setEllipsize(truncateAt);
        znVar.setGravity(8388659);
        addView(znVar);
        b6 b6Var = new b6(context, (byte) 14);
        this.M = b6Var;
        final wh4 wh4Var = new wh4(context, bqdVar);
        this.N = wh4Var;
        wh4Var.setMonoCopier(new dh4(this));
        final Object[] objArr = 0 == true ? 1 : 0;
        wh4Var.setOnLinkPressListener(new mj6(this) { // from class: eh4
            public final /* synthetic */ ph4 b;

            {
                this.b = this;
            }

            @Override // mj6
            public final void a(ClickableSpan clickableSpan) {
                hh7 hh7Var;
                String url;
                byte b2 = objArr;
                ph4 ph4Var = this.b;
                switch (b2) {
                    case 0:
                        lh4 lh4Var = ph4Var.T;
                        if (lh4Var != null && (hh7Var = ph4Var.U) != null) {
                            if (!((f08) lh4Var).Z1(hh7Var, clickableSpan)) {
                                ((f08) ph4Var.T).u3.f(wh4Var, ph4Var.U, ph4Var.V, clickableSpan, false);
                                break;
                            }
                        } else {
                            clickableSpan.onClick(ph4Var.N);
                            break;
                        }
                        break;
                    default:
                        if (ph4Var.T != null && ph4Var.U != null) {
                            wh4 wh4Var2 = wh4Var;
                            wh4Var2.performHapticFeedback(0);
                            lh4 lh4Var2 = ph4Var.T;
                            hh7 hh7Var2 = ph4Var.U;
                            ArrayList arrayList = ph4Var.V;
                            f08 f08Var = (f08) lh4Var2;
                            k08 k08Var = f08Var.F3;
                            h08 h08Var = (h08) k08Var.Z.get(k08.I1(f08Var.q3, hh7Var2));
                            if (!(h08Var != null ? h08Var.b() : k08Var.Y.b())) {
                                y08 y08Var = f08Var.u3;
                                k08 k08Var2 = y08Var.a;
                                if (clickableSpan != null && k08Var2.getParentActivity() != null) {
                                    if (!(clickableSpan instanceof gbe)) {
                                        if (!(clickableSpan instanceof ex4)) {
                                            if (!(clickableSpan instanceof dbe)) {
                                                if ((clickableSpan instanceof URLSpan) && (url = ((URLSpan) clickableSpan).getURL()) != null) {
                                                    if (!url.startsWith("tel:")) {
                                                        y08Var.k(wh4Var2, hh7Var2, arrayList, clickableSpan, url);
                                                        break;
                                                    } else {
                                                        y08Var.l(wh4Var2, clickableSpan, url.substring(4));
                                                        break;
                                                    }
                                                }
                                            } else {
                                                String url2 = ((dbe) clickableSpan).getURL();
                                                if (url2 != null) {
                                                    if (!url2.startsWith("tel:")) {
                                                        if (!url2.startsWith("tonaddress:")) {
                                                            if (!url2.startsWith("card:")) {
                                                                if (!url2.startsWith("/") && !url2.startsWith(MediaStreamTrack.VIDEO_TRACK_KIND) && !url2.startsWith(MediaStreamTrack.AUDIO_TRACK_KIND)) {
                                                                    if (!url2.startsWith("@")) {
                                                                        y08Var.k(wh4Var2, hh7Var2, arrayList, clickableSpan, url2);
                                                                        break;
                                                                    } else {
                                                                        String substring = url2.substring(1);
                                                                        pv1 d = y08Var.d(wh4Var2, clickableSpan);
                                                                        TLObject g2 = y08Var.a().g2(substring);
                                                                        jp1 jp1Var = new jp1(y08Var, d, wh4Var2, substring, clickableSpan, (byte) 7);
                                                                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(k08Var2.getCurrentAccount());
                                                                        bqc bqcVar = new bqc();
                                                                        bqcVar.username = substring;
                                                                        d.b = new px2(connectionsManager, connectionsManager.sendRequest(bqcVar, new hq0((Object) y08Var, (Object) g2, (Object) jp1Var, (Object) substring, (Object) connectionsManager, (Object) d, (byte) 4)), (byte) 2);
                                                                        d.d();
                                                                        break;
                                                                    }
                                                                }
                                                            } else {
                                                                y08Var.i(wh4Var2, clickableSpan, url2.substring(5));
                                                                break;
                                                            }
                                                        } else {
                                                            y08Var.m(wh4Var2, clickableSpan, url2.substring(11));
                                                            break;
                                                        }
                                                    } else {
                                                        y08Var.l(wh4Var2, clickableSpan, url2.substring(4));
                                                        break;
                                                    }
                                                }
                                            }
                                        } else {
                                            ex4 ex4Var = (ex4) clickableSpan;
                                            y08Var.j(wh4Var2, hh7Var2, arrayList, ex4Var, ex4Var.b);
                                            break;
                                        }
                                    } else if (!y08Var.c(hh7Var2, clickableSpan)) {
                                        y08Var.f(wh4Var2, hh7Var2, arrayList, clickableSpan, true);
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                }
            }
        });
        wh4Var.setOnLinkLongPressListener(new mj6(this) { // from class: eh4
            public final /* synthetic */ ph4 b;

            {
                this.b = this;
            }

            @Override // mj6
            public final void a(ClickableSpan clickableSpan) {
                hh7 hh7Var;
                String url;
                byte b2 = b;
                ph4 ph4Var = this.b;
                switch (b2) {
                    case 0:
                        lh4 lh4Var = ph4Var.T;
                        if (lh4Var != null && (hh7Var = ph4Var.U) != null) {
                            if (!((f08) lh4Var).Z1(hh7Var, clickableSpan)) {
                                ((f08) ph4Var.T).u3.f(wh4Var, ph4Var.U, ph4Var.V, clickableSpan, false);
                                break;
                            }
                        } else {
                            clickableSpan.onClick(ph4Var.N);
                            break;
                        }
                        break;
                    default:
                        if (ph4Var.T != null && ph4Var.U != null) {
                            wh4 wh4Var2 = wh4Var;
                            wh4Var2.performHapticFeedback(0);
                            lh4 lh4Var2 = ph4Var.T;
                            hh7 hh7Var2 = ph4Var.U;
                            ArrayList arrayList = ph4Var.V;
                            f08 f08Var = (f08) lh4Var2;
                            k08 k08Var = f08Var.F3;
                            h08 h08Var = (h08) k08Var.Z.get(k08.I1(f08Var.q3, hh7Var2));
                            if (!(h08Var != null ? h08Var.b() : k08Var.Y.b())) {
                                y08 y08Var = f08Var.u3;
                                k08 k08Var2 = y08Var.a;
                                if (clickableSpan != null && k08Var2.getParentActivity() != null) {
                                    if (!(clickableSpan instanceof gbe)) {
                                        if (!(clickableSpan instanceof ex4)) {
                                            if (!(clickableSpan instanceof dbe)) {
                                                if ((clickableSpan instanceof URLSpan) && (url = ((URLSpan) clickableSpan).getURL()) != null) {
                                                    if (!url.startsWith("tel:")) {
                                                        y08Var.k(wh4Var2, hh7Var2, arrayList, clickableSpan, url);
                                                        break;
                                                    } else {
                                                        y08Var.l(wh4Var2, clickableSpan, url.substring(4));
                                                        break;
                                                    }
                                                }
                                            } else {
                                                String url2 = ((dbe) clickableSpan).getURL();
                                                if (url2 != null) {
                                                    if (!url2.startsWith("tel:")) {
                                                        if (!url2.startsWith("tonaddress:")) {
                                                            if (!url2.startsWith("card:")) {
                                                                if (!url2.startsWith("/") && !url2.startsWith(MediaStreamTrack.VIDEO_TRACK_KIND) && !url2.startsWith(MediaStreamTrack.AUDIO_TRACK_KIND)) {
                                                                    if (!url2.startsWith("@")) {
                                                                        y08Var.k(wh4Var2, hh7Var2, arrayList, clickableSpan, url2);
                                                                        break;
                                                                    } else {
                                                                        String substring = url2.substring(1);
                                                                        pv1 d = y08Var.d(wh4Var2, clickableSpan);
                                                                        TLObject g2 = y08Var.a().g2(substring);
                                                                        jp1 jp1Var = new jp1(y08Var, d, wh4Var2, substring, clickableSpan, (byte) 7);
                                                                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(k08Var2.getCurrentAccount());
                                                                        bqc bqcVar = new bqc();
                                                                        bqcVar.username = substring;
                                                                        d.b = new px2(connectionsManager, connectionsManager.sendRequest(bqcVar, new hq0((Object) y08Var, (Object) g2, (Object) jp1Var, (Object) substring, (Object) connectionsManager, (Object) d, (byte) 4)), (byte) 2);
                                                                        d.d();
                                                                        break;
                                                                    }
                                                                }
                                                            } else {
                                                                y08Var.i(wh4Var2, clickableSpan, url2.substring(5));
                                                                break;
                                                            }
                                                        } else {
                                                            y08Var.m(wh4Var2, clickableSpan, url2.substring(11));
                                                            break;
                                                        }
                                                    } else {
                                                        y08Var.l(wh4Var2, clickableSpan, url2.substring(4));
                                                        break;
                                                    }
                                                }
                                            }
                                        } else {
                                            ex4 ex4Var = (ex4) clickableSpan;
                                            y08Var.j(wh4Var2, hh7Var2, arrayList, ex4Var, ex4Var.b);
                                            break;
                                        }
                                    } else if (!y08Var.c(hh7Var2, clickableSpan)) {
                                        y08Var.f(wh4Var2, hh7Var2, arrayList, clickableSpan, true);
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                }
            }
        });
        wh4Var.setTextSize(1, pwa.S0);
        hrd.X(wh4Var, i3, bqdVar);
        wh4Var.setLinkTextColor(fqd.u0(i5, bqdVar));
        wh4Var.setIncludeFontPadding(false);
        wh4Var.setGravity(8388659);
        q28.i(wh4Var);
        b6Var.addView(wh4Var);
        addView(b6Var);
        int i6 = fqd.h6;
        TextView textView4 = new TextView(context);
        z(textView4, 15, i6);
        this.x = textView4;
        textView4.setText(oo6.M0(2131744895, null));
        textView4.setSingleLine(true);
        addView(textView4);
        me meVar = new me((byte) 20, context, (Object) this);
        this.P = meVar;
        gh4 gh4Var = new gh4(context, (byte) 0);
        this.O = gh4Var;
        gh4Var.setHorizontalScrollBarEnabled(false);
        gh4Var.setLayoutDirection(0);
        gh4Var.addView(meVar, new FrameLayout.LayoutParams(-2, -1));
        gh4Var.setVisibility(4);
        gh4Var.setOnScrollChangeListener(new ax(this, b));
        addView(gh4Var);
        int i7 = 0;
        while (true) {
            jh4[] jh4VarArr = this.e;
            if (i7 >= jh4VarArr.length) {
                break;
            }
            jh4 jh4Var = new jh4(context);
            jh4VarArr[i7] = jh4Var;
            jh4Var.setRoundRadius(an.M(8.0f));
            jh4Var.getImageReceiver().n1 = (byte) 1;
            addView(jh4Var);
            i7++;
        }
        while (true) {
            TextView[] textViewArr = this.f;
            if (i2 >= textViewArr.length) {
                this.P0.setTextSize(an.M(12.0f));
                this.P0.setTypeface(an.o());
                this.P0.setColor(-1);
                a();
                return;
            }
            TextView hh4Var = new hh4(context);
            z(hh4Var, 12, fqd.A6);
            hh4Var.setTextColor(-1);
            hh4Var.setGravity(17);
            textViewArr[i2] = hh4Var;
            addView(hh4Var);
            i2++;
        }
    }

    public static String E(hh7 hh7Var) {
        TLRPC.Document I0 = hh7Var.I0();
        if (hh7.X4(hh7Var.k) && I0 != null) {
            ArrayList<TLRPC.DocumentAttribute> arrayList = I0.attributes;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i);
                i++;
                TLRPC.DocumentAttribute documentAttribute2 = documentAttribute;
                if (documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo) {
                    return an.h0((int) documentAttribute2.duration, false, false);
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
            spannableStringBuilder.setSpan(new mh4(textPaint.getFontMetricsInt(), i), 0, spannableStringBuilder.length(), 18);
            charSequence2 = spannableStringBuilder;
        }
        return charSequence2;
    }

    public static SpannableStringBuilder G(CharSequence charSequence, TextPaint textPaint, float f, int i) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("￼ ");
        gr2 gr2Var = new gr2(R.drawable.msg_translate, 0);
        gr2Var.c(Math.round(textPaint.getTextSize() * 1.15f));
        gr2Var.s = f;
        if (i != 0) {
            gr2Var.y = i;
        }
        spannableStringBuilder.setSpan(gr2Var, 0, 1, 33);
        spannableStringBuilder.append(charSequence);
        return spannableStringBuilder;
    }

    public static float c(hh7 hh7Var) {
        int i;
        int i2;
        TLRPC.Document I0 = hh7Var.I0();
        if (I0 != null) {
            ArrayList<TLRPC.DocumentAttribute> arrayList = I0.attributes;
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
            TLRPC.Photo s = s(hh7Var);
            ArrayList<TLRPC.PhotoSize> arrayList2 = s != null ? s.sizes : I0 != null ? I0.thumbs : null;
            TLRPC.PhotoSize y = arrayList2 != null ? gk4.y(arrayList2, an.b1(false), false, null, false) : null;
            if (y != null) {
                i = y.w;
                i2 = y.h;
            }
        }
        if (i <= 0 || i2 <= 0) {
            return 1.0f;
        }
        return i / i2;
    }

    public static int l() {
        return an.M(pwa.S0 + 44);
    }

    public static int n() {
        return oo6.a0 ? an.M(14.0f) : l();
    }

    public static boolean o(hh7 hh7Var) {
        if (hh7Var.I1 != null) {
            return true;
        }
        if (s(hh7Var) != null) {
            return !r0.sizes.isEmpty();
        }
        TLRPC.Document I0 = hh7Var.I0();
        return (I0 == null || I0.thumbs.isEmpty()) ? false : true;
    }

    public static TLRPC.Photo s(hh7 hh7Var) {
        TLRPC.WebPage webPage;
        TLRPC.Message message = hh7Var.k;
        if (message != null && message.rich_message != null) {
            return hh7.G1(message);
        }
        TLRPC.MessageMedia r1 = hh7.r1(message);
        TLRPC.Photo photo = r1 != null ? r1.photo : null;
        return (photo != null || r1 == null || (webPage = r1.webpage) == null) ? photo : webPage.photo;
    }

    public static int t() {
        return Math.max(11, pwa.S0 - 1);
    }

    public static float u(float f, float f2, float f3) {
        return Math.max(0.0f, Math.min(1.0f, (f - f2) / (f3 - f2)));
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean y(vg0 vg0Var, hh7 hh7Var, int i, boolean z, String str, boolean z2) {
        BitmapDrawable bitmapDrawable;
        mz5 mz5Var;
        mz5 mz5Var2;
        boolean z3;
        String str2;
        String q;
        String str3;
        BitmapDrawable bitmapDrawable2 = hh7Var.I1;
        TLRPC.Photo s = s(hh7Var);
        TLRPC.Document I0 = hh7Var.I0();
        mz5 mz5Var3 = null;
        if (s != null) {
            TLRPC.PhotoSize y = gk4.y(s.sizes, i, z, null, true);
            mz5 i2 = y != null ? mz5.i(y, s) : null;
            if (bitmapDrawable2 == null) {
                bitmapDrawable2 = lz5.i(s.sizes);
            }
            TLRPC.PhotoSize y2 = (z2 || i > an.M(72.0f)) ? gk4.y(s.sizes, an.M(72.0f), true, null, true) : gk4.y(s.sizes, 40, false, null, false);
            if (y2 != null && y2 != y) {
                mz5Var3 = mz5.i(y2, s);
            }
            z3 = i > an.M(72.0f) && y2 != null && y2.w >= 90;
            bitmapDrawable = bitmapDrawable2;
            mz5Var = i2;
        } else {
            if (I0 == null) {
                bitmapDrawable = bitmapDrawable2;
                mz5Var = null;
                mz5Var2 = null;
                z3 = false;
                if (mz5Var != null && bitmapDrawable == null && mz5Var2 == null) {
                    return false;
                }
                if (!z2) {
                    q = "72_72";
                    str2 = str;
                } else {
                    if (z3) {
                        str2 = str;
                        str3 = str2;
                        vg0Var.a.Y(mz5Var, str2, mz5Var2, str3, bitmapDrawable, 0L, null, hh7Var, 1);
                        vg0Var.f();
                        return true;
                    }
                    str2 = str;
                    q = jl4.q(str2, "_b");
                }
                str3 = q;
                vg0Var.a.Y(mz5Var, str2, mz5Var2, str3, bitmapDrawable, 0L, null, hh7Var, 1);
                vg0Var.f();
                return true;
            }
            TLRPC.PhotoSize y3 = gk4.y(I0.thumbs, i, z, null, true);
            mz5 c = y3 != null ? mz5.c(y3, I0) : null;
            if (bitmapDrawable2 == null) {
                bitmapDrawable2 = lz5.i(I0.thumbs);
            }
            TLRPC.PhotoSize y4 = (z2 || i > an.M(72.0f)) ? gk4.y(I0.thumbs, an.M(72.0f), true, null, true) : gk4.y(I0.thumbs, 40, false, null, false);
            if (y4 != null && y4 != y3) {
                mz5Var3 = mz5.c(y4, I0);
            }
            z3 = i > an.M(72.0f) && y4 != null && y4.w >= 90;
            bitmapDrawable = bitmapDrawable2;
            mz5Var = c;
        }
        mz5Var2 = mz5Var3;
        if (mz5Var != null) {
        }
        if (!z2) {
        }
        str3 = q;
        vg0Var.a.Y(mz5Var, str2, mz5Var2, str3, bitmapDrawable, 0L, null, hh7Var, 1);
        vg0Var.f();
        return true;
    }

    public final float A(float f, float f2) {
        float f3 = this.p0;
        return f3 >= 1.0f ? f2 : an.V1(f, f2, f3);
    }

    public final void B() {
        hh7 hh7Var;
        lh4 lh4Var = this.T;
        if (lh4Var == null || (hh7Var = this.U) == null) {
            return;
        }
        f08 f08Var = (f08) lh4Var;
        k08 k08Var = f08Var.F3;
        h08 h08Var = (h08) k08Var.Z.get(k08.I1(f08Var.q3, hh7Var));
        if (h08Var == null) {
            h08Var = k08Var.Y;
        }
        float f = h08Var.a;
        f08 f08Var2 = (f08) this.T;
        h08 h08Var2 = (h08) f08Var2.F3.a0.get(k08.I1(f08Var2.q3, this.U));
        float f2 = h08Var2 != null ? h08Var2.a : 0.0f;
        float max = Math.max(0.0f, Math.min(1.0f, f));
        float max2 = Math.max(0.0f, Math.min(1.0f, f2));
        if (this.h0 == max && this.i0 == max2) {
            return;
        }
        this.h0 = max;
        this.i0 = max2;
        boolean z = max >= 1.0f;
        if (this.c0 && z != this.S0) {
            this.S0 = z;
            int i = 0;
            while (true) {
                ArrayList arrayList = this.S;
                if (i >= arrayList.size()) {
                    break;
                }
                ArrayList arrayList2 = this.Q;
                if (i >= arrayList2.size()) {
                    break;
                }
                if (hh7.X4(((hh7) arrayList.get(i)).k)) {
                    ImageReceiver imageReceiver = ((vg0) arrayList2.get(i)).getImageReceiver();
                    imageReceiver.x0 = z;
                    if (z) {
                        imageReceiver.v0(false);
                    } else {
                        imageReceiver.w0();
                        mb2.e((View) arrayList2.get(i));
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
        ch4 ch4Var = this.R0;
        an.r(ch4Var);
        if (isAttachedToWindow() && this.c0 && this.S0) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                ArrayList arrayList = this.S;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ArrayList arrayList2 = this.Q;
                if (i2 >= arrayList2.size()) {
                    break;
                }
                if (hh7.X4(((hh7) arrayList.get(i2)).k)) {
                    fo l = ((vg0) arrayList2.get(i2)).getImageReceiver().l();
                    if (l != null && (i = l.d[4]) > 0) {
                        ((hh4) this.R.get(i2)).d(an.h0(Math.max(0, (i - l.o()) / 1000), false, false));
                    }
                    z = true;
                }
                i2++;
            }
            if (z) {
                an.i3(ch4Var, 250L);
            }
        }
    }

    public final void D(boolean z) {
        if (this.U != null) {
            int i = this.I;
            String str = this.J;
            boolean z2 = this.K;
            v();
            if (i == this.I && TextUtils.equals(str, this.J) && z2 == this.K) {
                return;
            }
            boolean z3 = z2 != this.K;
            boolean z4 = z && isAttachedToWindow() && isLaidOut() && getHeight() > 0;
            oh4 oh4Var = this.H;
            oh4 oh4Var2 = this.y;
            if (z4) {
                this.r0 = this.v0;
                this.s0 = this.w0;
                this.t0 = this.x0;
                this.u0 = this.y0;
                this.C0 = A(this.C0, this.B0);
                w();
                kh4[] kh4VarArr = this.F0;
                if (z3) {
                    kh4VarArr[0] = kh4.a(this.w);
                    kh4 a = kh4.a(this.M);
                    kh4VarArr[1] = a;
                    if (a != null) {
                        a.c = true;
                    }
                }
                kh4VarArr[2] = kh4.a(oh4Var2);
                kh4VarArr[3] = kh4.a(oh4Var);
            }
            boolean z5 = oh4Var.getVisibility() == 0;
            boolean z6 = oh4Var2.getVisibility() == 0;
            if (z3) {
                f();
            }
            g();
            this.A0 = z4 && !z5 && oh4Var.getVisibility() == 0;
            this.D0 = z4 && !z6 && oh4Var2.getVisibility() == 0;
            if (!z4) {
                i();
                requestLayout();
                return;
            }
            ValueAnimator valueAnimator = this.q0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.p0 = 0.0f;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.q0 = ofFloat;
            ofFloat.addUpdateListener(new fh4(this, r1));
            this.q0.addListener(new pi2((Object) this, (byte) 25));
            r1 = (this.A0 || this.D0) ? (byte) 1 : (byte) 0;
            this.q0.setDuration(r1 != 0 ? 380L : 320L);
            this.q0.setInterpolator(r1 != 0 ? c93.f : c93.h);
            this.q0.start();
            requestLayout();
        }
    }

    public final void a() {
        int i = this.J0;
        int i2 = pwa.S0;
        if (i == i2) {
            return;
        }
        this.J0 = i2;
        float f = (((i2 * 2.0f) + 13.0f) / 3.0f) * 0.8666667f;
        this.n.setTextSize(1, w50.A(i2, 2.0f, 13.0f, 3.0f));
        this.r.setTextSize(1, f);
        TextView textView = this.s;
        textView.setTextSize(1, f);
        float f2 = f / 13.0f;
        Drawable drawable = this.L;
        drawable.setBounds(0, 0, Math.round(drawable.getIntrinsicWidth() * f2), Math.round(drawable.getIntrinsicHeight() * f2));
        textView.setCompoundDrawables(drawable, null, null, null);
        this.w.setTextSize(1, t());
        this.N.setTextSize(1, pwa.S0);
        this.x.setTextSize(1, t());
        this.y.setTextSize(1, f);
        this.H.setTextSize(1, pwa.S0 - 1);
    }

    public final void b(boolean z) {
        int M = an.M(8.0f);
        jh4[] jh4VarArr = this.e;
        if (!z) {
            jh4VarArr[0].getImageReceiver().q0(M, 0, 0, M);
            jh4VarArr[1].getImageReceiver().q0(0, M, 0, 0);
            jh4VarArr[2].getImageReceiver().q0(0, 0, M, 0);
        } else {
            for (jh4 jh4Var : jh4VarArr) {
                jh4Var.setRoundRadius(M);
            }
        }
    }

    @Override // v66
    public final void d(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        float M;
        float f4 = this.N0;
        if (f4 == 0.0f) {
            super.dispatchDraw(canvas);
            k(canvas);
            j(canvas);
            return;
        }
        boolean z = oo6.a0;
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
        int i = fqd.xi;
        bqd bqdVar = this.b;
        int u0 = fqd.u0(i, bqdVar);
        Paint paint = this.O0;
        paint.setColor(u0);
        float f6 = height;
        canvas.drawRect(f2, 0.0f, f, f6, paint);
        if (this.Q0 == null) {
            Drawable mutate = getContext().getDrawable(R.drawable.news_compact).mutate();
            this.Q0 = mutate;
            mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        String M0 = oo6.M0(2131747877, null);
        float min = Math.min(1.0f, f4 / an.M(88.0f));
        if (z) {
            f3 = 2.0f;
            M = width - (an.M(88.0f) / 2.0f);
        } else {
            f3 = 2.0f;
            M = an.M(88.0f) / 2.0f;
        }
        float f7 = f6 / f3;
        canvas.save();
        canvas.clipRect(f2, 0.0f, f, f6);
        float V1 = an.V1(0.6f, 1.0f, min) * (min >= 1.0f ? 1.1f : 1.0f);
        int M2 = an.M(24.0f);
        canvas.save();
        canvas.scale(V1, V1, M, f7 - an.M(8.0f));
        float f8 = M2 / f3;
        this.Q0.setBounds((int) (M - f8), (int) ((f7 - an.M(8.0f)) - f8), (int) (M + f8), (int) ((f7 - an.M(8.0f)) + f8));
        int i2 = (int) (min * 255.0f);
        this.Q0.setAlpha(i2);
        this.Q0.draw(canvas);
        canvas.restore();
        TextPaint textPaint = this.P0;
        textPaint.setAlpha(i2);
        canvas.drawText(M0, M - (textPaint.measureText(M0) / f3), f7 + an.M(18.0f), textPaint);
        canvas.restore();
        canvas.save();
        if (z) {
            f4 = -f4;
        }
        canvas.translate(f4, 0.0f);
        paint.setColor(fqd.u0(fqd.X5, bqdVar));
        canvas.drawRect(0.0f, 0.0f, width, f6, paint);
        super.dispatchDraw(canvas);
        k(canvas);
        j(canvas);
        canvas.restore();
    }

    @Override // v66
    public final void e(Canvas canvas, float f) {
        this.T0 = true;
        draw(canvas);
        this.T0 = false;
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
        bqd bqdVar;
        float f;
        ArrayList<TLRPC.MessageEntity> arrayList2;
        CharSequence charSequence3;
        ?? r6;
        boolean isEmpty;
        wh4 wh4Var;
        CharSequence m;
        CharSequence F;
        CharSequence z1;
        ArrayList<TLRPC.MessageEntity> arrayList3;
        Object[] objArr;
        int i10;
        boolean o;
        hh7 hh7Var = this.U;
        TLRPC.Message message = hh7Var.k;
        long E0 = hh7.E0(message);
        ArrayList arrayList4 = hh7Var.b2;
        if (this.K) {
            TLRPC.TL_textWithEntities tL_textWithEntities = message.translatedText;
            str = tL_textWithEntities.text;
            arrayList = tL_textWithEntities.entities;
        } else {
            str = message.message;
            arrayList = message.entities;
        }
        ArrayList<TLRPC.MessageEntity> arrayList5 = arrayList;
        boolean z3 = TextUtils.isEmpty(str) && message.rich_message == null;
        if (!z3 || message.media == null || hh7Var.R3()) {
            i = -1;
        } else {
            ArrayList arrayList6 = this.W;
            TLRPC.MessageMedia messageMedia = hh7Var.k.media;
            i = ((messageMedia instanceof TLRPC.TL_messageMediaPoll) || (messageMedia instanceof TLRPC.TL_messageMediaToDo) || (messageMedia instanceof TLRPC.TL_messageMediaGame) || (messageMedia instanceof TLRPC.TL_messageMediaInvoice)) ? fqd.i9 : (hh7Var.D != 14 || (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) || (arrayList6 != null && arrayList6.size() > 1)) ? fqd.j9 : fqd.i9;
        }
        if (TextUtils.isEmpty(str)) {
            ArrayList arrayList7 = this.W;
            if (arrayList7 == null || arrayList7.size() <= 1) {
                charSequence = hh7Var.D == 14 ? w50.j("🎧 \u2068", hh7Var.A1(true), " - ", hh7Var.C1(true), "\u2069") : hh7Var.v;
            } else {
                int size = arrayList7.size();
                boolean z4 = false;
                int i11 = 0;
                while (i11 < size) {
                    Object obj = arrayList7.get(i11);
                    i11++;
                    hh7 hh7Var2 = (hh7) obj;
                    z4 |= hh7.X4(hh7Var2.k) || hh7Var2.s4();
                }
                charSequence = oo6.G(arrayList7.size(), z4 ? "Media" : "Photos", new Object[0]);
            }
        } else {
            charSequence = str;
        }
        if (charSequence == null) {
            charSequence = "";
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(charSequence);
        boolean isEmpty2 = TextUtils.isEmpty(str);
        zn znVar = this.w;
        if (!isEmpty2 && arrayList5 != null && !arrayList5.isEmpty() && spannableStringBuilder2.length() == str.length()) {
            hh7.O5(spannableStringBuilder2, arrayList5, znVar.getPaint().getFontMetricsInt(), false);
        }
        if (!z3 && hh7Var.z != null) {
            ArrayList arrayList8 = this.W;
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
                    if (o((hh7) obj2)) {
                        o = true;
                        break;
                    }
                }
            } else {
                o = o(hh7Var);
            }
            if (!o) {
                i2 = 0;
                spannableStringBuilder2.insert(0, (CharSequence) (hh7.X4(hh7Var.k) ? "📹 " : hh7.d5(hh7Var.k) ? "🎤 " : hh7Var.U3() ? "🎧 " : hh7.d4(hh7Var.k) ? "🖼 " : "📎 "));
                l24[] l24VarArr = (l24[]) spannableStringBuilder2.getSpans(i2, spannableStringBuilder2.length(), l24.class);
                length = l24VarArr.length;
                for (i3 = i2; i3 < length; i3++) {
                    spannableStringBuilder2.removeSpan(l24VarArr[i3]);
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
                    hh7.b(spannableStringBuilder, arrayList5, false, true, false, false, 0);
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
                    if ((obj3 instanceof ClickableSpan) || (obj3 instanceof cbe) || (obj3 instanceof TypefaceSpan) || (obj3 instanceof qo2) || (obj3 instanceof mo2) || (obj3 instanceof fi9) || (obj3 instanceof ParagraphStyle)) {
                        arrayList3 = arrayList5;
                        objArr = spans;
                        i10 = length2;
                        spannableStringBuilder.removeSpan(obj3);
                    } else if ((obj3 instanceof wae) || ((obj3 instanceof StyleSpan) && ((StyleSpan) obj3).getStyle() == 1)) {
                        arrayList3 = arrayList5;
                        objArr = spans;
                        i10 = length2;
                        spannableStringBuilder.removeSpan(obj3);
                    } else {
                        if (obj3 instanceof yod) {
                            xod xodVar = ((yod) obj3).b;
                            arrayList3 = arrayList5;
                            if (xodVar.b() == an.o()) {
                                int spanStart = spannableStringBuilder.getSpanStart(obj3);
                                int spanEnd = spannableStringBuilder.getSpanEnd(obj3);
                                objArr = spans;
                                int spanFlags = spannableStringBuilder.getSpanFlags(obj3);
                                i10 = length2;
                                xod xodVar2 = new xod(xodVar);
                                xodVar2.a &= -2;
                                spannableStringBuilder.removeSpan(obj3);
                                if (xodVar2.a != 0) {
                                    spannableStringBuilder.setSpan(new yod(xodVar2, 0), spanStart, spanEnd, spanFlags);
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
                bqd bqdVar2 = this.b;
                i8 = i5;
                if (i8 < 0) {
                    i9 = 0;
                    spannableStringBuilder.setSpan(new yw4(i8, bqdVar2), 0, spannableStringBuilder.length(), 33);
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
                    charSequence2 = an.z1(spannableStringBuilder, arrayList4, bqdVar2);
                }
                charSequence2 = spannableStringBuilder;
                znVar.setText(F(t() != 15 ? Math.max(an.M(1.0f), (int) (an.M(19.0f) - znVar.getPaint().getFontSpacing())) : an.M(1.0f), znVar.getPaint(), o24.m(charSequence2, znVar.getPaint().getFontMetricsInt(), false, null, 0)));
                this.j0 = 1.0f;
                if (TextUtils.isEmpty(str)) {
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(str);
                    r6 = 0;
                    bqdVar = bqdVar2;
                    arrayList2 = arrayList9;
                    hh7.b(spannableStringBuilder3, arrayList2, false, true, false, false, 0);
                    charSequence3 = spannableStringBuilder3;
                    f = 1.0f;
                } else {
                    bqdVar = bqdVar2;
                    f = 1.0f;
                    Object obj4 = null;
                    arrayList2 = arrayList9;
                    if (!z || this.S.isEmpty()) {
                        charSequence3 = hh7Var.v;
                        r6 = obj4;
                        if (i8 >= 0) {
                            r6 = obj4;
                            if (!TextUtils.isEmpty(charSequence3)) {
                                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(charSequence3);
                                spannableStringBuilder4.setSpan(new yw4(i8, bqdVar), 0, spannableStringBuilder4.length(), 33);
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
                this.b0 = !isEmpty;
                if (!isEmpty && arrayList4 != null && !arrayList4.isEmpty() && (z1 = an.z1(charSequence3, arrayList4, bqdVar)) != null) {
                    charSequence3 = z1;
                }
                boolean z5 = this.b0;
                wh4Var = this.N;
                m = !z5 ? o24.m(charSequence3, wh4Var.getPaint().getFontMetricsInt(), false, r6, 0) : r6;
                if (this.b0 && !TextUtils.isEmpty(str) && arrayList2 != null && !arrayList2.isEmpty() && m.length() == str.length()) {
                    m = hh7.O5(m, arrayList2, wh4Var.getPaint().getFontMetricsInt(), false);
                }
                wh4Var.setAccentColor(this.g0);
                F = !this.b0 ? F(an.M(f), wh4Var.getPaint(), new SpannableStringBuilder(m)) : r6;
                boolean z6 = (!message.noforwards || wp7.w1(this.a).I2(E0)) ? z2 : false;
                wh4Var.W = false;
                wh4Var.a0 = false;
                wh4Var.e0 = 0;
                if (F != null) {
                    wh4Var.d0 = r6;
                    wh4Var.setText((CharSequence) r6);
                } else {
                    SpannableStringBuilder spannableStringBuilder5 = F instanceof SpannableStringBuilder ? (SpannableStringBuilder) F : new SpannableStringBuilder(F);
                    for (qo2 qo2Var : (qo2[]) spannableStringBuilder5.getSpans(0, spannableStringBuilder5.length(), qo2.class)) {
                        int spanStart2 = spannableStringBuilder5.getSpanStart(qo2Var);
                        int spanEnd2 = spannableStringBuilder5.getSpanEnd(qo2Var);
                        if (spanStart2 >= 0 && spanEnd2 > spanStart2) {
                            spannableStringBuilder5.setSpan(new sh4(qo2Var, spanStart2 == 0 ? z2 : false, (spanEnd2 >= spannableStringBuilder5.length() || spanEnd2 + 1 >= spannableStringBuilder5.length()) ? z2 : false, z6, wh4Var.getPaint()), spanStart2, spanEnd2, 33);
                        }
                    }
                    for (gi9 gi9Var : (gi9[]) spannableStringBuilder5.getSpans(0, spannableStringBuilder5.length(), gi9.class)) {
                        int spanStart3 = spannableStringBuilder5.getSpanStart(gi9Var);
                        int spanEnd3 = spannableStringBuilder5.getSpanEnd(gi9Var);
                        if (spanStart3 >= 0 && spanEnd3 > spanStart3) {
                            gi9Var.b = false;
                            spannableStringBuilder5.setSpan(new vh4(an.M(pwa.S0 - 2)), spanStart3, spanEnd3, 33);
                        }
                    }
                    wh4Var.d0 = spannableStringBuilder5;
                    wh4Var.f(spannableStringBuilder5);
                    wh4Var.requestLayout();
                }
                wh4Var.setAlpha(f);
            }
        }
        i2 = 0;
        l24[] l24VarArr2 = (l24[]) spannableStringBuilder2.getSpans(i2, spannableStringBuilder2.length(), l24.class);
        length = l24VarArr2.length;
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
        bqd bqdVar22 = this.b;
        i8 = i5;
        if (i8 < 0) {
        }
        if (arrayList4 != null) {
        }
        z2 = true;
        charSequence2 = spannableStringBuilder;
        znVar.setText(F(t() != 15 ? Math.max(an.M(1.0f), (int) (an.M(19.0f) - znVar.getPaint().getFontSpacing())) : an.M(1.0f), znVar.getPaint(), o24.m(charSequence2, znVar.getPaint().getFontMetricsInt(), false, null, 0)));
        this.j0 = 1.0f;
        if (TextUtils.isEmpty(str)) {
        }
        isEmpty = TextUtils.isEmpty(charSequence3);
        this.b0 = !isEmpty;
        if (!isEmpty) {
            charSequence3 = z1;
        }
        boolean z52 = this.b0;
        wh4Var = this.N;
        if (!z52) {
        }
        if (this.b0) {
            m = hh7.O5(m, arrayList2, wh4Var.getPaint().getFontMetricsInt(), false);
        }
        wh4Var.setAccentColor(this.g0);
        if (!this.b0) {
        }
        if (message.noforwards) {
        }
        wh4Var.W = false;
        wh4Var.a0 = false;
        wh4Var.e0 = 0;
        if (F != null) {
        }
        wh4Var.setAlpha(f);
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
        oh4 oh4Var;
        SpannableStringBuilder G;
        String G0;
        int i2 = this.I;
        String str = this.J;
        String B0 = (str == null || "?".equals(str) || (G0 = o6e.G0(str, null, null)) == null) ? null : o6e.B0(G0);
        String M0 = i2 == 1 ? oo6.M0(2131747820, null) : i2 == 2 ? B0 != null ? B0 : "" : null;
        boolean z2 = i2 == 1;
        oh4 oh4Var2 = this.y;
        if (oh4Var2.R != z2) {
            oh4Var2.R = z2;
            oh4Var2.invalidate();
        }
        oh4Var2.setText(M0 == null ? null : G(M0, oh4Var2.getPaint(), an.M(1.0f), 0));
        this.B0 = i2 != 2 ? 0.0f : 1.0f;
        oh4Var2.setVisibility(M0 == null ? 8 : 0);
        if (i2 == 1) {
            charSequence = oo6.M0(2131747821, null);
        } else {
            if (i2 == 2 || i2 == 3) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (i2 == 2) {
                    String str2 = this.J;
                    if (B0 == null) {
                        a0 = oo6.M0(2131747824, null);
                    } else {
                        boolean[] zArr = new boolean[1];
                        String G02 = o6e.G0(str2, null, zArr);
                        a0 = (!zArr[0] || G02 == null) ? oo6.a0(null, null, 2131747822, B0) : oo6.a0(null, null, 2131747823, G02);
                    }
                    spannableStringBuilder.append((CharSequence) a0);
                    spannableStringBuilder.append((CharSequence) " ");
                }
                String M02 = oo6.M0(i2 == 2 ? 2131744890 : 2131747839, null);
                int length = spannableStringBuilder.length();
                spannableStringBuilder.append((CharSequence) M02);
                int u0 = i2 == 3 ? fqd.u0(fqd.D6, this.b) : 0;
                spannableStringBuilder.setSpan(new t51(this, (byte) 5), length, spannableStringBuilder.length(), 33);
                i = u0;
                charSequence = spannableStringBuilder;
                z = i2 == 1;
                oh4Var = this.H;
                if (oh4Var.R != z) {
                    oh4Var.R = z;
                    oh4Var.invalidate();
                }
                G = charSequence != null ? G(charSequence, oh4Var.getPaint(), 0.0f, i) : null;
                if (i != 0 && g09.B(G)) {
                    for (ClickableSpan clickableSpan : (ClickableSpan[]) G.getSpans(0, G.length(), ClickableSpan.class)) {
                        G.setSpan(clickableSpan, 0, G.getSpanEnd(clickableSpan), 33);
                    }
                }
                if (!TextUtils.equals(oh4Var.getText(), G != null ? G : "")) {
                    oh4Var.b.e(false);
                }
                oh4Var.setText(G);
                oh4Var.setVisibility(charSequence == null ? 8 : 0);
            }
            charSequence = null;
        }
        i = 0;
        if (i2 == 1) {
        }
        oh4Var = this.H;
        if (oh4Var.R != z) {
        }
        if (charSequence != null) {
        }
        if (i != 0) {
            while (r5 < r4) {
            }
        }
        if (!TextUtils.equals(oh4Var.getText(), G != null ? G : "")) {
        }
        oh4Var.setText(G);
        oh4Var.setVisibility(charSequence == null ? 8 : 0);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateDefaultLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    public ArrayList<hh7> getMedia() {
        return this.S;
    }

    public hh7 getMessage() {
        return this.U;
    }

    public int getMorphHeight() {
        return Math.round(an.Y1(this.h0, this.k0, this.l0));
    }

    public float getProgress() {
        return this.h0;
    }

    public float getShowMoreBottom() {
        TextView textView = this.x;
        return (textView.getScaleY() * textView.getMeasuredHeight()) + textView.getY();
    }

    public final boolean h(hh7 hh7Var) {
        if (!hh7.X4(hh7Var.k) || hh7Var.s4()) {
            return false;
        }
        boolean z = pwa.a;
        if (!gl6.e(1024) || hh7Var.J3() || hh7Var.C2()) {
            return false;
        }
        if (hh7Var.z0 || hh7Var.y0) {
            return true;
        }
        return hh7Var.B() && bx3.q(this.a).d(hh7Var);
    }

    public final void i() {
        ValueAnimator valueAnimator = this.q0;
        if (valueAnimator != null) {
            this.q0 = null;
            valueAnimator.cancel();
        }
        this.p0 = 1.0f;
        this.A0 = false;
        this.D0 = false;
        w();
    }

    public final void j(Canvas canvas) {
        if (!this.f0 || this.T0) {
            return;
        }
        float Y1 = an.Y1(this.h0, an.M(14.0f), l());
        if (oo6.a0) {
            canvas.drawLine(0.0f, getHeight() - 1, getWidth() - Y1, getHeight() - 1, fqd.h0);
        } else {
            canvas.drawLine(Y1, getHeight() - 1, getWidth(), getHeight() - 1, fqd.h0);
        }
    }

    public final void k(Canvas canvas) {
        if (this.p0 < 1.0f) {
            for (kh4 kh4Var : this.F0) {
                if (kh4Var != null) {
                    Paint paint = kh4Var.d;
                    Bitmap bitmap = kh4Var.b;
                    View view = kh4Var.a;
                    if (kh4Var.e > 0.0f && !bitmap.isRecycled()) {
                        canvas.save();
                        canvas.translate(view.getLeft(), view.getTop());
                        canvas.concat(view.getMatrix());
                        paint.setAlpha((int) (Math.min(1.0f, kh4Var.e) * 255.0f));
                        if (kh4Var.c) {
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
        float f = this.p0;
        if (f >= 1.0f || this.F0[i] == null) {
            return 1.0f;
        }
        return f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        D(false);
        if (this.c0) {
            C();
        }
        this.d.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        i();
        an.r(this.R0);
        this.d.b();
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
        oh4 oh4Var;
        float f3;
        float A;
        kh4 kh4Var;
        kh4 kh4Var2;
        int i5;
        kh4 kh4Var3;
        kh4 kh4Var4;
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
        float x;
        boolean z5;
        int measuredWidth = getMeasuredWidth();
        float f6 = this.h0;
        boolean z6 = oo6.a0;
        int round = Math.round(((((pwa.S0 * 2.0f) + 13.0f) / 3.0f) * 16.0f) / 15.0f);
        int i11 = pwa.S0 + 20;
        float f7 = round;
        int M3 = an.M(f7);
        View view = this.r;
        int measuredHeight = view.getMeasuredHeight();
        TextView textView = this.n;
        float max = (Math.max(M3, Math.max(measuredHeight, Math.round(textView.getMeasuredHeight() * 0.8666667f))) / 2.0f) + an.M(10.0f);
        float M4 = an.M(12.0f);
        int M5 = an.M(20.0f);
        int measuredHeight2 = textView.getMeasuredHeight();
        int measuredHeight3 = view.getMeasuredHeight();
        View view2 = this.s;
        float V1 = an.V1(max, (Math.max(M5, Math.max(measuredHeight2, Math.max(measuredHeight3, view2.getMeasuredHeight()))) / 2.0f) + M4, f6);
        float f8 = i11;
        int M6 = an.M(f8) / 2;
        vg0 vg0Var = this.c;
        vg0Var.setRoundRadius(M6);
        r(vg0Var, an.M(14.0f), an.V1(max - (an.M(f7) / 2.0f), an.M(12.0f), f6), an.V1(f7, f8, f6) / f8);
        float V12 = an.V1(0.8666667f, 1.0f, this.h0);
        float measuredWidth2 = textView.getMeasuredWidth() * V12;
        int M7 = an.M(round + 20);
        int l = l();
        textView.setTextColor(fr2.f(f6, fqd.u0(fqd.A6, this.b), this.g0));
        float Y1 = an.Y1(f6, M7, l);
        r(textView, Y1, V1 - ((textView.getMeasuredHeight() * V12) / 2.0f), V12);
        float m = m(2);
        if (this.D0) {
            float f9 = this.p0;
            if (f9 < 1.0f) {
                f2 = an.V1(0.6f, 1.0f, f9);
                f = u(this.p0, 0.0f, 0.6f);
                oh4Var = this.y;
                int measuredHeight4 = oh4Var.getMeasuredHeight();
                int measuredWidth3 = oh4Var.getMeasuredWidth();
                r(oh4Var, Y1 + measuredWidth2 + an.M(6.0f), V1 - ((measuredHeight4 * f2) / 2.0f), f2);
                if (this.p0 >= 1.0f) {
                    f3 = V1;
                    int ceil = (int) Math.ceil(Math.max(0.0f, this.y0 - an.M(6.0f)) / f2);
                    boolean z7 = oo6.a0;
                    Rect rect = this.E0;
                    if (z7) {
                        rect.set(measuredWidth3 - ceil, 0, measuredWidth3, measuredHeight4);
                    } else {
                        rect.set(0, 0, ceil, measuredHeight4);
                    }
                    oh4Var.setClipBounds(rect);
                } else {
                    f3 = V1;
                    if (oh4Var.getClipBounds() != null) {
                        oh4Var.setClipBounds(null);
                    }
                }
                float u = 1.0f - u(f6, 0.0f, 0.5f);
                oh4Var.setAlpha(f * u);
                A = A(this.C0, this.B0);
                if (oh4Var.W != A) {
                    oh4Var.W = A;
                    oh4Var.f();
                }
                kh4[] kh4VarArr = this.F0;
                kh4Var = kh4VarArr[2];
                if (kh4Var != null) {
                    kh4Var.e = (1.0f - this.p0) * u;
                }
                float V13 = an.V1(M7 + measuredWidth2 + an.M(6.0f) + this.y0, (measuredWidth - an.M(14.0f)) - view.getMeasuredWidth(), f6);
                float measuredHeight5 = f3 - (view.getMeasuredHeight() / 2.0f);
                r(view, V13, measuredHeight5, 1.0f);
                float V14 = an.V1(0.7f, 1.0f, f6);
                r(view2, (V13 - an.M(10.0f)) - view2.getMeasuredWidth(), ((view.getMeasuredHeight() - view2.getMeasuredHeight()) / 2.0f) + measuredHeight5, 1.0f);
                view2.setPivotX(!oo6.a0 ? 0.0f : view2.getMeasuredWidth());
                view2.setPivotY(view2.getMeasuredHeight() / 2.0f);
                view2.setScaleX(V14);
                view2.setScaleY(V14);
                view2.setAlpha(f6);
                float Y12 = an.Y1(f6, an.M(14.0f), l);
                float Y13 = an.Y1(f6, this.m0, this.n0);
                float u2 = u(f6, 0.0f, 0.6f);
                float u3 = u(f6, 0.3f, 1.0f);
                float V15 = an.V1(1.0f, pwa.S0 / t(), f6);
                View view3 = this.w;
                r(view3, Y12, Y13, V15);
                view3.setVisibility(u2 >= 1.0f ? 0 : 4);
                float f10 = 1.0f - u2;
                view3.setAlpha(m(0) * this.j0 * f10);
                kh4Var2 = kh4VarArr[0];
                if (kh4Var2 != null) {
                    kh4Var2.e = (1.0f - this.p0) * this.j0 * f10;
                }
                float V16 = an.V1(t() / pwa.S0, 1.0f, f6);
                float Y14 = an.Y1(f6, this.m0, this.o0);
                i5 = 3;
                float m2 = m(3);
                if (this.A0) {
                    float f11 = this.p0;
                    if (f11 < 1.0f) {
                        Y14 = dd9.d(this.z0, this.x0, V16, Y14);
                        m2 = u(f11, 0.2f, 1.0f);
                    }
                }
                View view4 = this.H;
                r(view4, Y12, Y14, V16);
                view4.setAlpha(m2 * u3);
                kh4Var3 = kh4VarArr[3];
                if (kh4Var3 != null) {
                    kh4Var3.e = (1.0f - this.p0) * u3;
                }
                View view5 = this.M;
                r(view5, Y12, Y13, V16);
                wh4 wh4Var = this.N;
                wh4Var.layout(0, 0, wh4Var.getMeasuredWidth(), wh4Var.getMeasuredHeight());
                view5.setAlpha(m(1) * u3);
                kh4Var4 = kh4VarArr[1];
                if (kh4Var4 != null) {
                    kh4Var4.e = (1.0f - this.p0) * u3;
                }
                view5.setVisibility((this.b0 || u3 <= 0.0f) ? 4 : 0);
                boolean z8 = this.H0 >= this.G0;
                f4 = 4.0f;
                float M8 = ((an.M(4.0f) + view5.getMeasuredHeight()) * V16) + Y13;
                View view6 = this.x;
                r(view6, Y12, M8, 1.0f);
                float f12 = !z8 ? (1.0f - this.i0) * u3 : 0.0f;
                view6.setAlpha(f12);
                view6.setVisibility(f12 <= 0.0f ? 0 : 4);
                int measuredHeight6 = view5.getMeasuredHeight() + (!z8 ? Math.round((1.0f - this.i0) * (an.M(4.0f) + Math.max(an.M(20.0f), view6.getMeasuredHeight()))) : 0);
                z2 = this.b0;
                int i12 = this.n0;
                f5 = 8.0f;
                if (z2) {
                    M = an.M(4.0f);
                } else {
                    i12 += measuredHeight6;
                    M = an.M(8.0f);
                }
                int i13 = M + i12;
                gh4 gh4Var = this.O;
                gh4Var.layout(0, i13, measuredWidth, gh4Var.getMeasuredHeight() + i13);
                z3 = f6 <= 0.0f && !this.S.isEmpty();
                gh4Var.setVisibility(z3 ? 0 : 4);
                if (z3) {
                    q();
                }
                i6 = 0;
                while (true) {
                    ArrayList arrayList = this.Q;
                    size = arrayList.size();
                    textViewArr = this.f;
                    if (i6 < size) {
                        break;
                    }
                    ArrayList arrayList2 = this.R;
                    hh4 hh4Var = (hh4) arrayList2.get(i6);
                    float f13 = f5;
                    boolean z9 = i6 < this.e0 && p(i6);
                    float f14 = f4;
                    if (i6 < this.e0 && i6 < textViewArr.length) {
                        boolean[] zArr = this.h;
                        if (z9 != zArr[i6]) {
                            zArr[i6] = z9;
                            if (z9) {
                                z5 = false;
                                if (hh4Var.b) {
                                    hh4Var.c(false, false);
                                    hh4Var.c(true, true);
                                }
                            } else {
                                ((hh4) textViewArr[i6]).a(hh4Var);
                                z5 = false;
                                ((hh4) textViewArr[i6]).c(false, true);
                                hh4Var.c(false, false);
                            }
                            if (!this.S0 && i6 >= this.e0) {
                                hh4Var.c(z5, true);
                            }
                            ((vg0) arrayList.get(i6)).setAlpha(i6 >= this.e0 ? p(i6) ? 1.0f : 0.0f : f6);
                            ((TextView) arrayList2.get(i6)).setAlpha(i6 >= this.e0 ? p(i6) ? 1.0f : 0.0f : f6);
                            i6++;
                            f5 = f13;
                            f4 = f14;
                        }
                    }
                    z5 = false;
                    if (!this.S0) {
                        hh4Var.c(z5, true);
                    }
                    ((vg0) arrayList.get(i6)).setAlpha(i6 >= this.e0 ? p(i6) ? 1.0f : 0.0f : f6);
                    ((TextView) arrayList2.get(i6)).setAlpha(i6 >= this.e0 ? p(i6) ? 1.0f : 0.0f : f6);
                    i6++;
                    f5 = f13;
                    f4 = f14;
                }
                float f15 = f5;
                float f16 = f4;
                z4 = f6 <= 0.0f || this.e0 < 3;
                if (z4 != this.d0) {
                    this.d0 = z4;
                    b(z4);
                }
                jh4[] jh4VarArr = this.e;
                if (f6 > 0.0f) {
                    for (int i14 = 0; i14 < this.e0; i14++) {
                        jh4VarArr[i14].setRoundRadius(Math.round(an.Y1(f6, an.M(f15), an.M(10.0f))));
                    }
                }
                if (z6) {
                    i7 = 2;
                    M2 = (measuredWidth - an.M(11.0f)) - (this.e0 == 2 ? an.M(100.0f) : an.M(72.0f));
                } else {
                    M2 = an.M(11.0f);
                    i7 = 2;
                }
                int M9 = an.M(10.0f);
                int M10 = an.M(72.0f);
                int E = g09.E(2.0f, an.M(72.0f), i7);
                i8 = 0;
                while (true) {
                    i9 = this.e0;
                    if (i8 < i9) {
                        break;
                    }
                    float f17 = M9;
                    if (i9 >= i5) {
                        x = i8 == 0 ? M2 : (M2 + M10) - E;
                        if (i8 == 2) {
                            f17 = (M9 + M10) - E;
                        }
                    } else {
                        x = dd9.x(52.0f, i8, M2);
                    }
                    if (f6 > 0.0f && i8 < this.K0.length) {
                        x = an.V1(x, (n() + this.K0[i8]) - gh4Var.getScrollX(), f6);
                        f17 = an.V1(f17, i13, f6);
                    }
                    jh4 jh4Var = jh4VarArr[i8];
                    int round2 = Math.round(x);
                    int round3 = Math.round(f17);
                    int i15 = M2;
                    jh4Var.layout(round2, round3, jh4Var.getMeasuredWidth() + round2, jh4Var.getMeasuredHeight() + round3);
                    jh4Var.setAlpha(p(i8) ? 0.0f : 1.0f);
                    float u4 = u(f6, 0.2f, 1.0f);
                    if (jh4Var.N != u4) {
                        jh4Var.N = u4;
                        if (jh4Var.K) {
                            jh4Var.invalidate();
                        }
                    }
                    i8++;
                    M2 = i15;
                    i5 = 3;
                }
                float Y15 = an.Y1(f6, an.M(f16), an.M(6.0f));
                i10 = 0;
                while (i10 < textViewArr.length) {
                    TextView textView2 = textViewArr[i10];
                    jh4 jh4Var2 = jh4VarArr[i10];
                    int round4 = Math.round(jh4Var2.getRight() - Y15);
                    int round5 = Math.round(jh4Var2.getBottom() - Y15);
                    textView2.layout(round4 - textView2.getMeasuredWidth(), round5 - an.M(16.0f), round4, round5);
                    textView2.setAlpha((i10 >= this.e0 || p(i10)) ? 0.0f : this.e0 <= 2 ? 1.0f : u(f6, 0.4f, 1.0f));
                    i10++;
                }
            }
        }
        f = m;
        f2 = 1.0f;
        oh4Var = this.y;
        int measuredHeight42 = oh4Var.getMeasuredHeight();
        int measuredWidth32 = oh4Var.getMeasuredWidth();
        r(oh4Var, Y1 + measuredWidth2 + an.M(6.0f), V1 - ((measuredHeight42 * f2) / 2.0f), f2);
        if (this.p0 >= 1.0f) {
        }
        float u5 = 1.0f - u(f6, 0.0f, 0.5f);
        oh4Var.setAlpha(f * u5);
        A = A(this.C0, this.B0);
        if (oh4Var.W != A) {
        }
        kh4[] kh4VarArr2 = this.F0;
        kh4Var = kh4VarArr2[2];
        if (kh4Var != null) {
        }
        float V132 = an.V1(M7 + measuredWidth2 + an.M(6.0f) + this.y0, (measuredWidth - an.M(14.0f)) - view.getMeasuredWidth(), f6);
        float measuredHeight52 = f3 - (view.getMeasuredHeight() / 2.0f);
        r(view, V132, measuredHeight52, 1.0f);
        float V142 = an.V1(0.7f, 1.0f, f6);
        r(view2, (V132 - an.M(10.0f)) - view2.getMeasuredWidth(), ((view.getMeasuredHeight() - view2.getMeasuredHeight()) / 2.0f) + measuredHeight52, 1.0f);
        view2.setPivotX(!oo6.a0 ? 0.0f : view2.getMeasuredWidth());
        view2.setPivotY(view2.getMeasuredHeight() / 2.0f);
        view2.setScaleX(V142);
        view2.setScaleY(V142);
        view2.setAlpha(f6);
        float Y122 = an.Y1(f6, an.M(14.0f), l);
        float Y132 = an.Y1(f6, this.m0, this.n0);
        float u22 = u(f6, 0.0f, 0.6f);
        float u32 = u(f6, 0.3f, 1.0f);
        float V152 = an.V1(1.0f, pwa.S0 / t(), f6);
        View view32 = this.w;
        r(view32, Y122, Y132, V152);
        view32.setVisibility(u22 >= 1.0f ? 0 : 4);
        float f102 = 1.0f - u22;
        view32.setAlpha(m(0) * this.j0 * f102);
        kh4Var2 = kh4VarArr2[0];
        if (kh4Var2 != null) {
        }
        float V162 = an.V1(t() / pwa.S0, 1.0f, f6);
        float Y142 = an.Y1(f6, this.m0, this.o0);
        i5 = 3;
        float m22 = m(3);
        if (this.A0) {
        }
        View view42 = this.H;
        r(view42, Y122, Y142, V162);
        view42.setAlpha(m22 * u32);
        kh4Var3 = kh4VarArr2[3];
        if (kh4Var3 != null) {
        }
        View view52 = this.M;
        r(view52, Y122, Y132, V162);
        wh4 wh4Var2 = this.N;
        wh4Var2.layout(0, 0, wh4Var2.getMeasuredWidth(), wh4Var2.getMeasuredHeight());
        view52.setAlpha(m(1) * u32);
        kh4Var4 = kh4VarArr2[1];
        if (kh4Var4 != null) {
        }
        view52.setVisibility((this.b0 || u32 <= 0.0f) ? 4 : 0);
        if (this.H0 >= this.G0) {
        }
        f4 = 4.0f;
        float M82 = ((an.M(4.0f) + view52.getMeasuredHeight()) * V162) + Y132;
        View view62 = this.x;
        r(view62, Y122, M82, 1.0f);
        if (!z8) {
        }
        view62.setAlpha(f12);
        view62.setVisibility(f12 <= 0.0f ? 0 : 4);
        int measuredHeight62 = view52.getMeasuredHeight() + (!z8 ? Math.round((1.0f - this.i0) * (an.M(4.0f) + Math.max(an.M(20.0f), view62.getMeasuredHeight()))) : 0);
        z2 = this.b0;
        int i122 = this.n0;
        f5 = 8.0f;
        if (z2) {
        }
        int i132 = M + i122;
        gh4 gh4Var2 = this.O;
        gh4Var2.layout(0, i132, measuredWidth, gh4Var2.getMeasuredHeight() + i132);
        if (f6 <= 0.0f) {
        }
        gh4Var2.setVisibility(z3 ? 0 : 4);
        if (z3) {
        }
        i6 = 0;
        while (true) {
            ArrayList arrayList3 = this.Q;
            size = arrayList3.size();
            textViewArr = this.f;
            if (i6 < size) {
            }
            ((TextView) arrayList2.get(i6)).setAlpha(i6 >= this.e0 ? p(i6) ? 1.0f : 0.0f : f6);
            i6++;
            f5 = f13;
            f4 = f14;
        }
        float f152 = f5;
        float f162 = f4;
        if (f6 <= 0.0f) {
        }
        if (z4 != this.d0) {
        }
        jh4[] jh4VarArr2 = this.e;
        if (f6 > 0.0f) {
        }
        if (z6) {
        }
        int M92 = an.M(10.0f);
        int M102 = an.M(72.0f);
        int E2 = g09.E(2.0f, an.M(72.0f), i7);
        i8 = 0;
        while (true) {
            i9 = this.e0;
            if (i8 < i9) {
            }
            i8++;
            M2 = i15;
            i5 = 3;
        }
        float Y152 = an.Y1(f6, an.M(f162), an.M(6.0f));
        i10 = 0;
        while (i10 < textViewArr.length) {
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        int size = View.MeasureSpec.getSize(i);
        float f = this.h0;
        int M2 = size - (this.a0 ? (this.e0 == 2 ? an.M(100.0f) : an.M(72.0f)) + an.M(40.0f) : an.M(25.0f));
        int l = (size - l()) - an.M(14.0f);
        TextView textView = this.r;
        int ceil = (int) Math.ceil(g09.e(textView, textView.getPaint()));
        TextView textView2 = this.s;
        textView2.measure(0, 0);
        textView.measure(0, 0);
        int M3 = textView2.getVisibility() == 8 ? 0 : an.M(10.0f) + textView2.getMeasuredWidth();
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(an.M(140.0f), TLObject.FLAG_31);
        oh4 oh4Var = this.y;
        oh4Var.measure(makeMeasureSpec, 0);
        this.y0 = A(this.u0, oh4Var.getVisibility() == 8 ? 0.0f : an.M(6.0f) + oh4Var.getMeasuredWidth());
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.max(0, (int) (an.Y1(f, cz6.z(Math.round(((((pwa.S0 * 2.0f) + 13.0f) / 3.0f) * 16.0f) / 15.0f) + 12, M2, ceil) - Math.round(this.y0), ((l - ceil) - M3) - an.M(8.0f)) / an.V1(0.8666667f, 1.0f, this.h0))), TLObject.FLAG_31);
        TextView textView3 = this.n;
        textView3.measure(makeMeasureSpec2, 0);
        this.m0 = an.M(5.0f) + an.M(10.0f) + Math.max(an.M(Math.round(((((pwa.S0 * 2.0f) + 13.0f) / 3.0f) * 16.0f) / 15.0f)), Math.max(textView.getMeasuredHeight(), Math.round(textView3.getMeasuredHeight() * 0.8666667f)));
        this.n0 = an.M(4.0f) + an.M(12.0f) + Math.max(an.M(20.0f), Math.max(textView3.getMeasuredHeight(), Math.max(textView.getMeasuredHeight(), textView2.getMeasuredHeight())));
        int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(l, TLObject.FLAG_31);
        oh4 oh4Var2 = this.H;
        oh4Var2.measure(makeMeasureSpec3, 0);
        float M4 = oh4Var2.getVisibility() == 8 ? 0.0f : an.M(6.0f) + oh4Var2.getMeasuredHeight();
        this.z0 = M4;
        float A = A(this.t0, M4);
        this.x0 = A;
        int i3 = this.n0;
        this.o0 = i3;
        this.n0 = Math.round(A) + i3;
        int i4 = TLObject.FLAG_30;
        this.w.measure(View.MeasureSpec.makeMeasureSpec(M2, TLObject.FLAG_30), 0);
        this.v0 = A(this.r0, r12.getMeasuredHeight());
        int E = g09.E(2.0f, an.M(72.0f), 2);
        this.k0 = Math.max(an.M(11.0f) + Math.round(this.v0) + this.m0, this.a0 ? an.M(94.0f) : 0);
        int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(l, TLObject.FLAG_30);
        wh4 wh4Var = this.N;
        wh4Var.measure(makeMeasureSpec4, 0);
        this.G0 = this.b0 ? wh4Var.getMeasuredHeight() : 0;
        Layout layout = wh4Var.getLayout();
        int lineBottom = (layout == null || layout.getLineCount() <= 10) ? this.G0 : layout.getLineBottom(9);
        this.H0 = lineBottom;
        boolean z = lineBottom < this.G0;
        float A2 = A(this.s0, Math.round(an.Y1(this.i0, lineBottom, r13)));
        this.w0 = A2;
        int round = Math.round(A2);
        this.M.measure(View.MeasureSpec.makeMeasureSpec(l, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(round, TLObject.FLAG_30));
        this.x.measure(0, 0);
        int round2 = z ? Math.round((1.0f - this.i0) * (an.M(4.0f) + Math.max(an.M(20.0f), r9.getMeasuredHeight()))) : 0;
        ArrayList arrayList = this.S;
        int size2 = arrayList.size();
        if (this.K0.length != size2) {
            this.K0 = new int[size2];
            this.L0 = new int[size2];
        }
        if (size2 == 0) {
            this.I0 = 0;
        } else if (size2 == 1) {
            float c = c((hh7) arrayList.get(0));
            float f2 = l;
            float min = Math.min(f2 / c, Math.min(an.M(420.0f), 1.25f * f2));
            this.L0[0] = (int) Math.min(f2, c * min);
            this.I0 = (int) Math.max(min, an.M(120.0f));
        } else {
            float f3 = l;
            this.I0 = (int) Math.min(an.M(220.0f), 0.75f * f3);
            int i5 = 0;
            int i6 = 0;
            while (i5 < size2) {
                float c2 = c((hh7) arrayList.get(i5));
                this.K0[i5] = i6;
                int[] iArr = this.L0;
                float f4 = this.I0;
                iArr[i5] = (int) Math.min(f3, Math.max(f4 * 0.5f, Math.min(f4 * 1.6f, f4 * c2)));
                i6 = dd9.v(4.0f, this.L0[i5], i6);
                i5++;
                i4 = TLObject.FLAG_30;
            }
        }
        int i7 = i4;
        this.O.measure(View.MeasureSpec.makeMeasureSpec(size, i7), View.MeasureSpec.makeMeasureSpec(this.I0, i7));
        int i8 = this.n0;
        boolean z2 = this.b0;
        int i9 = (z2 ? round + round2 : 0) + i8;
        if (this.I0 > 0) {
            int i10 = round + round2;
            if (z2) {
                i8 += i10;
                M = an.M(8.0f);
            } else {
                M = an.M(4.0f);
            }
            i9 = M + i8 + this.I0;
        }
        this.l0 = cz6.d(12.0f, i9, an.M(pwa.S0 + 44));
        int M5 = an.M(pwa.S0 + 20);
        this.c.measure(View.MeasureSpec.makeMeasureSpec(M5, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(M5, TLObject.FLAG_30));
        int i11 = 0;
        while (true) {
            jh4[] jh4VarArr = this.e;
            if (i11 >= jh4VarArr.length) {
                break;
            }
            int i12 = this.e0;
            int M6 = i12 >= 3 ? E : i12 == 2 ? an.M(48.0f) : an.M(72.0f);
            int M7 = (this.e0 < 3 || i11 <= 0) ? an.M(72.0f) : E;
            if (i11 < this.e0) {
                if (i11 < this.L0.length && f > 0.0f) {
                    M6 = Math.round(an.Y1(f, M6, r8[i11]));
                    M7 = Math.round(an.Y1(f, M7, this.I0));
                }
            }
            jh4VarArr[i11].measure(View.MeasureSpec.makeMeasureSpec(M6, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(M7, TLObject.FLAG_30));
            i11++;
        }
        for (TextView textView4 : this.f) {
            textView4.measure(View.MeasureSpec.makeMeasureSpec(this.e0 == 2 ? an.M(40.0f) : an.M(64.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(16.0f), TLObject.FLAG_30));
        }
        setMeasuredDimension(size, Math.round(an.Y1(f, this.k0, this.l0)));
    }

    public final boolean p(int i) {
        if (this.h0 < 1.0f) {
            return false;
        }
        ArrayList arrayList = this.Q;
        return i < arrayList.size() && ((vg0) arrayList.get(i)).getImageReceiver().B();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    public final void q() {
        if (this.c0) {
            return;
        }
        ArrayList arrayList = this.S;
        if (arrayList.isEmpty()) {
            return;
        }
        ?? r2 = 1;
        this.c0 = true;
        if (this.M0.length != arrayList.size()) {
            this.M0 = new String[arrayList.size()];
        }
        boolean z = false;
        int i = 0;
        while (i < arrayList.size()) {
            String[] strArr = this.M0;
            Point point = an.q;
            int min = (int) (Math.min(point.x, point.y) / an.p);
            strArr[i] = min + "_" + ((int) (min * 1.34f));
            hh7 hh7Var = (hh7) arrayList.get(i);
            boolean h = h(hh7Var);
            ArrayList arrayList2 = this.Q;
            if (h) {
                vg0 vg0Var = (vg0) arrayList2.get(i);
                String str = this.M0[i];
                boolean z2 = this.h0 >= 1.0f ? r2 : z;
                TLRPC.Document I0 = hh7Var.I0();
                mz5 mz5Var = null;
                TLRPC.PhotoSize y = gk4.y(I0.thumbs, an.b1(z), z, null, r2);
                TLRPC.PhotoSize y2 = gk4.y(I0.thumbs, 40, z, null, z);
                ImageReceiver imageReceiver = vg0Var.getImageReceiver();
                imageReceiver.A0 = r2;
                imageReceiver.x0 = z2;
                imageReceiver.L(r2);
                mz5 b = mz5.b(I0);
                mz5 c = mz5.c(y, I0);
                if (y2 != null && y2 != y) {
                    mz5Var = mz5.c(y2, I0);
                }
                imageReceiver.X(b, "g", c, str, mz5Var, jl4.q(str, "_b"), hh7Var.I1, I0.size, null, hh7Var, 0);
                if (z2) {
                    imageReceiver.v0(false);
                }
            } else {
                y((vg0) arrayList2.get(i), hh7Var, an.b1(z), false, this.M0[i], false);
            }
            i++;
            r2 = 1;
            z = false;
        }
        for (int i2 = 0; i2 < this.e0 && i2 < arrayList.size(); i2++) {
            y(this.e[i2], (hh7) arrayList.get(i2), an.b1(false), false, this.M0[i2], true);
        }
        this.S0 = this.h0 >= 1.0f;
        C();
    }

    public final void r(View view, float f, float f2, float f3) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        view.setPivotX(oo6.a0 ? measuredWidth : 0.0f);
        view.setPivotY(0.0f);
        view.setScaleX(f3);
        view.setScaleY(f3);
        if (oo6.a0) {
            f = (getMeasuredWidth() - f) - measuredWidth;
        }
        int floor = (int) Math.floor(f);
        int floor2 = (int) Math.floor(f2);
        view.layout(floor, floor2, measuredWidth + floor, measuredHeight + floor2);
        view.setTranslationX(f - floor);
        view.setTranslationY(f2 - floor2);
    }

    public void setHost(lh4 lh4Var) {
        this.T = lh4Var;
    }

    public void setMessage(hh7 hh7Var) {
        x(hh7Var, null);
    }

    @Override // v66
    public void setScrimHidden(boolean z) {
        if (this.U0 != z) {
            this.U0 = z;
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
        lh4 lh4Var;
        boolean z;
        TLRPC.Message message = this.U.k;
        lh4 lh4Var2 = this.T;
        if (lh4Var2 != null) {
            f08 f08Var = (f08) lh4Var2;
            if (f08Var.q3 == 0) {
                i = f08Var.F3.u0.k(message);
                this.I = i;
                lh4Var = this.T;
                String str = null;
                if (lh4Var != null) {
                    hh7 hh7Var = this.U;
                    f08 f08Var2 = (f08) lh4Var;
                    if (f08Var2.q3 == 0) {
                        str = f08Var2.F3.u0.j(hh7Var.k);
                    }
                }
                this.J = str;
                z = (this.I == 2 || message.translatedText == null || TextUtils.isEmpty(message.message) || TextUtils.isEmpty(message.translatedText.text)) ? false : true;
                this.K = z;
                if (z && this.I == 2) {
                    this.I = 0;
                    return;
                }
            }
        }
        i = 0;
        this.I = i;
        lh4Var = this.T;
        String str2 = null;
        if (lh4Var != null) {
        }
        this.J = str2;
        if (this.I == 2) {
        }
        this.K = z;
        if (z) {
        }
    }

    public final void w() {
        int i = 0;
        while (true) {
            kh4[] kh4VarArr = this.F0;
            if (i >= kh4VarArr.length) {
                return;
            }
            kh4 kh4Var = kh4VarArr[i];
            if (kh4Var != null) {
                kh4Var.b.recycle();
            }
            kh4VarArr[i] = null;
            i++;
        }
    }

    public final void x(hh7 hh7Var, ArrayList arrayList) {
        String str;
        int i;
        int e;
        CharSequence charSequence;
        TextView[] textViewArr;
        jh4[] jh4VarArr;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int i2;
        ArrayList arrayList4 = arrayList;
        a();
        this.U = hh7Var;
        TLRPC.Message message = hh7Var.k;
        long E0 = hh7.E0(message);
        int i3 = this.a;
        TLObject O0 = E0 < 0 ? wp7.w1(i3).O0(Long.valueOf(-E0)) : wp7.w1(i3).b2(Long.valueOf(E0));
        je0 je0Var = new je0((bqd) null);
        if (O0 instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) O0;
            je0Var.p(chat);
            str = chat.title;
            i = xg2.F(chat);
        } else if (O0 instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) O0;
            je0Var.q(user);
            str = nee.r(user);
            i = nee.f(user);
        } else {
            str = "";
            i = 0;
        }
        bqd bqdVar = this.b;
        if (i < 7) {
            e = fqd.u0(fqd.l8[i], bqdVar);
        } else {
            np7 np7Var = wp7.w1(i3).K3;
            mp7 d = np7Var != null ? np7Var.d(i) : null;
            e = d != null ? d.e(0, bqdVar) : fqd.u0(fqd.l8[0], bqdVar);
        }
        this.g0 = e;
        this.c.g(O0, je0Var);
        long c = cm3.c(O0);
        TextView textView = this.n;
        nn nnVar = this.d;
        if (c != 0) {
            nnVar.j(c, false);
            nnVar.k(Integer.valueOf(fqd.u0(fqd.t9, bqdVar)));
            textView.setCompoundDrawables(nnVar, null, null, null);
        } else {
            nnVar.g(null, false);
            textView.setCompoundDrawables(null, null, null, null);
        }
        ArrayList arrayList5 = hh7Var.b2;
        if (arrayList5 == null || arrayList5.isEmpty() || (charSequence = an.z1(str, arrayList5, bqdVar)) == null) {
            charSequence = str;
        }
        textView.setText(o24.m(charSequence, textView.getPaint().getFontMetricsInt(), false, null, 0));
        long j = message.date;
        long currentTimeMillis = (System.currentTimeMillis() / 1000) - j;
        String P = (currentTimeMillis < 3600 || currentTimeMillis >= 86400) ? oo6.P(j) : oo6.G((int) (currentTimeMillis / 3600), "ShortHoursAgo", new Object[0]);
        TextView textView2 = this.r;
        textView2.setText(P);
        int i4 = message.views;
        String S = i4 > 0 ? oo6.S(null, i4) : null;
        TextView textView3 = this.s;
        textView3.setText(S);
        textView3.setVisibility(message.views > 0 ? 0 : 8);
        this.W = arrayList4;
        boolean z = true;
        if (arrayList4 == null || arrayList4.size() <= 1) {
            arrayList4 = new ArrayList(1);
            arrayList4.add(hh7Var);
        }
        this.V = arrayList4;
        ArrayList arrayList6 = this.S;
        arrayList6.clear();
        int size = arrayList4.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList4.get(i5);
            i5++;
            hh7 hh7Var2 = (hh7) obj;
            if (o(hh7Var2)) {
                arrayList6.add(hh7Var2);
            }
        }
        i();
        v();
        f();
        g();
        this.e0 = 0;
        int i6 = 0;
        while (true) {
            textViewArr = this.f;
            if (i6 >= textViewArr.length) {
                break;
            }
            hh4 hh4Var = (hh4) textViewArr[i6];
            hh4Var.c(false, false);
            hh4Var.a = null;
            this.h[i6] = false;
            i6++;
        }
        int i7 = 0;
        while (true) {
            int size2 = arrayList4.size();
            jh4VarArr = this.e;
            if (i7 >= size2 || (i2 = this.e0) >= jh4VarArr.length) {
                break;
            }
            jh4 jh4Var = jh4VarArr[i2];
            jh4Var.setImageDrawable(null);
            if (y(jh4Var, (hh7) arrayList4.get(i7), an.M(72.0f), true, "72_72", false)) {
                textViewArr[this.e0].setText(E((hh7) arrayList4.get(i7)));
                boolean z2 = hh7.X4(((hh7) arrayList4.get(i7)).k) && !h((hh7) arrayList4.get(i7));
                if (jh4Var.K != z2) {
                    jh4Var.K = z2;
                    jh4Var.invalidate();
                }
                this.e0++;
            }
            i7++;
        }
        this.a0 = this.e0 > 0;
        int i8 = 0;
        while (i8 < jh4VarArr.length) {
            jh4VarArr[i8].setVisibility(i8 < this.e0 ? 0 : 8);
            if (i8 >= this.e0) {
                jh4VarArr[i8].setImageDrawable(null);
            }
            i8++;
        }
        boolean z3 = this.e0 < 3;
        this.d0 = z3;
        b(z3);
        int i9 = 0;
        while (i9 < textViewArr.length) {
            TextView textView4 = textViewArr[i9];
            textView4.setVisibility((i9 >= this.e0 || TextUtils.isEmpty(textView4.getText())) ? 8 : 0);
            i9++;
        }
        this.c0 = false;
        this.O.scrollTo(0, 0);
        while (true) {
            arrayList2 = this.Q;
            int size3 = arrayList2.size();
            int size4 = arrayList6.size();
            arrayList3 = this.R;
            if (size3 >= size4) {
                break;
            }
            jh4 jh4Var2 = new jh4(getContext());
            jh4Var2.setRoundRadius(an.M(10.0f));
            jh4Var2.getImageReceiver().n1 = (byte) 2;
            jh4Var2.getImageReceiver().k1 = new dh4(this);
            jh4Var2.setTag(Integer.valueOf(arrayList2.size()));
            arrayList2.add(jh4Var2);
            me meVar = this.P;
            meVar.addView(jh4Var2);
            hh4 hh4Var2 = new hh4(getContext());
            z(hh4Var2, 12, fqd.A6);
            hh4Var2.setTextColor(-1);
            hh4Var2.setGravity(17);
            hh4Var2.setTag(Integer.valueOf(arrayList3.size()));
            arrayList3.add(hh4Var2);
            meVar.addView(hh4Var2);
        }
        int i10 = 0;
        while (i10 < arrayList2.size()) {
            vg0 vg0Var = (vg0) arrayList2.get(i10);
            TextView textView5 = (TextView) arrayList3.get(i10);
            vg0Var.setImageDrawable(null);
            boolean z4 = i10 < arrayList6.size() ? z : false;
            vg0Var.setVisibility(z4 ? 0 : 8);
            String E = z4 ? E((hh7) arrayList6.get(i10)) : null;
            hh4 hh4Var3 = (hh4) textView5;
            hh4Var3.c(false, false);
            hh4Var3.a = null;
            textView5.setText(E);
            textView5.setVisibility(TextUtils.isEmpty(E) ? 8 : 0);
            boolean z5 = z4 && h((hh7) arrayList6.get(i10));
            jh4 jh4Var3 = (jh4) vg0Var;
            boolean z6 = z4 && hh7.X4(((hh7) arrayList6.get(i10)).k) && !z5;
            if (jh4Var3.K != z6) {
                jh4Var3.K = z6;
                jh4Var3.invalidate();
            }
            hh7 hh7Var3 = z5 ? (hh7) arrayList6.get(i10) : null;
            jh4Var3.L = i3;
            if (jh4Var3.M != hh7Var3) {
                jh4Var3.M = hh7Var3;
                if (hh7Var3 == null) {
                    mb2.e(jh4Var3);
                }
            }
            i10++;
            z = true;
        }
        an.r(this.R0);
        setContentDescription(str + ", " + ((Object) textView2.getText()) + ", " + ((Object) this.w.getText()));
        lh4 lh4Var = this.T;
        if (lh4Var != null) {
            f08 f08Var = (f08) lh4Var;
            k08 k08Var = f08Var.F3;
            h08 h08Var = (h08) k08Var.Z.get(k08.I1(f08Var.q3, hh7Var));
            if (h08Var == null) {
                h08Var = k08Var.Y;
            }
            this.h0 = Math.max(0.0f, Math.min(1.0f, h08Var.a));
            f08 f08Var2 = (f08) this.T;
            h08 h08Var2 = (h08) f08Var2.F3.a0.get(k08.I1(f08Var2.q3, hh7Var));
            this.i0 = Math.max(0.0f, Math.min(1.0f, h08Var2 != null ? h08Var2.a : 0.0f));
        }
        if (this.h0 > 0.0f) {
            q();
        }
        requestLayout();
    }

    public final void z(TextView textView, int i, int i2) {
        textView.setTextSize(1, i);
        hrd.X(textView, i2, this.b);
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
