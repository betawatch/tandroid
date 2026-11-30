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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class np7 {
    public final ep7 a;
    public final trb b;
    public final fp6 c;
    public dt1 d;

    public np7(ep7 ep7Var, trb trbVar, fp6 fp6Var) {
        this.a = ep7Var;
        this.b = trbVar;
        this.c = fp6Var;
    }

    public final ef7 a() {
        return ef7.s1(this.a.getCurrentAccount());
    }

    public final void b(a77 a77Var, dcc dccVar) {
        if (a77Var != null) {
            TLRPC.Message message = a77Var.k;
            if (message != null && message.noforwards) {
                return;
            }
            ef7 a = a();
            if (a.m2(a.M0(Long.valueOf(-a77.B0(a77Var.k))))) {
                return;
            }
        }
        dccVar.a();
        e31.b0(this.a).i(xd6.M0(2131743839, null)).j();
    }

    public final boolean c(a77 a77Var, CharacterStyle characterStyle) {
        if (characterStyle instanceof ClickableSpan) {
            return ((ap7) this.c.b).Q1(a77Var, (ClickableSpan) characterStyle);
        }
        return false;
    }

    public final dt1 d(v86 v86Var, CharacterStyle characterStyle) {
        dt1 dt1Var = this.d;
        if (dt1Var != null) {
            dt1Var.a(true);
            this.d = null;
        }
        if (v86Var == null || characterStyle == null) {
            return null;
        }
        dt1 dt1Var2 = new dt1(v86Var, characterStyle);
        this.d = dt1Var2;
        return dt1Var2;
    }

    public final dy9 e(jw5 jw5Var) {
        dy9 dy9Var = new dy9(this.a.getParentActivity(), this.b);
        jw5Var.p = new fm1(dy9Var, (byte) 0);
        return dy9Var;
    }

    public final void f(v86 v86Var, a77 a77Var, ArrayList arrayList, CharacterStyle characterStyle, boolean z) {
        if (characterStyle != null) {
            e eVar = this.a;
            if (eVar.getParentActivity() != null) {
                if (characterStyle instanceof dcc) {
                    b(a77Var, (dcc) characterStyle);
                    return;
                }
                if (characterStyle instanceof hcc) {
                    TLRPC.User X1 = a().X1(Utilities.A(((hcc) characterStyle).getURL()));
                    if (X1 != null) {
                        a().I3(X1, null, eVar, 0);
                        return;
                    }
                    return;
                }
                if (characterStyle instanceof qp4) {
                    qp4 qp4Var = (qp4) characterStyle;
                    j(v86Var, a77Var, arrayList, qp4Var, qp4Var.b);
                    return;
                }
                if (!(characterStyle instanceof ecc)) {
                    if (!(characterStyle instanceof URLSpan)) {
                        if (characterStyle instanceof ClickableSpan) {
                            ((ClickableSpan) characterStyle).onClick(v86Var);
                            return;
                        }
                        return;
                    }
                    String url = ((URLSpan) characterStyle).getURL();
                    if (url != null) {
                        if (url.startsWith("tel:")) {
                            l(v86Var, characterStyle, url.substring(4));
                            return;
                        }
                        if (!url.matches("(?i)^(https?://)?(t\\.me|telegram\\.me|telegram\\.dog)/getpremium([/?#].*)?$")) {
                            g(url, characterStyle, v86Var, n01.A(url) ? false : !z && (((characterStyle instanceof gcc) && !url.startsWith("mailto:")) || hl.E3(url)));
                            return;
                        }
                        Activity parentActivity = eVar.getParentActivity();
                        if (!url.contains("://")) {
                            url = "https://".concat(url);
                        }
                        n01.u(parentActivity, url);
                        return;
                    }
                    return;
                }
                String url2 = ((ecc) characterStyle).getURL();
                if (url2 != null) {
                    if (url2.startsWith("tel:")) {
                        l(v86Var, characterStyle, url2.substring(4));
                        return;
                    }
                    if (url2.startsWith("tonaddress:")) {
                        m(v86Var, characterStyle, url2.substring(11));
                        return;
                    }
                    if (url2.startsWith("card:")) {
                        i(v86Var, characterStyle, url2.substring(5));
                        return;
                    }
                    if (url2.startsWith("/") || url2.startsWith(MediaStreamTrack.VIDEO_TRACK_KIND) || url2.startsWith(MediaStreamTrack.AUDIO_TRACK_KIND)) {
                        return;
                    }
                    String c = n01.c(url2);
                    if (c != null) {
                        String lowerCase = c.toLowerCase();
                        if (url2.startsWith("@")) {
                            a().H3(lowerCase, eVar, 0, d(v86Var, characterStyle));
                            return;
                        } else {
                            g(url2, characterStyle, v86Var, false);
                            return;
                        }
                    }
                    if (url2.startsWith("#") || url2.startsWith("$")) {
                        eVar.presentFragment(new wg5(url2, this.b));
                    } else {
                        g(url2, characterStyle, v86Var, false);
                    }
                }
            }
        }
    }

    public final void g(String str, CharacterStyle characterStyle, v86 v86Var, boolean z) {
        pqb pqbVar;
        ep7 ep7Var = this.a;
        if (z || hl.E3(str)) {
            jj.o0(ep7Var, str, true, true, true, (!(characterStyle instanceof gcc) || (pqbVar = ((gcc) characterStyle).a) == null || (pqbVar.a & 1024) == 0) ? false : true, d(v86Var, characterStyle), null, this.b);
        } else {
            n01.s(ep7Var.getParentActivity(), Uri.parse(str), true, true, d(v86Var, characterStyle));
        }
    }

    public final void h(dy9 dy9Var, jw5 jw5Var, v86 v86Var, CharacterStyle characterStyle, SpannableString spannableString) {
        Layout layout;
        RectF rectF;
        Layout layout2;
        int i;
        dy9Var.e(jw5Var);
        int v0 = xrb.v0(xrb.d6, this.b);
        if (characterStyle != null && (layout = v86Var.getLayout()) != null && (layout.getText() instanceof Spanned)) {
            int spanStart = ((Spanned) layout.getText()).getSpanStart(characterStyle);
            int spanEnd = ((Spanned) layout.getText()).getSpanEnd(characterStyle);
            if (spanStart >= 0 && spanEnd > spanStart) {
                float totalPaddingLeft = v86Var.getTotalPaddingLeft() - v86Var.getScrollX();
                float totalPaddingTop = v86Var.getTotalPaddingTop() - v86Var.getScrollY();
                if (spannableString != null) {
                    int lineForOffset = layout.getLineForOffset(spanStart);
                    totalPaddingTop += layout.getLineTop(lineForOffset);
                    float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
                    float lineWidth = layout.getLineWidth(lineForOffset);
                    l86 l86Var = new l86(true);
                    l86Var.d(layout, spanStart, 0.0f);
                    layout.getSelectionPath(spanStart, spanEnd, l86Var);
                    RectF rectF2 = new RectF();
                    l86Var.computeBounds(rectF2, true);
                    Layout f5 = a77.f5(1.0f, 0.0f, layout.getWidth(), Layout.Alignment.ALIGN_NORMAL, layout.getPaint(), spannableString, false);
                    int length = spannableString.length();
                    float width = f5.getWidth();
                    float f = 0.0f;
                    for (int i2 = 0; i2 < f5.getLineCount(); i2++) {
                        width = Math.min(width, f5.getLineLeft(i2));
                        f = Math.max(f, f5.getLineRight(i2));
                    }
                    totalPaddingLeft += Math.max(0.0f, Math.min(primaryHorizontal, lineWidth - Math.max(0.0f, f - width)));
                    rectF = rectF2;
                    spanEnd = length;
                    spanStart = 0;
                    layout2 = f5;
                } else {
                    rectF = null;
                    layout2 = layout;
                }
                Paint paint = new Paint(1);
                paint.setColor(v0);
                paint.setPathEffect(new CornerPathEffect(hl.M(5.0f)));
                l86 l86Var2 = new l86(true);
                l86Var2.c = true;
                l86Var2.d(layout2, spanStart, 0.0f);
                layout2.getSelectionPath(spanStart, spanEnd, l86Var2);
                l86Var2.a();
                RectF rectF3 = new RectF();
                l86Var2.computeBounds(rectF3, true);
                TextPaint textPaint = new TextPaint(layout2.getPaint());
                textPaint.set(layout2.getPaint());
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(hm.cloneSpans(layout2.getText(), -1, textPaint.getFontMetricsInt()));
                if (spanStart > 0) {
                    i = 0;
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(0), 0, spanStart, 33);
                } else {
                    i = 0;
                }
                if (spanEnd < spannableStringBuilder.length()) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(i), spanEnd, spannableStringBuilder.length(), 33);
                }
                StaticLayout f52 = spannableString != null ? a77.f5(1.0f, 0.0f, layout2.getWidth(), Layout.Alignment.ALIGN_NORMAL, textPaint, spannableStringBuilder, false) : StaticLayout.Builder.obtain(spannableStringBuilder, 0, spannableStringBuilder.length(), textPaint, Math.max(1, layout2.getWidth())).setAlignment(layout2.getAlignment()).setLineSpacing(v86Var.getLineSpacingExtra(), v86Var.getLineSpacingMultiplier()).setIncludePad(v86Var.getIncludeFontPadding()).setBreakStrategy(v86Var.getBreakStrategy()).setHyphenationFrequency(v86Var.getHyphenationFrequency()).build();
                int[] iArr = new int[2];
                v86Var.getLocationOnScreen(iArr);
                dy9Var.F = new by9(l86Var2, new int[]{iArr[0] + ((int) totalPaddingLeft), iArr[1] + ((int) totalPaddingTop)}, paint, f52);
                int M = (int) ((hl.M(5.0f) / 2.0f) + iArr[0] + totalPaddingLeft + rectF3.left);
                int i3 = (int) (iArr[1] + totalPaddingTop + rectF3.top);
                dy9Var.F.setBounds(M, i3, ((int) rectF3.width()) + M, ((int) rectF3.height()) + i3);
                if (spannableString != null) {
                    float f2 = M;
                    float width2 = rectF3.width() + f2;
                    Point point = hl.q;
                    if (width2 > point.x - hl.M(8.0f)) {
                        dy9Var.I -= (rectF3.width() + f2) - (point.x - hl.M(8.0f));
                    }
                    float f3 = i3;
                    if (rectF3.height() + f3 > ((point.y - hl.m) - hl.n) - hl.M(8.0f)) {
                        dy9Var.J -= (rectF3.height() + f3) - (((point.y - hl.m) - hl.n) - hl.M(8.0f));
                    }
                    if (rectF != null) {
                        dy9Var.K = rectF.width() / rectF3.width();
                        dy9Var.L = rectF.height() / rectF3.height();
                    }
                }
            }
        }
        this.a.showDialog(dy9Var);
    }

    public final void i(v86 v86Var, CharacterStyle characterStyle, String str) {
        dt1 d = d(v86Var, characterStyle);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.a.getCurrentAccount());
        TLRPC.TL_payments_getBankCardData tL_payments_getBankCardData = new TLRPC.TL_payments_getBankCardData();
        tL_payments_getBankCardData.number = str;
        d.b = new kt2(connectionsManager, connectionsManager.sendRequest(tL_payments_getBankCardData, new in0((Object) this, (Object) d, (Object) v86Var, (Object) str, (Object) characterStyle, (byte) 12), null, null, 0, a().s3, 1, true), (byte) 4);
        d.d();
    }

    public final void j(v86 v86Var, a77 a77Var, ArrayList arrayList, CharacterStyle characterStyle, TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate) {
        if (tL_messageEntityFormattedDate == null || a77Var == null) {
            return;
        }
        ArrayList arrayList2 = (arrayList == null || arrayList.isEmpty()) ? new ArrayList(Collections.singletonList(a77Var)) : arrayList;
        ep7 ep7Var = this.a;
        long e = wec.h(ep7Var.getCurrentAccount()).e();
        String A = xd6.A(tL_messageEntityFormattedDate, System.currentTimeMillis(), Locale.getDefault(), true);
        jw5 L = jw5.L(ep7Var, v86Var);
        dy9 e2 = e(L);
        L.b(R.drawable.msg_copy, xd6.M0(2131746051, null), new kp7(this, e2, A, (byte) 3), false);
        L.b(R.drawable.msg_calendar2, xd6.M0(2131746052, null), new ib7((Object) this, (Object) L, (Object) a77Var, A, (TLObject) tL_messageEntityFormattedDate, (Object) e2, (byte) 22), false);
        L.b(R.drawable.msg_notifications, xd6.M0(2131746050, null), new pm1((Object) this, (Object) L, e, (Object) tL_messageEntityFormattedDate, (Object) arrayList2, (Object) e2, (byte) 3), false);
        SpannableString spannableString = new SpannableString(A);
        spannableString.setSpan(characterStyle, 0, spannableString.length(), 33);
        h(e2, L, v86Var, characterStyle, spannableString);
    }

    public final void k(v86 v86Var, a77 a77Var, ArrayList arrayList, CharacterStyle characterStyle, final String str) {
        qf7 qf7Var;
        boolean z;
        CharacterStyle characterStyle2;
        boolean z2;
        final qf7 qf7Var2;
        final Activity activity;
        ep7 ep7Var;
        int i;
        SpannableString spannableString;
        v86 v86Var2;
        np7 np7Var;
        SpannableString spannableString2;
        CharacterStyle characterStyle3;
        jw5 jw5Var;
        dy9 dy9Var;
        SpannableString spannableString3;
        ep7 ep7Var2 = this.a;
        Activity parentActivity = ep7Var2.getParentActivity();
        qf7 qf7Var3 = new qf7((Object) this, (Object) a77Var, (Object) characterStyle, (byte) 15);
        jw5 L = jw5.L(ep7Var2, v86Var);
        dy9 e = e(L);
        boolean g = n01.g(Uri.parse(str), false, null);
        boolean T2 = a().T2(str);
        if (!T2 || g) {
            qf7Var = qf7Var3;
            z = false;
        } else {
            qf7Var = qf7Var3;
            z = true;
        }
        boolean z3 = str.startsWith("#") || str.startsWith("$");
        boolean startsWith = str.startsWith("mailto:");
        if (startsWith) {
            characterStyle2 = characterStyle;
            z2 = z;
            qf7Var2 = qf7Var;
            activity = parentActivity;
            ep7Var = ep7Var2;
            i = R.drawable.msg_openin;
        } else {
            int i2 = (!z || z3) ? R.drawable.msg_openin : R.drawable.menu_website;
            String M0 = xd6.M0((!z || z3) ? 2131747536 : 2131747510, null);
            boolean z4 = z3;
            characterStyle2 = characterStyle;
            ep7Var = ep7Var2;
            i = R.drawable.msg_openin;
            kb7 kb7Var = new kb7(this, z, z4, qf7Var, parentActivity, str, a77Var, characterStyle2, v86Var, arrayList);
            z2 = z;
            z3 = z4;
            qf7Var2 = qf7Var;
            activity = parentActivity;
            L.b(i2, M0, kb7Var, false);
        }
        if ((z2 && !z3) || startsWith) {
            final byte b = 0;
            L.b(i, xd6.M0(2131747512, null), new Runnable(this) { // from class: mp7
                public final /* synthetic */ np7 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b) {
                        case 0:
                            np7 np7Var2 = this.b;
                            boolean R2 = np7Var2.a().R2(true);
                            qf7 qf7Var4 = qf7Var2;
                            Activity activity2 = activity;
                            String str2 = str;
                            if (!R2) {
                                jj.l0(activity2, np7Var2.b, str2, true, new nu0((Object) np7Var2, str2, (Object) qf7Var4, (Object) activity2, (byte) 13));
                                break;
                            } else {
                                qf7Var4.run();
                                n01.o(activity2, str2, false, null);
                                break;
                            }
                        default:
                            np7 np7Var3 = this.b;
                            boolean R22 = np7Var3.a().R2(false);
                            qf7 qf7Var5 = qf7Var2;
                            String str3 = str;
                            if (!R22) {
                                trb trbVar = np7Var3.b;
                                Activity activity3 = activity;
                                jj.l0(activity3, trbVar, str3, false, new p(np7Var3, str3, qf7Var5, activity3));
                                break;
                            } else {
                                qf7Var5.run();
                                n01.p(str3);
                                break;
                            }
                    }
                }
            }, false);
        } else if (!startsWith && !z3 && !g && !T2) {
            final byte b2 = 1;
            L.b(R.drawable.menu_website, xd6.M0(2131747510, null), new Runnable(this) { // from class: mp7
                public final /* synthetic */ np7 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b2) {
                        case 0:
                            np7 np7Var2 = this.b;
                            boolean R2 = np7Var2.a().R2(true);
                            qf7 qf7Var4 = qf7Var2;
                            Activity activity2 = activity;
                            String str2 = str;
                            if (!R2) {
                                jj.l0(activity2, np7Var2.b, str2, true, new nu0((Object) np7Var2, str2, (Object) qf7Var4, (Object) activity2, (byte) 13));
                                break;
                            } else {
                                qf7Var4.run();
                                n01.o(activity2, str2, false, null);
                                break;
                            }
                        default:
                            np7 np7Var3 = this.b;
                            boolean R22 = np7Var3.a().R2(false);
                            qf7 qf7Var5 = qf7Var2;
                            String str3 = str;
                            if (!R22) {
                                trb trbVar = np7Var3.b;
                                Activity activity3 = activity;
                                jj.l0(activity3, trbVar, str3, false, new p(np7Var3, str3, qf7Var5, activity3));
                                break;
                            } else {
                                qf7Var5.run();
                                n01.p(str3);
                                break;
                            }
                    }
                }
            }, false);
        }
        boolean z5 = z3;
        L.b(R.drawable.msg_copy, xd6.M0(z3 ? 2131751720 : startsWith ? 2131751718 : 2131751719, null), new da1((Object) this, startsWith, str, z5, (byte) 4), false);
        byte b3 = 7;
        if (!T2 || z5 || startsWith || str.startsWith("tg:") || !(ep7Var.getFragmentView() instanceof FrameLayout)) {
            spannableString = null;
        } else {
            spannableString = null;
            L.b(R.drawable.outline_saved_24, xd6.M0(2131742491, null), new ip7(this, str, b3), false);
        }
        if (startsWith) {
            spannableString3 = new SpannableString(str.substring(7));
            spannableString3.setSpan(characterStyle2, 0, spannableString3.length(), 33);
        } else {
            if (!(characterStyle2 instanceof gcc)) {
                v86Var2 = v86Var;
                np7Var = this;
                spannableString2 = spannableString;
                characterStyle3 = characterStyle2;
                jw5Var = L;
                dy9Var = e;
                np7Var.h(dy9Var, jw5Var, v86Var2, characterStyle3, spannableString2);
            }
            String d = n01.d(((gcc) characterStyle2).getURL(), true);
            if (d.length() > 204) {
                d = d.substring(0, lq7.h3).concat("…");
            }
            spannableString3 = new SpannableString(d);
            spannableString3.setSpan(characterStyle2, 0, spannableString3.length(), 33);
        }
        v86Var2 = v86Var;
        np7Var = this;
        characterStyle3 = characterStyle2;
        jw5Var = L;
        dy9Var = e;
        spannableString2 = spannableString3;
        np7Var.h(dy9Var, jw5Var, v86Var2, characterStyle3, spannableString2);
    }

    public final void l(v86 v86Var, CharacterStyle characterStyle, String str) {
        dt1 d = d(v86Var, characterStyle);
        ep7 ep7Var = this.a;
        wv2 r = wv2.r(ep7Var.getCurrentAccount());
        TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) r.l0.get(ka8.h(str, false));
        o65 o65Var = new o65(this, v86Var, str, tL_contact, r, characterStyle, (byte) 4);
        if (tL_contact != null) {
            TLRPC.User X1 = a().X1(Long.valueOf(tL_contact.user_id));
            if (X1 != null) {
                o65Var.a(X1);
                return;
            } else {
                ep7Var.getMessagesStorage().a.c(new qf7((Object) this, (Object) tL_contact, (Object) o65Var, (byte) 16));
                return;
            }
        }
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(ep7Var.getCurrentAccount());
        TLRPC.TL_contacts_resolvePhone tL_contacts_resolvePhone = new TLRPC.TL_contacts_resolvePhone();
        tL_contacts_resolvePhone.phone = ka8.h(str, false);
        d.b = new kt2(connectionsManager, connectionsManager.sendRequest(tL_contacts_resolvePhone, new n85(this, d, o65Var, (byte) 24)), (byte) 5);
        d.d();
    }

    public final void m(v86 v86Var, CharacterStyle characterStyle, String str) {
        c D = c.D(this.a.getCurrentAccount());
        boolean isValidAddress = WalletEngine2.isValidAddress(str);
        TLRPC.User[] userArr = new TLRPC.User[1];
        qaa qaaVar = new qaa(this, v86Var, isValidAddress, str, userArr, characterStyle);
        if (!isValidAddress) {
            qaaVar.run();
            return;
        }
        dt1 d = d(v86Var, characterStyle);
        boolean[] zArr = {false};
        if (d != null) {
            d.b = new qm1(zArr, (byte) 7);
            d.d();
        }
        D.m0(new rm1(this, zArr, d, userArr, qaaVar, (byte) 8), str);
    }
}
