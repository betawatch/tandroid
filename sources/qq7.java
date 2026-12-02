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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class qq7 {
    public final hq7 a;
    public final atb b;
    public final gp6 c;
    public pt1 d;

    public qq7(hq7 hq7Var, atb atbVar, gp6 gp6Var) {
        this.a = hq7Var;
        this.b = atbVar;
        this.c = gp6Var;
    }

    public final fg7 a() {
        return fg7.s1(this.a.getCurrentAccount());
    }

    public final void b(z77 z77Var, kdc kdcVar) {
        if (z77Var != null) {
            TLRPC.Message message = z77Var.k;
            if (message != null && message.noforwards) {
                return;
            }
            fg7 a = a();
            if (a.m2(a.M0(Long.valueOf(-z77.B0(z77Var.k))))) {
                return;
            }
        }
        kdcVar.a();
        p31.b0(this.a).i(ue6.M0(2131743834, null)).j();
    }

    public final boolean c(z77 z77Var, CharacterStyle characterStyle) {
        if (characterStyle instanceof ClickableSpan) {
            return ((dq7) this.c.b).T1(z77Var, (ClickableSpan) characterStyle);
        }
        return false;
    }

    public final pt1 d(t96 t96Var, CharacterStyle characterStyle) {
        pt1 pt1Var = this.d;
        if (pt1Var != null) {
            pt1Var.a(true);
            this.d = null;
        }
        if (t96Var == null || characterStyle == null) {
            return null;
        }
        pt1 pt1Var2 = new pt1(t96Var, characterStyle);
        this.d = pt1Var2;
        return pt1Var2;
    }

    public final gz9 e(hx5 hx5Var) {
        gz9 gz9Var = new gz9(this.a.getParentActivity(), this.b);
        hx5Var.p = new rm1(gz9Var, (byte) 0);
        return gz9Var;
    }

    public final void f(t96 t96Var, z77 z77Var, ArrayList arrayList, CharacterStyle characterStyle, boolean z) {
        if (characterStyle != null) {
            e eVar = this.a;
            if (eVar.getParentActivity() != null) {
                if (characterStyle instanceof kdc) {
                    b(z77Var, (kdc) characterStyle);
                    return;
                }
                if (characterStyle instanceof odc) {
                    TLRPC.User X1 = a().X1(Utilities.A(((odc) characterStyle).getURL()));
                    if (X1 != null) {
                        a().I3(X1, null, eVar, 0);
                        return;
                    }
                    return;
                }
                if (characterStyle instanceof mq4) {
                    mq4 mq4Var = (mq4) characterStyle;
                    j(t96Var, z77Var, arrayList, mq4Var, mq4Var.b);
                    return;
                }
                if (!(characterStyle instanceof ldc)) {
                    if (!(characterStyle instanceof URLSpan)) {
                        if (characterStyle instanceof ClickableSpan) {
                            ((ClickableSpan) characterStyle).onClick(t96Var);
                            return;
                        }
                        return;
                    }
                    String url = ((URLSpan) characterStyle).getURL();
                    if (url != null) {
                        if (url.startsWith("tel:")) {
                            l(t96Var, characterStyle, url.substring(4));
                            return;
                        }
                        if (!url.matches("(?i)^(https?://)?(t\\.me|telegram\\.me|telegram\\.dog)/getpremium([/?#].*)?$")) {
                            g(url, characterStyle, t96Var, y01.A(url) ? false : !z && (((characterStyle instanceof ndc) && !url.startsWith("mailto:")) || gl.E3(url)));
                            return;
                        }
                        Activity parentActivity = eVar.getParentActivity();
                        if (!url.contains("://")) {
                            url = "https://".concat(url);
                        }
                        y01.u(parentActivity, url);
                        return;
                    }
                    return;
                }
                String url2 = ((ldc) characterStyle).getURL();
                if (url2 != null) {
                    if (url2.startsWith("tel:")) {
                        l(t96Var, characterStyle, url2.substring(4));
                        return;
                    }
                    if (url2.startsWith("tonaddress:")) {
                        m(t96Var, characterStyle, url2.substring(11));
                        return;
                    }
                    if (url2.startsWith("card:")) {
                        i(t96Var, characterStyle, url2.substring(5));
                        return;
                    }
                    if (url2.startsWith("/") || url2.startsWith(MediaStreamTrack.VIDEO_TRACK_KIND) || url2.startsWith(MediaStreamTrack.AUDIO_TRACK_KIND)) {
                        return;
                    }
                    String c = y01.c(url2);
                    if (c != null) {
                        String lowerCase = c.toLowerCase();
                        if (url2.startsWith("@")) {
                            a().H3(lowerCase, eVar, 0, d(t96Var, characterStyle));
                            return;
                        } else {
                            g(url2, characterStyle, t96Var, false);
                            return;
                        }
                    }
                    if (url2.startsWith("#") || url2.startsWith("$")) {
                        eVar.presentFragment(new th5(url2, this.b));
                    } else {
                        g(url2, characterStyle, t96Var, false);
                    }
                }
            }
        }
    }

    public final void g(String str, CharacterStyle characterStyle, t96 t96Var, boolean z) {
        wrb wrbVar;
        hq7 hq7Var = this.a;
        if (z || gl.E3(str)) {
            ij.o0(hq7Var, str, true, true, true, (!(characterStyle instanceof ndc) || (wrbVar = ((ndc) characterStyle).a) == null || (wrbVar.a & 1024) == 0) ? false : true, d(t96Var, characterStyle), null, this.b);
        } else {
            y01.s(hq7Var.getParentActivity(), Uri.parse(str), true, true, d(t96Var, characterStyle));
        }
    }

    public final void h(gz9 gz9Var, hx5 hx5Var, t96 t96Var, CharacterStyle characterStyle, SpannableString spannableString) {
        Layout layout;
        RectF rectF;
        Layout layout2;
        int i;
        gz9Var.e(hx5Var);
        int v0 = etb.v0(etb.d6, this.b);
        if (characterStyle != null && (layout = t96Var.getLayout()) != null && (layout.getText() instanceof Spanned)) {
            int spanStart = ((Spanned) layout.getText()).getSpanStart(characterStyle);
            int spanEnd = ((Spanned) layout.getText()).getSpanEnd(characterStyle);
            if (spanStart >= 0 && spanEnd > spanStart) {
                float totalPaddingLeft = t96Var.getTotalPaddingLeft() - t96Var.getScrollX();
                float totalPaddingTop = t96Var.getTotalPaddingTop() - t96Var.getScrollY();
                if (spannableString != null) {
                    int lineForOffset = layout.getLineForOffset(spanStart);
                    totalPaddingTop += layout.getLineTop(lineForOffset);
                    float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
                    float lineWidth = layout.getLineWidth(lineForOffset);
                    j96 j96Var = new j96(true);
                    j96Var.d(layout, spanStart, 0.0f);
                    layout.getSelectionPath(spanStart, spanEnd, j96Var);
                    RectF rectF2 = new RectF();
                    j96Var.computeBounds(rectF2, true);
                    Layout f5 = z77.f5(1.0f, 0.0f, layout.getWidth(), Layout.Alignment.ALIGN_NORMAL, layout.getPaint(), spannableString, false);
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
                paint.setPathEffect(new CornerPathEffect(gl.M(5.0f)));
                j96 j96Var2 = new j96(true);
                j96Var2.c = true;
                j96Var2.d(layout2, spanStart, 0.0f);
                layout2.getSelectionPath(spanStart, spanEnd, j96Var2);
                j96Var2.a();
                RectF rectF3 = new RectF();
                j96Var2.computeBounds(rectF3, true);
                TextPaint textPaint = new TextPaint(layout2.getPaint());
                textPaint.set(layout2.getPaint());
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(gm.cloneSpans(layout2.getText(), -1, textPaint.getFontMetricsInt()));
                if (spanStart > 0) {
                    i = 0;
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(0), 0, spanStart, 33);
                } else {
                    i = 0;
                }
                if (spanEnd < spannableStringBuilder.length()) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(i), spanEnd, spannableStringBuilder.length(), 33);
                }
                StaticLayout f52 = spannableString != null ? z77.f5(1.0f, 0.0f, layout2.getWidth(), Layout.Alignment.ALIGN_NORMAL, textPaint, spannableStringBuilder, false) : StaticLayout.Builder.obtain(spannableStringBuilder, 0, spannableStringBuilder.length(), textPaint, Math.max(1, layout2.getWidth())).setAlignment(layout2.getAlignment()).setLineSpacing(t96Var.getLineSpacingExtra(), t96Var.getLineSpacingMultiplier()).setIncludePad(t96Var.getIncludeFontPadding()).setBreakStrategy(t96Var.getBreakStrategy()).setHyphenationFrequency(t96Var.getHyphenationFrequency()).build();
                int[] iArr = new int[2];
                t96Var.getLocationOnScreen(iArr);
                gz9Var.F = new ez9(j96Var2, new int[]{iArr[0] + ((int) totalPaddingLeft), iArr[1] + ((int) totalPaddingTop)}, paint, f52);
                int M = (int) ((gl.M(5.0f) / 2.0f) + iArr[0] + totalPaddingLeft + rectF3.left);
                int i3 = (int) (iArr[1] + totalPaddingTop + rectF3.top);
                gz9Var.F.setBounds(M, i3, ((int) rectF3.width()) + M, ((int) rectF3.height()) + i3);
                if (spannableString != null) {
                    float f2 = M;
                    float width2 = rectF3.width() + f2;
                    Point point = gl.q;
                    if (width2 > point.x - gl.M(8.0f)) {
                        gz9Var.I -= (rectF3.width() + f2) - (point.x - gl.M(8.0f));
                    }
                    float f3 = i3;
                    if (rectF3.height() + f3 > ((point.y - gl.m) - gl.n) - gl.M(8.0f)) {
                        gz9Var.J -= (rectF3.height() + f3) - (((point.y - gl.m) - gl.n) - gl.M(8.0f));
                    }
                    if (rectF != null) {
                        gz9Var.K = rectF.width() / rectF3.width();
                        gz9Var.L = rectF.height() / rectF3.height();
                    }
                }
            }
        }
        this.a.showDialog(gz9Var);
    }

    public final void i(t96 t96Var, CharacterStyle characterStyle, String str) {
        pt1 d = d(t96Var, characterStyle);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.a.getCurrentAccount());
        TLRPC.TL_payments_getBankCardData tL_payments_getBankCardData = new TLRPC.TL_payments_getBankCardData();
        tL_payments_getBankCardData.number = str;
        d.b = new du2(connectionsManager, connectionsManager.sendRequest(tL_payments_getBankCardData, new tn0((Object) this, (Object) d, (Object) t96Var, (Object) str, (Object) characterStyle, (byte) 12), null, null, 0, a().s3, 1, true), (byte) 4);
        d.d();
    }

    public final void j(t96 t96Var, z77 z77Var, ArrayList arrayList, CharacterStyle characterStyle, TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate) {
        if (tL_messageEntityFormattedDate == null || z77Var == null) {
            return;
        }
        ArrayList arrayList2 = (arrayList == null || arrayList.isEmpty()) ? new ArrayList(Collections.singletonList(z77Var)) : arrayList;
        hq7 hq7Var = this.a;
        long e = dgc.h(hq7Var.getCurrentAccount()).e();
        String A = ue6.A(tL_messageEntityFormattedDate, System.currentTimeMillis(), Locale.getDefault(), true);
        hx5 L = hx5.L(hq7Var, t96Var);
        gz9 e2 = e(L);
        L.b(R.drawable.msg_copy, ue6.M0(2131746046, null), new nq7(this, e2, A, (byte) 3), false);
        L.b(R.drawable.msg_calendar2, ue6.M0(2131746047, null), new jc7((Object) this, (Object) L, (Object) z77Var, A, (TLObject) tL_messageEntityFormattedDate, (Object) e2, (byte) 22), false);
        L.b(R.drawable.msg_notifications, ue6.M0(2131746045, null), new bn1((Object) this, (Object) L, e, (Object) tL_messageEntityFormattedDate, (Object) arrayList2, (Object) e2, (byte) 3), false);
        SpannableString spannableString = new SpannableString(A);
        spannableString.setSpan(characterStyle, 0, spannableString.length(), 33);
        h(e2, L, t96Var, characterStyle, spannableString);
    }

    public final void k(t96 t96Var, z77 z77Var, ArrayList arrayList, CharacterStyle characterStyle, final String str) {
        ah7 ah7Var;
        boolean z;
        CharacterStyle characterStyle2;
        boolean z2;
        final ah7 ah7Var2;
        final Activity activity;
        hq7 hq7Var;
        int i;
        SpannableString spannableString;
        t96 t96Var2;
        qq7 qq7Var;
        SpannableString spannableString2;
        CharacterStyle characterStyle3;
        hx5 hx5Var;
        gz9 gz9Var;
        SpannableString spannableString3;
        hq7 hq7Var2 = this.a;
        Activity parentActivity = hq7Var2.getParentActivity();
        ah7 ah7Var3 = new ah7(this, z77Var, characterStyle, (byte) 15);
        hx5 L = hx5.L(hq7Var2, t96Var);
        gz9 e = e(L);
        boolean g = y01.g(Uri.parse(str), false, null);
        boolean T2 = a().T2(str);
        if (!T2 || g) {
            ah7Var = ah7Var3;
            z = false;
        } else {
            ah7Var = ah7Var3;
            z = true;
        }
        boolean z3 = str.startsWith("#") || str.startsWith("$");
        boolean startsWith = str.startsWith("mailto:");
        if (startsWith) {
            characterStyle2 = characterStyle;
            z2 = z;
            ah7Var2 = ah7Var;
            activity = parentActivity;
            hq7Var = hq7Var2;
            i = R.drawable.msg_openin;
        } else {
            int i2 = (!z || z3) ? R.drawable.msg_openin : R.drawable.menu_website;
            String M0 = ue6.M0((!z || z3) ? 2131747531 : 2131747505, null);
            boolean z4 = z3;
            characterStyle2 = characterStyle;
            hq7Var = hq7Var2;
            i = R.drawable.msg_openin;
            lc7 lc7Var = new lc7(this, z, z4, ah7Var, parentActivity, str, z77Var, characterStyle2, t96Var, arrayList);
            z2 = z;
            z3 = z4;
            ah7Var2 = ah7Var;
            activity = parentActivity;
            L.b(i2, M0, lc7Var, false);
        }
        if ((z2 && !z3) || startsWith) {
            final byte b = 0;
            L.b(i, ue6.M0(2131747507, null), new Runnable(this) { // from class: pq7
                public final /* synthetic */ qq7 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b) {
                        case 0:
                            qq7 qq7Var2 = this.b;
                            boolean R2 = qq7Var2.a().R2(true);
                            ah7 ah7Var4 = ah7Var2;
                            Activity activity2 = activity;
                            String str2 = str;
                            if (!R2) {
                                ij.l0(activity2, qq7Var2.b, str2, true, new zu0((Object) qq7Var2, str2, (Object) ah7Var4, (Object) activity2, (byte) 13));
                                break;
                            } else {
                                ah7Var4.run();
                                y01.o(activity2, str2, false, null);
                                break;
                            }
                        default:
                            qq7 qq7Var3 = this.b;
                            boolean R22 = qq7Var3.a().R2(false);
                            ah7 ah7Var5 = ah7Var2;
                            String str3 = str;
                            if (!R22) {
                                atb atbVar = qq7Var3.b;
                                Activity activity3 = activity;
                                ij.l0(activity3, atbVar, str3, false, new p(qq7Var3, str3, ah7Var5, activity3));
                                break;
                            } else {
                                ah7Var5.run();
                                y01.p(str3);
                                break;
                            }
                    }
                }
            }, false);
        } else if (!startsWith && !z3 && !g && !T2) {
            final byte b2 = 1;
            L.b(R.drawable.menu_website, ue6.M0(2131747505, null), new Runnable(this) { // from class: pq7
                public final /* synthetic */ qq7 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b2) {
                        case 0:
                            qq7 qq7Var2 = this.b;
                            boolean R2 = qq7Var2.a().R2(true);
                            ah7 ah7Var4 = ah7Var2;
                            Activity activity2 = activity;
                            String str2 = str;
                            if (!R2) {
                                ij.l0(activity2, qq7Var2.b, str2, true, new zu0((Object) qq7Var2, str2, (Object) ah7Var4, (Object) activity2, (byte) 13));
                                break;
                            } else {
                                ah7Var4.run();
                                y01.o(activity2, str2, false, null);
                                break;
                            }
                        default:
                            qq7 qq7Var3 = this.b;
                            boolean R22 = qq7Var3.a().R2(false);
                            ah7 ah7Var5 = ah7Var2;
                            String str3 = str;
                            if (!R22) {
                                atb atbVar = qq7Var3.b;
                                Activity activity3 = activity;
                                ij.l0(activity3, atbVar, str3, false, new p(qq7Var3, str3, ah7Var5, activity3));
                                break;
                            } else {
                                ah7Var5.run();
                                y01.p(str3);
                                break;
                            }
                    }
                }
            }, false);
        }
        boolean z5 = z3;
        L.b(R.drawable.msg_copy, ue6.M0(z3 ? 2131751720 : startsWith ? 2131751718 : 2131751719, null), new pa1((Object) this, startsWith, str, z5, (byte) 4), false);
        byte b3 = 7;
        if (!T2 || z5 || startsWith || str.startsWith("tg:") || !(hq7Var.getFragmentView() instanceof FrameLayout)) {
            spannableString = null;
        } else {
            spannableString = null;
            L.b(R.drawable.outline_saved_24, ue6.M0(2131742486, null), new lq7(this, str, b3), false);
        }
        if (startsWith) {
            spannableString3 = new SpannableString(str.substring(7));
            spannableString3.setSpan(characterStyle2, 0, spannableString3.length(), 33);
        } else {
            if (!(characterStyle2 instanceof ndc)) {
                t96Var2 = t96Var;
                qq7Var = this;
                spannableString2 = spannableString;
                characterStyle3 = characterStyle2;
                hx5Var = L;
                gz9Var = e;
                qq7Var.h(gz9Var, hx5Var, t96Var2, characterStyle3, spannableString2);
            }
            String d = y01.d(((ndc) characterStyle2).getURL(), true);
            if (d.length() > 204) {
                d = d.substring(0, or7.h3).concat("…");
            }
            spannableString3 = new SpannableString(d);
            spannableString3.setSpan(characterStyle2, 0, spannableString3.length(), 33);
        }
        t96Var2 = t96Var;
        qq7Var = this;
        characterStyle3 = characterStyle2;
        hx5Var = L;
        gz9Var = e;
        spannableString2 = spannableString3;
        qq7Var.h(gz9Var, hx5Var, t96Var2, characterStyle3, spannableString2);
    }

    public final void l(t96 t96Var, CharacterStyle characterStyle, String str) {
        pt1 d = d(t96Var, characterStyle);
        hq7 hq7Var = this.a;
        pw2 r = pw2.r(hq7Var.getCurrentAccount());
        TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) r.l0.get(pb8.h(str, false));
        l75 l75Var = new l75(this, t96Var, str, tL_contact, r, characterStyle, (byte) 4);
        if (tL_contact != null) {
            TLRPC.User X1 = a().X1(Long.valueOf(tL_contact.user_id));
            if (X1 != null) {
                l75Var.a(X1);
                return;
            } else {
                hq7Var.getMessagesStorage().a.c(new ah7(this, tL_contact, l75Var, (byte) 16));
                return;
            }
        }
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(hq7Var.getCurrentAccount());
        TLRPC.TL_contacts_resolvePhone tL_contacts_resolvePhone = new TLRPC.TL_contacts_resolvePhone();
        tL_contacts_resolvePhone.phone = pb8.h(str, false);
        d.b = new du2(connectionsManager, connectionsManager.sendRequest(tL_contacts_resolvePhone, new k95(this, d, l75Var, (byte) 24)), (byte) 5);
        d.d();
    }

    public final void m(t96 t96Var, CharacterStyle characterStyle, String str) {
        c D = c.D(this.a.getCurrentAccount());
        boolean isValidAddress = WalletEngine2.isValidAddress(str);
        TLRPC.User[] userArr = new TLRPC.User[1];
        uba ubaVar = new uba(this, t96Var, isValidAddress, str, userArr, characterStyle);
        if (!isValidAddress) {
            ubaVar.run();
            return;
        }
        pt1 d = d(t96Var, characterStyle);
        boolean[] zArr = {false};
        if (d != null) {
            d.b = new cn1(zArr, (byte) 7);
            d.d();
        }
        D.m0(new dn1(this, zArr, d, userArr, ubaVar, (byte) 8), str);
    }
}
