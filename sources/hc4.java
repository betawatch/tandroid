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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class hc4 extends FrameLayout implements by5 {
    public static final /* synthetic */ int s0 = 0;
    public final ac4 E;
    public final gd F;
    public final ArrayList G;
    public final ArrayList H;
    public final ArrayList I;
    public ec4 J;
    public t87 K;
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
    public final stb b;
    public int b0;
    public final af0 c;
    public int c0;
    public final af0[] d;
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
    public final xb4 o0;
    public boolean p0;
    public boolean q0;
    public final nm r;
    public boolean r0;
    public final TextView s;
    public final Drawable w;
    public final b6 x;
    public final nc4 y;

    /* JADX WARN: Multi-variable type inference failed */
    public hc4(int i, stb stbVar, Context context) {
        super(context);
        this.d = new af0[3];
        this.e = new TextView[2];
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.I = new ArrayList();
        this.V = 1.0f;
        int i2 = 0;
        this.h0 = new int[0];
        this.i0 = new int[0];
        this.j0 = new String[0];
        final byte b = 1;
        this.l0 = new Paint(1);
        this.m0 = new TextPaint(1);
        this.o0 = new xb4(this, (byte) 0);
        this.a = i;
        this.b = stbVar;
        setWillNotDraw(false);
        af0 af0Var = new af0(context);
        this.c = af0Var;
        af0Var.setRoundRadius(ol.M(8.0f));
        addView(af0Var);
        int i3 = xtb.G6;
        TextView textView = new TextView(context);
        t(textView, 15, i3);
        this.f = textView;
        es7.i(textView);
        textView.setTypeface(ol.o());
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        addView(textView);
        int i4 = xtb.q9;
        TextView textView2 = new TextView(context);
        t(textView2, 13, i4);
        this.h = textView2;
        textView2.setSingleLine(true);
        addView(textView2);
        TextView textView3 = new TextView(context);
        t(textView3, 13, i4);
        this.n = textView3;
        textView3.setSingleLine(true);
        textView3.setCompoundDrawablePadding(ol.M(3.0f));
        Drawable mutate = context.getDrawable(R.drawable.msg_views).mutate();
        this.w = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(xtb.v0(i4, stbVar), PorterDuff.Mode.SRC_IN));
        mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
        textView3.setCompoundDrawables(mutate, null, null, null);
        addView(textView3);
        nm nmVar = new nm(context);
        nmVar.setCacheType(26);
        t(nmVar, 15, xtb.g9);
        this.r = nmVar;
        es7.i(nmVar);
        nmVar.setMaxLines(3);
        nmVar.setEllipsize(truncateAt);
        nmVar.setGravity(8388659);
        addView(nmVar);
        b6 b6Var = new b6(context, (byte) 13);
        this.x = b6Var;
        final nc4 nc4Var = new nc4(context, stbVar);
        this.y = nc4Var;
        nc4Var.setMonoCopier(new yb4(this));
        final Object[] objArr = 0 == true ? 1 : 0;
        nc4Var.setOnLinkPressListener(new ma6(this) { // from class: zb4
            public final /* synthetic */ hc4 b;

            {
                this.b = this;
            }

            @Override // ma6
            public final void a(ClickableSpan clickableSpan) {
                t87 t87Var;
                String url;
                byte b2 = objArr;
                hc4 hc4Var = this.b;
                switch (b2) {
                    case 0:
                        ec4 ec4Var = hc4Var.J;
                        if (ec4Var != null && (t87Var = hc4Var.K) != null) {
                            if (!((tq7) ec4Var).U1(t87Var, clickableSpan)) {
                                ((tq7) hc4Var.J).q3.f(nc4Var, hc4Var.K, hc4Var.L, clickableSpan, false);
                                break;
                            }
                        } else {
                            clickableSpan.onClick(hc4Var.y);
                            break;
                        }
                        break;
                    default:
                        if (hc4Var.J != null && hc4Var.K != null) {
                            nc4 nc4Var2 = nc4Var;
                            nc4Var2.performHapticFeedback(0);
                            ec4 ec4Var2 = hc4Var.J;
                            t87 t87Var2 = hc4Var.K;
                            ArrayList arrayList = hc4Var.L;
                            tq7 tq7Var = (tq7) ec4Var2;
                            xq7 xq7Var = tq7Var.v3;
                            vq7 vq7Var = (vq7) xq7Var.W.get(xq7.a1(tq7Var.n3, t87Var2));
                            if (!(vq7Var != null ? vq7Var.b() : xq7Var.V.b())) {
                                gr7 gr7Var = tq7Var.q3;
                                xq7 xq7Var2 = gr7Var.a;
                                if (clickableSpan != null && xq7Var2.getParentActivity() != null) {
                                    if (!(clickableSpan instanceof jec)) {
                                        if (!(clickableSpan instanceof gr4)) {
                                            if (!(clickableSpan instanceof gec)) {
                                                if ((clickableSpan instanceof URLSpan) && (url = ((URLSpan) clickableSpan).getURL()) != null) {
                                                    if (!url.startsWith("tel:")) {
                                                        gr7Var.k(nc4Var2, t87Var2, arrayList, clickableSpan, url);
                                                        break;
                                                    } else {
                                                        gr7Var.l(nc4Var2, clickableSpan, url.substring(4));
                                                        break;
                                                    }
                                                }
                                            } else {
                                                String url2 = ((gec) clickableSpan).getURL();
                                                if (url2 != null) {
                                                    if (!url2.startsWith("tel:")) {
                                                        if (!url2.startsWith("tonaddress:")) {
                                                            if (!url2.startsWith("card:")) {
                                                                if (!url2.startsWith("/") && !url2.startsWith(MediaStreamTrack.VIDEO_TRACK_KIND) && !url2.startsWith(MediaStreamTrack.AUDIO_TRACK_KIND)) {
                                                                    if (!url2.startsWith("@")) {
                                                                        gr7Var.k(nc4Var2, t87Var2, arrayList, clickableSpan, url2);
                                                                        break;
                                                                    } else {
                                                                        String substring = url2.substring(1);
                                                                        cu1 d = gr7Var.d(nc4Var2, clickableSpan);
                                                                        TLObject c2 = gr7Var.a().c2(substring);
                                                                        qn1 qn1Var = new qn1(gr7Var, d, nc4Var2, substring, clickableSpan, (byte) 7);
                                                                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(xq7Var2.getCurrentAccount());
                                                                        TL_account.checkUsername checkusername = new TL_account.checkUsername();
                                                                        checkusername.username = substring;
                                                                        d.b = new wu2(connectionsManager, connectionsManager.sendRequest(checkusername, new jo0((Object) gr7Var, (Object) c2, (Object) qn1Var, (Object) substring, (Object) connectionsManager, (Object) d, (byte) 3)), (byte) 2);
                                                                        d.d();
                                                                        break;
                                                                    }
                                                                }
                                                            } else {
                                                                gr7Var.i(nc4Var2, clickableSpan, url2.substring(5));
                                                                break;
                                                            }
                                                        } else {
                                                            gr7Var.m(nc4Var2, clickableSpan, url2.substring(11));
                                                            break;
                                                        }
                                                    } else {
                                                        gr7Var.l(nc4Var2, clickableSpan, url2.substring(4));
                                                        break;
                                                    }
                                                }
                                            }
                                        } else {
                                            gr4 gr4Var = (gr4) clickableSpan;
                                            gr7Var.j(nc4Var2, t87Var2, arrayList, gr4Var, gr4Var.b);
                                            break;
                                        }
                                    } else if (!gr7Var.c(t87Var2, clickableSpan)) {
                                        gr7Var.f(nc4Var2, t87Var2, arrayList, clickableSpan, true);
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                }
            }
        });
        nc4Var.setOnLinkLongPressListener(new ma6(this) { // from class: zb4
            public final /* synthetic */ hc4 b;

            {
                this.b = this;
            }

            @Override // ma6
            public final void a(ClickableSpan clickableSpan) {
                t87 t87Var;
                String url;
                byte b2 = b;
                hc4 hc4Var = this.b;
                switch (b2) {
                    case 0:
                        ec4 ec4Var = hc4Var.J;
                        if (ec4Var != null && (t87Var = hc4Var.K) != null) {
                            if (!((tq7) ec4Var).U1(t87Var, clickableSpan)) {
                                ((tq7) hc4Var.J).q3.f(nc4Var, hc4Var.K, hc4Var.L, clickableSpan, false);
                                break;
                            }
                        } else {
                            clickableSpan.onClick(hc4Var.y);
                            break;
                        }
                        break;
                    default:
                        if (hc4Var.J != null && hc4Var.K != null) {
                            nc4 nc4Var2 = nc4Var;
                            nc4Var2.performHapticFeedback(0);
                            ec4 ec4Var2 = hc4Var.J;
                            t87 t87Var2 = hc4Var.K;
                            ArrayList arrayList = hc4Var.L;
                            tq7 tq7Var = (tq7) ec4Var2;
                            xq7 xq7Var = tq7Var.v3;
                            vq7 vq7Var = (vq7) xq7Var.W.get(xq7.a1(tq7Var.n3, t87Var2));
                            if (!(vq7Var != null ? vq7Var.b() : xq7Var.V.b())) {
                                gr7 gr7Var = tq7Var.q3;
                                xq7 xq7Var2 = gr7Var.a;
                                if (clickableSpan != null && xq7Var2.getParentActivity() != null) {
                                    if (!(clickableSpan instanceof jec)) {
                                        if (!(clickableSpan instanceof gr4)) {
                                            if (!(clickableSpan instanceof gec)) {
                                                if ((clickableSpan instanceof URLSpan) && (url = ((URLSpan) clickableSpan).getURL()) != null) {
                                                    if (!url.startsWith("tel:")) {
                                                        gr7Var.k(nc4Var2, t87Var2, arrayList, clickableSpan, url);
                                                        break;
                                                    } else {
                                                        gr7Var.l(nc4Var2, clickableSpan, url.substring(4));
                                                        break;
                                                    }
                                                }
                                            } else {
                                                String url2 = ((gec) clickableSpan).getURL();
                                                if (url2 != null) {
                                                    if (!url2.startsWith("tel:")) {
                                                        if (!url2.startsWith("tonaddress:")) {
                                                            if (!url2.startsWith("card:")) {
                                                                if (!url2.startsWith("/") && !url2.startsWith(MediaStreamTrack.VIDEO_TRACK_KIND) && !url2.startsWith(MediaStreamTrack.AUDIO_TRACK_KIND)) {
                                                                    if (!url2.startsWith("@")) {
                                                                        gr7Var.k(nc4Var2, t87Var2, arrayList, clickableSpan, url2);
                                                                        break;
                                                                    } else {
                                                                        String substring = url2.substring(1);
                                                                        cu1 d = gr7Var.d(nc4Var2, clickableSpan);
                                                                        TLObject c2 = gr7Var.a().c2(substring);
                                                                        qn1 qn1Var = new qn1(gr7Var, d, nc4Var2, substring, clickableSpan, (byte) 7);
                                                                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(xq7Var2.getCurrentAccount());
                                                                        TL_account.checkUsername checkusername = new TL_account.checkUsername();
                                                                        checkusername.username = substring;
                                                                        d.b = new wu2(connectionsManager, connectionsManager.sendRequest(checkusername, new jo0((Object) gr7Var, (Object) c2, (Object) qn1Var, (Object) substring, (Object) connectionsManager, (Object) d, (byte) 3)), (byte) 2);
                                                                        d.d();
                                                                        break;
                                                                    }
                                                                }
                                                            } else {
                                                                gr7Var.i(nc4Var2, clickableSpan, url2.substring(5));
                                                                break;
                                                            }
                                                        } else {
                                                            gr7Var.m(nc4Var2, clickableSpan, url2.substring(11));
                                                            break;
                                                        }
                                                    } else {
                                                        gr7Var.l(nc4Var2, clickableSpan, url2.substring(4));
                                                        break;
                                                    }
                                                }
                                            }
                                        } else {
                                            gr4 gr4Var = (gr4) clickableSpan;
                                            gr7Var.j(nc4Var2, t87Var2, arrayList, gr4Var, gr4Var.b);
                                            break;
                                        }
                                    } else if (!gr7Var.c(t87Var2, clickableSpan)) {
                                        gr7Var.f(nc4Var2, t87Var2, arrayList, clickableSpan, true);
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                }
            }
        });
        nc4Var.setTextSize(1, mka.R0);
        vub.X(nc4Var, i3, stbVar);
        nc4Var.setLinkTextColor(xtb.v0(xtb.J6, stbVar));
        nc4Var.setIncludeFontPadding(false);
        nc4Var.setGravity(8388659);
        es7.i(nc4Var);
        b6Var.addView(nc4Var);
        addView(b6Var);
        int i5 = xtb.n6;
        TextView textView4 = new TextView(context);
        t(textView4, 15, i5);
        this.s = textView4;
        textView4.setText(pf6.M0(2131745054, null));
        textView4.setSingleLine(true);
        addView(textView4);
        gd gdVar = new gd((byte) 20, context, (Object) this);
        this.F = gdVar;
        ac4 ac4Var = new ac4(context, (byte) 0);
        this.E = ac4Var;
        ac4Var.setHorizontalScrollBarEnabled(false);
        ac4Var.setLayoutDirection(0);
        ac4Var.addView(gdVar, new FrameLayout.LayoutParams(-2, -1));
        ac4Var.setVisibility(4);
        ac4Var.setOnScrollChangeListener(new pv(this, b));
        addView(ac4Var);
        int i6 = 0;
        while (true) {
            af0[] af0VarArr = this.d;
            if (i6 >= af0VarArr.length) {
                break;
            }
            af0 af0Var2 = new af0(context);
            af0VarArr[i6] = af0Var2;
            af0Var2.setRoundRadius(ol.M(8.0f));
            af0Var2.getImageReceiver().l1 = (byte) 1;
            addView(af0Var2);
            i6++;
        }
        while (true) {
            TextView[] textViewArr = this.e;
            if (i2 >= textViewArr.length) {
                this.m0.setTextSize(ol.M(12.0f));
                this.m0.setTypeface(ol.o());
                this.m0.setColor(-1);
                a();
                return;
            }
            bc4 h = h(context);
            textViewArr[i2] = h;
            addView(h);
            i2++;
        }
    }

    public static float c(t87 t87Var) {
        int i;
        int i2;
        TLRPC.Document F0 = t87Var.F0();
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
            TLRPC.Photo o = o(t87Var);
            ArrayList<TLRPC.PhotoSize> arrayList2 = o != null ? o.sizes : F0 != null ? F0.thumbs : null;
            TLRPC.PhotoSize x = arrayList2 != null ? qe4.x(arrayList2, ol.Z0(false), false, null, false) : null;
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
        return ol.M(mka.R0 + 44);
    }

    public static int j() {
        return pf6.a0 ? ol.M(14.0f) : i();
    }

    public static boolean k(t87 t87Var) {
        if (t87Var.I1 != null) {
            return true;
        }
        if (o(t87Var) != null) {
            return !r0.sizes.isEmpty();
        }
        TLRPC.Document F0 = t87Var.F0();
        return (F0 == null || F0.thumbs.isEmpty()) ? false : true;
    }

    public static TLRPC.Photo o(t87 t87Var) {
        TLRPC.WebPage webPage;
        TLRPC.Message message = t87Var.k;
        if (message != null && message.rich_message != null) {
            return t87.C1(message);
        }
        TLRPC.MessageMedia n1 = t87.n1(message);
        TLRPC.Photo photo = n1 != null ? n1.photo : null;
        return (photo != null || n1 == null || (webPage = n1.webpage) == null) ? photo : webPage.photo;
    }

    public static int p() {
        return Math.max(11, mka.R0 - 1);
    }

    public static float q(float f, float f2, float f3) {
        return Math.max(0.0f, Math.min(1.0f, (f - f2) / (f3 - f2)));
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean s(af0 af0Var, t87 t87Var, int i, boolean z, String str, boolean z2) {
        BitmapDrawable bitmapDrawable;
        dr5 dr5Var;
        dr5 dr5Var2;
        boolean z3;
        String str2;
        String o;
        String str3;
        BitmapDrawable bitmapDrawable2 = t87Var.I1;
        TLRPC.Photo o2 = o(t87Var);
        TLRPC.Document F0 = t87Var.F0();
        dr5 dr5Var3 = null;
        if (o2 != null) {
            TLRPC.PhotoSize x = qe4.x(o2.sizes, i, z, null, true);
            dr5 i2 = x != null ? dr5.i(x, o2) : null;
            if (bitmapDrawable2 == null) {
                bitmapDrawable2 = cr5.i(o2.sizes);
            }
            TLRPC.PhotoSize x2 = (z2 || i > ol.M(72.0f)) ? qe4.x(o2.sizes, ol.M(72.0f), true, null, true) : qe4.x(o2.sizes, 40, false, null, false);
            if (x2 != null && x2 != x) {
                dr5Var3 = dr5.i(x2, o2);
            }
            z3 = i > ol.M(72.0f) && x2 != null && x2.w >= 90;
            bitmapDrawable = bitmapDrawable2;
            dr5Var = i2;
        } else {
            if (F0 == null) {
                bitmapDrawable = bitmapDrawable2;
                dr5Var = null;
                dr5Var2 = null;
                z3 = false;
                if (dr5Var != null && bitmapDrawable == null && dr5Var2 == null) {
                    return false;
                }
                if (!z2) {
                    o = "72_72";
                    str2 = str;
                } else {
                    if (z3) {
                        str2 = str;
                        str3 = str2;
                        af0Var.a.Z(dr5Var, str2, dr5Var2, str3, bitmapDrawable, 0L, null, t87Var, 1);
                        af0Var.f();
                        return true;
                    }
                    str2 = str;
                    o = jg4.o(str2, "_b");
                }
                str3 = o;
                af0Var.a.Z(dr5Var, str2, dr5Var2, str3, bitmapDrawable, 0L, null, t87Var, 1);
                af0Var.f();
                return true;
            }
            TLRPC.PhotoSize x3 = qe4.x(F0.thumbs, i, z, null, true);
            dr5 c = x3 != null ? dr5.c(x3, F0) : null;
            if (bitmapDrawable2 == null) {
                bitmapDrawable2 = cr5.i(F0.thumbs);
            }
            TLRPC.PhotoSize x4 = (z2 || i > ol.M(72.0f)) ? qe4.x(F0.thumbs, ol.M(72.0f), true, null, true) : qe4.x(F0.thumbs, 40, false, null, false);
            if (x4 != null && x4 != x3) {
                dr5Var3 = dr5.c(x4, F0);
            }
            z3 = i > ol.M(72.0f) && x4 != null && x4.w >= 90;
            bitmapDrawable = bitmapDrawable2;
            dr5Var = c;
        }
        dr5Var2 = dr5Var3;
        if (dr5Var != null) {
        }
        if (!z2) {
        }
        str3 = o;
        af0Var.a.Z(dr5Var, str2, dr5Var2, str3, bitmapDrawable, 0L, null, t87Var, 1);
        af0Var.f();
        return true;
    }

    public static String w(t87 t87Var) {
        TLRPC.Document F0 = t87Var.F0();
        if (t87.K4(t87Var.k) && F0 != null) {
            ArrayList<TLRPC.DocumentAttribute> arrayList = F0.attributes;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i);
                i++;
                TLRPC.DocumentAttribute documentAttribute2 = documentAttribute;
                if (documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo) {
                    return ol.h0((int) documentAttribute2.duration, false, false);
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
            spannableStringBuilder.setSpan(new fc4(textPaint.getFontMetricsInt(), i), 0, spannableStringBuilder.length(), 18);
            charSequence2 = spannableStringBuilder;
        }
        return charSequence2;
    }

    public final void a() {
        int i = this.g0;
        int i2 = mka.R0;
        if (i == i2) {
            return;
        }
        this.g0 = i2;
        float f = (((i2 * 2.0f) + 13.0f) / 3.0f) * 0.8666667f;
        this.f.setTextSize(1, z00.z(i2, 2.0f, 13.0f, 3.0f));
        this.h.setTextSize(1, f);
        TextView textView = this.n;
        textView.setTextSize(1, f);
        float f2 = f / 13.0f;
        Drawable drawable = this.w;
        drawable.setBounds(0, 0, Math.round(drawable.getIntrinsicWidth() * f2), Math.round(drawable.getIntrinsicHeight() * f2));
        textView.setCompoundDrawables(drawable, null, null, null);
        this.r.setTextSize(1, p());
        this.y.setTextSize(1, mka.R0);
        this.s.setTextSize(1, p());
    }

    public final void b(boolean z) {
        int M = ol.M(8.0f);
        af0[] af0VarArr = this.d;
        if (!z) {
            af0VarArr[0].getImageReceiver().r0(M, 0, 0, M);
            af0VarArr[1].getImageReceiver().r0(0, M, 0, 0);
            af0VarArr[2].getImageReceiver().r0(0, 0, M, 0);
        } else {
            for (af0 af0Var : af0VarArr) {
                af0Var.setRoundRadius(M);
            }
        }
    }

    public final boolean d(t87 t87Var) {
        if (!t87.K4(t87Var.k) || t87Var.g4()) {
            return false;
        }
        boolean z = mka.a;
        if (!gc6.e(1024) || t87Var.x3() || t87Var.t2()) {
            return false;
        }
        if (t87Var.z0 || t87Var.y0) {
            return true;
        }
        return t87Var.B() && ms3.q(this.a).d(t87Var);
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
        boolean z = pf6.a0;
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
        int i = xtb.Fi;
        stb stbVar = this.b;
        int v0 = xtb.v0(i, stbVar);
        Paint paint = this.l0;
        paint.setColor(v0);
        float f6 = height;
        canvas.drawRect(f2, 0.0f, f, f6, paint);
        if (this.n0 == null) {
            Drawable mutate = getContext().getDrawable(R.drawable.news_compact).mutate();
            this.n0 = mutate;
            mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        String M0 = pf6.M0(2131747986, null);
        float min = Math.min(1.0f, f4 / ol.M(88.0f));
        if (z) {
            f3 = 2.0f;
            M = width - (ol.M(88.0f) / 2.0f);
        } else {
            f3 = 2.0f;
            M = ol.M(88.0f) / 2.0f;
        }
        float f7 = f6 / f3;
        canvas.save();
        canvas.clipRect(f2, 0.0f, f, f6);
        float S1 = ol.S1(0.6f, 1.0f, min) * (min >= 1.0f ? 1.1f : 1.0f);
        int M2 = ol.M(24.0f);
        canvas.save();
        canvas.scale(S1, S1, M, f7 - ol.M(8.0f));
        float f8 = M2 / f3;
        this.n0.setBounds((int) (M - f8), (int) ((f7 - ol.M(8.0f)) - f8), (int) (M + f8), (int) ((f7 - ol.M(8.0f)) + f8));
        int i2 = (int) (min * 255.0f);
        this.n0.setAlpha(i2);
        this.n0.draw(canvas);
        canvas.restore();
        TextPaint textPaint = this.m0;
        textPaint.setAlpha(i2);
        canvas.drawText(M0, M - (textPaint.measureText(M0) / f3), f7 + ol.M(18.0f), textPaint);
        canvas.restore();
        canvas.save();
        if (z) {
            f4 = -f4;
        }
        canvas.translate(f4, 0.0f);
        paint.setColor(xtb.v0(xtb.d6, stbVar));
        canvas.drawRect(0.0f, 0.0f, width, f6, paint);
        super.dispatchDraw(canvas);
        g(canvas);
        canvas.restore();
    }

    @Override // by5
    public final void e(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override // by5
    public final void f(Canvas canvas, float f) {
        this.q0 = true;
        draw(canvas);
        this.q0 = false;
    }

    public final void g(Canvas canvas) {
        if (!this.R || this.q0) {
            return;
        }
        float V1 = ol.V1(this.T, ol.M(14.0f), i());
        if (pf6.a0) {
            canvas.drawLine(0.0f, getHeight() - 1, getWidth() - V1, getHeight() - 1, xtb.j0);
        } else {
            canvas.drawLine(V1, getHeight() - 1, getWidth(), getHeight() - 1, xtb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateDefaultLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    public ArrayList<t87> getMedia() {
        return this.I;
    }

    public t87 getMessage() {
        return this.K;
    }

    public int getMorphHeight() {
        return Math.round(ol.V1(this.T, this.W, this.a0));
    }

    public float getProgress() {
        return this.T;
    }

    public final bc4 h(Context context) {
        bc4 bc4Var = new bc4(context);
        t(bc4Var, 12, xtb.G6);
        bc4Var.setTextColor(-1);
        bc4Var.setGravity(17);
        bc4Var.setPadding(ol.M(4.0f), 0, ol.M(4.0f), 0);
        bc4Var.setBackground(xtb.b0(ol.M(4.0f), TLObject.FLAG_31));
        return bc4Var;
    }

    public final boolean l(int i) {
        if (this.T < 1.0f) {
            return false;
        }
        ArrayList arrayList = this.G;
        return i < arrayList.size() && ((af0) arrayList.get(i)).getImageReceiver().C();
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
            Point point = ol.q;
            int min = (int) (Math.min(point.x, point.y) / ol.p);
            strArr[i] = min + "_" + ((int) (min * 1.34f));
            t87 t87Var = (t87) arrayList.get(i);
            boolean d = d(t87Var);
            ArrayList arrayList2 = this.G;
            if (d) {
                af0 af0Var = (af0) arrayList2.get(i);
                String str = this.j0[i];
                boolean z2 = this.T >= 1.0f ? r2 : z;
                TLRPC.Document F0 = t87Var.F0();
                dr5 dr5Var = null;
                TLRPC.PhotoSize x = qe4.x(F0.thumbs, ol.Z0(z), z, null, r2);
                TLRPC.PhotoSize x2 = qe4.x(F0.thumbs, 40, z, null, z);
                ImageReceiver imageReceiver = af0Var.getImageReceiver();
                imageReceiver.x0 = r2;
                imageReceiver.u0 = z2;
                imageReceiver.M(r2);
                dr5 b = dr5.b(F0);
                dr5 c = dr5.c(x, F0);
                if (x2 != null && x2 != x) {
                    dr5Var = dr5.c(x2, F0);
                }
                imageReceiver.Y(b, "g", c, str, dr5Var, jg4.o(str, "_b"), t87Var.I1, F0.size, null, t87Var, 0);
                if (z2) {
                    imageReceiver.w0(false);
                }
            } else {
                s((af0) arrayList2.get(i), t87Var, ol.Z0(z), false, this.j0[i], false);
            }
            i++;
            r2 = 1;
            z = false;
        }
        for (int i2 = 0; i2 < this.Q && i2 < arrayList.size(); i2++) {
            s(this.d[i2], (t87) arrayList.get(i2), ol.Z0(false), false, this.j0[i2], true);
        }
        this.p0 = this.T >= 1.0f;
        v();
    }

    public final void n(View view, float f, float f2, float f3) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        view.setPivotX(pf6.a0 ? measuredWidth : 0.0f);
        view.setPivotY(0.0f);
        view.setScaleX(f3);
        view.setScaleY(f3);
        if (pf6.a0) {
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
        ol.r(this.o0);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int M2;
        float y;
        int measuredWidth = getMeasuredWidth();
        float f = this.T;
        boolean z2 = pf6.a0;
        int round = Math.round(((((mka.R0 * 2.0f) + 13.0f) / 3.0f) * 16.0f) / 15.0f);
        int i5 = mka.R0 + 20;
        float f2 = round;
        int M3 = ol.M(f2);
        View view = this.h;
        int measuredHeight = view.getMeasuredHeight();
        TextView textView = this.f;
        float max = (Math.max(M3, Math.max(measuredHeight, Math.round(textView.getMeasuredHeight() * 0.8666667f))) / 2.0f) + ol.M(10.0f);
        float M4 = ol.M(12.0f);
        int M5 = ol.M(20.0f);
        int measuredHeight2 = textView.getMeasuredHeight();
        int measuredHeight3 = view.getMeasuredHeight();
        View view2 = this.n;
        float S1 = ol.S1(max, (Math.max(M5, Math.max(measuredHeight2, Math.max(measuredHeight3, view2.getMeasuredHeight()))) / 2.0f) + M4, f);
        float f3 = i5;
        int i6 = 2;
        int M6 = ol.M(f3) / 2;
        af0 af0Var = this.c;
        af0Var.setRoundRadius(M6);
        n(af0Var, ol.M(14.0f), ol.S1(max - (ol.M(f2) / 2.0f), ol.M(12.0f), f), ol.S1(f2, f3, f) / f3);
        float f4 = 1.0f;
        float S12 = ol.S1(0.8666667f, 1.0f, this.T);
        int M7 = ol.M(round + 20);
        int i7 = i();
        textView.setTextColor(lo2.f(f, xtb.v0(xtb.G6, this.b), this.S));
        n(textView, ol.V1(f, M7, i7), S1 - ((textView.getMeasuredHeight() * S12) / 2.0f), S12);
        float S13 = ol.S1(M7 + (textView.getMeasuredWidth() * S12) + ol.M(6.0f), (measuredWidth - ol.M(14.0f)) - view.getMeasuredWidth(), f);
        float measuredHeight4 = S1 - (view.getMeasuredHeight() / 2.0f);
        n(view, S13, measuredHeight4, 1.0f);
        float S14 = ol.S1(0.7f, 1.0f, f);
        n(view2, (S13 - ol.M(10.0f)) - view2.getMeasuredWidth(), ((view.getMeasuredHeight() - view2.getMeasuredHeight()) / 2.0f) + measuredHeight4, 1.0f);
        view2.setPivotX(pf6.a0 ? 0.0f : view2.getMeasuredWidth());
        view2.setPivotY(view2.getMeasuredHeight() / 2.0f);
        view2.setScaleX(S14);
        view2.setScaleY(S14);
        view2.setAlpha(f);
        float V1 = ol.V1(f, ol.M(14.0f), i7);
        float V12 = ol.V1(f, this.b0, this.c0);
        float q = q(f, 0.0f, 0.6f);
        float q2 = q(f, 0.3f, 1.0f);
        float S15 = ol.S1(1.0f, mka.R0 / p(), f);
        View view3 = this.r;
        n(view3, V1, V12, S15);
        view3.setVisibility(q < 1.0f ? 0 : 4);
        view3.setAlpha((1.0f - q) * this.V);
        float S16 = ol.S1(p() / mka.R0, 1.0f, f);
        View view4 = this.x;
        n(view4, V1, V12, S16);
        nc4 nc4Var = this.y;
        nc4Var.layout(0, 0, nc4Var.getMeasuredWidth(), nc4Var.getMeasuredHeight());
        view4.setAlpha(q2);
        view4.setVisibility((!this.N || q2 <= 0.0f) ? 4 : 0);
        boolean z3 = true;
        boolean z4 = this.e0 < this.d0;
        float M8 = ((ol.M(4.0f) + view4.getMeasuredHeight()) * S16) + V12;
        View view5 = this.s;
        n(view5, V1, M8, 1.0f);
        float f5 = z4 ? (1.0f - this.U) * q2 : 0.0f;
        view5.setAlpha(f5);
        view5.setVisibility(f5 > 0.0f ? 0 : 4);
        int measuredHeight5 = view4.getMeasuredHeight() + (z4 ? Math.round((1.0f - this.U) * (ol.M(4.0f) + Math.max(ol.M(20.0f), view5.getMeasuredHeight()))) : 0);
        boolean z5 = this.N;
        int i8 = this.c0;
        if (z5) {
            i8 += measuredHeight5;
            M = ol.M(8.0f);
        } else {
            M = ol.M(4.0f);
        }
        int i9 = M + i8;
        ac4 ac4Var = this.E;
        ac4Var.layout(0, i9, measuredWidth, ac4Var.getMeasuredHeight() + i9);
        boolean z6 = f > 0.0f && !this.I.isEmpty();
        ac4Var.setVisibility(z6 ? 0 : 4);
        if (z6) {
            m();
        }
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.G;
            if (i10 >= arrayList.size()) {
                break;
            }
            ((af0) arrayList.get(i10)).setAlpha(i10 < this.Q ? l(i10) ? 1.0f : 0.0f : f);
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
        af0[] af0VarArr = this.d;
        if (f > 0.0f) {
            int i12 = 0;
            while (i12 < this.Q) {
                af0VarArr[i12].setRoundRadius(Math.round(ol.V1(f, ol.M(8.0f), ol.M(10.0f))));
                i12++;
                f4 = f4;
            }
        }
        float f6 = f4;
        if (z2) {
            M2 = ol.M(11.0f);
        } else {
            M2 = (measuredWidth - ol.M(11.0f)) - (this.Q == 2 ? ol.M(100.0f) : ol.M(72.0f));
        }
        int M9 = ol.M(10.0f);
        int M10 = ol.M(72.0f);
        int D = op8.D(2.0f, ol.M(72.0f), 2);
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
                y = dn9.y(52.0f, i13, M2);
            }
            if (f > 0.0f && i13 < this.h0.length) {
                y = ol.S1(y, (j() + this.h0[i13]) - ac4Var.getScrollX(), f);
                f7 = ol.S1(f7, i9, f);
            }
            af0 af0Var2 = af0VarArr[i13];
            int round2 = Math.round(y);
            int round3 = Math.round(f7);
            af0Var2.layout(round2, round3, af0Var2.getMeasuredWidth() + round2, af0Var2.getMeasuredHeight() + round3);
            af0Var2.setAlpha(l(i13) ? 0.0f : f6);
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
            af0 af0Var3 = af0VarArr[i15];
            int right = af0Var3.getRight() - ol.M(4.0f);
            int bottom = af0Var3.getBottom() - ol.M(4.0f);
            textView2.layout(right - textView2.getMeasuredWidth(), bottom - ol.M(16.0f), right, bottom);
            textView2.setAlpha(f6 - q(f, 0.0f, 0.4f));
            i15++;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        int size = View.MeasureSpec.getSize(i);
        float f = this.T;
        int M2 = size - (this.M ? (this.Q == 2 ? ol.M(100.0f) : ol.M(72.0f)) + ol.M(40.0f) : ol.M(25.0f));
        int i3 = (size - i()) - ol.M(14.0f);
        TextView textView = this.h;
        int ceil = (int) Math.ceil(textView.getPaint().measureText(textView.getText().toString()));
        TextView textView2 = this.n;
        textView2.measure(0, 0);
        textView.measure(0, 0);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, (int) (ol.V1(f, ny6.x(Math.round(((((mka.R0 * 2.0f) + 13.0f) / 3.0f) * 16.0f) / 15.0f) + 12, M2, ceil), ((i3 - ceil) - (textView2.getVisibility() == 8 ? 0 : ol.M(10.0f) + textView2.getMeasuredWidth())) - ol.M(8.0f)) / ol.S1(0.8666667f, 1.0f, this.T))), TLObject.FLAG_31);
        TextView textView3 = this.f;
        textView3.measure(makeMeasureSpec, 0);
        this.b0 = ol.M(5.0f) + ol.M(10.0f) + Math.max(ol.M(Math.round(((((mka.R0 * 2.0f) + 13.0f) / 3.0f) * 16.0f) / 15.0f)), Math.max(textView.getMeasuredHeight(), Math.round(textView3.getMeasuredHeight() * 0.8666667f)));
        this.c0 = ol.M(4.0f) + ol.M(12.0f) + Math.max(ol.M(20.0f), Math.max(textView3.getMeasuredHeight(), Math.max(textView.getMeasuredHeight(), textView2.getMeasuredHeight())));
        int i4 = TLObject.FLAG_30;
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(M2, TLObject.FLAG_30);
        nm nmVar = this.r;
        nmVar.measure(makeMeasureSpec2, 0);
        int D = op8.D(2.0f, ol.M(72.0f), 2);
        this.W = Math.max(ol.M(11.0f) + nmVar.getMeasuredHeight() + this.b0, this.M ? ol.M(94.0f) : 0);
        int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30);
        nc4 nc4Var = this.y;
        nc4Var.measure(makeMeasureSpec3, 0);
        this.d0 = this.N ? nc4Var.getMeasuredHeight() : 0;
        Layout layout = nc4Var.getLayout();
        int lineBottom = (layout == null || layout.getLineCount() <= 10) ? this.d0 : layout.getLineBottom(9);
        this.e0 = lineBottom;
        boolean z = lineBottom < this.d0;
        int round = Math.round(ol.V1(this.U, lineBottom, r13));
        this.x.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(round, TLObject.FLAG_30));
        this.s.measure(0, 0);
        int round2 = z ? Math.round((1.0f - this.U) * (ol.M(4.0f) + Math.max(ol.M(20.0f), r6.getMeasuredHeight()))) : 0;
        ArrayList arrayList = this.I;
        int size2 = arrayList.size();
        if (this.h0.length != size2) {
            this.h0 = new int[size2];
            this.i0 = new int[size2];
        }
        if (size2 == 0) {
            this.f0 = 0;
        } else if (size2 == 1) {
            float c = c((t87) arrayList.get(0));
            float f2 = i3;
            float min = Math.min(f2 / c, Math.min(ol.M(420.0f), 1.25f * f2));
            this.i0[0] = (int) Math.min(f2, c * min);
            this.f0 = (int) Math.max(min, ol.M(120.0f));
        } else {
            float f3 = i3;
            this.f0 = (int) Math.min(ol.M(220.0f), 0.75f * f3);
            int i5 = 0;
            int i6 = 0;
            while (i5 < size2) {
                float c2 = c((t87) arrayList.get(i5));
                this.h0[i5] = i6;
                int[] iArr = this.i0;
                float f4 = this.f0;
                iArr[i5] = (int) Math.min(f3, Math.max(f4 * 0.5f, Math.min(f4 * 1.6f, f4 * c2)));
                i6 = dn9.w(4.0f, this.i0[i5], i6);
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
                M = ol.M(8.0f);
            } else {
                M = ol.M(4.0f);
            }
            i9 = M + i8 + this.f0;
        }
        this.a0 = ny6.e(12.0f, i9, ol.M(mka.R0 + 44));
        int M3 = ol.M(mka.R0 + 20);
        this.c.measure(View.MeasureSpec.makeMeasureSpec(M3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(M3, TLObject.FLAG_30));
        int i11 = 0;
        while (true) {
            af0[] af0VarArr = this.d;
            if (i11 >= af0VarArr.length) {
                break;
            }
            int i12 = this.Q;
            int M4 = i12 >= 3 ? D : i12 == 2 ? ol.M(48.0f) : ol.M(72.0f);
            int M5 = (this.Q < 3 || i11 <= 0) ? ol.M(72.0f) : D;
            if (i11 < this.Q) {
                if (i11 < this.i0.length && f > 0.0f) {
                    M4 = Math.round(ol.V1(f, M4, r8[i11]));
                    M5 = Math.round(ol.V1(f, M5, this.f0));
                }
            }
            af0VarArr[i11].measure(View.MeasureSpec.makeMeasureSpec(M4, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(M5, TLObject.FLAG_30));
            i11++;
        }
        for (TextView textView4 : this.e) {
            textView4.measure(View.MeasureSpec.makeMeasureSpec(this.Q == 2 ? ol.M(40.0f) : ol.M(64.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ol.M(16.0f), TLObject.FLAG_30));
        }
        setMeasuredDimension(size, Math.round(ol.V1(f, this.W, this.a0)));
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
    public final void r(t87 t87Var, ArrayList arrayList) {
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
        nc4 nc4Var;
        CharSequence m;
        CharSequence x;
        int i10;
        float f;
        int i11;
        int size2;
        TextView[] textViewArr;
        af0[] af0VarArr;
        int i12;
        int i13;
        ArrayList arrayList4;
        int size3;
        int size4;
        ArrayList arrayList5;
        int i14;
        ec4 ec4Var;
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
        this.K = t87Var;
        TLRPC.Message message = t87Var.k;
        long B0 = t87.B0(message);
        int i18 = this.a;
        TLObject M0 = B0 < 0 ? zg7.s1(i18).M0(Long.valueOf(-B0)) : zg7.s1(i18).X1(Long.valueOf(B0));
        oc0 oc0Var = new oc0((stb) null);
        if (M0 instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) M0;
            oc0Var.p(chat);
            str = chat.title;
            i = ne2.F(chat);
        } else if (M0 instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) M0;
            oc0Var.q(user);
            str = mhc.r(user);
            i = mhc.f(user);
        } else {
            str = "";
            i = 0;
        }
        stb stbVar = this.b;
        if (i < 7) {
            e = xtb.v0(xtb.r8[i], stbVar);
        } else {
            qg7 qg7Var = zg7.s1(i18).F3;
            pg7 d = qg7Var != null ? qg7Var.d(i) : null;
            e = d != null ? d.e(0, stbVar) : xtb.v0(xtb.r8[0], stbVar);
        }
        this.S = e;
        this.c.g(M0, oc0Var);
        ArrayList arrayList8 = t87Var.a2;
        if (arrayList8 == null || arrayList8.isEmpty() || (charSequence = ol.w1(str, arrayList8, stbVar)) == null) {
            charSequence = str;
        }
        TextView textView2 = this.f;
        textView2.setText(sx3.m(charSequence, textView2.getPaint().getFontMetricsInt(), false, null, 0));
        long j = message.date;
        long currentTimeMillis = (System.currentTimeMillis() / 1000) - j;
        String P = (currentTimeMillis < 3600 || currentTimeMillis >= 86400) ? pf6.P(j) : pf6.G((int) (currentTimeMillis / 3600), "ShortHoursAgo", new Object[0]);
        TextView textView3 = this.h;
        textView3.setText(P);
        int i19 = message.views;
        String S = i19 > 0 ? pf6.S(null, i19) : null;
        TextView textView4 = this.n;
        textView4.setText(S);
        textView4.setVisibility(message.views > 0 ? 0 : 8);
        boolean z2 = TextUtils.isEmpty(message.message) && message.rich_message == null;
        if (!z2 || message.media == null || t87Var.F3()) {
            i2 = -1;
        } else {
            TLRPC.MessageMedia messageMedia = t87Var.k.media;
            i2 = ((messageMedia instanceof TLRPC.TL_messageMediaPoll) || (messageMedia instanceof TLRPC.TL_messageMediaToDo) || (messageMedia instanceof TLRPC.TL_messageMediaGame) || (messageMedia instanceof TLRPC.TL_messageMediaInvoice)) ? xtb.o9 : (t87Var.D != 14 || (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) || (arrayList != null && arrayList.size() > 1)) ? xtb.p9 : xtb.o9;
        }
        if (!TextUtils.isEmpty(message.message)) {
            i3 = i18;
            z = z2;
            textView = textView3;
            charSequence2 = message.message;
        } else if (arrayList == null || arrayList.size() <= 1) {
            i3 = i18;
            z = z2;
            if (t87Var.D == 14) {
                textView = textView3;
                charSequence2 = z00.j("🎧 \u2068", t87Var.w1(true), " - ", t87Var.y1(true), "\u2069");
            } else {
                textView = textView3;
                charSequence2 = t87Var.v;
            }
        } else {
            int size5 = arrayList.size();
            i3 = i18;
            int i20 = 0;
            boolean z3 = false;
            while (i20 < size5) {
                Object obj = arrayList.get(i20);
                int i21 = i20 + 1;
                t87 t87Var2 = (t87) obj;
                boolean z4 = z2;
                z3 |= t87.K4(t87Var2.k) || t87Var2.g4();
                i20 = i21;
                z2 = z4;
            }
            z = z2;
            charSequence2 = pf6.G(arrayList.size(), z3 ? "Media" : "Photos", new Object[0]);
            textView = textView3;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence2 != null ? charSequence2 : "");
        boolean isEmpty2 = TextUtils.isEmpty(message.message);
        nm nmVar = this.r;
        if (!isEmpty2 && (arrayList7 = message.entities) != null && !arrayList7.isEmpty() && spannableStringBuilder.length() == message.message.length()) {
            t87.B5(spannableStringBuilder, message.entities, nmVar.getPaint().getFontMetricsInt(), false);
        }
        if (!z && t87Var.z != null) {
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
                    if (k((t87) obj2)) {
                        k = true;
                        break;
                    }
                }
            } else {
                k = k(t87Var);
            }
            if (!k) {
                i4 = 0;
                spannableStringBuilder.insert(0, (CharSequence) (t87.K4(t87Var.k) ? "📹 " : t87.Q4(t87Var.k) ? "🎤 " : t87Var.I3() ? "🎧 " : t87.R3(t87Var.k) ? "🖼 " : "📎 "));
                px3[] px3VarArr = (px3[]) spannableStringBuilder.getSpans(i4, spannableStringBuilder.length(), px3.class);
                for (px3 px3Var : px3VarArr) {
                    spannableStringBuilder.removeSpan(px3Var);
                }
                for (i5 = 0; i5 < spannableStringBuilder.length(); i5++) {
                    if (spannableStringBuilder.charAt(i5) == '\n') {
                        spannableStringBuilder.replace(i5, i5 + 1, (CharSequence) " ");
                    }
                }
                if (!TextUtils.isEmpty(message.message)) {
                    t87.b(spannableStringBuilder, message.entities, false, true, false, false, 0);
                }
                Object[] spans = spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), Object.class);
                length = spans.length;
                i6 = 0;
                while (i6 < length) {
                    Object obj3 = spans[i6];
                    if ((obj3 instanceof ClickableSpan) || (obj3 instanceof fec) || (obj3 instanceof TypefaceSpan) || (obj3 instanceof zl2) || (obj3 instanceof vl2) || (obj3 instanceof a79) || (obj3 instanceof ParagraphStyle)) {
                        objArr = spans;
                        i16 = length;
                        i17 = i6;
                        str2 = str;
                        spannableStringBuilder.removeSpan(obj3);
                    } else {
                        if (obj3 instanceof zdc) {
                            objArr = spans;
                        } else {
                            if (obj3 instanceof StyleSpan) {
                                objArr = spans;
                            } else {
                                objArr = spans;
                            }
                            if (obj3 instanceof qsb) {
                                psb psbVar = ((qsb) obj3).b;
                                i16 = length;
                                if (psbVar.b() == ol.o()) {
                                    int spanStart = spannableStringBuilder.getSpanStart(obj3);
                                    int spanEnd = spannableStringBuilder.getSpanEnd(obj3);
                                    i17 = i6;
                                    int spanFlags = spannableStringBuilder.getSpanFlags(obj3);
                                    str2 = str;
                                    psb psbVar2 = new psb(psbVar);
                                    psbVar2.a &= -2;
                                    spannableStringBuilder.removeSpan(obj3);
                                    if (psbVar2.a != 0) {
                                        spannableStringBuilder.setSpan(new qsb(psbVar2, 0), spanStart, spanEnd, spanFlags);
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
                    spannableStringBuilder.setSpan(new ar4(i2, stbVar), 0, spannableStringBuilder.length(), 33);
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
                    w12 = ol.w1(spannableStringBuilder, arrayList8, stbVar);
                    if (w12 != 0) {
                        spannableStringBuilder = w12;
                    }
                }
                nmVar.setText(x(p() != 15 ? Math.max(ol.M(1.0f), (int) (ol.M(19.0f) - nmVar.getPaint().getFontSpacing())) : ol.M(1.0f), nmVar.getPaint(), sx3.m(spannableStringBuilder, nmVar.getPaint().getFontMetricsInt(), false, null, 0)));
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
                            t87 t87Var3 = (t87) obj4;
                            if (k(t87Var3)) {
                                arrayList3.add(t87Var3);
                            }
                        }
                        if (!TextUtils.isEmpty(message.message)) {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(message.message);
                            t87.b(spannableStringBuilder2, message.entities, false, true, false, false, 0);
                            charSequence3 = spannableStringBuilder2;
                        } else if (!z || arrayList3.isEmpty()) {
                            charSequence3 = t87Var.v;
                            if (i2 >= 0 && !TextUtils.isEmpty(charSequence3)) {
                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(charSequence3);
                                spannableStringBuilder3.setSpan(new ar4(i2, stbVar), 0, spannableStringBuilder3.length(), 33);
                                charSequence3 = spannableStringBuilder3;
                            }
                        } else {
                            charSequence3 = null;
                        }
                        isEmpty = TextUtils.isEmpty(charSequence3);
                        this.N = !isEmpty;
                        if (!isEmpty && arrayList8 != null && !arrayList8.isEmpty() && (w1 = ol.w1(charSequence3, arrayList8, stbVar)) != null) {
                            charSequence3 = w1;
                        }
                        boolean z5 = this.N;
                        nc4Var = this.y;
                        m = z5 ? sx3.m(charSequence3, nc4Var.getPaint().getFontMetricsInt(), false, null, 0) : null;
                        if (this.N && !TextUtils.isEmpty(message.message) && (arrayList6 = message.entities) != null && !arrayList6.isEmpty() && m.length() == message.message.length()) {
                            m = t87.B5(m, message.entities, nc4Var.getPaint().getFontMetricsInt(), false);
                        }
                        nc4Var.setAccentColor(this.S);
                        x = this.N ? x(ol.M(1.0f), nc4Var.getPaint(), new SpannableStringBuilder(m)) : null;
                        boolean z6 = !message.noforwards || zg7.s1(i3).D2(B0);
                        nc4Var.T = false;
                        nc4Var.U = false;
                        nc4Var.b0 = 0;
                        if (x == null) {
                            nc4Var.a0 = null;
                            nc4Var.setText((CharSequence) null);
                            f = 1.0f;
                            i10 = 2;
                        } else {
                            SpannableStringBuilder spannableStringBuilder4 = x instanceof SpannableStringBuilder ? (SpannableStringBuilder) x : new SpannableStringBuilder(x);
                            for (zl2 zl2Var : (zl2[]) spannableStringBuilder4.getSpans(0, spannableStringBuilder4.length(), zl2.class)) {
                                int spanStart2 = spannableStringBuilder4.getSpanStart(zl2Var);
                                int spanEnd2 = spannableStringBuilder4.getSpanEnd(zl2Var);
                                if (spanStart2 >= 0 && spanEnd2 > spanStart2) {
                                    spannableStringBuilder4.setSpan(new jc4(zl2Var, spanStart2 == 0, spanEnd2 >= spannableStringBuilder4.length() || spanEnd2 + 1 >= spannableStringBuilder4.length(), z6, nc4Var.getPaint()), spanStart2, spanEnd2, 33);
                                }
                            }
                            i10 = 2;
                            boolean z7 = false;
                            b79[] b79VarArr = (b79[]) spannableStringBuilder4.getSpans(0, spannableStringBuilder4.length(), b79.class);
                            int length2 = b79VarArr.length;
                            int i24 = 0;
                            while (i24 < length2) {
                                b79 b79Var = b79VarArr[i24];
                                int spanStart3 = spannableStringBuilder4.getSpanStart(b79Var);
                                int spanEnd3 = spannableStringBuilder4.getSpanEnd(b79Var);
                                if (spanStart3 >= 0 && spanEnd3 > spanStart3) {
                                    b79Var.b = z7;
                                    spannableStringBuilder4.setSpan(new mc4(ol.M(mka.R0 - 2)), spanStart3, spanEnd3, 33);
                                }
                                i24++;
                                z7 = false;
                            }
                            nc4Var.a0 = spannableStringBuilder4;
                            nc4Var.e(spannableStringBuilder4);
                            nc4Var.requestLayout();
                            f = 1.0f;
                        }
                        nc4Var.setAlpha(f);
                        this.Q = 0;
                        i11 = 0;
                        while (true) {
                            size2 = arrayList2.size();
                            textViewArr = this.e;
                            af0VarArr = this.d;
                            if (i11 >= size2 || (i15 = this.Q) >= af0VarArr.length) {
                                break;
                            }
                            af0 af0Var = af0VarArr[i15];
                            af0Var.setImageDrawable(null);
                            if (s(af0Var, (t87) arrayList2.get(i11), ol.M(72.0f), true, "72_72", false)) {
                                int i25 = this.Q;
                                if (i25 < textViewArr.length) {
                                    textViewArr[i25].setText(w((t87) arrayList2.get(i11)));
                                }
                                this.Q++;
                            }
                            i11++;
                        }
                        this.M = this.Q > 0;
                        i12 = 0;
                        while (i12 < af0VarArr.length) {
                            af0VarArr[i12].setVisibility(i12 < this.Q ? 0 : 8);
                            if (i12 >= this.Q) {
                                af0VarArr[i12].setImageDrawable(null);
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
                            dc4 dc4Var = new dc4(getContext());
                            dc4Var.setRoundRadius(ol.M(10.0f));
                            dc4Var.getImageReceiver().l1 = (byte) 2;
                            dc4Var.getImageReceiver().h1 = new yb4(this);
                            dc4Var.setTag(Integer.valueOf(arrayList4.size()));
                            arrayList4.add(dc4Var);
                            gd gdVar = this.F;
                            gdVar.addView(dc4Var);
                            bc4 h = h(getContext());
                            h.setTag(Integer.valueOf(arrayList5.size()));
                            arrayList5.add(h);
                            gdVar.addView(h);
                        }
                        i14 = 0;
                        while (i14 < arrayList4.size()) {
                            af0 af0Var2 = (af0) arrayList4.get(i14);
                            TextView textView6 = (TextView) arrayList5.get(i14);
                            af0Var2.setImageDrawable(null);
                            boolean z9 = i14 < arrayList3.size();
                            af0Var2.setVisibility(z9 ? 0 : 8);
                            String w = z9 ? w((t87) arrayList3.get(i14)) : null;
                            bc4 bc4Var = (bc4) textView6;
                            if (bc4Var.a) {
                                bc4Var.a = false;
                                bc4Var.setCompoundDrawables(null, null, null, null);
                            }
                            textView6.setText(w);
                            textView6.setVisibility(TextUtils.isEmpty(w) ? 8 : 0);
                            dc4 dc4Var2 = (dc4) af0Var2;
                            boolean z10 = z9 && t87.K4(((t87) arrayList3.get(i14)).k) && !d((t87) arrayList3.get(i14));
                            if (dc4Var2.H != z10) {
                                dc4Var2.H = z10;
                                dc4Var2.invalidate();
                            }
                            i14++;
                        }
                        ol.r(this.o0);
                        setContentDescription(str3 + ", " + ((Object) textView.getText()) + ", " + ((Object) nmVar.getText()));
                        ec4Var = this.J;
                        if (ec4Var != null) {
                            tq7 tq7Var = (tq7) ec4Var;
                            xq7 xq7Var = tq7Var.v3;
                            vq7 vq7Var = (vq7) xq7Var.W.get(xq7.a1(tq7Var.n3, t87Var));
                            if (vq7Var == null) {
                                vq7Var = xq7Var.V;
                            }
                            this.T = Math.max(0.0f, Math.min(1.0f, vq7Var.a));
                            tq7 tq7Var2 = (tq7) this.J;
                            vq7 vq7Var2 = (vq7) tq7Var2.v3.X.get(xq7.a1(tq7Var2.n3, t87Var));
                            this.U = Math.max(0.0f, Math.min(1.0f, vq7Var2 != null ? vq7Var2.a : 0.0f));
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
                arrayList2.add(t87Var);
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
                nc4Var = this.y;
                if (z52) {
                }
                if (this.N) {
                    m = t87.B5(m, message.entities, nc4Var.getPaint().getFontMetricsInt(), false);
                }
                nc4Var.setAccentColor(this.S);
                if (this.N) {
                }
                if (message.noforwards) {
                }
                nc4Var.T = false;
                nc4Var.U = false;
                nc4Var.b0 = 0;
                if (x == null) {
                }
                nc4Var.setAlpha(f);
                this.Q = 0;
                i11 = 0;
                while (true) {
                    size2 = arrayList2.size();
                    textViewArr = this.e;
                    af0VarArr = this.d;
                    if (i11 >= size2) {
                        break;
                    } else {
                        break;
                    }
                    i11++;
                }
                this.M = this.Q > 0;
                i12 = 0;
                while (i12 < af0VarArr.length) {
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
                    dc4 dc4Var3 = new dc4(getContext());
                    dc4Var3.setRoundRadius(ol.M(10.0f));
                    dc4Var3.getImageReceiver().l1 = (byte) 2;
                    dc4Var3.getImageReceiver().h1 = new yb4(this);
                    dc4Var3.setTag(Integer.valueOf(arrayList4.size()));
                    arrayList4.add(dc4Var3);
                    gd gdVar2 = this.F;
                    gdVar2.addView(dc4Var3);
                    bc4 h2 = h(getContext());
                    h2.setTag(Integer.valueOf(arrayList5.size()));
                    arrayList5.add(h2);
                    gdVar2.addView(h2);
                }
                i14 = 0;
                while (i14 < arrayList4.size()) {
                }
                ol.r(this.o0);
                setContentDescription(str3 + ", " + ((Object) textView.getText()) + ", " + ((Object) nmVar.getText()));
                ec4Var = this.J;
                if (ec4Var != null) {
                }
                if (this.T > 0.0f) {
                }
                requestLayout();
            }
        }
        i4 = 0;
        px3[] px3VarArr2 = (px3[]) spannableStringBuilder.getSpans(i4, spannableStringBuilder.length(), px3.class);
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
            w12 = ol.w1(spannableStringBuilder, arrayList8, stbVar);
            if (w12 != 0) {
            }
        }
        nmVar.setText(x(p() != 15 ? Math.max(ol.M(1.0f), (int) (ol.M(19.0f) - nmVar.getPaint().getFontSpacing())) : ol.M(1.0f), nmVar.getPaint(), sx3.m(spannableStringBuilder, nmVar.getPaint().getFontMetricsInt(), false, null, 0)));
        this.V = 1.0f;
        if (arrayList == null) {
        }
        arrayList2 = new ArrayList(i8);
        arrayList2.add(t87Var);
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
        nc4Var = this.y;
        if (z522) {
        }
        if (this.N) {
        }
        nc4Var.setAccentColor(this.S);
        if (this.N) {
        }
        if (message.noforwards) {
        }
        nc4Var.T = false;
        nc4Var.U = false;
        nc4Var.b0 = 0;
        if (x == null) {
        }
        nc4Var.setAlpha(f);
        this.Q = 0;
        i11 = 0;
        while (true) {
            size2 = arrayList2.size();
            textViewArr = this.e;
            af0VarArr = this.d;
            if (i11 >= size2) {
            }
            i11++;
        }
        this.M = this.Q > 0;
        i12 = 0;
        while (i12 < af0VarArr.length) {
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
            dc4 dc4Var32 = new dc4(getContext());
            dc4Var32.setRoundRadius(ol.M(10.0f));
            dc4Var32.getImageReceiver().l1 = (byte) 2;
            dc4Var32.getImageReceiver().h1 = new yb4(this);
            dc4Var32.setTag(Integer.valueOf(arrayList4.size()));
            arrayList4.add(dc4Var32);
            gd gdVar22 = this.F;
            gdVar22.addView(dc4Var32);
            bc4 h22 = h(getContext());
            h22.setTag(Integer.valueOf(arrayList5.size()));
            arrayList5.add(h22);
            gdVar22.addView(h22);
        }
        i14 = 0;
        while (i14 < arrayList4.size()) {
        }
        ol.r(this.o0);
        setContentDescription(str32 + ", " + ((Object) textView.getText()) + ", " + ((Object) nmVar.getText()));
        ec4Var = this.J;
        if (ec4Var != null) {
        }
        if (this.T > 0.0f) {
        }
        requestLayout();
    }

    public void setHost(ec4 ec4Var) {
        this.J = ec4Var;
    }

    public void setMessage(t87 t87Var) {
        r(t87Var, null);
    }

    @Override // by5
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
        vub.X(textView, i2, this.b);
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
        t87 t87Var;
        ec4 ec4Var = this.J;
        if (ec4Var == null || (t87Var = this.K) == null) {
            return;
        }
        tq7 tq7Var = (tq7) ec4Var;
        xq7 xq7Var = tq7Var.v3;
        vq7 vq7Var = (vq7) xq7Var.W.get(xq7.a1(tq7Var.n3, t87Var));
        if (vq7Var == null) {
            vq7Var = xq7Var.V;
        }
        float f = vq7Var.a;
        tq7 tq7Var2 = (tq7) this.J;
        vq7 vq7Var2 = (vq7) tq7Var2.v3.X.get(xq7.a1(tq7Var2.n3, this.K));
        float f2 = vq7Var2 != null ? vq7Var2.a : 0.0f;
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
                if (t87.K4(((t87) arrayList.get(i)).k)) {
                    ImageReceiver imageReceiver = ((af0) arrayList2.get(i)).getImageReceiver();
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
        xb4 xb4Var = this.o0;
        ol.r(xb4Var);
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
                if (t87.K4(((t87) arrayList.get(i2)).k)) {
                    sm m = ((af0) arrayList2.get(i2)).getImageReceiver().m();
                    if (m != null && (i = m.d[4]) > 0) {
                        int max = Math.max(0, (i - m.o()) / 1000);
                        bc4 bc4Var = (bc4) this.H.get(i2);
                        String h0 = ol.h0(max, false, false);
                        if (!bc4Var.a) {
                            bc4Var.a = true;
                            Drawable mutate = bc4Var.getContext().getResources().getDrawable(R.drawable.video_muted).mutate();
                            mutate.setBounds(0, 0, ol.M(14.0f), ol.M(14.0f));
                            bc4Var.setCompoundDrawablePadding(ol.M(2.0f));
                            bc4Var.setCompoundDrawables(mutate, null, null, null);
                        }
                        if (!TextUtils.equals(bc4Var.getText(), h0)) {
                            bc4Var.b = bc4Var.getWidth() > 0 && (bc4Var.getPaint().measureText(h0) + ((float) bc4Var.getCompoundPaddingLeft())) + ((float) bc4Var.getCompoundPaddingRight()) <= ((float) bc4Var.getWidth());
                            bc4Var.setText(h0);
                            bc4Var.b = false;
                        }
                    }
                    z = true;
                }
                i2++;
            }
            if (z) {
                ol.e3(xb4Var, 250L);
            }
        }
    }
}
