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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class d18 {
    public final o08 a;
    public final z6c b;
    public final gs6 c;
    public vv1 d;

    public d18(o08 o08Var, z6c z6cVar, gs6 gs6Var) {
        this.a = o08Var;
        this.b = z6cVar;
        this.c = gs6Var;
    }

    public final cq7 a() {
        return cq7.w1(this.a.getCurrentAccount());
    }

    public final void b(qh7 qh7Var, bsc bscVar) {
        if (qh7Var != null) {
            TLRPC.Message message = qh7Var.k;
            if (message != null && message.noforwards) {
                return;
            }
            cq7 a = a();
            if (a.q2(a.O0(Long.valueOf(-qh7.E0(qh7Var.k))))) {
                return;
            }
        }
        bscVar.a();
        b61.b0(this.a).i(uo6.M0(2131743643, null)).j();
    }

    public final boolean c(qh7 qh7Var, CharacterStyle characterStyle) {
        if (characterStyle instanceof ClickableSpan) {
            return ((j08) this.c.b).Z1(qh7Var, (ClickableSpan) characterStyle);
        }
        return false;
    }

    public final vv1 d(tj6 tj6Var, CharacterStyle characterStyle) {
        vv1 vv1Var = this.d;
        if (vv1Var != null) {
            vv1Var.a(true);
            this.d = null;
        }
        if (tj6Var == null || characterStyle == null) {
            return null;
        }
        vv1 vv1Var2 = new vv1(tj6Var, characterStyle);
        this.d = vv1Var2;
        return vv1Var2;
    }

    public final qba e(d76 d76Var) {
        qba qbaVar = new qba(this.a.getParentActivity(), this.b);
        d76Var.p = new dp1(qbaVar, (byte) 0);
        return qbaVar;
    }

    public final void f(tj6 tj6Var, qh7 qh7Var, ArrayList arrayList, CharacterStyle characterStyle, boolean z) {
        if (characterStyle != null) {
            e eVar = this.a;
            if (eVar.getParentActivity() != null) {
                if (characterStyle instanceof bsc) {
                    b(qh7Var, (bsc) characterStyle);
                    return;
                }
                if (characterStyle instanceof fsc) {
                    TLRPC.User b2 = a().b2(Utilities.A(((fsc) characterStyle).getURL()));
                    if (b2 != null) {
                        a().O3(b2, null, eVar, 0);
                        return;
                    }
                    return;
                }
                if (characterStyle instanceof jx4) {
                    jx4 jx4Var = (jx4) characterStyle;
                    j(tj6Var, qh7Var, arrayList, jx4Var, jx4Var.b);
                    return;
                }
                if (!(characterStyle instanceof csc)) {
                    if (!(characterStyle instanceof URLSpan)) {
                        if (characterStyle instanceof ClickableSpan) {
                            ((ClickableSpan) characterStyle).onClick(tj6Var);
                            return;
                        }
                        return;
                    }
                    String url = ((URLSpan) characterStyle).getURL();
                    if (url != null) {
                        if (url.startsWith("tel:")) {
                            l(tj6Var, characterStyle, url.substring(4));
                            return;
                        }
                        if (!url.matches("(?i)^(https?://)?(t\\.me|telegram\\.me|telegram\\.dog)/getpremium([/?#].*)?$")) {
                            g(url, characterStyle, tj6Var, k31.A(url) ? false : !z && (((characterStyle instanceof esc) && !url.startsWith("mailto:")) || cn.H3(url)));
                            return;
                        }
                        Activity parentActivity = eVar.getParentActivity();
                        if (!url.contains("://")) {
                            url = "https://".concat(url);
                        }
                        k31.u(parentActivity, url);
                        return;
                    }
                    return;
                }
                String url2 = ((csc) characterStyle).getURL();
                if (url2 != null) {
                    if (url2.startsWith("tel:")) {
                        l(tj6Var, characterStyle, url2.substring(4));
                        return;
                    }
                    if (url2.startsWith("tonaddress:")) {
                        m(tj6Var, characterStyle, url2.substring(11));
                        return;
                    }
                    if (url2.startsWith("card:")) {
                        i(tj6Var, characterStyle, url2.substring(5));
                        return;
                    }
                    if (url2.startsWith("/") || url2.startsWith(MediaStreamTrack.VIDEO_TRACK_KIND) || url2.startsWith(MediaStreamTrack.AUDIO_TRACK_KIND)) {
                        return;
                    }
                    String c = k31.c(url2);
                    if (c != null) {
                        String lowerCase = c.toLowerCase();
                        if (url2.startsWith("@")) {
                            a().N3(lowerCase, eVar, 0, d(tj6Var, characterStyle));
                            return;
                        } else {
                            g(url2, characterStyle, tj6Var, false);
                            return;
                        }
                    }
                    if (url2.startsWith("#") || url2.startsWith("$")) {
                        eVar.presentFragment(new br5(url2, this.b));
                    } else {
                        g(url2, characterStyle, tj6Var, false);
                    }
                }
            }
        }
    }

    public final void g(String str, CharacterStyle characterStyle, tj6 tj6Var, boolean z) {
        v5c v5cVar;
        o08 o08Var = this.a;
        if (z || cn.H3(str)) {
            el.o0(o08Var, str, true, true, true, (!(characterStyle instanceof esc) || (v5cVar = ((esc) characterStyle).a) == null || (v5cVar.a & 1024) == 0) ? false : true, d(tj6Var, characterStyle), null, this.b);
        } else {
            k31.s(o08Var.getParentActivity(), Uri.parse(str), true, true, d(tj6Var, characterStyle));
        }
    }

    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v5 */
    public final void h(qba qbaVar, d76 d76Var, tj6 tj6Var, CharacterStyle characterStyle, SpannableString spannableString) {
        Layout layout;
        RectF rectF;
        Layout layout2;
        ?? r13;
        qbaVar.e(d76Var);
        int u0 = d7c.u0(d7c.X5, this.b);
        if (characterStyle != null && (layout = tj6Var.getLayout()) != null && (layout.getText() instanceof Spanned)) {
            int spanStart = ((Spanned) layout.getText()).getSpanStart(characterStyle);
            int spanEnd = ((Spanned) layout.getText()).getSpanEnd(characterStyle);
            if (spanStart >= 0 && spanEnd > spanStart) {
                float totalPaddingLeft = tj6Var.getTotalPaddingLeft() - tj6Var.getScrollX();
                float totalPaddingTop = tj6Var.getTotalPaddingTop() - tj6Var.getScrollY();
                if (spannableString != null) {
                    int lineForOffset = layout.getLineForOffset(spanStart);
                    totalPaddingTop += layout.getLineTop(lineForOffset);
                    float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
                    float lineWidth = layout.getLineWidth(lineForOffset);
                    jj6 jj6Var = new jj6(true);
                    jj6Var.d(layout, spanStart, 0.0f);
                    layout.getSelectionPath(spanStart, spanEnd, jj6Var);
                    RectF rectF2 = new RectF();
                    jj6Var.computeBounds(rectF2, true);
                    Layout u5 = qh7.u5(spannableString, layout.getPaint(), layout.getWidth(), 0.0f, false);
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
                jj6 jj6Var2 = new jj6(true);
                jj6Var2.c = true;
                jj6Var2.d(layout2, spanStart, 0.0f);
                layout2.getSelectionPath(spanStart, spanEnd, jj6Var2);
                jj6Var2.a();
                RectF rectF3 = new RectF();
                jj6Var2.computeBounds(rectF3, true);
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
                StaticLayout u52 = spannableString != null ? qh7.u5(spannableStringBuilder, textPaint, layout2.getWidth(), 0.0f, r13) : StaticLayout.Builder.obtain(spannableStringBuilder, r13, spannableStringBuilder.length(), textPaint, Math.max(1, layout2.getWidth())).setAlignment(layout2.getAlignment()).setLineSpacing(tj6Var.getLineSpacingExtra(), tj6Var.getLineSpacingMultiplier()).setIncludePad(tj6Var.getIncludeFontPadding()).setBreakStrategy(tj6Var.getBreakStrategy()).setHyphenationFrequency(tj6Var.getHyphenationFrequency()).build();
                int[] iArr = new int[2];
                tj6Var.getLocationOnScreen(iArr);
                qbaVar.I = new oba(jj6Var2, new int[]{iArr[0] + ((int) totalPaddingLeft), iArr[1] + ((int) totalPaddingTop)}, paint, u52);
                int M = (int) ((cn.M(5.0f) / 2.0f) + iArr[0] + totalPaddingLeft + rectF3.left);
                int i2 = (int) (iArr[1] + totalPaddingTop + rectF3.top);
                qbaVar.I.setBounds(M, i2, ((int) rectF3.width()) + M, ((int) rectF3.height()) + i2);
                if (spannableString != null) {
                    float f2 = M;
                    float width2 = rectF3.width() + f2;
                    Point point = cn.q;
                    if (width2 > point.x - cn.M(8.0f)) {
                        qbaVar.L -= (rectF3.width() + f2) - (point.x - cn.M(8.0f));
                    }
                    float f3 = i2;
                    if (rectF3.height() + f3 > ((point.y - cn.m) - cn.n) - cn.M(8.0f)) {
                        qbaVar.M -= (rectF3.height() + f3) - (((point.y - cn.m) - cn.n) - cn.M(8.0f));
                    }
                    if (rectF != null) {
                        qbaVar.N = rectF.width() / rectF3.width();
                        qbaVar.O = rectF.height() / rectF3.height();
                    }
                }
            }
        }
        this.a.showDialog(qbaVar);
    }

    public final void i(tj6 tj6Var, CharacterStyle characterStyle, String str) {
        vv1 d = d(tj6Var, characterStyle);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.a.getCurrentAccount());
        TLMethod_payments_getBankCardData tLMethod_payments_getBankCardData = new TLMethod_payments_getBankCardData();
        tLMethod_payments_getBankCardData.number = str;
        d.b = new xx2(connectionsManager, connectionsManager.sendRequest(tLMethod_payments_getBankCardData, new gq0((Object) this, (Object) d, (Object) tj6Var, (Object) str, (Object) characterStyle, (byte) 11), null, null, 0, a().x3, 1, true), (byte) 4);
        d.d();
    }

    public final void j(tj6 tj6Var, qh7 qh7Var, ArrayList arrayList, CharacterStyle characterStyle, TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate) {
        if (tL_messageEntityFormattedDate == null || qh7Var == null) {
            return;
        }
        ArrayList arrayList2 = (arrayList == null || arrayList.isEmpty()) ? new ArrayList(Collections.singletonList(qh7Var)) : arrayList;
        o08 o08Var = this.a;
        long e = yuc.h(o08Var.getCurrentAccount()).e();
        String A = uo6.A(tL_messageEntityFormattedDate, System.currentTimeMillis(), Locale.getDefault(), true);
        d76 L = d76.L(o08Var, tj6Var);
        qba e2 = e(L);
        L.b(R.drawable.msg_copy, uo6.M0(2131745896, null), new a18(this, e2, A, (byte) 3), false);
        L.b(R.drawable.msg_calendar2, uo6.M0(2131745897, null), new ol7((Object) this, (Object) L, (Object) qh7Var, A, (TLObject) tL_messageEntityFormattedDate, (Object) e2, (byte) 24), false);
        L.b(R.drawable.msg_notifications, uo6.M0(2131745895, null), new mp1((Object) this, (Object) L, e, (Object) tL_messageEntityFormattedDate, (Object) arrayList2, (Object) e2, (byte) 3), false);
        SpannableString spannableString = new SpannableString(A);
        spannableString.setSpan(characterStyle, 0, spannableString.length(), 33);
        h(e2, L, tj6Var, characterStyle, spannableString);
    }

    public final void k(tj6 tj6Var, qh7 qh7Var, ArrayList arrayList, CharacterStyle characterStyle, final String str) {
        gn7 gn7Var;
        boolean z;
        CharacterStyle characterStyle2;
        boolean z2;
        final gn7 gn7Var2;
        final Activity activity;
        o08 o08Var;
        int i;
        SpannableString spannableString;
        tj6 tj6Var2;
        d18 d18Var;
        SpannableString spannableString2;
        CharacterStyle characterStyle3;
        d76 d76Var;
        qba qbaVar;
        SpannableString spannableString3;
        o08 o08Var2 = this.a;
        Activity parentActivity = o08Var2.getParentActivity();
        gn7 gn7Var3 = new gn7(this, qh7Var, characterStyle, (byte) 22);
        d76 L = d76.L(o08Var2, tj6Var);
        qba e = e(L);
        boolean g = k31.g(Uri.parse(str), false, null);
        boolean X2 = a().X2(str);
        if (!X2 || g) {
            gn7Var = gn7Var3;
            z = false;
        } else {
            gn7Var = gn7Var3;
            z = true;
        }
        boolean z3 = str.startsWith("#") || str.startsWith("$");
        boolean startsWith = str.startsWith("mailto:");
        if (startsWith) {
            characterStyle2 = characterStyle;
            z2 = z;
            gn7Var2 = gn7Var;
            activity = parentActivity;
            o08Var = o08Var2;
            i = R.drawable.msg_openin;
        } else {
            int i2 = (!z || z3) ? R.drawable.msg_openin : R.drawable.menu_website;
            String M0 = uo6.M0((!z || z3) ? 2131747382 : 2131747356, null);
            boolean z4 = z3;
            characterStyle2 = characterStyle;
            o08Var = o08Var2;
            i = R.drawable.msg_openin;
            em7 em7Var = new em7(this, z, z4, gn7Var, parentActivity, str, qh7Var, characterStyle2, tj6Var, arrayList);
            z2 = z;
            z3 = z4;
            gn7Var2 = gn7Var;
            activity = parentActivity;
            L.b(i2, M0, em7Var, false);
        }
        if ((z2 && !z3) || startsWith) {
            final byte b = 0;
            L.b(i, uo6.M0(2131747358, null), new Runnable(this) { // from class: c18
                public final /* synthetic */ d18 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b) {
                        case 0:
                            d18 d18Var2 = this.b;
                            boolean V2 = d18Var2.a().V2(true);
                            gn7 gn7Var4 = gn7Var2;
                            Activity activity2 = activity;
                            String str2 = str;
                            if (!V2) {
                                el.l0(activity2, d18Var2.b, str2, true, new ix0((Object) d18Var2, str2, (Object) gn7Var4, (Object) activity2, (byte) 13));
                                break;
                            } else {
                                gn7Var4.run();
                                k31.o(activity2, str2, false, null);
                                break;
                            }
                        default:
                            d18 d18Var3 = this.b;
                            boolean V22 = d18Var3.a().V2(false);
                            gn7 gn7Var5 = gn7Var2;
                            String str3 = str;
                            if (!V22) {
                                z6c z6cVar = d18Var3.b;
                                Activity activity3 = activity;
                                el.l0(activity3, z6cVar, str3, false, new o(d18Var3, str3, gn7Var5, activity3));
                                break;
                            } else {
                                gn7Var5.run();
                                k31.p(str3);
                                break;
                            }
                    }
                }
            }, false);
        } else if (!startsWith && !z3 && !g && !X2) {
            final byte b2 = 1;
            L.b(R.drawable.menu_website, uo6.M0(2131747356, null), new Runnable(this) { // from class: c18
                public final /* synthetic */ d18 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b2) {
                        case 0:
                            d18 d18Var2 = this.b;
                            boolean V2 = d18Var2.a().V2(true);
                            gn7 gn7Var4 = gn7Var2;
                            Activity activity2 = activity;
                            String str2 = str;
                            if (!V2) {
                                el.l0(activity2, d18Var2.b, str2, true, new ix0((Object) d18Var2, str2, (Object) gn7Var4, (Object) activity2, (byte) 13));
                                break;
                            } else {
                                gn7Var4.run();
                                k31.o(activity2, str2, false, null);
                                break;
                            }
                        default:
                            d18 d18Var3 = this.b;
                            boolean V22 = d18Var3.a().V2(false);
                            gn7 gn7Var5 = gn7Var2;
                            String str3 = str;
                            if (!V22) {
                                z6c z6cVar = d18Var3.b;
                                Activity activity3 = activity;
                                el.l0(activity3, z6cVar, str3, false, new o(d18Var3, str3, gn7Var5, activity3));
                                break;
                            } else {
                                gn7Var5.run();
                                k31.p(str3);
                                break;
                            }
                    }
                }
            }, false);
        }
        boolean z5 = z3;
        L.b(R.drawable.msg_copy, uo6.M0(z3 ? 2131751686 : startsWith ? 2131751684 : 2131751685, null), new dd1((Object) this, startsWith, str, z5, (byte) 4), false);
        byte b3 = 7;
        if (!X2 || z5 || startsWith || str.startsWith("tg:") || !(o08Var.getFragmentView() instanceof FrameLayout)) {
            spannableString = null;
        } else {
            spannableString = null;
            L.b(R.drawable.outline_saved_24, uo6.M0(2131742287, null), new y08(this, str, b3), false);
        }
        if (startsWith) {
            spannableString3 = new SpannableString(str.substring(7));
            spannableString3.setSpan(characterStyle2, 0, spannableString3.length(), 33);
        } else {
            if (!(characterStyle2 instanceof esc)) {
                tj6Var2 = tj6Var;
                d18Var = this;
                spannableString2 = spannableString;
                characterStyle3 = characterStyle2;
                d76Var = L;
                qbaVar = e;
                d18Var.h(qbaVar, d76Var, tj6Var2, characterStyle3, spannableString2);
            }
            String d = k31.d(((esc) characterStyle2).getURL(), true);
            if (d.length() > 204) {
                d = d.substring(0, v28.h3).concat("…");
            }
            spannableString3 = new SpannableString(d);
            spannableString3.setSpan(characterStyle2, 0, spannableString3.length(), 33);
        }
        tj6Var2 = tj6Var;
        d18Var = this;
        characterStyle3 = characterStyle2;
        d76Var = L;
        qbaVar = e;
        spannableString2 = spannableString3;
        d18Var.h(qbaVar, d76Var, tj6Var2, characterStyle3, spannableString2);
    }

    public final void l(tj6 tj6Var, CharacterStyle characterStyle, String str) {
        vv1 d = d(tj6Var, characterStyle);
        o08 o08Var = this.a;
        h03 r = h03.r(o08Var.getCurrentAccount());
        TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) r.o0.get(an8.i(str, false));
        pg5 pg5Var = new pg5(this, tj6Var, str, tL_contact, r, characterStyle, (byte) 4);
        if (tL_contact != null) {
            TLRPC.User b2 = a().b2(Long.valueOf(tL_contact.user_id));
            if (b2 != null) {
                pg5Var.a(b2);
                return;
            } else {
                o08Var.getMessagesStorage().a.b(new gn7(this, tL_contact, pg5Var, (byte) 23));
                return;
            }
        }
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(o08Var.getCurrentAccount());
        TLMethod_contacts_resolvePhone tLMethod_contacts_resolvePhone = new TLMethod_contacts_resolvePhone();
        tLMethod_contacts_resolvePhone.phone = an8.i(str, false);
        d.b = new xx2(connectionsManager, connectionsManager.sendRequest(tLMethod_contacts_resolvePhone, new vi5(this, d, pg5Var, (byte) 24)), (byte) 5);
        d.d();
    }

    public final void m(tj6 tj6Var, CharacterStyle characterStyle, String str) {
        c F = c.F(this.a.getCurrentAccount());
        boolean isValidAddress = WalletEngine2.isValidAddress(str);
        TLRPC.User[] userArr = new TLRPC.User[1];
        zna znaVar = new zna(this, tj6Var, isValidAddress, str, userArr, characterStyle);
        if (!isValidAddress) {
            znaVar.run();
            return;
        }
        vv1 d = d(tj6Var, characterStyle);
        boolean[] zArr = {false};
        if (d != null) {
            d.b = new np1(zArr, (byte) 7);
            d.d();
        }
        F.p0(new op1(this, zArr, d, userArr, znaVar, (byte) 8), str);
    }
}
