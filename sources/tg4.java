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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class tg4 extends FrameLayout implements x56 {
    public static final /* synthetic */ int U0 = 0;
    public float A0;
    public float B0;
    public boolean C0;
    public final Rect D0;
    public final og4[] E0;
    public int F0;
    public int G0;
    public int H;
    public int H0;
    public String I;
    public int I0;
    public boolean J;
    public int[] J0;
    public final Drawable K;
    public int[] K0;
    public final b6 L;
    public String[] L0;
    public final ah4 M;
    public float M0;
    public final jg4 N;
    public final Paint N0;
    public final ld O;
    public final TextPaint O0;
    public final ArrayList P;
    public Drawable P0;
    public final ArrayList Q;
    public final gg4 Q0;
    public final ArrayList R;
    public boolean R0;
    public pg4 S;
    public boolean S0;
    public ug7 T;
    public boolean T0;
    public ArrayList U;
    public ArrayList V;
    public boolean W;
    public final int a;
    public boolean a0;
    public final f6c b;
    public boolean b0;
    public final xf0 c;
    public boolean c0;
    public final ng4[] d;
    public int d0;
    public final TextView[] e;
    public boolean e0;
    public final boolean[] f;
    public int f0;
    public float g0;
    public final TextView h;
    public float h0;
    public float i0;
    public int j0;
    public int k0;
    public int l0;
    public int m0;
    public final TextView n;
    public int n0;
    public float o0;
    public ValueAnimator p0;
    public float q0;
    public final TextView r;
    public float r0;
    public final bn s;
    public float s0;
    public float t0;
    public float u0;
    public float v0;
    public final TextView w;
    public float w0;
    public final sg4 x;
    public float x0;
    public final sg4 y;
    public float y0;
    public boolean z0;

    /* JADX WARN: Multi-variable type inference failed */
    public tg4(int i, f6c f6cVar, Context context) {
        super(context);
        this.d = new ng4[3];
        this.e = new TextView[3];
        this.f = new boolean[3];
        this.P = new ArrayList();
        this.Q = new ArrayList();
        this.R = new ArrayList();
        this.i0 = 1.0f;
        this.o0 = 1.0f;
        this.D0 = new Rect();
        this.E0 = new og4[4];
        int i2 = 0;
        this.J0 = new int[0];
        this.K0 = new int[0];
        this.L0 = new String[0];
        final byte b = 1;
        this.N0 = new Paint(1);
        this.O0 = new TextPaint(1);
        this.Q0 = new gg4(this, (byte) 0);
        this.a = i;
        this.b = f6cVar;
        setWillNotDraw(false);
        xf0 xf0Var = new xf0(context);
        this.c = xf0Var;
        xf0Var.setRoundRadius(cm.M(8.0f));
        addView(xf0Var);
        int i3 = j6c.A6;
        TextView textView = new TextView(context);
        z(textView, 15, i3);
        this.h = textView;
        v18.i(textView);
        textView.setTypeface(cm.o());
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        addView(textView);
        int i4 = j6c.k9;
        TextView textView2 = new TextView(context);
        z(textView2, 13, i4);
        this.n = textView2;
        textView2.setSingleLine(true);
        addView(textView2);
        TextView textView3 = new TextView(context);
        z(textView3, 13, i4);
        this.r = textView3;
        textView3.setSingleLine(true);
        textView3.setCompoundDrawablePadding(cm.M(3.0f));
        Drawable mutate = context.getDrawable(R.drawable.msg_views).mutate();
        this.K = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(j6c.u0(i4, f6cVar), PorterDuff.Mode.SRC_IN));
        mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
        textView3.setCompoundDrawables(mutate, null, null, null);
        addView(textView3);
        sg4 sg4Var = new sg4(i4, f6cVar, context);
        this.x = sg4Var;
        sg4Var.setSingleLine(true);
        sg4Var.setEllipsize(truncateAt);
        addView(sg4Var);
        sg4 sg4Var2 = new sg4(j6c.s6, f6cVar, context);
        this.y = sg4Var2;
        sg4Var2.setMaxLines(2);
        sg4Var2.setEllipsize(truncateAt);
        int i5 = j6c.D6;
        sg4Var2.setLinkTextColor(j6c.u0(i5, f6cVar));
        addView(sg4Var2);
        bn bnVar = new bn(context);
        bnVar.setCacheType(26);
        z(bnVar, 15, j6c.a9);
        this.s = bnVar;
        v18.i(bnVar);
        bnVar.setMaxLines(3);
        bnVar.setEllipsize(truncateAt);
        bnVar.setGravity(8388659);
        addView(bnVar);
        b6 b6Var = new b6(context, (byte) 13);
        this.L = b6Var;
        final ah4 ah4Var = new ah4(context, f6cVar);
        this.M = ah4Var;
        ah4Var.setMonoCopier(new hg4(this));
        final Object[] objArr = 0 == true ? 1 : 0;
        ah4Var.setOnLinkPressListener(new li6(this) { // from class: ig4
            public final /* synthetic */ tg4 b;

            {
                this.b = this;
            }

            @Override // li6
            public final void a(ClickableSpan clickableSpan) {
                ug7 ug7Var;
                String url;
                byte b2 = objArr;
                tg4 tg4Var = this.b;
                switch (b2) {
                    case 0:
                        pg4 pg4Var = tg4Var.S;
                        if (pg4Var != null && (ug7Var = tg4Var.T) != null) {
                            if (!((kz7) pg4Var).X1(ug7Var, clickableSpan)) {
                                ((kz7) tg4Var.S).v3.f(ah4Var, tg4Var.T, tg4Var.U, clickableSpan, false);
                                break;
                            }
                        } else {
                            clickableSpan.onClick(tg4Var.M);
                            break;
                        }
                        break;
                    default:
                        if (tg4Var.S != null && tg4Var.T != null) {
                            ah4 ah4Var2 = ah4Var;
                            ah4Var2.performHapticFeedback(0);
                            pg4 pg4Var2 = tg4Var.S;
                            ug7 ug7Var2 = tg4Var.T;
                            ArrayList arrayList = tg4Var.U;
                            kz7 kz7Var = (kz7) pg4Var2;
                            pz7 pz7Var = kz7Var.I3;
                            mz7 mz7Var = (mz7) pz7Var.Z.get(pz7.K1(kz7Var.r3, ug7Var2));
                            if (!(mz7Var != null ? mz7Var.b() : pz7Var.Y.b())) {
                                e08 e08Var = kz7Var.v3;
                                pz7 pz7Var2 = e08Var.a;
                                if (clickableSpan != null && pz7Var2.getParentActivity() != null) {
                                    if (!(clickableSpan instanceof grc)) {
                                        if (!(clickableSpan instanceof hw4)) {
                                            if (!(clickableSpan instanceof drc)) {
                                                if ((clickableSpan instanceof URLSpan) && (url = ((URLSpan) clickableSpan).getURL()) != null) {
                                                    if (!url.startsWith("tel:")) {
                                                        e08Var.k(ah4Var2, ug7Var2, arrayList, clickableSpan, url);
                                                        break;
                                                    } else {
                                                        e08Var.l(ah4Var2, clickableSpan, url.substring(4));
                                                        break;
                                                    }
                                                }
                                            } else {
                                                String url2 = ((drc) clickableSpan).getURL();
                                                if (url2 != null) {
                                                    if (!url2.startsWith("tel:")) {
                                                        if (!url2.startsWith("tonaddress:")) {
                                                            if (!url2.startsWith("card:")) {
                                                                if (!url2.startsWith("/") && !url2.startsWith(MediaStreamTrack.VIDEO_TRACK_KIND) && !url2.startsWith(MediaStreamTrack.AUDIO_TRACK_KIND)) {
                                                                    if (!url2.startsWith("@")) {
                                                                        e08Var.k(ah4Var2, ug7Var2, arrayList, clickableSpan, url2);
                                                                        break;
                                                                    } else {
                                                                        String substring = url2.substring(1);
                                                                        zu1 d = e08Var.d(ah4Var2, clickableSpan);
                                                                        TLObject c2 = e08Var.a().c2(substring);
                                                                        so1 so1Var = new so1(e08Var, d, ah4Var2, substring, clickableSpan, (byte) 7);
                                                                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(pz7Var2.getCurrentAccount());
                                                                        TL_account.checkUsername checkusername = new TL_account.checkUsername();
                                                                        checkusername.username = substring;
                                                                        d.b = new ww2(connectionsManager, connectionsManager.sendRequest(checkusername, new lp0((Object) e08Var, (Object) c2, (Object) so1Var, (Object) substring, (Object) connectionsManager, (Object) d, (byte) 3)), (byte) 2);
                                                                        d.d();
                                                                        break;
                                                                    }
                                                                }
                                                            } else {
                                                                e08Var.i(ah4Var2, clickableSpan, url2.substring(5));
                                                                break;
                                                            }
                                                        } else {
                                                            e08Var.m(ah4Var2, clickableSpan, url2.substring(11));
                                                            break;
                                                        }
                                                    } else {
                                                        e08Var.l(ah4Var2, clickableSpan, url2.substring(4));
                                                        break;
                                                    }
                                                }
                                            }
                                        } else {
                                            hw4 hw4Var = (hw4) clickableSpan;
                                            e08Var.j(ah4Var2, ug7Var2, arrayList, hw4Var, hw4Var.b);
                                            break;
                                        }
                                    } else if (!e08Var.c(ug7Var2, clickableSpan)) {
                                        e08Var.f(ah4Var2, ug7Var2, arrayList, clickableSpan, true);
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                }
            }
        });
        ah4Var.setOnLinkLongPressListener(new li6(this) { // from class: ig4
            public final /* synthetic */ tg4 b;

            {
                this.b = this;
            }

            @Override // li6
            public final void a(ClickableSpan clickableSpan) {
                ug7 ug7Var;
                String url;
                byte b2 = b;
                tg4 tg4Var = this.b;
                switch (b2) {
                    case 0:
                        pg4 pg4Var = tg4Var.S;
                        if (pg4Var != null && (ug7Var = tg4Var.T) != null) {
                            if (!((kz7) pg4Var).X1(ug7Var, clickableSpan)) {
                                ((kz7) tg4Var.S).v3.f(ah4Var, tg4Var.T, tg4Var.U, clickableSpan, false);
                                break;
                            }
                        } else {
                            clickableSpan.onClick(tg4Var.M);
                            break;
                        }
                        break;
                    default:
                        if (tg4Var.S != null && tg4Var.T != null) {
                            ah4 ah4Var2 = ah4Var;
                            ah4Var2.performHapticFeedback(0);
                            pg4 pg4Var2 = tg4Var.S;
                            ug7 ug7Var2 = tg4Var.T;
                            ArrayList arrayList = tg4Var.U;
                            kz7 kz7Var = (kz7) pg4Var2;
                            pz7 pz7Var = kz7Var.I3;
                            mz7 mz7Var = (mz7) pz7Var.Z.get(pz7.K1(kz7Var.r3, ug7Var2));
                            if (!(mz7Var != null ? mz7Var.b() : pz7Var.Y.b())) {
                                e08 e08Var = kz7Var.v3;
                                pz7 pz7Var2 = e08Var.a;
                                if (clickableSpan != null && pz7Var2.getParentActivity() != null) {
                                    if (!(clickableSpan instanceof grc)) {
                                        if (!(clickableSpan instanceof hw4)) {
                                            if (!(clickableSpan instanceof drc)) {
                                                if ((clickableSpan instanceof URLSpan) && (url = ((URLSpan) clickableSpan).getURL()) != null) {
                                                    if (!url.startsWith("tel:")) {
                                                        e08Var.k(ah4Var2, ug7Var2, arrayList, clickableSpan, url);
                                                        break;
                                                    } else {
                                                        e08Var.l(ah4Var2, clickableSpan, url.substring(4));
                                                        break;
                                                    }
                                                }
                                            } else {
                                                String url2 = ((drc) clickableSpan).getURL();
                                                if (url2 != null) {
                                                    if (!url2.startsWith("tel:")) {
                                                        if (!url2.startsWith("tonaddress:")) {
                                                            if (!url2.startsWith("card:")) {
                                                                if (!url2.startsWith("/") && !url2.startsWith(MediaStreamTrack.VIDEO_TRACK_KIND) && !url2.startsWith(MediaStreamTrack.AUDIO_TRACK_KIND)) {
                                                                    if (!url2.startsWith("@")) {
                                                                        e08Var.k(ah4Var2, ug7Var2, arrayList, clickableSpan, url2);
                                                                        break;
                                                                    } else {
                                                                        String substring = url2.substring(1);
                                                                        zu1 d = e08Var.d(ah4Var2, clickableSpan);
                                                                        TLObject c2 = e08Var.a().c2(substring);
                                                                        so1 so1Var = new so1(e08Var, d, ah4Var2, substring, clickableSpan, (byte) 7);
                                                                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(pz7Var2.getCurrentAccount());
                                                                        TL_account.checkUsername checkusername = new TL_account.checkUsername();
                                                                        checkusername.username = substring;
                                                                        d.b = new ww2(connectionsManager, connectionsManager.sendRequest(checkusername, new lp0((Object) e08Var, (Object) c2, (Object) so1Var, (Object) substring, (Object) connectionsManager, (Object) d, (byte) 3)), (byte) 2);
                                                                        d.d();
                                                                        break;
                                                                    }
                                                                }
                                                            } else {
                                                                e08Var.i(ah4Var2, clickableSpan, url2.substring(5));
                                                                break;
                                                            }
                                                        } else {
                                                            e08Var.m(ah4Var2, clickableSpan, url2.substring(11));
                                                            break;
                                                        }
                                                    } else {
                                                        e08Var.l(ah4Var2, clickableSpan, url2.substring(4));
                                                        break;
                                                    }
                                                }
                                            }
                                        } else {
                                            hw4 hw4Var = (hw4) clickableSpan;
                                            e08Var.j(ah4Var2, ug7Var2, arrayList, hw4Var, hw4Var.b);
                                            break;
                                        }
                                    } else if (!e08Var.c(ug7Var2, clickableSpan)) {
                                        e08Var.f(ah4Var2, ug7Var2, arrayList, clickableSpan, true);
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                }
            }
        });
        ah4Var.setTextSize(1, hwa.S0);
        m7c.X(ah4Var, i3, f6cVar);
        ah4Var.setLinkTextColor(j6c.u0(i5, f6cVar));
        ah4Var.setIncludeFontPadding(false);
        ah4Var.setGravity(8388659);
        v18.i(ah4Var);
        b6Var.addView(ah4Var);
        addView(b6Var);
        int i6 = j6c.h6;
        TextView textView4 = new TextView(context);
        z(textView4, 15, i6);
        this.w = textView4;
        textView4.setText(on6.M0(2131744937, null));
        textView4.setSingleLine(true);
        addView(textView4);
        ld ldVar = new ld((byte) 20, context, (Object) this);
        this.O = ldVar;
        jg4 jg4Var = new jg4(context, (byte) 0);
        this.N = jg4Var;
        jg4Var.setHorizontalScrollBarEnabled(false);
        jg4Var.setLayoutDirection(0);
        jg4Var.addView(ldVar, new FrameLayout.LayoutParams(-2, -1));
        jg4Var.setVisibility(4);
        jg4Var.setOnScrollChangeListener(new cw(this, b));
        addView(jg4Var);
        int i7 = 0;
        while (true) {
            ng4[] ng4VarArr = this.d;
            if (i7 >= ng4VarArr.length) {
                break;
            }
            ng4 ng4Var = new ng4(context);
            ng4VarArr[i7] = ng4Var;
            ng4Var.setRoundRadius(cm.M(8.0f));
            ng4Var.getImageReceiver().n1 = (byte) 1;
            addView(ng4Var);
            i7++;
        }
        while (true) {
            TextView[] textViewArr = this.e;
            if (i2 >= textViewArr.length) {
                this.O0.setTextSize(cm.M(12.0f));
                this.O0.setTypeface(cm.o());
                this.O0.setColor(-1);
                a();
                return;
            }
            TextView lg4Var = new lg4(context);
            z(lg4Var, 12, j6c.A6);
            lg4Var.setTextColor(-1);
            lg4Var.setGravity(17);
            textViewArr[i2] = lg4Var;
            addView(lg4Var);
            i2++;
        }
    }

    public static String E(ug7 ug7Var) {
        TLRPC.Document F0 = ug7Var.F0();
        if (ug7.Q4(ug7Var.k) && F0 != null) {
            ArrayList<TLRPC.DocumentAttribute> arrayList = F0.attributes;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i);
                i++;
                TLRPC.DocumentAttribute documentAttribute2 = documentAttribute;
                if (documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo) {
                    return cm.h0((int) documentAttribute2.duration, false, false);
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
            spannableStringBuilder.setSpan(new qg4(textPaint.getFontMetricsInt(), i), 0, spannableStringBuilder.length(), 18);
            charSequence2 = spannableStringBuilder;
        }
        return charSequence2;
    }

    public static SpannableStringBuilder G(CharSequence charSequence, TextPaint textPaint, float f, int i) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("￼ ");
        mq2 mq2Var = new mq2(R.drawable.msg_translate, 0);
        mq2Var.c(Math.round(textPaint.getTextSize() * 1.15f));
        mq2Var.s = f;
        if (i != 0) {
            mq2Var.y = i;
        }
        spannableStringBuilder.setSpan(mq2Var, 0, 1, 33);
        spannableStringBuilder.append(charSequence);
        return spannableStringBuilder;
    }

    public static float c(ug7 ug7Var) {
        int i;
        int i2;
        TLRPC.Document F0 = ug7Var.F0();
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
            TLRPC.Photo s = s(ug7Var);
            ArrayList<TLRPC.PhotoSize> arrayList2 = s != null ? s.sizes : F0 != null ? F0.thumbs : null;
            TLRPC.PhotoSize x = arrayList2 != null ? kj4.x(arrayList2, cm.a1(false), false, null, false) : null;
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
        return cm.M(hwa.S0 + 44);
    }

    public static int n() {
        return on6.a0 ? cm.M(14.0f) : l();
    }

    public static boolean o(ug7 ug7Var) {
        if (ug7Var.I1 != null) {
            return true;
        }
        if (s(ug7Var) != null) {
            return !r0.sizes.isEmpty();
        }
        TLRPC.Document F0 = ug7Var.F0();
        return (F0 == null || F0.thumbs.isEmpty()) ? false : true;
    }

    public static TLRPC.Photo s(ug7 ug7Var) {
        TLRPC.WebPage webPage;
        TLRPC.Message message = ug7Var.k;
        if (message != null && message.rich_message != null) {
            return ug7.D1(message);
        }
        TLRPC.MessageMedia o1 = ug7.o1(message);
        TLRPC.Photo photo = o1 != null ? o1.photo : null;
        return (photo != null || o1 == null || (webPage = o1.webpage) == null) ? photo : webPage.photo;
    }

    public static int t() {
        return Math.max(11, hwa.S0 - 1);
    }

    public static float u(float f, float f2, float f3) {
        return Math.max(0.0f, Math.min(1.0f, (f - f2) / (f3 - f2)));
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean y(xf0 xf0Var, ug7 ug7Var, int i, boolean z, String str, boolean z2) {
        BitmapDrawable bitmapDrawable;
        qy5 qy5Var;
        qy5 qy5Var2;
        boolean z3;
        String str2;
        String q;
        String str3;
        BitmapDrawable bitmapDrawable2 = ug7Var.I1;
        TLRPC.Photo s = s(ug7Var);
        TLRPC.Document F0 = ug7Var.F0();
        qy5 qy5Var3 = null;
        if (s != null) {
            TLRPC.PhotoSize x = kj4.x(s.sizes, i, z, null, true);
            qy5 i2 = x != null ? qy5.i(x, s) : null;
            if (bitmapDrawable2 == null) {
                bitmapDrawable2 = py5.i(s.sizes);
            }
            TLRPC.PhotoSize x2 = (z2 || i > cm.M(72.0f)) ? kj4.x(s.sizes, cm.M(72.0f), true, null, true) : kj4.x(s.sizes, 40, false, null, false);
            if (x2 != null && x2 != x) {
                qy5Var3 = qy5.i(x2, s);
            }
            z3 = i > cm.M(72.0f) && x2 != null && x2.w >= 90;
            bitmapDrawable = bitmapDrawable2;
            qy5Var = i2;
        } else {
            if (F0 == null) {
                bitmapDrawable = bitmapDrawable2;
                qy5Var = null;
                qy5Var2 = null;
                z3 = false;
                if (qy5Var != null && bitmapDrawable == null && qy5Var2 == null) {
                    return false;
                }
                if (!z2) {
                    q = "72_72";
                    str2 = str;
                } else {
                    if (z3) {
                        str2 = str;
                        str3 = str2;
                        xf0Var.a.Y(qy5Var, str2, qy5Var2, str3, bitmapDrawable, 0L, null, ug7Var, 1);
                        xf0Var.f();
                        return true;
                    }
                    str2 = str;
                    q = nk4.q(str2, "_b");
                }
                str3 = q;
                xf0Var.a.Y(qy5Var, str2, qy5Var2, str3, bitmapDrawable, 0L, null, ug7Var, 1);
                xf0Var.f();
                return true;
            }
            TLRPC.PhotoSize x3 = kj4.x(F0.thumbs, i, z, null, true);
            qy5 c = x3 != null ? qy5.c(x3, F0) : null;
            if (bitmapDrawable2 == null) {
                bitmapDrawable2 = py5.i(F0.thumbs);
            }
            TLRPC.PhotoSize x4 = (z2 || i > cm.M(72.0f)) ? kj4.x(F0.thumbs, cm.M(72.0f), true, null, true) : kj4.x(F0.thumbs, 40, false, null, false);
            if (x4 != null && x4 != x3) {
                qy5Var3 = qy5.c(x4, F0);
            }
            z3 = i > cm.M(72.0f) && x4 != null && x4.w >= 90;
            bitmapDrawable = bitmapDrawable2;
            qy5Var = c;
        }
        qy5Var2 = qy5Var3;
        if (qy5Var != null) {
        }
        if (!z2) {
        }
        str3 = q;
        xf0Var.a.Y(qy5Var, str2, qy5Var2, str3, bitmapDrawable, 0L, null, ug7Var, 1);
        xf0Var.f();
        return true;
    }

    public final float A(float f, float f2) {
        float f3 = this.o0;
        return f3 >= 1.0f ? f2 : cm.U1(f, f2, f3);
    }

    public final void B() {
        ug7 ug7Var;
        pg4 pg4Var = this.S;
        if (pg4Var == null || (ug7Var = this.T) == null) {
            return;
        }
        kz7 kz7Var = (kz7) pg4Var;
        pz7 pz7Var = kz7Var.I3;
        mz7 mz7Var = (mz7) pz7Var.Z.get(pz7.K1(kz7Var.r3, ug7Var));
        if (mz7Var == null) {
            mz7Var = pz7Var.Y;
        }
        float f = mz7Var.a;
        kz7 kz7Var2 = (kz7) this.S;
        mz7 mz7Var2 = (mz7) kz7Var2.I3.a0.get(pz7.K1(kz7Var2.r3, this.T));
        float f2 = mz7Var2 != null ? mz7Var2.a : 0.0f;
        float max = Math.max(0.0f, Math.min(1.0f, f));
        float max2 = Math.max(0.0f, Math.min(1.0f, f2));
        if (this.g0 == max && this.h0 == max2) {
            return;
        }
        this.g0 = max;
        this.h0 = max2;
        boolean z = max >= 1.0f;
        if (this.b0 && z != this.R0) {
            this.R0 = z;
            int i = 0;
            while (true) {
                ArrayList arrayList = this.R;
                if (i >= arrayList.size()) {
                    break;
                }
                ArrayList arrayList2 = this.P;
                if (i >= arrayList2.size()) {
                    break;
                }
                if (ug7.Q4(((ug7) arrayList.get(i)).k)) {
                    ImageReceiver imageReceiver = ((xf0) arrayList2.get(i)).getImageReceiver();
                    imageReceiver.x0 = z;
                    if (z) {
                        imageReceiver.v0(false);
                    } else {
                        imageReceiver.w0();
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
        gg4 gg4Var = this.Q0;
        cm.r(gg4Var);
        if (isAttachedToWindow() && this.b0 && this.R0) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                ArrayList arrayList = this.R;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ArrayList arrayList2 = this.P;
                if (i2 >= arrayList2.size()) {
                    break;
                }
                if (ug7.Q4(((ug7) arrayList.get(i2)).k)) {
                    gn l = ((xf0) arrayList2.get(i2)).getImageReceiver().l();
                    if (l != null && (i = l.d[4]) > 0) {
                        ((lg4) this.Q.get(i2)).d(cm.h0(Math.max(0, (i - l.o()) / 1000), false, false));
                    }
                    z = true;
                }
                i2++;
            }
            if (z) {
                cm.g3(gg4Var, 250L);
            }
        }
    }

    public final void D(boolean z) {
        if (this.T != null) {
            int i = this.H;
            String str = this.I;
            boolean z2 = this.J;
            v();
            if (i == this.H && TextUtils.equals(str, this.I) && z2 == this.J) {
                return;
            }
            boolean z3 = z2 != this.J;
            boolean z4 = z && isAttachedToWindow() && isLaidOut() && getHeight() > 0;
            sg4 sg4Var = this.y;
            sg4 sg4Var2 = this.x;
            if (z4) {
                this.q0 = this.u0;
                this.r0 = this.v0;
                this.s0 = this.w0;
                this.t0 = this.x0;
                this.B0 = A(this.B0, this.A0);
                w();
                og4[] og4VarArr = this.E0;
                if (z3) {
                    og4VarArr[0] = og4.a(this.s);
                    og4 a = og4.a(this.L);
                    og4VarArr[1] = a;
                    if (a != null) {
                        a.c = true;
                    }
                }
                og4VarArr[2] = og4.a(sg4Var2);
                og4VarArr[3] = og4.a(sg4Var);
            }
            boolean z5 = sg4Var.getVisibility() == 0;
            boolean z6 = sg4Var2.getVisibility() == 0;
            if (z3) {
                e();
            }
            g();
            this.z0 = z4 && !z5 && sg4Var.getVisibility() == 0;
            this.C0 = z4 && !z6 && sg4Var2.getVisibility() == 0;
            if (!z4) {
                i();
                requestLayout();
                return;
            }
            ValueAnimator valueAnimator = this.p0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.o0 = 0.0f;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.p0 = ofFloat;
            ofFloat.addUpdateListener(new h12(this, (byte) 29));
            this.p0.addListener(new bk2(this, (byte) 23));
            boolean z7 = this.z0 || this.C0;
            this.p0.setDuration(z7 ? 380L : 320L);
            this.p0.setInterpolator(z7 ? i83.f : i83.h);
            this.p0.start();
            requestLayout();
        }
    }

    public final void a() {
        int i = this.I0;
        int i2 = hwa.S0;
        if (i == i2) {
            return;
        }
        this.I0 = i2;
        float f = (((i2 * 2.0f) + 13.0f) / 3.0f) * 0.8666667f;
        this.h.setTextSize(1, y40.A(i2, 2.0f, 13.0f, 3.0f));
        this.n.setTextSize(1, f);
        TextView textView = this.r;
        textView.setTextSize(1, f);
        float f2 = f / 13.0f;
        Drawable drawable = this.K;
        drawable.setBounds(0, 0, Math.round(drawable.getIntrinsicWidth() * f2), Math.round(drawable.getIntrinsicHeight() * f2));
        textView.setCompoundDrawables(drawable, null, null, null);
        this.s.setTextSize(1, t());
        this.M.setTextSize(1, hwa.S0);
        this.w.setTextSize(1, t());
        this.x.setTextSize(1, f);
        this.y.setTextSize(1, hwa.S0 - 1);
    }

    public final void b(boolean z) {
        int M = cm.M(8.0f);
        ng4[] ng4VarArr = this.d;
        if (!z) {
            ng4VarArr[0].getImageReceiver().q0(M, 0, 0, M);
            ng4VarArr[1].getImageReceiver().q0(0, M, 0, 0);
            ng4VarArr[2].getImageReceiver().q0(0, 0, M, 0);
        } else {
            for (ng4 ng4Var : ng4VarArr) {
                ng4Var.setRoundRadius(M);
            }
        }
    }

    @Override // x56
    public final void d(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        float M;
        float f4 = this.M0;
        if (f4 == 0.0f) {
            super.dispatchDraw(canvas);
            k(canvas);
            j(canvas);
            return;
        }
        boolean z = on6.a0;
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
        int i = j6c.xi;
        f6c f6cVar = this.b;
        int u0 = j6c.u0(i, f6cVar);
        Paint paint = this.N0;
        paint.setColor(u0);
        float f6 = height;
        canvas.drawRect(f2, 0.0f, f, f6, paint);
        if (this.P0 == null) {
            Drawable mutate = getContext().getDrawable(R.drawable.news_compact).mutate();
            this.P0 = mutate;
            mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        String M0 = on6.M0(2131747918, null);
        float min = Math.min(1.0f, f4 / cm.M(88.0f));
        if (z) {
            f3 = 2.0f;
            M = width - (cm.M(88.0f) / 2.0f);
        } else {
            f3 = 2.0f;
            M = cm.M(88.0f) / 2.0f;
        }
        float f7 = f6 / f3;
        canvas.save();
        canvas.clipRect(f2, 0.0f, f, f6);
        float U1 = cm.U1(0.6f, 1.0f, min) * (min >= 1.0f ? 1.1f : 1.0f);
        int M2 = cm.M(24.0f);
        canvas.save();
        canvas.scale(U1, U1, M, f7 - cm.M(8.0f));
        float f8 = M2 / f3;
        this.P0.setBounds((int) (M - f8), (int) ((f7 - cm.M(8.0f)) - f8), (int) (M + f8), (int) ((f7 - cm.M(8.0f)) + f8));
        int i2 = (int) (min * 255.0f);
        this.P0.setAlpha(i2);
        this.P0.draw(canvas);
        canvas.restore();
        TextPaint textPaint = this.O0;
        textPaint.setAlpha(i2);
        canvas.drawText(M0, M - (textPaint.measureText(M0) / f3), f7 + cm.M(18.0f), textPaint);
        canvas.restore();
        canvas.save();
        if (z) {
            f4 = -f4;
        }
        canvas.translate(f4, 0.0f);
        paint.setColor(j6c.u0(j6c.X5, f6cVar));
        canvas.drawRect(0.0f, 0.0f, width, f6, paint);
        super.dispatchDraw(canvas);
        k(canvas);
        j(canvas);
        canvas.restore();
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
    public final void e() {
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
        f6c f6cVar;
        float f;
        ArrayList<TLRPC.MessageEntity> arrayList2;
        CharSequence charSequence3;
        ?? r6;
        boolean isEmpty;
        ah4 ah4Var;
        CharSequence m;
        CharSequence F;
        CharSequence y1;
        ArrayList<TLRPC.MessageEntity> arrayList3;
        Object[] objArr;
        int i10;
        boolean o;
        ug7 ug7Var = this.T;
        TLRPC.Message message = ug7Var.k;
        long B0 = ug7.B0(message);
        ArrayList arrayList4 = ug7Var.a2;
        if (this.J) {
            TLRPC.TL_textWithEntities tL_textWithEntities = message.translatedText;
            str = tL_textWithEntities.text;
            arrayList = tL_textWithEntities.entities;
        } else {
            str = message.message;
            arrayList = message.entities;
        }
        ArrayList<TLRPC.MessageEntity> arrayList5 = arrayList;
        boolean z3 = TextUtils.isEmpty(str) && message.rich_message == null;
        if (!z3 || message.media == null || ug7Var.K3()) {
            i = -1;
        } else {
            ArrayList arrayList6 = this.V;
            TLRPC.MessageMedia messageMedia = ug7Var.k.media;
            i = ((messageMedia instanceof TLRPC.TL_messageMediaPoll) || (messageMedia instanceof TLRPC.TL_messageMediaToDo) || (messageMedia instanceof TLRPC.TL_messageMediaGame) || (messageMedia instanceof TLRPC.TL_messageMediaInvoice)) ? j6c.i9 : (ug7Var.D != 14 || (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) || (arrayList6 != null && arrayList6.size() > 1)) ? j6c.j9 : j6c.i9;
        }
        if (TextUtils.isEmpty(str)) {
            ArrayList arrayList7 = this.V;
            if (arrayList7 == null || arrayList7.size() <= 1) {
                charSequence = ug7Var.D == 14 ? y40.j("🎧 \u2068", ug7Var.x1(true), " - ", ug7Var.z1(true), "\u2069") : ug7Var.v;
            } else {
                int size = arrayList7.size();
                boolean z4 = false;
                int i11 = 0;
                while (i11 < size) {
                    Object obj = arrayList7.get(i11);
                    i11++;
                    ug7 ug7Var2 = (ug7) obj;
                    z4 |= ug7.Q4(ug7Var2.k) || ug7Var2.l4();
                }
                charSequence = on6.G(arrayList7.size(), z4 ? "Media" : "Photos", new Object[0]);
            }
        } else {
            charSequence = str;
        }
        if (charSequence == null) {
            charSequence = "";
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(charSequence);
        boolean isEmpty2 = TextUtils.isEmpty(str);
        bn bnVar = this.s;
        if (!isEmpty2 && arrayList5 != null && !arrayList5.isEmpty() && spannableStringBuilder2.length() == str.length()) {
            ug7.H5(spannableStringBuilder2, arrayList5, bnVar.getPaint().getFontMetricsInt(), false);
        }
        if (!z3 && ug7Var.z != null) {
            ArrayList arrayList8 = this.V;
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
                    if (o((ug7) obj2)) {
                        o = true;
                        break;
                    }
                }
            } else {
                o = o(ug7Var);
            }
            if (!o) {
                i2 = 0;
                spannableStringBuilder2.insert(0, (CharSequence) (ug7.Q4(ug7Var.k) ? "📹 " : ug7.W4(ug7Var.k) ? "🎤 " : ug7Var.N3() ? "🎧 " : ug7.W3(ug7Var.k) ? "🖼 " : "📎 "));
                j14[] j14VarArr = (j14[]) spannableStringBuilder2.getSpans(i2, spannableStringBuilder2.length(), j14.class);
                length = j14VarArr.length;
                for (i3 = i2; i3 < length; i3++) {
                    spannableStringBuilder2.removeSpan(j14VarArr[i3]);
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
                    ug7.b(spannableStringBuilder, arrayList5, false, true, false, false, 0);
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
                    if ((obj3 instanceof ClickableSpan) || (obj3 instanceof crc) || (obj3 instanceof TypefaceSpan) || (obj3 instanceof xn2) || (obj3 instanceof tn2) || (obj3 instanceof qh9) || (obj3 instanceof ParagraphStyle)) {
                        arrayList3 = arrayList5;
                        objArr = spans;
                        i10 = length2;
                        spannableStringBuilder.removeSpan(obj3);
                    } else if ((obj3 instanceof wqc) || ((obj3 instanceof StyleSpan) && ((StyleSpan) obj3).getStyle() == 1)) {
                        arrayList3 = arrayList5;
                        objArr = spans;
                        i10 = length2;
                        spannableStringBuilder.removeSpan(obj3);
                    } else {
                        if (obj3 instanceof b5c) {
                            a5c a5cVar = ((b5c) obj3).b;
                            arrayList3 = arrayList5;
                            if (a5cVar.b() == cm.o()) {
                                int spanStart = spannableStringBuilder.getSpanStart(obj3);
                                int spanEnd = spannableStringBuilder.getSpanEnd(obj3);
                                objArr = spans;
                                int spanFlags = spannableStringBuilder.getSpanFlags(obj3);
                                i10 = length2;
                                a5c a5cVar2 = new a5c(a5cVar);
                                a5cVar2.a &= -2;
                                spannableStringBuilder.removeSpan(obj3);
                                if (a5cVar2.a != 0) {
                                    spannableStringBuilder.setSpan(new b5c(a5cVar2, 0), spanStart, spanEnd, spanFlags);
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
                f6c f6cVar2 = this.b;
                i8 = i5;
                if (i8 < 0) {
                    i9 = 0;
                    spannableStringBuilder.setSpan(new bw4(i8, f6cVar2), 0, spannableStringBuilder.length(), 33);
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
                    charSequence2 = cm.y1(spannableStringBuilder, arrayList4, f6cVar2);
                }
                charSequence2 = spannableStringBuilder;
                bnVar.setText(F(t() != 15 ? Math.max(cm.M(1.0f), (int) (cm.M(19.0f) - bnVar.getPaint().getFontSpacing())) : cm.M(1.0f), bnVar.getPaint(), m14.m(charSequence2, bnVar.getPaint().getFontMetricsInt(), false, null, 0)));
                this.i0 = 1.0f;
                if (TextUtils.isEmpty(str)) {
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(str);
                    r6 = 0;
                    f6cVar = f6cVar2;
                    arrayList2 = arrayList9;
                    ug7.b(spannableStringBuilder3, arrayList2, false, true, false, false, 0);
                    charSequence3 = spannableStringBuilder3;
                    f = 1.0f;
                } else {
                    f6cVar = f6cVar2;
                    f = 1.0f;
                    Object obj4 = null;
                    arrayList2 = arrayList9;
                    if (!z || this.R.isEmpty()) {
                        charSequence3 = ug7Var.v;
                        r6 = obj4;
                        if (i8 >= 0) {
                            r6 = obj4;
                            if (!TextUtils.isEmpty(charSequence3)) {
                                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(charSequence3);
                                spannableStringBuilder4.setSpan(new bw4(i8, f6cVar), 0, spannableStringBuilder4.length(), 33);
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
                this.a0 = !isEmpty;
                if (!isEmpty && arrayList4 != null && !arrayList4.isEmpty() && (y1 = cm.y1(charSequence3, arrayList4, f6cVar)) != null) {
                    charSequence3 = y1;
                }
                boolean z5 = this.a0;
                ah4Var = this.M;
                m = !z5 ? m14.m(charSequence3, ah4Var.getPaint().getFontMetricsInt(), false, r6, 0) : r6;
                if (this.a0 && !TextUtils.isEmpty(str) && arrayList2 != null && !arrayList2.isEmpty() && m.length() == str.length()) {
                    m = ug7.H5(m, arrayList2, ah4Var.getPaint().getFontMetricsInt(), false);
                }
                ah4Var.setAccentColor(this.f0);
                F = !this.a0 ? F(cm.M(f), ah4Var.getPaint(), new SpannableStringBuilder(m)) : r6;
                boolean z6 = (!message.noforwards || ep7.s1(this.a).E2(B0)) ? z2 : false;
                ah4Var.W = false;
                ah4Var.a0 = false;
                ah4Var.e0 = 0;
                if (F != null) {
                    ah4Var.d0 = r6;
                    ah4Var.setText((CharSequence) r6);
                } else {
                    SpannableStringBuilder spannableStringBuilder5 = F instanceof SpannableStringBuilder ? (SpannableStringBuilder) F : new SpannableStringBuilder(F);
                    for (xn2 xn2Var : (xn2[]) spannableStringBuilder5.getSpans(0, spannableStringBuilder5.length(), xn2.class)) {
                        int spanStart2 = spannableStringBuilder5.getSpanStart(xn2Var);
                        int spanEnd2 = spannableStringBuilder5.getSpanEnd(xn2Var);
                        if (spanStart2 >= 0 && spanEnd2 > spanStart2) {
                            spannableStringBuilder5.setSpan(new wg4(xn2Var, spanStart2 == 0 ? z2 : false, (spanEnd2 >= spannableStringBuilder5.length() || spanEnd2 + 1 >= spannableStringBuilder5.length()) ? z2 : false, z6, ah4Var.getPaint()), spanStart2, spanEnd2, 33);
                        }
                    }
                    for (rh9 rh9Var : (rh9[]) spannableStringBuilder5.getSpans(0, spannableStringBuilder5.length(), rh9.class)) {
                        int spanStart3 = spannableStringBuilder5.getSpanStart(rh9Var);
                        int spanEnd3 = spannableStringBuilder5.getSpanEnd(rh9Var);
                        if (spanStart3 >= 0 && spanEnd3 > spanStart3) {
                            rh9Var.b = false;
                            spannableStringBuilder5.setSpan(new zg4(cm.M(hwa.S0 - 2)), spanStart3, spanEnd3, 33);
                        }
                    }
                    ah4Var.d0 = spannableStringBuilder5;
                    ah4Var.e(spannableStringBuilder5);
                    ah4Var.requestLayout();
                }
                ah4Var.setAlpha(f);
            }
        }
        i2 = 0;
        j14[] j14VarArr2 = (j14[]) spannableStringBuilder2.getSpans(i2, spannableStringBuilder2.length(), j14.class);
        length = j14VarArr2.length;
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
        f6c f6cVar22 = this.b;
        i8 = i5;
        if (i8 < 0) {
        }
        if (arrayList4 != null) {
        }
        z2 = true;
        charSequence2 = spannableStringBuilder;
        bnVar.setText(F(t() != 15 ? Math.max(cm.M(1.0f), (int) (cm.M(19.0f) - bnVar.getPaint().getFontSpacing())) : cm.M(1.0f), bnVar.getPaint(), m14.m(charSequence2, bnVar.getPaint().getFontMetricsInt(), false, null, 0)));
        this.i0 = 1.0f;
        if (TextUtils.isEmpty(str)) {
        }
        isEmpty = TextUtils.isEmpty(charSequence3);
        this.a0 = !isEmpty;
        if (!isEmpty) {
            charSequence3 = y1;
        }
        boolean z52 = this.a0;
        ah4Var = this.M;
        if (!z52) {
        }
        if (this.a0) {
            m = ug7.H5(m, arrayList2, ah4Var.getPaint().getFontMetricsInt(), false);
        }
        ah4Var.setAccentColor(this.f0);
        if (!this.a0) {
        }
        if (message.noforwards) {
        }
        ah4Var.W = false;
        ah4Var.a0 = false;
        ah4Var.e0 = 0;
        if (F != null) {
        }
        ah4Var.setAlpha(f);
    }

    @Override // x56
    public final void f(Canvas canvas, float f) {
        this.S0 = true;
        draw(canvas);
        this.S0 = false;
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
        sg4 sg4Var;
        SpannableStringBuilder G;
        String F0;
        int i2 = this.H;
        String str = this.I;
        String A0 = (str == null || "?".equals(str) || (F0 = rmc.F0(str, null, null, true)) == null) ? null : rmc.A0(F0);
        String M0 = i2 == 1 ? on6.M0(2131747861, null) : i2 == 2 ? A0 != null ? A0 : "" : null;
        boolean z2 = i2 == 1;
        sg4 sg4Var2 = this.x;
        if (sg4Var2.R != z2) {
            sg4Var2.R = z2;
            sg4Var2.invalidate();
        }
        sg4Var2.setText(M0 == null ? null : G(M0, sg4Var2.getPaint(), cm.M(1.0f), 0));
        this.A0 = i2 != 2 ? 0.0f : 1.0f;
        sg4Var2.setVisibility(M0 == null ? 8 : 0);
        if (i2 == 1) {
            charSequence = on6.M0(2131747862, null);
        } else {
            if (i2 == 2 || i2 == 3) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (i2 == 2) {
                    String str2 = this.I;
                    if (A0 == null) {
                        a0 = on6.M0(2131747865, null);
                    } else {
                        boolean[] zArr = new boolean[1];
                        String F02 = rmc.F0(str2, null, zArr, true);
                        a0 = (!zArr[0] || F02 == null) ? on6.a0(null, null, 2131747863, A0) : on6.a0(null, null, 2131747864, F02);
                    }
                    spannableStringBuilder.append((CharSequence) a0);
                    spannableStringBuilder.append((CharSequence) " ");
                }
                String M02 = on6.M0(i2 == 2 ? 2131744932 : 2131747880, null);
                int length = spannableStringBuilder.length();
                spannableStringBuilder.append((CharSequence) M02);
                int u0 = i2 == 3 ? j6c.u0(j6c.D6, this.b) : 0;
                spannableStringBuilder.setSpan(new a51(this, (byte) 5), length, spannableStringBuilder.length(), 33);
                i = u0;
                charSequence = spannableStringBuilder;
                z = i2 == 1;
                sg4Var = this.y;
                if (sg4Var.R != z) {
                    sg4Var.R = z;
                    sg4Var.invalidate();
                }
                G = charSequence != null ? G(charSequence, sg4Var.getPaint(), 0.0f, i) : null;
                if (i != 0 && wz8.B(G)) {
                    for (ClickableSpan clickableSpan : (ClickableSpan[]) G.getSpans(0, G.length(), ClickableSpan.class)) {
                        G.setSpan(clickableSpan, 0, G.getSpanEnd(clickableSpan), 33);
                    }
                }
                if (!TextUtils.equals(sg4Var.getText(), G != null ? G : "")) {
                    sg4Var.b.e(false);
                }
                sg4Var.setText(G);
                sg4Var.setVisibility(charSequence == null ? 8 : 0);
            }
            charSequence = null;
        }
        i = 0;
        if (i2 == 1) {
        }
        sg4Var = this.y;
        if (sg4Var.R != z) {
        }
        if (charSequence != null) {
        }
        if (i != 0) {
            while (r5 < r2) {
            }
        }
        if (!TextUtils.equals(sg4Var.getText(), G != null ? G : "")) {
        }
        sg4Var.setText(G);
        sg4Var.setVisibility(charSequence == null ? 8 : 0);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateDefaultLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    public ArrayList<ug7> getMedia() {
        return this.R;
    }

    public ug7 getMessage() {
        return this.T;
    }

    public int getMorphHeight() {
        return Math.round(cm.X1(this.g0, this.j0, this.k0));
    }

    public float getProgress() {
        return this.g0;
    }

    public float getShowMoreBottom() {
        TextView textView = this.w;
        return (textView.getScaleY() * textView.getMeasuredHeight()) + textView.getY();
    }

    public final boolean h(ug7 ug7Var) {
        if (!ug7.Q4(ug7Var.k) || ug7Var.l4()) {
            return false;
        }
        boolean z = hwa.a;
        if (!fk6.e(1024) || ug7Var.C3() || ug7Var.x2()) {
            return false;
        }
        if (ug7Var.z0 || ug7Var.y0) {
            return true;
        }
        return ug7Var.B() && bw3.q(this.a).d(ug7Var);
    }

    public final void i() {
        ValueAnimator valueAnimator = this.p0;
        if (valueAnimator != null) {
            this.p0 = null;
            valueAnimator.cancel();
        }
        this.o0 = 1.0f;
        this.z0 = false;
        this.C0 = false;
        w();
    }

    public final void j(Canvas canvas) {
        if (!this.e0 || this.S0) {
            return;
        }
        float X1 = cm.X1(this.g0, cm.M(14.0f), l());
        if (on6.a0) {
            canvas.drawLine(0.0f, getHeight() - 1, getWidth() - X1, getHeight() - 1, j6c.h0);
        } else {
            canvas.drawLine(X1, getHeight() - 1, getWidth(), getHeight() - 1, j6c.h0);
        }
    }

    public final void k(Canvas canvas) {
        if (this.o0 < 1.0f) {
            for (og4 og4Var : this.E0) {
                if (og4Var != null) {
                    Paint paint = og4Var.d;
                    Bitmap bitmap = og4Var.b;
                    View view = og4Var.a;
                    if (og4Var.e > 0.0f && !bitmap.isRecycled()) {
                        canvas.save();
                        canvas.translate(view.getLeft(), view.getTop());
                        canvas.concat(view.getMatrix());
                        paint.setAlpha((int) (Math.min(1.0f, og4Var.e) * 255.0f));
                        if (og4Var.c) {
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
        float f = this.o0;
        if (f >= 1.0f || this.E0[i] == null) {
            return 1.0f;
        }
        return f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        D(false);
        if (this.b0) {
            C();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        i();
        cm.r(this.Q0);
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
        sg4 sg4Var;
        float f3;
        float A;
        og4 og4Var;
        og4 og4Var2;
        int i5;
        og4 og4Var3;
        og4 og4Var4;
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
        float f6 = this.g0;
        boolean z6 = on6.a0;
        int round = Math.round(((((hwa.S0 * 2.0f) + 13.0f) / 3.0f) * 16.0f) / 15.0f);
        int i11 = hwa.S0 + 20;
        float f7 = round;
        int M3 = cm.M(f7);
        View view = this.n;
        int measuredHeight = view.getMeasuredHeight();
        TextView textView = this.h;
        float max = (Math.max(M3, Math.max(measuredHeight, Math.round(textView.getMeasuredHeight() * 0.8666667f))) / 2.0f) + cm.M(10.0f);
        float M4 = cm.M(12.0f);
        int M5 = cm.M(20.0f);
        int measuredHeight2 = textView.getMeasuredHeight();
        int measuredHeight3 = view.getMeasuredHeight();
        View view2 = this.r;
        float U1 = cm.U1(max, (Math.max(M5, Math.max(measuredHeight2, Math.max(measuredHeight3, view2.getMeasuredHeight()))) / 2.0f) + M4, f6);
        float f8 = i11;
        int M6 = cm.M(f8) / 2;
        xf0 xf0Var = this.c;
        xf0Var.setRoundRadius(M6);
        r(xf0Var, cm.M(14.0f), cm.U1(max - (cm.M(f7) / 2.0f), cm.M(12.0f), f6), cm.U1(f7, f8, f6) / f8);
        float U12 = cm.U1(0.8666667f, 1.0f, this.g0);
        float measuredWidth2 = textView.getMeasuredWidth() * U12;
        int M7 = cm.M(round + 20);
        int l = l();
        textView.setTextColor(lq2.f(f6, j6c.u0(j6c.A6, this.b), this.f0));
        float X1 = cm.X1(f6, M7, l);
        r(textView, X1, U1 - ((textView.getMeasuredHeight() * U12) / 2.0f), U12);
        float m = m(2);
        if (this.C0) {
            float f9 = this.o0;
            if (f9 < 1.0f) {
                f2 = cm.U1(0.6f, 1.0f, f9);
                f = u(this.o0, 0.0f, 0.6f);
                sg4Var = this.x;
                int measuredHeight4 = sg4Var.getMeasuredHeight();
                int measuredWidth3 = sg4Var.getMeasuredWidth();
                r(sg4Var, X1 + measuredWidth2 + cm.M(6.0f), U1 - ((measuredHeight4 * f2) / 2.0f), f2);
                if (this.o0 >= 1.0f) {
                    f3 = U1;
                    int ceil = (int) Math.ceil(Math.max(0.0f, this.x0 - cm.M(6.0f)) / f2);
                    boolean z7 = on6.a0;
                    Rect rect = this.D0;
                    if (z7) {
                        rect.set(measuredWidth3 - ceil, 0, measuredWidth3, measuredHeight4);
                    } else {
                        rect.set(0, 0, ceil, measuredHeight4);
                    }
                    sg4Var.setClipBounds(rect);
                } else {
                    f3 = U1;
                    if (sg4Var.getClipBounds() != null) {
                        sg4Var.setClipBounds(null);
                    }
                }
                float u = 1.0f - u(f6, 0.0f, 0.5f);
                sg4Var.setAlpha(f * u);
                A = A(this.B0, this.A0);
                if (sg4Var.W != A) {
                    sg4Var.W = A;
                    sg4Var.e();
                }
                og4[] og4VarArr = this.E0;
                og4Var = og4VarArr[2];
                if (og4Var != null) {
                    og4Var.e = (1.0f - this.o0) * u;
                }
                float U13 = cm.U1(M7 + measuredWidth2 + cm.M(6.0f) + this.x0, (measuredWidth - cm.M(14.0f)) - view.getMeasuredWidth(), f6);
                float measuredHeight5 = f3 - (view.getMeasuredHeight() / 2.0f);
                r(view, U13, measuredHeight5, 1.0f);
                float U14 = cm.U1(0.7f, 1.0f, f6);
                r(view2, (U13 - cm.M(10.0f)) - view2.getMeasuredWidth(), ((view.getMeasuredHeight() - view2.getMeasuredHeight()) / 2.0f) + measuredHeight5, 1.0f);
                view2.setPivotX(!on6.a0 ? 0.0f : view2.getMeasuredWidth());
                view2.setPivotY(view2.getMeasuredHeight() / 2.0f);
                view2.setScaleX(U14);
                view2.setScaleY(U14);
                view2.setAlpha(f6);
                float X12 = cm.X1(f6, cm.M(14.0f), l);
                float X13 = cm.X1(f6, this.l0, this.m0);
                float u2 = u(f6, 0.0f, 0.6f);
                float u3 = u(f6, 0.3f, 1.0f);
                float U15 = cm.U1(1.0f, hwa.S0 / t(), f6);
                View view3 = this.s;
                r(view3, X12, X13, U15);
                view3.setVisibility(u2 >= 1.0f ? 0 : 4);
                float f10 = 1.0f - u2;
                view3.setAlpha(m(0) * this.i0 * f10);
                og4Var2 = og4VarArr[0];
                if (og4Var2 != null) {
                    og4Var2.e = (1.0f - this.o0) * this.i0 * f10;
                }
                float U16 = cm.U1(t() / hwa.S0, 1.0f, f6);
                float X14 = cm.X1(f6, this.l0, this.n0);
                i5 = 3;
                float m2 = m(3);
                if (this.z0) {
                    float f11 = this.o0;
                    if (f11 < 1.0f) {
                        X14 = le9.e(this.y0, this.w0, U16, X14);
                        m2 = u(f11, 0.2f, 1.0f);
                    }
                }
                View view4 = this.y;
                r(view4, X12, X14, U16);
                view4.setAlpha(m2 * u3);
                og4Var3 = og4VarArr[3];
                if (og4Var3 != null) {
                    og4Var3.e = (1.0f - this.o0) * u3;
                }
                View view5 = this.L;
                r(view5, X12, X13, U16);
                ah4 ah4Var = this.M;
                ah4Var.layout(0, 0, ah4Var.getMeasuredWidth(), ah4Var.getMeasuredHeight());
                view5.setAlpha(m(1) * u3);
                og4Var4 = og4VarArr[1];
                if (og4Var4 != null) {
                    og4Var4.e = (1.0f - this.o0) * u3;
                }
                view5.setVisibility((this.a0 || u3 <= 0.0f) ? 4 : 0);
                boolean z8 = this.G0 >= this.F0;
                f4 = 4.0f;
                float M8 = ((cm.M(4.0f) + view5.getMeasuredHeight()) * U16) + X13;
                View view6 = this.w;
                r(view6, X12, M8, 1.0f);
                float f12 = !z8 ? (1.0f - this.h0) * u3 : 0.0f;
                view6.setAlpha(f12);
                view6.setVisibility(f12 <= 0.0f ? 0 : 4);
                int measuredHeight6 = view5.getMeasuredHeight() + (!z8 ? Math.round((1.0f - this.h0) * (cm.M(4.0f) + Math.max(cm.M(20.0f), view6.getMeasuredHeight()))) : 0);
                z2 = this.a0;
                int i12 = this.m0;
                f5 = 8.0f;
                if (z2) {
                    M = cm.M(4.0f);
                } else {
                    i12 += measuredHeight6;
                    M = cm.M(8.0f);
                }
                int i13 = M + i12;
                jg4 jg4Var = this.N;
                jg4Var.layout(0, i13, measuredWidth, jg4Var.getMeasuredHeight() + i13);
                z3 = f6 <= 0.0f && !this.R.isEmpty();
                jg4Var.setVisibility(z3 ? 0 : 4);
                if (z3) {
                    q();
                }
                i6 = 0;
                while (true) {
                    ArrayList arrayList = this.P;
                    size = arrayList.size();
                    textViewArr = this.e;
                    if (i6 < size) {
                        break;
                    }
                    ArrayList arrayList2 = this.Q;
                    lg4 lg4Var = (lg4) arrayList2.get(i6);
                    float f13 = f5;
                    boolean z9 = i6 < this.d0 && p(i6);
                    float f14 = f4;
                    if (i6 < this.d0 && i6 < textViewArr.length) {
                        boolean[] zArr = this.f;
                        if (z9 != zArr[i6]) {
                            zArr[i6] = z9;
                            if (z9) {
                                z5 = false;
                                if (lg4Var.b) {
                                    lg4Var.c(false, false);
                                    lg4Var.c(true, true);
                                }
                            } else {
                                ((lg4) textViewArr[i6]).a(lg4Var);
                                z5 = false;
                                ((lg4) textViewArr[i6]).c(false, true);
                                lg4Var.c(false, false);
                            }
                            if (!this.R0 && i6 >= this.d0) {
                                lg4Var.c(z5, true);
                            }
                            ((xf0) arrayList.get(i6)).setAlpha(i6 >= this.d0 ? p(i6) ? 1.0f : 0.0f : f6);
                            ((TextView) arrayList2.get(i6)).setAlpha(i6 >= this.d0 ? p(i6) ? 1.0f : 0.0f : f6);
                            i6++;
                            f5 = f13;
                            f4 = f14;
                        }
                    }
                    z5 = false;
                    if (!this.R0) {
                        lg4Var.c(z5, true);
                    }
                    ((xf0) arrayList.get(i6)).setAlpha(i6 >= this.d0 ? p(i6) ? 1.0f : 0.0f : f6);
                    ((TextView) arrayList2.get(i6)).setAlpha(i6 >= this.d0 ? p(i6) ? 1.0f : 0.0f : f6);
                    i6++;
                    f5 = f13;
                    f4 = f14;
                }
                float f15 = f5;
                float f16 = f4;
                z4 = f6 <= 0.0f || this.d0 < 3;
                if (z4 != this.c0) {
                    this.c0 = z4;
                    b(z4);
                }
                ng4[] ng4VarArr = this.d;
                if (f6 > 0.0f) {
                    for (int i14 = 0; i14 < this.d0; i14++) {
                        ng4VarArr[i14].setRoundRadius(Math.round(cm.X1(f6, cm.M(f15), cm.M(10.0f))));
                    }
                }
                if (z6) {
                    i7 = 2;
                    M2 = (measuredWidth - cm.M(11.0f)) - (this.d0 == 2 ? cm.M(100.0f) : cm.M(72.0f));
                } else {
                    M2 = cm.M(11.0f);
                    i7 = 2;
                }
                int M9 = cm.M(10.0f);
                int M10 = cm.M(72.0f);
                int E = wz8.E(2.0f, cm.M(72.0f), i7);
                i8 = 0;
                while (true) {
                    i9 = this.d0;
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
                        y = le9.y(52.0f, i8, M2);
                    }
                    if (f6 > 0.0f && i8 < this.J0.length) {
                        y = cm.U1(y, (n() + this.J0[i8]) - jg4Var.getScrollX(), f6);
                        f17 = cm.U1(f17, i13, f6);
                    }
                    ng4 ng4Var = ng4VarArr[i8];
                    int round2 = Math.round(y);
                    int round3 = Math.round(f17);
                    int i15 = M2;
                    ng4Var.layout(round2, round3, ng4Var.getMeasuredWidth() + round2, ng4Var.getMeasuredHeight() + round3);
                    ng4Var.setAlpha(p(i8) ? 0.0f : 1.0f);
                    float u4 = u(f6, 0.2f, 1.0f);
                    if (ng4Var.L != u4) {
                        ng4Var.L = u4;
                        if (ng4Var.K) {
                            ng4Var.invalidate();
                        }
                    }
                    i8++;
                    M2 = i15;
                    i5 = 3;
                }
                float X15 = cm.X1(f6, cm.M(f16), cm.M(6.0f));
                i10 = 0;
                while (i10 < textViewArr.length) {
                    TextView textView2 = textViewArr[i10];
                    ng4 ng4Var2 = ng4VarArr[i10];
                    int round4 = Math.round(ng4Var2.getRight() - X15);
                    int round5 = Math.round(ng4Var2.getBottom() - X15);
                    textView2.layout(round4 - textView2.getMeasuredWidth(), round5 - cm.M(16.0f), round4, round5);
                    textView2.setAlpha((i10 >= this.d0 || p(i10)) ? 0.0f : this.d0 <= 2 ? 1.0f : u(f6, 0.4f, 1.0f));
                    i10++;
                }
            }
        }
        f = m;
        f2 = 1.0f;
        sg4Var = this.x;
        int measuredHeight42 = sg4Var.getMeasuredHeight();
        int measuredWidth32 = sg4Var.getMeasuredWidth();
        r(sg4Var, X1 + measuredWidth2 + cm.M(6.0f), U1 - ((measuredHeight42 * f2) / 2.0f), f2);
        if (this.o0 >= 1.0f) {
        }
        float u5 = 1.0f - u(f6, 0.0f, 0.5f);
        sg4Var.setAlpha(f * u5);
        A = A(this.B0, this.A0);
        if (sg4Var.W != A) {
        }
        og4[] og4VarArr2 = this.E0;
        og4Var = og4VarArr2[2];
        if (og4Var != null) {
        }
        float U132 = cm.U1(M7 + measuredWidth2 + cm.M(6.0f) + this.x0, (measuredWidth - cm.M(14.0f)) - view.getMeasuredWidth(), f6);
        float measuredHeight52 = f3 - (view.getMeasuredHeight() / 2.0f);
        r(view, U132, measuredHeight52, 1.0f);
        float U142 = cm.U1(0.7f, 1.0f, f6);
        r(view2, (U132 - cm.M(10.0f)) - view2.getMeasuredWidth(), ((view.getMeasuredHeight() - view2.getMeasuredHeight()) / 2.0f) + measuredHeight52, 1.0f);
        view2.setPivotX(!on6.a0 ? 0.0f : view2.getMeasuredWidth());
        view2.setPivotY(view2.getMeasuredHeight() / 2.0f);
        view2.setScaleX(U142);
        view2.setScaleY(U142);
        view2.setAlpha(f6);
        float X122 = cm.X1(f6, cm.M(14.0f), l);
        float X132 = cm.X1(f6, this.l0, this.m0);
        float u22 = u(f6, 0.0f, 0.6f);
        float u32 = u(f6, 0.3f, 1.0f);
        float U152 = cm.U1(1.0f, hwa.S0 / t(), f6);
        View view32 = this.s;
        r(view32, X122, X132, U152);
        view32.setVisibility(u22 >= 1.0f ? 0 : 4);
        float f102 = 1.0f - u22;
        view32.setAlpha(m(0) * this.i0 * f102);
        og4Var2 = og4VarArr2[0];
        if (og4Var2 != null) {
        }
        float U162 = cm.U1(t() / hwa.S0, 1.0f, f6);
        float X142 = cm.X1(f6, this.l0, this.n0);
        i5 = 3;
        float m22 = m(3);
        if (this.z0) {
        }
        View view42 = this.y;
        r(view42, X122, X142, U162);
        view42.setAlpha(m22 * u32);
        og4Var3 = og4VarArr2[3];
        if (og4Var3 != null) {
        }
        View view52 = this.L;
        r(view52, X122, X132, U162);
        ah4 ah4Var2 = this.M;
        ah4Var2.layout(0, 0, ah4Var2.getMeasuredWidth(), ah4Var2.getMeasuredHeight());
        view52.setAlpha(m(1) * u32);
        og4Var4 = og4VarArr2[1];
        if (og4Var4 != null) {
        }
        view52.setVisibility((this.a0 || u32 <= 0.0f) ? 4 : 0);
        if (this.G0 >= this.F0) {
        }
        f4 = 4.0f;
        float M82 = ((cm.M(4.0f) + view52.getMeasuredHeight()) * U162) + X132;
        View view62 = this.w;
        r(view62, X122, M82, 1.0f);
        if (!z8) {
        }
        view62.setAlpha(f12);
        view62.setVisibility(f12 <= 0.0f ? 0 : 4);
        int measuredHeight62 = view52.getMeasuredHeight() + (!z8 ? Math.round((1.0f - this.h0) * (cm.M(4.0f) + Math.max(cm.M(20.0f), view62.getMeasuredHeight()))) : 0);
        z2 = this.a0;
        int i122 = this.m0;
        f5 = 8.0f;
        if (z2) {
        }
        int i132 = M + i122;
        jg4 jg4Var2 = this.N;
        jg4Var2.layout(0, i132, measuredWidth, jg4Var2.getMeasuredHeight() + i132);
        if (f6 <= 0.0f) {
        }
        jg4Var2.setVisibility(z3 ? 0 : 4);
        if (z3) {
        }
        i6 = 0;
        while (true) {
            ArrayList arrayList3 = this.P;
            size = arrayList3.size();
            textViewArr = this.e;
            if (i6 < size) {
            }
            ((TextView) arrayList2.get(i6)).setAlpha(i6 >= this.d0 ? p(i6) ? 1.0f : 0.0f : f6);
            i6++;
            f5 = f13;
            f4 = f14;
        }
        float f152 = f5;
        float f162 = f4;
        if (f6 <= 0.0f) {
        }
        if (z4 != this.c0) {
        }
        ng4[] ng4VarArr2 = this.d;
        if (f6 > 0.0f) {
        }
        if (z6) {
        }
        int M92 = cm.M(10.0f);
        int M102 = cm.M(72.0f);
        int E2 = wz8.E(2.0f, cm.M(72.0f), i7);
        i8 = 0;
        while (true) {
            i9 = this.d0;
            if (i8 < i9) {
            }
            i8++;
            M2 = i15;
            i5 = 3;
        }
        float X152 = cm.X1(f6, cm.M(f162), cm.M(6.0f));
        i10 = 0;
        while (i10 < textViewArr.length) {
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        int size = View.MeasureSpec.getSize(i);
        float f = this.g0;
        int M2 = size - (this.W ? (this.d0 == 2 ? cm.M(100.0f) : cm.M(72.0f)) + cm.M(40.0f) : cm.M(25.0f));
        int l = (size - l()) - cm.M(14.0f);
        TextView textView = this.n;
        int ceil = (int) Math.ceil(textView.getPaint().measureText(textView.getText().toString()));
        TextView textView2 = this.r;
        textView2.measure(0, 0);
        textView.measure(0, 0);
        int M3 = textView2.getVisibility() == 8 ? 0 : cm.M(10.0f) + textView2.getMeasuredWidth();
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(cm.M(140.0f), TLObject.FLAG_31);
        sg4 sg4Var = this.x;
        sg4Var.measure(makeMeasureSpec, 0);
        this.x0 = A(this.t0, sg4Var.getVisibility() == 8 ? 0.0f : cm.M(6.0f) + sg4Var.getMeasuredWidth());
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.max(0, (int) (cm.X1(f, ny6.y(Math.round(((((hwa.S0 * 2.0f) + 13.0f) / 3.0f) * 16.0f) / 15.0f) + 12, M2, ceil) - Math.round(this.x0), ((l - ceil) - M3) - cm.M(8.0f)) / cm.U1(0.8666667f, 1.0f, this.g0))), TLObject.FLAG_31);
        TextView textView3 = this.h;
        textView3.measure(makeMeasureSpec2, 0);
        this.l0 = cm.M(5.0f) + cm.M(10.0f) + Math.max(cm.M(Math.round(((((hwa.S0 * 2.0f) + 13.0f) / 3.0f) * 16.0f) / 15.0f)), Math.max(textView.getMeasuredHeight(), Math.round(textView3.getMeasuredHeight() * 0.8666667f)));
        this.m0 = cm.M(4.0f) + cm.M(12.0f) + Math.max(cm.M(20.0f), Math.max(textView3.getMeasuredHeight(), Math.max(textView.getMeasuredHeight(), textView2.getMeasuredHeight())));
        int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(l, TLObject.FLAG_31);
        sg4 sg4Var2 = this.y;
        sg4Var2.measure(makeMeasureSpec3, 0);
        float M4 = sg4Var2.getVisibility() == 8 ? 0.0f : cm.M(6.0f) + sg4Var2.getMeasuredHeight();
        this.y0 = M4;
        float A = A(this.s0, M4);
        this.w0 = A;
        int i3 = this.m0;
        this.n0 = i3;
        this.m0 = Math.round(A) + i3;
        int i4 = TLObject.FLAG_30;
        this.s.measure(View.MeasureSpec.makeMeasureSpec(M2, TLObject.FLAG_30), 0);
        this.u0 = A(this.q0, r12.getMeasuredHeight());
        int E = wz8.E(2.0f, cm.M(72.0f), 2);
        this.j0 = Math.max(cm.M(11.0f) + Math.round(this.u0) + this.l0, this.W ? cm.M(94.0f) : 0);
        int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(l, TLObject.FLAG_30);
        ah4 ah4Var = this.M;
        ah4Var.measure(makeMeasureSpec4, 0);
        this.F0 = this.a0 ? ah4Var.getMeasuredHeight() : 0;
        Layout layout = ah4Var.getLayout();
        int lineBottom = (layout == null || layout.getLineCount() <= 10) ? this.F0 : layout.getLineBottom(9);
        this.G0 = lineBottom;
        boolean z = lineBottom < this.F0;
        float A2 = A(this.r0, Math.round(cm.X1(this.h0, lineBottom, r13)));
        this.v0 = A2;
        int round = Math.round(A2);
        this.L.measure(View.MeasureSpec.makeMeasureSpec(l, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(round, TLObject.FLAG_30));
        this.w.measure(0, 0);
        int round2 = z ? Math.round((1.0f - this.h0) * (cm.M(4.0f) + Math.max(cm.M(20.0f), r9.getMeasuredHeight()))) : 0;
        ArrayList arrayList = this.R;
        int size2 = arrayList.size();
        if (this.J0.length != size2) {
            this.J0 = new int[size2];
            this.K0 = new int[size2];
        }
        if (size2 == 0) {
            this.H0 = 0;
        } else if (size2 == 1) {
            float c = c((ug7) arrayList.get(0));
            float f2 = l;
            float min = Math.min(f2 / c, Math.min(cm.M(420.0f), 1.25f * f2));
            this.K0[0] = (int) Math.min(f2, c * min);
            this.H0 = (int) Math.max(min, cm.M(120.0f));
        } else {
            float f3 = l;
            this.H0 = (int) Math.min(cm.M(220.0f), 0.75f * f3);
            int i5 = 0;
            int i6 = 0;
            while (i5 < size2) {
                float c2 = c((ug7) arrayList.get(i5));
                this.J0[i5] = i6;
                int[] iArr = this.K0;
                float f4 = this.H0;
                iArr[i5] = (int) Math.min(f3, Math.max(f4 * 0.5f, Math.min(f4 * 1.6f, f4 * c2)));
                i6 = le9.w(4.0f, this.K0[i5], i6);
                i5++;
                i4 = TLObject.FLAG_30;
            }
        }
        int i7 = i4;
        this.N.measure(View.MeasureSpec.makeMeasureSpec(size, i7), View.MeasureSpec.makeMeasureSpec(this.H0, i7));
        int i8 = this.m0;
        boolean z2 = this.a0;
        int i9 = (z2 ? round + round2 : 0) + i8;
        if (this.H0 > 0) {
            int i10 = round + round2;
            if (z2) {
                i8 += i10;
                M = cm.M(8.0f);
            } else {
                M = cm.M(4.0f);
            }
            i9 = M + i8 + this.H0;
        }
        this.k0 = ny6.c(12.0f, i9, cm.M(hwa.S0 + 44));
        int M5 = cm.M(hwa.S0 + 20);
        this.c.measure(View.MeasureSpec.makeMeasureSpec(M5, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(M5, TLObject.FLAG_30));
        int i11 = 0;
        while (true) {
            ng4[] ng4VarArr = this.d;
            if (i11 >= ng4VarArr.length) {
                break;
            }
            int i12 = this.d0;
            int M6 = i12 >= 3 ? E : i12 == 2 ? cm.M(48.0f) : cm.M(72.0f);
            int M7 = (this.d0 < 3 || i11 <= 0) ? cm.M(72.0f) : E;
            if (i11 < this.d0) {
                if (i11 < this.K0.length && f > 0.0f) {
                    M6 = Math.round(cm.X1(f, M6, r8[i11]));
                    M7 = Math.round(cm.X1(f, M7, this.H0));
                }
            }
            ng4VarArr[i11].measure(View.MeasureSpec.makeMeasureSpec(M6, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(M7, TLObject.FLAG_30));
            i11++;
        }
        for (TextView textView4 : this.e) {
            textView4.measure(View.MeasureSpec.makeMeasureSpec(this.d0 == 2 ? cm.M(40.0f) : cm.M(64.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cm.M(16.0f), TLObject.FLAG_30));
        }
        setMeasuredDimension(size, Math.round(cm.X1(f, this.j0, this.k0)));
    }

    public final boolean p(int i) {
        if (this.g0 < 1.0f) {
            return false;
        }
        ArrayList arrayList = this.P;
        return i < arrayList.size() && ((xf0) arrayList.get(i)).getImageReceiver().B();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    public final void q() {
        if (this.b0) {
            return;
        }
        ArrayList arrayList = this.R;
        if (arrayList.isEmpty()) {
            return;
        }
        ?? r2 = 1;
        this.b0 = true;
        if (this.L0.length != arrayList.size()) {
            this.L0 = new String[arrayList.size()];
        }
        boolean z = false;
        int i = 0;
        while (i < arrayList.size()) {
            String[] strArr = this.L0;
            Point point = cm.q;
            int min = (int) (Math.min(point.x, point.y) / cm.p);
            strArr[i] = min + "_" + ((int) (min * 1.34f));
            ug7 ug7Var = (ug7) arrayList.get(i);
            boolean h = h(ug7Var);
            ArrayList arrayList2 = this.P;
            if (h) {
                xf0 xf0Var = (xf0) arrayList2.get(i);
                String str = this.L0[i];
                boolean z2 = this.g0 >= 1.0f ? r2 : z;
                TLRPC.Document F0 = ug7Var.F0();
                qy5 qy5Var = null;
                TLRPC.PhotoSize x = kj4.x(F0.thumbs, cm.a1(z), z, null, r2);
                TLRPC.PhotoSize x2 = kj4.x(F0.thumbs, 40, z, null, z);
                ImageReceiver imageReceiver = xf0Var.getImageReceiver();
                imageReceiver.A0 = r2;
                imageReceiver.x0 = z2;
                imageReceiver.L(r2);
                qy5 b = qy5.b(F0);
                qy5 c = qy5.c(x, F0);
                if (x2 != null && x2 != x) {
                    qy5Var = qy5.c(x2, F0);
                }
                imageReceiver.X(b, "g", c, str, qy5Var, nk4.q(str, "_b"), ug7Var.I1, F0.size, null, ug7Var, 0);
                if (z2) {
                    imageReceiver.v0(false);
                }
            } else {
                y((xf0) arrayList2.get(i), ug7Var, cm.a1(z), false, this.L0[i], false);
            }
            i++;
            r2 = 1;
            z = false;
        }
        for (int i2 = 0; i2 < this.d0 && i2 < arrayList.size(); i2++) {
            y(this.d[i2], (ug7) arrayList.get(i2), cm.a1(false), false, this.L0[i2], true);
        }
        this.R0 = this.g0 >= 1.0f;
        C();
    }

    public final void r(View view, float f, float f2, float f3) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        view.setPivotX(on6.a0 ? measuredWidth : 0.0f);
        view.setPivotY(0.0f);
        view.setScaleX(f3);
        view.setScaleY(f3);
        if (on6.a0) {
            f = (getMeasuredWidth() - f) - measuredWidth;
        }
        int floor = (int) Math.floor(f);
        int floor2 = (int) Math.floor(f2);
        view.layout(floor, floor2, measuredWidth + floor, measuredHeight + floor2);
        view.setTranslationX(f - floor);
        view.setTranslationY(f2 - floor2);
    }

    public void setHost(pg4 pg4Var) {
        this.S = pg4Var;
    }

    public void setMessage(ug7 ug7Var) {
        x(ug7Var, null);
    }

    @Override // x56
    public void setScrimHidden(boolean z) {
        if (this.T0 != z) {
            this.T0 = z;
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
        pg4 pg4Var;
        boolean z;
        TLRPC.Message message = this.T.k;
        pg4 pg4Var2 = this.S;
        if (pg4Var2 != null) {
            kz7 kz7Var = (kz7) pg4Var2;
            if (kz7Var.r3 == 0) {
                i = kz7Var.I3.r0.k(message);
                this.H = i;
                pg4Var = this.S;
                String str = null;
                if (pg4Var != null) {
                    ug7 ug7Var = this.T;
                    kz7 kz7Var2 = (kz7) pg4Var;
                    if (kz7Var2.r3 == 0) {
                        str = kz7Var2.I3.r0.j(ug7Var.k);
                    }
                }
                this.I = str;
                z = (this.H == 2 || message.translatedText == null || TextUtils.isEmpty(message.message) || TextUtils.isEmpty(message.translatedText.text)) ? false : true;
                this.J = z;
                if (z && this.H == 2) {
                    this.H = 0;
                    return;
                }
            }
        }
        i = 0;
        this.H = i;
        pg4Var = this.S;
        String str2 = null;
        if (pg4Var != null) {
        }
        this.I = str2;
        if (this.H == 2) {
        }
        this.J = z;
        if (z) {
        }
    }

    public final void w() {
        int i = 0;
        while (true) {
            og4[] og4VarArr = this.E0;
            if (i >= og4VarArr.length) {
                return;
            }
            og4 og4Var = og4VarArr[i];
            if (og4Var != null) {
                og4Var.b.recycle();
            }
            og4VarArr[i] = null;
            i++;
        }
    }

    public final void x(ug7 ug7Var, ArrayList arrayList) {
        String str;
        int i;
        int e;
        CharSequence charSequence;
        TextView[] textViewArr;
        ng4[] ng4VarArr;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int i2;
        ArrayList arrayList4 = arrayList;
        a();
        this.T = ug7Var;
        TLRPC.Message message = ug7Var.k;
        long B0 = ug7.B0(message);
        int i3 = this.a;
        TLObject M0 = B0 < 0 ? ep7.s1(i3).M0(Long.valueOf(-B0)) : ep7.s1(i3).X1(Long.valueOf(B0));
        ld0 ld0Var = new ld0((f6c) null);
        if (M0 instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) M0;
            ld0Var.p(chat);
            str = chat.title;
            i = dg2.F(chat);
        } else if (M0 instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) M0;
            ld0Var.q(user);
            str = muc.r(user);
            i = muc.f(user);
        } else {
            str = "";
            i = 0;
        }
        f6c f6cVar = this.b;
        if (i < 7) {
            e = j6c.u0(j6c.l8[i], f6cVar);
        } else {
            vo7 vo7Var = ep7.s1(i3).K3;
            uo7 d = vo7Var != null ? vo7Var.d(i) : null;
            e = d != null ? d.e(0, f6cVar) : j6c.u0(j6c.l8[0], f6cVar);
        }
        this.f0 = e;
        this.c.g(M0, ld0Var);
        ArrayList arrayList5 = ug7Var.a2;
        if (arrayList5 == null || arrayList5.isEmpty() || (charSequence = cm.y1(str, arrayList5, f6cVar)) == null) {
            charSequence = str;
        }
        TextView textView = this.h;
        textView.setText(m14.m(charSequence, textView.getPaint().getFontMetricsInt(), false, null, 0));
        long j = message.date;
        long currentTimeMillis = (System.currentTimeMillis() / 1000) - j;
        String P = (currentTimeMillis < 3600 || currentTimeMillis >= 86400) ? on6.P(j) : on6.G((int) (currentTimeMillis / 3600), "ShortHoursAgo", new Object[0]);
        TextView textView2 = this.n;
        textView2.setText(P);
        int i4 = message.views;
        String S = i4 > 0 ? on6.S(null, i4) : null;
        TextView textView3 = this.r;
        textView3.setText(S);
        textView3.setVisibility(message.views > 0 ? 0 : 8);
        this.V = arrayList4;
        boolean z = true;
        if (arrayList4 == null || arrayList4.size() <= 1) {
            arrayList4 = new ArrayList(1);
            arrayList4.add(ug7Var);
        }
        this.U = arrayList4;
        ArrayList arrayList6 = this.R;
        arrayList6.clear();
        int size = arrayList4.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList4.get(i5);
            i5++;
            ug7 ug7Var2 = (ug7) obj;
            if (o(ug7Var2)) {
                arrayList6.add(ug7Var2);
            }
        }
        i();
        v();
        e();
        g();
        this.d0 = 0;
        int i6 = 0;
        while (true) {
            textViewArr = this.e;
            if (i6 >= textViewArr.length) {
                break;
            }
            lg4 lg4Var = (lg4) textViewArr[i6];
            lg4Var.c(false, false);
            lg4Var.a = null;
            this.f[i6] = false;
            i6++;
        }
        int i7 = 0;
        while (true) {
            int size2 = arrayList4.size();
            ng4VarArr = this.d;
            if (i7 >= size2 || (i2 = this.d0) >= ng4VarArr.length) {
                break;
            }
            ng4 ng4Var = ng4VarArr[i2];
            ng4Var.setImageDrawable(null);
            if (y(ng4Var, (ug7) arrayList4.get(i7), cm.M(72.0f), true, "72_72", false)) {
                textViewArr[this.d0].setText(E((ug7) arrayList4.get(i7)));
                boolean z2 = ug7.Q4(((ug7) arrayList4.get(i7)).k) && !h((ug7) arrayList4.get(i7));
                if (ng4Var.K != z2) {
                    ng4Var.K = z2;
                    ng4Var.invalidate();
                }
                this.d0++;
            }
            i7++;
        }
        this.W = this.d0 > 0;
        int i8 = 0;
        while (i8 < ng4VarArr.length) {
            ng4VarArr[i8].setVisibility(i8 < this.d0 ? 0 : 8);
            if (i8 >= this.d0) {
                ng4VarArr[i8].setImageDrawable(null);
            }
            i8++;
        }
        boolean z3 = this.d0 < 3;
        this.c0 = z3;
        b(z3);
        int i9 = 0;
        while (i9 < textViewArr.length) {
            TextView textView4 = textViewArr[i9];
            textView4.setVisibility((i9 >= this.d0 || TextUtils.isEmpty(textView4.getText())) ? 8 : 0);
            i9++;
        }
        this.b0 = false;
        this.N.scrollTo(0, 0);
        while (true) {
            arrayList2 = this.P;
            int size3 = arrayList2.size();
            int size4 = arrayList6.size();
            arrayList3 = this.Q;
            if (size3 >= size4) {
                break;
            }
            ng4 ng4Var2 = new ng4(getContext());
            ng4Var2.setRoundRadius(cm.M(10.0f));
            ng4Var2.getImageReceiver().n1 = (byte) 2;
            ng4Var2.getImageReceiver().k1 = new hg4(this);
            ng4Var2.setTag(Integer.valueOf(arrayList2.size()));
            arrayList2.add(ng4Var2);
            ld ldVar = this.O;
            ldVar.addView(ng4Var2);
            lg4 lg4Var2 = new lg4(getContext());
            z(lg4Var2, 12, j6c.A6);
            lg4Var2.setTextColor(-1);
            lg4Var2.setGravity(17);
            lg4Var2.setTag(Integer.valueOf(arrayList3.size()));
            arrayList3.add(lg4Var2);
            ldVar.addView(lg4Var2);
        }
        int i10 = 0;
        while (i10 < arrayList2.size()) {
            xf0 xf0Var = (xf0) arrayList2.get(i10);
            TextView textView5 = (TextView) arrayList3.get(i10);
            xf0Var.setImageDrawable(null);
            boolean z4 = i10 < arrayList6.size() ? z : false;
            xf0Var.setVisibility(z4 ? 0 : 8);
            String E = z4 ? E((ug7) arrayList6.get(i10)) : null;
            lg4 lg4Var3 = (lg4) textView5;
            lg4Var3.c(false, false);
            lg4Var3.a = null;
            textView5.setText(E);
            textView5.setVisibility(TextUtils.isEmpty(E) ? 8 : 0);
            ng4 ng4Var3 = (ng4) xf0Var;
            boolean z5 = z4 && ug7.Q4(((ug7) arrayList6.get(i10)).k) && !h((ug7) arrayList6.get(i10));
            if (ng4Var3.K != z5) {
                ng4Var3.K = z5;
                ng4Var3.invalidate();
            }
            i10++;
            z = true;
        }
        cm.r(this.Q0);
        setContentDescription(str + ", " + ((Object) textView2.getText()) + ", " + ((Object) this.s.getText()));
        pg4 pg4Var = this.S;
        if (pg4Var != null) {
            kz7 kz7Var = (kz7) pg4Var;
            pz7 pz7Var = kz7Var.I3;
            mz7 mz7Var = (mz7) pz7Var.Z.get(pz7.K1(kz7Var.r3, ug7Var));
            if (mz7Var == null) {
                mz7Var = pz7Var.Y;
            }
            this.g0 = Math.max(0.0f, Math.min(1.0f, mz7Var.a));
            kz7 kz7Var2 = (kz7) this.S;
            mz7 mz7Var2 = (mz7) kz7Var2.I3.a0.get(pz7.K1(kz7Var2.r3, ug7Var));
            this.h0 = Math.max(0.0f, Math.min(1.0f, mz7Var2 != null ? mz7Var2.a : 0.0f));
        }
        if (this.g0 > 0.0f) {
            q();
        }
        requestLayout();
    }

    public final void z(TextView textView, int i, int i2) {
        textView.setTextSize(1, i);
        m7c.X(textView, i2, this.b);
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
