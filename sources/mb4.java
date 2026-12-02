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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class mb4 extends FrameLayout implements gx5 {
    public static final /* synthetic */ int s0 = 0;
    public final fb4 E;
    public final yc F;
    public final ArrayList G;
    public final ArrayList H;
    public final ArrayList I;
    public jb4 J;
    public z77 K;
    public ArrayList L;
    public boolean M;
    public boolean N;
    public boolean O;
    public boolean P;
    public int Q;
    public boolean R;
    public int S;
    public float T;
    public float U;
    public float V;
    public int W;
    public final int a;
    public int a0;
    public final atb b;
    public int b0;
    public final ne0 c;
    public int c0;
    public final ne0[] d;
    public int d0;
    public final TextView[] e;
    public int e0;
    public final TextView f;
    public int f0;
    public int g0;
    public final TextView h;
    public int[] h0;
    public int[] i0;
    public String[] j0;
    public float k0;
    public final Paint l0;
    public final TextPaint m0;
    public final TextView n;
    public Drawable n0;
    public final cb4 o0;
    public boolean p0;
    public boolean q0;
    public final fm r;
    public boolean r0;
    public final TextView s;
    public final Drawable w;
    public final b6 x;
    public final sb4 y;

    /* JADX WARN: Multi-variable type inference failed */
    public mb4(int i, atb atbVar, Context context) {
        super(context);
        this.d = new ne0[3];
        this.e = new TextView[2];
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.I = new ArrayList();
        this.V = 1.0f;
        int i2 = 0;
        Object[] objArr = 0;
        this.h0 = new int[0];
        this.i0 = new int[0];
        this.j0 = new String[0];
        final byte b = 1;
        this.l0 = new Paint(1);
        this.m0 = new TextPaint(1);
        this.o0 = new cb4(this, (byte) 0);
        this.a = i;
        this.b = atbVar;
        setWillNotDraw(false);
        ne0 ne0Var = new ne0(context);
        this.c = ne0Var;
        ne0Var.setRoundRadius(gl.M(8.0f));
        addView(ne0Var);
        int i3 = etb.G6;
        TextView textView = new TextView(context);
        t(textView, 15, i3);
        this.f = textView;
        or7.i(textView);
        textView.setTypeface(gl.o());
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        addView(textView);
        int i4 = etb.q9;
        TextView textView2 = new TextView(context);
        byte b2 = 13;
        t(textView2, 13, i4);
        this.h = textView2;
        textView2.setSingleLine(true);
        addView(textView2);
        TextView textView3 = new TextView(context);
        t(textView3, 13, i4);
        this.n = textView3;
        textView3.setSingleLine(true);
        textView3.setCompoundDrawablePadding(gl.M(3.0f));
        Drawable mutate = context.getDrawable(R.drawable.msg_views).mutate();
        this.w = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(etb.v0(i4, atbVar), PorterDuff.Mode.SRC_IN));
        mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
        textView3.setCompoundDrawables(mutate, null, null, null);
        addView(textView3);
        fm fmVar = new fm(context);
        fmVar.setCacheType(26);
        t(fmVar, 15, etb.g9);
        this.r = fmVar;
        or7.i(fmVar);
        fmVar.setMaxLines(3);
        fmVar.setEllipsize(truncateAt);
        fmVar.setGravity((ue6.a0 ? 5 : 3) | 48);
        addView(fmVar);
        b6 b6Var = new b6(context, b2);
        this.x = b6Var;
        final sb4 sb4Var = new sb4(context, atbVar);
        this.y = sb4Var;
        sb4Var.setMonoCopier(new db4(this));
        final Object[] objArr2 = objArr == true ? 1 : 0;
        sb4Var.setOnLinkPressListener(new s96(this) { // from class: eb4
            public final /* synthetic */ mb4 b;

            {
                this.b = this;
            }

            @Override // s96
            public final void a(ClickableSpan clickableSpan) {
                z77 z77Var;
                String url;
                byte b3 = objArr2;
                mb4 mb4Var = this.b;
                switch (b3) {
                    case 0:
                        jb4 jb4Var = mb4Var.J;
                        if (jb4Var != null && (z77Var = mb4Var.K) != null) {
                            if (!((dq7) jb4Var).T1(z77Var, clickableSpan)) {
                                ((dq7) mb4Var.J).q3.f(sb4Var, mb4Var.K, mb4Var.L, clickableSpan, false);
                                break;
                            }
                        } else {
                            clickableSpan.onClick(mb4Var.y);
                            break;
                        }
                        break;
                    default:
                        if (mb4Var.J != null && mb4Var.K != null) {
                            sb4 sb4Var2 = sb4Var;
                            sb4Var2.performHapticFeedback(0);
                            jb4 jb4Var2 = mb4Var.J;
                            z77 z77Var2 = mb4Var.K;
                            ArrayList arrayList = mb4Var.L;
                            dq7 dq7Var = (dq7) jb4Var2;
                            hq7 hq7Var = dq7Var.v3;
                            fq7 fq7Var = (fq7) hq7Var.W.get(hq7.Z0(dq7Var.n3, z77Var2));
                            if (!(fq7Var != null ? fq7Var.b() : hq7Var.V.b())) {
                                qq7 qq7Var = dq7Var.q3;
                                hq7 hq7Var2 = qq7Var.a;
                                if (clickableSpan != null && hq7Var2.getParentActivity() != null) {
                                    if (!(clickableSpan instanceof odc)) {
                                        if (!(clickableSpan instanceof mq4)) {
                                            if (!(clickableSpan instanceof ldc)) {
                                                if ((clickableSpan instanceof URLSpan) && (url = ((URLSpan) clickableSpan).getURL()) != null) {
                                                    if (!url.startsWith("tel:")) {
                                                        qq7Var.k(sb4Var2, z77Var2, arrayList, clickableSpan, url);
                                                        break;
                                                    } else {
                                                        qq7Var.l(sb4Var2, clickableSpan, url.substring(4));
                                                        break;
                                                    }
                                                }
                                            } else {
                                                String url2 = ((ldc) clickableSpan).getURL();
                                                if (url2 != null) {
                                                    if (!url2.startsWith("tel:")) {
                                                        if (!url2.startsWith("tonaddress:")) {
                                                            if (!url2.startsWith("card:")) {
                                                                if (!url2.startsWith("/") && !url2.startsWith(MediaStreamTrack.VIDEO_TRACK_KIND) && !url2.startsWith(MediaStreamTrack.AUDIO_TRACK_KIND)) {
                                                                    if (!url2.startsWith("@")) {
                                                                        qq7Var.k(sb4Var2, z77Var2, arrayList, clickableSpan, url2);
                                                                        break;
                                                                    } else {
                                                                        String substring = url2.substring(1);
                                                                        pt1 d = qq7Var.d(sb4Var2, clickableSpan);
                                                                        TLObject c2 = qq7Var.a().c2(substring);
                                                                        dn1 dn1Var = new dn1(qq7Var, d, sb4Var2, substring, clickableSpan, (byte) 7);
                                                                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(hq7Var2.getCurrentAccount());
                                                                        TL_account.checkUsername checkusername = new TL_account.checkUsername();
                                                                        checkusername.username = substring;
                                                                        d.b = new du2(connectionsManager, connectionsManager.sendRequest(checkusername, new xn0((Object) qq7Var, (Object) c2, (Object) dn1Var, (Object) substring, (Object) connectionsManager, (Object) d, (byte) 3)), (byte) 2);
                                                                        d.d();
                                                                        break;
                                                                    }
                                                                }
                                                            } else {
                                                                qq7Var.i(sb4Var2, clickableSpan, url2.substring(5));
                                                                break;
                                                            }
                                                        } else {
                                                            qq7Var.m(sb4Var2, clickableSpan, url2.substring(11));
                                                            break;
                                                        }
                                                    } else {
                                                        qq7Var.l(sb4Var2, clickableSpan, url2.substring(4));
                                                        break;
                                                    }
                                                }
                                            }
                                        } else {
                                            mq4 mq4Var = (mq4) clickableSpan;
                                            qq7Var.j(sb4Var2, z77Var2, arrayList, mq4Var, mq4Var.b);
                                            break;
                                        }
                                    } else if (!qq7Var.c(z77Var2, clickableSpan)) {
                                        qq7Var.f(sb4Var2, z77Var2, arrayList, clickableSpan, true);
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                }
            }
        });
        sb4Var.setOnLinkLongPressListener(new s96(this) { // from class: eb4
            public final /* synthetic */ mb4 b;

            {
                this.b = this;
            }

            @Override // s96
            public final void a(ClickableSpan clickableSpan) {
                z77 z77Var;
                String url;
                byte b3 = b;
                mb4 mb4Var = this.b;
                switch (b3) {
                    case 0:
                        jb4 jb4Var = mb4Var.J;
                        if (jb4Var != null && (z77Var = mb4Var.K) != null) {
                            if (!((dq7) jb4Var).T1(z77Var, clickableSpan)) {
                                ((dq7) mb4Var.J).q3.f(sb4Var, mb4Var.K, mb4Var.L, clickableSpan, false);
                                break;
                            }
                        } else {
                            clickableSpan.onClick(mb4Var.y);
                            break;
                        }
                        break;
                    default:
                        if (mb4Var.J != null && mb4Var.K != null) {
                            sb4 sb4Var2 = sb4Var;
                            sb4Var2.performHapticFeedback(0);
                            jb4 jb4Var2 = mb4Var.J;
                            z77 z77Var2 = mb4Var.K;
                            ArrayList arrayList = mb4Var.L;
                            dq7 dq7Var = (dq7) jb4Var2;
                            hq7 hq7Var = dq7Var.v3;
                            fq7 fq7Var = (fq7) hq7Var.W.get(hq7.Z0(dq7Var.n3, z77Var2));
                            if (!(fq7Var != null ? fq7Var.b() : hq7Var.V.b())) {
                                qq7 qq7Var = dq7Var.q3;
                                hq7 hq7Var2 = qq7Var.a;
                                if (clickableSpan != null && hq7Var2.getParentActivity() != null) {
                                    if (!(clickableSpan instanceof odc)) {
                                        if (!(clickableSpan instanceof mq4)) {
                                            if (!(clickableSpan instanceof ldc)) {
                                                if ((clickableSpan instanceof URLSpan) && (url = ((URLSpan) clickableSpan).getURL()) != null) {
                                                    if (!url.startsWith("tel:")) {
                                                        qq7Var.k(sb4Var2, z77Var2, arrayList, clickableSpan, url);
                                                        break;
                                                    } else {
                                                        qq7Var.l(sb4Var2, clickableSpan, url.substring(4));
                                                        break;
                                                    }
                                                }
                                            } else {
                                                String url2 = ((ldc) clickableSpan).getURL();
                                                if (url2 != null) {
                                                    if (!url2.startsWith("tel:")) {
                                                        if (!url2.startsWith("tonaddress:")) {
                                                            if (!url2.startsWith("card:")) {
                                                                if (!url2.startsWith("/") && !url2.startsWith(MediaStreamTrack.VIDEO_TRACK_KIND) && !url2.startsWith(MediaStreamTrack.AUDIO_TRACK_KIND)) {
                                                                    if (!url2.startsWith("@")) {
                                                                        qq7Var.k(sb4Var2, z77Var2, arrayList, clickableSpan, url2);
                                                                        break;
                                                                    } else {
                                                                        String substring = url2.substring(1);
                                                                        pt1 d = qq7Var.d(sb4Var2, clickableSpan);
                                                                        TLObject c2 = qq7Var.a().c2(substring);
                                                                        dn1 dn1Var = new dn1(qq7Var, d, sb4Var2, substring, clickableSpan, (byte) 7);
                                                                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(hq7Var2.getCurrentAccount());
                                                                        TL_account.checkUsername checkusername = new TL_account.checkUsername();
                                                                        checkusername.username = substring;
                                                                        d.b = new du2(connectionsManager, connectionsManager.sendRequest(checkusername, new xn0((Object) qq7Var, (Object) c2, (Object) dn1Var, (Object) substring, (Object) connectionsManager, (Object) d, (byte) 3)), (byte) 2);
                                                                        d.d();
                                                                        break;
                                                                    }
                                                                }
                                                            } else {
                                                                qq7Var.i(sb4Var2, clickableSpan, url2.substring(5));
                                                                break;
                                                            }
                                                        } else {
                                                            qq7Var.m(sb4Var2, clickableSpan, url2.substring(11));
                                                            break;
                                                        }
                                                    } else {
                                                        qq7Var.l(sb4Var2, clickableSpan, url2.substring(4));
                                                        break;
                                                    }
                                                }
                                            }
                                        } else {
                                            mq4 mq4Var = (mq4) clickableSpan;
                                            qq7Var.j(sb4Var2, z77Var2, arrayList, mq4Var, mq4Var.b);
                                            break;
                                        }
                                    } else if (!qq7Var.c(z77Var2, clickableSpan)) {
                                        qq7Var.f(sb4Var2, z77Var2, arrayList, clickableSpan, true);
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                }
            }
        });
        sb4Var.setTextSize(1, wja.S0);
        cub.X(sb4Var, i3, atbVar);
        sb4Var.setLinkTextColor(etb.v0(etb.J6, atbVar));
        sb4Var.setIncludeFontPadding(false);
        sb4Var.setGravity((ue6.a0 ? 5 : 3) | 48);
        or7.i(sb4Var);
        b6Var.addView(sb4Var);
        addView(b6Var);
        int i5 = etb.n6;
        TextView textView4 = new TextView(context);
        t(textView4, 15, i5);
        this.s = textView4;
        textView4.setText(ue6.M0(2131745054, null));
        textView4.setSingleLine(true);
        addView(textView4);
        yc ycVar = new yc((byte) 20, context, (Object) this);
        this.F = ycVar;
        fb4 fb4Var = new fb4(context, (byte) 0);
        this.E = fb4Var;
        fb4Var.setHorizontalScrollBarEnabled(false);
        fb4Var.setLayoutDirection(0);
        fb4Var.addView(ycVar, new FrameLayout.LayoutParams(-2, -1));
        fb4Var.setVisibility(4);
        fb4Var.setOnScrollChangeListener(new cv(this, b));
        addView(fb4Var);
        int i6 = 0;
        while (true) {
            ne0[] ne0VarArr = this.d;
            if (i6 >= ne0VarArr.length) {
                break;
            }
            ne0 ne0Var2 = new ne0(context);
            ne0VarArr[i6] = ne0Var2;
            ne0Var2.setRoundRadius(gl.M(8.0f));
            ne0Var2.getImageReceiver().l1 = (byte) 1;
            addView(ne0Var2);
            i6++;
        }
        while (true) {
            TextView[] textViewArr = this.e;
            if (i2 >= textViewArr.length) {
                this.m0.setTextSize(gl.M(12.0f));
                this.m0.setTypeface(gl.o());
                this.m0.setColor(-1);
                a();
                return;
            }
            gb4 h = h(context);
            textViewArr[i2] = h;
            addView(h);
            i2++;
        }
    }

    public static float c(z77 z77Var) {
        int i;
        int i2;
        TLRPC.Document F0 = z77Var.F0();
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
            TLRPC.Photo o = o(z77Var);
            ArrayList<TLRPC.PhotoSize> arrayList2 = o != null ? o.sizes : F0 != null ? F0.thumbs : null;
            TLRPC.PhotoSize x = arrayList2 != null ? ud4.x(arrayList2, gl.Z0(false), false, null, false) : null;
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

    public static int i() {
        return gl.M(wja.S0 + 44);
    }

    public static int j() {
        return ue6.a0 ? gl.M(14.0f) : i();
    }

    public static boolean k(z77 z77Var) {
        if (z77Var.I1 != null) {
            return true;
        }
        if (o(z77Var) != null) {
            return !r0.sizes.isEmpty();
        }
        TLRPC.Document F0 = z77Var.F0();
        return (F0 == null || F0.thumbs.isEmpty()) ? false : true;
    }

    public static TLRPC.Photo o(z77 z77Var) {
        TLRPC.WebPage webPage;
        TLRPC.Message message = z77Var.k;
        if (message != null && message.rich_message != null) {
            return z77.C1(message);
        }
        TLRPC.MessageMedia n1 = z77.n1(message);
        TLRPC.Photo photo = n1 != null ? n1.photo : null;
        return (photo != null || n1 == null || (webPage = n1.webpage) == null) ? photo : webPage.photo;
    }

    public static int p() {
        return Math.max(11, wja.S0 - 1);
    }

    public static float q(float f, float f2, float f3) {
        return Math.max(0.0f, Math.min(1.0f, (f - f2) / (f3 - f2)));
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean s(ne0 ne0Var, z77 z77Var, int i, boolean z, String str, boolean z2) {
        BitmapDrawable bitmapDrawable;
        iq5 iq5Var;
        iq5 iq5Var2;
        boolean z3;
        String str2;
        String p;
        String str3;
        BitmapDrawable bitmapDrawable2 = z77Var.I1;
        TLRPC.Photo o = o(z77Var);
        TLRPC.Document F0 = z77Var.F0();
        iq5 iq5Var3 = null;
        if (o != null) {
            TLRPC.PhotoSize x = ud4.x(o.sizes, i, z, null, true);
            iq5 i2 = x != null ? iq5.i(x, o) : null;
            if (bitmapDrawable2 == null) {
                bitmapDrawable2 = hq5.i(o.sizes);
            }
            TLRPC.PhotoSize x2 = (z2 || i > gl.M(72.0f)) ? ud4.x(o.sizes, gl.M(72.0f), true, null, true) : ud4.x(o.sizes, 40, false, null, false);
            if (x2 != null && x2 != x) {
                iq5Var3 = iq5.i(x2, o);
            }
            z3 = i > gl.M(72.0f) && x2 != null && x2.w >= 90;
            bitmapDrawable = bitmapDrawable2;
            iq5Var = i2;
        } else {
            if (F0 == null) {
                bitmapDrawable = bitmapDrawable2;
                iq5Var = null;
                iq5Var2 = null;
                z3 = false;
                if (iq5Var != null && bitmapDrawable == null && iq5Var2 == null) {
                    return false;
                }
                if (!z2) {
                    p = "72_72";
                    str2 = str;
                } else {
                    if (z3) {
                        str2 = str;
                        str3 = str2;
                        ne0Var.a.Z(iq5Var, str2, iq5Var2, str3, bitmapDrawable, 0L, null, z77Var, 1);
                        ne0Var.f();
                        return true;
                    }
                    str2 = str;
                    p = nf4.p(str2, "_b");
                }
                str3 = p;
                ne0Var.a.Z(iq5Var, str2, iq5Var2, str3, bitmapDrawable, 0L, null, z77Var, 1);
                ne0Var.f();
                return true;
            }
            TLRPC.PhotoSize x3 = ud4.x(F0.thumbs, i, z, null, true);
            iq5 c = x3 != null ? iq5.c(x3, F0) : null;
            if (bitmapDrawable2 == null) {
                bitmapDrawable2 = hq5.i(F0.thumbs);
            }
            TLRPC.PhotoSize x4 = (z2 || i > gl.M(72.0f)) ? ud4.x(F0.thumbs, gl.M(72.0f), true, null, true) : ud4.x(F0.thumbs, 40, false, null, false);
            if (x4 != null && x4 != x3) {
                iq5Var3 = iq5.c(x4, F0);
            }
            z3 = i > gl.M(72.0f) && x4 != null && x4.w >= 90;
            bitmapDrawable = bitmapDrawable2;
            iq5Var = c;
        }
        iq5Var2 = iq5Var3;
        if (iq5Var != null) {
        }
        if (!z2) {
        }
        str3 = p;
        ne0Var.a.Z(iq5Var, str2, iq5Var2, str3, bitmapDrawable, 0L, null, z77Var, 1);
        ne0Var.f();
        return true;
    }

    public static String w(z77 z77Var) {
        TLRPC.Document F0 = z77Var.F0();
        if (z77.K4(z77Var.k) && F0 != null) {
            ArrayList<TLRPC.DocumentAttribute> arrayList = F0.attributes;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i);
                i++;
                TLRPC.DocumentAttribute documentAttribute2 = documentAttribute;
                if (documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo) {
                    return gl.h0((int) documentAttribute2.duration, false, false);
                }
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [android.text.Spannable] */
    public static CharSequence x(int i, TextPaint textPaint, CharSequence charSequence) {
        CharSequence charSequence2 = charSequence;
        charSequence2 = charSequence;
        if (charSequence != null && i > 0) {
            SpannableStringBuilder spannableStringBuilder = charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableStringBuilder(charSequence);
            spannableStringBuilder.setSpan(new kb4(textPaint.getFontMetricsInt(), i), 0, spannableStringBuilder.length(), 18);
            charSequence2 = spannableStringBuilder;
        }
        return charSequence2;
    }

    public final void a() {
        int i = this.g0;
        int i2 = wja.S0;
        if (i == i2) {
            return;
        }
        this.g0 = i2;
        float f = (((i2 * 2.0f) + 13.0f) / 3.0f) * 0.8666667f;
        this.f.setTextSize(1, m00.z(i2, 2.0f, 13.0f, 3.0f));
        this.h.setTextSize(1, f);
        TextView textView = this.n;
        textView.setTextSize(1, f);
        float f2 = f / 13.0f;
        Drawable drawable = this.w;
        drawable.setBounds(0, 0, Math.round(drawable.getIntrinsicWidth() * f2), Math.round(drawable.getIntrinsicHeight() * f2));
        textView.setCompoundDrawables(drawable, null, null, null);
        this.r.setTextSize(1, p());
        this.y.setTextSize(1, wja.S0);
        this.s.setTextSize(1, p());
    }

    public final void b(boolean z) {
        int M = gl.M(8.0f);
        ne0[] ne0VarArr = this.d;
        if (!z) {
            ne0VarArr[0].getImageReceiver().r0(M, 0, 0, M);
            ne0VarArr[1].getImageReceiver().r0(0, M, 0, 0);
            ne0VarArr[2].getImageReceiver().r0(0, 0, M, 0);
        } else {
            for (ne0 ne0Var : ne0VarArr) {
                ne0Var.setRoundRadius(M);
            }
        }
    }

    public final boolean d(z77 z77Var) {
        if (!z77.K4(z77Var.k) || z77Var.g4()) {
            return false;
        }
        boolean z = wja.a;
        if (!mb6.e(1024) || z77Var.x3() || z77Var.t2()) {
            return false;
        }
        if (z77Var.z0 || z77Var.y0) {
            return true;
        }
        return z77Var.B() && sr3.q(this.a).d(z77Var);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        float M;
        float f4 = this.k0;
        if (f4 == 0.0f) {
            super.dispatchDraw(canvas);
            g(canvas);
            return;
        }
        boolean z = ue6.a0;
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
        int i = etb.Fi;
        atb atbVar = this.b;
        int v0 = etb.v0(i, atbVar);
        Paint paint = this.l0;
        paint.setColor(v0);
        float f6 = height;
        canvas.drawRect(f2, 0.0f, f, f6, paint);
        if (this.n0 == null) {
            Drawable mutate = getContext().getDrawable(R.drawable.news_compact).mutate();
            this.n0 = mutate;
            mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        String M0 = ue6.M0(2131747986, null);
        float min = Math.min(1.0f, f4 / gl.M(88.0f));
        if (z) {
            f3 = 2.0f;
            M = width - (gl.M(88.0f) / 2.0f);
        } else {
            f3 = 2.0f;
            M = gl.M(88.0f) / 2.0f;
        }
        float f7 = f6 / f3;
        canvas.save();
        canvas.clipRect(f2, 0.0f, f, f6);
        float S1 = gl.S1(0.6f, 1.0f, min) * (min >= 1.0f ? 1.1f : 1.0f);
        int M2 = gl.M(24.0f);
        canvas.save();
        canvas.scale(S1, S1, M, f7 - gl.M(8.0f));
        float f8 = M2 / f3;
        this.n0.setBounds((int) (M - f8), (int) ((f7 - gl.M(8.0f)) - f8), (int) (M + f8), (int) ((f7 - gl.M(8.0f)) + f8));
        int i2 = (int) (min * 255.0f);
        this.n0.setAlpha(i2);
        this.n0.draw(canvas);
        canvas.restore();
        TextPaint textPaint = this.m0;
        textPaint.setAlpha(i2);
        canvas.drawText(M0, M - (textPaint.measureText(M0) / f3), f7 + gl.M(18.0f), textPaint);
        canvas.restore();
        canvas.save();
        if (z) {
            f4 = -f4;
        }
        canvas.translate(f4, 0.0f);
        paint.setColor(etb.v0(etb.d6, atbVar));
        canvas.drawRect(0.0f, 0.0f, width, f6, paint);
        super.dispatchDraw(canvas);
        g(canvas);
        canvas.restore();
    }

    @Override // gx5
    public final void e(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override // gx5
    public final void f(Canvas canvas, float f) {
        this.q0 = true;
        draw(canvas);
        this.q0 = false;
    }

    public final void g(Canvas canvas) {
        if (!this.R || this.q0) {
            return;
        }
        float V1 = gl.V1(this.T, gl.M(14.0f), i());
        if (ue6.a0) {
            canvas.drawLine(0.0f, getHeight() - 1, getWidth() - V1, getHeight() - 1, etb.j0);
        } else {
            canvas.drawLine(V1, getHeight() - 1, getWidth(), getHeight() - 1, etb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateDefaultLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    public ArrayList<z77> getMedia() {
        return this.I;
    }

    public z77 getMessage() {
        return this.K;
    }

    public int getMorphHeight() {
        return Math.round(gl.V1(this.T, this.W, this.a0));
    }

    public float getProgress() {
        return this.T;
    }

    public final gb4 h(Context context) {
        gb4 gb4Var = new gb4(context);
        t(gb4Var, 12, etb.G6);
        gb4Var.setTextColor(-1);
        gb4Var.setGravity(17);
        gb4Var.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
        gb4Var.setBackground(etb.b0(gl.M(4.0f), TLObject.FLAG_31));
        return gb4Var;
    }

    public final boolean l(int i) {
        if (this.T < 1.0f) {
            return false;
        }
        ArrayList arrayList = this.G;
        return i < arrayList.size() && ((ne0) arrayList.get(i)).getImageReceiver().C();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    public final void m() {
        if (this.O) {
            return;
        }
        ArrayList arrayList = this.I;
        if (arrayList.isEmpty()) {
            return;
        }
        ?? r2 = 1;
        this.O = true;
        if (this.j0.length != arrayList.size()) {
            this.j0 = new String[arrayList.size()];
        }
        boolean z = false;
        int i = 0;
        while (i < arrayList.size()) {
            String[] strArr = this.j0;
            Point point = gl.q;
            int min = (int) (Math.min(point.x, point.y) / gl.p);
            strArr[i] = min + "_" + ((int) (min * 1.34f));
            z77 z77Var = (z77) arrayList.get(i);
            boolean d = d(z77Var);
            ArrayList arrayList2 = this.G;
            if (d) {
                ne0 ne0Var = (ne0) arrayList2.get(i);
                String str = this.j0[i];
                boolean z2 = this.T >= 1.0f ? r2 : z;
                TLRPC.Document F0 = z77Var.F0();
                iq5 iq5Var = null;
                TLRPC.PhotoSize x = ud4.x(F0.thumbs, gl.Z0(z), z, null, r2);
                TLRPC.PhotoSize x2 = ud4.x(F0.thumbs, 40, z, null, z);
                ImageReceiver imageReceiver = ne0Var.getImageReceiver();
                imageReceiver.x0 = r2;
                imageReceiver.u0 = z2;
                imageReceiver.M(r2);
                iq5 b = iq5.b(F0);
                iq5 c = iq5.c(x, F0);
                if (x2 != null && x2 != x) {
                    iq5Var = iq5.c(x2, F0);
                }
                imageReceiver.Y(b, "g", c, str, iq5Var, nf4.p(str, "_b"), z77Var.I1, F0.size, null, z77Var, 0);
                if (z2) {
                    imageReceiver.w0(false);
                }
            } else {
                s((ne0) arrayList2.get(i), z77Var, gl.Z0(z), false, this.j0[i], false);
            }
            i++;
            r2 = 1;
            z = false;
        }
        for (int i2 = 0; i2 < this.Q && i2 < arrayList.size(); i2++) {
            s(this.d[i2], (z77) arrayList.get(i2), gl.Z0(false), false, this.j0[i2], true);
        }
        this.p0 = this.T >= 1.0f;
        v();
    }

    public final void n(View view, float f, float f2, float f3) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        view.setPivotX(ue6.a0 ? measuredWidth : 0.0f);
        view.setPivotY(0.0f);
        view.setScaleX(f3);
        view.setScaleY(f3);
        if (ue6.a0) {
            f = (getMeasuredWidth() - f) - measuredWidth;
        }
        int floor = (int) Math.floor(f);
        int floor2 = (int) Math.floor(f2);
        view.layout(floor, floor2, measuredWidth + floor, measuredHeight + floor2);
        view.setTranslationX(f - floor);
        view.setTranslationY(f2 - floor2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.O) {
            v();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        gl.r(this.o0);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int M2;
        float y;
        int measuredWidth = getMeasuredWidth();
        float f = this.T;
        boolean z2 = ue6.a0;
        int round = Math.round(((((wja.S0 * 2.0f) + 13.0f) / 3.0f) * 16.0f) / 15.0f);
        int i5 = wja.S0 + 20;
        float f2 = round;
        int M3 = gl.M(f2);
        View view = this.h;
        int measuredHeight = view.getMeasuredHeight();
        TextView textView = this.f;
        float max = (Math.max(M3, Math.max(measuredHeight, Math.round(textView.getMeasuredHeight() * 0.8666667f))) / 2.0f) + gl.M(10.0f);
        float M4 = gl.M(12.0f);
        int M5 = gl.M(20.0f);
        int measuredHeight2 = textView.getMeasuredHeight();
        int measuredHeight3 = view.getMeasuredHeight();
        View view2 = this.n;
        float S1 = gl.S1(max, (Math.max(M5, Math.max(measuredHeight2, Math.max(measuredHeight3, view2.getMeasuredHeight()))) / 2.0f) + M4, f);
        float f3 = i5;
        int i6 = 2;
        int M6 = gl.M(f3) / 2;
        ne0 ne0Var = this.c;
        ne0Var.setRoundRadius(M6);
        n(ne0Var, gl.M(14.0f), gl.S1(max - (gl.M(f2) / 2.0f), gl.M(12.0f), f), gl.S1(f2, f3, f) / f3);
        float f4 = 1.0f;
        float S12 = gl.S1(0.8666667f, 1.0f, this.T);
        int M7 = gl.M(round + 20);
        int i7 = i();
        textView.setTextColor(yn2.f(f, etb.v0(etb.G6, this.b), this.S));
        n(textView, gl.V1(f, M7, i7), S1 - ((textView.getMeasuredHeight() * S12) / 2.0f), S12);
        float S13 = gl.S1(M7 + (textView.getMeasuredWidth() * S12) + gl.M(6.0f), (measuredWidth - gl.M(14.0f)) - view.getMeasuredWidth(), f);
        float measuredHeight4 = S1 - (view.getMeasuredHeight() / 2.0f);
        n(view, S13, measuredHeight4, 1.0f);
        float S14 = gl.S1(0.7f, 1.0f, f);
        n(view2, (S13 - gl.M(10.0f)) - view2.getMeasuredWidth(), ((view.getMeasuredHeight() - view2.getMeasuredHeight()) / 2.0f) + measuredHeight4, 1.0f);
        view2.setPivotX(ue6.a0 ? 0.0f : view2.getMeasuredWidth());
        view2.setPivotY(view2.getMeasuredHeight() / 2.0f);
        view2.setScaleX(S14);
        view2.setScaleY(S14);
        view2.setAlpha(f);
        float V1 = gl.V1(f, gl.M(14.0f), i7);
        float V12 = gl.V1(f, this.b0, this.c0);
        float q = q(f, 0.0f, 0.6f);
        float q2 = q(f, 0.3f, 1.0f);
        float S15 = gl.S1(1.0f, wja.S0 / p(), f);
        View view3 = this.r;
        n(view3, V1, V12, S15);
        view3.setVisibility(q < 1.0f ? 0 : 4);
        view3.setAlpha((1.0f - q) * this.V);
        float S16 = gl.S1(p() / wja.S0, 1.0f, f);
        View view4 = this.x;
        n(view4, V1, V12, S16);
        sb4 sb4Var = this.y;
        sb4Var.layout(0, 0, sb4Var.getMeasuredWidth(), sb4Var.getMeasuredHeight());
        view4.setAlpha(q2);
        view4.setVisibility((!this.N || q2 <= 0.0f) ? 4 : 0);
        boolean z3 = true;
        boolean z4 = this.e0 < this.d0;
        float M8 = ((gl.M(4.0f) + view4.getMeasuredHeight()) * S16) + V12;
        View view5 = this.s;
        n(view5, V1, M8, 1.0f);
        float f5 = z4 ? (1.0f - this.U) * q2 : 0.0f;
        view5.setAlpha(f5);
        view5.setVisibility(f5 > 0.0f ? 0 : 4);
        int measuredHeight5 = view4.getMeasuredHeight() + (z4 ? Math.round((1.0f - this.U) * (gl.M(4.0f) + Math.max(gl.M(20.0f), view5.getMeasuredHeight()))) : 0);
        boolean z5 = this.N;
        int i8 = this.c0;
        if (z5) {
            i8 += measuredHeight5;
            M = gl.M(8.0f);
        } else {
            M = gl.M(4.0f);
        }
        int i9 = M + i8;
        fb4 fb4Var = this.E;
        fb4Var.layout(0, i9, measuredWidth, fb4Var.getMeasuredHeight() + i9);
        boolean z6 = f > 0.0f && !this.I.isEmpty();
        fb4Var.setVisibility(z6 ? 0 : 4);
        if (z6) {
            m();
        }
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.G;
            if (i10 >= arrayList.size()) {
                break;
            }
            ((ne0) arrayList.get(i10)).setAlpha(i10 < this.Q ? l(i10) ? 1.0f : 0.0f : f);
            ((TextView) this.H.get(i10)).setAlpha(i10 < this.Q ? q(f, 0.6f, 1.0f) : f);
            i10++;
        }
        int i11 = 3;
        if (f <= 0.0f && this.Q >= 3) {
            z3 = false;
        }
        if (z3 != this.P) {
            this.P = z3;
            b(z3);
        }
        ne0[] ne0VarArr = this.d;
        if (f > 0.0f) {
            int i12 = 0;
            while (i12 < this.Q) {
                ne0VarArr[i12].setRoundRadius(Math.round(gl.V1(f, gl.M(8.0f), gl.M(10.0f))));
                i12++;
                f4 = f4;
            }
        }
        float f6 = f4;
        if (z2) {
            M2 = gl.M(11.0f);
        } else {
            M2 = (measuredWidth - gl.M(11.0f)) - (this.Q == 2 ? gl.M(100.0f) : gl.M(72.0f));
        }
        int M9 = gl.M(10.0f);
        int M10 = gl.M(72.0f);
        int D = zo8.D(2.0f, gl.M(72.0f), 2);
        int i13 = 0;
        while (true) {
            int i14 = this.Q;
            if (i13 >= i14) {
                break;
            }
            float f7 = M9;
            if (i14 >= i11) {
                y = i13 == 0 ? M2 : (M2 + M10) - D;
                if (i13 == i6) {
                    f7 = (M9 + M10) - D;
                }
            } else {
                y = nm9.y(52.0f, i13, M2);
            }
            if (f > 0.0f && i13 < this.h0.length) {
                y = gl.S1(y, (j() + this.h0[i13]) - fb4Var.getScrollX(), f);
                f7 = gl.S1(f7, i9, f);
            }
            ne0 ne0Var2 = ne0VarArr[i13];
            int round2 = Math.round(y);
            int round3 = Math.round(f7);
            ne0Var2.layout(round2, round3, ne0Var2.getMeasuredWidth() + round2, ne0Var2.getMeasuredHeight() + round3);
            ne0Var2.setAlpha(l(i13) ? 0.0f : f6);
            i13++;
            i11 = 3;
            i6 = 2;
        }
        int i15 = 0;
        while (true) {
            TextView[] textViewArr = this.e;
            if (i15 >= textViewArr.length) {
                return;
            }
            TextView textView2 = textViewArr[i15];
            ne0 ne0Var3 = ne0VarArr[i15];
            int right = ne0Var3.getRight() - gl.M(4.0f);
            int bottom = ne0Var3.getBottom() - gl.M(4.0f);
            textView2.layout(right - textView2.getMeasuredWidth(), bottom - gl.M(16.0f), right, bottom);
            textView2.setAlpha(f6 - q(f, 0.0f, 0.4f));
            i15++;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        int size = View.MeasureSpec.getSize(i);
        float f = this.T;
        int M2 = size - (this.M ? (this.Q == 2 ? gl.M(100.0f) : gl.M(72.0f)) + gl.M(40.0f) : gl.M(25.0f));
        int i3 = (size - i()) - gl.M(14.0f);
        TextView textView = this.h;
        int ceil = (int) Math.ceil(textView.getPaint().measureText(textView.getText().toString()));
        TextView textView2 = this.n;
        textView2.measure(0, 0);
        textView.measure(0, 0);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, (int) (gl.V1(f, rw6.y(Math.round(((((wja.S0 * 2.0f) + 13.0f) / 3.0f) * 16.0f) / 15.0f) + 12, M2, ceil), ((i3 - ceil) - (textView2.getVisibility() == 8 ? 0 : gl.M(10.0f) + textView2.getMeasuredWidth())) - gl.M(8.0f)) / gl.S1(0.8666667f, 1.0f, this.T))), TLObject.FLAG_31);
        TextView textView3 = this.f;
        textView3.measure(makeMeasureSpec, 0);
        this.b0 = gl.M(5.0f) + gl.M(10.0f) + Math.max(gl.M(Math.round(((((wja.S0 * 2.0f) + 13.0f) / 3.0f) * 16.0f) / 15.0f)), Math.max(textView.getMeasuredHeight(), Math.round(textView3.getMeasuredHeight() * 0.8666667f)));
        this.c0 = gl.M(4.0f) + gl.M(12.0f) + Math.max(gl.M(20.0f), Math.max(textView3.getMeasuredHeight(), Math.max(textView.getMeasuredHeight(), textView2.getMeasuredHeight())));
        int i4 = TLObject.FLAG_30;
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(M2, TLObject.FLAG_30);
        fm fmVar = this.r;
        fmVar.measure(makeMeasureSpec2, 0);
        int D = zo8.D(2.0f, gl.M(72.0f), 2);
        this.W = Math.max(gl.M(11.0f) + fmVar.getMeasuredHeight() + this.b0, this.M ? gl.M(94.0f) : 0);
        int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30);
        sb4 sb4Var = this.y;
        sb4Var.measure(makeMeasureSpec3, 0);
        this.d0 = this.N ? sb4Var.getMeasuredHeight() : 0;
        Layout layout = sb4Var.getLayout();
        int lineBottom = (layout == null || layout.getLineCount() <= 10) ? this.d0 : layout.getLineBottom(9);
        this.e0 = lineBottom;
        boolean z = lineBottom < this.d0;
        int round = Math.round(gl.V1(this.U, lineBottom, r13));
        this.x.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(round, TLObject.FLAG_30));
        this.s.measure(0, 0);
        int round2 = z ? Math.round((1.0f - this.U) * (gl.M(4.0f) + Math.max(gl.M(20.0f), r6.getMeasuredHeight()))) : 0;
        ArrayList arrayList = this.I;
        int size2 = arrayList.size();
        if (this.h0.length != size2) {
            this.h0 = new int[size2];
            this.i0 = new int[size2];
        }
        if (size2 == 0) {
            this.f0 = 0;
        } else if (size2 == 1) {
            float c = c((z77) arrayList.get(0));
            float f2 = i3;
            float min = Math.min(f2 / c, Math.min(gl.M(420.0f), 1.25f * f2));
            this.i0[0] = (int) Math.min(f2, c * min);
            this.f0 = (int) Math.max(min, gl.M(120.0f));
        } else {
            float f3 = i3;
            this.f0 = (int) Math.min(gl.M(220.0f), 0.75f * f3);
            int i5 = 0;
            int i6 = 0;
            while (i5 < size2) {
                float c2 = c((z77) arrayList.get(i5));
                this.h0[i5] = i6;
                int[] iArr = this.i0;
                float f4 = this.f0;
                iArr[i5] = (int) Math.min(f3, Math.max(f4 * 0.5f, Math.min(f4 * 1.6f, f4 * c2)));
                i6 = nm9.v(4.0f, this.i0[i5], i6);
                i5++;
                i4 = TLObject.FLAG_30;
            }
        }
        int i7 = i4;
        this.E.measure(View.MeasureSpec.makeMeasureSpec(size, i7), View.MeasureSpec.makeMeasureSpec(this.f0, i7));
        int i8 = this.c0;
        boolean z2 = this.N;
        int i9 = (z2 ? round + round2 : 0) + i8;
        if (this.f0 > 0) {
            int i10 = round + round2;
            if (z2) {
                i8 += i10;
                M = gl.M(8.0f);
            } else {
                M = gl.M(4.0f);
            }
            i9 = M + i8 + this.f0;
        }
        this.a0 = rw6.e(12.0f, i9, gl.M(wja.S0 + 44));
        int M3 = gl.M(wja.S0 + 20);
        this.c.measure(View.MeasureSpec.makeMeasureSpec(M3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(M3, TLObject.FLAG_30));
        int i11 = 0;
        while (true) {
            ne0[] ne0VarArr = this.d;
            if (i11 >= ne0VarArr.length) {
                break;
            }
            int i12 = this.Q;
            int M4 = i12 >= 3 ? D : i12 == 2 ? gl.M(48.0f) : gl.M(72.0f);
            int M5 = (this.Q < 3 || i11 <= 0) ? gl.M(72.0f) : D;
            if (i11 < this.Q) {
                if (i11 < this.i0.length && f > 0.0f) {
                    M4 = Math.round(gl.V1(f, M4, r8[i11]));
                    M5 = Math.round(gl.V1(f, M5, this.f0));
                }
            }
            ne0VarArr[i11].measure(View.MeasureSpec.makeMeasureSpec(M4, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(M5, TLObject.FLAG_30));
            i11++;
        }
        for (TextView textView4 : this.e) {
            textView4.measure(View.MeasureSpec.makeMeasureSpec(this.Q == 2 ? gl.M(40.0f) : gl.M(64.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(16.0f), TLObject.FLAG_30));
        }
        setMeasuredDimension(size, Math.round(gl.V1(f, this.W, this.a0)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:143:0x02f3, code lost:
    
        if (((android.text.style.StyleSpan) r14).getStyle() == 1) goto L176;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0278 A[LOOP:2: B:106:0x0276->B:107:0x0278, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x03ba  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x03c5  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0400  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0421  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x043d  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x048b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:215:0x04a0  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x04b4  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x04ea  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0501  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x051a  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x05d2  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x061e  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0628  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0647  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0654  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x068a A[LOOP:10: B:290:0x067c->B:292:0x068a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:293:0x06db A[EDGE_INSN: B:293:0x06db->B:294:0x06db BREAK  A[LOOP:10: B:290:0x067c->B:292:0x068a], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:297:0x06e2  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0791  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x07e4  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x064a  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0621  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x0618 A[ADDED_TO_REGION, EDGE_INSN: B:350:0x0618->B:254:0x0618 BREAK  A[LOOP:7: B:240:0x05c8->B:251:0x0615], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:351:0x0525  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x04fc  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x04af  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x045a  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x040a  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x0377  */
    /* JADX WARN: Type inference failed for: r7v42, types: [java.lang.CharSequence] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r(z77 z77Var, ArrayList arrayList) {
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
        sb4 sb4Var;
        CharSequence m;
        CharSequence x;
        int i10;
        float f;
        int i11;
        int size2;
        TextView[] textViewArr;
        ne0[] ne0VarArr;
        int i12;
        int i13;
        ArrayList arrayList4;
        int size3;
        int size4;
        ArrayList arrayList5;
        int i14;
        jb4 jb4Var;
        int i15;
        ArrayList<TLRPC.MessageEntity> arrayList6;
        CharSequence w1;
        int indexOf;
        ?? w12;
        Object[] objArr;
        int i16;
        int i17;
        String str2;
        boolean k;
        ArrayList<TLRPC.MessageEntity> arrayList7;
        a();
        this.K = z77Var;
        TLRPC.Message message = z77Var.k;
        long B0 = z77.B0(message);
        int i18 = this.a;
        TLObject M0 = B0 < 0 ? fg7.s1(i18).M0(Long.valueOf(-B0)) : fg7.s1(i18).X1(Long.valueOf(B0));
        bc0 bc0Var = new bc0((atb) null);
        if (M0 instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) M0;
            bc0Var.p(chat);
            str = chat.title;
            i = ae2.F(chat);
        } else if (M0 instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) M0;
            bc0Var.q(user);
            str = rgc.r(user);
            i = rgc.f(user);
        } else {
            str = "";
            i = 0;
        }
        atb atbVar = this.b;
        if (i < 7) {
            e = etb.v0(etb.r8[i], atbVar);
        } else {
            wf7 wf7Var = fg7.s1(i18).F3;
            vf7 d = wf7Var != null ? wf7Var.d(i) : null;
            e = d != null ? d.e(0, atbVar) : etb.v0(etb.r8[0], atbVar);
        }
        this.S = e;
        this.c.g(M0, bc0Var);
        ArrayList arrayList8 = z77Var.a2;
        if (arrayList8 == null || arrayList8.isEmpty() || (charSequence = gl.w1(str, arrayList8, atbVar)) == null) {
            charSequence = str;
        }
        TextView textView2 = this.f;
        textView2.setText(yw3.m(charSequence, textView2.getPaint().getFontMetricsInt(), false, null, 0));
        long j = message.date;
        long currentTimeMillis = (System.currentTimeMillis() / 1000) - j;
        String P = (currentTimeMillis < 3600 || currentTimeMillis >= 86400) ? ue6.P(j) : ue6.G((int) (currentTimeMillis / 3600), "ShortHoursAgo", new Object[0]);
        TextView textView3 = this.h;
        textView3.setText(P);
        int i19 = message.views;
        String S = i19 > 0 ? ue6.S(null, i19) : null;
        TextView textView4 = this.n;
        textView4.setText(S);
        textView4.setVisibility(message.views > 0 ? 0 : 8);
        boolean z2 = TextUtils.isEmpty(message.message) && message.rich_message == null;
        if (!z2 || message.media == null || z77Var.F3()) {
            i2 = -1;
        } else {
            TLRPC.MessageMedia messageMedia = z77Var.k.media;
            i2 = ((messageMedia instanceof TLRPC.TL_messageMediaPoll) || (messageMedia instanceof TLRPC.TL_messageMediaToDo) || (messageMedia instanceof TLRPC.TL_messageMediaGame) || (messageMedia instanceof TLRPC.TL_messageMediaInvoice)) ? etb.o9 : (z77Var.D != 14 || (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) || (arrayList != null && arrayList.size() > 1)) ? etb.p9 : etb.o9;
        }
        if (!TextUtils.isEmpty(message.message)) {
            i3 = i18;
            z = z2;
            textView = textView3;
            charSequence2 = message.message;
        } else if (arrayList == null || arrayList.size() <= 1) {
            i3 = i18;
            z = z2;
            if (z77Var.D == 14) {
                textView = textView3;
                charSequence2 = m00.j("🎧 \u2068", z77Var.w1(true), " - ", z77Var.y1(true), "\u2069");
            } else {
                textView = textView3;
                charSequence2 = z77Var.v;
            }
        } else {
            int size5 = arrayList.size();
            i3 = i18;
            int i20 = 0;
            boolean z3 = false;
            while (i20 < size5) {
                Object obj = arrayList.get(i20);
                int i21 = i20 + 1;
                z77 z77Var2 = (z77) obj;
                boolean z4 = z2;
                z3 |= z77.K4(z77Var2.k) || z77Var2.g4();
                i20 = i21;
                z2 = z4;
            }
            z = z2;
            charSequence2 = ue6.G(arrayList.size(), z3 ? "Media" : "Photos", new Object[0]);
            textView = textView3;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence2 != null ? charSequence2 : "");
        boolean isEmpty2 = TextUtils.isEmpty(message.message);
        fm fmVar = this.r;
        if (!isEmpty2 && (arrayList7 = message.entities) != null && !arrayList7.isEmpty() && spannableStringBuilder.length() == message.message.length()) {
            z77.A5(spannableStringBuilder, message.entities, fmVar.getPaint().getFontMetricsInt(), false);
        }
        if (!z && z77Var.z != null) {
            if (arrayList != null && !arrayList.isEmpty()) {
                int size6 = arrayList.size();
                int i22 = 0;
                while (true) {
                    if (i22 >= size6) {
                        k = false;
                        break;
                    }
                    Object obj2 = arrayList.get(i22);
                    i22++;
                    if (k((z77) obj2)) {
                        k = true;
                        break;
                    }
                }
            } else {
                k = k(z77Var);
            }
            if (!k) {
                i4 = 0;
                spannableStringBuilder.insert(0, (CharSequence) (z77.K4(z77Var.k) ? "📹 " : z77.Q4(z77Var.k) ? "🎤 " : z77Var.I3() ? "🎧 " : z77.R3(z77Var.k) ? "🖼 " : "📎 "));
                vw3[] vw3VarArr = (vw3[]) spannableStringBuilder.getSpans(i4, spannableStringBuilder.length(), vw3.class);
                for (vw3 vw3Var : vw3VarArr) {
                    spannableStringBuilder.removeSpan(vw3Var);
                }
                for (i5 = 0; i5 < spannableStringBuilder.length(); i5++) {
                    if (spannableStringBuilder.charAt(i5) == '\n') {
                        spannableStringBuilder.replace(i5, i5 + 1, (CharSequence) " ");
                    }
                }
                if (!TextUtils.isEmpty(message.message)) {
                    z77.b(spannableStringBuilder, message.entities, false, true, false, false, 0);
                }
                Object[] spans = spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), Object.class);
                length = spans.length;
                i6 = 0;
                while (i6 < length) {
                    Object obj3 = spans[i6];
                    if ((obj3 instanceof ClickableSpan) || (obj3 instanceof kdc) || (obj3 instanceof TypefaceSpan) || (obj3 instanceof ml2) || (obj3 instanceof il2) || (obj3 instanceof i69) || (obj3 instanceof ParagraphStyle)) {
                        objArr = spans;
                        i16 = length;
                        i17 = i6;
                        str2 = str;
                        spannableStringBuilder.removeSpan(obj3);
                    } else {
                        if (obj3 instanceof edc) {
                            objArr = spans;
                        } else {
                            if (obj3 instanceof StyleSpan) {
                                objArr = spans;
                            } else {
                                objArr = spans;
                            }
                            if (obj3 instanceof xrb) {
                                wrb wrbVar = ((xrb) obj3).b;
                                i16 = length;
                                if (wrbVar.b() == gl.o()) {
                                    int spanStart = spannableStringBuilder.getSpanStart(obj3);
                                    int spanEnd = spannableStringBuilder.getSpanEnd(obj3);
                                    i17 = i6;
                                    int spanFlags = spannableStringBuilder.getSpanFlags(obj3);
                                    str2 = str;
                                    wrb wrbVar2 = new wrb(wrbVar);
                                    wrbVar2.a &= -2;
                                    spannableStringBuilder.removeSpan(obj3);
                                    if (wrbVar2.a != 0) {
                                        spannableStringBuilder.setSpan(new xrb(wrbVar2, 0), spanStart, spanEnd, spanFlags);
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
                    spannableStringBuilder.setSpan(new gq4(i2, atbVar), 0, spannableStringBuilder.length(), 33);
                } else {
                    i7 = 0;
                }
                if (arrayList8 != null && !arrayList8.isEmpty()) {
                    indexOf = spannableStringBuilder.toString().toLowerCase().indexOf((String) arrayList8.get(i7));
                    if (indexOf > 40) {
                        int i23 = indexOf - 20;
                        while (true) {
                            if (i23 >= indexOf) {
                                break;
                            }
                            if (Character.isWhitespace(spannableStringBuilder.charAt(i23))) {
                                spannableStringBuilder.delete(0, i23 + 1);
                                spannableStringBuilder.insert(0, (CharSequence) "…");
                                break;
                            }
                            i23++;
                        }
                    }
                    w12 = gl.w1(spannableStringBuilder, arrayList8, atbVar);
                    if (w12 != 0) {
                        spannableStringBuilder = w12;
                    }
                }
                fmVar.setText(x(p() != 15 ? Math.max(gl.M(1.0f), (int) (gl.M(19.0f) - fmVar.getPaint().getFontSpacing())) : gl.M(1.0f), fmVar.getPaint(), yw3.m(spannableStringBuilder, fmVar.getPaint().getFontMetricsInt(), false, null, 0)));
                this.V = 1.0f;
                if (arrayList == null) {
                    i8 = 1;
                    if (arrayList.size() > 1) {
                        arrayList2 = arrayList;
                        this.L = arrayList2;
                        arrayList3 = this.I;
                        arrayList3.clear();
                        size = arrayList2.size();
                        i9 = 0;
                        while (i9 < size) {
                            Object obj4 = arrayList2.get(i9);
                            i9++;
                            z77 z77Var3 = (z77) obj4;
                            if (k(z77Var3)) {
                                arrayList3.add(z77Var3);
                            }
                        }
                        if (!TextUtils.isEmpty(message.message)) {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(message.message);
                            z77.b(spannableStringBuilder2, message.entities, false, true, false, false, 0);
                            charSequence3 = spannableStringBuilder2;
                        } else if (!z || arrayList3.isEmpty()) {
                            charSequence3 = z77Var.v;
                            if (i2 >= 0 && !TextUtils.isEmpty(charSequence3)) {
                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(charSequence3);
                                spannableStringBuilder3.setSpan(new gq4(i2, atbVar), 0, spannableStringBuilder3.length(), 33);
                                charSequence3 = spannableStringBuilder3;
                            }
                        } else {
                            charSequence3 = null;
                        }
                        isEmpty = TextUtils.isEmpty(charSequence3);
                        this.N = !isEmpty;
                        if (!isEmpty && arrayList8 != null && !arrayList8.isEmpty() && (w1 = gl.w1(charSequence3, arrayList8, atbVar)) != null) {
                            charSequence3 = w1;
                        }
                        boolean z5 = this.N;
                        sb4Var = this.y;
                        m = z5 ? yw3.m(charSequence3, sb4Var.getPaint().getFontMetricsInt(), false, null, 0) : null;
                        if (this.N && !TextUtils.isEmpty(message.message) && (arrayList6 = message.entities) != null && !arrayList6.isEmpty() && m.length() == message.message.length()) {
                            m = z77.A5(m, message.entities, sb4Var.getPaint().getFontMetricsInt(), false);
                        }
                        sb4Var.setAccentColor(this.S);
                        x = this.N ? x(gl.M(1.0f), sb4Var.getPaint(), new SpannableStringBuilder(m)) : null;
                        boolean z6 = !message.noforwards || fg7.s1(i3).E2(B0);
                        sb4Var.T = false;
                        sb4Var.U = false;
                        sb4Var.b0 = 0;
                        if (x == null) {
                            sb4Var.a0 = null;
                            sb4Var.setText((CharSequence) null);
                            f = 1.0f;
                            i10 = 2;
                        } else {
                            SpannableStringBuilder spannableStringBuilder4 = x instanceof SpannableStringBuilder ? (SpannableStringBuilder) x : new SpannableStringBuilder(x);
                            for (ml2 ml2Var : (ml2[]) spannableStringBuilder4.getSpans(0, spannableStringBuilder4.length(), ml2.class)) {
                                int spanStart2 = spannableStringBuilder4.getSpanStart(ml2Var);
                                int spanEnd2 = spannableStringBuilder4.getSpanEnd(ml2Var);
                                if (spanStart2 >= 0 && spanEnd2 > spanStart2) {
                                    spannableStringBuilder4.setSpan(new ob4(ml2Var, spanStart2 == 0, spanEnd2 >= spannableStringBuilder4.length() || spanEnd2 + 1 >= spannableStringBuilder4.length(), z6, sb4Var.getPaint()), spanStart2, spanEnd2, 33);
                                }
                            }
                            i10 = 2;
                            boolean z7 = false;
                            j69[] j69VarArr = (j69[]) spannableStringBuilder4.getSpans(0, spannableStringBuilder4.length(), j69.class);
                            int length2 = j69VarArr.length;
                            int i24 = 0;
                            while (i24 < length2) {
                                j69 j69Var = j69VarArr[i24];
                                int spanStart3 = spannableStringBuilder4.getSpanStart(j69Var);
                                int spanEnd3 = spannableStringBuilder4.getSpanEnd(j69Var);
                                if (spanStart3 >= 0 && spanEnd3 > spanStart3) {
                                    j69Var.b = z7;
                                    spannableStringBuilder4.setSpan(new rb4(gl.M(wja.S0 - 2)), spanStart3, spanEnd3, 33);
                                }
                                i24++;
                                z7 = false;
                            }
                            sb4Var.a0 = spannableStringBuilder4;
                            sb4Var.e(spannableStringBuilder4);
                            sb4Var.requestLayout();
                            f = 1.0f;
                        }
                        sb4Var.setAlpha(f);
                        this.Q = 0;
                        i11 = 0;
                        while (true) {
                            size2 = arrayList2.size();
                            textViewArr = this.e;
                            ne0VarArr = this.d;
                            if (i11 >= size2 || (i15 = this.Q) >= ne0VarArr.length) {
                                break;
                            }
                            ne0 ne0Var = ne0VarArr[i15];
                            ne0Var.setImageDrawable(null);
                            if (s(ne0Var, (z77) arrayList2.get(i11), gl.M(72.0f), true, "72_72", false)) {
                                int i25 = this.Q;
                                if (i25 < textViewArr.length) {
                                    textViewArr[i25].setText(w((z77) arrayList2.get(i11)));
                                }
                                this.Q++;
                            }
                            i11++;
                        }
                        this.M = this.Q > 0;
                        i12 = 0;
                        while (i12 < ne0VarArr.length) {
                            ne0VarArr[i12].setVisibility(i12 < this.Q ? 0 : 8);
                            if (i12 >= this.Q) {
                                ne0VarArr[i12].setImageDrawable(null);
                            }
                            i12++;
                        }
                        boolean z8 = this.Q < 3;
                        this.P = z8;
                        b(z8);
                        i13 = 0;
                        while (i13 < textViewArr.length) {
                            TextView textView5 = textViewArr[i13];
                            int i26 = this.Q;
                            textView5.setVisibility((i13 >= i26 || i26 > i10 || TextUtils.isEmpty(textView5.getText())) ? 8 : 0);
                            i13++;
                            i10 = 2;
                        }
                        this.O = false;
                        this.E.scrollTo(0, 0);
                        while (true) {
                            arrayList4 = this.G;
                            size3 = arrayList4.size();
                            size4 = arrayList3.size();
                            arrayList5 = this.H;
                            if (size3 >= size4) {
                                break;
                            }
                            ib4 ib4Var = new ib4(getContext());
                            ib4Var.setRoundRadius(gl.M(10.0f));
                            ib4Var.getImageReceiver().l1 = (byte) 2;
                            ib4Var.getImageReceiver().h1 = new db4(this);
                            ib4Var.setTag(Integer.valueOf(arrayList4.size()));
                            arrayList4.add(ib4Var);
                            yc ycVar = this.F;
                            ycVar.addView(ib4Var);
                            gb4 h = h(getContext());
                            h.setTag(Integer.valueOf(arrayList5.size()));
                            arrayList5.add(h);
                            ycVar.addView(h);
                        }
                        i14 = 0;
                        while (i14 < arrayList4.size()) {
                            ne0 ne0Var2 = (ne0) arrayList4.get(i14);
                            TextView textView6 = (TextView) arrayList5.get(i14);
                            ne0Var2.setImageDrawable(null);
                            boolean z9 = i14 < arrayList3.size();
                            ne0Var2.setVisibility(z9 ? 0 : 8);
                            String w = z9 ? w((z77) arrayList3.get(i14)) : null;
                            gb4 gb4Var = (gb4) textView6;
                            if (gb4Var.a) {
                                gb4Var.a = false;
                                gb4Var.setCompoundDrawables(null, null, null, null);
                            }
                            textView6.setText(w);
                            textView6.setVisibility(TextUtils.isEmpty(w) ? 8 : 0);
                            ib4 ib4Var2 = (ib4) ne0Var2;
                            boolean z10 = z9 && z77.K4(((z77) arrayList3.get(i14)).k) && !d((z77) arrayList3.get(i14));
                            if (ib4Var2.H != z10) {
                                ib4Var2.H = z10;
                                ib4Var2.invalidate();
                            }
                            i14++;
                        }
                        gl.r(this.o0);
                        setContentDescription(str3 + ", " + ((Object) textView.getText()) + ", " + ((Object) fmVar.getText()));
                        jb4Var = this.J;
                        if (jb4Var != null) {
                            dq7 dq7Var = (dq7) jb4Var;
                            hq7 hq7Var = dq7Var.v3;
                            fq7 fq7Var = (fq7) hq7Var.W.get(hq7.Z0(dq7Var.n3, z77Var));
                            if (fq7Var == null) {
                                fq7Var = hq7Var.V;
                            }
                            this.T = Math.max(0.0f, Math.min(1.0f, fq7Var.a));
                            dq7 dq7Var2 = (dq7) this.J;
                            fq7 fq7Var2 = (fq7) dq7Var2.v3.X.get(hq7.Z0(dq7Var2.n3, z77Var));
                            this.U = Math.max(0.0f, Math.min(1.0f, fq7Var2 != null ? fq7Var2.a : 0.0f));
                        }
                        if (this.T > 0.0f) {
                            m();
                        }
                        requestLayout();
                    }
                } else {
                    i8 = 1;
                }
                arrayList2 = new ArrayList(i8);
                arrayList2.add(z77Var);
                this.L = arrayList2;
                arrayList3 = this.I;
                arrayList3.clear();
                size = arrayList2.size();
                i9 = 0;
                while (i9 < size) {
                }
                if (!TextUtils.isEmpty(message.message)) {
                }
                isEmpty = TextUtils.isEmpty(charSequence3);
                this.N = !isEmpty;
                if (!isEmpty) {
                    charSequence3 = w1;
                }
                boolean z52 = this.N;
                sb4Var = this.y;
                if (z52) {
                }
                if (this.N) {
                    m = z77.A5(m, message.entities, sb4Var.getPaint().getFontMetricsInt(), false);
                }
                sb4Var.setAccentColor(this.S);
                if (this.N) {
                }
                if (message.noforwards) {
                }
                sb4Var.T = false;
                sb4Var.U = false;
                sb4Var.b0 = 0;
                if (x == null) {
                }
                sb4Var.setAlpha(f);
                this.Q = 0;
                i11 = 0;
                while (true) {
                    size2 = arrayList2.size();
                    textViewArr = this.e;
                    ne0VarArr = this.d;
                    if (i11 >= size2) {
                        break;
                    } else {
                        break;
                    }
                    i11++;
                }
                this.M = this.Q > 0;
                i12 = 0;
                while (i12 < ne0VarArr.length) {
                }
                if (this.Q < 3) {
                }
                this.P = z8;
                b(z8);
                i13 = 0;
                while (i13 < textViewArr.length) {
                }
                this.O = false;
                this.E.scrollTo(0, 0);
                while (true) {
                    arrayList4 = this.G;
                    size3 = arrayList4.size();
                    size4 = arrayList3.size();
                    arrayList5 = this.H;
                    if (size3 >= size4) {
                    }
                    ib4 ib4Var3 = new ib4(getContext());
                    ib4Var3.setRoundRadius(gl.M(10.0f));
                    ib4Var3.getImageReceiver().l1 = (byte) 2;
                    ib4Var3.getImageReceiver().h1 = new db4(this);
                    ib4Var3.setTag(Integer.valueOf(arrayList4.size()));
                    arrayList4.add(ib4Var3);
                    yc ycVar2 = this.F;
                    ycVar2.addView(ib4Var3);
                    gb4 h2 = h(getContext());
                    h2.setTag(Integer.valueOf(arrayList5.size()));
                    arrayList5.add(h2);
                    ycVar2.addView(h2);
                }
                i14 = 0;
                while (i14 < arrayList4.size()) {
                }
                gl.r(this.o0);
                setContentDescription(str3 + ", " + ((Object) textView.getText()) + ", " + ((Object) fmVar.getText()));
                jb4Var = this.J;
                if (jb4Var != null) {
                }
                if (this.T > 0.0f) {
                }
                requestLayout();
            }
        }
        i4 = 0;
        vw3[] vw3VarArr2 = (vw3[]) spannableStringBuilder.getSpans(i4, spannableStringBuilder.length(), vw3.class);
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
            w12 = gl.w1(spannableStringBuilder, arrayList8, atbVar);
            if (w12 != 0) {
            }
        }
        fmVar.setText(x(p() != 15 ? Math.max(gl.M(1.0f), (int) (gl.M(19.0f) - fmVar.getPaint().getFontSpacing())) : gl.M(1.0f), fmVar.getPaint(), yw3.m(spannableStringBuilder, fmVar.getPaint().getFontMetricsInt(), false, null, 0)));
        this.V = 1.0f;
        if (arrayList == null) {
        }
        arrayList2 = new ArrayList(i8);
        arrayList2.add(z77Var);
        this.L = arrayList2;
        arrayList3 = this.I;
        arrayList3.clear();
        size = arrayList2.size();
        i9 = 0;
        while (i9 < size) {
        }
        if (!TextUtils.isEmpty(message.message)) {
        }
        isEmpty = TextUtils.isEmpty(charSequence3);
        this.N = !isEmpty;
        if (!isEmpty) {
        }
        boolean z522 = this.N;
        sb4Var = this.y;
        if (z522) {
        }
        if (this.N) {
        }
        sb4Var.setAccentColor(this.S);
        if (this.N) {
        }
        if (message.noforwards) {
        }
        sb4Var.T = false;
        sb4Var.U = false;
        sb4Var.b0 = 0;
        if (x == null) {
        }
        sb4Var.setAlpha(f);
        this.Q = 0;
        i11 = 0;
        while (true) {
            size2 = arrayList2.size();
            textViewArr = this.e;
            ne0VarArr = this.d;
            if (i11 >= size2) {
            }
            i11++;
        }
        this.M = this.Q > 0;
        i12 = 0;
        while (i12 < ne0VarArr.length) {
        }
        if (this.Q < 3) {
        }
        this.P = z8;
        b(z8);
        i13 = 0;
        while (i13 < textViewArr.length) {
        }
        this.O = false;
        this.E.scrollTo(0, 0);
        while (true) {
            arrayList4 = this.G;
            size3 = arrayList4.size();
            size4 = arrayList3.size();
            arrayList5 = this.H;
            if (size3 >= size4) {
            }
            ib4 ib4Var32 = new ib4(getContext());
            ib4Var32.setRoundRadius(gl.M(10.0f));
            ib4Var32.getImageReceiver().l1 = (byte) 2;
            ib4Var32.getImageReceiver().h1 = new db4(this);
            ib4Var32.setTag(Integer.valueOf(arrayList4.size()));
            arrayList4.add(ib4Var32);
            yc ycVar22 = this.F;
            ycVar22.addView(ib4Var32);
            gb4 h22 = h(getContext());
            h22.setTag(Integer.valueOf(arrayList5.size()));
            arrayList5.add(h22);
            ycVar22.addView(h22);
        }
        i14 = 0;
        while (i14 < arrayList4.size()) {
        }
        gl.r(this.o0);
        setContentDescription(str32 + ", " + ((Object) textView.getText()) + ", " + ((Object) fmVar.getText()));
        jb4Var = this.J;
        if (jb4Var != null) {
        }
        if (this.T > 0.0f) {
        }
        requestLayout();
    }

    public void setHost(jb4 jb4Var) {
        this.J = jb4Var;
    }

    public void setMessage(z77 z77Var) {
        r(z77Var, null);
    }

    @Override // gx5
    public void setScrimHidden(boolean z) {
        if (this.r0 != z) {
            this.r0 = z;
            if (getParent() instanceof View) {
                ((View) getParent()).invalidate();
            }
        }
    }

    public final void t(TextView textView, int i, int i2) {
        textView.setTextSize(1, i);
        cub.X(textView, i2, this.b);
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

    public final void u() {
        z77 z77Var;
        jb4 jb4Var = this.J;
        if (jb4Var == null || (z77Var = this.K) == null) {
            return;
        }
        dq7 dq7Var = (dq7) jb4Var;
        hq7 hq7Var = dq7Var.v3;
        fq7 fq7Var = (fq7) hq7Var.W.get(hq7.Z0(dq7Var.n3, z77Var));
        if (fq7Var == null) {
            fq7Var = hq7Var.V;
        }
        float f = fq7Var.a;
        dq7 dq7Var2 = (dq7) this.J;
        fq7 fq7Var2 = (fq7) dq7Var2.v3.X.get(hq7.Z0(dq7Var2.n3, this.K));
        float f2 = fq7Var2 != null ? fq7Var2.a : 0.0f;
        float max = Math.max(0.0f, Math.min(1.0f, f));
        float max2 = Math.max(0.0f, Math.min(1.0f, f2));
        if (this.T == max && this.U == max2) {
            return;
        }
        this.T = max;
        this.U = max2;
        boolean z = max >= 1.0f;
        if (this.O && z != this.p0) {
            this.p0 = z;
            int i = 0;
            while (true) {
                ArrayList arrayList = this.I;
                if (i >= arrayList.size()) {
                    break;
                }
                ArrayList arrayList2 = this.G;
                if (i >= arrayList2.size()) {
                    break;
                }
                if (z77.K4(((z77) arrayList.get(i)).k)) {
                    ImageReceiver imageReceiver = ((ne0) arrayList2.get(i)).getImageReceiver();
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

    public final void v() {
        int i;
        cb4 cb4Var = this.o0;
        gl.r(cb4Var);
        if (isAttachedToWindow() && this.O) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                ArrayList arrayList = this.I;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ArrayList arrayList2 = this.G;
                if (i2 >= arrayList2.size()) {
                    break;
                }
                if (z77.K4(((z77) arrayList.get(i2)).k)) {
                    km m = ((ne0) arrayList2.get(i2)).getImageReceiver().m();
                    if (m != null && (i = m.d[4]) > 0) {
                        int max = Math.max(0, (i - m.o()) / 1000);
                        gb4 gb4Var = (gb4) this.H.get(i2);
                        String h0 = gl.h0(max, false, false);
                        if (!gb4Var.a) {
                            gb4Var.a = true;
                            Drawable mutate = gb4Var.getContext().getResources().getDrawable(R.drawable.video_muted).mutate();
                            mutate.setBounds(0, 0, gl.M(14.0f), gl.M(14.0f));
                            gb4Var.setCompoundDrawablePadding(gl.M(2.0f));
                            gb4Var.setCompoundDrawables(mutate, null, null, null);
                        }
                        if (!TextUtils.equals(gb4Var.getText(), h0)) {
                            gb4Var.b = gb4Var.getWidth() > 0 && (gb4Var.getPaint().measureText(h0) + ((float) gb4Var.getCompoundPaddingLeft())) + ((float) gb4Var.getCompoundPaddingRight()) <= ((float) gb4Var.getWidth());
                            gb4Var.setText(h0);
                            gb4Var.b = false;
                        }
                    }
                    z = true;
                }
                i2++;
            }
            if (z) {
                gl.e3(cb4Var, 250L);
            }
        }
    }
}
