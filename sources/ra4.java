// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ra4 extends FrameLayout implements iw5 {
    public static final /* synthetic */ int p0 = 0;
    public final zc E;
    public final ArrayList F;
    public final ArrayList G;
    public final ArrayList H;
    public oa4 I;
    public a77 J;
    public ArrayList K;
    public boolean L;
    public boolean M;
    public boolean N;
    public boolean O;
    public int P;
    public boolean Q;
    public int R;
    public float S;
    public float T;
    public float U;
    public int V;
    public int W;
    public final int a;
    public int a0;
    public final trb b;
    public int b0;
    public final de0 c;
    public int c0;
    public final de0[] d;
    public int d0;
    public final TextView[] e;
    public int[] e0;
    public final TextView f;
    public int[] f0;
    public String[] g0;
    public final TextView h;
    public float h0;
    public final Paint i0;
    public final TextPaint j0;
    public Drawable k0;
    public final ha4 l0;
    public boolean m0;
    public final TextView n;
    public boolean n0;
    public boolean o0;
    public final gm r;
    public final TextView s;
    public final b6 w;
    public final xa4 x;
    public final ka4 y;

    /* JADX WARN: Multi-variable type inference failed */
    public ra4(int i, trb trbVar, Context context) {
        super(context);
        this.d = new de0[3];
        this.e = new TextView[2];
        this.F = new ArrayList();
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.U = 1.0f;
        int i2 = 0;
        Object[] objArr = 0;
        this.e0 = new int[0];
        this.f0 = new int[0];
        this.g0 = new String[0];
        final byte b = 1;
        this.i0 = new Paint(1);
        this.j0 = new TextPaint(1);
        this.l0 = new ha4(this, (byte) 0);
        this.a = i;
        this.b = trbVar;
        setWillNotDraw(false);
        de0 de0Var = new de0(context);
        this.c = de0Var;
        de0Var.setRoundRadius(hl.M(8.0f));
        addView(de0Var);
        int i3 = xrb.G6;
        TextView textView = new TextView(context);
        q(textView, 15, i3);
        this.f = textView;
        lq7.i(textView);
        textView.setTypeface(hl.o());
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        addView(textView);
        int i4 = xrb.q9;
        TextView textView2 = new TextView(context);
        byte b2 = 13;
        q(textView2, 13, i4);
        this.h = textView2;
        textView2.setSingleLine(true);
        addView(textView2);
        TextView textView3 = new TextView(context);
        q(textView3, 13, i4);
        this.n = textView3;
        textView3.setSingleLine(true);
        textView3.setCompoundDrawablePadding(hl.M(3.0f));
        Drawable mutate = context.getDrawable(R.drawable.msg_views).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(xrb.v0(i4, trbVar), PorterDuff.Mode.SRC_IN));
        mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
        textView3.setCompoundDrawables(mutate, null, null, null);
        addView(textView3);
        gm gmVar = new gm(context);
        gmVar.setCacheType(26);
        q(gmVar, 15, xrb.g9);
        this.r = gmVar;
        lq7.i(gmVar);
        gmVar.setMaxLines(3);
        gmVar.setEllipsize(truncateAt);
        gmVar.setGravity((xd6.a0 ? 5 : 3) | 48);
        addView(gmVar);
        b6 b6Var = new b6(context, b2);
        this.w = b6Var;
        final xa4 xa4Var = new xa4(context, trbVar);
        this.x = xa4Var;
        xa4Var.setMonoCopier(new ia4(this));
        final Object[] objArr2 = objArr == true ? 1 : 0;
        xa4Var.setOnLinkPressListener(new u86(this) { // from class: ja4
            public final /* synthetic */ ra4 b;

            {
                this.b = this;
            }

            @Override // u86
            public final void a(ClickableSpan clickableSpan) {
                a77 a77Var;
                String url;
                byte b3 = objArr2;
                ra4 ra4Var = this.b;
                switch (b3) {
                    case 0:
                        oa4 oa4Var = ra4Var.I;
                        if (oa4Var != null && (a77Var = ra4Var.J) != null) {
                            if (!((ap7) oa4Var).Q1(a77Var, clickableSpan)) {
                                ((ap7) ra4Var.I).q3.f(xa4Var, ra4Var.J, ra4Var.K, clickableSpan, false);
                                break;
                            }
                        } else {
                            clickableSpan.onClick(ra4Var.x);
                            break;
                        }
                        break;
                    default:
                        if (ra4Var.I != null && ra4Var.J != null) {
                            xa4 xa4Var2 = xa4Var;
                            xa4Var2.performHapticFeedback(0);
                            oa4 oa4Var2 = ra4Var.I;
                            a77 a77Var2 = ra4Var.J;
                            ArrayList arrayList = ra4Var.K;
                            ap7 ap7Var = (ap7) oa4Var2;
                            ep7 ep7Var = ap7Var.v3;
                            cp7 cp7Var = (cp7) ep7Var.V.get(ep7.N0(ap7Var.n3, a77Var2));
                            if (!(cp7Var != null ? cp7Var.b() : ep7Var.U.b())) {
                                np7 np7Var = ap7Var.q3;
                                ep7 ep7Var2 = np7Var.a;
                                if (clickableSpan != null && ep7Var2.getParentActivity() != null) {
                                    if (!(clickableSpan instanceof hcc)) {
                                        if (!(clickableSpan instanceof qp4)) {
                                            if (!(clickableSpan instanceof ecc)) {
                                                if ((clickableSpan instanceof URLSpan) && (url = ((URLSpan) clickableSpan).getURL()) != null) {
                                                    if (!url.startsWith("tel:")) {
                                                        np7Var.k(xa4Var2, a77Var2, arrayList, clickableSpan, url);
                                                        break;
                                                    } else {
                                                        np7Var.l(xa4Var2, clickableSpan, url.substring(4));
                                                        break;
                                                    }
                                                }
                                            } else {
                                                String url2 = ((ecc) clickableSpan).getURL();
                                                if (url2 != null) {
                                                    if (!url2.startsWith("tel:")) {
                                                        if (!url2.startsWith("tonaddress:")) {
                                                            if (!url2.startsWith("card:")) {
                                                                if (!url2.startsWith("/") && !url2.startsWith(MediaStreamTrack.VIDEO_TRACK_KIND) && !url2.startsWith(MediaStreamTrack.AUDIO_TRACK_KIND)) {
                                                                    if (!url2.startsWith("@")) {
                                                                        np7Var.k(xa4Var2, a77Var2, arrayList, clickableSpan, url2);
                                                                        break;
                                                                    } else {
                                                                        String substring = url2.substring(1);
                                                                        dt1 d = np7Var.d(xa4Var2, clickableSpan);
                                                                        TLObject c2 = np7Var.a().c2(substring);
                                                                        rm1 rm1Var = new rm1(np7Var, d, xa4Var2, substring, clickableSpan, (byte) 7);
                                                                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(ep7Var2.getCurrentAccount());
                                                                        TL_account.checkUsername checkusername = new TL_account.checkUsername();
                                                                        checkusername.username = substring;
                                                                        d.b = new kt2(connectionsManager, connectionsManager.sendRequest(checkusername, new mn0((Object) np7Var, (Object) c2, (Object) rm1Var, (Object) substring, (Object) connectionsManager, (Object) d, (byte) 3)), (byte) 2);
                                                                        d.d();
                                                                        break;
                                                                    }
                                                                }
                                                            } else {
                                                                np7Var.i(xa4Var2, clickableSpan, url2.substring(5));
                                                                break;
                                                            }
                                                        } else {
                                                            np7Var.m(xa4Var2, clickableSpan, url2.substring(11));
                                                            break;
                                                        }
                                                    } else {
                                                        np7Var.l(xa4Var2, clickableSpan, url2.substring(4));
                                                        break;
                                                    }
                                                }
                                            }
                                        } else {
                                            qp4 qp4Var = (qp4) clickableSpan;
                                            np7Var.j(xa4Var2, a77Var2, arrayList, qp4Var, qp4Var.b);
                                            break;
                                        }
                                    } else if (!np7Var.c(a77Var2, clickableSpan)) {
                                        np7Var.f(xa4Var2, a77Var2, arrayList, clickableSpan, true);
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                }
            }
        });
        xa4Var.setOnLinkLongPressListener(new u86(this) { // from class: ja4
            public final /* synthetic */ ra4 b;

            {
                this.b = this;
            }

            @Override // u86
            public final void a(ClickableSpan clickableSpan) {
                a77 a77Var;
                String url;
                byte b3 = b;
                ra4 ra4Var = this.b;
                switch (b3) {
                    case 0:
                        oa4 oa4Var = ra4Var.I;
                        if (oa4Var != null && (a77Var = ra4Var.J) != null) {
                            if (!((ap7) oa4Var).Q1(a77Var, clickableSpan)) {
                                ((ap7) ra4Var.I).q3.f(xa4Var, ra4Var.J, ra4Var.K, clickableSpan, false);
                                break;
                            }
                        } else {
                            clickableSpan.onClick(ra4Var.x);
                            break;
                        }
                        break;
                    default:
                        if (ra4Var.I != null && ra4Var.J != null) {
                            xa4 xa4Var2 = xa4Var;
                            xa4Var2.performHapticFeedback(0);
                            oa4 oa4Var2 = ra4Var.I;
                            a77 a77Var2 = ra4Var.J;
                            ArrayList arrayList = ra4Var.K;
                            ap7 ap7Var = (ap7) oa4Var2;
                            ep7 ep7Var = ap7Var.v3;
                            cp7 cp7Var = (cp7) ep7Var.V.get(ep7.N0(ap7Var.n3, a77Var2));
                            if (!(cp7Var != null ? cp7Var.b() : ep7Var.U.b())) {
                                np7 np7Var = ap7Var.q3;
                                ep7 ep7Var2 = np7Var.a;
                                if (clickableSpan != null && ep7Var2.getParentActivity() != null) {
                                    if (!(clickableSpan instanceof hcc)) {
                                        if (!(clickableSpan instanceof qp4)) {
                                            if (!(clickableSpan instanceof ecc)) {
                                                if ((clickableSpan instanceof URLSpan) && (url = ((URLSpan) clickableSpan).getURL()) != null) {
                                                    if (!url.startsWith("tel:")) {
                                                        np7Var.k(xa4Var2, a77Var2, arrayList, clickableSpan, url);
                                                        break;
                                                    } else {
                                                        np7Var.l(xa4Var2, clickableSpan, url.substring(4));
                                                        break;
                                                    }
                                                }
                                            } else {
                                                String url2 = ((ecc) clickableSpan).getURL();
                                                if (url2 != null) {
                                                    if (!url2.startsWith("tel:")) {
                                                        if (!url2.startsWith("tonaddress:")) {
                                                            if (!url2.startsWith("card:")) {
                                                                if (!url2.startsWith("/") && !url2.startsWith(MediaStreamTrack.VIDEO_TRACK_KIND) && !url2.startsWith(MediaStreamTrack.AUDIO_TRACK_KIND)) {
                                                                    if (!url2.startsWith("@")) {
                                                                        np7Var.k(xa4Var2, a77Var2, arrayList, clickableSpan, url2);
                                                                        break;
                                                                    } else {
                                                                        String substring = url2.substring(1);
                                                                        dt1 d = np7Var.d(xa4Var2, clickableSpan);
                                                                        TLObject c2 = np7Var.a().c2(substring);
                                                                        rm1 rm1Var = new rm1(np7Var, d, xa4Var2, substring, clickableSpan, (byte) 7);
                                                                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(ep7Var2.getCurrentAccount());
                                                                        TL_account.checkUsername checkusername = new TL_account.checkUsername();
                                                                        checkusername.username = substring;
                                                                        d.b = new kt2(connectionsManager, connectionsManager.sendRequest(checkusername, new mn0((Object) np7Var, (Object) c2, (Object) rm1Var, (Object) substring, (Object) connectionsManager, (Object) d, (byte) 3)), (byte) 2);
                                                                        d.d();
                                                                        break;
                                                                    }
                                                                }
                                                            } else {
                                                                np7Var.i(xa4Var2, clickableSpan, url2.substring(5));
                                                                break;
                                                            }
                                                        } else {
                                                            np7Var.m(xa4Var2, clickableSpan, url2.substring(11));
                                                            break;
                                                        }
                                                    } else {
                                                        np7Var.l(xa4Var2, clickableSpan, url2.substring(4));
                                                        break;
                                                    }
                                                }
                                            }
                                        } else {
                                            qp4 qp4Var = (qp4) clickableSpan;
                                            np7Var.j(xa4Var2, a77Var2, arrayList, qp4Var, qp4Var.b);
                                            break;
                                        }
                                    } else if (!np7Var.c(a77Var2, clickableSpan)) {
                                        np7Var.f(xa4Var2, a77Var2, arrayList, clickableSpan, true);
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                }
            }
        });
        xa4Var.setTextSize(16.0f);
        vsb.X(xa4Var, i3, trbVar);
        xa4Var.setLinkTextColor(xrb.v0(xrb.J6, trbVar));
        xa4Var.setIncludeFontPadding(false);
        xa4Var.setGravity((xd6.a0 ? 5 : 3) | 48);
        lq7.i(xa4Var);
        b6Var.addView(xa4Var);
        addView(b6Var);
        int i5 = xrb.n6;
        TextView textView4 = new TextView(context);
        q(textView4, 15, i5);
        this.s = textView4;
        textView4.setText(xd6.M0(2131745059, null));
        textView4.setSingleLine(true);
        addView(textView4);
        zc zcVar = new zc((byte) 20, context, (Object) this);
        this.E = zcVar;
        ka4 ka4Var = new ka4(context, (byte) 0);
        this.y = ka4Var;
        ka4Var.setHorizontalScrollBarEnabled(false);
        ka4Var.setLayoutDirection(0);
        ka4Var.addView(zcVar, new FrameLayout.LayoutParams(-2, -1));
        ka4Var.setVisibility(4);
        ka4Var.setOnScrollChangeListener(new dv(this, b));
        addView(ka4Var);
        int i6 = 0;
        while (true) {
            de0[] de0VarArr = this.d;
            if (i6 >= de0VarArr.length) {
                break;
            }
            de0 de0Var2 = new de0(context);
            de0VarArr[i6] = de0Var2;
            de0Var2.setRoundRadius(hl.M(8.0f));
            de0Var2.getImageReceiver().l1 = (byte) 1;
            addView(de0Var2);
            i6++;
        }
        while (true) {
            TextView[] textViewArr = this.e;
            if (i2 >= textViewArr.length) {
                this.j0.setTextSize(hl.M(12.0f));
                this.j0.setTypeface(hl.o());
                this.j0.setColor(-1);
                return;
            } else {
                la4 g = g(context);
                textViewArr[i2] = g;
                addView(g);
                i2++;
            }
        }
    }

    public static float b(a77 a77Var) {
        int i;
        int i2;
        TLRPC.Document F0 = a77Var.F0();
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
            TLRPC.Photo m = m(a77Var);
            ArrayList<TLRPC.PhotoSize> arrayList2 = m != null ? m.sizes : F0 != null ? F0.thumbs : null;
            TLRPC.PhotoSize x = arrayList2 != null ? zc4.x(arrayList2, hl.Z0(false), false, null, false) : null;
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

    public static int h() {
        return hl.M(xd6.a0 ? 14.0f : 60.0f);
    }

    public static boolean i(a77 a77Var) {
        if (a77Var.I1 != null) {
            return true;
        }
        if (m(a77Var) != null) {
            return !r0.sizes.isEmpty();
        }
        TLRPC.Document F0 = a77Var.F0();
        return (F0 == null || F0.thumbs.isEmpty()) ? false : true;
    }

    public static TLRPC.Photo m(a77 a77Var) {
        TLRPC.WebPage webPage;
        TLRPC.Message message = a77Var.k;
        if (message != null && message.rich_message != null) {
            return a77.C1(message);
        }
        TLRPC.MessageMedia n1 = a77.n1(message);
        TLRPC.Photo photo = n1 != null ? n1.photo : null;
        return (photo != null || n1 == null || (webPage = n1.webpage) == null) ? photo : webPage.photo;
    }

    public static float n(float f, float f2, float f3) {
        return Math.max(0.0f, Math.min(1.0f, (f - f2) / (f3 - f2)));
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean p(de0 de0Var, a77 a77Var, int i, boolean z, String str, boolean z2) {
        BitmapDrawable bitmapDrawable;
        mp5 mp5Var;
        mp5 mp5Var2;
        boolean z3;
        String str2;
        String p;
        String str3;
        BitmapDrawable bitmapDrawable2 = a77Var.I1;
        TLRPC.Photo m = m(a77Var);
        TLRPC.Document F0 = a77Var.F0();
        mp5 mp5Var3 = null;
        if (m != null) {
            TLRPC.PhotoSize x = zc4.x(m.sizes, i, z, null, true);
            mp5 i2 = x != null ? mp5.i(x, m) : null;
            if (bitmapDrawable2 == null) {
                bitmapDrawable2 = lp5.i(m.sizes);
            }
            TLRPC.PhotoSize x2 = (z2 || i > hl.M(72.0f)) ? zc4.x(m.sizes, hl.M(72.0f), true, null, true) : zc4.x(m.sizes, 40, false, null, false);
            if (x2 != null && x2 != x) {
                mp5Var3 = mp5.i(x2, m);
            }
            z3 = i > hl.M(72.0f) && x2 != null && x2.w >= 90;
            bitmapDrawable = bitmapDrawable2;
            mp5Var = i2;
        } else {
            if (F0 == null) {
                bitmapDrawable = bitmapDrawable2;
                mp5Var = null;
                mp5Var2 = null;
                z3 = false;
                if (mp5Var != null && bitmapDrawable == null && mp5Var2 == null) {
                    return false;
                }
                if (!z2) {
                    p = "72_72";
                    str2 = str;
                } else {
                    if (z3) {
                        str2 = str;
                        str3 = str2;
                        de0Var.a.Z(mp5Var, str2, mp5Var2, str3, bitmapDrawable, 0L, null, a77Var, 1);
                        de0Var.f();
                        return true;
                    }
                    str2 = str;
                    p = se4.p(str2, "_b");
                }
                str3 = p;
                de0Var.a.Z(mp5Var, str2, mp5Var2, str3, bitmapDrawable, 0L, null, a77Var, 1);
                de0Var.f();
                return true;
            }
            TLRPC.PhotoSize x3 = zc4.x(F0.thumbs, i, z, null, true);
            mp5 c = x3 != null ? mp5.c(x3, F0) : null;
            if (bitmapDrawable2 == null) {
                bitmapDrawable2 = lp5.i(F0.thumbs);
            }
            TLRPC.PhotoSize x4 = (z2 || i > hl.M(72.0f)) ? zc4.x(F0.thumbs, hl.M(72.0f), true, null, true) : zc4.x(F0.thumbs, 40, false, null, false);
            if (x4 != null && x4 != x3) {
                mp5Var3 = mp5.c(x4, F0);
            }
            z3 = i > hl.M(72.0f) && x4 != null && x4.w >= 90;
            bitmapDrawable = bitmapDrawable2;
            mp5Var = c;
        }
        mp5Var2 = mp5Var3;
        if (mp5Var != null) {
        }
        if (!z2) {
        }
        str3 = p;
        de0Var.a.Z(mp5Var, str2, mp5Var2, str3, bitmapDrawable, 0L, null, a77Var, 1);
        de0Var.f();
        return true;
    }

    public static String t(a77 a77Var) {
        TLRPC.Document F0 = a77Var.F0();
        if (a77.K4(a77Var.k) && F0 != null) {
            ArrayList<TLRPC.DocumentAttribute> arrayList = F0.attributes;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i);
                i++;
                TLRPC.DocumentAttribute documentAttribute2 = documentAttribute;
                if (documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo) {
                    return hl.h0((int) documentAttribute2.duration, false, false);
                }
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [android.text.Spannable] */
    public static CharSequence u(int i, TextPaint textPaint, CharSequence charSequence) {
        CharSequence charSequence2 = charSequence;
        charSequence2 = charSequence;
        if (charSequence != null && i > 0) {
            SpannableStringBuilder spannableStringBuilder = charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableStringBuilder(charSequence);
            spannableStringBuilder.setSpan(new pa4(textPaint.getFontMetricsInt(), i), 0, spannableStringBuilder.length(), 18);
            charSequence2 = spannableStringBuilder;
        }
        return charSequence2;
    }

    public final void a(boolean z) {
        int M = hl.M(8.0f);
        de0[] de0VarArr = this.d;
        if (!z) {
            de0VarArr[0].getImageReceiver().r0(M, 0, 0, M);
            de0VarArr[1].getImageReceiver().r0(0, M, 0, 0);
            de0VarArr[2].getImageReceiver().r0(0, 0, M, 0);
        } else {
            for (de0 de0Var : de0VarArr) {
                de0Var.setRoundRadius(M);
            }
        }
    }

    public final boolean c(a77 a77Var) {
        if (!a77.K4(a77Var.k) || a77Var.g4()) {
            return false;
        }
        boolean z = qia.a;
        if (!oa6.e(1024) || a77Var.x3() || a77Var.t2()) {
            return false;
        }
        if (a77Var.z0 || a77Var.y0) {
            return true;
        }
        return a77Var.B() && yq3.q(this.a).d(a77Var);
    }

    public final void d(Canvas canvas) {
        if (!this.Q || this.n0) {
            return;
        }
        float V1 = hl.V1(this.S, hl.M(14.0f), hl.M(60.0f));
        if (xd6.a0) {
            canvas.drawLine(0.0f, getHeight() - 1, getWidth() - V1, getHeight() - 1, xrb.j0);
        } else {
            canvas.drawLine(V1, getHeight() - 1, getWidth(), getHeight() - 1, xrb.j0);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        float M;
        float f4 = this.h0;
        if (f4 == 0.0f) {
            super.dispatchDraw(canvas);
            d(canvas);
            return;
        }
        boolean z = xd6.a0;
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
        int i = xrb.Fi;
        trb trbVar = this.b;
        int v0 = xrb.v0(i, trbVar);
        Paint paint = this.i0;
        paint.setColor(v0);
        float f6 = height;
        canvas.drawRect(f2, 0.0f, f, f6, paint);
        if (this.k0 == null) {
            Drawable mutate = getContext().getDrawable(R.drawable.news_compact).mutate();
            this.k0 = mutate;
            mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        String M0 = xd6.M0(2131747989, null);
        float min = Math.min(1.0f, f4 / hl.M(88.0f));
        if (z) {
            f3 = 2.0f;
            M = width - (hl.M(88.0f) / 2.0f);
        } else {
            f3 = 2.0f;
            M = hl.M(88.0f) / 2.0f;
        }
        float f7 = f6 / f3;
        canvas.save();
        canvas.clipRect(f2, 0.0f, f, f6);
        float S1 = hl.S1(0.6f, 1.0f, min) * (min >= 1.0f ? 1.1f : 1.0f);
        int M2 = hl.M(24.0f);
        canvas.save();
        canvas.scale(S1, S1, M, f7 - hl.M(8.0f));
        float f8 = M2 / f3;
        this.k0.setBounds((int) (M - f8), (int) ((f7 - hl.M(8.0f)) - f8), (int) (M + f8), (int) ((f7 - hl.M(8.0f)) + f8));
        int i2 = (int) (min * 255.0f);
        this.k0.setAlpha(i2);
        this.k0.draw(canvas);
        canvas.restore();
        TextPaint textPaint = this.j0;
        textPaint.setAlpha(i2);
        canvas.drawText(M0, M - (textPaint.measureText(M0) / f3), f7 + hl.M(18.0f), textPaint);
        canvas.restore();
        canvas.save();
        if (z) {
            f4 = -f4;
        }
        canvas.translate(f4, 0.0f);
        paint.setColor(xrb.v0(xrb.d6, trbVar));
        canvas.drawRect(0.0f, 0.0f, width, f6, paint);
        super.dispatchDraw(canvas);
        d(canvas);
        canvas.restore();
    }

    @Override // iw5
    public final void e(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override // iw5
    public final void f(Canvas canvas, float f) {
        this.n0 = true;
        draw(canvas);
        this.n0 = false;
    }

    public final la4 g(Context context) {
        la4 la4Var = new la4(context);
        q(la4Var, 12, xrb.G6);
        la4Var.setTextColor(-1);
        la4Var.setGravity(17);
        la4Var.setPadding(hl.M(4.0f), 0, hl.M(4.0f), 0);
        la4Var.setBackground(xrb.b0(hl.M(4.0f), TLObject.FLAG_31));
        return la4Var;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateDefaultLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    public ArrayList<a77> getMedia() {
        return this.H;
    }

    public a77 getMessage() {
        return this.J;
    }

    public int getMorphHeight() {
        return Math.round(hl.V1(this.S, this.V, this.W));
    }

    public float getProgress() {
        return this.S;
    }

    public final boolean j(int i) {
        if (this.S < 1.0f) {
            return false;
        }
        ArrayList arrayList = this.F;
        return i < arrayList.size() && ((de0) arrayList.get(i)).getImageReceiver().C();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    public final void k() {
        if (this.N) {
            return;
        }
        ArrayList arrayList = this.H;
        if (arrayList.isEmpty()) {
            return;
        }
        ?? r2 = 1;
        this.N = true;
        if (this.g0.length != arrayList.size()) {
            this.g0 = new String[arrayList.size()];
        }
        boolean z = false;
        int i = 0;
        while (i < arrayList.size()) {
            String[] strArr = this.g0;
            Point point = hl.q;
            int min = (int) (Math.min(point.x, point.y) / hl.p);
            strArr[i] = min + "_" + ((int) (min * 1.34f));
            a77 a77Var = (a77) arrayList.get(i);
            boolean c = c(a77Var);
            ArrayList arrayList2 = this.F;
            if (c) {
                de0 de0Var = (de0) arrayList2.get(i);
                String str = this.g0[i];
                boolean z2 = this.S >= 1.0f ? r2 : z;
                TLRPC.Document F0 = a77Var.F0();
                mp5 mp5Var = null;
                TLRPC.PhotoSize x = zc4.x(F0.thumbs, hl.Z0(z), z, null, r2);
                TLRPC.PhotoSize x2 = zc4.x(F0.thumbs, 40, z, null, z);
                ImageReceiver imageReceiver = de0Var.getImageReceiver();
                imageReceiver.x0 = r2;
                imageReceiver.u0 = z2;
                imageReceiver.M(r2);
                mp5 b = mp5.b(F0);
                mp5 c2 = mp5.c(x, F0);
                if (x2 != null && x2 != x) {
                    mp5Var = mp5.c(x2, F0);
                }
                imageReceiver.Y(b, "g", c2, str, mp5Var, se4.p(str, "_b"), a77Var.I1, F0.size, null, a77Var, 0);
                if (z2) {
                    imageReceiver.w0(false);
                }
            } else {
                p((de0) arrayList2.get(i), a77Var, hl.Z0(z), false, this.g0[i], false);
            }
            i++;
            r2 = 1;
            z = false;
        }
        for (int i2 = 0; i2 < this.P && i2 < arrayList.size(); i2++) {
            p(this.d[i2], (a77) arrayList.get(i2), hl.Z0(false), false, this.g0[i2], true);
        }
        this.m0 = this.S >= 1.0f;
        s();
    }

    public final void l(View view, float f, float f2, float f3) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        view.setPivotX(xd6.a0 ? measuredWidth : 0.0f);
        view.setPivotY(0.0f);
        view.setScaleX(f3);
        view.setScaleY(f3);
        if (xd6.a0) {
            f = (getMeasuredWidth() - f) - measuredWidth;
        }
        int floor = (int) Math.floor(f);
        int floor2 = (int) Math.floor(f2);
        view.layout(floor, floor2, measuredWidth + floor, measuredHeight + floor2);
        view.setTranslationX(f - floor);
        view.setTranslationY(f2 - floor2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:143:0x02f0, code lost:
    
        if (((android.text.style.StyleSpan) r14).getStyle() == 1) goto L176;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0275 A[LOOP:2: B:106:0x0273->B:107:0x0275, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0409  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0425  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0473 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0488  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x049c  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x04d2  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x04e9  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0502  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x05ba  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0606  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0610  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x062f  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x063c  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0672 A[LOOP:10: B:287:0x0664->B:289:0x0672, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:290:0x06c3 A[EDGE_INSN: B:290:0x06c3->B:291:0x06c3 BREAK  A[LOOP:10: B:287:0x0664->B:289:0x0672], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:294:0x06ca  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x0779  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x07cc  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x0632  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x0609  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x0600 A[ADDED_TO_REGION, EDGE_INSN: B:347:0x0600->B:251:0x0600 BREAK  A[LOOP:7: B:237:0x05b0->B:248:0x05fd], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:348:0x050d  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x04e4  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x0497  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x0442  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x03f2  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x0374  */
    /* JADX WARN: Type inference failed for: r7v40, types: [java.lang.CharSequence] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o(a77 a77Var, ArrayList arrayList) {
        String str;
        int i;
        int e;
        CharSequence charSequence;
        int i2;
        int i3;
        boolean z;
        TextView textView;
        CharSequence charSequence2;
        int i4;
        int i5;
        int length;
        int i6;
        int i7;
        int i8;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int size;
        int i9;
        CharSequence charSequence3;
        boolean isEmpty;
        xa4 xa4Var;
        CharSequence m;
        CharSequence u;
        int i10;
        float f;
        int i11;
        int size2;
        TextView[] textViewArr;
        de0[] de0VarArr;
        int i12;
        int i13;
        ArrayList arrayList4;
        int size3;
        int size4;
        ArrayList arrayList5;
        int i14;
        oa4 oa4Var;
        int i15;
        ArrayList<TLRPC.MessageEntity> arrayList6;
        CharSequence w1;
        int indexOf;
        ?? w12;
        Object[] objArr;
        int i16;
        int i17;
        String str2;
        boolean i18;
        ArrayList<TLRPC.MessageEntity> arrayList7;
        this.J = a77Var;
        TLRPC.Message message = a77Var.k;
        long B0 = a77.B0(message);
        int i19 = this.a;
        TLObject M0 = B0 < 0 ? ef7.s1(i19).M0(Long.valueOf(-B0)) : ef7.s1(i19).X1(Long.valueOf(B0));
        rb0 rb0Var = new rb0((trb) null);
        if (M0 instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) M0;
            rb0Var.p(chat);
            str = chat.title;
            i = gd2.F(chat);
        } else if (M0 instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) M0;
            rb0Var.q(user);
            str = jfc.r(user);
            i = jfc.f(user);
        } else {
            str = "";
            i = 0;
        }
        trb trbVar = this.b;
        if (i < 7) {
            e = xrb.v0(xrb.r8[i], trbVar);
        } else {
            ve7 ve7Var = ef7.s1(i19).F3;
            ue7 d = ve7Var != null ? ve7Var.d(i) : null;
            e = d != null ? d.e(0, trbVar) : xrb.v0(xrb.r8[0], trbVar);
        }
        this.R = e;
        this.c.g(M0, rb0Var);
        ArrayList arrayList8 = a77Var.a2;
        if (arrayList8 == null || arrayList8.isEmpty() || (charSequence = hl.w1(str, arrayList8, trbVar)) == null) {
            charSequence = str;
        }
        TextView textView2 = this.f;
        textView2.setText(bw3.m(charSequence, textView2.getPaint().getFontMetricsInt(), false, null, 0));
        long j = message.date;
        long currentTimeMillis = (System.currentTimeMillis() / 1000) - j;
        String P = (currentTimeMillis < 3600 || currentTimeMillis >= 86400) ? xd6.P(j) : xd6.G((int) (currentTimeMillis / 3600), "ShortHoursAgo", new Object[0]);
        TextView textView3 = this.h;
        textView3.setText(P);
        int i20 = message.views;
        String S = i20 > 0 ? xd6.S(null, i20) : null;
        TextView textView4 = this.n;
        textView4.setText(S);
        textView4.setVisibility(message.views > 0 ? 0 : 8);
        boolean z2 = TextUtils.isEmpty(message.message) && message.rich_message == null;
        if (!z2 || message.media == null || a77Var.F3()) {
            i2 = -1;
        } else {
            TLRPC.MessageMedia messageMedia = a77Var.k.media;
            i2 = ((messageMedia instanceof TLRPC.TL_messageMediaPoll) || (messageMedia instanceof TLRPC.TL_messageMediaToDo) || (messageMedia instanceof TLRPC.TL_messageMediaGame) || (messageMedia instanceof TLRPC.TL_messageMediaInvoice)) ? xrb.o9 : (a77Var.D != 14 || (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) || (arrayList != null && arrayList.size() > 1)) ? xrb.p9 : xrb.o9;
        }
        if (!TextUtils.isEmpty(message.message)) {
            i3 = i19;
            z = z2;
            textView = textView3;
            charSequence2 = message.message;
        } else if (arrayList == null || arrayList.size() <= 1) {
            i3 = i19;
            z = z2;
            if (a77Var.D == 14) {
                textView = textView3;
                charSequence2 = b00.j("🎧 \u2068", a77Var.w1(true), " - ", a77Var.y1(true), "\u2069");
            } else {
                textView = textView3;
                charSequence2 = a77Var.v;
            }
        } else {
            int size5 = arrayList.size();
            i3 = i19;
            int i21 = 0;
            boolean z3 = false;
            while (i21 < size5) {
                Object obj = arrayList.get(i21);
                int i22 = i21 + 1;
                a77 a77Var2 = (a77) obj;
                boolean z4 = z2;
                z3 |= a77.K4(a77Var2.k) || a77Var2.g4();
                i21 = i22;
                z2 = z4;
            }
            z = z2;
            charSequence2 = xd6.G(arrayList.size(), z3 ? "Media" : "Photos", new Object[0]);
            textView = textView3;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence2 != null ? charSequence2 : "");
        boolean isEmpty2 = TextUtils.isEmpty(message.message);
        gm gmVar = this.r;
        if (!isEmpty2 && (arrayList7 = message.entities) != null && !arrayList7.isEmpty() && spannableStringBuilder.length() == message.message.length()) {
            a77.A5(spannableStringBuilder, message.entities, gmVar.getPaint().getFontMetricsInt(), false);
        }
        if (!z && a77Var.z != null) {
            if (arrayList != null && !arrayList.isEmpty()) {
                int size6 = arrayList.size();
                int i23 = 0;
                while (true) {
                    if (i23 >= size6) {
                        i18 = false;
                        break;
                    }
                    Object obj2 = arrayList.get(i23);
                    i23++;
                    if (i((a77) obj2)) {
                        i18 = true;
                        break;
                    }
                }
            } else {
                i18 = i(a77Var);
            }
            if (!i18) {
                i4 = 0;
                spannableStringBuilder.insert(0, (CharSequence) (a77.K4(a77Var.k) ? "📹 " : a77.Q4(a77Var.k) ? "🎤 " : a77Var.I3() ? "🎧 " : a77.R3(a77Var.k) ? "🖼 " : "📎 "));
                yv3[] yv3VarArr = (yv3[]) spannableStringBuilder.getSpans(i4, spannableStringBuilder.length(), yv3.class);
                for (yv3 yv3Var : yv3VarArr) {
                    spannableStringBuilder.removeSpan(yv3Var);
                }
                for (i5 = 0; i5 < spannableStringBuilder.length(); i5++) {
                    if (spannableStringBuilder.charAt(i5) == '\n') {
                        spannableStringBuilder.replace(i5, i5 + 1, (CharSequence) " ");
                    }
                }
                if (!TextUtils.isEmpty(message.message)) {
                    a77.b(spannableStringBuilder, message.entities, false, true, false, false, 0);
                }
                Object[] spans = spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), Object.class);
                length = spans.length;
                i6 = 0;
                while (i6 < length) {
                    Object obj3 = spans[i6];
                    if ((obj3 instanceof ClickableSpan) || (obj3 instanceof dcc) || (obj3 instanceof TypefaceSpan) || (obj3 instanceof tk2) || (obj3 instanceof pk2) || (obj3 instanceof e59) || (obj3 instanceof ParagraphStyle)) {
                        objArr = spans;
                        i16 = length;
                        i17 = i6;
                        str2 = str;
                        spannableStringBuilder.removeSpan(obj3);
                    } else {
                        if (obj3 instanceof xbc) {
                            objArr = spans;
                        } else {
                            if (obj3 instanceof StyleSpan) {
                                objArr = spans;
                            } else {
                                objArr = spans;
                            }
                            if (obj3 instanceof qqb) {
                                pqb pqbVar = ((qqb) obj3).b;
                                i16 = length;
                                if (pqbVar.b() == hl.o()) {
                                    int spanStart = spannableStringBuilder.getSpanStart(obj3);
                                    int spanEnd = spannableStringBuilder.getSpanEnd(obj3);
                                    i17 = i6;
                                    int spanFlags = spannableStringBuilder.getSpanFlags(obj3);
                                    str2 = str;
                                    pqb pqbVar2 = new pqb(pqbVar);
                                    pqbVar2.a &= -2;
                                    spannableStringBuilder.removeSpan(obj3);
                                    if (pqbVar2.a != 0) {
                                        spannableStringBuilder.setSpan(new qqb(pqbVar2, 0), spanStart, spanEnd, spanFlags);
                                    }
                                }
                            } else {
                                i16 = length;
                            }
                            i17 = i6;
                            str2 = str;
                        }
                        i16 = length;
                        i17 = i6;
                        str2 = str;
                        spannableStringBuilder.removeSpan(obj3);
                    }
                    i6 = i17 + 1;
                    spans = objArr;
                    length = i16;
                    str = str2;
                }
                String str3 = str;
                if (i2 < 0) {
                    i7 = 0;
                    spannableStringBuilder.setSpan(new kp4(i2, trbVar), 0, spannableStringBuilder.length(), 33);
                } else {
                    i7 = 0;
                }
                if (arrayList8 != null && !arrayList8.isEmpty()) {
                    indexOf = spannableStringBuilder.toString().toLowerCase().indexOf((String) arrayList8.get(i7));
                    if (indexOf > 40) {
                        int i24 = indexOf - 20;
                        while (true) {
                            if (i24 >= indexOf) {
                                break;
                            }
                            if (Character.isWhitespace(spannableStringBuilder.charAt(i24))) {
                                spannableStringBuilder.delete(0, i24 + 1);
                                spannableStringBuilder.insert(0, (CharSequence) "…");
                                break;
                            }
                            i24++;
                        }
                    }
                    w12 = hl.w1(spannableStringBuilder, arrayList8, trbVar);
                    if (w12 != 0) {
                        spannableStringBuilder = w12;
                    }
                }
                gmVar.setText(u((int) (hl.M(19.0f) - gmVar.getPaint().getFontSpacing()), gmVar.getPaint(), bw3.m(spannableStringBuilder, gmVar.getPaint().getFontMetricsInt(), false, null, 0)));
                this.U = 1.0f;
                if (arrayList == null) {
                    i8 = 1;
                    if (arrayList.size() > 1) {
                        arrayList2 = arrayList;
                        this.K = arrayList2;
                        arrayList3 = this.H;
                        arrayList3.clear();
                        size = arrayList2.size();
                        i9 = 0;
                        while (i9 < size) {
                            Object obj4 = arrayList2.get(i9);
                            i9++;
                            a77 a77Var3 = (a77) obj4;
                            if (i(a77Var3)) {
                                arrayList3.add(a77Var3);
                            }
                        }
                        if (!TextUtils.isEmpty(message.message)) {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(message.message);
                            a77.b(spannableStringBuilder2, message.entities, false, true, false, false, 0);
                            charSequence3 = spannableStringBuilder2;
                        } else if (!z || arrayList3.isEmpty()) {
                            charSequence3 = a77Var.v;
                            if (i2 >= 0 && !TextUtils.isEmpty(charSequence3)) {
                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(charSequence3);
                                spannableStringBuilder3.setSpan(new kp4(i2, trbVar), 0, spannableStringBuilder3.length(), 33);
                                charSequence3 = spannableStringBuilder3;
                            }
                        } else {
                            charSequence3 = null;
                        }
                        isEmpty = TextUtils.isEmpty(charSequence3);
                        this.M = !isEmpty;
                        if (!isEmpty && arrayList8 != null && !arrayList8.isEmpty() && (w1 = hl.w1(charSequence3, arrayList8, trbVar)) != null) {
                            charSequence3 = w1;
                        }
                        boolean z5 = this.M;
                        xa4Var = this.x;
                        m = z5 ? bw3.m(charSequence3, xa4Var.getPaint().getFontMetricsInt(), false, null, 0) : null;
                        if (this.M && !TextUtils.isEmpty(message.message) && (arrayList6 = message.entities) != null && !arrayList6.isEmpty() && m.length() == message.message.length()) {
                            m = a77.A5(m, message.entities, xa4Var.getPaint().getFontMetricsInt(), false);
                        }
                        xa4Var.setAccentColor(this.R);
                        u = this.M ? u(hl.M(1.0f), xa4Var.getPaint(), new SpannableStringBuilder(m)) : null;
                        boolean z6 = !message.noforwards || ef7.s1(i3).E2(B0);
                        xa4Var.T = false;
                        xa4Var.U = false;
                        xa4Var.b0 = 0;
                        if (u == null) {
                            xa4Var.a0 = null;
                            xa4Var.setText((CharSequence) null);
                            f = 1.0f;
                            i10 = 2;
                        } else {
                            SpannableStringBuilder spannableStringBuilder4 = u instanceof SpannableStringBuilder ? (SpannableStringBuilder) u : new SpannableStringBuilder(u);
                            for (tk2 tk2Var : (tk2[]) spannableStringBuilder4.getSpans(0, spannableStringBuilder4.length(), tk2.class)) {
                                int spanStart2 = spannableStringBuilder4.getSpanStart(tk2Var);
                                int spanEnd2 = spannableStringBuilder4.getSpanEnd(tk2Var);
                                if (spanStart2 >= 0 && spanEnd2 > spanStart2) {
                                    spannableStringBuilder4.setSpan(new ta4(tk2Var, spanStart2 == 0, spanEnd2 >= spannableStringBuilder4.length() || spanEnd2 + 1 >= spannableStringBuilder4.length(), z6, xa4Var.getPaint()), spanStart2, spanEnd2, 33);
                                }
                            }
                            i10 = 2;
                            boolean z7 = false;
                            f59[] f59VarArr = (f59[]) spannableStringBuilder4.getSpans(0, spannableStringBuilder4.length(), f59.class);
                            int length2 = f59VarArr.length;
                            int i25 = 0;
                            while (i25 < length2) {
                                f59 f59Var = f59VarArr[i25];
                                int spanStart3 = spannableStringBuilder4.getSpanStart(f59Var);
                                int spanEnd3 = spannableStringBuilder4.getSpanEnd(f59Var);
                                if (spanStart3 >= 0 && spanEnd3 > spanStart3) {
                                    f59Var.b = z7;
                                    spannableStringBuilder4.setSpan(new wa4(hl.M(qia.S0 - 2)), spanStart3, spanEnd3, 33);
                                }
                                i25++;
                                z7 = false;
                            }
                            xa4Var.a0 = spannableStringBuilder4;
                            xa4Var.e(spannableStringBuilder4);
                            xa4Var.requestLayout();
                            f = 1.0f;
                        }
                        xa4Var.setAlpha(f);
                        this.P = 0;
                        i11 = 0;
                        while (true) {
                            size2 = arrayList2.size();
                            textViewArr = this.e;
                            de0VarArr = this.d;
                            if (i11 >= size2 || (i15 = this.P) >= de0VarArr.length) {
                                break;
                            }
                            de0 de0Var = de0VarArr[i15];
                            de0Var.setImageDrawable(null);
                            if (p(de0Var, (a77) arrayList2.get(i11), hl.M(72.0f), true, "72_72", false)) {
                                int i26 = this.P;
                                if (i26 < textViewArr.length) {
                                    textViewArr[i26].setText(t((a77) arrayList2.get(i11)));
                                }
                                this.P++;
                            }
                            i11++;
                        }
                        this.L = this.P > 0;
                        i12 = 0;
                        while (i12 < de0VarArr.length) {
                            de0VarArr[i12].setVisibility(i12 < this.P ? 0 : 8);
                            if (i12 >= this.P) {
                                de0VarArr[i12].setImageDrawable(null);
                            }
                            i12++;
                        }
                        boolean z8 = this.P < 3;
                        this.O = z8;
                        a(z8);
                        i13 = 0;
                        while (i13 < textViewArr.length) {
                            TextView textView5 = textViewArr[i13];
                            int i27 = this.P;
                            textView5.setVisibility((i13 >= i27 || i27 > i10 || TextUtils.isEmpty(textView5.getText())) ? 8 : 0);
                            i13++;
                            i10 = 2;
                        }
                        this.N = false;
                        this.y.scrollTo(0, 0);
                        while (true) {
                            arrayList4 = this.F;
                            size3 = arrayList4.size();
                            size4 = arrayList3.size();
                            arrayList5 = this.G;
                            if (size3 >= size4) {
                                break;
                            }
                            na4 na4Var = new na4(getContext());
                            na4Var.setRoundRadius(hl.M(10.0f));
                            na4Var.getImageReceiver().l1 = (byte) 2;
                            na4Var.getImageReceiver().h1 = new ia4(this);
                            na4Var.setTag(Integer.valueOf(arrayList4.size()));
                            arrayList4.add(na4Var);
                            zc zcVar = this.E;
                            zcVar.addView(na4Var);
                            la4 g = g(getContext());
                            g.setTag(Integer.valueOf(arrayList5.size()));
                            arrayList5.add(g);
                            zcVar.addView(g);
                        }
                        i14 = 0;
                        while (i14 < arrayList4.size()) {
                            de0 de0Var2 = (de0) arrayList4.get(i14);
                            TextView textView6 = (TextView) arrayList5.get(i14);
                            de0Var2.setImageDrawable(null);
                            boolean z9 = i14 < arrayList3.size();
                            de0Var2.setVisibility(z9 ? 0 : 8);
                            String t = z9 ? t((a77) arrayList3.get(i14)) : null;
                            la4 la4Var = (la4) textView6;
                            if (la4Var.a) {
                                la4Var.a = false;
                                la4Var.setCompoundDrawables(null, null, null, null);
                            }
                            textView6.setText(t);
                            textView6.setVisibility(TextUtils.isEmpty(t) ? 8 : 0);
                            na4 na4Var2 = (na4) de0Var2;
                            boolean z10 = z9 && a77.K4(((a77) arrayList3.get(i14)).k) && !c((a77) arrayList3.get(i14));
                            if (na4Var2.H != z10) {
                                na4Var2.H = z10;
                                na4Var2.invalidate();
                            }
                            i14++;
                        }
                        hl.r(this.l0);
                        setContentDescription(str3 + ", " + ((Object) textView.getText()) + ", " + ((Object) gmVar.getText()));
                        oa4Var = this.I;
                        if (oa4Var != null) {
                            ap7 ap7Var = (ap7) oa4Var;
                            ep7 ep7Var = ap7Var.v3;
                            cp7 cp7Var = (cp7) ep7Var.V.get(ep7.N0(ap7Var.n3, a77Var));
                            if (cp7Var == null) {
                                cp7Var = ep7Var.U;
                            }
                            this.S = Math.max(0.0f, Math.min(1.0f, cp7Var.a));
                            ap7 ap7Var2 = (ap7) this.I;
                            cp7 cp7Var2 = (cp7) ap7Var2.v3.W.get(ep7.N0(ap7Var2.n3, a77Var));
                            this.T = Math.max(0.0f, Math.min(1.0f, cp7Var2 != null ? cp7Var2.a : 0.0f));
                        }
                        if (this.S > 0.0f) {
                            k();
                        }
                        requestLayout();
                    }
                } else {
                    i8 = 1;
                }
                arrayList2 = new ArrayList(i8);
                arrayList2.add(a77Var);
                this.K = arrayList2;
                arrayList3 = this.H;
                arrayList3.clear();
                size = arrayList2.size();
                i9 = 0;
                while (i9 < size) {
                }
                if (!TextUtils.isEmpty(message.message)) {
                }
                isEmpty = TextUtils.isEmpty(charSequence3);
                this.M = !isEmpty;
                if (!isEmpty) {
                    charSequence3 = w1;
                }
                boolean z52 = this.M;
                xa4Var = this.x;
                if (z52) {
                }
                if (this.M) {
                    m = a77.A5(m, message.entities, xa4Var.getPaint().getFontMetricsInt(), false);
                }
                xa4Var.setAccentColor(this.R);
                if (this.M) {
                }
                if (message.noforwards) {
                }
                xa4Var.T = false;
                xa4Var.U = false;
                xa4Var.b0 = 0;
                if (u == null) {
                }
                xa4Var.setAlpha(f);
                this.P = 0;
                i11 = 0;
                while (true) {
                    size2 = arrayList2.size();
                    textViewArr = this.e;
                    de0VarArr = this.d;
                    if (i11 >= size2) {
                        break;
                    } else {
                        break;
                    }
                    i11++;
                }
                this.L = this.P > 0;
                i12 = 0;
                while (i12 < de0VarArr.length) {
                }
                if (this.P < 3) {
                }
                this.O = z8;
                a(z8);
                i13 = 0;
                while (i13 < textViewArr.length) {
                }
                this.N = false;
                this.y.scrollTo(0, 0);
                while (true) {
                    arrayList4 = this.F;
                    size3 = arrayList4.size();
                    size4 = arrayList3.size();
                    arrayList5 = this.G;
                    if (size3 >= size4) {
                    }
                    na4 na4Var3 = new na4(getContext());
                    na4Var3.setRoundRadius(hl.M(10.0f));
                    na4Var3.getImageReceiver().l1 = (byte) 2;
                    na4Var3.getImageReceiver().h1 = new ia4(this);
                    na4Var3.setTag(Integer.valueOf(arrayList4.size()));
                    arrayList4.add(na4Var3);
                    zc zcVar2 = this.E;
                    zcVar2.addView(na4Var3);
                    la4 g2 = g(getContext());
                    g2.setTag(Integer.valueOf(arrayList5.size()));
                    arrayList5.add(g2);
                    zcVar2.addView(g2);
                }
                i14 = 0;
                while (i14 < arrayList4.size()) {
                }
                hl.r(this.l0);
                setContentDescription(str3 + ", " + ((Object) textView.getText()) + ", " + ((Object) gmVar.getText()));
                oa4Var = this.I;
                if (oa4Var != null) {
                }
                if (this.S > 0.0f) {
                }
                requestLayout();
            }
        }
        i4 = 0;
        yv3[] yv3VarArr2 = (yv3[]) spannableStringBuilder.getSpans(i4, spannableStringBuilder.length(), yv3.class);
        while (r12 < r11) {
        }
        while (i5 < spannableStringBuilder.length()) {
        }
        if (!TextUtils.isEmpty(message.message)) {
        }
        Object[] spans2 = spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), Object.class);
        length = spans2.length;
        i6 = 0;
        while (i6 < length) {
        }
        String str32 = str;
        if (i2 < 0) {
        }
        if (arrayList8 != null) {
            indexOf = spannableStringBuilder.toString().toLowerCase().indexOf((String) arrayList8.get(i7));
            if (indexOf > 40) {
            }
            w12 = hl.w1(spannableStringBuilder, arrayList8, trbVar);
            if (w12 != 0) {
            }
        }
        gmVar.setText(u((int) (hl.M(19.0f) - gmVar.getPaint().getFontSpacing()), gmVar.getPaint(), bw3.m(spannableStringBuilder, gmVar.getPaint().getFontMetricsInt(), false, null, 0)));
        this.U = 1.0f;
        if (arrayList == null) {
        }
        arrayList2 = new ArrayList(i8);
        arrayList2.add(a77Var);
        this.K = arrayList2;
        arrayList3 = this.H;
        arrayList3.clear();
        size = arrayList2.size();
        i9 = 0;
        while (i9 < size) {
        }
        if (!TextUtils.isEmpty(message.message)) {
        }
        isEmpty = TextUtils.isEmpty(charSequence3);
        this.M = !isEmpty;
        if (!isEmpty) {
        }
        boolean z522 = this.M;
        xa4Var = this.x;
        if (z522) {
        }
        if (this.M) {
        }
        xa4Var.setAccentColor(this.R);
        if (this.M) {
        }
        if (message.noforwards) {
        }
        xa4Var.T = false;
        xa4Var.U = false;
        xa4Var.b0 = 0;
        if (u == null) {
        }
        xa4Var.setAlpha(f);
        this.P = 0;
        i11 = 0;
        while (true) {
            size2 = arrayList2.size();
            textViewArr = this.e;
            de0VarArr = this.d;
            if (i11 >= size2) {
            }
            i11++;
        }
        this.L = this.P > 0;
        i12 = 0;
        while (i12 < de0VarArr.length) {
        }
        if (this.P < 3) {
        }
        this.O = z8;
        a(z8);
        i13 = 0;
        while (i13 < textViewArr.length) {
        }
        this.N = false;
        this.y.scrollTo(0, 0);
        while (true) {
            arrayList4 = this.F;
            size3 = arrayList4.size();
            size4 = arrayList3.size();
            arrayList5 = this.G;
            if (size3 >= size4) {
            }
            na4 na4Var32 = new na4(getContext());
            na4Var32.setRoundRadius(hl.M(10.0f));
            na4Var32.getImageReceiver().l1 = (byte) 2;
            na4Var32.getImageReceiver().h1 = new ia4(this);
            na4Var32.setTag(Integer.valueOf(arrayList4.size()));
            arrayList4.add(na4Var32);
            zc zcVar22 = this.E;
            zcVar22.addView(na4Var32);
            la4 g22 = g(getContext());
            g22.setTag(Integer.valueOf(arrayList5.size()));
            arrayList5.add(g22);
            zcVar22.addView(g22);
        }
        i14 = 0;
        while (i14 < arrayList4.size()) {
        }
        hl.r(this.l0);
        setContentDescription(str32 + ", " + ((Object) textView.getText()) + ", " + ((Object) gmVar.getText()));
        oa4Var = this.I;
        if (oa4Var != null) {
        }
        if (this.S > 0.0f) {
        }
        requestLayout();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.N) {
            s();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        hl.r(this.l0);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        float f;
        float y;
        int measuredWidth = getMeasuredWidth();
        float f2 = this.S;
        boolean z2 = xd6.a0;
        int M2 = hl.M(18.0f);
        de0 de0Var = this.c;
        de0Var.setRoundRadius(M2);
        l(de0Var, hl.M(14.0f), hl.V1(f2, hl.M(10.0f), hl.M(12.0f)), hl.S1(16.0f, 36.0f, f2) / 36.0f);
        float f3 = 1.0f;
        float S1 = hl.S1(0.8666667f, 1.0f, this.S);
        TextView textView = this.f;
        textView.setTextColor(fn2.f(f2, xrb.v0(xrb.G6, this.b), this.R));
        l(textView, hl.V1(f2, hl.M(36.0f), hl.M(60.0f)), hl.V1(f2, hl.M(18.0f), hl.M(22.0f)) - ((textView.getMeasuredHeight() * S1) / 2.0f), S1);
        float M3 = hl.M(36.0f) + (textView.getMeasuredWidth() * S1) + hl.M(6.0f);
        int M4 = measuredWidth - hl.M(14.0f);
        View view = this.h;
        float S12 = hl.S1(M3, M4 - view.getMeasuredWidth(), f2);
        l(view, S12, hl.V1(f2, hl.M(18.0f), hl.M(22.0f)) - (view.getMeasuredHeight() / 2.0f), 1.0f);
        float S13 = hl.S1(0.7f, 1.0f, f2);
        float M5 = S12 - hl.M(10.0f);
        View view2 = this.n;
        l(view2, M5 - view2.getMeasuredWidth(), ((view.getMeasuredHeight() - view2.getMeasuredHeight()) / 2.0f) + (hl.V1(f2, hl.M(18.0f), hl.M(22.0f)) - (view.getMeasuredHeight() / 2.0f)), 1.0f);
        view2.setPivotX(xd6.a0 ? 0.0f : view2.getMeasuredWidth());
        view2.setPivotY(view2.getMeasuredHeight() / 2.0f);
        view2.setScaleX(S13);
        view2.setScaleY(S13);
        view2.setAlpha(f2);
        float V1 = hl.V1(f2, hl.M(14.0f), hl.M(60.0f));
        float V12 = hl.V1(f2, hl.M(31.0f), hl.M(36.0f));
        float n = n(f2, 0.0f, 0.6f);
        float n2 = n(f2, 0.3f, 1.0f);
        float S14 = hl.S1(1.0f, 1.0666667f, f2);
        View view3 = this.r;
        l(view3, V1, V12, S14);
        view3.setVisibility(n < 1.0f ? 0 : 4);
        view3.setAlpha((1.0f - n) * this.U);
        float S15 = hl.S1(0.875f, 1.0f, f2);
        View view4 = this.w;
        l(view4, V1, V12, S15);
        xa4 xa4Var = this.x;
        xa4Var.layout(0, 0, xa4Var.getMeasuredWidth(), xa4Var.getMeasuredHeight());
        view4.setAlpha(n2);
        view4.setVisibility((!this.M || n2 <= 0.0f) ? 4 : 0);
        boolean z3 = true;
        boolean z4 = this.c0 < this.b0;
        float M6 = ((hl.M(4.0f) + view4.getMeasuredHeight()) * S15) + V12;
        View view5 = this.s;
        l(view5, V1, M6, 1.0f);
        float f4 = z4 ? (1.0f - this.T) * n2 : 0.0f;
        view5.setAlpha(f4);
        view5.setVisibility(f4 > 0.0f ? 0 : 4);
        float f5 = 8.0f;
        int M7 = this.M ? hl.M(8.0f) + hl.M(36.0f) + view4.getMeasuredHeight() + (z4 ? Math.round((1.0f - this.T) * hl.M(24.0f)) : 0) : hl.M(40.0f);
        ka4 ka4Var = this.y;
        ka4Var.layout(0, M7, measuredWidth, ka4Var.getMeasuredHeight() + M7);
        boolean z5 = f2 > 0.0f && !this.H.isEmpty();
        ka4Var.setVisibility(z5 ? 0 : 4);
        if (z5) {
            k();
        }
        int i5 = 0;
        while (true) {
            ArrayList arrayList = this.F;
            if (i5 >= arrayList.size()) {
                break;
            }
            ((de0) arrayList.get(i5)).setAlpha(i5 < this.P ? j(i5) ? 1.0f : 0.0f : f2);
            ((TextView) this.G.get(i5)).setAlpha(i5 < this.P ? n(f2, 0.6f, 1.0f) : f2);
            i5++;
        }
        int i6 = 3;
        if (f2 <= 0.0f && this.P >= 3) {
            z3 = false;
        }
        if (z3 != this.O) {
            this.O = z3;
            a(z3);
        }
        de0[] de0VarArr = this.d;
        if (f2 > 0.0f) {
            int i7 = 0;
            while (i7 < this.P) {
                de0VarArr[i7].setRoundRadius(Math.round(hl.V1(f2, hl.M(f5), hl.M(10.0f))));
                i7++;
                f5 = 8.0f;
            }
        }
        int i8 = 2;
        if (z2) {
            M = hl.M(11.0f);
        } else {
            M = (measuredWidth - hl.M(11.0f)) - (this.P == 2 ? hl.M(100.0f) : hl.M(72.0f));
        }
        int M8 = hl.M(10.0f);
        int M9 = hl.M(72.0f);
        int D = tn8.D(2.0f, hl.M(72.0f), 2);
        int i9 = 0;
        while (true) {
            int i10 = this.P;
            f = f3;
            if (i9 >= i10) {
                break;
            }
            float f6 = M8;
            if (i10 >= i6) {
                y = i9 == 0 ? M : (M + M9) - D;
                if (i9 == i8) {
                    f6 = (M8 + M9) - D;
                }
            } else {
                y = jl9.y(52.0f, i9, M);
            }
            if (f2 > 0.0f && i9 < this.e0.length) {
                y = hl.S1(y, (h() + this.e0[i9]) - ka4Var.getScrollX(), f2);
                f6 = hl.S1(f6, M7, f2);
            }
            de0 de0Var2 = de0VarArr[i9];
            int round = Math.round(y);
            int round2 = Math.round(f6);
            de0Var2.layout(round, round2, de0Var2.getMeasuredWidth() + round, de0Var2.getMeasuredHeight() + round2);
            de0Var2.setAlpha(j(i9) ? 0.0f : f);
            i9++;
            f3 = f;
            i6 = 3;
            i8 = 2;
        }
        int i11 = 0;
        while (true) {
            TextView[] textViewArr = this.e;
            if (i11 >= textViewArr.length) {
                return;
            }
            TextView textView2 = textViewArr[i11];
            de0 de0Var3 = de0VarArr[i11];
            int right = de0Var3.getRight() - hl.M(4.0f);
            int bottom = de0Var3.getBottom() - hl.M(4.0f);
            textView2.layout(right - textView2.getMeasuredWidth(), bottom - hl.M(16.0f), right, bottom);
            textView2.setAlpha(f - n(f2, 0.0f, 0.4f));
            i11++;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i);
        float f = this.S;
        int M = size - (this.L ? (this.P == 2 ? hl.M(100.0f) : hl.M(72.0f)) + hl.M(40.0f) : hl.M(25.0f));
        TextView textView = this.h;
        int ceil = (int) Math.ceil(textView.getPaint().measureText(textView.getText().toString()));
        int i4 = TLObject.FLAG_30;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(hl.M(57.0f), TLObject.FLAG_31);
        gm gmVar = this.r;
        gmVar.measure(makeMeasureSpec, makeMeasureSpec2);
        this.a0 = Math.max(1, Math.min(3, gmVar.getLineCount()));
        gmVar.measure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(this.a0 * 19), TLObject.FLAG_30));
        int D = tn8.D(2.0f, hl.M(72.0f), 2);
        this.V = Math.max(hl.M((this.a0 * 19) + 42), this.L ? hl.M(94.0f) : 0);
        int M2 = size - hl.M(74.0f);
        int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(M2, TLObject.FLAG_30);
        xa4 xa4Var = this.x;
        xa4Var.measure(makeMeasureSpec3, 0);
        this.b0 = this.M ? xa4Var.getMeasuredHeight() : 0;
        Layout layout = xa4Var.getLayout();
        int lineBottom = (layout == null || layout.getLineCount() <= 10) ? this.b0 : layout.getLineBottom(9);
        this.c0 = lineBottom;
        boolean z = lineBottom < this.b0;
        int round = Math.round(hl.V1(this.T, lineBottom, r6));
        this.w.measure(View.MeasureSpec.makeMeasureSpec(M2, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(round, TLObject.FLAG_30));
        this.s.measure(0, View.MeasureSpec.makeMeasureSpec(hl.M(20.0f), TLObject.FLAG_30));
        int round2 = z ? Math.round((1.0f - this.T) * hl.M(24.0f)) : 0;
        ArrayList arrayList = this.H;
        int size2 = arrayList.size();
        if (this.e0.length != size2) {
            this.e0 = new int[size2];
            this.f0 = new int[size2];
        }
        if (size2 == 0) {
            this.d0 = 0;
            i3 = 0;
        } else if (size2 == 1) {
            float b = b((a77) arrayList.get(0));
            float f2 = M2;
            i3 = 0;
            float min = Math.min(f2 / b, Math.min(hl.M(420.0f), f2 * 1.25f));
            this.f0[0] = (int) Math.min(f2, b * min);
            this.d0 = (int) Math.max(min, hl.M(120.0f));
        } else {
            i3 = 0;
            float f3 = M2;
            this.d0 = (int) Math.min(hl.M(220.0f), 0.75f * f3);
            int i5 = 0;
            int i6 = 0;
            while (i5 < size2) {
                float b2 = b((a77) arrayList.get(i5));
                this.e0[i5] = i6;
                int[] iArr = this.f0;
                int i7 = i5;
                float f4 = this.d0;
                iArr[i7] = (int) Math.min(f3, Math.max(f4 * 0.5f, Math.min(f4 * 1.6f, f4 * b2)));
                i6 = jl9.v(4.0f, this.f0[i7], i6);
                i5 = i7 + 1;
                size2 = size2;
                round = round;
                i4 = TLObject.FLAG_30;
            }
        }
        int i8 = round;
        int i9 = i4;
        this.y.measure(View.MeasureSpec.makeMeasureSpec(size, i9), View.MeasureSpec.makeMeasureSpec(this.d0, i9));
        int M3 = hl.M(36.0f);
        boolean z2 = this.M;
        int i10 = M3 + (z2 ? i8 + round2 : i3);
        if (this.d0 > 0) {
            i10 = (z2 ? hl.M(8.0f) + hl.M(36.0f) + i8 + round2 : hl.M(40.0f)) + this.d0;
        }
        this.W = uv6.e(12.0f, i10, hl.M(60.0f));
        int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(hl.M(18.0f), TLObject.FLAG_30);
        TextView textView2 = this.n;
        int i11 = i3;
        textView2.measure(i11, makeMeasureSpec4);
        textView.measure(i11, View.MeasureSpec.makeMeasureSpec(hl.M(18.0f), TLObject.FLAG_30));
        this.f.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (int) (hl.V1(f, uv6.y(28.0f, M, ceil), ((M2 - ceil) - (textView2.getVisibility() == 8 ? 0 : hl.M(10.0f) + textView2.getMeasuredWidth())) - hl.M(8.0f)) / hl.S1(0.8666667f, 1.0f, this.S))), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hl.M(20.0f), TLObject.FLAG_30));
        this.c.measure(View.MeasureSpec.makeMeasureSpec(hl.M(36.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(36.0f), TLObject.FLAG_30));
        int i12 = 0;
        while (true) {
            de0[] de0VarArr = this.d;
            if (i12 >= de0VarArr.length) {
                break;
            }
            int i13 = this.P;
            int M4 = i13 >= 3 ? D : i13 == 2 ? hl.M(48.0f) : hl.M(72.0f);
            int M5 = (this.P < 3 || i12 <= 0) ? hl.M(72.0f) : D;
            if (i12 < this.P) {
                if (i12 < this.f0.length && f > 0.0f) {
                    M4 = Math.round(hl.V1(f, M4, r8[i12]));
                    M5 = Math.round(hl.V1(f, M5, this.d0));
                }
            }
            de0VarArr[i12].measure(View.MeasureSpec.makeMeasureSpec(M4, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(M5, TLObject.FLAG_30));
            i12++;
        }
        for (TextView textView3 : this.e) {
            textView3.measure(View.MeasureSpec.makeMeasureSpec(this.P == 2 ? hl.M(40.0f) : hl.M(64.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hl.M(16.0f), TLObject.FLAG_30));
        }
        setMeasuredDimension(size, Math.round(hl.V1(f, this.V, this.W)));
    }

    public final void q(TextView textView, int i, int i2) {
        textView.setTextSize(i);
        vsb.X(textView, i2, this.b);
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

    public final void r() {
        a77 a77Var;
        oa4 oa4Var = this.I;
        if (oa4Var == null || (a77Var = this.J) == null) {
            return;
        }
        ap7 ap7Var = (ap7) oa4Var;
        ep7 ep7Var = ap7Var.v3;
        cp7 cp7Var = (cp7) ep7Var.V.get(ep7.N0(ap7Var.n3, a77Var));
        if (cp7Var == null) {
            cp7Var = ep7Var.U;
        }
        float f = cp7Var.a;
        ap7 ap7Var2 = (ap7) this.I;
        cp7 cp7Var2 = (cp7) ap7Var2.v3.W.get(ep7.N0(ap7Var2.n3, this.J));
        float f2 = cp7Var2 != null ? cp7Var2.a : 0.0f;
        float max = Math.max(0.0f, Math.min(1.0f, f));
        float max2 = Math.max(0.0f, Math.min(1.0f, f2));
        if (this.S == max && this.T == max2) {
            return;
        }
        this.S = max;
        this.T = max2;
        boolean z = max >= 1.0f;
        if (this.N && z != this.m0) {
            this.m0 = z;
            int i = 0;
            while (true) {
                ArrayList arrayList = this.H;
                if (i >= arrayList.size()) {
                    break;
                }
                ArrayList arrayList2 = this.F;
                if (i >= arrayList2.size()) {
                    break;
                }
                if (a77.K4(((a77) arrayList.get(i)).k)) {
                    ImageReceiver imageReceiver = ((de0) arrayList2.get(i)).getImageReceiver();
                    imageReceiver.u0 = z;
                    if (z) {
                        imageReceiver.w0(false);
                    } else {
                        imageReceiver.x0();
                    }
                }
                i++;
            }
        }
        requestLayout();
        invalidate();
    }

    public final void s() {
        int i;
        ha4 ha4Var = this.l0;
        hl.r(ha4Var);
        if (isAttachedToWindow() && this.N) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                ArrayList arrayList = this.H;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ArrayList arrayList2 = this.F;
                if (i2 >= arrayList2.size()) {
                    break;
                }
                if (a77.K4(((a77) arrayList.get(i2)).k)) {
                    lm m = ((de0) arrayList2.get(i2)).getImageReceiver().m();
                    if (m != null && (i = m.d[4]) > 0) {
                        int max = Math.max(0, (i - m.o()) / 1000);
                        la4 la4Var = (la4) this.G.get(i2);
                        String h0 = hl.h0(max, false, false);
                        if (!la4Var.a) {
                            la4Var.a = true;
                            Drawable mutate = la4Var.getContext().getResources().getDrawable(R.drawable.video_muted).mutate();
                            mutate.setBounds(0, 0, hl.M(14.0f), hl.M(14.0f));
                            la4Var.setCompoundDrawablePadding(hl.M(2.0f));
                            la4Var.setCompoundDrawables(mutate, null, null, null);
                        }
                        if (!TextUtils.equals(la4Var.getText(), h0)) {
                            la4Var.b = la4Var.getWidth() > 0 && (la4Var.getPaint().measureText(h0) + ((float) la4Var.getCompoundPaddingLeft())) + ((float) la4Var.getCompoundPaddingRight()) <= ((float) la4Var.getWidth());
                            la4Var.setText(h0);
                            la4Var.b = false;
                        }
                    }
                    z = true;
                }
                i2++;
            }
            if (z) {
                hl.e3(ha4Var, 250L);
            }
        }
    }

    public void setHost(oa4 oa4Var) {
        this.I = oa4Var;
    }

    public void setMessage(a77 a77Var) {
        o(a77Var, null);
    }

    @Override // iw5
    public void setScrimHidden(boolean z) {
        if (this.o0 != z) {
            this.o0 = z;
            if (getParent() instanceof View) {
                ((View) getParent()).invalidate();
            }
        }
    }
}
