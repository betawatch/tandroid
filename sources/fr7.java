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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class fr7 {
    public final wq7 a;
    public final rtb b;
    public final zp6 c;
    public cu1 d;

    public fr7(wq7 wq7Var, rtb rtbVar, zp6 zp6Var) {
        this.a = wq7Var;
        this.b = rtbVar;
        this.c = zp6Var;
    }

    public final yg7 a() {
        return yg7.s1(this.a.getCurrentAccount());
    }

    public final void b(s87 s87Var, eec eecVar) {
        if (s87Var != null) {
            TLRPC.Message message = s87Var.k;
            if (message != null && message.noforwards) {
                return;
            }
            yg7 a = a();
            if (a.m2(a.M0(Long.valueOf(-s87.B0(s87Var.k))))) {
                return;
            }
        }
        eecVar.a();
        b41.b0(this.a).i(of6.M0(2131743833, null)).j();
    }

    public final boolean c(s87 s87Var, CharacterStyle characterStyle) {
        if (characterStyle instanceof ClickableSpan) {
            return ((sq7) this.c.b).U1(s87Var, (ClickableSpan) characterStyle);
        }
        return false;
    }

    public final cu1 d(ma6 ma6Var, CharacterStyle characterStyle) {
        cu1 cu1Var = this.d;
        if (cu1Var != null) {
            cu1Var.a(true);
            this.d = null;
        }
        if (ma6Var == null || characterStyle == null) {
            return null;
        }
        cu1 cu1Var2 = new cu1(ma6Var, characterStyle);
        this.d = cu1Var2;
        return cu1Var2;
    }

    public final vz9 e(by5 by5Var) {
        vz9 vz9Var = new vz9(this.a.getParentActivity(), this.b);
        by5Var.p = new en1(vz9Var, (byte) 0);
        return vz9Var;
    }

    public final void f(ma6 ma6Var, s87 s87Var, ArrayList arrayList, CharacterStyle characterStyle, boolean z) {
        if (characterStyle != null) {
            e eVar = this.a;
            if (eVar.getParentActivity() != null) {
                if (characterStyle instanceof eec) {
                    b(s87Var, (eec) characterStyle);
                    return;
                }
                if (characterStyle instanceof iec) {
                    TLRPC.User X1 = a().X1(Utilities.A(((iec) characterStyle).getURL()));
                    if (X1 != null) {
                        a().H3(X1, null, eVar, 0);
                        return;
                    }
                    return;
                }
                if (characterStyle instanceof fr4) {
                    fr4 fr4Var = (fr4) characterStyle;
                    j(ma6Var, s87Var, arrayList, fr4Var, fr4Var.b);
                    return;
                }
                if (!(characterStyle instanceof fec)) {
                    if (!(characterStyle instanceof URLSpan)) {
                        if (characterStyle instanceof ClickableSpan) {
                            ((ClickableSpan) characterStyle).onClick(ma6Var);
                            return;
                        }
                        return;
                    }
                    String url = ((URLSpan) characterStyle).getURL();
                    if (url != null) {
                        if (url.startsWith("tel:")) {
                            l(ma6Var, characterStyle, url.substring(4));
                            return;
                        }
                        if (!url.matches("(?i)^(https?://)?(t\\.me|telegram\\.me|telegram\\.dog)/getpremium([/?#].*)?$")) {
                            g(url, characterStyle, ma6Var, k11.A(url) ? false : !z && (((characterStyle instanceof hec) && !url.startsWith("mailto:")) || ol.E3(url)));
                            return;
                        }
                        Activity parentActivity = eVar.getParentActivity();
                        if (!url.contains("://")) {
                            url = "https://".concat(url);
                        }
                        k11.u(parentActivity, url);
                        return;
                    }
                    return;
                }
                String url2 = ((fec) characterStyle).getURL();
                if (url2 != null) {
                    if (url2.startsWith("tel:")) {
                        l(ma6Var, characterStyle, url2.substring(4));
                        return;
                    }
                    if (url2.startsWith("tonaddress:")) {
                        m(ma6Var, characterStyle, url2.substring(11));
                        return;
                    }
                    if (url2.startsWith("card:")) {
                        i(ma6Var, characterStyle, url2.substring(5));
                        return;
                    }
                    if (url2.startsWith("/") || url2.startsWith(MediaStreamTrack.VIDEO_TRACK_KIND) || url2.startsWith(MediaStreamTrack.AUDIO_TRACK_KIND)) {
                        return;
                    }
                    String c = k11.c(url2);
                    if (c != null) {
                        String lowerCase = c.toLowerCase();
                        if (url2.startsWith("@")) {
                            a().G3(lowerCase, eVar, 0, d(ma6Var, characterStyle));
                            return;
                        } else {
                            g(url2, characterStyle, ma6Var, false);
                            return;
                        }
                    }
                    if (url2.startsWith("#") || url2.startsWith("$")) {
                        eVar.presentFragment(new ni5(url2, this.b));
                    } else {
                        g(url2, characterStyle, ma6Var, false);
                    }
                }
            }
        }
    }

    public final void g(String str, CharacterStyle characterStyle, ma6 ma6Var, boolean z) {
        osb osbVar;
        wq7 wq7Var = this.a;
        if (z || ol.E3(str)) {
            qj.o0(wq7Var, str, true, true, true, (!(characterStyle instanceof hec) || (osbVar = ((hec) characterStyle).a) == null || (osbVar.a & 1024) == 0) ? false : true, d(ma6Var, characterStyle), null, this.b);
        } else {
            k11.s(wq7Var.getParentActivity(), Uri.parse(str), true, true, d(ma6Var, characterStyle));
        }
    }

    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v5 */
    public final void h(vz9 vz9Var, by5 by5Var, ma6 ma6Var, CharacterStyle characterStyle, SpannableString spannableString) {
        Layout layout;
        RectF rectF;
        Layout layout2;
        ?? r13;
        vz9Var.e(by5Var);
        int v0 = wtb.v0(wtb.d6, this.b);
        if (characterStyle != null && (layout = ma6Var.getLayout()) != null && (layout.getText() instanceof Spanned)) {
            int spanStart = ((Spanned) layout.getText()).getSpanStart(characterStyle);
            int spanEnd = ((Spanned) layout.getText()).getSpanEnd(characterStyle);
            if (spanStart >= 0 && spanEnd > spanStart) {
                float totalPaddingLeft = ma6Var.getTotalPaddingLeft() - ma6Var.getScrollX();
                float totalPaddingTop = ma6Var.getTotalPaddingTop() - ma6Var.getScrollY();
                if (spannableString != null) {
                    int lineForOffset = layout.getLineForOffset(spanStart);
                    totalPaddingTop += layout.getLineTop(lineForOffset);
                    float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
                    float lineWidth = layout.getLineWidth(lineForOffset);
                    ca6 ca6Var = new ca6(true);
                    ca6Var.d(layout, spanStart, 0.0f);
                    layout.getSelectionPath(spanStart, spanEnd, ca6Var);
                    RectF rectF2 = new RectF();
                    ca6Var.computeBounds(rectF2, true);
                    Layout g5 = s87.g5(spannableString, layout.getPaint(), layout.getWidth(), 0.0f, false);
                    int length = spannableString.length();
                    float width = g5.getWidth();
                    float f = 0.0f;
                    for (int i = 0; i < g5.getLineCount(); i++) {
                        width = Math.min(width, g5.getLineLeft(i));
                        f = Math.max(f, g5.getLineRight(i));
                    }
                    totalPaddingLeft += Math.max(0.0f, Math.min(primaryHorizontal, lineWidth - Math.max(0.0f, f - width)));
                    rectF = rectF2;
                    spanEnd = length;
                    spanStart = 0;
                    layout2 = g5;
                } else {
                    rectF = null;
                    layout2 = layout;
                }
                Paint paint = new Paint(1);
                paint.setColor(v0);
                paint.setPathEffect(new CornerPathEffect(ol.M(5.0f)));
                ca6 ca6Var2 = new ca6(true);
                ca6Var2.c = true;
                ca6Var2.d(layout2, spanStart, 0.0f);
                layout2.getSelectionPath(spanStart, spanEnd, ca6Var2);
                ca6Var2.a();
                RectF rectF3 = new RectF();
                ca6Var2.computeBounds(rectF3, true);
                TextPaint textPaint = new TextPaint(layout2.getPaint());
                textPaint.set(layout2.getPaint());
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(om.cloneSpans(layout2.getText(), -1, textPaint.getFontMetricsInt()));
                if (spanStart > 0) {
                    r13 = 0;
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(0), 0, spanStart, 33);
                } else {
                    r13 = 0;
                }
                if (spanEnd < spannableStringBuilder.length()) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan((int) r13), spanEnd, spannableStringBuilder.length(), 33);
                }
                StaticLayout g52 = spannableString != null ? s87.g5(spannableStringBuilder, textPaint, layout2.getWidth(), 0.0f, r13) : StaticLayout.Builder.obtain(spannableStringBuilder, r13, spannableStringBuilder.length(), textPaint, Math.max(1, layout2.getWidth())).setAlignment(layout2.getAlignment()).setLineSpacing(ma6Var.getLineSpacingExtra(), ma6Var.getLineSpacingMultiplier()).setIncludePad(ma6Var.getIncludeFontPadding()).setBreakStrategy(ma6Var.getBreakStrategy()).setHyphenationFrequency(ma6Var.getHyphenationFrequency()).build();
                int[] iArr = new int[2];
                ma6Var.getLocationOnScreen(iArr);
                vz9Var.F = new tz9(ca6Var2, new int[]{iArr[0] + ((int) totalPaddingLeft), iArr[1] + ((int) totalPaddingTop)}, paint, g52);
                int M = (int) ((ol.M(5.0f) / 2.0f) + iArr[0] + totalPaddingLeft + rectF3.left);
                int i2 = (int) (iArr[1] + totalPaddingTop + rectF3.top);
                vz9Var.F.setBounds(M, i2, ((int) rectF3.width()) + M, ((int) rectF3.height()) + i2);
                if (spannableString != null) {
                    float f2 = M;
                    float width2 = rectF3.width() + f2;
                    Point point = ol.q;
                    if (width2 > point.x - ol.M(8.0f)) {
                        vz9Var.I -= (rectF3.width() + f2) - (point.x - ol.M(8.0f));
                    }
                    float f3 = i2;
                    if (rectF3.height() + f3 > ((point.y - ol.m) - ol.n) - ol.M(8.0f)) {
                        vz9Var.J -= (rectF3.height() + f3) - (((point.y - ol.m) - ol.n) - ol.M(8.0f));
                    }
                    if (rectF != null) {
                        vz9Var.K = rectF.width() / rectF3.width();
                        vz9Var.L = rectF.height() / rectF3.height();
                    }
                }
            }
        }
        this.a.showDialog(vz9Var);
    }

    public final void i(ma6 ma6Var, CharacterStyle characterStyle, String str) {
        cu1 d = d(ma6Var, characterStyle);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.a.getCurrentAccount());
        TLRPC.TL_payments_getBankCardData tL_payments_getBankCardData = new TLRPC.TL_payments_getBankCardData();
        tL_payments_getBankCardData.number = str;
        d.b = new wu2(connectionsManager, connectionsManager.sendRequest(tL_payments_getBankCardData, new fo0((Object) this, (Object) d, (Object) ma6Var, (Object) str, (Object) characterStyle, (byte) 12), null, null, 0, a().s3, 1, true), (byte) 4);
        d.d();
    }

    public final void j(ma6 ma6Var, s87 s87Var, ArrayList arrayList, CharacterStyle characterStyle, TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate) {
        if (tL_messageEntityFormattedDate == null || s87Var == null) {
            return;
        }
        ArrayList arrayList2 = (arrayList == null || arrayList.isEmpty()) ? new ArrayList(Collections.singletonList(s87Var)) : arrayList;
        wq7 wq7Var = this.a;
        long e = xgc.h(wq7Var.getCurrentAccount()).e();
        String A = of6.A(tL_messageEntityFormattedDate, System.currentTimeMillis(), Locale.getDefault(), true);
        by5 L = by5.L(wq7Var, ma6Var);
        vz9 e2 = e(L);
        L.b(R.drawable.msg_copy, of6.M0(2131746046, null), new cr7(this, e2, A, (byte) 3), false);
        L.b(R.drawable.msg_calendar2, of6.M0(2131746047, null), new bd7((Object) this, (Object) L, (Object) s87Var, A, (TLObject) tL_messageEntityFormattedDate, (Object) e2, (byte) 22), false);
        L.b(R.drawable.msg_notifications, of6.M0(2131746045, null), new on1((Object) this, (Object) L, e, (Object) tL_messageEntityFormattedDate, (Object) arrayList2, (Object) e2, (byte) 3), false);
        SpannableString spannableString = new SpannableString(A);
        spannableString.setSpan(characterStyle, 0, spannableString.length(), 33);
        h(e2, L, ma6Var, characterStyle, spannableString);
    }

    public final void k(ma6 ma6Var, s87 s87Var, ArrayList arrayList, CharacterStyle characterStyle, final String str) {
        th7 th7Var;
        boolean z;
        CharacterStyle characterStyle2;
        boolean z2;
        final th7 th7Var2;
        final Activity activity;
        wq7 wq7Var;
        int i;
        SpannableString spannableString;
        ma6 ma6Var2;
        fr7 fr7Var;
        SpannableString spannableString2;
        CharacterStyle characterStyle3;
        by5 by5Var;
        vz9 vz9Var;
        SpannableString spannableString3;
        wq7 wq7Var2 = this.a;
        Activity parentActivity = wq7Var2.getParentActivity();
        th7 th7Var3 = new th7(this, s87Var, characterStyle, (byte) 15);
        by5 L = by5.L(wq7Var2, ma6Var);
        vz9 e = e(L);
        boolean g = k11.g(Uri.parse(str), false, null);
        boolean S2 = a().S2(str);
        if (!S2 || g) {
            th7Var = th7Var3;
            z = false;
        } else {
            th7Var = th7Var3;
            z = true;
        }
        boolean z3 = str.startsWith("#") || str.startsWith("$");
        boolean startsWith = str.startsWith("mailto:");
        if (startsWith) {
            characterStyle2 = characterStyle;
            z2 = z;
            th7Var2 = th7Var;
            activity = parentActivity;
            wq7Var = wq7Var2;
            i = R.drawable.msg_openin;
        } else {
            int i2 = (!z || z3) ? R.drawable.msg_openin : R.drawable.menu_website;
            String M0 = of6.M0((!z || z3) ? 2131747531 : 2131747505, null);
            boolean z4 = z3;
            characterStyle2 = characterStyle;
            wq7Var = wq7Var2;
            i = R.drawable.msg_openin;
            dd7 dd7Var = new dd7(this, z, z4, th7Var, parentActivity, str, s87Var, characterStyle2, ma6Var, arrayList);
            z2 = z;
            z3 = z4;
            th7Var2 = th7Var;
            activity = parentActivity;
            L.b(i2, M0, dd7Var, false);
        }
        if ((z2 && !z3) || startsWith) {
            final byte b = 0;
            L.b(i, of6.M0(2131747507, null), new Runnable(this) { // from class: er7
                public final /* synthetic */ fr7 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b) {
                        case 0:
                            fr7 fr7Var2 = this.b;
                            boolean Q2 = fr7Var2.a().Q2(true);
                            th7 th7Var4 = th7Var2;
                            Activity activity2 = activity;
                            String str2 = str;
                            if (!Q2) {
                                qj.l0(activity2, fr7Var2.b, str2, true, new lv0((Object) fr7Var2, str2, (Object) th7Var4, (Object) activity2, (byte) 13));
                                break;
                            } else {
                                th7Var4.run();
                                k11.o(activity2, str2, false, null);
                                break;
                            }
                        default:
                            fr7 fr7Var3 = this.b;
                            boolean Q22 = fr7Var3.a().Q2(false);
                            th7 th7Var5 = th7Var2;
                            String str3 = str;
                            if (!Q22) {
                                rtb rtbVar = fr7Var3.b;
                                Activity activity3 = activity;
                                qj.l0(activity3, rtbVar, str3, false, new p(fr7Var3, str3, th7Var5, activity3));
                                break;
                            } else {
                                th7Var5.run();
                                k11.p(str3);
                                break;
                            }
                    }
                }
            }, false);
        } else if (!startsWith && !z3 && !g && !S2) {
            final byte b2 = 1;
            L.b(R.drawable.menu_website, of6.M0(2131747505, null), new Runnable(this) { // from class: er7
                public final /* synthetic */ fr7 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b2) {
                        case 0:
                            fr7 fr7Var2 = this.b;
                            boolean Q2 = fr7Var2.a().Q2(true);
                            th7 th7Var4 = th7Var2;
                            Activity activity2 = activity;
                            String str2 = str;
                            if (!Q2) {
                                qj.l0(activity2, fr7Var2.b, str2, true, new lv0((Object) fr7Var2, str2, (Object) th7Var4, (Object) activity2, (byte) 13));
                                break;
                            } else {
                                th7Var4.run();
                                k11.o(activity2, str2, false, null);
                                break;
                            }
                        default:
                            fr7 fr7Var3 = this.b;
                            boolean Q22 = fr7Var3.a().Q2(false);
                            th7 th7Var5 = th7Var2;
                            String str3 = str;
                            if (!Q22) {
                                rtb rtbVar = fr7Var3.b;
                                Activity activity3 = activity;
                                qj.l0(activity3, rtbVar, str3, false, new p(fr7Var3, str3, th7Var5, activity3));
                                break;
                            } else {
                                th7Var5.run();
                                k11.p(str3);
                                break;
                            }
                    }
                }
            }, false);
        }
        boolean z5 = z3;
        L.b(R.drawable.msg_copy, of6.M0(z3 ? 2131751720 : startsWith ? 2131751718 : 2131751719, null), new bb1((Object) this, startsWith, str, z5, (byte) 4), false);
        byte b3 = 7;
        if (!S2 || z5 || startsWith || str.startsWith("tg:") || !(wq7Var.getFragmentView() instanceof FrameLayout)) {
            spannableString = null;
        } else {
            spannableString = null;
            L.b(R.drawable.outline_saved_24, of6.M0(2131742485, null), new ar7(this, str, b3), false);
        }
        if (startsWith) {
            spannableString3 = new SpannableString(str.substring(7));
            spannableString3.setSpan(characterStyle2, 0, spannableString3.length(), 33);
        } else {
            if (!(characterStyle2 instanceof hec)) {
                ma6Var2 = ma6Var;
                fr7Var = this;
                spannableString2 = spannableString;
                characterStyle3 = characterStyle2;
                by5Var = L;
                vz9Var = e;
                fr7Var.h(vz9Var, by5Var, ma6Var2, characterStyle3, spannableString2);
            }
            String d = k11.d(((hec) characterStyle2).getURL(), true);
            if (d.length() > 204) {
                d = d.substring(0, ds7.h3).concat("…");
            }
            spannableString3 = new SpannableString(d);
            spannableString3.setSpan(characterStyle2, 0, spannableString3.length(), 33);
        }
        ma6Var2 = ma6Var;
        fr7Var = this;
        characterStyle3 = characterStyle2;
        by5Var = L;
        vz9Var = e;
        spannableString2 = spannableString3;
        fr7Var.h(vz9Var, by5Var, ma6Var2, characterStyle3, spannableString2);
    }

    public final void l(ma6 ma6Var, CharacterStyle characterStyle, String str) {
        cu1 d = d(ma6Var, characterStyle);
        wq7 wq7Var = this.a;
        ix2 r = ix2.r(wq7Var.getCurrentAccount());
        TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) r.l0.get(ec8.i(str, false));
        f85 f85Var = new f85(this, ma6Var, str, tL_contact, r, characterStyle, (byte) 4);
        if (tL_contact != null) {
            TLRPC.User X1 = a().X1(Long.valueOf(tL_contact.user_id));
            if (X1 != null) {
                f85Var.a(X1);
                return;
            } else {
                wq7Var.getMessagesStorage().a.c(new th7(this, tL_contact, f85Var, (byte) 16));
                return;
            }
        }
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(wq7Var.getCurrentAccount());
        TLRPC.TL_contacts_resolvePhone tL_contacts_resolvePhone = new TLRPC.TL_contacts_resolvePhone();
        tL_contacts_resolvePhone.phone = ec8.i(str, false);
        d.b = new wu2(connectionsManager, connectionsManager.sendRequest(tL_contacts_resolvePhone, new ea5(this, d, f85Var, (byte) 24)), (byte) 5);
        d.d();
    }

    public final void m(ma6 ma6Var, CharacterStyle characterStyle, String str) {
        c D = c.D(this.a.getCurrentAccount());
        boolean isValidAddress = WalletEngine2.isValidAddress(str);
        TLRPC.User[] userArr = new TLRPC.User[1];
        ica icaVar = new ica(this, ma6Var, isValidAddress, str, userArr, characterStyle);
        if (!isValidAddress) {
            icaVar.run();
            return;
        }
        cu1 d = d(ma6Var, characterStyle);
        boolean[] zArr = {false};
        if (d != null) {
            d.b = new pn1(zArr, (byte) 7);
            d.d();
        }
        D.m0(new qn1(this, zArr, d, userArr, icaVar, (byte) 8), str);
    }
}
