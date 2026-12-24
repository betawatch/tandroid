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
import org.telegram.tlgen.TLMethod_account_checkUsername;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class cd4 extends FrameLayout implements f16 {
    public static final /* synthetic */ int S0 = 0;
    public boolean A0;
    public final Rect B0;
    public final xc4[] C0;
    public int D0;
    public final bd4 E;
    public int E0;
    public int F;
    public int F0;
    public String G;
    public int G0;
    public boolean H;
    public int[] H0;
    public final Drawable I;
    public int[] I0;
    public final b6 J;
    public String[] J0;
    public final jd4 K;
    public float K0;
    public final tc4 L;
    public final Paint L0;
    public final kd M;
    public final TextPaint M0;
    public final ArrayList N;
    public Drawable N0;
    public final ArrayList O;
    public final qc4 O0;
    public final ArrayList P;
    public boolean P0;
    public yc4 Q;
    public boolean Q0;
    public fc7 R;
    public boolean R0;
    public ArrayList S;
    public ArrayList T;
    public boolean U;
    public boolean V;
    public boolean W;
    public final int a;
    public boolean a0;
    public final k0c b;
    public int b0;
    public final mf0 c;
    public boolean c0;
    public final om d;
    public int d0;
    public final wc4[] e;
    public float e0;
    public final TextView[] f;
    public float f0;
    public float g0;
    public final boolean[] h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    public float m0;
    public final TextView n;
    public ValueAnimator n0;
    public float o0;
    public float p0;
    public float q0;
    public final TextView r;
    public float r0;
    public final TextView s;
    public float s0;
    public float t0;
    public float u0;
    public float v0;
    public final an w;
    public float w0;
    public final TextView x;
    public boolean x0;
    public final bd4 y;
    public float y0;
    public float z0;

    /* JADX WARN: Multi-variable type inference failed */
    public cd4(int i, k0c k0cVar, Context context) {
        super(context);
        this.e = new wc4[3];
        this.f = new TextView[3];
        this.h = new boolean[3];
        this.N = new ArrayList();
        this.O = new ArrayList();
        this.P = new ArrayList();
        this.g0 = 1.0f;
        this.m0 = 1.0f;
        this.B0 = new Rect();
        this.C0 = new xc4[4];
        int i2 = 0;
        this.H0 = new int[0];
        this.I0 = new int[0];
        this.J0 = new String[0];
        final byte b = 1;
        this.L0 = new Paint(1);
        this.M0 = new TextPaint(1);
        this.O0 = new qc4(this, (byte) 0);
        this.a = i;
        this.b = k0cVar;
        setWillNotDraw(false);
        mf0 mf0Var = new mf0(context);
        this.c = mf0Var;
        mf0Var.setRoundRadius(bm.M(8.0f));
        addView(mf0Var);
        int i3 = p0c.A6;
        TextView textView = new TextView(context);
        z(textView, 15, i3);
        this.n = textView;
        xw7.i(textView);
        textView.setTypeface(bm.o());
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setCompoundDrawablePadding(bm.M(3.0f));
        addView(textView);
        om omVar = new om(bm.M(16.0f), textView);
        this.d = omVar;
        omVar.setBounds(0, 0, bm.M(16.0f), bm.M(16.0f));
        int i4 = p0c.k9;
        TextView textView2 = new TextView(context);
        z(textView2, 13, i4);
        this.r = textView2;
        textView2.setSingleLine(true);
        addView(textView2);
        TextView textView3 = new TextView(context);
        z(textView3, 13, i4);
        this.s = textView3;
        textView3.setSingleLine(true);
        textView3.setCompoundDrawablePadding(bm.M(3.0f));
        Drawable mutate = context.getDrawable(R.drawable.msg_views).mutate();
        this.I = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(p0c.u0(i4, k0cVar), PorterDuff.Mode.SRC_IN));
        mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
        textView3.setCompoundDrawables(mutate, null, null, null);
        addView(textView3);
        bd4 bd4Var = new bd4(i4, k0cVar, context);
        this.y = bd4Var;
        bd4Var.setSingleLine(true);
        bd4Var.setEllipsize(truncateAt);
        addView(bd4Var);
        bd4 bd4Var2 = new bd4(p0c.s6, k0cVar, context);
        this.E = bd4Var2;
        bd4Var2.setMaxLines(2);
        bd4Var2.setEllipsize(truncateAt);
        int i5 = p0c.D6;
        bd4Var2.setLinkTextColor(p0c.u0(i5, k0cVar));
        addView(bd4Var2);
        an anVar = new an(context);
        anVar.setCacheType(26);
        z(anVar, 15, p0c.a9);
        this.w = anVar;
        xw7.i(anVar);
        anVar.setMaxLines(3);
        anVar.setEllipsize(truncateAt);
        anVar.setGravity(8388659);
        addView(anVar);
        b6 b6Var = new b6(context, (byte) 13);
        this.J = b6Var;
        final jd4 jd4Var = new jd4(context, k0cVar);
        this.K = jd4Var;
        jd4Var.setMonoCopier(new rc4(this));
        final Object[] objArr = 0 == true ? 1 : 0;
        jd4Var.setOnLinkPressListener(new td6(this) { // from class: sc4
            public final /* synthetic */ cd4 b;

            {
                this.b = this;
            }

            @Override // td6
            public final void a(ClickableSpan clickableSpan) {
                fc7 fc7Var;
                String url;
                byte b2 = objArr;
                cd4 cd4Var = this.b;
                switch (b2) {
                    case 0:
                        yc4 yc4Var = cd4Var.Q;
                        if (yc4Var != null && (fc7Var = cd4Var.R) != null) {
                            if (!((nu7) yc4Var).Y1(fc7Var, clickableSpan)) {
                                ((nu7) cd4Var.Q).r3.f(jd4Var, cd4Var.R, cd4Var.S, clickableSpan, false);
                                break;
                            }
                        } else {
                            clickableSpan.onClick(cd4Var.K);
                            break;
                        }
                        break;
                    default:
                        if (cd4Var.Q != null && cd4Var.R != null) {
                            jd4 jd4Var2 = jd4Var;
                            jd4Var2.performHapticFeedback(0);
                            yc4 yc4Var2 = cd4Var.Q;
                            fc7 fc7Var2 = cd4Var.R;
                            ArrayList arrayList = cd4Var.S;
                            nu7 nu7Var = (nu7) yc4Var2;
                            su7 su7Var = nu7Var.C3;
                            pu7 pu7Var = (pu7) su7Var.W.get(su7.B1(nu7Var.n3, fc7Var2));
                            if (!(pu7Var != null ? pu7Var.b() : su7Var.V.b())) {
                                hv7 hv7Var = nu7Var.r3;
                                su7 su7Var2 = hv7Var.a;
                                if (clickableSpan != null && su7Var2.getParentActivity() != null) {
                                    if (!(clickableSpan instanceof flc)) {
                                        if (!(clickableSpan instanceof ls4)) {
                                            if (!(clickableSpan instanceof clc)) {
                                                if ((clickableSpan instanceof URLSpan) && (url = ((URLSpan) clickableSpan).getURL()) != null) {
                                                    if (!url.startsWith("tel:")) {
                                                        hv7Var.k(jd4Var2, fc7Var2, arrayList, clickableSpan, url);
                                                        break;
                                                    } else {
                                                        hv7Var.l(jd4Var2, clickableSpan, url.substring(4));
                                                        break;
                                                    }
                                                }
                                            } else {
                                                String url2 = ((clc) clickableSpan).getURL();
                                                if (url2 != null) {
                                                    if (!url2.startsWith("tel:")) {
                                                        if (!url2.startsWith("tonaddress:")) {
                                                            if (!url2.startsWith("card:")) {
                                                                if (!url2.startsWith("/") && !url2.startsWith(MediaStreamTrack.VIDEO_TRACK_KIND) && !url2.startsWith(MediaStreamTrack.AUDIO_TRACK_KIND)) {
                                                                    if (!url2.startsWith("@")) {
                                                                        hv7Var.k(jd4Var2, fc7Var2, arrayList, clickableSpan, url2);
                                                                        break;
                                                                    } else {
                                                                        String substring = url2.substring(1);
                                                                        au1 d = hv7Var.d(jd4Var2, clickableSpan);
                                                                        TLObject e2 = hv7Var.a().e2(substring);
                                                                        tn1 tn1Var = new tn1(hv7Var, d, jd4Var2, substring, clickableSpan, (byte) 7);
                                                                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(su7Var2.getCurrentAccount());
                                                                        TLMethod_account_checkUsername tLMethod_account_checkUsername = new TLMethod_account_checkUsername();
                                                                        tLMethod_account_checkUsername.username = substring;
                                                                        d.b = new ov2(connectionsManager, connectionsManager.sendRequest(tLMethod_account_checkUsername, new to0((Object) hv7Var, (Object) e2, (Object) tn1Var, (Object) substring, (Object) connectionsManager, (Object) d, (byte) 4)), (byte) 2);
                                                                        d.d();
                                                                        break;
                                                                    }
                                                                }
                                                            } else {
                                                                hv7Var.i(jd4Var2, clickableSpan, url2.substring(5));
                                                                break;
                                                            }
                                                        } else {
                                                            hv7Var.m(jd4Var2, clickableSpan, url2.substring(11));
                                                            break;
                                                        }
                                                    } else {
                                                        hv7Var.l(jd4Var2, clickableSpan, url2.substring(4));
                                                        break;
                                                    }
                                                }
                                            }
                                        } else {
                                            ls4 ls4Var = (ls4) clickableSpan;
                                            hv7Var.j(jd4Var2, fc7Var2, arrayList, ls4Var, ls4Var.b);
                                            break;
                                        }
                                    } else if (!hv7Var.c(fc7Var2, clickableSpan)) {
                                        hv7Var.f(jd4Var2, fc7Var2, arrayList, clickableSpan, true);
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                }
            }
        });
        jd4Var.setOnLinkLongPressListener(new td6(this) { // from class: sc4
            public final /* synthetic */ cd4 b;

            {
                this.b = this;
            }

            @Override // td6
            public final void a(ClickableSpan clickableSpan) {
                fc7 fc7Var;
                String url;
                byte b2 = b;
                cd4 cd4Var = this.b;
                switch (b2) {
                    case 0:
                        yc4 yc4Var = cd4Var.Q;
                        if (yc4Var != null && (fc7Var = cd4Var.R) != null) {
                            if (!((nu7) yc4Var).Y1(fc7Var, clickableSpan)) {
                                ((nu7) cd4Var.Q).r3.f(jd4Var, cd4Var.R, cd4Var.S, clickableSpan, false);
                                break;
                            }
                        } else {
                            clickableSpan.onClick(cd4Var.K);
                            break;
                        }
                        break;
                    default:
                        if (cd4Var.Q != null && cd4Var.R != null) {
                            jd4 jd4Var2 = jd4Var;
                            jd4Var2.performHapticFeedback(0);
                            yc4 yc4Var2 = cd4Var.Q;
                            fc7 fc7Var2 = cd4Var.R;
                            ArrayList arrayList = cd4Var.S;
                            nu7 nu7Var = (nu7) yc4Var2;
                            su7 su7Var = nu7Var.C3;
                            pu7 pu7Var = (pu7) su7Var.W.get(su7.B1(nu7Var.n3, fc7Var2));
                            if (!(pu7Var != null ? pu7Var.b() : su7Var.V.b())) {
                                hv7 hv7Var = nu7Var.r3;
                                su7 su7Var2 = hv7Var.a;
                                if (clickableSpan != null && su7Var2.getParentActivity() != null) {
                                    if (!(clickableSpan instanceof flc)) {
                                        if (!(clickableSpan instanceof ls4)) {
                                            if (!(clickableSpan instanceof clc)) {
                                                if ((clickableSpan instanceof URLSpan) && (url = ((URLSpan) clickableSpan).getURL()) != null) {
                                                    if (!url.startsWith("tel:")) {
                                                        hv7Var.k(jd4Var2, fc7Var2, arrayList, clickableSpan, url);
                                                        break;
                                                    } else {
                                                        hv7Var.l(jd4Var2, clickableSpan, url.substring(4));
                                                        break;
                                                    }
                                                }
                                            } else {
                                                String url2 = ((clc) clickableSpan).getURL();
                                                if (url2 != null) {
                                                    if (!url2.startsWith("tel:")) {
                                                        if (!url2.startsWith("tonaddress:")) {
                                                            if (!url2.startsWith("card:")) {
                                                                if (!url2.startsWith("/") && !url2.startsWith(MediaStreamTrack.VIDEO_TRACK_KIND) && !url2.startsWith(MediaStreamTrack.AUDIO_TRACK_KIND)) {
                                                                    if (!url2.startsWith("@")) {
                                                                        hv7Var.k(jd4Var2, fc7Var2, arrayList, clickableSpan, url2);
                                                                        break;
                                                                    } else {
                                                                        String substring = url2.substring(1);
                                                                        au1 d = hv7Var.d(jd4Var2, clickableSpan);
                                                                        TLObject e2 = hv7Var.a().e2(substring);
                                                                        tn1 tn1Var = new tn1(hv7Var, d, jd4Var2, substring, clickableSpan, (byte) 7);
                                                                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(su7Var2.getCurrentAccount());
                                                                        TLMethod_account_checkUsername tLMethod_account_checkUsername = new TLMethod_account_checkUsername();
                                                                        tLMethod_account_checkUsername.username = substring;
                                                                        d.b = new ov2(connectionsManager, connectionsManager.sendRequest(tLMethod_account_checkUsername, new to0((Object) hv7Var, (Object) e2, (Object) tn1Var, (Object) substring, (Object) connectionsManager, (Object) d, (byte) 4)), (byte) 2);
                                                                        d.d();
                                                                        break;
                                                                    }
                                                                }
                                                            } else {
                                                                hv7Var.i(jd4Var2, clickableSpan, url2.substring(5));
                                                                break;
                                                            }
                                                        } else {
                                                            hv7Var.m(jd4Var2, clickableSpan, url2.substring(11));
                                                            break;
                                                        }
                                                    } else {
                                                        hv7Var.l(jd4Var2, clickableSpan, url2.substring(4));
                                                        break;
                                                    }
                                                }
                                            }
                                        } else {
                                            ls4 ls4Var = (ls4) clickableSpan;
                                            hv7Var.j(jd4Var2, fc7Var2, arrayList, ls4Var, ls4Var.b);
                                            break;
                                        }
                                    } else if (!hv7Var.c(fc7Var2, clickableSpan)) {
                                        hv7Var.f(jd4Var2, fc7Var2, arrayList, clickableSpan, true);
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                }
            }
        });
        jd4Var.setTextSize(1, hqa.T0);
        r1c.X(jd4Var, i3, k0cVar);
        jd4Var.setLinkTextColor(p0c.u0(i5, k0cVar));
        jd4Var.setIncludeFontPadding(false);
        jd4Var.setGravity(8388659);
        xw7.i(jd4Var);
        b6Var.addView(jd4Var);
        addView(b6Var);
        int i6 = p0c.h6;
        TextView textView4 = new TextView(context);
        z(textView4, 15, i6);
        this.x = textView4;
        textView4.setText(wi6.M0(2131744923, null));
        textView4.setSingleLine(true);
        addView(textView4);
        kd kdVar = new kd((byte) 20, context, (Object) this);
        this.M = kdVar;
        tc4 tc4Var = new tc4(context, (byte) 0);
        this.L = tc4Var;
        tc4Var.setHorizontalScrollBarEnabled(false);
        tc4Var.setLayoutDirection(0);
        tc4Var.addView(kdVar, new FrameLayout.LayoutParams(-2, -1));
        tc4Var.setVisibility(4);
        tc4Var.setOnScrollChangeListener(new aw(this, b));
        addView(tc4Var);
        int i7 = 0;
        while (true) {
            wc4[] wc4VarArr = this.e;
            if (i7 >= wc4VarArr.length) {
                break;
            }
            wc4 wc4Var = new wc4(context);
            wc4VarArr[i7] = wc4Var;
            wc4Var.setRoundRadius(bm.M(8.0f));
            wc4Var.getImageReceiver().k1 = (byte) 1;
            addView(wc4Var);
            i7++;
        }
        while (true) {
            TextView[] textViewArr = this.f;
            if (i2 >= textViewArr.length) {
                this.M0.setTextSize(bm.M(12.0f));
                this.M0.setTypeface(bm.o());
                this.M0.setColor(-1);
                a();
                return;
            }
            TextView uc4Var = new uc4(context);
            z(uc4Var, 12, p0c.A6);
            uc4Var.setTextColor(-1);
            uc4Var.setGravity(17);
            textViewArr[i2] = uc4Var;
            addView(uc4Var);
            i2++;
        }
    }

    public static String E(fc7 fc7Var) {
        TLRPC.Document I0 = fc7Var.I0();
        if (fc7.V4(fc7Var.k) && I0 != null) {
            ArrayList<TLRPC.DocumentAttribute> arrayList = I0.attributes;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i);
                i++;
                TLRPC.DocumentAttribute documentAttribute2 = documentAttribute;
                if (documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo) {
                    return bm.h0((int) documentAttribute2.duration, false, false);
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
            spannableStringBuilder.setSpan(new zc4(textPaint.getFontMetricsInt(), i), 0, spannableStringBuilder.length(), 18);
            charSequence2 = spannableStringBuilder;
        }
        return charSequence2;
    }

    public static SpannableStringBuilder G(CharSequence charSequence, TextPaint textPaint, float f, int i) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("￼ ");
        gp2 gp2Var = new gp2(R.drawable.msg_translate, 0);
        gp2Var.c(Math.round(textPaint.getTextSize() * 1.15f));
        gp2Var.s = f;
        if (i != 0) {
            gp2Var.y = i;
        }
        spannableStringBuilder.setSpan(gp2Var, 0, 1, 33);
        spannableStringBuilder.append(charSequence);
        return spannableStringBuilder;
    }

    public static float c(fc7 fc7Var) {
        int i;
        int i2;
        TLRPC.Document I0 = fc7Var.I0();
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
            TLRPC.Photo s = s(fc7Var);
            ArrayList<TLRPC.PhotoSize> arrayList2 = s != null ? s.sizes : I0 != null ? I0.thumbs : null;
            TLRPC.PhotoSize y = arrayList2 != null ? uf4.y(arrayList2, bm.b1(false), false, null, false) : null;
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
        return bm.M(hqa.T0 + 44);
    }

    public static int n() {
        return wi6.a0 ? bm.M(14.0f) : l();
    }

    public static boolean o(fc7 fc7Var) {
        if (fc7Var.I1 != null) {
            return true;
        }
        if (s(fc7Var) != null) {
            return !r0.sizes.isEmpty();
        }
        TLRPC.Document I0 = fc7Var.I0();
        return (I0 == null || I0.thumbs.isEmpty()) ? false : true;
    }

    public static TLRPC.Photo s(fc7 fc7Var) {
        TLRPC.WebPage webPage;
        TLRPC.Message message = fc7Var.k;
        if (message != null && message.rich_message != null) {
            return fc7.G1(message);
        }
        TLRPC.MessageMedia r1 = fc7.r1(message);
        TLRPC.Photo photo = r1 != null ? r1.photo : null;
        return (photo != null || r1 == null || (webPage = r1.webpage) == null) ? photo : webPage.photo;
    }

    public static int t() {
        return Math.max(11, hqa.T0 - 1);
    }

    public static float u(float f, float f2, float f3) {
        return Math.max(0.0f, Math.min(1.0f, (f - f2) / (f3 - f2)));
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean y(mf0 mf0Var, fc7 fc7Var, int i, boolean z, String str, boolean z2) {
        BitmapDrawable bitmapDrawable;
        gu5 gu5Var;
        gu5 gu5Var2;
        boolean z3;
        String str2;
        String o;
        String str3;
        BitmapDrawable bitmapDrawable2 = fc7Var.I1;
        TLRPC.Photo s = s(fc7Var);
        TLRPC.Document I0 = fc7Var.I0();
        gu5 gu5Var3 = null;
        if (s != null) {
            TLRPC.PhotoSize y = uf4.y(s.sizes, i, z, null, true);
            gu5 i2 = y != null ? gu5.i(y, s) : null;
            if (bitmapDrawable2 == null) {
                bitmapDrawable2 = fu5.i(s.sizes);
            }
            TLRPC.PhotoSize y2 = (z2 || i > bm.M(72.0f)) ? uf4.y(s.sizes, bm.M(72.0f), true, null, true) : uf4.y(s.sizes, 40, false, null, false);
            if (y2 != null && y2 != y) {
                gu5Var3 = gu5.i(y2, s);
            }
            z3 = i > bm.M(72.0f) && y2 != null && y2.w >= 90;
            bitmapDrawable = bitmapDrawable2;
            gu5Var = i2;
        } else {
            if (I0 == null) {
                bitmapDrawable = bitmapDrawable2;
                gu5Var = null;
                gu5Var2 = null;
                z3 = false;
                if (gu5Var != null && bitmapDrawable == null && gu5Var2 == null) {
                    return false;
                }
                if (!z2) {
                    o = "72_72";
                    str2 = str;
                } else {
                    if (z3) {
                        str2 = str;
                        str3 = str2;
                        mf0Var.a.X(gu5Var, str2, gu5Var2, str3, bitmapDrawable, 0L, null, fc7Var, 1);
                        mf0Var.f();
                        return true;
                    }
                    str2 = str;
                    o = ho4.o(str2, "_b");
                }
                str3 = o;
                mf0Var.a.X(gu5Var, str2, gu5Var2, str3, bitmapDrawable, 0L, null, fc7Var, 1);
                mf0Var.f();
                return true;
            }
            TLRPC.PhotoSize y3 = uf4.y(I0.thumbs, i, z, null, true);
            gu5 c = y3 != null ? gu5.c(y3, I0) : null;
            if (bitmapDrawable2 == null) {
                bitmapDrawable2 = fu5.i(I0.thumbs);
            }
            TLRPC.PhotoSize y4 = (z2 || i > bm.M(72.0f)) ? uf4.y(I0.thumbs, bm.M(72.0f), true, null, true) : uf4.y(I0.thumbs, 40, false, null, false);
            if (y4 != null && y4 != y3) {
                gu5Var3 = gu5.c(y4, I0);
            }
            z3 = i > bm.M(72.0f) && y4 != null && y4.w >= 90;
            bitmapDrawable = bitmapDrawable2;
            gu5Var = c;
        }
        gu5Var2 = gu5Var3;
        if (gu5Var != null) {
        }
        if (!z2) {
        }
        str3 = o;
        mf0Var.a.X(gu5Var, str2, gu5Var2, str3, bitmapDrawable, 0L, null, fc7Var, 1);
        mf0Var.f();
        return true;
    }

    public final float A(float f, float f2) {
        float f3 = this.m0;
        return f3 >= 1.0f ? f2 : bm.V1(f, f2, f3);
    }

    public final void B() {
        fc7 fc7Var;
        yc4 yc4Var = this.Q;
        if (yc4Var == null || (fc7Var = this.R) == null) {
            return;
        }
        nu7 nu7Var = (nu7) yc4Var;
        su7 su7Var = nu7Var.C3;
        pu7 pu7Var = (pu7) su7Var.W.get(su7.B1(nu7Var.n3, fc7Var));
        if (pu7Var == null) {
            pu7Var = su7Var.V;
        }
        float f = pu7Var.a;
        nu7 nu7Var2 = (nu7) this.Q;
        pu7 pu7Var2 = (pu7) nu7Var2.C3.X.get(su7.B1(nu7Var2.n3, this.R));
        float f2 = pu7Var2 != null ? pu7Var2.a : 0.0f;
        float max = Math.max(0.0f, Math.min(1.0f, f));
        float max2 = Math.max(0.0f, Math.min(1.0f, f2));
        if (this.e0 == max && this.f0 == max2) {
            return;
        }
        this.e0 = max;
        this.f0 = max2;
        boolean z = max >= 1.0f;
        if (this.W && z != this.P0) {
            this.P0 = z;
            int i = 0;
            while (true) {
                ArrayList arrayList = this.P;
                if (i >= arrayList.size()) {
                    break;
                }
                ArrayList arrayList2 = this.N;
                if (i >= arrayList2.size()) {
                    break;
                }
                if (fc7.V4(((fc7) arrayList.get(i)).k)) {
                    ImageReceiver imageReceiver = ((mf0) arrayList2.get(i)).getImageReceiver();
                    imageReceiver.u0 = z;
                    if (z) {
                        imageReceiver.u0(false);
                    } else {
                        imageReceiver.v0();
                        q92.e((View) arrayList2.get(i));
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
        qc4 qc4Var = this.O0;
        bm.r(qc4Var);
        if (isAttachedToWindow() && this.W && this.P0) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                ArrayList arrayList = this.P;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ArrayList arrayList2 = this.N;
                if (i2 >= arrayList2.size()) {
                    break;
                }
                if (fc7.V4(((fc7) arrayList.get(i2)).k)) {
                    fn l = ((mf0) arrayList2.get(i2)).getImageReceiver().l();
                    if (l != null && (i = l.d[4]) > 0) {
                        ((uc4) this.O.get(i2)).d(bm.h0(Math.max(0, (i - l.o()) / 1000), false, false));
                    }
                    z = true;
                }
                i2++;
            }
            if (z) {
                bm.h3(qc4Var, 250L);
            }
        }
    }

    public final void D(boolean z) {
        if (this.R != null) {
            int i = this.F;
            String str = this.G;
            boolean z2 = this.H;
            v();
            if (i == this.F && TextUtils.equals(str, this.G) && z2 == this.H) {
                return;
            }
            boolean z3 = z2 != this.H;
            boolean z4 = z && isAttachedToWindow() && isLaidOut() && getHeight() > 0;
            bd4 bd4Var = this.E;
            bd4 bd4Var2 = this.y;
            if (z4) {
                this.o0 = this.s0;
                this.p0 = this.t0;
                this.q0 = this.u0;
                this.r0 = this.v0;
                this.z0 = A(this.z0, this.y0);
                w();
                xc4[] xc4VarArr = this.C0;
                if (z3) {
                    xc4VarArr[0] = xc4.a(this.w);
                    xc4 a = xc4.a(this.J);
                    xc4VarArr[1] = a;
                    if (a != null) {
                        a.c = true;
                    }
                }
                xc4VarArr[2] = xc4.a(bd4Var2);
                xc4VarArr[3] = xc4.a(bd4Var);
            }
            boolean z5 = bd4Var.getVisibility() == 0;
            boolean z6 = bd4Var2.getVisibility() == 0;
            if (z3) {
                d();
            }
            g();
            this.x0 = z4 && !z5 && bd4Var.getVisibility() == 0;
            this.A0 = z4 && !z6 && bd4Var2.getVisibility() == 0;
            if (!z4) {
                i();
                requestLayout();
                return;
            }
            ValueAnimator valueAnimator = this.n0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.m0 = 0.0f;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.n0 = ofFloat;
            ofFloat.addUpdateListener(new a02(this, (byte) 28));
            this.n0.addListener(new zi2(this, (byte) 22));
            boolean z7 = this.x0 || this.A0;
            this.n0.setDuration(z7 ? 380L : 320L);
            this.n0.setInterpolator(z7 ? a73.f : a73.h);
            this.n0.start();
            requestLayout();
        }
    }

    public final void a() {
        int i = this.G0;
        int i2 = hqa.T0;
        if (i == i2) {
            return;
        }
        this.G0 = i2;
        float f = (((i2 * 2.0f) + 13.0f) / 3.0f) * 0.8666667f;
        this.n.setTextSize(1, o40.A(i2, 2.0f, 13.0f, 3.0f));
        this.r.setTextSize(1, f);
        TextView textView = this.s;
        textView.setTextSize(1, f);
        float f2 = f / 13.0f;
        Drawable drawable = this.I;
        drawable.setBounds(0, 0, Math.round(drawable.getIntrinsicWidth() * f2), Math.round(drawable.getIntrinsicHeight() * f2));
        textView.setCompoundDrawables(drawable, null, null, null);
        this.w.setTextSize(1, t());
        this.K.setTextSize(1, hqa.T0);
        this.x.setTextSize(1, t());
        this.y.setTextSize(1, f);
        this.E.setTextSize(1, hqa.T0 - 1);
    }

    public final void b(boolean z) {
        int M = bm.M(8.0f);
        wc4[] wc4VarArr = this.e;
        if (!z) {
            wc4VarArr[0].getImageReceiver().p0(M, 0, 0, M);
            wc4VarArr[1].getImageReceiver().p0(0, M, 0, 0);
            wc4VarArr[2].getImageReceiver().p0(0, 0, M, 0);
        } else {
            for (wc4 wc4Var : wc4VarArr) {
                wc4Var.setRoundRadius(M);
            }
        }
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
    public final void d() {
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
        k0c k0cVar;
        float f;
        ArrayList<TLRPC.MessageEntity> arrayList2;
        CharSequence charSequence3;
        ?? r6;
        boolean isEmpty;
        jd4 jd4Var;
        CharSequence m;
        CharSequence F;
        CharSequence z1;
        ArrayList<TLRPC.MessageEntity> arrayList3;
        Object[] objArr;
        int i10;
        boolean o;
        fc7 fc7Var = this.R;
        TLRPC.Message message = fc7Var.k;
        long E0 = fc7.E0(message);
        ArrayList arrayList4 = fc7Var.b2;
        if (this.H) {
            TLRPC.TL_textWithEntities tL_textWithEntities = message.translatedText;
            str = tL_textWithEntities.text;
            arrayList = tL_textWithEntities.entities;
        } else {
            str = message.message;
            arrayList = message.entities;
        }
        ArrayList<TLRPC.MessageEntity> arrayList5 = arrayList;
        boolean z3 = TextUtils.isEmpty(str) && message.rich_message == null;
        if (!z3 || message.media == null || fc7Var.P3()) {
            i = -1;
        } else {
            ArrayList arrayList6 = this.T;
            TLRPC.MessageMedia messageMedia = fc7Var.k.media;
            i = ((messageMedia instanceof TLRPC.TL_messageMediaPoll) || (messageMedia instanceof TLRPC.TL_messageMediaToDo) || (messageMedia instanceof TLRPC.TL_messageMediaGame) || (messageMedia instanceof TLRPC.TL_messageMediaInvoice)) ? p0c.i9 : (fc7Var.D != 14 || (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) || (arrayList6 != null && arrayList6.size() > 1)) ? p0c.j9 : p0c.i9;
        }
        if (TextUtils.isEmpty(str)) {
            ArrayList arrayList7 = this.T;
            if (arrayList7 == null || arrayList7.size() <= 1) {
                charSequence = fc7Var.D == 14 ? o40.k("🎧 \u2068", fc7Var.A1(true), " - ", fc7Var.C1(true), "\u2069") : fc7Var.v;
            } else {
                int size = arrayList7.size();
                boolean z4 = false;
                int i11 = 0;
                while (i11 < size) {
                    Object obj = arrayList7.get(i11);
                    i11++;
                    fc7 fc7Var2 = (fc7) obj;
                    z4 |= fc7.V4(fc7Var2.k) || fc7Var2.q4();
                }
                charSequence = wi6.G(arrayList7.size(), z4 ? "Media" : "Photos", new Object[0]);
            }
        } else {
            charSequence = str;
        }
        if (charSequence == null) {
            charSequence = "";
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(charSequence);
        boolean isEmpty2 = TextUtils.isEmpty(str);
        an anVar = this.w;
        if (!isEmpty2 && arrayList5 != null && !arrayList5.isEmpty() && spannableStringBuilder2.length() == str.length()) {
            fc7.M5(spannableStringBuilder2, arrayList5, anVar.getPaint().getFontMetricsInt(), false);
        }
        if (!z3 && fc7Var.z != null) {
            ArrayList arrayList8 = this.T;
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
                    if (o((fc7) obj2)) {
                        o = true;
                        break;
                    }
                }
            } else {
                o = o(fc7Var);
            }
            if (!o) {
                i2 = 0;
                spannableStringBuilder2.insert(0, (CharSequence) (fc7.V4(fc7Var.k) ? "📹 " : fc7.b5(fc7Var.k) ? "🎤 " : fc7Var.S3() ? "🎧 " : fc7.b4(fc7Var.k) ? "🖼 " : "📎 "));
                py3[] py3VarArr = (py3[]) spannableStringBuilder2.getSpans(i2, spannableStringBuilder2.length(), py3.class);
                length = py3VarArr.length;
                for (i3 = i2; i3 < length; i3++) {
                    spannableStringBuilder2.removeSpan(py3VarArr[i3]);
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
                    fc7.b(spannableStringBuilder, arrayList5, false, true, false, false, 0);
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
                    if ((obj3 instanceof ClickableSpan) || (obj3 instanceof blc) || (obj3 instanceof TypefaceSpan) || (obj3 instanceof tm2) || (obj3 instanceof pm2) || (obj3 instanceof qc9) || (obj3 instanceof ParagraphStyle)) {
                        arrayList3 = arrayList5;
                        objArr = spans;
                        i10 = length2;
                        spannableStringBuilder.removeSpan(obj3);
                    } else if ((obj3 instanceof vkc) || ((obj3 instanceof StyleSpan) && ((StyleSpan) obj3).getStyle() == 1)) {
                        arrayList3 = arrayList5;
                        objArr = spans;
                        i10 = length2;
                        spannableStringBuilder.removeSpan(obj3);
                    } else {
                        if (obj3 instanceof hzb) {
                            gzb gzbVar = ((hzb) obj3).b;
                            arrayList3 = arrayList5;
                            if (gzbVar.b() == bm.o()) {
                                int spanStart = spannableStringBuilder.getSpanStart(obj3);
                                int spanEnd = spannableStringBuilder.getSpanEnd(obj3);
                                objArr = spans;
                                int spanFlags = spannableStringBuilder.getSpanFlags(obj3);
                                i10 = length2;
                                gzb gzbVar2 = new gzb(gzbVar);
                                gzbVar2.a &= -2;
                                spannableStringBuilder.removeSpan(obj3);
                                if (gzbVar2.a != 0) {
                                    spannableStringBuilder.setSpan(new hzb(gzbVar2, 0), spanStart, spanEnd, spanFlags);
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
                k0c k0cVar2 = this.b;
                i8 = i5;
                if (i8 < 0) {
                    i9 = 0;
                    spannableStringBuilder.setSpan(new fs4(i8, k0cVar2), 0, spannableStringBuilder.length(), 33);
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
                    charSequence2 = bm.z1(spannableStringBuilder, arrayList4, k0cVar2);
                }
                charSequence2 = spannableStringBuilder;
                anVar.setText(F(t() != 15 ? Math.max(bm.M(1.0f), (int) (bm.M(19.0f) - anVar.getPaint().getFontSpacing())) : bm.M(1.0f), anVar.getPaint(), sy3.m(charSequence2, anVar.getPaint().getFontMetricsInt(), false, null, 0)));
                this.g0 = 1.0f;
                if (TextUtils.isEmpty(str)) {
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(str);
                    r6 = 0;
                    k0cVar = k0cVar2;
                    arrayList2 = arrayList9;
                    fc7.b(spannableStringBuilder3, arrayList2, false, true, false, false, 0);
                    charSequence3 = spannableStringBuilder3;
                    f = 1.0f;
                } else {
                    k0cVar = k0cVar2;
                    f = 1.0f;
                    Object obj4 = null;
                    arrayList2 = arrayList9;
                    if (!z || this.P.isEmpty()) {
                        charSequence3 = fc7Var.v;
                        r6 = obj4;
                        if (i8 >= 0) {
                            r6 = obj4;
                            if (!TextUtils.isEmpty(charSequence3)) {
                                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(charSequence3);
                                spannableStringBuilder4.setSpan(new fs4(i8, k0cVar), 0, spannableStringBuilder4.length(), 33);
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
                this.V = !isEmpty;
                if (!isEmpty && arrayList4 != null && !arrayList4.isEmpty() && (z1 = bm.z1(charSequence3, arrayList4, k0cVar)) != null) {
                    charSequence3 = z1;
                }
                boolean z5 = this.V;
                jd4Var = this.K;
                m = !z5 ? sy3.m(charSequence3, jd4Var.getPaint().getFontMetricsInt(), false, r6, 0) : r6;
                if (this.V && !TextUtils.isEmpty(str) && arrayList2 != null && !arrayList2.isEmpty() && m.length() == str.length()) {
                    m = fc7.M5(m, arrayList2, jd4Var.getPaint().getFontMetricsInt(), false);
                }
                jd4Var.setAccentColor(this.d0);
                F = !this.V ? F(bm.M(f), jd4Var.getPaint(), new SpannableStringBuilder(m)) : r6;
                boolean z6 = (!message.noforwards || pk7.u1(this.a).F2(E0)) ? z2 : false;
                jd4Var.T = false;
                jd4Var.U = false;
                jd4Var.b0 = 0;
                if (F != null) {
                    jd4Var.a0 = r6;
                    jd4Var.setText((CharSequence) r6);
                } else {
                    SpannableStringBuilder spannableStringBuilder5 = F instanceof SpannableStringBuilder ? (SpannableStringBuilder) F : new SpannableStringBuilder(F);
                    for (tm2 tm2Var : (tm2[]) spannableStringBuilder5.getSpans(0, spannableStringBuilder5.length(), tm2.class)) {
                        int spanStart2 = spannableStringBuilder5.getSpanStart(tm2Var);
                        int spanEnd2 = spannableStringBuilder5.getSpanEnd(tm2Var);
                        if (spanStart2 >= 0 && spanEnd2 > spanStart2) {
                            spannableStringBuilder5.setSpan(new fd4(tm2Var, spanStart2 == 0 ? z2 : false, (spanEnd2 >= spannableStringBuilder5.length() || spanEnd2 + 1 >= spannableStringBuilder5.length()) ? z2 : false, z6, jd4Var.getPaint()), spanStart2, spanEnd2, 33);
                        }
                    }
                    for (rc9 rc9Var : (rc9[]) spannableStringBuilder5.getSpans(0, spannableStringBuilder5.length(), rc9.class)) {
                        int spanStart3 = spannableStringBuilder5.getSpanStart(rc9Var);
                        int spanEnd3 = spannableStringBuilder5.getSpanEnd(rc9Var);
                        if (spanStart3 >= 0 && spanEnd3 > spanStart3) {
                            rc9Var.b = false;
                            spannableStringBuilder5.setSpan(new id4(bm.M(hqa.T0 - 2)), spanStart3, spanEnd3, 33);
                        }
                    }
                    jd4Var.a0 = spannableStringBuilder5;
                    jd4Var.e(spannableStringBuilder5);
                    jd4Var.requestLayout();
                }
                jd4Var.setAlpha(f);
            }
        }
        i2 = 0;
        py3[] py3VarArr2 = (py3[]) spannableStringBuilder2.getSpans(i2, spannableStringBuilder2.length(), py3.class);
        length = py3VarArr2.length;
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
        k0c k0cVar22 = this.b;
        i8 = i5;
        if (i8 < 0) {
        }
        if (arrayList4 != null) {
        }
        z2 = true;
        charSequence2 = spannableStringBuilder;
        anVar.setText(F(t() != 15 ? Math.max(bm.M(1.0f), (int) (bm.M(19.0f) - anVar.getPaint().getFontSpacing())) : bm.M(1.0f), anVar.getPaint(), sy3.m(charSequence2, anVar.getPaint().getFontMetricsInt(), false, null, 0)));
        this.g0 = 1.0f;
        if (TextUtils.isEmpty(str)) {
        }
        isEmpty = TextUtils.isEmpty(charSequence3);
        this.V = !isEmpty;
        if (!isEmpty) {
            charSequence3 = z1;
        }
        boolean z52 = this.V;
        jd4Var = this.K;
        if (!z52) {
        }
        if (this.V) {
            m = fc7.M5(m, arrayList2, jd4Var.getPaint().getFontMetricsInt(), false);
        }
        jd4Var.setAccentColor(this.d0);
        if (!this.V) {
        }
        if (message.noforwards) {
        }
        jd4Var.T = false;
        jd4Var.U = false;
        jd4Var.b0 = 0;
        if (F != null) {
        }
        jd4Var.setAlpha(f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        float M;
        float f4 = this.K0;
        if (f4 == 0.0f) {
            super.dispatchDraw(canvas);
            k(canvas);
            j(canvas);
            return;
        }
        boolean z = wi6.a0;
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
        int i = p0c.xi;
        k0c k0cVar = this.b;
        int u0 = p0c.u0(i, k0cVar);
        Paint paint = this.L0;
        paint.setColor(u0);
        float f6 = height;
        canvas.drawRect(f2, 0.0f, f, f6, paint);
        if (this.N0 == null) {
            Drawable mutate = getContext().getDrawable(R.drawable.news_compact).mutate();
            this.N0 = mutate;
            mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        String M0 = wi6.M0(2131747905, null);
        float min = Math.min(1.0f, f4 / bm.M(88.0f));
        if (z) {
            f3 = 2.0f;
            M = width - (bm.M(88.0f) / 2.0f);
        } else {
            f3 = 2.0f;
            M = bm.M(88.0f) / 2.0f;
        }
        float f7 = f6 / f3;
        canvas.save();
        canvas.clipRect(f2, 0.0f, f, f6);
        float V1 = bm.V1(0.6f, 1.0f, min) * (min >= 1.0f ? 1.1f : 1.0f);
        int M2 = bm.M(24.0f);
        canvas.save();
        canvas.scale(V1, V1, M, f7 - bm.M(8.0f));
        float f8 = M2 / f3;
        this.N0.setBounds((int) (M - f8), (int) ((f7 - bm.M(8.0f)) - f8), (int) (M + f8), (int) ((f7 - bm.M(8.0f)) + f8));
        int i2 = (int) (min * 255.0f);
        this.N0.setAlpha(i2);
        this.N0.draw(canvas);
        canvas.restore();
        TextPaint textPaint = this.M0;
        textPaint.setAlpha(i2);
        canvas.drawText(M0, M - (textPaint.measureText(M0) / f3), f7 + bm.M(18.0f), textPaint);
        canvas.restore();
        canvas.save();
        if (z) {
            f4 = -f4;
        }
        canvas.translate(f4, 0.0f);
        paint.setColor(p0c.u0(p0c.X5, k0cVar));
        canvas.drawRect(0.0f, 0.0f, width, f6, paint);
        super.dispatchDraw(canvas);
        k(canvas);
        j(canvas);
        canvas.restore();
    }

    @Override // f16
    public final void e(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override // f16
    public final void f(Canvas canvas, float f) {
        this.Q0 = true;
        draw(canvas);
        this.Q0 = false;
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
        bd4 bd4Var;
        SpannableStringBuilder G;
        String G0;
        int i2 = this.F;
        String str = this.G;
        String B0 = (str == null || "?".equals(str) || (G0 = qgc.G0(str, null, null)) == null) ? null : qgc.B0(G0);
        String M0 = i2 == 1 ? wi6.M0(2131747848, null) : i2 == 2 ? B0 != null ? B0 : "" : null;
        boolean z2 = i2 == 1;
        bd4 bd4Var2 = this.y;
        if (bd4Var2.O != z2) {
            bd4Var2.O = z2;
            bd4Var2.invalidate();
        }
        bd4Var2.setText(M0 == null ? null : G(M0, bd4Var2.getPaint(), bm.M(1.0f), 0));
        this.y0 = i2 != 2 ? 0.0f : 1.0f;
        bd4Var2.setVisibility(M0 == null ? 8 : 0);
        if (i2 == 1) {
            charSequence = wi6.M0(2131747849, null);
        } else {
            if (i2 == 2 || i2 == 3) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (i2 == 2) {
                    String str2 = this.G;
                    if (B0 == null) {
                        a0 = wi6.M0(2131747852, null);
                    } else {
                        boolean[] zArr = new boolean[1];
                        String G02 = qgc.G0(str2, null, zArr);
                        a0 = (!zArr[0] || G02 == null) ? wi6.a0(null, null, 2131747850, B0) : wi6.a0(null, null, 2131747851, G02);
                    }
                    spannableStringBuilder.append((CharSequence) a0);
                    spannableStringBuilder.append((CharSequence) " ");
                }
                String M02 = wi6.M0(i2 == 2 ? 2131744918 : 2131747867, null);
                int length = spannableStringBuilder.length();
                spannableStringBuilder.append((CharSequence) M02);
                int u0 = i2 == 3 ? p0c.u0(p0c.D6, this.b) : 0;
                spannableStringBuilder.setSpan(new g41(this, (byte) 5), length, spannableStringBuilder.length(), 33);
                i = u0;
                charSequence = spannableStringBuilder;
                z = i2 == 1;
                bd4Var = this.E;
                if (bd4Var.O != z) {
                    bd4Var.O = z;
                    bd4Var.invalidate();
                }
                G = charSequence != null ? G(charSequence, bd4Var.getPaint(), 0.0f, i) : null;
                if (i != 0 && vu8.B(G)) {
                    for (ClickableSpan clickableSpan : (ClickableSpan[]) G.getSpans(0, G.length(), ClickableSpan.class)) {
                        G.setSpan(clickableSpan, 0, G.getSpanEnd(clickableSpan), 33);
                    }
                }
                if (!TextUtils.equals(bd4Var.getText(), G != null ? G : "")) {
                    bd4Var.b.e(false);
                }
                bd4Var.setText(G);
                bd4Var.setVisibility(charSequence == null ? 8 : 0);
            }
            charSequence = null;
        }
        i = 0;
        if (i2 == 1) {
        }
        bd4Var = this.E;
        if (bd4Var.O != z) {
        }
        if (charSequence != null) {
        }
        if (i != 0) {
            while (r5 < r4) {
            }
        }
        if (!TextUtils.equals(bd4Var.getText(), G != null ? G : "")) {
        }
        bd4Var.setText(G);
        bd4Var.setVisibility(charSequence == null ? 8 : 0);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateDefaultLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    public ArrayList<fc7> getMedia() {
        return this.P;
    }

    public fc7 getMessage() {
        return this.R;
    }

    public int getMorphHeight() {
        return Math.round(bm.Y1(this.e0, this.h0, this.i0));
    }

    public float getProgress() {
        return this.e0;
    }

    public float getShowMoreBottom() {
        TextView textView = this.x;
        return (textView.getScaleY() * textView.getMeasuredHeight()) + textView.getY();
    }

    public final boolean h(fc7 fc7Var) {
        if (!fc7.V4(fc7Var.k) || fc7Var.q4()) {
            return false;
        }
        boolean z = hqa.a;
        if (!nf6.e(1024) || fc7Var.H3() || fc7Var.y2()) {
            return false;
        }
        if (fc7Var.z0 || fc7Var.y0) {
            return true;
        }
        return fc7Var.B() && ot3.q(this.a).d(fc7Var);
    }

    public final void i() {
        ValueAnimator valueAnimator = this.n0;
        if (valueAnimator != null) {
            this.n0 = null;
            valueAnimator.cancel();
        }
        this.m0 = 1.0f;
        this.x0 = false;
        this.A0 = false;
        w();
    }

    public final void j(Canvas canvas) {
        if (!this.c0 || this.Q0) {
            return;
        }
        float Y1 = bm.Y1(this.e0, bm.M(14.0f), l());
        if (wi6.a0) {
            canvas.drawLine(0.0f, getHeight() - 1, getWidth() - Y1, getHeight() - 1, p0c.h0);
        } else {
            canvas.drawLine(Y1, getHeight() - 1, getWidth(), getHeight() - 1, p0c.h0);
        }
    }

    public final void k(Canvas canvas) {
        if (this.m0 < 1.0f) {
            for (xc4 xc4Var : this.C0) {
                if (xc4Var != null) {
                    Paint paint = xc4Var.d;
                    Bitmap bitmap = xc4Var.b;
                    View view = xc4Var.a;
                    if (xc4Var.e > 0.0f && !bitmap.isRecycled()) {
                        canvas.save();
                        canvas.translate(view.getLeft(), view.getTop());
                        canvas.concat(view.getMatrix());
                        paint.setAlpha((int) (Math.min(1.0f, xc4Var.e) * 255.0f));
                        if (xc4Var.c) {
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
        float f = this.m0;
        if (f >= 1.0f || this.C0[i] == null) {
            return 1.0f;
        }
        return f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        D(false);
        if (this.W) {
            C();
        }
        this.d.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        i();
        bm.r(this.O0);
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
        bd4 bd4Var;
        float f3;
        float A;
        xc4 xc4Var;
        xc4 xc4Var2;
        int i5;
        xc4 xc4Var3;
        xc4 xc4Var4;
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
        float f6 = this.e0;
        boolean z6 = wi6.a0;
        int round = Math.round(((((hqa.T0 * 2.0f) + 13.0f) / 3.0f) * 16.0f) / 15.0f);
        int i11 = hqa.T0 + 20;
        float f7 = round;
        int M3 = bm.M(f7);
        View view = this.r;
        int measuredHeight = view.getMeasuredHeight();
        TextView textView = this.n;
        float max = (Math.max(M3, Math.max(measuredHeight, Math.round(textView.getMeasuredHeight() * 0.8666667f))) / 2.0f) + bm.M(10.0f);
        float M4 = bm.M(12.0f);
        int M5 = bm.M(20.0f);
        int measuredHeight2 = textView.getMeasuredHeight();
        int measuredHeight3 = view.getMeasuredHeight();
        View view2 = this.s;
        float V1 = bm.V1(max, (Math.max(M5, Math.max(measuredHeight2, Math.max(measuredHeight3, view2.getMeasuredHeight()))) / 2.0f) + M4, f6);
        float f8 = i11;
        int M6 = bm.M(f8) / 2;
        mf0 mf0Var = this.c;
        mf0Var.setRoundRadius(M6);
        r(mf0Var, bm.M(14.0f), bm.V1(max - (bm.M(f7) / 2.0f), bm.M(12.0f), f6), bm.V1(f7, f8, f6) / f8);
        float V12 = bm.V1(0.8666667f, 1.0f, this.e0);
        float measuredWidth2 = textView.getMeasuredWidth() * V12;
        int M7 = bm.M(round + 20);
        int l = l();
        textView.setTextColor(fp2.f(f6, p0c.u0(p0c.A6, this.b), this.d0));
        float Y1 = bm.Y1(f6, M7, l);
        r(textView, Y1, V1 - ((textView.getMeasuredHeight() * V12) / 2.0f), V12);
        float m = m(2);
        if (this.A0) {
            float f9 = this.m0;
            if (f9 < 1.0f) {
                f2 = bm.V1(0.6f, 1.0f, f9);
                f = u(this.m0, 0.0f, 0.6f);
                bd4Var = this.y;
                int measuredHeight4 = bd4Var.getMeasuredHeight();
                int measuredWidth3 = bd4Var.getMeasuredWidth();
                r(bd4Var, Y1 + measuredWidth2 + bm.M(6.0f), V1 - ((measuredHeight4 * f2) / 2.0f), f2);
                if (this.m0 >= 1.0f) {
                    f3 = V1;
                    int ceil = (int) Math.ceil(Math.max(0.0f, this.v0 - bm.M(6.0f)) / f2);
                    boolean z7 = wi6.a0;
                    Rect rect = this.B0;
                    if (z7) {
                        rect.set(measuredWidth3 - ceil, 0, measuredWidth3, measuredHeight4);
                    } else {
                        rect.set(0, 0, ceil, measuredHeight4);
                    }
                    bd4Var.setClipBounds(rect);
                } else {
                    f3 = V1;
                    if (bd4Var.getClipBounds() != null) {
                        bd4Var.setClipBounds(null);
                    }
                }
                float u = 1.0f - u(f6, 0.0f, 0.5f);
                bd4Var.setAlpha(f * u);
                A = A(this.z0, this.y0);
                if (bd4Var.T != A) {
                    bd4Var.T = A;
                    bd4Var.e();
                }
                xc4[] xc4VarArr = this.C0;
                xc4Var = xc4VarArr[2];
                if (xc4Var != null) {
                    xc4Var.e = (1.0f - this.m0) * u;
                }
                float V13 = bm.V1(M7 + measuredWidth2 + bm.M(6.0f) + this.v0, (measuredWidth - bm.M(14.0f)) - view.getMeasuredWidth(), f6);
                float measuredHeight5 = f3 - (view.getMeasuredHeight() / 2.0f);
                r(view, V13, measuredHeight5, 1.0f);
                float V14 = bm.V1(0.7f, 1.0f, f6);
                r(view2, (V13 - bm.M(10.0f)) - view2.getMeasuredWidth(), ((view.getMeasuredHeight() - view2.getMeasuredHeight()) / 2.0f) + measuredHeight5, 1.0f);
                view2.setPivotX(!wi6.a0 ? 0.0f : view2.getMeasuredWidth());
                view2.setPivotY(view2.getMeasuredHeight() / 2.0f);
                view2.setScaleX(V14);
                view2.setScaleY(V14);
                view2.setAlpha(f6);
                float Y12 = bm.Y1(f6, bm.M(14.0f), l);
                float Y13 = bm.Y1(f6, this.j0, this.k0);
                float u2 = u(f6, 0.0f, 0.6f);
                float u3 = u(f6, 0.3f, 1.0f);
                float V15 = bm.V1(1.0f, hqa.T0 / t(), f6);
                View view3 = this.w;
                r(view3, Y12, Y13, V15);
                view3.setVisibility(u2 >= 1.0f ? 0 : 4);
                float f10 = 1.0f - u2;
                view3.setAlpha(m(0) * this.g0 * f10);
                xc4Var2 = xc4VarArr[0];
                if (xc4Var2 != null) {
                    xc4Var2.e = (1.0f - this.m0) * this.g0 * f10;
                }
                float V16 = bm.V1(t() / hqa.T0, 1.0f, f6);
                float Y14 = bm.Y1(f6, this.j0, this.l0);
                i5 = 3;
                float m2 = m(3);
                if (this.x0) {
                    float f11 = this.m0;
                    if (f11 < 1.0f) {
                        Y14 = j47.z(this.w0, this.u0, V16, Y14);
                        m2 = u(f11, 0.2f, 1.0f);
                    }
                }
                View view4 = this.E;
                r(view4, Y12, Y14, V16);
                view4.setAlpha(m2 * u3);
                xc4Var3 = xc4VarArr[3];
                if (xc4Var3 != null) {
                    xc4Var3.e = (1.0f - this.m0) * u3;
                }
                View view5 = this.J;
                r(view5, Y12, Y13, V16);
                jd4 jd4Var = this.K;
                jd4Var.layout(0, 0, jd4Var.getMeasuredWidth(), jd4Var.getMeasuredHeight());
                view5.setAlpha(m(1) * u3);
                xc4Var4 = xc4VarArr[1];
                if (xc4Var4 != null) {
                    xc4Var4.e = (1.0f - this.m0) * u3;
                }
                view5.setVisibility((this.V || u3 <= 0.0f) ? 4 : 0);
                boolean z8 = this.E0 >= this.D0;
                f4 = 4.0f;
                float M8 = ((bm.M(4.0f) + view5.getMeasuredHeight()) * V16) + Y13;
                View view6 = this.x;
                r(view6, Y12, M8, 1.0f);
                float f12 = !z8 ? (1.0f - this.f0) * u3 : 0.0f;
                view6.setAlpha(f12);
                view6.setVisibility(f12 <= 0.0f ? 0 : 4);
                int measuredHeight6 = view5.getMeasuredHeight() + (!z8 ? Math.round((1.0f - this.f0) * (bm.M(4.0f) + Math.max(bm.M(20.0f), view6.getMeasuredHeight()))) : 0);
                z2 = this.V;
                int i12 = this.k0;
                f5 = 8.0f;
                if (z2) {
                    M = bm.M(4.0f);
                } else {
                    i12 += measuredHeight6;
                    M = bm.M(8.0f);
                }
                int i13 = M + i12;
                tc4 tc4Var = this.L;
                tc4Var.layout(0, i13, measuredWidth, tc4Var.getMeasuredHeight() + i13);
                z3 = f6 <= 0.0f && !this.P.isEmpty();
                tc4Var.setVisibility(z3 ? 0 : 4);
                if (z3) {
                    q();
                }
                i6 = 0;
                while (true) {
                    ArrayList arrayList = this.N;
                    size = arrayList.size();
                    textViewArr = this.f;
                    if (i6 < size) {
                        break;
                    }
                    ArrayList arrayList2 = this.O;
                    uc4 uc4Var = (uc4) arrayList2.get(i6);
                    float f13 = f5;
                    boolean z9 = i6 < this.b0 && p(i6);
                    float f14 = f4;
                    if (i6 < this.b0 && i6 < textViewArr.length) {
                        boolean[] zArr = this.h;
                        if (z9 != zArr[i6]) {
                            zArr[i6] = z9;
                            if (z9) {
                                z5 = false;
                                if (uc4Var.b) {
                                    uc4Var.c(false, false);
                                    uc4Var.c(true, true);
                                }
                            } else {
                                ((uc4) textViewArr[i6]).a(uc4Var);
                                z5 = false;
                                ((uc4) textViewArr[i6]).c(false, true);
                                uc4Var.c(false, false);
                            }
                            if (!this.P0 && i6 >= this.b0) {
                                uc4Var.c(z5, true);
                            }
                            ((mf0) arrayList.get(i6)).setAlpha(i6 >= this.b0 ? p(i6) ? 1.0f : 0.0f : f6);
                            ((TextView) arrayList2.get(i6)).setAlpha(i6 >= this.b0 ? p(i6) ? 1.0f : 0.0f : f6);
                            i6++;
                            f5 = f13;
                            f4 = f14;
                        }
                    }
                    z5 = false;
                    if (!this.P0) {
                        uc4Var.c(z5, true);
                    }
                    ((mf0) arrayList.get(i6)).setAlpha(i6 >= this.b0 ? p(i6) ? 1.0f : 0.0f : f6);
                    ((TextView) arrayList2.get(i6)).setAlpha(i6 >= this.b0 ? p(i6) ? 1.0f : 0.0f : f6);
                    i6++;
                    f5 = f13;
                    f4 = f14;
                }
                float f15 = f5;
                float f16 = f4;
                z4 = f6 <= 0.0f || this.b0 < 3;
                if (z4 != this.a0) {
                    this.a0 = z4;
                    b(z4);
                }
                wc4[] wc4VarArr = this.e;
                if (f6 > 0.0f) {
                    for (int i14 = 0; i14 < this.b0; i14++) {
                        wc4VarArr[i14].setRoundRadius(Math.round(bm.Y1(f6, bm.M(f15), bm.M(10.0f))));
                    }
                }
                if (z6) {
                    i7 = 2;
                    M2 = (measuredWidth - bm.M(11.0f)) - (this.b0 == 2 ? bm.M(100.0f) : bm.M(72.0f));
                } else {
                    M2 = bm.M(11.0f);
                    i7 = 2;
                }
                int M9 = bm.M(10.0f);
                int M10 = bm.M(72.0f);
                int E = vu8.E(2.0f, bm.M(72.0f), i7);
                i8 = 0;
                while (true) {
                    i9 = this.b0;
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
                        y = nu9.y(52.0f, i8, M2);
                    }
                    if (f6 > 0.0f && i8 < this.H0.length) {
                        y = bm.V1(y, (n() + this.H0[i8]) - tc4Var.getScrollX(), f6);
                        f17 = bm.V1(f17, i13, f6);
                    }
                    wc4 wc4Var = wc4VarArr[i8];
                    int round2 = Math.round(y);
                    int round3 = Math.round(f17);
                    int i15 = M2;
                    wc4Var.layout(round2, round3, wc4Var.getMeasuredWidth() + round2, wc4Var.getMeasuredHeight() + round3);
                    wc4Var.setAlpha(p(i8) ? 0.0f : 1.0f);
                    float u4 = u(f6, 0.2f, 1.0f);
                    if (wc4Var.K != u4) {
                        wc4Var.K = u4;
                        if (wc4Var.H) {
                            wc4Var.invalidate();
                        }
                    }
                    i8++;
                    M2 = i15;
                    i5 = 3;
                }
                float Y15 = bm.Y1(f6, bm.M(f16), bm.M(6.0f));
                i10 = 0;
                while (i10 < textViewArr.length) {
                    TextView textView2 = textViewArr[i10];
                    wc4 wc4Var2 = wc4VarArr[i10];
                    int round4 = Math.round(wc4Var2.getRight() - Y15);
                    int round5 = Math.round(wc4Var2.getBottom() - Y15);
                    textView2.layout(round4 - textView2.getMeasuredWidth(), round5 - bm.M(16.0f), round4, round5);
                    textView2.setAlpha((i10 >= this.b0 || p(i10)) ? 0.0f : this.b0 <= 2 ? 1.0f : u(f6, 0.4f, 1.0f));
                    i10++;
                }
            }
        }
        f = m;
        f2 = 1.0f;
        bd4Var = this.y;
        int measuredHeight42 = bd4Var.getMeasuredHeight();
        int measuredWidth32 = bd4Var.getMeasuredWidth();
        r(bd4Var, Y1 + measuredWidth2 + bm.M(6.0f), V1 - ((measuredHeight42 * f2) / 2.0f), f2);
        if (this.m0 >= 1.0f) {
        }
        float u5 = 1.0f - u(f6, 0.0f, 0.5f);
        bd4Var.setAlpha(f * u5);
        A = A(this.z0, this.y0);
        if (bd4Var.T != A) {
        }
        xc4[] xc4VarArr2 = this.C0;
        xc4Var = xc4VarArr2[2];
        if (xc4Var != null) {
        }
        float V132 = bm.V1(M7 + measuredWidth2 + bm.M(6.0f) + this.v0, (measuredWidth - bm.M(14.0f)) - view.getMeasuredWidth(), f6);
        float measuredHeight52 = f3 - (view.getMeasuredHeight() / 2.0f);
        r(view, V132, measuredHeight52, 1.0f);
        float V142 = bm.V1(0.7f, 1.0f, f6);
        r(view2, (V132 - bm.M(10.0f)) - view2.getMeasuredWidth(), ((view.getMeasuredHeight() - view2.getMeasuredHeight()) / 2.0f) + measuredHeight52, 1.0f);
        view2.setPivotX(!wi6.a0 ? 0.0f : view2.getMeasuredWidth());
        view2.setPivotY(view2.getMeasuredHeight() / 2.0f);
        view2.setScaleX(V142);
        view2.setScaleY(V142);
        view2.setAlpha(f6);
        float Y122 = bm.Y1(f6, bm.M(14.0f), l);
        float Y132 = bm.Y1(f6, this.j0, this.k0);
        float u22 = u(f6, 0.0f, 0.6f);
        float u32 = u(f6, 0.3f, 1.0f);
        float V152 = bm.V1(1.0f, hqa.T0 / t(), f6);
        View view32 = this.w;
        r(view32, Y122, Y132, V152);
        view32.setVisibility(u22 >= 1.0f ? 0 : 4);
        float f102 = 1.0f - u22;
        view32.setAlpha(m(0) * this.g0 * f102);
        xc4Var2 = xc4VarArr2[0];
        if (xc4Var2 != null) {
        }
        float V162 = bm.V1(t() / hqa.T0, 1.0f, f6);
        float Y142 = bm.Y1(f6, this.j0, this.l0);
        i5 = 3;
        float m22 = m(3);
        if (this.x0) {
        }
        View view42 = this.E;
        r(view42, Y122, Y142, V162);
        view42.setAlpha(m22 * u32);
        xc4Var3 = xc4VarArr2[3];
        if (xc4Var3 != null) {
        }
        View view52 = this.J;
        r(view52, Y122, Y132, V162);
        jd4 jd4Var2 = this.K;
        jd4Var2.layout(0, 0, jd4Var2.getMeasuredWidth(), jd4Var2.getMeasuredHeight());
        view52.setAlpha(m(1) * u32);
        xc4Var4 = xc4VarArr2[1];
        if (xc4Var4 != null) {
        }
        view52.setVisibility((this.V || u32 <= 0.0f) ? 4 : 0);
        if (this.E0 >= this.D0) {
        }
        f4 = 4.0f;
        float M82 = ((bm.M(4.0f) + view52.getMeasuredHeight()) * V162) + Y132;
        View view62 = this.x;
        r(view62, Y122, M82, 1.0f);
        if (!z8) {
        }
        view62.setAlpha(f12);
        view62.setVisibility(f12 <= 0.0f ? 0 : 4);
        int measuredHeight62 = view52.getMeasuredHeight() + (!z8 ? Math.round((1.0f - this.f0) * (bm.M(4.0f) + Math.max(bm.M(20.0f), view62.getMeasuredHeight()))) : 0);
        z2 = this.V;
        int i122 = this.k0;
        f5 = 8.0f;
        if (z2) {
        }
        int i132 = M + i122;
        tc4 tc4Var2 = this.L;
        tc4Var2.layout(0, i132, measuredWidth, tc4Var2.getMeasuredHeight() + i132);
        if (f6 <= 0.0f) {
        }
        tc4Var2.setVisibility(z3 ? 0 : 4);
        if (z3) {
        }
        i6 = 0;
        while (true) {
            ArrayList arrayList3 = this.N;
            size = arrayList3.size();
            textViewArr = this.f;
            if (i6 < size) {
            }
            ((TextView) arrayList2.get(i6)).setAlpha(i6 >= this.b0 ? p(i6) ? 1.0f : 0.0f : f6);
            i6++;
            f5 = f13;
            f4 = f14;
        }
        float f152 = f5;
        float f162 = f4;
        if (f6 <= 0.0f) {
        }
        if (z4 != this.a0) {
        }
        wc4[] wc4VarArr2 = this.e;
        if (f6 > 0.0f) {
        }
        if (z6) {
        }
        int M92 = bm.M(10.0f);
        int M102 = bm.M(72.0f);
        int E2 = vu8.E(2.0f, bm.M(72.0f), i7);
        i8 = 0;
        while (true) {
            i9 = this.b0;
            if (i8 < i9) {
            }
            i8++;
            M2 = i15;
            i5 = 3;
        }
        float Y152 = bm.Y1(f6, bm.M(f162), bm.M(6.0f));
        i10 = 0;
        while (i10 < textViewArr.length) {
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        int size = View.MeasureSpec.getSize(i);
        float f = this.e0;
        int M2 = size - (this.U ? (this.b0 == 2 ? bm.M(100.0f) : bm.M(72.0f)) + bm.M(40.0f) : bm.M(25.0f));
        int l = (size - l()) - bm.M(14.0f);
        TextView textView = this.r;
        int ceil = (int) Math.ceil(vu8.e(textView, textView.getPaint()));
        TextView textView2 = this.s;
        textView2.measure(0, 0);
        textView.measure(0, 0);
        int M3 = textView2.getVisibility() == 8 ? 0 : bm.M(10.0f) + textView2.getMeasuredWidth();
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(bm.M(140.0f), TLObject.FLAG_31);
        bd4 bd4Var = this.y;
        bd4Var.measure(makeMeasureSpec, 0);
        this.v0 = A(this.r0, bd4Var.getVisibility() == 8 ? 0.0f : bm.M(6.0f) + bd4Var.getMeasuredWidth());
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.max(0, (int) (bm.Y1(f, j47.x(Math.round(((((hqa.T0 * 2.0f) + 13.0f) / 3.0f) * 16.0f) / 15.0f) + 12, M2, ceil) - Math.round(this.v0), ((l - ceil) - M3) - bm.M(8.0f)) / bm.V1(0.8666667f, 1.0f, this.e0))), TLObject.FLAG_31);
        TextView textView3 = this.n;
        textView3.measure(makeMeasureSpec2, 0);
        this.j0 = bm.M(5.0f) + bm.M(10.0f) + Math.max(bm.M(Math.round(((((hqa.T0 * 2.0f) + 13.0f) / 3.0f) * 16.0f) / 15.0f)), Math.max(textView.getMeasuredHeight(), Math.round(textView3.getMeasuredHeight() * 0.8666667f)));
        this.k0 = bm.M(4.0f) + bm.M(12.0f) + Math.max(bm.M(20.0f), Math.max(textView3.getMeasuredHeight(), Math.max(textView.getMeasuredHeight(), textView2.getMeasuredHeight())));
        int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(l, TLObject.FLAG_31);
        bd4 bd4Var2 = this.E;
        bd4Var2.measure(makeMeasureSpec3, 0);
        float M4 = bd4Var2.getVisibility() == 8 ? 0.0f : bm.M(6.0f) + bd4Var2.getMeasuredHeight();
        this.w0 = M4;
        float A = A(this.q0, M4);
        this.u0 = A;
        int i3 = this.k0;
        this.l0 = i3;
        this.k0 = Math.round(A) + i3;
        int i4 = TLObject.FLAG_30;
        this.w.measure(View.MeasureSpec.makeMeasureSpec(M2, TLObject.FLAG_30), 0);
        this.s0 = A(this.o0, r12.getMeasuredHeight());
        int E = vu8.E(2.0f, bm.M(72.0f), 2);
        this.h0 = Math.max(bm.M(11.0f) + Math.round(this.s0) + this.j0, this.U ? bm.M(94.0f) : 0);
        int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(l, TLObject.FLAG_30);
        jd4 jd4Var = this.K;
        jd4Var.measure(makeMeasureSpec4, 0);
        this.D0 = this.V ? jd4Var.getMeasuredHeight() : 0;
        Layout layout = jd4Var.getLayout();
        int lineBottom = (layout == null || layout.getLineCount() <= 10) ? this.D0 : layout.getLineBottom(9);
        this.E0 = lineBottom;
        boolean z = lineBottom < this.D0;
        float A2 = A(this.p0, Math.round(bm.Y1(this.f0, lineBottom, r13)));
        this.t0 = A2;
        int round = Math.round(A2);
        this.J.measure(View.MeasureSpec.makeMeasureSpec(l, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(round, TLObject.FLAG_30));
        this.x.measure(0, 0);
        int round2 = z ? Math.round((1.0f - this.f0) * (bm.M(4.0f) + Math.max(bm.M(20.0f), r9.getMeasuredHeight()))) : 0;
        ArrayList arrayList = this.P;
        int size2 = arrayList.size();
        if (this.H0.length != size2) {
            this.H0 = new int[size2];
            this.I0 = new int[size2];
        }
        if (size2 == 0) {
            this.F0 = 0;
        } else if (size2 == 1) {
            float c = c((fc7) arrayList.get(0));
            float f2 = l;
            float min = Math.min(f2 / c, Math.min(bm.M(420.0f), 1.25f * f2));
            this.I0[0] = (int) Math.min(f2, c * min);
            this.F0 = (int) Math.max(min, bm.M(120.0f));
        } else {
            float f3 = l;
            this.F0 = (int) Math.min(bm.M(220.0f), 0.75f * f3);
            int i5 = 0;
            int i6 = 0;
            while (i5 < size2) {
                float c2 = c((fc7) arrayList.get(i5));
                this.H0[i5] = i6;
                int[] iArr = this.I0;
                float f4 = this.F0;
                iArr[i5] = (int) Math.min(f3, Math.max(f4 * 0.5f, Math.min(f4 * 1.6f, f4 * c2)));
                i6 = nu9.w(4.0f, this.I0[i5], i6);
                i5++;
                i4 = TLObject.FLAG_30;
            }
        }
        int i7 = i4;
        this.L.measure(View.MeasureSpec.makeMeasureSpec(size, i7), View.MeasureSpec.makeMeasureSpec(this.F0, i7));
        int i8 = this.k0;
        boolean z2 = this.V;
        int i9 = (z2 ? round + round2 : 0) + i8;
        if (this.F0 > 0) {
            int i10 = round + round2;
            if (z2) {
                i8 += i10;
                M = bm.M(8.0f);
            } else {
                M = bm.M(4.0f);
            }
            i9 = M + i8 + this.F0;
        }
        this.i0 = j47.e(12.0f, i9, bm.M(hqa.T0 + 44));
        int M5 = bm.M(hqa.T0 + 20);
        this.c.measure(View.MeasureSpec.makeMeasureSpec(M5, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(M5, TLObject.FLAG_30));
        int i11 = 0;
        while (true) {
            wc4[] wc4VarArr = this.e;
            if (i11 >= wc4VarArr.length) {
                break;
            }
            int i12 = this.b0;
            int M6 = i12 >= 3 ? E : i12 == 2 ? bm.M(48.0f) : bm.M(72.0f);
            int M7 = (this.b0 < 3 || i11 <= 0) ? bm.M(72.0f) : E;
            if (i11 < this.b0) {
                if (i11 < this.I0.length && f > 0.0f) {
                    M6 = Math.round(bm.Y1(f, M6, r8[i11]));
                    M7 = Math.round(bm.Y1(f, M7, this.F0));
                }
            }
            wc4VarArr[i11].measure(View.MeasureSpec.makeMeasureSpec(M6, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(M7, TLObject.FLAG_30));
            i11++;
        }
        for (TextView textView4 : this.f) {
            textView4.measure(View.MeasureSpec.makeMeasureSpec(this.b0 == 2 ? bm.M(40.0f) : bm.M(64.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(16.0f), TLObject.FLAG_30));
        }
        setMeasuredDimension(size, Math.round(bm.Y1(f, this.h0, this.i0)));
    }

    public final boolean p(int i) {
        if (this.e0 < 1.0f) {
            return false;
        }
        ArrayList arrayList = this.N;
        return i < arrayList.size() && ((mf0) arrayList.get(i)).getImageReceiver().B();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    public final void q() {
        if (this.W) {
            return;
        }
        ArrayList arrayList = this.P;
        if (arrayList.isEmpty()) {
            return;
        }
        ?? r2 = 1;
        this.W = true;
        if (this.J0.length != arrayList.size()) {
            this.J0 = new String[arrayList.size()];
        }
        boolean z = false;
        int i = 0;
        while (i < arrayList.size()) {
            String[] strArr = this.J0;
            Point point = bm.q;
            int min = (int) (Math.min(point.x, point.y) / bm.p);
            strArr[i] = min + "_" + ((int) (min * 1.34f));
            fc7 fc7Var = (fc7) arrayList.get(i);
            boolean h = h(fc7Var);
            ArrayList arrayList2 = this.N;
            if (h) {
                mf0 mf0Var = (mf0) arrayList2.get(i);
                String str = this.J0[i];
                boolean z2 = this.e0 >= 1.0f ? r2 : z;
                TLRPC.Document I0 = fc7Var.I0();
                gu5 gu5Var = null;
                TLRPC.PhotoSize y = uf4.y(I0.thumbs, bm.b1(z), z, null, r2);
                TLRPC.PhotoSize y2 = uf4.y(I0.thumbs, 40, z, null, z);
                ImageReceiver imageReceiver = mf0Var.getImageReceiver();
                imageReceiver.x0 = r2;
                imageReceiver.u0 = z2;
                imageReceiver.L(r2);
                gu5 b = gu5.b(I0);
                gu5 c = gu5.c(y, I0);
                if (y2 != null && y2 != y) {
                    gu5Var = gu5.c(y2, I0);
                }
                imageReceiver.W(b, "g", c, str, gu5Var, ho4.o(str, "_b"), fc7Var.I1, I0.size, null, fc7Var, 0);
                if (z2) {
                    imageReceiver.u0(false);
                }
            } else {
                y((mf0) arrayList2.get(i), fc7Var, bm.b1(z), false, this.J0[i], false);
            }
            i++;
            r2 = 1;
            z = false;
        }
        for (int i2 = 0; i2 < this.b0 && i2 < arrayList.size(); i2++) {
            y(this.e[i2], (fc7) arrayList.get(i2), bm.b1(false), false, this.J0[i2], true);
        }
        this.P0 = this.e0 >= 1.0f;
        C();
    }

    public final void r(View view, float f, float f2, float f3) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        view.setPivotX(wi6.a0 ? measuredWidth : 0.0f);
        view.setPivotY(0.0f);
        view.setScaleX(f3);
        view.setScaleY(f3);
        if (wi6.a0) {
            f = (getMeasuredWidth() - f) - measuredWidth;
        }
        int floor = (int) Math.floor(f);
        int floor2 = (int) Math.floor(f2);
        view.layout(floor, floor2, measuredWidth + floor, measuredHeight + floor2);
        view.setTranslationX(f - floor);
        view.setTranslationY(f2 - floor2);
    }

    public void setHost(yc4 yc4Var) {
        this.Q = yc4Var;
    }

    public void setMessage(fc7 fc7Var) {
        x(fc7Var, null);
    }

    @Override // f16
    public void setScrimHidden(boolean z) {
        if (this.R0 != z) {
            this.R0 = z;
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
        yc4 yc4Var;
        boolean z;
        TLRPC.Message message = this.R.k;
        yc4 yc4Var2 = this.Q;
        if (yc4Var2 != null) {
            nu7 nu7Var = (nu7) yc4Var2;
            if (nu7Var.n3 == 0) {
                i = nu7Var.C3.q0.k(message);
                this.F = i;
                yc4Var = this.Q;
                String str = null;
                if (yc4Var != null) {
                    fc7 fc7Var = this.R;
                    nu7 nu7Var2 = (nu7) yc4Var;
                    if (nu7Var2.n3 == 0) {
                        str = nu7Var2.C3.q0.j(fc7Var.k);
                    }
                }
                this.G = str;
                z = (this.F == 2 || message.translatedText == null || TextUtils.isEmpty(message.message) || TextUtils.isEmpty(message.translatedText.text)) ? false : true;
                this.H = z;
                if (z && this.F == 2) {
                    this.F = 0;
                    return;
                }
            }
        }
        i = 0;
        this.F = i;
        yc4Var = this.Q;
        String str2 = null;
        if (yc4Var != null) {
        }
        this.G = str2;
        if (this.F == 2) {
        }
        this.H = z;
        if (z) {
        }
    }

    public final void w() {
        int i = 0;
        while (true) {
            xc4[] xc4VarArr = this.C0;
            if (i >= xc4VarArr.length) {
                return;
            }
            xc4 xc4Var = xc4VarArr[i];
            if (xc4Var != null) {
                xc4Var.b.recycle();
            }
            xc4VarArr[i] = null;
            i++;
        }
    }

    public final void x(fc7 fc7Var, ArrayList arrayList) {
        String str;
        int i;
        int e;
        CharSequence charSequence;
        TextView[] textViewArr;
        wc4[] wc4VarArr;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int i2;
        ArrayList arrayList4 = arrayList;
        a();
        this.R = fc7Var;
        TLRPC.Message message = fc7Var.k;
        long E0 = fc7.E0(message);
        int i3 = this.a;
        TLObject M0 = E0 < 0 ? pk7.u1(i3).M0(Long.valueOf(-E0)) : pk7.u1(i3).Z1(Long.valueOf(E0));
        ad0 ad0Var = new ad0((k0c) null);
        if (M0 instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) M0;
            ad0Var.p(chat);
            str = chat.title;
            i = bf2.F(chat);
        } else if (M0 instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) M0;
            ad0Var.q(user);
            str = moc.r(user);
            i = moc.f(user);
        } else {
            str = "";
            i = 0;
        }
        k0c k0cVar = this.b;
        if (i < 7) {
            e = p0c.u0(p0c.l8[i], k0cVar);
        } else {
            gk7 gk7Var = pk7.u1(i3).H3;
            fk7 d = gk7Var != null ? gk7Var.d(i) : null;
            e = d != null ? d.e(0, k0cVar) : p0c.u0(p0c.l8[0], k0cVar);
        }
        this.d0 = e;
        this.c.g(M0, ad0Var);
        long c = qi3.c(M0);
        TextView textView = this.n;
        om omVar = this.d;
        if (c != 0) {
            omVar.j(c, false);
            omVar.k(Integer.valueOf(p0c.u0(p0c.t9, k0cVar)));
            textView.setCompoundDrawables(omVar, null, null, null);
        } else {
            omVar.g(null, false);
            textView.setCompoundDrawables(null, null, null, null);
        }
        ArrayList arrayList5 = fc7Var.b2;
        if (arrayList5 == null || arrayList5.isEmpty() || (charSequence = bm.z1(str, arrayList5, k0cVar)) == null) {
            charSequence = str;
        }
        textView.setText(sy3.m(charSequence, textView.getPaint().getFontMetricsInt(), false, null, 0));
        long j = message.date;
        long currentTimeMillis = (System.currentTimeMillis() / 1000) - j;
        String P = (currentTimeMillis < 3600 || currentTimeMillis >= 86400) ? wi6.P(j) : wi6.G((int) (currentTimeMillis / 3600), "ShortHoursAgo", new Object[0]);
        TextView textView2 = this.r;
        textView2.setText(P);
        int i4 = message.views;
        String S = i4 > 0 ? wi6.S(null, i4) : null;
        TextView textView3 = this.s;
        textView3.setText(S);
        textView3.setVisibility(message.views > 0 ? 0 : 8);
        this.T = arrayList4;
        boolean z = true;
        if (arrayList4 == null || arrayList4.size() <= 1) {
            arrayList4 = new ArrayList(1);
            arrayList4.add(fc7Var);
        }
        this.S = arrayList4;
        ArrayList arrayList6 = this.P;
        arrayList6.clear();
        int size = arrayList4.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList4.get(i5);
            i5++;
            fc7 fc7Var2 = (fc7) obj;
            if (o(fc7Var2)) {
                arrayList6.add(fc7Var2);
            }
        }
        i();
        v();
        d();
        g();
        this.b0 = 0;
        int i6 = 0;
        while (true) {
            textViewArr = this.f;
            if (i6 >= textViewArr.length) {
                break;
            }
            uc4 uc4Var = (uc4) textViewArr[i6];
            uc4Var.c(false, false);
            uc4Var.a = null;
            this.h[i6] = false;
            i6++;
        }
        int i7 = 0;
        while (true) {
            int size2 = arrayList4.size();
            wc4VarArr = this.e;
            if (i7 >= size2 || (i2 = this.b0) >= wc4VarArr.length) {
                break;
            }
            wc4 wc4Var = wc4VarArr[i2];
            wc4Var.setImageDrawable(null);
            if (y(wc4Var, (fc7) arrayList4.get(i7), bm.M(72.0f), true, "72_72", false)) {
                textViewArr[this.b0].setText(E((fc7) arrayList4.get(i7)));
                boolean z2 = fc7.V4(((fc7) arrayList4.get(i7)).k) && !h((fc7) arrayList4.get(i7));
                if (wc4Var.H != z2) {
                    wc4Var.H = z2;
                    wc4Var.invalidate();
                }
                this.b0++;
            }
            i7++;
        }
        this.U = this.b0 > 0;
        int i8 = 0;
        while (i8 < wc4VarArr.length) {
            wc4VarArr[i8].setVisibility(i8 < this.b0 ? 0 : 8);
            if (i8 >= this.b0) {
                wc4VarArr[i8].setImageDrawable(null);
            }
            i8++;
        }
        boolean z3 = this.b0 < 3;
        this.a0 = z3;
        b(z3);
        int i9 = 0;
        while (i9 < textViewArr.length) {
            TextView textView4 = textViewArr[i9];
            textView4.setVisibility((i9 >= this.b0 || TextUtils.isEmpty(textView4.getText())) ? 8 : 0);
            i9++;
        }
        this.W = false;
        this.L.scrollTo(0, 0);
        while (true) {
            arrayList2 = this.N;
            int size3 = arrayList2.size();
            int size4 = arrayList6.size();
            arrayList3 = this.O;
            if (size3 >= size4) {
                break;
            }
            wc4 wc4Var2 = new wc4(getContext());
            wc4Var2.setRoundRadius(bm.M(10.0f));
            wc4Var2.getImageReceiver().k1 = (byte) 2;
            wc4Var2.getImageReceiver().h1 = new rc4(this);
            wc4Var2.setTag(Integer.valueOf(arrayList2.size()));
            arrayList2.add(wc4Var2);
            kd kdVar = this.M;
            kdVar.addView(wc4Var2);
            uc4 uc4Var2 = new uc4(getContext());
            z(uc4Var2, 12, p0c.A6);
            uc4Var2.setTextColor(-1);
            uc4Var2.setGravity(17);
            uc4Var2.setTag(Integer.valueOf(arrayList3.size()));
            arrayList3.add(uc4Var2);
            kdVar.addView(uc4Var2);
        }
        int i10 = 0;
        while (i10 < arrayList2.size()) {
            mf0 mf0Var = (mf0) arrayList2.get(i10);
            TextView textView5 = (TextView) arrayList3.get(i10);
            mf0Var.setImageDrawable(null);
            boolean z4 = i10 < arrayList6.size() ? z : false;
            mf0Var.setVisibility(z4 ? 0 : 8);
            String E = z4 ? E((fc7) arrayList6.get(i10)) : null;
            uc4 uc4Var3 = (uc4) textView5;
            uc4Var3.c(false, false);
            uc4Var3.a = null;
            textView5.setText(E);
            textView5.setVisibility(TextUtils.isEmpty(E) ? 8 : 0);
            boolean z5 = z4 && h((fc7) arrayList6.get(i10));
            wc4 wc4Var3 = (wc4) mf0Var;
            boolean z6 = z4 && fc7.V4(((fc7) arrayList6.get(i10)).k) && !z5;
            if (wc4Var3.H != z6) {
                wc4Var3.H = z6;
                wc4Var3.invalidate();
            }
            fc7 fc7Var3 = z5 ? (fc7) arrayList6.get(i10) : null;
            wc4Var3.I = i3;
            if (wc4Var3.J != fc7Var3) {
                wc4Var3.J = fc7Var3;
                if (fc7Var3 == null) {
                    q92.e(wc4Var3);
                }
            }
            i10++;
            z = true;
        }
        bm.r(this.O0);
        setContentDescription(str + ", " + ((Object) textView2.getText()) + ", " + ((Object) this.w.getText()));
        yc4 yc4Var = this.Q;
        if (yc4Var != null) {
            nu7 nu7Var = (nu7) yc4Var;
            su7 su7Var = nu7Var.C3;
            pu7 pu7Var = (pu7) su7Var.W.get(su7.B1(nu7Var.n3, fc7Var));
            if (pu7Var == null) {
                pu7Var = su7Var.V;
            }
            this.e0 = Math.max(0.0f, Math.min(1.0f, pu7Var.a));
            nu7 nu7Var2 = (nu7) this.Q;
            pu7 pu7Var2 = (pu7) nu7Var2.C3.X.get(su7.B1(nu7Var2.n3, fc7Var));
            this.f0 = Math.max(0.0f, Math.min(1.0f, pu7Var2 != null ? pu7Var2.a : 0.0f));
        }
        if (this.e0 > 0.0f) {
            q();
        }
        requestLayout();
    }

    public final void z(TextView textView, int i, int i2) {
        textView.setTextSize(1, i);
        r1c.X(textView, i2, this.b);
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
