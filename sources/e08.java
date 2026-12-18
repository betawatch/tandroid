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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class e08 {
    public final pz7 a;
    public final f6c b;
    public final vw6 c;
    public zu1 d;

    public e08(pz7 pz7Var, f6c f6cVar, vw6 vw6Var) {
        this.a = pz7Var;
        this.b = f6cVar;
        this.c = vw6Var;
    }

    public final ep7 a() {
        return ep7.s1(this.a.getCurrentAccount());
    }

    public final void b(ug7 ug7Var, crc crcVar) {
        if (ug7Var != null) {
            TLRPC.Message message = ug7Var.k;
            if (message != null && message.noforwards) {
                return;
            }
            ep7 a = a();
            if (a.m2(a.M0(Long.valueOf(-ug7.B0(ug7Var.k))))) {
                return;
            }
        }
        crcVar.a();
        d51.b0(this.a).i(on6.M0(2131743714, null)).j();
    }

    public final boolean c(ug7 ug7Var, CharacterStyle characterStyle) {
        if (characterStyle instanceof ClickableSpan) {
            return ((kz7) this.c.b).X1(ug7Var, (ClickableSpan) characterStyle);
        }
        return false;
    }

    public final zu1 d(mi6 mi6Var, CharacterStyle characterStyle) {
        zu1 zu1Var = this.d;
        if (zu1Var != null) {
            zu1Var.a(true);
            this.d = null;
        }
        if (mi6Var == null || characterStyle == null) {
            return null;
        }
        zu1 zu1Var2 = new zu1(mi6Var, characterStyle);
        this.d = zu1Var2;
        return zu1Var2;
    }

    public final cba e(y56 y56Var) {
        cba cbaVar = new cba(this.a.getParentActivity(), this.b);
        y56Var.p = new go1(cbaVar, (byte) 0);
        return cbaVar;
    }

    public final void f(mi6 mi6Var, ug7 ug7Var, ArrayList arrayList, CharacterStyle characterStyle, boolean z) {
        if (characterStyle != null) {
            e eVar = this.a;
            if (eVar.getParentActivity() != null) {
                if (characterStyle instanceof crc) {
                    b(ug7Var, (crc) characterStyle);
                    return;
                }
                if (characterStyle instanceof grc) {
                    TLRPC.User X1 = a().X1(Utilities.A(((grc) characterStyle).getURL()));
                    if (X1 != null) {
                        a().J3(X1, null, eVar, 0);
                        return;
                    }
                    return;
                }
                if (characterStyle instanceof hw4) {
                    hw4 hw4Var = (hw4) characterStyle;
                    j(mi6Var, ug7Var, arrayList, hw4Var, hw4Var.b);
                    return;
                }
                if (!(characterStyle instanceof drc)) {
                    if (!(characterStyle instanceof URLSpan)) {
                        if (characterStyle instanceof ClickableSpan) {
                            ((ClickableSpan) characterStyle).onClick(mi6Var);
                            return;
                        }
                        return;
                    }
                    String url = ((URLSpan) characterStyle).getURL();
                    if (url != null) {
                        if (url.startsWith("tel:")) {
                            l(mi6Var, characterStyle, url.substring(4));
                            return;
                        }
                        if (!url.matches("(?i)^(https?://)?(t\\.me|telegram\\.me|telegram\\.dog)/getpremium([/?#].*)?$")) {
                            g(url, characterStyle, mi6Var, l21.A(url) ? false : !z && (((characterStyle instanceof frc) && !url.startsWith("mailto:")) || cm.G3(url)));
                            return;
                        }
                        Activity parentActivity = eVar.getParentActivity();
                        if (!url.contains("://")) {
                            url = "https://".concat(url);
                        }
                        l21.u(parentActivity, url);
                        return;
                    }
                    return;
                }
                String url2 = ((drc) characterStyle).getURL();
                if (url2 != null) {
                    if (url2.startsWith("tel:")) {
                        l(mi6Var, characterStyle, url2.substring(4));
                        return;
                    }
                    if (url2.startsWith("tonaddress:")) {
                        m(mi6Var, characterStyle, url2.substring(11));
                        return;
                    }
                    if (url2.startsWith("card:")) {
                        i(mi6Var, characterStyle, url2.substring(5));
                        return;
                    }
                    if (url2.startsWith("/") || url2.startsWith(MediaStreamTrack.VIDEO_TRACK_KIND) || url2.startsWith(MediaStreamTrack.AUDIO_TRACK_KIND)) {
                        return;
                    }
                    String c = l21.c(url2);
                    if (c != null) {
                        String lowerCase = c.toLowerCase();
                        if (url2.startsWith("@")) {
                            a().I3(lowerCase, eVar, 0, d(mi6Var, characterStyle));
                            return;
                        } else {
                            g(url2, characterStyle, mi6Var, false);
                            return;
                        }
                    }
                    if (url2.startsWith("#") || url2.startsWith("$")) {
                        eVar.presentFragment(new yp5(url2, this.b));
                    } else {
                        g(url2, characterStyle, mi6Var, false);
                    }
                }
            }
        }
    }

    public final void g(String str, CharacterStyle characterStyle, mi6 mi6Var, boolean z) {
        a5c a5cVar;
        pz7 pz7Var = this.a;
        if (z || cm.G3(str)) {
            ek.o0(pz7Var, str, true, true, true, (!(characterStyle instanceof frc) || (a5cVar = ((frc) characterStyle).a) == null || (a5cVar.a & 1024) == 0) ? false : true, d(mi6Var, characterStyle), null, this.b);
        } else {
            l21.s(pz7Var.getParentActivity(), Uri.parse(str), true, true, d(mi6Var, characterStyle));
        }
    }

    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v5 */
    public final void h(cba cbaVar, y56 y56Var, mi6 mi6Var, CharacterStyle characterStyle, SpannableString spannableString) {
        Layout layout;
        RectF rectF;
        Layout layout2;
        ?? r13;
        cbaVar.e(y56Var);
        int u0 = j6c.u0(j6c.X5, this.b);
        if (characterStyle != null && (layout = mi6Var.getLayout()) != null && (layout.getText() instanceof Spanned)) {
            int spanStart = ((Spanned) layout.getText()).getSpanStart(characterStyle);
            int spanEnd = ((Spanned) layout.getText()).getSpanEnd(characterStyle);
            if (spanStart >= 0 && spanEnd > spanStart) {
                float totalPaddingLeft = mi6Var.getTotalPaddingLeft() - mi6Var.getScrollX();
                float totalPaddingTop = mi6Var.getTotalPaddingTop() - mi6Var.getScrollY();
                if (spannableString != null) {
                    int lineForOffset = layout.getLineForOffset(spanStart);
                    totalPaddingTop += layout.getLineTop(lineForOffset);
                    float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
                    float lineWidth = layout.getLineWidth(lineForOffset);
                    ci6 ci6Var = new ci6(true);
                    ci6Var.d(layout, spanStart, 0.0f);
                    layout.getSelectionPath(spanStart, spanEnd, ci6Var);
                    RectF rectF2 = new RectF();
                    ci6Var.computeBounds(rectF2, true);
                    Layout n5 = ug7.n5(spannableString, layout.getPaint(), layout.getWidth(), 0.0f, false);
                    int length = spannableString.length();
                    float width = n5.getWidth();
                    float f = 0.0f;
                    for (int i = 0; i < n5.getLineCount(); i++) {
                        width = Math.min(width, n5.getLineLeft(i));
                        f = Math.max(f, n5.getLineRight(i));
                    }
                    totalPaddingLeft += Math.max(0.0f, Math.min(primaryHorizontal, lineWidth - Math.max(0.0f, f - width)));
                    rectF = rectF2;
                    spanEnd = length;
                    spanStart = 0;
                    layout2 = n5;
                } else {
                    rectF = null;
                    layout2 = layout;
                }
                Paint paint = new Paint(1);
                paint.setColor(u0);
                paint.setPathEffect(new CornerPathEffect(cm.M(5.0f)));
                ci6 ci6Var2 = new ci6(true);
                ci6Var2.c = true;
                ci6Var2.d(layout2, spanStart, 0.0f);
                layout2.getSelectionPath(spanStart, spanEnd, ci6Var2);
                ci6Var2.a();
                RectF rectF3 = new RectF();
                ci6Var2.computeBounds(rectF3, true);
                TextPaint textPaint = new TextPaint(layout2.getPaint());
                textPaint.set(layout2.getPaint());
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(cn.cloneSpans(layout2.getText(), -1, textPaint.getFontMetricsInt()));
                if (spanStart > 0) {
                    r13 = 0;
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(0), 0, spanStart, 33);
                } else {
                    r13 = 0;
                }
                if (spanEnd < spannableStringBuilder.length()) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan((int) r13), spanEnd, spannableStringBuilder.length(), 33);
                }
                StaticLayout n52 = spannableString != null ? ug7.n5(spannableStringBuilder, textPaint, layout2.getWidth(), 0.0f, r13) : StaticLayout.Builder.obtain(spannableStringBuilder, r13, spannableStringBuilder.length(), textPaint, Math.max(1, layout2.getWidth())).setAlignment(layout2.getAlignment()).setLineSpacing(mi6Var.getLineSpacingExtra(), mi6Var.getLineSpacingMultiplier()).setIncludePad(mi6Var.getIncludeFontPadding()).setBreakStrategy(mi6Var.getBreakStrategy()).setHyphenationFrequency(mi6Var.getHyphenationFrequency()).build();
                int[] iArr = new int[2];
                mi6Var.getLocationOnScreen(iArr);
                cbaVar.I = new aba(ci6Var2, new int[]{iArr[0] + ((int) totalPaddingLeft), iArr[1] + ((int) totalPaddingTop)}, paint, n52);
                int M = (int) ((cm.M(5.0f) / 2.0f) + iArr[0] + totalPaddingLeft + rectF3.left);
                int i2 = (int) (iArr[1] + totalPaddingTop + rectF3.top);
                cbaVar.I.setBounds(M, i2, ((int) rectF3.width()) + M, ((int) rectF3.height()) + i2);
                if (spannableString != null) {
                    float f2 = M;
                    float width2 = rectF3.width() + f2;
                    Point point = cm.q;
                    if (width2 > point.x - cm.M(8.0f)) {
                        cbaVar.L -= (rectF3.width() + f2) - (point.x - cm.M(8.0f));
                    }
                    float f3 = i2;
                    if (rectF3.height() + f3 > ((point.y - cm.m) - cm.n) - cm.M(8.0f)) {
                        cbaVar.M -= (rectF3.height() + f3) - (((point.y - cm.m) - cm.n) - cm.M(8.0f));
                    }
                    if (rectF != null) {
                        cbaVar.N = rectF.width() / rectF3.width();
                        cbaVar.O = rectF.height() / rectF3.height();
                    }
                }
            }
        }
        this.a.showDialog(cbaVar);
    }

    public final void i(mi6 mi6Var, CharacterStyle characterStyle, String str) {
        zu1 d = d(mi6Var, characterStyle);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.a.getCurrentAccount());
        TLRPC.TL_payments_getBankCardData tL_payments_getBankCardData = new TLRPC.TL_payments_getBankCardData();
        tL_payments_getBankCardData.number = str;
        d.b = new ww2(connectionsManager, connectionsManager.sendRequest(tL_payments_getBankCardData, new hp0((Object) this, (Object) d, (Object) mi6Var, (Object) str, (Object) characterStyle, (byte) 12), null, null, 0, a().x3, 1, true), (byte) 4);
        d.d();
    }

    public final void j(mi6 mi6Var, ug7 ug7Var, ArrayList arrayList, CharacterStyle characterStyle, TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate) {
        if (tL_messageEntityFormattedDate == null || ug7Var == null) {
            return;
        }
        ArrayList arrayList2 = (arrayList == null || arrayList.isEmpty()) ? new ArrayList(Collections.singletonList(ug7Var)) : arrayList;
        pz7 pz7Var = this.a;
        long e = ztc.h(pz7Var.getCurrentAccount()).e();
        String A = on6.A(tL_messageEntityFormattedDate, System.currentTimeMillis(), Locale.getDefault(), true);
        y56 L = y56.L(pz7Var, mi6Var);
        cba e2 = e(L);
        L.b(R.drawable.msg_copy, on6.M0(2131745938, null), new b08(this, e2, A, (byte) 3), false);
        L.b(R.drawable.msg_calendar2, on6.M0(2131745939, null), new rl7((Object) this, (Object) L, (Object) ug7Var, A, (TLObject) tL_messageEntityFormattedDate, (Object) e2, (byte) 23), false);
        L.b(R.drawable.msg_notifications, on6.M0(2131745937, null), new qo1((Object) this, (Object) L, e, (Object) tL_messageEntityFormattedDate, (Object) arrayList2, (Object) e2, (byte) 3), false);
        SpannableString spannableString = new SpannableString(A);
        spannableString.setSpan(characterStyle, 0, spannableString.length(), 33);
        h(e2, L, mi6Var, characterStyle, spannableString);
    }

    public final void k(mi6 mi6Var, ug7 ug7Var, ArrayList arrayList, CharacterStyle characterStyle, final String str) {
        ln7 ln7Var;
        boolean z;
        CharacterStyle characterStyle2;
        boolean z2;
        final ln7 ln7Var2;
        final Activity activity;
        pz7 pz7Var;
        int i;
        SpannableString spannableString;
        mi6 mi6Var2;
        e08 e08Var;
        SpannableString spannableString2;
        CharacterStyle characterStyle3;
        y56 y56Var;
        cba cbaVar;
        SpannableString spannableString3;
        pz7 pz7Var2 = this.a;
        Activity parentActivity = pz7Var2.getParentActivity();
        ln7 ln7Var3 = new ln7((Object) this, (Object) ug7Var, (Object) characterStyle, (byte) 18);
        y56 L = y56.L(pz7Var2, mi6Var);
        cba e = e(L);
        boolean g = l21.g(Uri.parse(str), false, null);
        boolean T2 = a().T2(str);
        if (!T2 || g) {
            ln7Var = ln7Var3;
            z = false;
        } else {
            ln7Var = ln7Var3;
            z = true;
        }
        boolean z3 = str.startsWith("#") || str.startsWith("$");
        boolean startsWith = str.startsWith("mailto:");
        if (startsWith) {
            characterStyle2 = characterStyle;
            z2 = z;
            ln7Var2 = ln7Var;
            activity = parentActivity;
            pz7Var = pz7Var2;
            i = R.drawable.msg_openin;
        } else {
            int i2 = (!z || z3) ? R.drawable.msg_openin : R.drawable.menu_website;
            String M0 = on6.M0((!z || z3) ? 2131747423 : 2131747397, null);
            boolean z4 = z3;
            characterStyle2 = characterStyle;
            pz7Var = pz7Var2;
            i = R.drawable.msg_openin;
            fl7 fl7Var = new fl7(this, z, z4, ln7Var, parentActivity, str, ug7Var, characterStyle2, mi6Var, arrayList);
            z2 = z;
            z3 = z4;
            ln7Var2 = ln7Var;
            activity = parentActivity;
            L.b(i2, M0, fl7Var, false);
        }
        if ((z2 && !z3) || startsWith) {
            final byte b = 0;
            L.b(i, on6.M0(2131747399, null), new Runnable(this) { // from class: d08
                public final /* synthetic */ e08 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b) {
                        case 0:
                            e08 e08Var2 = this.b;
                            boolean R2 = e08Var2.a().R2(true);
                            ln7 ln7Var4 = ln7Var2;
                            Activity activity2 = activity;
                            String str2 = str;
                            if (!R2) {
                                ek.l0(activity2, e08Var2.b, str2, true, new kw0((Object) e08Var2, str2, (Object) ln7Var4, (Object) activity2, (byte) 13));
                                break;
                            } else {
                                ln7Var4.run();
                                l21.o(activity2, str2, false, null);
                                break;
                            }
                        default:
                            e08 e08Var3 = this.b;
                            boolean R22 = e08Var3.a().R2(false);
                            ln7 ln7Var5 = ln7Var2;
                            String str3 = str;
                            if (!R22) {
                                f6c f6cVar = e08Var3.b;
                                Activity activity3 = activity;
                                ek.l0(activity3, f6cVar, str3, false, new o(e08Var3, str3, ln7Var5, activity3));
                                break;
                            } else {
                                ln7Var5.run();
                                l21.p(str3);
                                break;
                            }
                    }
                }
            }, false);
        } else if (!startsWith && !z3 && !g && !T2) {
            final byte b2 = 1;
            L.b(R.drawable.menu_website, on6.M0(2131747397, null), new Runnable(this) { // from class: d08
                public final /* synthetic */ e08 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b2) {
                        case 0:
                            e08 e08Var2 = this.b;
                            boolean R2 = e08Var2.a().R2(true);
                            ln7 ln7Var4 = ln7Var2;
                            Activity activity2 = activity;
                            String str2 = str;
                            if (!R2) {
                                ek.l0(activity2, e08Var2.b, str2, true, new kw0((Object) e08Var2, str2, (Object) ln7Var4, (Object) activity2, (byte) 13));
                                break;
                            } else {
                                ln7Var4.run();
                                l21.o(activity2, str2, false, null);
                                break;
                            }
                        default:
                            e08 e08Var3 = this.b;
                            boolean R22 = e08Var3.a().R2(false);
                            ln7 ln7Var5 = ln7Var2;
                            String str3 = str;
                            if (!R22) {
                                f6c f6cVar = e08Var3.b;
                                Activity activity3 = activity;
                                ek.l0(activity3, f6cVar, str3, false, new o(e08Var3, str3, ln7Var5, activity3));
                                break;
                            } else {
                                ln7Var5.run();
                                l21.p(str3);
                                break;
                            }
                    }
                }
            }, false);
        }
        boolean z5 = z3;
        L.b(R.drawable.msg_copy, on6.M0(z3 ? 2131751722 : startsWith ? 2131751720 : 2131751721, null), new gc1((Object) this, startsWith, str, z5, (byte) 4), false);
        byte b3 = 7;
        if (!T2 || z5 || startsWith || str.startsWith("tg:") || !(pz7Var.getFragmentView() instanceof FrameLayout)) {
            spannableString = null;
        } else {
            spannableString = null;
            L.b(R.drawable.outline_saved_24, on6.M0(2131742360, null), new zz7(this, str, b3), false);
        }
        if (startsWith) {
            spannableString3 = new SpannableString(str.substring(7));
            spannableString3.setSpan(characterStyle2, 0, spannableString3.length(), 33);
        } else {
            if (!(characterStyle2 instanceof frc)) {
                mi6Var2 = mi6Var;
                e08Var = this;
                spannableString2 = spannableString;
                characterStyle3 = characterStyle2;
                y56Var = L;
                cbaVar = e;
                e08Var.h(cbaVar, y56Var, mi6Var2, characterStyle3, spannableString2);
            }
            String d = l21.d(((frc) characterStyle2).getURL(), true);
            if (d.length() > 204) {
                d = d.substring(0, v18.h3).concat("…");
            }
            spannableString3 = new SpannableString(d);
            spannableString3.setSpan(characterStyle2, 0, spannableString3.length(), 33);
        }
        mi6Var2 = mi6Var;
        e08Var = this;
        characterStyle3 = characterStyle2;
        y56Var = L;
        cbaVar = e;
        spannableString2 = spannableString3;
        e08Var.h(cbaVar, y56Var, mi6Var2, characterStyle3, spannableString2);
    }

    public final void l(mi6 mi6Var, CharacterStyle characterStyle, String str) {
        zu1 d = d(mi6Var, characterStyle);
        pz7 pz7Var = this.a;
        gz2 r = gz2.r(pz7Var.getCurrentAccount());
        TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) r.o0.get(om8.i(str, false));
        kf5 kf5Var = new kf5(this, mi6Var, str, tL_contact, r, characterStyle, (byte) 4);
        if (tL_contact != null) {
            TLRPC.User X1 = a().X1(Long.valueOf(tL_contact.user_id));
            if (X1 != null) {
                kf5Var.a(X1);
                return;
            } else {
                pz7Var.getMessagesStorage().a.b(new ln7((Object) this, (Object) tL_contact, (Object) kf5Var, (byte) 19));
                return;
            }
        }
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(pz7Var.getCurrentAccount());
        TLRPC.TL_contacts_resolvePhone tL_contacts_resolvePhone = new TLRPC.TL_contacts_resolvePhone();
        tL_contacts_resolvePhone.phone = om8.i(str, false);
        d.b = new ww2(connectionsManager, connectionsManager.sendRequest(tL_contacts_resolvePhone, new sh5(this, d, kf5Var, (byte) 27)), (byte) 5);
        d.d();
    }

    public final void m(mi6 mi6Var, CharacterStyle characterStyle, String str) {
        c D = c.D(this.a.getCurrentAccount());
        boolean isValidAddress = WalletEngine2.isValidAddress(str);
        TLRPC.User[] userArr = new TLRPC.User[1];
        una unaVar = new una(this, mi6Var, isValidAddress, str, userArr, characterStyle);
        if (!isValidAddress) {
            unaVar.run();
            return;
        }
        zu1 d = d(mi6Var, characterStyle);
        boolean[] zArr = {false};
        if (d != null) {
            d.b = new ro1(zArr, (byte) 7);
            d.d();
        }
        D.m0(new so1(this, zArr, d, userArr, unaVar, (byte) 8), str);
    }
}
