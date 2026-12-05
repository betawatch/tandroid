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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ic4 extends FrameLayout implements my5 {
    public static final /* synthetic */ int R0 = 0;
    public final Rect A0;
    public final dc4[] B0;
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
    public final pc4 J;
    public float J0;
    public final yb4 K;
    public final Paint K0;
    public final hd L;
    public final TextPaint L0;
    public final ArrayList M;
    public Drawable M0;
    public final ArrayList N;
    public final vb4 N0;
    public final ArrayList O;
    public boolean O0;
    public ec4 P;
    public boolean P0;
    public e97 Q;
    public boolean Q0;
    public ArrayList R;
    public ArrayList S;
    public boolean T;
    public boolean U;
    public boolean V;
    public boolean W;
    public final int a;
    public int a0;
    public final hvb b;
    public boolean b0;
    public final bf0 c;
    public int c0;
    public final cc4[] d;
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
    public final om s;
    public float s0;
    public float t0;
    public float u0;
    public float v0;
    public final TextView w;
    public boolean w0;
    public final hc4 x;
    public float x0;
    public final hc4 y;
    public float y0;
    public boolean z0;

    /* JADX WARN: Multi-variable type inference failed */
    public ic4(int i, hvb hvbVar, Context context) {
        super(context);
        this.d = new cc4[3];
        this.e = new TextView[3];
        this.f = new boolean[3];
        this.M = new ArrayList();
        this.N = new ArrayList();
        this.O = new ArrayList();
        this.f0 = 1.0f;
        this.l0 = 1.0f;
        this.A0 = new Rect();
        this.B0 = new dc4[4];
        int i2 = 0;
        this.G0 = new int[0];
        this.H0 = new int[0];
        this.I0 = new String[0];
        final byte b = 1;
        this.K0 = new Paint(1);
        this.L0 = new TextPaint(1);
        this.N0 = new vb4(this, (byte) 0);
        this.a = i;
        this.b = hvbVar;
        setWillNotDraw(false);
        bf0 bf0Var = new bf0(context);
        this.c = bf0Var;
        bf0Var.setRoundRadius(pl.M(8.0f));
        addView(bf0Var);
        int i3 = lvb.G6;
        TextView textView = new TextView(context);
        z(textView, 15, i3);
        this.h = textView;
        rt7.i(textView);
        textView.setTypeface(pl.o());
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        addView(textView);
        int i4 = lvb.q9;
        TextView textView2 = new TextView(context);
        z(textView2, 13, i4);
        this.n = textView2;
        textView2.setSingleLine(true);
        addView(textView2);
        TextView textView3 = new TextView(context);
        z(textView3, 13, i4);
        this.r = textView3;
        textView3.setSingleLine(true);
        textView3.setCompoundDrawablePadding(pl.M(3.0f));
        Drawable mutate = context.getDrawable(R.drawable.msg_views).mutate();
        this.H = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(lvb.v0(i4, hvbVar), PorterDuff.Mode.SRC_IN));
        mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
        textView3.setCompoundDrawables(mutate, null, null, null);
        addView(textView3);
        hc4 hc4Var = new hc4(i4, hvbVar, context);
        this.x = hc4Var;
        hc4Var.setSingleLine(true);
        hc4Var.setEllipsize(truncateAt);
        addView(hc4Var);
        hc4 hc4Var2 = new hc4(lvb.y6, hvbVar, context);
        this.y = hc4Var2;
        hc4Var2.setMaxLines(2);
        hc4Var2.setEllipsize(truncateAt);
        int i5 = lvb.J6;
        hc4Var2.setLinkTextColor(lvb.v0(i5, hvbVar));
        addView(hc4Var2);
        om omVar = new om(context);
        omVar.setCacheType(26);
        z(omVar, 15, lvb.g9);
        this.s = omVar;
        rt7.i(omVar);
        omVar.setMaxLines(3);
        omVar.setEllipsize(truncateAt);
        omVar.setGravity(8388659);
        addView(omVar);
        b6 b6Var = new b6(context, (byte) 13);
        this.I = b6Var;
        final pc4 pc4Var = new pc4(context, hvbVar);
        this.J = pc4Var;
        pc4Var.setMonoCopier(new wb4(this));
        final Object[] objArr = 0 == true ? 1 : 0;
        pc4Var.setOnLinkPressListener(new xa6(this) { // from class: xb4
            public final /* synthetic */ ic4 b;

            {
                this.b = this;
            }

            @Override // xa6
            public final void a(ClickableSpan clickableSpan) {
                e97 e97Var;
                String url;
                byte b2 = objArr;
                ic4 ic4Var = this.b;
                switch (b2) {
                    case 0:
                        ec4 ec4Var = ic4Var.P;
                        if (ec4Var != null && (e97Var = ic4Var.Q) != null) {
                            if (!((gr7) ec4Var).W1(e97Var, clickableSpan)) {
                                ((gr7) ic4Var.P).r3.f(pc4Var, ic4Var.Q, ic4Var.R, clickableSpan, false);
                                break;
                            }
                        } else {
                            clickableSpan.onClick(ic4Var.J);
                            break;
                        }
                        break;
                    default:
                        if (ic4Var.P != null && ic4Var.Q != null) {
                            pc4 pc4Var2 = pc4Var;
                            pc4Var2.performHapticFeedback(0);
                            ec4 ec4Var2 = ic4Var.P;
                            e97 e97Var2 = ic4Var.Q;
                            ArrayList arrayList = ic4Var.R;
                            gr7 gr7Var = (gr7) ec4Var2;
                            lr7 lr7Var = gr7Var.E3;
                            ir7 ir7Var = (ir7) lr7Var.W.get(lr7.w1(gr7Var.n3, e97Var2));
                            if (!(ir7Var != null ? ir7Var.b() : lr7Var.V.b())) {
                                bs7 bs7Var = gr7Var.r3;
                                lr7 lr7Var2 = bs7Var.a;
                                if (clickableSpan != null && lr7Var2.getParentActivity() != null) {
                                    if (!(clickableSpan instanceof yfc)) {
                                        if (!(clickableSpan instanceof pr4)) {
                                            if (!(clickableSpan instanceof vfc)) {
                                                if ((clickableSpan instanceof URLSpan) && (url = ((URLSpan) clickableSpan).getURL()) != null) {
                                                    if (!url.startsWith("tel:")) {
                                                        bs7Var.k(pc4Var2, e97Var2, arrayList, clickableSpan, url);
                                                        break;
                                                    } else {
                                                        bs7Var.l(pc4Var2, clickableSpan, url.substring(4));
                                                        break;
                                                    }
                                                }
                                            } else {
                                                String url2 = ((vfc) clickableSpan).getURL();
                                                if (url2 != null) {
                                                    if (!url2.startsWith("tel:")) {
                                                        if (!url2.startsWith("tonaddress:")) {
                                                            if (!url2.startsWith("card:")) {
                                                                if (!url2.startsWith("/") && !url2.startsWith(MediaStreamTrack.VIDEO_TRACK_KIND) && !url2.startsWith(MediaStreamTrack.AUDIO_TRACK_KIND)) {
                                                                    if (!url2.startsWith("@")) {
                                                                        bs7Var.k(pc4Var2, e97Var2, arrayList, clickableSpan, url2);
                                                                        break;
                                                                    } else {
                                                                        String substring = url2.substring(1);
                                                                        cu1 d = bs7Var.d(pc4Var2, clickableSpan);
                                                                        TLObject c2 = bs7Var.a().c2(substring);
                                                                        qn1 qn1Var = new qn1(bs7Var, d, pc4Var2, substring, clickableSpan, (byte) 7);
                                                                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(lr7Var2.getCurrentAccount());
                                                                        TL_account.checkUsername checkusername = new TL_account.checkUsername();
                                                                        checkusername.username = substring;
                                                                        d.b = new wu2(connectionsManager, connectionsManager.sendRequest(checkusername, new ko0((Object) bs7Var, (Object) c2, (Object) qn1Var, (Object) substring, (Object) connectionsManager, (Object) d, (byte) 3)), (byte) 2);
                                                                        d.d();
                                                                        break;
                                                                    }
                                                                }
                                                            } else {
                                                                bs7Var.i(pc4Var2, clickableSpan, url2.substring(5));
                                                                break;
                                                            }
                                                        } else {
                                                            bs7Var.m(pc4Var2, clickableSpan, url2.substring(11));
                                                            break;
                                                        }
                                                    } else {
                                                        bs7Var.l(pc4Var2, clickableSpan, url2.substring(4));
                                                        break;
                                                    }
                                                }
                                            }
                                        } else {
                                            pr4 pr4Var = (pr4) clickableSpan;
                                            bs7Var.j(pc4Var2, e97Var2, arrayList, pr4Var, pr4Var.b);
                                            break;
                                        }
                                    } else if (!bs7Var.c(e97Var2, clickableSpan)) {
                                        bs7Var.f(pc4Var2, e97Var2, arrayList, clickableSpan, true);
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                }
            }
        });
        pc4Var.setOnLinkLongPressListener(new xa6(this) { // from class: xb4
            public final /* synthetic */ ic4 b;

            {
                this.b = this;
            }

            @Override // xa6
            public final void a(ClickableSpan clickableSpan) {
                e97 e97Var;
                String url;
                byte b2 = b;
                ic4 ic4Var = this.b;
                switch (b2) {
                    case 0:
                        ec4 ec4Var = ic4Var.P;
                        if (ec4Var != null && (e97Var = ic4Var.Q) != null) {
                            if (!((gr7) ec4Var).W1(e97Var, clickableSpan)) {
                                ((gr7) ic4Var.P).r3.f(pc4Var, ic4Var.Q, ic4Var.R, clickableSpan, false);
                                break;
                            }
                        } else {
                            clickableSpan.onClick(ic4Var.J);
                            break;
                        }
                        break;
                    default:
                        if (ic4Var.P != null && ic4Var.Q != null) {
                            pc4 pc4Var2 = pc4Var;
                            pc4Var2.performHapticFeedback(0);
                            ec4 ec4Var2 = ic4Var.P;
                            e97 e97Var2 = ic4Var.Q;
                            ArrayList arrayList = ic4Var.R;
                            gr7 gr7Var = (gr7) ec4Var2;
                            lr7 lr7Var = gr7Var.E3;
                            ir7 ir7Var = (ir7) lr7Var.W.get(lr7.w1(gr7Var.n3, e97Var2));
                            if (!(ir7Var != null ? ir7Var.b() : lr7Var.V.b())) {
                                bs7 bs7Var = gr7Var.r3;
                                lr7 lr7Var2 = bs7Var.a;
                                if (clickableSpan != null && lr7Var2.getParentActivity() != null) {
                                    if (!(clickableSpan instanceof yfc)) {
                                        if (!(clickableSpan instanceof pr4)) {
                                            if (!(clickableSpan instanceof vfc)) {
                                                if ((clickableSpan instanceof URLSpan) && (url = ((URLSpan) clickableSpan).getURL()) != null) {
                                                    if (!url.startsWith("tel:")) {
                                                        bs7Var.k(pc4Var2, e97Var2, arrayList, clickableSpan, url);
                                                        break;
                                                    } else {
                                                        bs7Var.l(pc4Var2, clickableSpan, url.substring(4));
                                                        break;
                                                    }
                                                }
                                            } else {
                                                String url2 = ((vfc) clickableSpan).getURL();
                                                if (url2 != null) {
                                                    if (!url2.startsWith("tel:")) {
                                                        if (!url2.startsWith("tonaddress:")) {
                                                            if (!url2.startsWith("card:")) {
                                                                if (!url2.startsWith("/") && !url2.startsWith(MediaStreamTrack.VIDEO_TRACK_KIND) && !url2.startsWith(MediaStreamTrack.AUDIO_TRACK_KIND)) {
                                                                    if (!url2.startsWith("@")) {
                                                                        bs7Var.k(pc4Var2, e97Var2, arrayList, clickableSpan, url2);
                                                                        break;
                                                                    } else {
                                                                        String substring = url2.substring(1);
                                                                        cu1 d = bs7Var.d(pc4Var2, clickableSpan);
                                                                        TLObject c2 = bs7Var.a().c2(substring);
                                                                        qn1 qn1Var = new qn1(bs7Var, d, pc4Var2, substring, clickableSpan, (byte) 7);
                                                                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(lr7Var2.getCurrentAccount());
                                                                        TL_account.checkUsername checkusername = new TL_account.checkUsername();
                                                                        checkusername.username = substring;
                                                                        d.b = new wu2(connectionsManager, connectionsManager.sendRequest(checkusername, new ko0((Object) bs7Var, (Object) c2, (Object) qn1Var, (Object) substring, (Object) connectionsManager, (Object) d, (byte) 3)), (byte) 2);
                                                                        d.d();
                                                                        break;
                                                                    }
                                                                }
                                                            } else {
                                                                bs7Var.i(pc4Var2, clickableSpan, url2.substring(5));
                                                                break;
                                                            }
                                                        } else {
                                                            bs7Var.m(pc4Var2, clickableSpan, url2.substring(11));
                                                            break;
                                                        }
                                                    } else {
                                                        bs7Var.l(pc4Var2, clickableSpan, url2.substring(4));
                                                        break;
                                                    }
                                                }
                                            }
                                        } else {
                                            pr4 pr4Var = (pr4) clickableSpan;
                                            bs7Var.j(pc4Var2, e97Var2, arrayList, pr4Var, pr4Var.b);
                                            break;
                                        }
                                    } else if (!bs7Var.c(e97Var2, clickableSpan)) {
                                        bs7Var.f(pc4Var2, e97Var2, arrayList, clickableSpan, true);
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                }
            }
        });
        pc4Var.setTextSize(1, tla.R0);
        jwb.X(pc4Var, i3, hvbVar);
        pc4Var.setLinkTextColor(lvb.v0(i5, hvbVar));
        pc4Var.setIncludeFontPadding(false);
        pc4Var.setGravity(8388659);
        rt7.i(pc4Var);
        b6Var.addView(pc4Var);
        addView(b6Var);
        int i6 = lvb.n6;
        TextView textView4 = new TextView(context);
        z(textView4, 15, i6);
        this.w = textView4;
        textView4.setText(ag6.M0(2131745011, null));
        textView4.setSingleLine(true);
        addView(textView4);
        hd hdVar = new hd((byte) 20, context, (Object) this);
        this.L = hdVar;
        yb4 yb4Var = new yb4(context, (byte) 0);
        this.K = yb4Var;
        yb4Var.setHorizontalScrollBarEnabled(false);
        yb4Var.setLayoutDirection(0);
        yb4Var.addView(hdVar, new FrameLayout.LayoutParams(-2, -1));
        yb4Var.setVisibility(4);
        yb4Var.setOnScrollChangeListener(new qv(this, b));
        addView(yb4Var);
        int i7 = 0;
        while (true) {
            cc4[] cc4VarArr = this.d;
            if (i7 >= cc4VarArr.length) {
                break;
            }
            cc4 cc4Var = new cc4(context);
            cc4VarArr[i7] = cc4Var;
            cc4Var.setRoundRadius(pl.M(8.0f));
            cc4Var.getImageReceiver().l1 = (byte) 1;
            addView(cc4Var);
            i7++;
        }
        while (true) {
            TextView[] textViewArr = this.e;
            if (i2 >= textViewArr.length) {
                this.L0.setTextSize(pl.M(12.0f));
                this.L0.setTypeface(pl.o());
                this.L0.setColor(-1);
                a();
                return;
            }
            TextView ac4Var = new ac4(context);
            z(ac4Var, 12, lvb.G6);
            ac4Var.setTextColor(-1);
            ac4Var.setGravity(17);
            textViewArr[i2] = ac4Var;
            addView(ac4Var);
            i2++;
        }
    }

    public static String E(e97 e97Var) {
        TLRPC.Document F0 = e97Var.F0();
        if (e97.L4(e97Var.k) && F0 != null) {
            ArrayList<TLRPC.DocumentAttribute> arrayList = F0.attributes;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i);
                i++;
                TLRPC.DocumentAttribute documentAttribute2 = documentAttribute;
                if (documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo) {
                    return pl.h0((int) documentAttribute2.duration, false, false);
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
            spannableStringBuilder.setSpan(new fc4(textPaint.getFontMetricsInt(), i), 0, spannableStringBuilder.length(), 18);
            charSequence2 = spannableStringBuilder;
        }
        return charSequence2;
    }

    public static SpannableStringBuilder G(CharSequence charSequence, TextPaint textPaint, float f, int i) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("￼ ");
        no2 no2Var = new no2(R.drawable.msg_translate, 0);
        no2Var.c(Math.round(textPaint.getTextSize() * 1.15f));
        no2Var.s = f;
        if (i != 0) {
            no2Var.y = i;
        }
        spannableStringBuilder.setSpan(no2Var, 0, 1, 33);
        spannableStringBuilder.append(charSequence);
        return spannableStringBuilder;
    }

    public static float c(e97 e97Var) {
        int i;
        int i2;
        TLRPC.Document F0 = e97Var.F0();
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
            TLRPC.Photo s = s(e97Var);
            ArrayList<TLRPC.PhotoSize> arrayList2 = s != null ? s.sizes : F0 != null ? F0.thumbs : null;
            TLRPC.PhotoSize x = arrayList2 != null ? ze4.x(arrayList2, pl.Z0(false), false, null, false) : null;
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
        return pl.M(tla.R0 + 44);
    }

    public static int n() {
        return ag6.a0 ? pl.M(14.0f) : l();
    }

    public static boolean o(e97 e97Var) {
        if (e97Var.I1 != null) {
            return true;
        }
        if (s(e97Var) != null) {
            return !r0.sizes.isEmpty();
        }
        TLRPC.Document F0 = e97Var.F0();
        return (F0 == null || F0.thumbs.isEmpty()) ? false : true;
    }

    public static TLRPC.Photo s(e97 e97Var) {
        TLRPC.WebPage webPage;
        TLRPC.Message message = e97Var.k;
        if (message != null && message.rich_message != null) {
            return e97.D1(message);
        }
        TLRPC.MessageMedia o1 = e97.o1(message);
        TLRPC.Photo photo = o1 != null ? o1.photo : null;
        return (photo != null || o1 == null || (webPage = o1.webpage) == null) ? photo : webPage.photo;
    }

    public static int t() {
        return Math.max(11, tla.R0 - 1);
    }

    public static float u(float f, float f2, float f3) {
        return Math.max(0.0f, Math.min(1.0f, (f - f2) / (f3 - f2)));
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean y(bf0 bf0Var, e97 e97Var, int i, boolean z, String str, boolean z2) {
        BitmapDrawable bitmapDrawable;
        lr5 lr5Var;
        lr5 lr5Var2;
        boolean z3;
        String str2;
        String p;
        String str3;
        BitmapDrawable bitmapDrawable2 = e97Var.I1;
        TLRPC.Photo s = s(e97Var);
        TLRPC.Document F0 = e97Var.F0();
        lr5 lr5Var3 = null;
        if (s != null) {
            TLRPC.PhotoSize x = ze4.x(s.sizes, i, z, null, true);
            lr5 i2 = x != null ? lr5.i(x, s) : null;
            if (bitmapDrawable2 == null) {
                bitmapDrawable2 = kr5.i(s.sizes);
            }
            TLRPC.PhotoSize x2 = (z2 || i > pl.M(72.0f)) ? ze4.x(s.sizes, pl.M(72.0f), true, null, true) : ze4.x(s.sizes, 40, false, null, false);
            if (x2 != null && x2 != x) {
                lr5Var3 = lr5.i(x2, s);
            }
            z3 = i > pl.M(72.0f) && x2 != null && x2.w >= 90;
            bitmapDrawable = bitmapDrawable2;
            lr5Var = i2;
        } else {
            if (F0 == null) {
                bitmapDrawable = bitmapDrawable2;
                lr5Var = null;
                lr5Var2 = null;
                z3 = false;
                if (lr5Var != null && bitmapDrawable == null && lr5Var2 == null) {
                    return false;
                }
                if (!z2) {
                    p = "72_72";
                    str2 = str;
                } else {
                    if (z3) {
                        str2 = str;
                        str3 = str2;
                        bf0Var.a.Z(lr5Var, str2, lr5Var2, str3, bitmapDrawable, 0L, null, e97Var, 1);
                        bf0Var.f();
                        return true;
                    }
                    str2 = str;
                    p = tg4.p(str2, "_b");
                }
                str3 = p;
                bf0Var.a.Z(lr5Var, str2, lr5Var2, str3, bitmapDrawable, 0L, null, e97Var, 1);
                bf0Var.f();
                return true;
            }
            TLRPC.PhotoSize x3 = ze4.x(F0.thumbs, i, z, null, true);
            lr5 c = x3 != null ? lr5.c(x3, F0) : null;
            if (bitmapDrawable2 == null) {
                bitmapDrawable2 = kr5.i(F0.thumbs);
            }
            TLRPC.PhotoSize x4 = (z2 || i > pl.M(72.0f)) ? ze4.x(F0.thumbs, pl.M(72.0f), true, null, true) : ze4.x(F0.thumbs, 40, false, null, false);
            if (x4 != null && x4 != x3) {
                lr5Var3 = lr5.c(x4, F0);
            }
            z3 = i > pl.M(72.0f) && x4 != null && x4.w >= 90;
            bitmapDrawable = bitmapDrawable2;
            lr5Var = c;
        }
        lr5Var2 = lr5Var3;
        if (lr5Var != null) {
        }
        if (!z2) {
        }
        str3 = p;
        bf0Var.a.Z(lr5Var, str2, lr5Var2, str3, bitmapDrawable, 0L, null, e97Var, 1);
        bf0Var.f();
        return true;
    }

    public final float A(float f, float f2) {
        float f3 = this.l0;
        return f3 >= 1.0f ? f2 : pl.T1(f, f2, f3);
    }

    public final void B() {
        e97 e97Var;
        ec4 ec4Var = this.P;
        if (ec4Var == null || (e97Var = this.Q) == null) {
            return;
        }
        gr7 gr7Var = (gr7) ec4Var;
        lr7 lr7Var = gr7Var.E3;
        ir7 ir7Var = (ir7) lr7Var.W.get(lr7.w1(gr7Var.n3, e97Var));
        if (ir7Var == null) {
            ir7Var = lr7Var.V;
        }
        float f = ir7Var.a;
        gr7 gr7Var2 = (gr7) this.P;
        ir7 ir7Var2 = (ir7) gr7Var2.E3.X.get(lr7.w1(gr7Var2.n3, this.Q));
        float f2 = ir7Var2 != null ? ir7Var2.a : 0.0f;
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
                if (e97.L4(((e97) arrayList.get(i)).k)) {
                    ImageReceiver imageReceiver = ((bf0) arrayList2.get(i)).getImageReceiver();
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
        vb4 vb4Var = this.N0;
        pl.r(vb4Var);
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
                if (e97.L4(((e97) arrayList.get(i2)).k)) {
                    tm m = ((bf0) arrayList2.get(i2)).getImageReceiver().m();
                    if (m != null && (i = m.d[4]) > 0) {
                        ((ac4) this.N.get(i2)).d(pl.h0(Math.max(0, (i - m.o()) / 1000), false, false));
                    }
                    z = true;
                }
                i2++;
            }
            if (z) {
                pl.f3(vb4Var, 250L);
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
            hc4 hc4Var = this.y;
            hc4 hc4Var2 = this.x;
            if (z4) {
                this.n0 = this.r0;
                this.o0 = this.s0;
                this.p0 = this.t0;
                this.q0 = this.u0;
                this.y0 = A(this.y0, this.x0);
                w();
                dc4[] dc4VarArr = this.B0;
                if (z3) {
                    dc4VarArr[0] = dc4.a(this.s);
                    dc4 a = dc4.a(this.I);
                    dc4VarArr[1] = a;
                    if (a != null) {
                        a.c = true;
                    }
                }
                dc4VarArr[2] = dc4.a(hc4Var2);
                dc4VarArr[3] = dc4.a(hc4Var);
            }
            boolean z5 = hc4Var.getVisibility() == 0;
            boolean z6 = hc4Var2.getVisibility() == 0;
            if (z3) {
                d();
            }
            g();
            this.w0 = z4 && !z5 && hc4Var.getVisibility() == 0;
            this.z0 = z4 && !z6 && hc4Var2.getVisibility() == 0;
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
            ofFloat.addUpdateListener(new gt1(this, (byte) 29));
            this.m0.addListener(new ei2(this, (byte) 22));
            boolean z7 = this.w0 || this.z0;
            this.m0.setDuration(z7 ? 380L : 320L);
            this.m0.setInterpolator(z7 ? j63.f : j63.h);
            this.m0.start();
            requestLayout();
        }
    }

    public final void a() {
        int i = this.F0;
        int i2 = tla.R0;
        if (i == i2) {
            return;
        }
        this.F0 = i2;
        float f = (((i2 * 2.0f) + 13.0f) / 3.0f) * 0.8666667f;
        this.h.setTextSize(1, a10.z(i2, 2.0f, 13.0f, 3.0f));
        this.n.setTextSize(1, f);
        TextView textView = this.r;
        textView.setTextSize(1, f);
        float f2 = f / 13.0f;
        Drawable drawable = this.H;
        drawable.setBounds(0, 0, Math.round(drawable.getIntrinsicWidth() * f2), Math.round(drawable.getIntrinsicHeight() * f2));
        textView.setCompoundDrawables(drawable, null, null, null);
        this.s.setTextSize(1, t());
        this.J.setTextSize(1, tla.R0);
        this.w.setTextSize(1, t());
        this.x.setTextSize(1, f);
        this.y.setTextSize(1, tla.R0 - 1);
    }

    public final void b(boolean z) {
        int M = pl.M(8.0f);
        cc4[] cc4VarArr = this.d;
        if (!z) {
            cc4VarArr[0].getImageReceiver().r0(M, 0, 0, M);
            cc4VarArr[1].getImageReceiver().r0(0, M, 0, 0);
            cc4VarArr[2].getImageReceiver().r0(0, 0, M, 0);
        } else {
            for (cc4 cc4Var : cc4VarArr) {
                cc4Var.setRoundRadius(M);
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
        hvb hvbVar;
        float f;
        ArrayList<TLRPC.MessageEntity> arrayList2;
        CharSequence charSequence3;
        ?? r6;
        boolean isEmpty;
        pc4 pc4Var;
        CharSequence m;
        CharSequence F;
        CharSequence x1;
        ArrayList<TLRPC.MessageEntity> arrayList3;
        Object[] objArr;
        int i10;
        boolean o;
        e97 e97Var = this.Q;
        TLRPC.Message message = e97Var.k;
        long B0 = e97.B0(message);
        ArrayList arrayList4 = e97Var.a2;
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
        if (!z3 || message.media == null || e97Var.G3()) {
            i = -1;
        } else {
            ArrayList arrayList6 = this.S;
            TLRPC.MessageMedia messageMedia = e97Var.k.media;
            i = ((messageMedia instanceof TLRPC.TL_messageMediaPoll) || (messageMedia instanceof TLRPC.TL_messageMediaToDo) || (messageMedia instanceof TLRPC.TL_messageMediaGame) || (messageMedia instanceof TLRPC.TL_messageMediaInvoice)) ? lvb.o9 : (e97Var.D != 14 || (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) || (arrayList6 != null && arrayList6.size() > 1)) ? lvb.p9 : lvb.o9;
        }
        if (TextUtils.isEmpty(str)) {
            ArrayList arrayList7 = this.S;
            if (arrayList7 == null || arrayList7.size() <= 1) {
                charSequence = e97Var.D == 14 ? a10.j("🎧 \u2068", e97Var.x1(true), " - ", e97Var.z1(true), "\u2069") : e97Var.v;
            } else {
                int size = arrayList7.size();
                boolean z4 = false;
                int i11 = 0;
                while (i11 < size) {
                    Object obj = arrayList7.get(i11);
                    i11++;
                    e97 e97Var2 = (e97) obj;
                    z4 |= e97.L4(e97Var2.k) || e97Var2.h4();
                }
                charSequence = ag6.G(arrayList7.size(), z4 ? "Media" : "Photos", new Object[0]);
            }
        } else {
            charSequence = str;
        }
        if (charSequence == null) {
            charSequence = "";
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(charSequence);
        boolean isEmpty2 = TextUtils.isEmpty(str);
        om omVar = this.s;
        if (!isEmpty2 && arrayList5 != null && !arrayList5.isEmpty() && spannableStringBuilder2.length() == str.length()) {
            e97.C5(spannableStringBuilder2, arrayList5, omVar.getPaint().getFontMetricsInt(), false);
        }
        if (!z3 && e97Var.z != null) {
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
                    if (o((e97) obj2)) {
                        o = true;
                        break;
                    }
                }
            } else {
                o = o(e97Var);
            }
            if (!o) {
                i2 = 0;
                spannableStringBuilder2.insert(0, (CharSequence) (e97.L4(e97Var.k) ? "📹 " : e97.R4(e97Var.k) ? "🎤 " : e97Var.J3() ? "🎧 " : e97.S3(e97Var.k) ? "🖼 " : "📎 "));
                rx3[] rx3VarArr = (rx3[]) spannableStringBuilder2.getSpans(i2, spannableStringBuilder2.length(), rx3.class);
                length = rx3VarArr.length;
                for (i3 = i2; i3 < length; i3++) {
                    spannableStringBuilder2.removeSpan(rx3VarArr[i3]);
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
                    e97.b(spannableStringBuilder, arrayList5, false, true, false, false, 0);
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
                    if ((obj3 instanceof ClickableSpan) || (obj3 instanceof ufc) || (obj3 instanceof TypefaceSpan) || (obj3 instanceof zl2) || (obj3 instanceof vl2) || (obj3 instanceof j89) || (obj3 instanceof ParagraphStyle)) {
                        arrayList3 = arrayList5;
                        objArr = spans;
                        i10 = length2;
                        spannableStringBuilder.removeSpan(obj3);
                    } else if ((obj3 instanceof ofc) || ((obj3 instanceof StyleSpan) && ((StyleSpan) obj3).getStyle() == 1)) {
                        arrayList3 = arrayList5;
                        objArr = spans;
                        i10 = length2;
                        spannableStringBuilder.removeSpan(obj3);
                    } else {
                        if (obj3 instanceof dub) {
                            cub cubVar = ((dub) obj3).b;
                            arrayList3 = arrayList5;
                            if (cubVar.b() == pl.o()) {
                                int spanStart = spannableStringBuilder.getSpanStart(obj3);
                                int spanEnd = spannableStringBuilder.getSpanEnd(obj3);
                                objArr = spans;
                                int spanFlags = spannableStringBuilder.getSpanFlags(obj3);
                                i10 = length2;
                                cub cubVar2 = new cub(cubVar);
                                cubVar2.a &= -2;
                                spannableStringBuilder.removeSpan(obj3);
                                if (cubVar2.a != 0) {
                                    spannableStringBuilder.setSpan(new dub(cubVar2, 0), spanStart, spanEnd, spanFlags);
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
                hvb hvbVar2 = this.b;
                i8 = i5;
                if (i8 < 0) {
                    i9 = 0;
                    spannableStringBuilder.setSpan(new jr4(i8, hvbVar2), 0, spannableStringBuilder.length(), 33);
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
                    charSequence2 = pl.x1(spannableStringBuilder, arrayList4, hvbVar2);
                }
                charSequence2 = spannableStringBuilder;
                omVar.setText(F(t() != 15 ? Math.max(pl.M(1.0f), (int) (pl.M(19.0f) - omVar.getPaint().getFontSpacing())) : pl.M(1.0f), omVar.getPaint(), ux3.m(charSequence2, omVar.getPaint().getFontMetricsInt(), false, null, 0)));
                this.f0 = 1.0f;
                if (TextUtils.isEmpty(str)) {
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(str);
                    r6 = 0;
                    hvbVar = hvbVar2;
                    arrayList2 = arrayList9;
                    e97.b(spannableStringBuilder3, arrayList2, false, true, false, false, 0);
                    charSequence3 = spannableStringBuilder3;
                    f = 1.0f;
                } else {
                    hvbVar = hvbVar2;
                    f = 1.0f;
                    Object obj4 = null;
                    arrayList2 = arrayList9;
                    if (!z || this.O.isEmpty()) {
                        charSequence3 = e97Var.v;
                        r6 = obj4;
                        if (i8 >= 0) {
                            r6 = obj4;
                            if (!TextUtils.isEmpty(charSequence3)) {
                                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(charSequence3);
                                spannableStringBuilder4.setSpan(new jr4(i8, hvbVar), 0, spannableStringBuilder4.length(), 33);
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
                if (!isEmpty && arrayList4 != null && !arrayList4.isEmpty() && (x1 = pl.x1(charSequence3, arrayList4, hvbVar)) != null) {
                    charSequence3 = x1;
                }
                boolean z5 = this.U;
                pc4Var = this.J;
                m = !z5 ? ux3.m(charSequence3, pc4Var.getPaint().getFontMetricsInt(), false, r6, 0) : r6;
                if (this.U && !TextUtils.isEmpty(str) && arrayList2 != null && !arrayList2.isEmpty() && m.length() == str.length()) {
                    m = e97.C5(m, arrayList2, pc4Var.getPaint().getFontMetricsInt(), false);
                }
                pc4Var.setAccentColor(this.c0);
                F = !this.U ? F(pl.M(f), pc4Var.getPaint(), new SpannableStringBuilder(m)) : r6;
                boolean z6 = (!message.noforwards || kh7.s1(this.a).E2(B0)) ? z2 : false;
                pc4Var.T = false;
                pc4Var.U = false;
                pc4Var.b0 = 0;
                if (F != null) {
                    pc4Var.a0 = r6;
                    pc4Var.setText((CharSequence) r6);
                } else {
                    SpannableStringBuilder spannableStringBuilder5 = F instanceof SpannableStringBuilder ? (SpannableStringBuilder) F : new SpannableStringBuilder(F);
                    for (zl2 zl2Var : (zl2[]) spannableStringBuilder5.getSpans(0, spannableStringBuilder5.length(), zl2.class)) {
                        int spanStart2 = spannableStringBuilder5.getSpanStart(zl2Var);
                        int spanEnd2 = spannableStringBuilder5.getSpanEnd(zl2Var);
                        if (spanStart2 >= 0 && spanEnd2 > spanStart2) {
                            spannableStringBuilder5.setSpan(new lc4(zl2Var, spanStart2 == 0 ? z2 : false, (spanEnd2 >= spannableStringBuilder5.length() || spanEnd2 + 1 >= spannableStringBuilder5.length()) ? z2 : false, z6, pc4Var.getPaint()), spanStart2, spanEnd2, 33);
                        }
                    }
                    for (k89 k89Var : (k89[]) spannableStringBuilder5.getSpans(0, spannableStringBuilder5.length(), k89.class)) {
                        int spanStart3 = spannableStringBuilder5.getSpanStart(k89Var);
                        int spanEnd3 = spannableStringBuilder5.getSpanEnd(k89Var);
                        if (spanStart3 >= 0 && spanEnd3 > spanStart3) {
                            k89Var.b = false;
                            spannableStringBuilder5.setSpan(new oc4(pl.M(tla.R0 - 2)), spanStart3, spanEnd3, 33);
                        }
                    }
                    pc4Var.a0 = spannableStringBuilder5;
                    pc4Var.e(spannableStringBuilder5);
                    pc4Var.requestLayout();
                }
                pc4Var.setAlpha(f);
            }
        }
        i2 = 0;
        rx3[] rx3VarArr2 = (rx3[]) spannableStringBuilder2.getSpans(i2, spannableStringBuilder2.length(), rx3.class);
        length = rx3VarArr2.length;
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
        hvb hvbVar22 = this.b;
        i8 = i5;
        if (i8 < 0) {
        }
        if (arrayList4 != null) {
        }
        z2 = true;
        charSequence2 = spannableStringBuilder;
        omVar.setText(F(t() != 15 ? Math.max(pl.M(1.0f), (int) (pl.M(19.0f) - omVar.getPaint().getFontSpacing())) : pl.M(1.0f), omVar.getPaint(), ux3.m(charSequence2, omVar.getPaint().getFontMetricsInt(), false, null, 0)));
        this.f0 = 1.0f;
        if (TextUtils.isEmpty(str)) {
        }
        isEmpty = TextUtils.isEmpty(charSequence3);
        this.U = !isEmpty;
        if (!isEmpty) {
            charSequence3 = x1;
        }
        boolean z52 = this.U;
        pc4Var = this.J;
        if (!z52) {
        }
        if (this.U) {
            m = e97.C5(m, arrayList2, pc4Var.getPaint().getFontMetricsInt(), false);
        }
        pc4Var.setAccentColor(this.c0);
        if (!this.U) {
        }
        if (message.noforwards) {
        }
        pc4Var.T = false;
        pc4Var.U = false;
        pc4Var.b0 = 0;
        if (F != null) {
        }
        pc4Var.setAlpha(f);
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
        boolean z = ag6.a0;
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
        int i = lvb.Fi;
        hvb hvbVar = this.b;
        int v0 = lvb.v0(i, hvbVar);
        Paint paint = this.K0;
        paint.setColor(v0);
        float f6 = height;
        canvas.drawRect(f2, 0.0f, f, f6, paint);
        if (this.M0 == null) {
            Drawable mutate = getContext().getDrawable(R.drawable.news_compact).mutate();
            this.M0 = mutate;
            mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        String M0 = ag6.M0(2131747986, null);
        float min = Math.min(1.0f, f4 / pl.M(88.0f));
        if (z) {
            f3 = 2.0f;
            M = width - (pl.M(88.0f) / 2.0f);
        } else {
            f3 = 2.0f;
            M = pl.M(88.0f) / 2.0f;
        }
        float f7 = f6 / f3;
        canvas.save();
        canvas.clipRect(f2, 0.0f, f, f6);
        float T1 = pl.T1(0.6f, 1.0f, min) * (min >= 1.0f ? 1.1f : 1.0f);
        int M2 = pl.M(24.0f);
        canvas.save();
        canvas.scale(T1, T1, M, f7 - pl.M(8.0f));
        float f8 = M2 / f3;
        this.M0.setBounds((int) (M - f8), (int) ((f7 - pl.M(8.0f)) - f8), (int) (M + f8), (int) ((f7 - pl.M(8.0f)) + f8));
        int i2 = (int) (min * 255.0f);
        this.M0.setAlpha(i2);
        this.M0.draw(canvas);
        canvas.restore();
        TextPaint textPaint = this.L0;
        textPaint.setAlpha(i2);
        canvas.drawText(M0, M - (textPaint.measureText(M0) / f3), f7 + pl.M(18.0f), textPaint);
        canvas.restore();
        canvas.save();
        if (z) {
            f4 = -f4;
        }
        canvas.translate(f4, 0.0f);
        paint.setColor(lvb.v0(lvb.d6, hvbVar));
        canvas.drawRect(0.0f, 0.0f, width, f6, paint);
        super.dispatchDraw(canvas);
        k(canvas);
        j(canvas);
        canvas.restore();
    }

    @Override // my5
    public final void e(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override // my5
    public final void f(Canvas canvas, float f) {
        this.P0 = true;
        draw(canvas);
        this.P0 = false;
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
        hc4 hc4Var;
        SpannableStringBuilder G;
        String F0;
        int i2 = this.E;
        String str = this.F;
        String A0 = (str == null || "?".equals(str) || (F0 = dbc.F0(str, null, null)) == null) ? null : dbc.A0(F0);
        String M0 = i2 == 1 ? ag6.M0(2131747929, null) : i2 == 2 ? A0 != null ? A0 : "" : null;
        boolean z2 = i2 == 1;
        hc4 hc4Var2 = this.x;
        if (hc4Var2.O != z2) {
            hc4Var2.O = z2;
            hc4Var2.invalidate();
        }
        hc4Var2.setText(M0 == null ? null : G(M0, hc4Var2.getPaint(), pl.M(1.0f), 0));
        this.x0 = i2 != 2 ? 0.0f : 1.0f;
        hc4Var2.setVisibility(M0 == null ? 8 : 0);
        if (i2 == 1) {
            charSequence = ag6.M0(2131747930, null);
        } else {
            if (i2 == 2 || i2 == 3) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (i2 == 2) {
                    String str2 = this.F;
                    if (A0 == null) {
                        a0 = ag6.M0(2131747933, null);
                    } else {
                        boolean[] zArr = new boolean[1];
                        String F02 = dbc.F0(str2, null, zArr);
                        a0 = (!zArr[0] || F02 == null) ? ag6.a0(null, null, 2131747931, A0) : ag6.a0(null, null, 2131747932, F02);
                    }
                    spannableStringBuilder.append((CharSequence) a0);
                    spannableStringBuilder.append((CharSequence) " ");
                }
                String M02 = ag6.M0(i2 == 2 ? 2131745006 : 2131747948, null);
                int length = spannableStringBuilder.length();
                spannableStringBuilder.append((CharSequence) M02);
                int v0 = i2 == 3 ? lvb.v0(lvb.J6, this.b) : 0;
                spannableStringBuilder.setSpan(new z31(this, (byte) 5), length, spannableStringBuilder.length(), 33);
                i = v0;
                charSequence = spannableStringBuilder;
                z = i2 == 1;
                hc4Var = this.y;
                if (hc4Var.O != z) {
                    hc4Var.O = z;
                    hc4Var.invalidate();
                }
                G = charSequence != null ? G(charSequence, hc4Var.getPaint(), 0.0f, i) : null;
                if (i != 0 && xq8.A(G)) {
                    for (ClickableSpan clickableSpan : (ClickableSpan[]) G.getSpans(0, G.length(), ClickableSpan.class)) {
                        G.setSpan(clickableSpan, 0, G.getSpanEnd(clickableSpan), 33);
                    }
                }
                if (!TextUtils.equals(hc4Var.getText(), G != null ? G : "")) {
                    hc4Var.b.e(false);
                }
                hc4Var.setText(G);
                hc4Var.setVisibility(charSequence == null ? 8 : 0);
            }
            charSequence = null;
        }
        i = 0;
        if (i2 == 1) {
        }
        hc4Var = this.y;
        if (hc4Var.O != z) {
        }
        if (charSequence != null) {
        }
        if (i != 0) {
            while (r5 < r4) {
            }
        }
        if (!TextUtils.equals(hc4Var.getText(), G != null ? G : "")) {
        }
        hc4Var.setText(G);
        hc4Var.setVisibility(charSequence == null ? 8 : 0);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateDefaultLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    public ArrayList<e97> getMedia() {
        return this.O;
    }

    public e97 getMessage() {
        return this.Q;
    }

    public int getMorphHeight() {
        return Math.round(pl.W1(this.d0, this.g0, this.h0));
    }

    public float getProgress() {
        return this.d0;
    }

    public float getShowMoreBottom() {
        TextView textView = this.w;
        return (textView.getScaleY() * textView.getMeasuredHeight()) + textView.getY();
    }

    public final boolean h(e97 e97Var) {
        if (!e97.L4(e97Var.k) || e97Var.h4()) {
            return false;
        }
        boolean z = tla.a;
        if (!rc6.e(1024) || e97Var.y3() || e97Var.u2()) {
            return false;
        }
        if (e97Var.z0 || e97Var.y0) {
            return true;
        }
        return e97Var.B() && os3.q(this.a).d(e97Var);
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
        float W1 = pl.W1(this.d0, pl.M(14.0f), l());
        if (ag6.a0) {
            canvas.drawLine(0.0f, getHeight() - 1, getWidth() - W1, getHeight() - 1, lvb.j0);
        } else {
            canvas.drawLine(W1, getHeight() - 1, getWidth(), getHeight() - 1, lvb.j0);
        }
    }

    public final void k(Canvas canvas) {
        if (this.l0 < 1.0f) {
            for (dc4 dc4Var : this.B0) {
                if (dc4Var != null) {
                    Paint paint = dc4Var.d;
                    Bitmap bitmap = dc4Var.b;
                    View view = dc4Var.a;
                    if (dc4Var.e > 0.0f && !bitmap.isRecycled()) {
                        canvas.save();
                        canvas.translate(view.getLeft(), view.getTop());
                        canvas.concat(view.getMatrix());
                        paint.setAlpha((int) (Math.min(1.0f, dc4Var.e) * 255.0f));
                        if (dc4Var.c) {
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
        pl.r(this.N0);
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
        hc4 hc4Var;
        float f3;
        float A;
        dc4 dc4Var;
        dc4 dc4Var2;
        int i5;
        dc4 dc4Var3;
        dc4 dc4Var4;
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
        boolean z6 = ag6.a0;
        int round = Math.round(((((tla.R0 * 2.0f) + 13.0f) / 3.0f) * 16.0f) / 15.0f);
        int i11 = tla.R0 + 20;
        float f7 = round;
        int M3 = pl.M(f7);
        View view = this.n;
        int measuredHeight = view.getMeasuredHeight();
        TextView textView = this.h;
        float max = (Math.max(M3, Math.max(measuredHeight, Math.round(textView.getMeasuredHeight() * 0.8666667f))) / 2.0f) + pl.M(10.0f);
        float M4 = pl.M(12.0f);
        int M5 = pl.M(20.0f);
        int measuredHeight2 = textView.getMeasuredHeight();
        int measuredHeight3 = view.getMeasuredHeight();
        View view2 = this.r;
        float T1 = pl.T1(max, (Math.max(M5, Math.max(measuredHeight2, Math.max(measuredHeight3, view2.getMeasuredHeight()))) / 2.0f) + M4, f6);
        float f8 = i11;
        int M6 = pl.M(f8) / 2;
        bf0 bf0Var = this.c;
        bf0Var.setRoundRadius(M6);
        r(bf0Var, pl.M(14.0f), pl.T1(max - (pl.M(f7) / 2.0f), pl.M(12.0f), f6), pl.T1(f7, f8, f6) / f8);
        float T12 = pl.T1(0.8666667f, 1.0f, this.d0);
        float measuredWidth2 = textView.getMeasuredWidth() * T12;
        int M7 = pl.M(round + 20);
        int l = l();
        textView.setTextColor(mo2.f(f6, lvb.v0(lvb.G6, this.b), this.c0));
        float W1 = pl.W1(f6, M7, l);
        r(textView, W1, T1 - ((textView.getMeasuredHeight() * T12) / 2.0f), T12);
        float m = m(2);
        if (this.z0) {
            float f9 = this.l0;
            if (f9 < 1.0f) {
                f2 = pl.T1(0.6f, 1.0f, f9);
                f = u(this.l0, 0.0f, 0.6f);
                hc4Var = this.x;
                int measuredHeight4 = hc4Var.getMeasuredHeight();
                int measuredWidth3 = hc4Var.getMeasuredWidth();
                r(hc4Var, W1 + measuredWidth2 + pl.M(6.0f), T1 - ((measuredHeight4 * f2) / 2.0f), f2);
                if (this.l0 >= 1.0f) {
                    f3 = T1;
                    int ceil = (int) Math.ceil(Math.max(0.0f, this.u0 - pl.M(6.0f)) / f2);
                    boolean z7 = ag6.a0;
                    Rect rect = this.A0;
                    if (z7) {
                        rect.set(measuredWidth3 - ceil, 0, measuredWidth3, measuredHeight4);
                    } else {
                        rect.set(0, 0, ceil, measuredHeight4);
                    }
                    hc4Var.setClipBounds(rect);
                } else {
                    f3 = T1;
                    if (hc4Var.getClipBounds() != null) {
                        hc4Var.setClipBounds(null);
                    }
                }
                float u = 1.0f - u(f6, 0.0f, 0.5f);
                hc4Var.setAlpha(f * u);
                A = A(this.y0, this.x0);
                if (hc4Var.T != A) {
                    hc4Var.T = A;
                    hc4Var.e();
                }
                dc4[] dc4VarArr = this.B0;
                dc4Var = dc4VarArr[2];
                if (dc4Var != null) {
                    dc4Var.e = (1.0f - this.l0) * u;
                }
                float T13 = pl.T1(M7 + measuredWidth2 + pl.M(6.0f) + this.u0, (measuredWidth - pl.M(14.0f)) - view.getMeasuredWidth(), f6);
                float measuredHeight5 = f3 - (view.getMeasuredHeight() / 2.0f);
                r(view, T13, measuredHeight5, 1.0f);
                float T14 = pl.T1(0.7f, 1.0f, f6);
                r(view2, (T13 - pl.M(10.0f)) - view2.getMeasuredWidth(), ((view.getMeasuredHeight() - view2.getMeasuredHeight()) / 2.0f) + measuredHeight5, 1.0f);
                view2.setPivotX(!ag6.a0 ? 0.0f : view2.getMeasuredWidth());
                view2.setPivotY(view2.getMeasuredHeight() / 2.0f);
                view2.setScaleX(T14);
                view2.setScaleY(T14);
                view2.setAlpha(f6);
                float W12 = pl.W1(f6, pl.M(14.0f), l);
                float W13 = pl.W1(f6, this.i0, this.j0);
                float u2 = u(f6, 0.0f, 0.6f);
                float u3 = u(f6, 0.3f, 1.0f);
                float T15 = pl.T1(1.0f, tla.R0 / t(), f6);
                View view3 = this.s;
                r(view3, W12, W13, T15);
                view3.setVisibility(u2 >= 1.0f ? 0 : 4);
                float f10 = 1.0f - u2;
                view3.setAlpha(m(0) * this.f0 * f10);
                dc4Var2 = dc4VarArr[0];
                if (dc4Var2 != null) {
                    dc4Var2.e = (1.0f - this.l0) * this.f0 * f10;
                }
                float T16 = pl.T1(t() / tla.R0, 1.0f, f6);
                float W14 = pl.W1(f6, this.i0, this.k0);
                i5 = 3;
                float m2 = m(3);
                if (this.w0) {
                    float f11 = this.l0;
                    if (f11 < 1.0f) {
                        W14 = wx6.B(this.v0, this.t0, T16, W14);
                        m2 = u(f11, 0.2f, 1.0f);
                    }
                }
                View view4 = this.y;
                r(view4, W12, W14, T16);
                view4.setAlpha(m2 * u3);
                dc4Var3 = dc4VarArr[3];
                if (dc4Var3 != null) {
                    dc4Var3.e = (1.0f - this.l0) * u3;
                }
                View view5 = this.I;
                r(view5, W12, W13, T16);
                pc4 pc4Var = this.J;
                pc4Var.layout(0, 0, pc4Var.getMeasuredWidth(), pc4Var.getMeasuredHeight());
                view5.setAlpha(m(1) * u3);
                dc4Var4 = dc4VarArr[1];
                if (dc4Var4 != null) {
                    dc4Var4.e = (1.0f - this.l0) * u3;
                }
                view5.setVisibility((this.U || u3 <= 0.0f) ? 4 : 0);
                boolean z8 = this.D0 >= this.C0;
                f4 = 4.0f;
                float M8 = ((pl.M(4.0f) + view5.getMeasuredHeight()) * T16) + W13;
                View view6 = this.w;
                r(view6, W12, M8, 1.0f);
                float f12 = !z8 ? (1.0f - this.e0) * u3 : 0.0f;
                view6.setAlpha(f12);
                view6.setVisibility(f12 <= 0.0f ? 0 : 4);
                int measuredHeight6 = view5.getMeasuredHeight() + (!z8 ? Math.round((1.0f - this.e0) * (pl.M(4.0f) + Math.max(pl.M(20.0f), view6.getMeasuredHeight()))) : 0);
                z2 = this.U;
                int i12 = this.j0;
                f5 = 8.0f;
                if (z2) {
                    M = pl.M(4.0f);
                } else {
                    i12 += measuredHeight6;
                    M = pl.M(8.0f);
                }
                int i13 = M + i12;
                yb4 yb4Var = this.K;
                yb4Var.layout(0, i13, measuredWidth, yb4Var.getMeasuredHeight() + i13);
                z3 = f6 <= 0.0f && !this.O.isEmpty();
                yb4Var.setVisibility(z3 ? 0 : 4);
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
                    ac4 ac4Var = (ac4) arrayList2.get(i6);
                    float f13 = f5;
                    boolean z9 = i6 < this.a0 && p(i6);
                    float f14 = f4;
                    if (i6 < this.a0 && i6 < textViewArr.length) {
                        boolean[] zArr = this.f;
                        if (z9 != zArr[i6]) {
                            zArr[i6] = z9;
                            if (z9) {
                                z5 = false;
                                if (ac4Var.b) {
                                    ac4Var.c(false, false);
                                    ac4Var.c(true, true);
                                }
                            } else {
                                ((ac4) textViewArr[i6]).a(ac4Var);
                                z5 = false;
                                ((ac4) textViewArr[i6]).c(false, true);
                                ac4Var.c(false, false);
                            }
                            if (!this.O0 && i6 >= this.a0) {
                                ac4Var.c(z5, true);
                            }
                            ((bf0) arrayList.get(i6)).setAlpha(i6 >= this.a0 ? p(i6) ? 1.0f : 0.0f : f6);
                            ((TextView) arrayList2.get(i6)).setAlpha(i6 >= this.a0 ? p(i6) ? 1.0f : 0.0f : f6);
                            i6++;
                            f5 = f13;
                            f4 = f14;
                        }
                    }
                    z5 = false;
                    if (!this.O0) {
                        ac4Var.c(z5, true);
                    }
                    ((bf0) arrayList.get(i6)).setAlpha(i6 >= this.a0 ? p(i6) ? 1.0f : 0.0f : f6);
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
                cc4[] cc4VarArr = this.d;
                if (f6 > 0.0f) {
                    for (int i14 = 0; i14 < this.a0; i14++) {
                        cc4VarArr[i14].setRoundRadius(Math.round(pl.W1(f6, pl.M(f15), pl.M(10.0f))));
                    }
                }
                if (z6) {
                    i7 = 2;
                    M2 = (measuredWidth - pl.M(11.0f)) - (this.a0 == 2 ? pl.M(100.0f) : pl.M(72.0f));
                } else {
                    M2 = pl.M(11.0f);
                    i7 = 2;
                }
                int M9 = pl.M(10.0f);
                int M10 = pl.M(72.0f);
                int D = xq8.D(2.0f, pl.M(72.0f), i7);
                i8 = 0;
                while (true) {
                    i9 = this.a0;
                    if (i8 < i9) {
                        break;
                    }
                    float f17 = M9;
                    if (i9 >= i5) {
                        y = i8 == 0 ? M2 : (M2 + M10) - D;
                        if (i8 == 2) {
                            f17 = (M9 + M10) - D;
                        }
                    } else {
                        y = io9.y(52.0f, i8, M2);
                    }
                    if (f6 > 0.0f && i8 < this.G0.length) {
                        y = pl.T1(y, (n() + this.G0[i8]) - yb4Var.getScrollX(), f6);
                        f17 = pl.T1(f17, i13, f6);
                    }
                    cc4 cc4Var = cc4VarArr[i8];
                    int round2 = Math.round(y);
                    int round3 = Math.round(f17);
                    int i15 = M2;
                    cc4Var.layout(round2, round3, cc4Var.getMeasuredWidth() + round2, cc4Var.getMeasuredHeight() + round3);
                    cc4Var.setAlpha(p(i8) ? 0.0f : 1.0f);
                    float u4 = u(f6, 0.2f, 1.0f);
                    if (cc4Var.I != u4) {
                        cc4Var.I = u4;
                        if (cc4Var.H) {
                            cc4Var.invalidate();
                        }
                    }
                    i8++;
                    M2 = i15;
                    i5 = 3;
                }
                float W15 = pl.W1(f6, pl.M(f16), pl.M(6.0f));
                i10 = 0;
                while (i10 < textViewArr.length) {
                    TextView textView2 = textViewArr[i10];
                    cc4 cc4Var2 = cc4VarArr[i10];
                    int round4 = Math.round(cc4Var2.getRight() - W15);
                    int round5 = Math.round(cc4Var2.getBottom() - W15);
                    textView2.layout(round4 - textView2.getMeasuredWidth(), round5 - pl.M(16.0f), round4, round5);
                    textView2.setAlpha((i10 >= this.a0 || p(i10)) ? 0.0f : this.a0 <= 2 ? 1.0f : u(f6, 0.4f, 1.0f));
                    i10++;
                }
            }
        }
        f = m;
        f2 = 1.0f;
        hc4Var = this.x;
        int measuredHeight42 = hc4Var.getMeasuredHeight();
        int measuredWidth32 = hc4Var.getMeasuredWidth();
        r(hc4Var, W1 + measuredWidth2 + pl.M(6.0f), T1 - ((measuredHeight42 * f2) / 2.0f), f2);
        if (this.l0 >= 1.0f) {
        }
        float u5 = 1.0f - u(f6, 0.0f, 0.5f);
        hc4Var.setAlpha(f * u5);
        A = A(this.y0, this.x0);
        if (hc4Var.T != A) {
        }
        dc4[] dc4VarArr2 = this.B0;
        dc4Var = dc4VarArr2[2];
        if (dc4Var != null) {
        }
        float T132 = pl.T1(M7 + measuredWidth2 + pl.M(6.0f) + this.u0, (measuredWidth - pl.M(14.0f)) - view.getMeasuredWidth(), f6);
        float measuredHeight52 = f3 - (view.getMeasuredHeight() / 2.0f);
        r(view, T132, measuredHeight52, 1.0f);
        float T142 = pl.T1(0.7f, 1.0f, f6);
        r(view2, (T132 - pl.M(10.0f)) - view2.getMeasuredWidth(), ((view.getMeasuredHeight() - view2.getMeasuredHeight()) / 2.0f) + measuredHeight52, 1.0f);
        view2.setPivotX(!ag6.a0 ? 0.0f : view2.getMeasuredWidth());
        view2.setPivotY(view2.getMeasuredHeight() / 2.0f);
        view2.setScaleX(T142);
        view2.setScaleY(T142);
        view2.setAlpha(f6);
        float W122 = pl.W1(f6, pl.M(14.0f), l);
        float W132 = pl.W1(f6, this.i0, this.j0);
        float u22 = u(f6, 0.0f, 0.6f);
        float u32 = u(f6, 0.3f, 1.0f);
        float T152 = pl.T1(1.0f, tla.R0 / t(), f6);
        View view32 = this.s;
        r(view32, W122, W132, T152);
        view32.setVisibility(u22 >= 1.0f ? 0 : 4);
        float f102 = 1.0f - u22;
        view32.setAlpha(m(0) * this.f0 * f102);
        dc4Var2 = dc4VarArr2[0];
        if (dc4Var2 != null) {
        }
        float T162 = pl.T1(t() / tla.R0, 1.0f, f6);
        float W142 = pl.W1(f6, this.i0, this.k0);
        i5 = 3;
        float m22 = m(3);
        if (this.w0) {
        }
        View view42 = this.y;
        r(view42, W122, W142, T162);
        view42.setAlpha(m22 * u32);
        dc4Var3 = dc4VarArr2[3];
        if (dc4Var3 != null) {
        }
        View view52 = this.I;
        r(view52, W122, W132, T162);
        pc4 pc4Var2 = this.J;
        pc4Var2.layout(0, 0, pc4Var2.getMeasuredWidth(), pc4Var2.getMeasuredHeight());
        view52.setAlpha(m(1) * u32);
        dc4Var4 = dc4VarArr2[1];
        if (dc4Var4 != null) {
        }
        view52.setVisibility((this.U || u32 <= 0.0f) ? 4 : 0);
        if (this.D0 >= this.C0) {
        }
        f4 = 4.0f;
        float M82 = ((pl.M(4.0f) + view52.getMeasuredHeight()) * T162) + W132;
        View view62 = this.w;
        r(view62, W122, M82, 1.0f);
        if (!z8) {
        }
        view62.setAlpha(f12);
        view62.setVisibility(f12 <= 0.0f ? 0 : 4);
        int measuredHeight62 = view52.getMeasuredHeight() + (!z8 ? Math.round((1.0f - this.e0) * (pl.M(4.0f) + Math.max(pl.M(20.0f), view62.getMeasuredHeight()))) : 0);
        z2 = this.U;
        int i122 = this.j0;
        f5 = 8.0f;
        if (z2) {
        }
        int i132 = M + i122;
        yb4 yb4Var2 = this.K;
        yb4Var2.layout(0, i132, measuredWidth, yb4Var2.getMeasuredHeight() + i132);
        if (f6 <= 0.0f) {
        }
        yb4Var2.setVisibility(z3 ? 0 : 4);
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
        cc4[] cc4VarArr2 = this.d;
        if (f6 > 0.0f) {
        }
        if (z6) {
        }
        int M92 = pl.M(10.0f);
        int M102 = pl.M(72.0f);
        int D2 = xq8.D(2.0f, pl.M(72.0f), i7);
        i8 = 0;
        while (true) {
            i9 = this.a0;
            if (i8 < i9) {
            }
            i8++;
            M2 = i15;
            i5 = 3;
        }
        float W152 = pl.W1(f6, pl.M(f162), pl.M(6.0f));
        i10 = 0;
        while (i10 < textViewArr.length) {
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        int size = View.MeasureSpec.getSize(i);
        float f = this.d0;
        int M2 = size - (this.T ? (this.a0 == 2 ? pl.M(100.0f) : pl.M(72.0f)) + pl.M(40.0f) : pl.M(25.0f));
        int l = (size - l()) - pl.M(14.0f);
        TextView textView = this.n;
        int ceil = (int) Math.ceil(textView.getPaint().measureText(textView.getText().toString()));
        TextView textView2 = this.r;
        textView2.measure(0, 0);
        textView.measure(0, 0);
        int M3 = textView2.getVisibility() == 8 ? 0 : pl.M(10.0f) + textView2.getMeasuredWidth();
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(pl.M(140.0f), TLObject.FLAG_31);
        hc4 hc4Var = this.x;
        hc4Var.measure(makeMeasureSpec, 0);
        this.u0 = A(this.q0, hc4Var.getVisibility() == 8 ? 0.0f : pl.M(6.0f) + hc4Var.getMeasuredWidth());
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.max(0, (int) (pl.W1(f, wx6.y(Math.round(((((tla.R0 * 2.0f) + 13.0f) / 3.0f) * 16.0f) / 15.0f) + 12, M2, ceil) - Math.round(this.u0), ((l - ceil) - M3) - pl.M(8.0f)) / pl.T1(0.8666667f, 1.0f, this.d0))), TLObject.FLAG_31);
        TextView textView3 = this.h;
        textView3.measure(makeMeasureSpec2, 0);
        this.i0 = pl.M(5.0f) + pl.M(10.0f) + Math.max(pl.M(Math.round(((((tla.R0 * 2.0f) + 13.0f) / 3.0f) * 16.0f) / 15.0f)), Math.max(textView.getMeasuredHeight(), Math.round(textView3.getMeasuredHeight() * 0.8666667f)));
        this.j0 = pl.M(4.0f) + pl.M(12.0f) + Math.max(pl.M(20.0f), Math.max(textView3.getMeasuredHeight(), Math.max(textView.getMeasuredHeight(), textView2.getMeasuredHeight())));
        int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(l, TLObject.FLAG_31);
        hc4 hc4Var2 = this.y;
        hc4Var2.measure(makeMeasureSpec3, 0);
        float M4 = hc4Var2.getVisibility() == 8 ? 0.0f : pl.M(6.0f) + hc4Var2.getMeasuredHeight();
        this.v0 = M4;
        float A = A(this.p0, M4);
        this.t0 = A;
        int i3 = this.j0;
        this.k0 = i3;
        this.j0 = Math.round(A) + i3;
        int i4 = TLObject.FLAG_30;
        this.s.measure(View.MeasureSpec.makeMeasureSpec(M2, TLObject.FLAG_30), 0);
        this.r0 = A(this.n0, r12.getMeasuredHeight());
        int D = xq8.D(2.0f, pl.M(72.0f), 2);
        this.g0 = Math.max(pl.M(11.0f) + Math.round(this.r0) + this.i0, this.T ? pl.M(94.0f) : 0);
        int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(l, TLObject.FLAG_30);
        pc4 pc4Var = this.J;
        pc4Var.measure(makeMeasureSpec4, 0);
        this.C0 = this.U ? pc4Var.getMeasuredHeight() : 0;
        Layout layout = pc4Var.getLayout();
        int lineBottom = (layout == null || layout.getLineCount() <= 10) ? this.C0 : layout.getLineBottom(9);
        this.D0 = lineBottom;
        boolean z = lineBottom < this.C0;
        float A2 = A(this.o0, Math.round(pl.W1(this.e0, lineBottom, r13)));
        this.s0 = A2;
        int round = Math.round(A2);
        this.I.measure(View.MeasureSpec.makeMeasureSpec(l, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(round, TLObject.FLAG_30));
        this.w.measure(0, 0);
        int round2 = z ? Math.round((1.0f - this.e0) * (pl.M(4.0f) + Math.max(pl.M(20.0f), r9.getMeasuredHeight()))) : 0;
        ArrayList arrayList = this.O;
        int size2 = arrayList.size();
        if (this.G0.length != size2) {
            this.G0 = new int[size2];
            this.H0 = new int[size2];
        }
        if (size2 == 0) {
            this.E0 = 0;
        } else if (size2 == 1) {
            float c = c((e97) arrayList.get(0));
            float f2 = l;
            float min = Math.min(f2 / c, Math.min(pl.M(420.0f), 1.25f * f2));
            this.H0[0] = (int) Math.min(f2, c * min);
            this.E0 = (int) Math.max(min, pl.M(120.0f));
        } else {
            float f3 = l;
            this.E0 = (int) Math.min(pl.M(220.0f), 0.75f * f3);
            int i5 = 0;
            int i6 = 0;
            while (i5 < size2) {
                float c2 = c((e97) arrayList.get(i5));
                this.G0[i5] = i6;
                int[] iArr = this.H0;
                float f4 = this.E0;
                iArr[i5] = (int) Math.min(f3, Math.max(f4 * 0.5f, Math.min(f4 * 1.6f, f4 * c2)));
                i6 = io9.v(4.0f, this.H0[i5], i6);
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
                M = pl.M(8.0f);
            } else {
                M = pl.M(4.0f);
            }
            i9 = M + i8 + this.E0;
        }
        this.h0 = wx6.e(12.0f, i9, pl.M(tla.R0 + 44));
        int M5 = pl.M(tla.R0 + 20);
        this.c.measure(View.MeasureSpec.makeMeasureSpec(M5, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(M5, TLObject.FLAG_30));
        int i11 = 0;
        while (true) {
            cc4[] cc4VarArr = this.d;
            if (i11 >= cc4VarArr.length) {
                break;
            }
            int i12 = this.a0;
            int M6 = i12 >= 3 ? D : i12 == 2 ? pl.M(48.0f) : pl.M(72.0f);
            int M7 = (this.a0 < 3 || i11 <= 0) ? pl.M(72.0f) : D;
            if (i11 < this.a0) {
                if (i11 < this.H0.length && f > 0.0f) {
                    M6 = Math.round(pl.W1(f, M6, r8[i11]));
                    M7 = Math.round(pl.W1(f, M7, this.E0));
                }
            }
            cc4VarArr[i11].measure(View.MeasureSpec.makeMeasureSpec(M6, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(M7, TLObject.FLAG_30));
            i11++;
        }
        for (TextView textView4 : this.e) {
            textView4.measure(View.MeasureSpec.makeMeasureSpec(this.a0 == 2 ? pl.M(40.0f) : pl.M(64.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pl.M(16.0f), TLObject.FLAG_30));
        }
        setMeasuredDimension(size, Math.round(pl.W1(f, this.g0, this.h0)));
    }

    public final boolean p(int i) {
        if (this.d0 < 1.0f) {
            return false;
        }
        ArrayList arrayList = this.M;
        return i < arrayList.size() && ((bf0) arrayList.get(i)).getImageReceiver().C();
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
            Point point = pl.q;
            int min = (int) (Math.min(point.x, point.y) / pl.p);
            strArr[i] = min + "_" + ((int) (min * 1.34f));
            e97 e97Var = (e97) arrayList.get(i);
            boolean h = h(e97Var);
            ArrayList arrayList2 = this.M;
            if (h) {
                bf0 bf0Var = (bf0) arrayList2.get(i);
                String str = this.I0[i];
                boolean z2 = this.d0 >= 1.0f ? r2 : z;
                TLRPC.Document F0 = e97Var.F0();
                lr5 lr5Var = null;
                TLRPC.PhotoSize x = ze4.x(F0.thumbs, pl.Z0(z), z, null, r2);
                TLRPC.PhotoSize x2 = ze4.x(F0.thumbs, 40, z, null, z);
                ImageReceiver imageReceiver = bf0Var.getImageReceiver();
                imageReceiver.x0 = r2;
                imageReceiver.u0 = z2;
                imageReceiver.M(r2);
                lr5 b = lr5.b(F0);
                lr5 c = lr5.c(x, F0);
                if (x2 != null && x2 != x) {
                    lr5Var = lr5.c(x2, F0);
                }
                imageReceiver.Y(b, "g", c, str, lr5Var, tg4.p(str, "_b"), e97Var.I1, F0.size, null, e97Var, 0);
                if (z2) {
                    imageReceiver.w0(false);
                }
            } else {
                y((bf0) arrayList2.get(i), e97Var, pl.Z0(z), false, this.I0[i], false);
            }
            i++;
            r2 = 1;
            z = false;
        }
        for (int i2 = 0; i2 < this.a0 && i2 < arrayList.size(); i2++) {
            y(this.d[i2], (e97) arrayList.get(i2), pl.Z0(false), false, this.I0[i2], true);
        }
        this.O0 = this.d0 >= 1.0f;
        C();
    }

    public final void r(View view, float f, float f2, float f3) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        view.setPivotX(ag6.a0 ? measuredWidth : 0.0f);
        view.setPivotY(0.0f);
        view.setScaleX(f3);
        view.setScaleY(f3);
        if (ag6.a0) {
            f = (getMeasuredWidth() - f) - measuredWidth;
        }
        int floor = (int) Math.floor(f);
        int floor2 = (int) Math.floor(f2);
        view.layout(floor, floor2, measuredWidth + floor, measuredHeight + floor2);
        view.setTranslationX(f - floor);
        view.setTranslationY(f2 - floor2);
    }

    public void setHost(ec4 ec4Var) {
        this.P = ec4Var;
    }

    public void setMessage(e97 e97Var) {
        x(e97Var, null);
    }

    @Override // my5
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
        ec4 ec4Var;
        boolean z;
        TLRPC.Message message = this.Q.k;
        ec4 ec4Var2 = this.P;
        if (ec4Var2 != null) {
            gr7 gr7Var = (gr7) ec4Var2;
            if (gr7Var.n3 == 0) {
                i = gr7Var.E3.o0.k(message);
                this.E = i;
                ec4Var = this.P;
                String str = null;
                if (ec4Var != null) {
                    e97 e97Var = this.Q;
                    gr7 gr7Var2 = (gr7) ec4Var;
                    if (gr7Var2.n3 == 0) {
                        str = gr7Var2.E3.o0.j(e97Var.k);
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
        ec4Var = this.P;
        String str2 = null;
        if (ec4Var != null) {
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
            dc4[] dc4VarArr = this.B0;
            if (i >= dc4VarArr.length) {
                return;
            }
            dc4 dc4Var = dc4VarArr[i];
            if (dc4Var != null) {
                dc4Var.b.recycle();
            }
            dc4VarArr[i] = null;
            i++;
        }
    }

    public final void x(e97 e97Var, ArrayList arrayList) {
        String str;
        int i;
        int e;
        CharSequence charSequence;
        TextView[] textViewArr;
        cc4[] cc4VarArr;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int i2;
        ArrayList arrayList4 = arrayList;
        a();
        this.Q = e97Var;
        TLRPC.Message message = e97Var.k;
        long B0 = e97.B0(message);
        int i3 = this.a;
        TLObject M0 = B0 < 0 ? kh7.s1(i3).M0(Long.valueOf(-B0)) : kh7.s1(i3).X1(Long.valueOf(B0));
        pc0 pc0Var = new pc0((hvb) null);
        if (M0 instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) M0;
            pc0Var.p(chat);
            str = chat.title;
            i = ne2.F(chat);
        } else if (M0 instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) M0;
            pc0Var.q(user);
            str = bjc.r(user);
            i = bjc.f(user);
        } else {
            str = "";
            i = 0;
        }
        hvb hvbVar = this.b;
        if (i < 7) {
            e = lvb.v0(lvb.r8[i], hvbVar);
        } else {
            bh7 bh7Var = kh7.s1(i3).H3;
            ah7 d = bh7Var != null ? bh7Var.d(i) : null;
            e = d != null ? d.e(0, hvbVar) : lvb.v0(lvb.r8[0], hvbVar);
        }
        this.c0 = e;
        this.c.g(M0, pc0Var);
        ArrayList arrayList5 = e97Var.a2;
        if (arrayList5 == null || arrayList5.isEmpty() || (charSequence = pl.x1(str, arrayList5, hvbVar)) == null) {
            charSequence = str;
        }
        TextView textView = this.h;
        textView.setText(ux3.m(charSequence, textView.getPaint().getFontMetricsInt(), false, null, 0));
        long j = message.date;
        long currentTimeMillis = (System.currentTimeMillis() / 1000) - j;
        String P = (currentTimeMillis < 3600 || currentTimeMillis >= 86400) ? ag6.P(j) : ag6.G((int) (currentTimeMillis / 3600), "ShortHoursAgo", new Object[0]);
        TextView textView2 = this.n;
        textView2.setText(P);
        int i4 = message.views;
        String S = i4 > 0 ? ag6.S(null, i4) : null;
        TextView textView3 = this.r;
        textView3.setText(S);
        textView3.setVisibility(message.views > 0 ? 0 : 8);
        this.S = arrayList4;
        boolean z = true;
        if (arrayList4 == null || arrayList4.size() <= 1) {
            arrayList4 = new ArrayList(1);
            arrayList4.add(e97Var);
        }
        this.R = arrayList4;
        ArrayList arrayList6 = this.O;
        arrayList6.clear();
        int size = arrayList4.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList4.get(i5);
            i5++;
            e97 e97Var2 = (e97) obj;
            if (o(e97Var2)) {
                arrayList6.add(e97Var2);
            }
        }
        i();
        v();
        d();
        g();
        this.a0 = 0;
        int i6 = 0;
        while (true) {
            textViewArr = this.e;
            if (i6 >= textViewArr.length) {
                break;
            }
            ac4 ac4Var = (ac4) textViewArr[i6];
            ac4Var.c(false, false);
            ac4Var.a = null;
            this.f[i6] = false;
            i6++;
        }
        int i7 = 0;
        while (true) {
            int size2 = arrayList4.size();
            cc4VarArr = this.d;
            if (i7 >= size2 || (i2 = this.a0) >= cc4VarArr.length) {
                break;
            }
            cc4 cc4Var = cc4VarArr[i2];
            cc4Var.setImageDrawable(null);
            if (y(cc4Var, (e97) arrayList4.get(i7), pl.M(72.0f), true, "72_72", false)) {
                textViewArr[this.a0].setText(E((e97) arrayList4.get(i7)));
                boolean z2 = e97.L4(((e97) arrayList4.get(i7)).k) && !h((e97) arrayList4.get(i7));
                if (cc4Var.H != z2) {
                    cc4Var.H = z2;
                    cc4Var.invalidate();
                }
                this.a0++;
            }
            i7++;
        }
        this.T = this.a0 > 0;
        int i8 = 0;
        while (i8 < cc4VarArr.length) {
            cc4VarArr[i8].setVisibility(i8 < this.a0 ? 0 : 8);
            if (i8 >= this.a0) {
                cc4VarArr[i8].setImageDrawable(null);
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
            cc4 cc4Var2 = new cc4(getContext());
            cc4Var2.setRoundRadius(pl.M(10.0f));
            cc4Var2.getImageReceiver().l1 = (byte) 2;
            cc4Var2.getImageReceiver().h1 = new wb4(this);
            cc4Var2.setTag(Integer.valueOf(arrayList2.size()));
            arrayList2.add(cc4Var2);
            hd hdVar = this.L;
            hdVar.addView(cc4Var2);
            ac4 ac4Var2 = new ac4(getContext());
            z(ac4Var2, 12, lvb.G6);
            ac4Var2.setTextColor(-1);
            ac4Var2.setGravity(17);
            ac4Var2.setTag(Integer.valueOf(arrayList3.size()));
            arrayList3.add(ac4Var2);
            hdVar.addView(ac4Var2);
        }
        int i10 = 0;
        while (i10 < arrayList2.size()) {
            bf0 bf0Var = (bf0) arrayList2.get(i10);
            TextView textView5 = (TextView) arrayList3.get(i10);
            bf0Var.setImageDrawable(null);
            boolean z4 = i10 < arrayList6.size() ? z : false;
            bf0Var.setVisibility(z4 ? 0 : 8);
            String E = z4 ? E((e97) arrayList6.get(i10)) : null;
            ac4 ac4Var3 = (ac4) textView5;
            ac4Var3.c(false, false);
            ac4Var3.a = null;
            textView5.setText(E);
            textView5.setVisibility(TextUtils.isEmpty(E) ? 8 : 0);
            cc4 cc4Var3 = (cc4) bf0Var;
            boolean z5 = z4 && e97.L4(((e97) arrayList6.get(i10)).k) && !h((e97) arrayList6.get(i10));
            if (cc4Var3.H != z5) {
                cc4Var3.H = z5;
                cc4Var3.invalidate();
            }
            i10++;
            z = true;
        }
        pl.r(this.N0);
        setContentDescription(str + ", " + ((Object) textView2.getText()) + ", " + ((Object) this.s.getText()));
        ec4 ec4Var = this.P;
        if (ec4Var != null) {
            gr7 gr7Var = (gr7) ec4Var;
            lr7 lr7Var = gr7Var.E3;
            ir7 ir7Var = (ir7) lr7Var.W.get(lr7.w1(gr7Var.n3, e97Var));
            if (ir7Var == null) {
                ir7Var = lr7Var.V;
            }
            this.d0 = Math.max(0.0f, Math.min(1.0f, ir7Var.a));
            gr7 gr7Var2 = (gr7) this.P;
            ir7 ir7Var2 = (ir7) gr7Var2.E3.X.get(lr7.w1(gr7Var2.n3, e97Var));
            this.e0 = Math.max(0.0f, Math.min(1.0f, ir7Var2 != null ? ir7Var2.a : 0.0f));
        }
        if (this.d0 > 0.0f) {
            q();
        }
        requestLayout();
    }

    public final void z(TextView textView, int i, int i2) {
        textView.setTextSize(1, i);
        jwb.X(textView, i2, this.b);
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
