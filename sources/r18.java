// default package

import android.app.Activity;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.RectF;
import android.net.Uri;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.URLSpan;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_contacts_resolvePhone;
import org.telegram.tlgen.TLMethod_payments_getBankCardData;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class r18 {
    public final c18 a;
    public final h8c b;
    public final xs6 c;
    public xv1 d;

    public r18(c18 c18Var, h8c h8cVar, xs6 xs6Var) {
        this.a = c18Var;
        this.b = h8cVar;
        this.c = xs6Var;
    }

    public final pq7 a() {
        return pq7.v1(this.a.getCurrentAccount());
    }

    public final void b(fi7 fi7Var, ktc ktcVar) {
        if (fi7Var != null) {
            TLRPC.Message message = fi7Var.k;
            if (message != null && message.noforwards) {
                return;
            }
            pq7 a = a();
            if (a.p2(a.N0(Long.valueOf(-fi7.E0(fi7Var.k))))) {
                return;
            }
        }
        ktcVar.a();
        d61.b0(this.a).i(xo6.M0(2131743640, null)).j();
    }

    public final boolean c(fi7 fi7Var, CharacterStyle characterStyle) {
        if (characterStyle instanceof ClickableSpan) {
            return ((x08) this.c.b).Y1(fi7Var, (ClickableSpan) characterStyle);
        }
        return false;
    }

    public final xv1 d(vj6 vj6Var, CharacterStyle characterStyle) {
        xv1 xv1Var = this.d;
        if (xv1Var != null) {
            xv1Var.a(true);
            this.d = null;
        }
        if (vj6Var == null || characterStyle == null) {
            return null;
        }
        xv1 xv1Var2 = new xv1(vj6Var, characterStyle);
        this.d = xv1Var2;
        return xv1Var2;
    }

    public final qca e(g76 g76Var) {
        qca qcaVar = new qca(this.a.getParentActivity(), this.b);
        g76Var.p = new fp1(qcaVar, (byte) 0);
        return qcaVar;
    }

    public final void f(vj6 vj6Var, fi7 fi7Var, ArrayList arrayList, CharacterStyle characterStyle, boolean z) {
        if (characterStyle != null) {
            e eVar = this.a;
            if (eVar.getParentActivity() != null) {
                if (characterStyle instanceof ktc) {
                    b(fi7Var, (ktc) characterStyle);
                    return;
                }
                if (characterStyle instanceof otc) {
                    TLRPC.User a2 = a().a2(Utilities.A(((otc) characterStyle).getURL()));
                    if (a2 != null) {
                        a().N3(a2, null, eVar, 0);
                        return;
                    }
                    return;
                }
                if (characterStyle instanceof lx4) {
                    lx4 lx4Var = (lx4) characterStyle;
                    j(vj6Var, fi7Var, arrayList, lx4Var, lx4Var.b);
                    return;
                }
                if (!(characterStyle instanceof ltc)) {
                    if (!(characterStyle instanceof URLSpan)) {
                        if (characterStyle instanceof ClickableSpan) {
                            ((ClickableSpan) characterStyle).onClick(vj6Var);
                            return;
                        }
                        return;
                    }
                    String url = ((URLSpan) characterStyle).getURL();
                    if (url != null) {
                        if (url.startsWith("tel:")) {
                            l(vj6Var, characterStyle, url.substring(4));
                            return;
                        }
                        if (!url.matches("(?i)^(https?://)?(t\\.me|telegram\\.me|telegram\\.dog)/getpremium([/?#].*)?$")) {
                            g(url, characterStyle, vj6Var, m31.A(url) ? false : !z && (((characterStyle instanceof ntc) && !url.startsWith("mailto:")) || cn.H3(url)));
                            return;
                        }
                        Activity parentActivity = eVar.getParentActivity();
                        if (!url.contains("://")) {
                            url = "https://".concat(url);
                        }
                        m31.u(parentActivity, url);
                        return;
                    }
                    return;
                }
                String url2 = ((ltc) characterStyle).getURL();
                if (url2 != null) {
                    if (url2.startsWith("tel:")) {
                        l(vj6Var, characterStyle, url2.substring(4));
                        return;
                    }
                    if (url2.startsWith("tonaddress:")) {
                        m(vj6Var, characterStyle, url2.substring(11));
                        return;
                    }
                    if (url2.startsWith("card:")) {
                        i(vj6Var, characterStyle, url2.substring(5));
                        return;
                    }
                    if (url2.startsWith("/") || url2.startsWith(MediaStreamTrack.VIDEO_TRACK_KIND) || url2.startsWith(MediaStreamTrack.AUDIO_TRACK_KIND)) {
                        return;
                    }
                    String c = m31.c(url2);
                    if (c != null) {
                        String lowerCase = c.toLowerCase();
                        if (url2.startsWith("@")) {
                            a().M3(lowerCase, eVar, 0, d(vj6Var, characterStyle));
                            return;
                        } else {
                            g(url2, characterStyle, vj6Var, false);
                            return;
                        }
                    }
                    if (url2.startsWith("#") || url2.startsWith("$")) {
                        eVar.presentFragment(new fr5(url2, this.b));
                    } else {
                        g(url2, characterStyle, vj6Var, false);
                    }
                }
            }
        }
    }

    public final void g(String str, CharacterStyle characterStyle, vj6 vj6Var, boolean z) {
        c7c c7cVar;
        c18 c18Var = this.a;
        if (z || cn.H3(str)) {
            el.o0(c18Var, str, true, true, true, (!(characterStyle instanceof ntc) || (c7cVar = ((ntc) characterStyle).a) == null || (c7cVar.a & 1024) == 0) ? false : true, d(vj6Var, characterStyle), null, this.b);
        } else {
            m31.s(c18Var.getParentActivity(), Uri.parse(str), true, true, d(vj6Var, characterStyle));
        }
    }

    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v5 */
    public final void h(qca qcaVar, g76 g76Var, vj6 vj6Var, CharacterStyle characterStyle, SpannableString spannableString) {
        Layout layout;
        RectF rectF;
        Layout layout2;
        ?? r13;
        qcaVar.e(g76Var);
        int u0 = l8c.u0(l8c.X5, this.b);
        if (characterStyle != null && (layout = vj6Var.getLayout()) != null && (layout.getText() instanceof Spanned)) {
            int spanStart = ((Spanned) layout.getText()).getSpanStart(characterStyle);
            int spanEnd = ((Spanned) layout.getText()).getSpanEnd(characterStyle);
            if (spanStart >= 0 && spanEnd > spanStart) {
                float totalPaddingLeft = vj6Var.getTotalPaddingLeft() - vj6Var.getScrollX();
                float totalPaddingTop = vj6Var.getTotalPaddingTop() - vj6Var.getScrollY();
                if (spannableString != null) {
                    int lineForOffset = layout.getLineForOffset(spanStart);
                    totalPaddingTop += layout.getLineTop(lineForOffset);
                    float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
                    float lineWidth = layout.getLineWidth(lineForOffset);
                    lj6 lj6Var = new lj6(true);
                    lj6Var.d(layout, spanStart, 0.0f);
                    layout.getSelectionPath(spanStart, spanEnd, lj6Var);
                    RectF rectF2 = new RectF();
                    lj6Var.computeBounds(rectF2, true);
                    Layout u5 = fi7.u5(spannableString, layout.getPaint(), layout.getWidth(), 0.0f, false);
                    int length = spannableString.length();
                    float width = u5.getWidth();
                    float f = 0.0f;
                    for (int i = 0; i < u5.getLineCount(); i++) {
                        width = Math.min(width, u5.getLineLeft(i));
                        f = Math.max(f, u5.getLineRight(i));
                    }
                    totalPaddingLeft += Math.max(0.0f, Math.min(primaryHorizontal, lineWidth - Math.max(0.0f, f - width)));
                    rectF = rectF2;
                    spanEnd = length;
                    spanStart = 0;
                    layout2 = u5;
                } else {
                    rectF = null;
                    layout2 = layout;
                }
                Paint paint = new Paint(1);
                paint.setColor(u0);
                paint.setPathEffect(new CornerPathEffect(cn.M(5.0f)));
                lj6 lj6Var2 = new lj6(true);
                lj6Var2.c = true;
                lj6Var2.d(layout2, spanStart, 0.0f);
                layout2.getSelectionPath(spanStart, spanEnd, lj6Var2);
                lj6Var2.a();
                RectF rectF3 = new RectF();
                lj6Var2.computeBounds(rectF3, true);
                TextPaint textPaint = new TextPaint(layout2.getPaint());
                textPaint.set(layout2.getPaint());
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(co.cloneSpans(layout2.getText(), -1, textPaint.getFontMetricsInt()));
                if (spanStart > 0) {
                    r13 = 0;
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(0), 0, spanStart, 33);
                } else {
                    r13 = 0;
                }
                if (spanEnd < spannableStringBuilder.length()) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan((int) r13), spanEnd, spannableStringBuilder.length(), 33);
                }
                StaticLayout u52 = spannableString != null ? fi7.u5(spannableStringBuilder, textPaint, layout2.getWidth(), 0.0f, r13) : StaticLayout.Builder.obtain(spannableStringBuilder, r13, spannableStringBuilder.length(), textPaint, Math.max(1, layout2.getWidth())).setAlignment(layout2.getAlignment()).setLineSpacing(vj6Var.getLineSpacingExtra(), vj6Var.getLineSpacingMultiplier()).setIncludePad(vj6Var.getIncludeFontPadding()).setBreakStrategy(vj6Var.getBreakStrategy()).setHyphenationFrequency(vj6Var.getHyphenationFrequency()).build();
                int[] iArr = new int[2];
                vj6Var.getLocationOnScreen(iArr);
                qcaVar.I = new oca(lj6Var2, new int[]{iArr[0] + ((int) totalPaddingLeft), iArr[1] + ((int) totalPaddingTop)}, paint, u52);
                int M = (int) ((cn.M(5.0f) / 2.0f) + iArr[0] + totalPaddingLeft + rectF3.left);
                int i2 = (int) (iArr[1] + totalPaddingTop + rectF3.top);
                qcaVar.I.setBounds(M, i2, ((int) rectF3.width()) + M, ((int) rectF3.height()) + i2);
                if (spannableString != null) {
                    float f2 = M;
                    float width2 = rectF3.width() + f2;
                    Point point = cn.q;
                    if (width2 > point.x - cn.M(8.0f)) {
                        qcaVar.L -= (rectF3.width() + f2) - (point.x - cn.M(8.0f));
                    }
                    float f3 = i2;
                    if (rectF3.height() + f3 > ((point.y - cn.m) - cn.n) - cn.M(8.0f)) {
                        qcaVar.M -= (rectF3.height() + f3) - (((point.y - cn.m) - cn.n) - cn.M(8.0f));
                    }
                    if (rectF != null) {
                        qcaVar.N = rectF.width() / rectF3.width();
                        qcaVar.O = rectF.height() / rectF3.height();
                    }
                }
            }
        }
        this.a.showDialog(qcaVar);
    }

    public final void i(vj6 vj6Var, CharacterStyle characterStyle, String str) {
        xv1 d = d(vj6Var, characterStyle);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.a.getCurrentAccount());
        TLMethod_payments_getBankCardData tLMethod_payments_getBankCardData = new TLMethod_payments_getBankCardData();
        tLMethod_payments_getBankCardData.number = str;
        d.b = new zx2(connectionsManager, connectionsManager.sendRequest(tLMethod_payments_getBankCardData, new hq0((Object) this, (Object) d, (Object) vj6Var, (Object) str, (Object) characterStyle, (byte) 11), null, null, 0, a().x3, 1, true), (byte) 4);
        d.d();
    }

    public final void j(vj6 vj6Var, fi7 fi7Var, ArrayList arrayList, CharacterStyle characterStyle, TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate) {
        if (tL_messageEntityFormattedDate == null || fi7Var == null) {
            return;
        }
        ArrayList arrayList2 = (arrayList == null || arrayList.isEmpty()) ? new ArrayList(Collections.singletonList(fi7Var)) : arrayList;
        c18 c18Var = this.a;
        long e = hwc.h(c18Var.getCurrentAccount()).e();
        String A = xo6.A(tL_messageEntityFormattedDate, System.currentTimeMillis(), Locale.getDefault(), true);
        g76 L = g76.L(c18Var, vj6Var);
        qca e2 = e(L);
        L.b(R.drawable.msg_copy, xo6.M0(2131745893, null), new o18(this, e2, A, (byte) 3), false);
        L.b(R.drawable.msg_calendar2, xo6.M0(2131745894, null), new gm7((Object) this, (Object) L, (Object) fi7Var, A, (TLObject) tL_messageEntityFormattedDate, (Object) e2, (byte) 24), false);
        L.b(R.drawable.msg_notifications, xo6.M0(2131745892, null), new op1((Object) this, (Object) L, e, (Object) tL_messageEntityFormattedDate, (Object) arrayList2, (Object) e2, (byte) 3), false);
        SpannableString spannableString = new SpannableString(A);
        spannableString.setSpan(characterStyle, 0, spannableString.length(), 33);
        h(e2, L, vj6Var, characterStyle, spannableString);
    }

    public final void k(vj6 vj6Var, fi7 fi7Var, ArrayList arrayList, CharacterStyle characterStyle, final String str) {
        vn7 vn7Var;
        boolean z;
        CharacterStyle characterStyle2;
        boolean z2;
        final vn7 vn7Var2;
        final Activity activity;
        c18 c18Var;
        int i;
        SpannableString spannableString;
        vj6 vj6Var2;
        r18 r18Var;
        SpannableString spannableString2;
        CharacterStyle characterStyle3;
        g76 g76Var;
        qca qcaVar;
        SpannableString spannableString3;
        c18 c18Var2 = this.a;
        Activity parentActivity = c18Var2.getParentActivity();
        vn7 vn7Var3 = new vn7(this, fi7Var, characterStyle, (byte) 22);
        g76 L = g76.L(c18Var2, vj6Var);
        qca e = e(L);
        boolean g = m31.g(Uri.parse(str), false, null);
        boolean W2 = a().W2(str);
        if (!W2 || g) {
            vn7Var = vn7Var3;
            z = false;
        } else {
            vn7Var = vn7Var3;
            z = true;
        }
        boolean z3 = str.startsWith("#") || str.startsWith("$");
        boolean startsWith = str.startsWith("mailto:");
        if (startsWith) {
            characterStyle2 = characterStyle;
            z2 = z;
            vn7Var2 = vn7Var;
            activity = parentActivity;
            c18Var = c18Var2;
            i = R.drawable.msg_openin;
        } else {
            int i2 = (!z || z3) ? R.drawable.msg_openin : R.drawable.menu_website;
            String M0 = xo6.M0((!z || z3) ? 2131747379 : 2131747353, null);
            boolean z4 = z3;
            characterStyle2 = characterStyle;
            c18Var = c18Var2;
            i = R.drawable.msg_openin;
            tm7 tm7Var = new tm7(this, z, z4, vn7Var, parentActivity, str, fi7Var, characterStyle2, vj6Var, arrayList);
            z2 = z;
            z3 = z4;
            vn7Var2 = vn7Var;
            activity = parentActivity;
            L.b(i2, M0, tm7Var, false);
        }
        if ((z2 && !z3) || startsWith) {
            final byte b = 0;
            L.b(i, xo6.M0(2131747355, null), new Runnable(this) { // from class: q18
                public final /* synthetic */ r18 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b) {
                        case 0:
                            r18 r18Var2 = this.b;
                            boolean U2 = r18Var2.a().U2(true);
                            vn7 vn7Var4 = vn7Var2;
                            Activity activity2 = activity;
                            String str2 = str;
                            if (!U2) {
                                el.l0(activity2, r18Var2.b, str2, true, new jx0((Object) r18Var2, str2, (Object) vn7Var4, (Object) activity2, (byte) 13));
                                break;
                            } else {
                                vn7Var4.run();
                                m31.o(activity2, str2, false, null);
                                break;
                            }
                        default:
                            r18 r18Var3 = this.b;
                            boolean U22 = r18Var3.a().U2(false);
                            vn7 vn7Var5 = vn7Var2;
                            String str3 = str;
                            if (!U22) {
                                h8c h8cVar = r18Var3.b;
                                Activity activity3 = activity;
                                el.l0(activity3, h8cVar, str3, false, new o(r18Var3, str3, vn7Var5, activity3));
                                break;
                            } else {
                                vn7Var5.run();
                                m31.p(str3);
                                break;
                            }
                    }
                }
            }, false);
        } else if (!startsWith && !z3 && !g && !W2) {
            final byte b2 = 1;
            L.b(R.drawable.menu_website, xo6.M0(2131747353, null), new Runnable(this) { // from class: q18
                public final /* synthetic */ r18 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b2) {
                        case 0:
                            r18 r18Var2 = this.b;
                            boolean U2 = r18Var2.a().U2(true);
                            vn7 vn7Var4 = vn7Var2;
                            Activity activity2 = activity;
                            String str2 = str;
                            if (!U2) {
                                el.l0(activity2, r18Var2.b, str2, true, new jx0((Object) r18Var2, str2, (Object) vn7Var4, (Object) activity2, (byte) 13));
                                break;
                            } else {
                                vn7Var4.run();
                                m31.o(activity2, str2, false, null);
                                break;
                            }
                        default:
                            r18 r18Var3 = this.b;
                            boolean U22 = r18Var3.a().U2(false);
                            vn7 vn7Var5 = vn7Var2;
                            String str3 = str;
                            if (!U22) {
                                h8c h8cVar = r18Var3.b;
                                Activity activity3 = activity;
                                el.l0(activity3, h8cVar, str3, false, new o(r18Var3, str3, vn7Var5, activity3));
                                break;
                            } else {
                                vn7Var5.run();
                                m31.p(str3);
                                break;
                            }
                    }
                }
            }, false);
        }
        boolean z5 = z3;
        L.b(R.drawable.msg_copy, xo6.M0(z3 ? 2131751686 : startsWith ? 2131751684 : 2131751685, null), new fd1((Object) this, startsWith, str, z5, (byte) 4), false);
        byte b3 = 7;
        if (!W2 || z5 || startsWith || str.startsWith("tg:") || !(c18Var.getFragmentView() instanceof FrameLayout)) {
            spannableString = null;
        } else {
            spannableString = null;
            L.b(R.drawable.outline_saved_24, xo6.M0(2131742284, null), new m18(this, str, b3), false);
        }
        if (startsWith) {
            spannableString3 = new SpannableString(str.substring(7));
            spannableString3.setSpan(characterStyle2, 0, spannableString3.length(), 33);
        } else {
            if (!(characterStyle2 instanceof ntc)) {
                vj6Var2 = vj6Var;
                r18Var = this;
                spannableString2 = spannableString;
                characterStyle3 = characterStyle2;
                g76Var = L;
                qcaVar = e;
                r18Var.h(qcaVar, g76Var, vj6Var2, characterStyle3, spannableString2);
            }
            String d = m31.d(((ntc) characterStyle2).getURL(), true);
            if (d.length() > 204) {
                d = d.substring(0, j38.h3).concat("…");
            }
            spannableString3 = new SpannableString(d);
            spannableString3.setSpan(characterStyle2, 0, spannableString3.length(), 33);
        }
        vj6Var2 = vj6Var;
        r18Var = this;
        characterStyle3 = characterStyle2;
        g76Var = L;
        qcaVar = e;
        spannableString2 = spannableString3;
        r18Var.h(qcaVar, g76Var, vj6Var2, characterStyle3, spannableString2);
    }

    public final void l(vj6 vj6Var, CharacterStyle characterStyle, String str) {
        xv1 d = d(vj6Var, characterStyle);
        c18 c18Var = this.a;
        j03 r = j03.r(c18Var.getCurrentAccount());
        TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) r.o0.get(ao8.i(str, false));
        tg5 tg5Var = new tg5(this, vj6Var, str, tL_contact, r, characterStyle, (byte) 4);
        if (tL_contact != null) {
            TLRPC.User a2 = a().a2(Long.valueOf(tL_contact.user_id));
            if (a2 != null) {
                tg5Var.a(a2);
                return;
            } else {
                c18Var.getMessagesStorage().a.b(new vn7(this, tL_contact, tg5Var, (byte) 23));
                return;
            }
        }
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(c18Var.getCurrentAccount());
        TLMethod_contacts_resolvePhone tLMethod_contacts_resolvePhone = new TLMethod_contacts_resolvePhone();
        tLMethod_contacts_resolvePhone.phone = ao8.i(str, false);
        d.b = new zx2(connectionsManager, connectionsManager.sendRequest(tLMethod_contacts_resolvePhone, new zi5(this, d, tg5Var, (byte) 27)), (byte) 5);
        d.d();
    }

    public final void m(vj6 vj6Var, CharacterStyle characterStyle, String str) {
        c F = c.F(this.a.getCurrentAccount());
        boolean isValidAddress = WalletEngine2.isValidAddress(str);
        TLRPC.User[] userArr = new TLRPC.User[1];
        zoa zoaVar = new zoa(this, vj6Var, isValidAddress, str, userArr, characterStyle);
        if (!isValidAddress) {
            zoaVar.run();
            return;
        }
        xv1 d = d(vj6Var, characterStyle);
        boolean[] zArr = {false};
        if (d != null) {
            d.b = new pp1(zArr, (byte) 7);
            d.d();
        }
        F.p0(new qp1(this, zArr, d, userArr, zoaVar, (byte) 8), str);
    }
}
