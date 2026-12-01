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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class mb4 extends FrameLayout implements gx5 {
    public static final /* synthetic */ int p0 = 0;
    public final yc E;
    public final ArrayList F;
    public final ArrayList G;
    public final ArrayList H;
    public jb4 I;
    public z77 J;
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
    public final atb b;
    public int b0;
    public final ne0 c;
    public int c0;
    public final ne0[] d;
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
    public final cb4 l0;
    public boolean m0;
    public final TextView n;
    public boolean n0;
    public boolean o0;
    public final fm r;
    public final TextView s;
    public final b6 w;
    public final sb4 x;
    public final fb4 y;

    /* JADX WARN: Multi-variable type inference failed */
    public mb4(int i, atb atbVar, Context context) {
        super(context);
        this.d = new ne0[3];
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
        this.l0 = new cb4(this, (byte) 0);
        this.a = i;
        this.b = atbVar;
        setWillNotDraw(false);
        ne0 ne0Var = new ne0(context);
        this.c = ne0Var;
        ne0Var.setRoundRadius(gl.M(8.0f));
        addView(ne0Var);
        int i3 = etb.G6;
        TextView textView = new TextView(context);
        q(textView, 15, i3);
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
        q(textView2, 13, i4);
        this.h = textView2;
        textView2.setSingleLine(true);
        addView(textView2);
        TextView textView3 = new TextView(context);
        q(textView3, 13, i4);
        this.n = textView3;
        textView3.setSingleLine(true);
        textView3.setCompoundDrawablePadding(gl.M(3.0f));
        Drawable mutate = context.getDrawable(R.drawable.msg_views).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(etb.v0(i4, atbVar), PorterDuff.Mode.SRC_IN));
        mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
        textView3.setCompoundDrawables(mutate, null, null, null);
        addView(textView3);
        fm fmVar = new fm(context);
        fmVar.setCacheType(26);
        q(fmVar, 15, etb.g9);
        this.r = fmVar;
        or7.i(fmVar);
        fmVar.setMaxLines(3);
        fmVar.setEllipsize(truncateAt);
        fmVar.setGravity((ue6.a0 ? 5 : 3) | 48);
        addView(fmVar);
        b6 b6Var = new b6(context, b2);
        this.w = b6Var;
        final sb4 sb4Var = new sb4(context, atbVar);
        this.x = sb4Var;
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
                        jb4 jb4Var = mb4Var.I;
                        if (jb4Var != null && (z77Var = mb4Var.J) != null) {
                            if (!((dq7) jb4Var).T1(z77Var, clickableSpan)) {
                                ((dq7) mb4Var.I).q3.f(sb4Var, mb4Var.J, mb4Var.K, clickableSpan, false);
                                break;
                            }
                        } else {
                            clickableSpan.onClick(mb4Var.x);
                            break;
                        }
                        break;
                    default:
                        if (mb4Var.I != null && mb4Var.J != null) {
                            sb4 sb4Var2 = sb4Var;
                            sb4Var2.performHapticFeedback(0);
                            jb4 jb4Var2 = mb4Var.I;
                            z77 z77Var2 = mb4Var.J;
                            ArrayList arrayList = mb4Var.K;
                            dq7 dq7Var = (dq7) jb4Var2;
                            hq7 hq7Var = dq7Var.v3;
                            fq7 fq7Var = (fq7) hq7Var.V.get(hq7.Y0(dq7Var.n3, z77Var2));
                            if (!(fq7Var != null ? fq7Var.b() : hq7Var.U.b())) {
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
                        jb4 jb4Var = mb4Var.I;
                        if (jb4Var != null && (z77Var = mb4Var.J) != null) {
                            if (!((dq7) jb4Var).T1(z77Var, clickableSpan)) {
                                ((dq7) mb4Var.I).q3.f(sb4Var, mb4Var.J, mb4Var.K, clickableSpan, false);
                                break;
                            }
                        } else {
                            clickableSpan.onClick(mb4Var.x);
                            break;
                        }
                        break;
                    default:
                        if (mb4Var.I != null && mb4Var.J != null) {
                            sb4 sb4Var2 = sb4Var;
                            sb4Var2.performHapticFeedback(0);
                            jb4 jb4Var2 = mb4Var.I;
                            z77 z77Var2 = mb4Var.J;
                            ArrayList arrayList = mb4Var.K;
                            dq7 dq7Var = (dq7) jb4Var2;
                            hq7 hq7Var = dq7Var.v3;
                            fq7 fq7Var = (fq7) hq7Var.V.get(hq7.Y0(dq7Var.n3, z77Var2));
                            if (!(fq7Var != null ? fq7Var.b() : hq7Var.U.b())) {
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
        sb4Var.setTextSize(16.0f);
        cub.X(sb4Var, i3, atbVar);
        sb4Var.setLinkTextColor(etb.v0(etb.J6, atbVar));
        sb4Var.setIncludeFontPadding(false);
        sb4Var.setGravity((ue6.a0 ? 5 : 3) | 48);
        or7.i(sb4Var);
        b6Var.addView(sb4Var);
        addView(b6Var);
        int i5 = etb.n6;
        TextView textView4 = new TextView(context);
        q(textView4, 15, i5);
        this.s = textView4;
        textView4.setText(ue6.M0(2131745057, null));
        textView4.setSingleLine(true);
        addView(textView4);
        yc ycVar = new yc((byte) 20, context, (Object) this);
        this.E = ycVar;
        fb4 fb4Var = new fb4(context, (byte) 0);
        this.y = fb4Var;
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
                this.j0.setTextSize(gl.M(12.0f));
                this.j0.setTypeface(gl.o());
                this.j0.setColor(-1);
                return;
            } else {
                gb4 g = g(context);
                textViewArr[i2] = g;
                addView(g);
                i2++;
            }
        }
    }

    public static float b(z77 z77Var) {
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
            TLRPC.Photo m = m(z77Var);
            ArrayList<TLRPC.PhotoSize> arrayList2 = m != null ? m.sizes : F0 != null ? F0.thumbs : null;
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

    public static int h() {
        return gl.M(ue6.a0 ? 14.0f : 60.0f);
    }

    public static boolean i(z77 z77Var) {
        if (z77Var.I1 != null) {
            return true;
        }
        if (m(z77Var) != null) {
            return !r0.sizes.isEmpty();
        }
        TLRPC.Document F0 = z77Var.F0();
        return (F0 == null || F0.thumbs.isEmpty()) ? false : true;
    }

    public static TLRPC.Photo m(z77 z77Var) {
        TLRPC.WebPage webPage;
        TLRPC.Message message = z77Var.k;
        if (message != null && message.rich_message != null) {
            return z77.C1(message);
        }
        TLRPC.MessageMedia n1 = z77.n1(message);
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
    public static boolean p(ne0 ne0Var, z77 z77Var, int i, boolean z, String str, boolean z2) {
        BitmapDrawable bitmapDrawable;
        iq5 iq5Var;
        iq5 iq5Var2;
        boolean z3;
        String str2;
        String p;
        String str3;
        BitmapDrawable bitmapDrawable2 = z77Var.I1;
        TLRPC.Photo m = m(z77Var);
        TLRPC.Document F0 = z77Var.F0();
        iq5 iq5Var3 = null;
        if (m != null) {
            TLRPC.PhotoSize x = ud4.x(m.sizes, i, z, null, true);
            iq5 i2 = x != null ? iq5.i(x, m) : null;
            if (bitmapDrawable2 == null) {
                bitmapDrawable2 = hq5.i(m.sizes);
            }
            TLRPC.PhotoSize x2 = (z2 || i > gl.M(72.0f)) ? ud4.x(m.sizes, gl.M(72.0f), true, null, true) : ud4.x(m.sizes, 40, false, null, false);
            if (x2 != null && x2 != x) {
                iq5Var3 = iq5.i(x2, m);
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

    public static String t(z77 z77Var) {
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
    public static CharSequence u(int i, TextPaint textPaint, CharSequence charSequence) {
        CharSequence charSequence2 = charSequence;
        charSequence2 = charSequence;
        if (charSequence != null && i > 0) {
            SpannableStringBuilder spannableStringBuilder = charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableStringBuilder(charSequence);
            spannableStringBuilder.setSpan(new kb4(textPaint.getFontMetricsInt(), i), 0, spannableStringBuilder.length(), 18);
            charSequence2 = spannableStringBuilder;
        }
        return charSequence2;
    }

    public final void a(boolean z) {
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

    public final boolean c(z77 z77Var) {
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

    public final void d(Canvas canvas) {
        if (!this.Q || this.n0) {
            return;
        }
        float V1 = gl.V1(this.S, gl.M(14.0f), gl.M(60.0f));
        if (ue6.a0) {
            canvas.drawLine(0.0f, getHeight() - 1, getWidth() - V1, getHeight() - 1, etb.j0);
        } else {
            canvas.drawLine(V1, getHeight() - 1, getWidth(), getHeight() - 1, etb.j0);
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
        Paint paint = this.i0;
        paint.setColor(v0);
        float f6 = height;
        canvas.drawRect(f2, 0.0f, f, f6, paint);
        if (this.k0 == null) {
            Drawable mutate = getContext().getDrawable(R.drawable.news_compact).mutate();
            this.k0 = mutate;
            mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        String M0 = ue6.M0(2131747989, null);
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
        this.k0.setBounds((int) (M - f8), (int) ((f7 - gl.M(8.0f)) - f8), (int) (M + f8), (int) ((f7 - gl.M(8.0f)) + f8));
        int i2 = (int) (min * 255.0f);
        this.k0.setAlpha(i2);
        this.k0.draw(canvas);
        canvas.restore();
        TextPaint textPaint = this.j0;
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
        d(canvas);
        canvas.restore();
    }

    @Override // gx5
    public final void e(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override // gx5
    public final void f(Canvas canvas, float f) {
        this.n0 = true;
        draw(canvas);
        this.n0 = false;
    }

    public final gb4 g(Context context) {
        gb4 gb4Var = new gb4(context);
        q(gb4Var, 12, etb.G6);
        gb4Var.setTextColor(-1);
        gb4Var.setGravity(17);
        gb4Var.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
        gb4Var.setBackground(etb.b0(gl.M(4.0f), TLObject.FLAG_31));
        return gb4Var;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateDefaultLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    public ArrayList<z77> getMedia() {
        return this.H;
    }

    public z77 getMessage() {
        return this.J;
    }

    public int getMorphHeight() {
        return Math.round(gl.V1(this.S, this.V, this.W));
    }

    public float getProgress() {
        return this.S;
    }

    public final boolean j(int i) {
        if (this.S < 1.0f) {
            return false;
        }
        ArrayList arrayList = this.F;
        return i < arrayList.size() && ((ne0) arrayList.get(i)).getImageReceiver().C();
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
            Point point = gl.q;
            int min = (int) (Math.min(point.x, point.y) / gl.p);
            strArr[i] = min + "_" + ((int) (min * 1.34f));
            z77 z77Var = (z77) arrayList.get(i);
            boolean c = c(z77Var);
            ArrayList arrayList2 = this.F;
            if (c) {
                ne0 ne0Var = (ne0) arrayList2.get(i);
                String str = this.g0[i];
                boolean z2 = this.S >= 1.0f ? r2 : z;
                TLRPC.Document F0 = z77Var.F0();
                iq5 iq5Var = null;
                TLRPC.PhotoSize x = ud4.x(F0.thumbs, gl.Z0(z), z, null, r2);
                TLRPC.PhotoSize x2 = ud4.x(F0.thumbs, 40, z, null, z);
                ImageReceiver imageReceiver = ne0Var.getImageReceiver();
                imageReceiver.x0 = r2;
                imageReceiver.u0 = z2;
                imageReceiver.M(r2);
                iq5 b = iq5.b(F0);
                iq5 c2 = iq5.c(x, F0);
                if (x2 != null && x2 != x) {
                    iq5Var = iq5.c(x2, F0);
                }
                imageReceiver.Y(b, "g", c2, str, iq5Var, nf4.p(str, "_b"), z77Var.I1, F0.size, null, z77Var, 0);
                if (z2) {
                    imageReceiver.w0(false);
                }
            } else {
                p((ne0) arrayList2.get(i), z77Var, gl.Z0(z), false, this.g0[i], false);
            }
            i++;
            r2 = 1;
            z = false;
        }
        for (int i2 = 0; i2 < this.P && i2 < arrayList.size(); i2++) {
            p(this.d[i2], (z77) arrayList.get(i2), gl.Z0(false), false, this.g0[i2], true);
        }
        this.m0 = this.S >= 1.0f;
        s();
    }

    public final void l(View view, float f, float f2, float f3) {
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
    public final void o(z77 z77Var, ArrayList arrayList) {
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
        CharSequence u;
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
        boolean i18;
        ArrayList<TLRPC.MessageEntity> arrayList7;
        this.J = z77Var;
        TLRPC.Message message = z77Var.k;
        long B0 = z77.B0(message);
        int i19 = this.a;
        TLObject M0 = B0 < 0 ? fg7.s1(i19).M0(Long.valueOf(-B0)) : fg7.s1(i19).X1(Long.valueOf(B0));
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
            wf7 wf7Var = fg7.s1(i19).F3;
            vf7 d = wf7Var != null ? wf7Var.d(i) : null;
            e = d != null ? d.e(0, atbVar) : etb.v0(etb.r8[0], atbVar);
        }
        this.R = e;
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
        int i20 = message.views;
        String S = i20 > 0 ? ue6.S(null, i20) : null;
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
            i3 = i19;
            z = z2;
            textView = textView3;
            charSequence2 = message.message;
        } else if (arrayList == null || arrayList.size() <= 1) {
            i3 = i19;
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
            i3 = i19;
            int i21 = 0;
            boolean z3 = false;
            while (i21 < size5) {
                Object obj = arrayList.get(i21);
                int i22 = i21 + 1;
                z77 z77Var2 = (z77) obj;
                boolean z4 = z2;
                z3 |= z77.K4(z77Var2.k) || z77Var2.g4();
                i21 = i22;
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
                int i23 = 0;
                while (true) {
                    if (i23 >= size6) {
                        i18 = false;
                        break;
                    }
                    Object obj2 = arrayList.get(i23);
                    i23++;
                    if (i((z77) obj2)) {
                        i18 = true;
                        break;
                    }
                }
            } else {
                i18 = i(z77Var);
            }
            if (!i18) {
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
                    w12 = gl.w1(spannableStringBuilder, arrayList8, atbVar);
                    if (w12 != 0) {
                        spannableStringBuilder = w12;
                    }
                }
                fmVar.setText(u((int) (gl.M(19.0f) - fmVar.getPaint().getFontSpacing()), fmVar.getPaint(), yw3.m(spannableStringBuilder, fmVar.getPaint().getFontMetricsInt(), false, null, 0)));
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
                            z77 z77Var3 = (z77) obj4;
                            if (i(z77Var3)) {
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
                        this.M = !isEmpty;
                        if (!isEmpty && arrayList8 != null && !arrayList8.isEmpty() && (w1 = gl.w1(charSequence3, arrayList8, atbVar)) != null) {
                            charSequence3 = w1;
                        }
                        boolean z5 = this.M;
                        sb4Var = this.x;
                        m = z5 ? yw3.m(charSequence3, sb4Var.getPaint().getFontMetricsInt(), false, null, 0) : null;
                        if (this.M && !TextUtils.isEmpty(message.message) && (arrayList6 = message.entities) != null && !arrayList6.isEmpty() && m.length() == message.message.length()) {
                            m = z77.A5(m, message.entities, sb4Var.getPaint().getFontMetricsInt(), false);
                        }
                        sb4Var.setAccentColor(this.R);
                        u = this.M ? u(gl.M(1.0f), sb4Var.getPaint(), new SpannableStringBuilder(m)) : null;
                        boolean z6 = !message.noforwards || fg7.s1(i3).E2(B0);
                        sb4Var.T = false;
                        sb4Var.U = false;
                        sb4Var.b0 = 0;
                        if (u == null) {
                            sb4Var.a0 = null;
                            sb4Var.setText((CharSequence) null);
                            f = 1.0f;
                            i10 = 2;
                        } else {
                            SpannableStringBuilder spannableStringBuilder4 = u instanceof SpannableStringBuilder ? (SpannableStringBuilder) u : new SpannableStringBuilder(u);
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
                            int i25 = 0;
                            while (i25 < length2) {
                                j69 j69Var = j69VarArr[i25];
                                int spanStart3 = spannableStringBuilder4.getSpanStart(j69Var);
                                int spanEnd3 = spannableStringBuilder4.getSpanEnd(j69Var);
                                if (spanStart3 >= 0 && spanEnd3 > spanStart3) {
                                    j69Var.b = z7;
                                    spannableStringBuilder4.setSpan(new rb4(gl.M(wja.S0 - 2)), spanStart3, spanEnd3, 33);
                                }
                                i25++;
                                z7 = false;
                            }
                            sb4Var.a0 = spannableStringBuilder4;
                            sb4Var.e(spannableStringBuilder4);
                            sb4Var.requestLayout();
                            f = 1.0f;
                        }
                        sb4Var.setAlpha(f);
                        this.P = 0;
                        i11 = 0;
                        while (true) {
                            size2 = arrayList2.size();
                            textViewArr = this.e;
                            ne0VarArr = this.d;
                            if (i11 >= size2 || (i15 = this.P) >= ne0VarArr.length) {
                                break;
                            }
                            ne0 ne0Var = ne0VarArr[i15];
                            ne0Var.setImageDrawable(null);
                            if (p(ne0Var, (z77) arrayList2.get(i11), gl.M(72.0f), true, "72_72", false)) {
                                int i26 = this.P;
                                if (i26 < textViewArr.length) {
                                    textViewArr[i26].setText(t((z77) arrayList2.get(i11)));
                                }
                                this.P++;
                            }
                            i11++;
                        }
                        this.L = this.P > 0;
                        i12 = 0;
                        while (i12 < ne0VarArr.length) {
                            ne0VarArr[i12].setVisibility(i12 < this.P ? 0 : 8);
                            if (i12 >= this.P) {
                                ne0VarArr[i12].setImageDrawable(null);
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
                            ib4 ib4Var = new ib4(getContext());
                            ib4Var.setRoundRadius(gl.M(10.0f));
                            ib4Var.getImageReceiver().l1 = (byte) 2;
                            ib4Var.getImageReceiver().h1 = new db4(this);
                            ib4Var.setTag(Integer.valueOf(arrayList4.size()));
                            arrayList4.add(ib4Var);
                            yc ycVar = this.E;
                            ycVar.addView(ib4Var);
                            gb4 g = g(getContext());
                            g.setTag(Integer.valueOf(arrayList5.size()));
                            arrayList5.add(g);
                            ycVar.addView(g);
                        }
                        i14 = 0;
                        while (i14 < arrayList4.size()) {
                            ne0 ne0Var2 = (ne0) arrayList4.get(i14);
                            TextView textView6 = (TextView) arrayList5.get(i14);
                            ne0Var2.setImageDrawable(null);
                            boolean z9 = i14 < arrayList3.size();
                            ne0Var2.setVisibility(z9 ? 0 : 8);
                            String t = z9 ? t((z77) arrayList3.get(i14)) : null;
                            gb4 gb4Var = (gb4) textView6;
                            if (gb4Var.a) {
                                gb4Var.a = false;
                                gb4Var.setCompoundDrawables(null, null, null, null);
                            }
                            textView6.setText(t);
                            textView6.setVisibility(TextUtils.isEmpty(t) ? 8 : 0);
                            ib4 ib4Var2 = (ib4) ne0Var2;
                            boolean z10 = z9 && z77.K4(((z77) arrayList3.get(i14)).k) && !c((z77) arrayList3.get(i14));
                            if (ib4Var2.H != z10) {
                                ib4Var2.H = z10;
                                ib4Var2.invalidate();
                            }
                            i14++;
                        }
                        gl.r(this.l0);
                        setContentDescription(str3 + ", " + ((Object) textView.getText()) + ", " + ((Object) fmVar.getText()));
                        jb4Var = this.I;
                        if (jb4Var != null) {
                            dq7 dq7Var = (dq7) jb4Var;
                            hq7 hq7Var = dq7Var.v3;
                            fq7 fq7Var = (fq7) hq7Var.V.get(hq7.Y0(dq7Var.n3, z77Var));
                            if (fq7Var == null) {
                                fq7Var = hq7Var.U;
                            }
                            this.S = Math.max(0.0f, Math.min(1.0f, fq7Var.a));
                            dq7 dq7Var2 = (dq7) this.I;
                            fq7 fq7Var2 = (fq7) dq7Var2.v3.W.get(hq7.Y0(dq7Var2.n3, z77Var));
                            this.T = Math.max(0.0f, Math.min(1.0f, fq7Var2 != null ? fq7Var2.a : 0.0f));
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
                arrayList2.add(z77Var);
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
                sb4Var = this.x;
                if (z52) {
                }
                if (this.M) {
                    m = z77.A5(m, message.entities, sb4Var.getPaint().getFontMetricsInt(), false);
                }
                sb4Var.setAccentColor(this.R);
                if (this.M) {
                }
                if (message.noforwards) {
                }
                sb4Var.T = false;
                sb4Var.U = false;
                sb4Var.b0 = 0;
                if (u == null) {
                }
                sb4Var.setAlpha(f);
                this.P = 0;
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
                this.L = this.P > 0;
                i12 = 0;
                while (i12 < ne0VarArr.length) {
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
                    ib4 ib4Var3 = new ib4(getContext());
                    ib4Var3.setRoundRadius(gl.M(10.0f));
                    ib4Var3.getImageReceiver().l1 = (byte) 2;
                    ib4Var3.getImageReceiver().h1 = new db4(this);
                    ib4Var3.setTag(Integer.valueOf(arrayList4.size()));
                    arrayList4.add(ib4Var3);
                    yc ycVar2 = this.E;
                    ycVar2.addView(ib4Var3);
                    gb4 g2 = g(getContext());
                    g2.setTag(Integer.valueOf(arrayList5.size()));
                    arrayList5.add(g2);
                    ycVar2.addView(g2);
                }
                i14 = 0;
                while (i14 < arrayList4.size()) {
                }
                gl.r(this.l0);
                setContentDescription(str3 + ", " + ((Object) textView.getText()) + ", " + ((Object) fmVar.getText()));
                jb4Var = this.I;
                if (jb4Var != null) {
                }
                if (this.S > 0.0f) {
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
        fmVar.setText(u((int) (gl.M(19.0f) - fmVar.getPaint().getFontSpacing()), fmVar.getPaint(), yw3.m(spannableStringBuilder, fmVar.getPaint().getFontMetricsInt(), false, null, 0)));
        this.U = 1.0f;
        if (arrayList == null) {
        }
        arrayList2 = new ArrayList(i8);
        arrayList2.add(z77Var);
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
        sb4Var = this.x;
        if (z522) {
        }
        if (this.M) {
        }
        sb4Var.setAccentColor(this.R);
        if (this.M) {
        }
        if (message.noforwards) {
        }
        sb4Var.T = false;
        sb4Var.U = false;
        sb4Var.b0 = 0;
        if (u == null) {
        }
        sb4Var.setAlpha(f);
        this.P = 0;
        i11 = 0;
        while (true) {
            size2 = arrayList2.size();
            textViewArr = this.e;
            ne0VarArr = this.d;
            if (i11 >= size2) {
            }
            i11++;
        }
        this.L = this.P > 0;
        i12 = 0;
        while (i12 < ne0VarArr.length) {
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
            ib4 ib4Var32 = new ib4(getContext());
            ib4Var32.setRoundRadius(gl.M(10.0f));
            ib4Var32.getImageReceiver().l1 = (byte) 2;
            ib4Var32.getImageReceiver().h1 = new db4(this);
            ib4Var32.setTag(Integer.valueOf(arrayList4.size()));
            arrayList4.add(ib4Var32);
            yc ycVar22 = this.E;
            ycVar22.addView(ib4Var32);
            gb4 g22 = g(getContext());
            g22.setTag(Integer.valueOf(arrayList5.size()));
            arrayList5.add(g22);
            ycVar22.addView(g22);
        }
        i14 = 0;
        while (i14 < arrayList4.size()) {
        }
        gl.r(this.l0);
        setContentDescription(str32 + ", " + ((Object) textView.getText()) + ", " + ((Object) fmVar.getText()));
        jb4Var = this.I;
        if (jb4Var != null) {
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
        gl.r(this.l0);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        float f;
        float y;
        int measuredWidth = getMeasuredWidth();
        float f2 = this.S;
        boolean z2 = ue6.a0;
        int M2 = gl.M(18.0f);
        ne0 ne0Var = this.c;
        ne0Var.setRoundRadius(M2);
        l(ne0Var, gl.M(14.0f), gl.V1(f2, gl.M(10.0f), gl.M(12.0f)), gl.S1(16.0f, 36.0f, f2) / 36.0f);
        float f3 = 1.0f;
        float S1 = gl.S1(0.8666667f, 1.0f, this.S);
        TextView textView = this.f;
        textView.setTextColor(yn2.f(f2, etb.v0(etb.G6, this.b), this.R));
        l(textView, gl.V1(f2, gl.M(36.0f), gl.M(60.0f)), gl.V1(f2, gl.M(18.0f), gl.M(22.0f)) - ((textView.getMeasuredHeight() * S1) / 2.0f), S1);
        float M3 = gl.M(36.0f) + (textView.getMeasuredWidth() * S1) + gl.M(6.0f);
        int M4 = measuredWidth - gl.M(14.0f);
        View view = this.h;
        float S12 = gl.S1(M3, M4 - view.getMeasuredWidth(), f2);
        l(view, S12, gl.V1(f2, gl.M(18.0f), gl.M(22.0f)) - (view.getMeasuredHeight() / 2.0f), 1.0f);
        float S13 = gl.S1(0.7f, 1.0f, f2);
        float M5 = S12 - gl.M(10.0f);
        View view2 = this.n;
        l(view2, M5 - view2.getMeasuredWidth(), ((view.getMeasuredHeight() - view2.getMeasuredHeight()) / 2.0f) + (gl.V1(f2, gl.M(18.0f), gl.M(22.0f)) - (view.getMeasuredHeight() / 2.0f)), 1.0f);
        view2.setPivotX(ue6.a0 ? 0.0f : view2.getMeasuredWidth());
        view2.setPivotY(view2.getMeasuredHeight() / 2.0f);
        view2.setScaleX(S13);
        view2.setScaleY(S13);
        view2.setAlpha(f2);
        float V1 = gl.V1(f2, gl.M(14.0f), gl.M(60.0f));
        float V12 = gl.V1(f2, gl.M(31.0f), gl.M(36.0f));
        float n = n(f2, 0.0f, 0.6f);
        float n2 = n(f2, 0.3f, 1.0f);
        float S14 = gl.S1(1.0f, 1.0666667f, f2);
        View view3 = this.r;
        l(view3, V1, V12, S14);
        view3.setVisibility(n < 1.0f ? 0 : 4);
        view3.setAlpha((1.0f - n) * this.U);
        float S15 = gl.S1(0.875f, 1.0f, f2);
        View view4 = this.w;
        l(view4, V1, V12, S15);
        sb4 sb4Var = this.x;
        sb4Var.layout(0, 0, sb4Var.getMeasuredWidth(), sb4Var.getMeasuredHeight());
        view4.setAlpha(n2);
        view4.setVisibility((!this.M || n2 <= 0.0f) ? 4 : 0);
        boolean z3 = true;
        boolean z4 = this.c0 < this.b0;
        float M6 = ((gl.M(4.0f) + view4.getMeasuredHeight()) * S15) + V12;
        View view5 = this.s;
        l(view5, V1, M6, 1.0f);
        float f4 = z4 ? (1.0f - this.T) * n2 : 0.0f;
        view5.setAlpha(f4);
        view5.setVisibility(f4 > 0.0f ? 0 : 4);
        float f5 = 8.0f;
        int M7 = this.M ? gl.M(8.0f) + gl.M(36.0f) + view4.getMeasuredHeight() + (z4 ? Math.round((1.0f - this.T) * gl.M(24.0f)) : 0) : gl.M(40.0f);
        fb4 fb4Var = this.y;
        fb4Var.layout(0, M7, measuredWidth, fb4Var.getMeasuredHeight() + M7);
        boolean z5 = f2 > 0.0f && !this.H.isEmpty();
        fb4Var.setVisibility(z5 ? 0 : 4);
        if (z5) {
            k();
        }
        int i5 = 0;
        while (true) {
            ArrayList arrayList = this.F;
            if (i5 >= arrayList.size()) {
                break;
            }
            ((ne0) arrayList.get(i5)).setAlpha(i5 < this.P ? j(i5) ? 1.0f : 0.0f : f2);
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
        ne0[] ne0VarArr = this.d;
        if (f2 > 0.0f) {
            int i7 = 0;
            while (i7 < this.P) {
                ne0VarArr[i7].setRoundRadius(Math.round(gl.V1(f2, gl.M(f5), gl.M(10.0f))));
                i7++;
                f5 = 8.0f;
            }
        }
        int i8 = 2;
        if (z2) {
            M = gl.M(11.0f);
        } else {
            M = (measuredWidth - gl.M(11.0f)) - (this.P == 2 ? gl.M(100.0f) : gl.M(72.0f));
        }
        int M8 = gl.M(10.0f);
        int M9 = gl.M(72.0f);
        int D = zo8.D(2.0f, gl.M(72.0f), 2);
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
                y = nm9.y(52.0f, i9, M);
            }
            if (f2 > 0.0f && i9 < this.e0.length) {
                y = gl.S1(y, (h() + this.e0[i9]) - fb4Var.getScrollX(), f2);
                f6 = gl.S1(f6, M7, f2);
            }
            ne0 ne0Var2 = ne0VarArr[i9];
            int round = Math.round(y);
            int round2 = Math.round(f6);
            ne0Var2.layout(round, round2, ne0Var2.getMeasuredWidth() + round, ne0Var2.getMeasuredHeight() + round2);
            ne0Var2.setAlpha(j(i9) ? 0.0f : f);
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
            ne0 ne0Var3 = ne0VarArr[i11];
            int right = ne0Var3.getRight() - gl.M(4.0f);
            int bottom = ne0Var3.getBottom() - gl.M(4.0f);
            textView2.layout(right - textView2.getMeasuredWidth(), bottom - gl.M(16.0f), right, bottom);
            textView2.setAlpha(f - n(f2, 0.0f, 0.4f));
            i11++;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i);
        float f = this.S;
        int M = size - (this.L ? (this.P == 2 ? gl.M(100.0f) : gl.M(72.0f)) + gl.M(40.0f) : gl.M(25.0f));
        TextView textView = this.h;
        int ceil = (int) Math.ceil(textView.getPaint().measureText(textView.getText().toString()));
        int i4 = TLObject.FLAG_30;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(gl.M(57.0f), TLObject.FLAG_31);
        fm fmVar = this.r;
        fmVar.measure(makeMeasureSpec, makeMeasureSpec2);
        this.a0 = Math.max(1, Math.min(3, fmVar.getLineCount()));
        fmVar.measure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(this.a0 * 19), TLObject.FLAG_30));
        int D = zo8.D(2.0f, gl.M(72.0f), 2);
        this.V = Math.max(gl.M((this.a0 * 19) + 42), this.L ? gl.M(94.0f) : 0);
        int M2 = size - gl.M(74.0f);
        int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(M2, TLObject.FLAG_30);
        sb4 sb4Var = this.x;
        sb4Var.measure(makeMeasureSpec3, 0);
        this.b0 = this.M ? sb4Var.getMeasuredHeight() : 0;
        Layout layout = sb4Var.getLayout();
        int lineBottom = (layout == null || layout.getLineCount() <= 10) ? this.b0 : layout.getLineBottom(9);
        this.c0 = lineBottom;
        boolean z = lineBottom < this.b0;
        int round = Math.round(gl.V1(this.T, lineBottom, r6));
        this.w.measure(View.MeasureSpec.makeMeasureSpec(M2, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(round, TLObject.FLAG_30));
        this.s.measure(0, View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), TLObject.FLAG_30));
        int round2 = z ? Math.round((1.0f - this.T) * gl.M(24.0f)) : 0;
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
            float b = b((z77) arrayList.get(0));
            float f2 = M2;
            i3 = 0;
            float min = Math.min(f2 / b, Math.min(gl.M(420.0f), f2 * 1.25f));
            this.f0[0] = (int) Math.min(f2, b * min);
            this.d0 = (int) Math.max(min, gl.M(120.0f));
        } else {
            i3 = 0;
            float f3 = M2;
            this.d0 = (int) Math.min(gl.M(220.0f), 0.75f * f3);
            int i5 = 0;
            int i6 = 0;
            while (i5 < size2) {
                float b2 = b((z77) arrayList.get(i5));
                this.e0[i5] = i6;
                int[] iArr = this.f0;
                int i7 = i5;
                float f4 = this.d0;
                iArr[i7] = (int) Math.min(f3, Math.max(f4 * 0.5f, Math.min(f4 * 1.6f, f4 * b2)));
                i6 = nm9.v(4.0f, this.f0[i7], i6);
                i5 = i7 + 1;
                size2 = size2;
                round = round;
                i4 = TLObject.FLAG_30;
            }
        }
        int i8 = round;
        int i9 = i4;
        this.y.measure(View.MeasureSpec.makeMeasureSpec(size, i9), View.MeasureSpec.makeMeasureSpec(this.d0, i9));
        int M3 = gl.M(36.0f);
        boolean z2 = this.M;
        int i10 = M3 + (z2 ? i8 + round2 : i3);
        if (this.d0 > 0) {
            i10 = (z2 ? gl.M(8.0f) + gl.M(36.0f) + i8 + round2 : gl.M(40.0f)) + this.d0;
        }
        this.W = rw6.e(12.0f, i10, gl.M(60.0f));
        int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(gl.M(18.0f), TLObject.FLAG_30);
        TextView textView2 = this.n;
        int i11 = i3;
        textView2.measure(i11, makeMeasureSpec4);
        textView.measure(i11, View.MeasureSpec.makeMeasureSpec(gl.M(18.0f), TLObject.FLAG_30));
        this.f.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (int) (gl.V1(f, rw6.y(28.0f, M, ceil), ((M2 - ceil) - (textView2.getVisibility() == 8 ? 0 : gl.M(10.0f) + textView2.getMeasuredWidth())) - gl.M(8.0f)) / gl.S1(0.8666667f, 1.0f, this.S))), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), TLObject.FLAG_30));
        this.c.measure(View.MeasureSpec.makeMeasureSpec(gl.M(36.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(36.0f), TLObject.FLAG_30));
        int i12 = 0;
        while (true) {
            ne0[] ne0VarArr = this.d;
            if (i12 >= ne0VarArr.length) {
                break;
            }
            int i13 = this.P;
            int M4 = i13 >= 3 ? D : i13 == 2 ? gl.M(48.0f) : gl.M(72.0f);
            int M5 = (this.P < 3 || i12 <= 0) ? gl.M(72.0f) : D;
            if (i12 < this.P) {
                if (i12 < this.f0.length && f > 0.0f) {
                    M4 = Math.round(gl.V1(f, M4, r8[i12]));
                    M5 = Math.round(gl.V1(f, M5, this.d0));
                }
            }
            ne0VarArr[i12].measure(View.MeasureSpec.makeMeasureSpec(M4, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(M5, TLObject.FLAG_30));
            i12++;
        }
        for (TextView textView3 : this.e) {
            textView3.measure(View.MeasureSpec.makeMeasureSpec(this.P == 2 ? gl.M(40.0f) : gl.M(64.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(16.0f), TLObject.FLAG_30));
        }
        setMeasuredDimension(size, Math.round(gl.V1(f, this.V, this.W)));
    }

    public final void q(TextView textView, int i, int i2) {
        textView.setTextSize(i);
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

    public final void r() {
        z77 z77Var;
        jb4 jb4Var = this.I;
        if (jb4Var == null || (z77Var = this.J) == null) {
            return;
        }
        dq7 dq7Var = (dq7) jb4Var;
        hq7 hq7Var = dq7Var.v3;
        fq7 fq7Var = (fq7) hq7Var.V.get(hq7.Y0(dq7Var.n3, z77Var));
        if (fq7Var == null) {
            fq7Var = hq7Var.U;
        }
        float f = fq7Var.a;
        dq7 dq7Var2 = (dq7) this.I;
        fq7 fq7Var2 = (fq7) dq7Var2.v3.W.get(hq7.Y0(dq7Var2.n3, this.J));
        float f2 = fq7Var2 != null ? fq7Var2.a : 0.0f;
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

    public final void s() {
        int i;
        cb4 cb4Var = this.l0;
        gl.r(cb4Var);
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
                if (z77.K4(((z77) arrayList.get(i2)).k)) {
                    km m = ((ne0) arrayList2.get(i2)).getImageReceiver().m();
                    if (m != null && (i = m.d[4]) > 0) {
                        int max = Math.max(0, (i - m.o()) / 1000);
                        gb4 gb4Var = (gb4) this.G.get(i2);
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

    public void setHost(jb4 jb4Var) {
        this.I = jb4Var;
    }

    public void setMessage(z77 z77Var) {
        o(z77Var, null);
    }

    @Override // gx5
    public void setScrimHidden(boolean z) {
        if (this.o0 != z) {
            this.o0 = z;
            if (getParent() instanceof View) {
                ((View) getParent()).invalidate();
            }
        }
    }
}
