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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class go7 {
    public final zn7 a;
    public final kqb b;
    public final gn6 c;
    public dt1 d;

    public go7(zn7 zn7Var, kqb kqbVar, gn6 gn6Var) {
        this.a = zn7Var;
        this.b = kqbVar;
        this.c = gn6Var;
    }

    public final ce7 a() {
        return ce7.s1(this.a.getCurrentAccount());
    }

    public final void b(y57 y57Var, wac wacVar) {
        if (y57Var != null) {
            TLRPC.Message message = y57Var.k;
            if (message != null && message.noforwards) {
                return;
            }
            ce7 a = a();
            if (a.m2(a.M0(Long.valueOf(-y57.B0(y57Var.k))))) {
                return;
            }
        }
        wacVar.a();
        e31.b0(this.a).i(sc6.M0(2131743839, null)).j();
    }

    public final boolean c(y57 y57Var, CharacterStyle characterStyle) {
        if (characterStyle instanceof ClickableSpan) {
            return ((vn7) this.c.b).Q1(y57Var, (ClickableSpan) characterStyle);
        }
        return false;
    }

    public final dt1 d(s76 s76Var, CharacterStyle characterStyle) {
        dt1 dt1Var = this.d;
        if (dt1Var != null) {
            dt1Var.a(true);
            this.d = null;
        }
        if (s76Var == null || characterStyle == null) {
            return null;
        }
        dt1 dt1Var2 = new dt1(s76Var, characterStyle);
        this.d = dt1Var2;
        return dt1Var2;
    }

    public final ww9 e(gv5 gv5Var) {
        ww9 ww9Var = new ww9(this.a.getParentActivity(), this.b);
        gv5Var.p = new fm1(ww9Var, (byte) 0);
        return ww9Var;
    }

    public final void f(s76 s76Var, y57 y57Var, ArrayList arrayList, CharacterStyle characterStyle, boolean z) {
        if (characterStyle != null) {
            e eVar = this.a;
            if (eVar.getParentActivity() != null) {
                if (characterStyle instanceof wac) {
                    b(y57Var, (wac) characterStyle);
                    return;
                }
                if (characterStyle instanceof abc) {
                    TLRPC.User X1 = a().X1(Utilities.A(((abc) characterStyle).getURL()));
                    if (X1 != null) {
                        a().I3(X1, null, eVar, 0);
                        return;
                    }
                    return;
                }
                if (characterStyle instanceof lp4) {
                    lp4 lp4Var = (lp4) characterStyle;
                    j(s76Var, y57Var, arrayList, lp4Var, lp4Var.b);
                    return;
                }
                if (!(characterStyle instanceof xac)) {
                    if (!(characterStyle instanceof URLSpan)) {
                        if (characterStyle instanceof ClickableSpan) {
                            ((ClickableSpan) characterStyle).onClick(s76Var);
                            return;
                        }
                        return;
                    }
                    String url = ((URLSpan) characterStyle).getURL();
                    if (url != null) {
                        if (url.startsWith("tel:")) {
                            l(s76Var, characterStyle, url.substring(4));
                            return;
                        }
                        if (!url.matches("(?i)^(https?://)?(t\\.me|telegram\\.me|telegram\\.dog)/getpremium([/?#].*)?$")) {
                            g(url, characterStyle, s76Var, n01.A(url) ? false : !z && (((characterStyle instanceof zac) && !url.startsWith("mailto:")) || gl.E3(url)));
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
                String url2 = ((xac) characterStyle).getURL();
                if (url2 != null) {
                    if (url2.startsWith("tel:")) {
                        l(s76Var, characterStyle, url2.substring(4));
                        return;
                    }
                    if (url2.startsWith("tonaddress:")) {
                        m(s76Var, characterStyle, url2.substring(11));
                        return;
                    }
                    if (url2.startsWith("card:")) {
                        i(s76Var, characterStyle, url2.substring(5));
                        return;
                    }
                    if (url2.startsWith("/") || url2.startsWith(MediaStreamTrack.VIDEO_TRACK_KIND) || url2.startsWith(MediaStreamTrack.AUDIO_TRACK_KIND)) {
                        return;
                    }
                    String c = n01.c(url2);
                    if (c != null) {
                        String lowerCase = c.toLowerCase();
                        if (url2.startsWith("@")) {
                            a().H3(lowerCase, eVar, 0, d(s76Var, characterStyle));
                            return;
                        } else {
                            g(url2, characterStyle, s76Var, false);
                            return;
                        }
                    }
                    if (url2.startsWith("#") || url2.startsWith("$")) {
                        eVar.presentFragment(new sf5(url2, this.b));
                    } else {
                        g(url2, characterStyle, s76Var, false);
                    }
                }
            }
        }
    }

    public final void g(String str, CharacterStyle characterStyle, s76 s76Var, boolean z) {
        hpb hpbVar;
        zn7 zn7Var = this.a;
        if (z || gl.E3(str)) {
            ij.o0(zn7Var, str, true, true, true, (!(characterStyle instanceof zac) || (hpbVar = ((zac) characterStyle).a) == null || (hpbVar.a & 1024) == 0) ? false : true, d(s76Var, characterStyle), null, this.b);
        } else {
            n01.s(zn7Var.getParentActivity(), Uri.parse(str), true, true, d(s76Var, characterStyle));
        }
    }

    public final void h(ww9 ww9Var, gv5 gv5Var, s76 s76Var, CharacterStyle characterStyle, SpannableString spannableString) {
        Layout layout;
        RectF rectF;
        Layout layout2;
        int i;
        ww9Var.e(gv5Var);
        int v0 = pqb.v0(pqb.d6, this.b);
        if (characterStyle != null && (layout = s76Var.getLayout()) != null && (layout.getText() instanceof Spanned)) {
            int spanStart = ((Spanned) layout.getText()).getSpanStart(characterStyle);
            int spanEnd = ((Spanned) layout.getText()).getSpanEnd(characterStyle);
            if (spanStart >= 0 && spanEnd > spanStart) {
                float totalPaddingLeft = s76Var.getTotalPaddingLeft() - s76Var.getScrollX();
                float totalPaddingTop = s76Var.getTotalPaddingTop() - s76Var.getScrollY();
                if (spannableString != null) {
                    int lineForOffset = layout.getLineForOffset(spanStart);
                    totalPaddingTop += layout.getLineTop(lineForOffset);
                    float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
                    float lineWidth = layout.getLineWidth(lineForOffset);
                    i76 i76Var = new i76(true);
                    i76Var.d(layout, spanStart, 0.0f);
                    layout.getSelectionPath(spanStart, spanEnd, i76Var);
                    RectF rectF2 = new RectF();
                    i76Var.computeBounds(rectF2, true);
                    Layout f5 = y57.f5(1.0f, 0.0f, layout.getWidth(), Layout.Alignment.ALIGN_NORMAL, layout.getPaint(), spannableString, false);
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
                i76 i76Var2 = new i76(true);
                i76Var2.c = true;
                i76Var2.d(layout2, spanStart, 0.0f);
                layout2.getSelectionPath(spanStart, spanEnd, i76Var2);
                i76Var2.a();
                RectF rectF3 = new RectF();
                i76Var2.computeBounds(rectF3, true);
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
                StaticLayout f52 = spannableString != null ? y57.f5(1.0f, 0.0f, layout2.getWidth(), Layout.Alignment.ALIGN_NORMAL, textPaint, spannableStringBuilder, false) : StaticLayout.Builder.obtain(spannableStringBuilder, 0, spannableStringBuilder.length(), textPaint, Math.max(1, layout2.getWidth())).setAlignment(layout2.getAlignment()).setLineSpacing(s76Var.getLineSpacingExtra(), s76Var.getLineSpacingMultiplier()).setIncludePad(s76Var.getIncludeFontPadding()).setBreakStrategy(s76Var.getBreakStrategy()).setHyphenationFrequency(s76Var.getHyphenationFrequency()).build();
                int[] iArr = new int[2];
                s76Var.getLocationOnScreen(iArr);
                ww9Var.F = new uw9(i76Var2, new int[]{iArr[0] + ((int) totalPaddingLeft), iArr[1] + ((int) totalPaddingTop)}, paint, f52);
                int M = (int) ((gl.M(5.0f) / 2.0f) + iArr[0] + totalPaddingLeft + rectF3.left);
                int i3 = (int) (iArr[1] + totalPaddingTop + rectF3.top);
                ww9Var.F.setBounds(M, i3, ((int) rectF3.width()) + M, ((int) rectF3.height()) + i3);
                if (spannableString != null) {
                    float f2 = M;
                    float width2 = rectF3.width() + f2;
                    Point point = gl.q;
                    if (width2 > point.x - gl.M(8.0f)) {
                        ww9Var.I -= (rectF3.width() + f2) - (point.x - gl.M(8.0f));
                    }
                    float f3 = i3;
                    if (rectF3.height() + f3 > ((point.y - gl.m) - gl.n) - gl.M(8.0f)) {
                        ww9Var.J -= (rectF3.height() + f3) - (((point.y - gl.m) - gl.n) - gl.M(8.0f));
                    }
                    if (rectF != null) {
                        ww9Var.K = rectF.width() / rectF3.width();
                        ww9Var.L = rectF.height() / rectF3.height();
                    }
                }
            }
        }
        this.a.showDialog(ww9Var);
    }

    public final void i(s76 s76Var, CharacterStyle characterStyle, String str) {
        dt1 d = d(s76Var, characterStyle);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.a.getCurrentAccount());
        TLRPC.TL_payments_getBankCardData tL_payments_getBankCardData = new TLRPC.TL_payments_getBankCardData();
        tL_payments_getBankCardData.number = str;
        d.b = new jt2(connectionsManager, connectionsManager.sendRequest(tL_payments_getBankCardData, new in0((Object) this, (Object) d, (Object) s76Var, (Object) str, (Object) characterStyle, (byte) 12), null, null, 0, a().s3, 1, true), (byte) 4);
        d.d();
    }

    public final void j(s76 s76Var, y57 y57Var, ArrayList arrayList, CharacterStyle characterStyle, TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate) {
        if (tL_messageEntityFormattedDate == null || y57Var == null) {
            return;
        }
        ArrayList arrayList2 = (arrayList == null || arrayList.isEmpty()) ? new ArrayList(Collections.singletonList(y57Var)) : arrayList;
        zn7 zn7Var = this.a;
        long e = pdc.h(zn7Var.getCurrentAccount()).e();
        String A = sc6.A(tL_messageEntityFormattedDate, System.currentTimeMillis(), Locale.getDefault(), true);
        gv5 L = gv5.L(zn7Var, s76Var);
        ww9 e2 = e(L);
        L.b(R.drawable.msg_copy, sc6.M0(2131746051, null), new do7(this, e2, A, (byte) 3), false);
        L.b(R.drawable.msg_calendar2, sc6.M0(2131746052, null), new ga7((Object) this, (Object) L, (Object) y57Var, A, (TLObject) tL_messageEntityFormattedDate, (Object) e2, (byte) 20), false);
        L.b(R.drawable.msg_notifications, sc6.M0(2131746050, null), new pm1((Object) this, (Object) L, e, (Object) tL_messageEntityFormattedDate, (Object) arrayList2, (Object) e2, (byte) 3), false);
        SpannableString spannableString = new SpannableString(A);
        spannableString.setSpan(characterStyle, 0, spannableString.length(), 33);
        h(e2, L, s76Var, characterStyle, spannableString);
    }

    public final void k(s76 s76Var, y57 y57Var, ArrayList arrayList, CharacterStyle characterStyle, final String str) {
        oe7 oe7Var;
        boolean z;
        CharacterStyle characterStyle2;
        boolean z2;
        final oe7 oe7Var2;
        final Activity activity;
        zn7 zn7Var;
        int i;
        SpannableString spannableString;
        s76 s76Var2;
        go7 go7Var;
        SpannableString spannableString2;
        CharacterStyle characterStyle3;
        gv5 gv5Var;
        ww9 ww9Var;
        SpannableString spannableString3;
        zn7 zn7Var2 = this.a;
        Activity parentActivity = zn7Var2.getParentActivity();
        oe7 oe7Var3 = new oe7((Object) this, (Object) y57Var, (Object) characterStyle, (byte) 15);
        gv5 L = gv5.L(zn7Var2, s76Var);
        ww9 e = e(L);
        boolean g = n01.g(Uri.parse(str), false, null);
        boolean T2 = a().T2(str);
        if (!T2 || g) {
            oe7Var = oe7Var3;
            z = false;
        } else {
            oe7Var = oe7Var3;
            z = true;
        }
        boolean z3 = str.startsWith("#") || str.startsWith("$");
        boolean startsWith = str.startsWith("mailto:");
        if (startsWith) {
            characterStyle2 = characterStyle;
            z2 = z;
            oe7Var2 = oe7Var;
            activity = parentActivity;
            zn7Var = zn7Var2;
            i = R.drawable.msg_openin;
        } else {
            int i2 = (!z || z3) ? R.drawable.msg_openin : R.drawable.menu_website;
            String M0 = sc6.M0((!z || z3) ? 2131747536 : 2131747510, null);
            boolean z4 = z3;
            characterStyle2 = characterStyle;
            zn7Var = zn7Var2;
            i = R.drawable.msg_openin;
            ia7 ia7Var = new ia7(this, z, z4, oe7Var, parentActivity, str, y57Var, characterStyle2, s76Var, arrayList);
            z2 = z;
            z3 = z4;
            oe7Var2 = oe7Var;
            activity = parentActivity;
            L.b(i2, M0, ia7Var, false);
        }
        if ((z2 && !z3) || startsWith) {
            final byte b = 0;
            L.b(i, sc6.M0(2131747512, null), new Runnable(this) { // from class: fo7
                public final /* synthetic */ go7 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b) {
                        case 0:
                            go7 go7Var2 = this.b;
                            boolean R2 = go7Var2.a().R2(true);
                            oe7 oe7Var4 = oe7Var2;
                            Activity activity2 = activity;
                            String str2 = str;
                            if (!R2) {
                                ij.l0(activity2, go7Var2.b, str2, true, new nu0((Object) go7Var2, str2, (Object) oe7Var4, (Object) activity2, (byte) 13));
                                break;
                            } else {
                                oe7Var4.run();
                                n01.o(activity2, str2, false, null);
                                break;
                            }
                        default:
                            go7 go7Var3 = this.b;
                            boolean R22 = go7Var3.a().R2(false);
                            oe7 oe7Var5 = oe7Var2;
                            String str3 = str;
                            if (!R22) {
                                kqb kqbVar = go7Var3.b;
                                Activity activity3 = activity;
                                ij.l0(activity3, kqbVar, str3, false, new p(go7Var3, str3, oe7Var5, activity3));
                                break;
                            } else {
                                oe7Var5.run();
                                n01.p(str3);
                                break;
                            }
                    }
                }
            }, false);
        } else if (!startsWith && !z3 && !g && !T2) {
            final byte b2 = 1;
            L.b(R.drawable.menu_website, sc6.M0(2131747510, null), new Runnable(this) { // from class: fo7
                public final /* synthetic */ go7 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b2) {
                        case 0:
                            go7 go7Var2 = this.b;
                            boolean R2 = go7Var2.a().R2(true);
                            oe7 oe7Var4 = oe7Var2;
                            Activity activity2 = activity;
                            String str2 = str;
                            if (!R2) {
                                ij.l0(activity2, go7Var2.b, str2, true, new nu0((Object) go7Var2, str2, (Object) oe7Var4, (Object) activity2, (byte) 13));
                                break;
                            } else {
                                oe7Var4.run();
                                n01.o(activity2, str2, false, null);
                                break;
                            }
                        default:
                            go7 go7Var3 = this.b;
                            boolean R22 = go7Var3.a().R2(false);
                            oe7 oe7Var5 = oe7Var2;
                            String str3 = str;
                            if (!R22) {
                                kqb kqbVar = go7Var3.b;
                                Activity activity3 = activity;
                                ij.l0(activity3, kqbVar, str3, false, new p(go7Var3, str3, oe7Var5, activity3));
                                break;
                            } else {
                                oe7Var5.run();
                                n01.p(str3);
                                break;
                            }
                    }
                }
            }, false);
        }
        boolean z5 = z3;
        L.b(R.drawable.msg_copy, sc6.M0(z3 ? 2131751720 : startsWith ? 2131751718 : 2131751719, null), new da1(this, startsWith, str, z5, (byte) 4), false);
        byte b3 = 7;
        if (!T2 || z5 || startsWith || str.startsWith("tg:") || !(zn7Var.getFragmentView() instanceof FrameLayout)) {
            spannableString = null;
        } else {
            spannableString = null;
            L.b(R.drawable.outline_saved_24, sc6.M0(2131742564, null), new co7(this, str, b3), false);
        }
        if (startsWith) {
            spannableString3 = new SpannableString(str.substring(7));
            spannableString3.setSpan(characterStyle2, 0, spannableString3.length(), 33);
        } else {
            if (!(characterStyle2 instanceof zac)) {
                s76Var2 = s76Var;
                go7Var = this;
                spannableString2 = spannableString;
                characterStyle3 = characterStyle2;
                gv5Var = L;
                ww9Var = e;
                go7Var.h(ww9Var, gv5Var, s76Var2, characterStyle3, spannableString2);
            }
            String d = n01.d(((zac) characterStyle2).getURL(), true);
            if (d.length() > 204) {
                d = d.substring(0, ep7.h3).concat("…");
            }
            spannableString3 = new SpannableString(d);
            spannableString3.setSpan(characterStyle2, 0, spannableString3.length(), 33);
        }
        s76Var2 = s76Var;
        go7Var = this;
        characterStyle3 = characterStyle2;
        gv5Var = L;
        ww9Var = e;
        spannableString2 = spannableString3;
        go7Var.h(ww9Var, gv5Var, s76Var2, characterStyle3, spannableString2);
    }

    public final void l(s76 s76Var, CharacterStyle characterStyle, String str) {
        dt1 d = d(s76Var, characterStyle);
        zn7 zn7Var = this.a;
        uv2 r = uv2.r(zn7Var.getCurrentAccount());
        TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) r.l0.get(d98.h(str, false));
        l55 l55Var = new l55(this, s76Var, str, tL_contact, r, characterStyle, (byte) 4);
        if (tL_contact != null) {
            TLRPC.User X1 = a().X1(Long.valueOf(tL_contact.user_id));
            if (X1 != null) {
                l55Var.a(X1);
                return;
            } else {
                zn7Var.getMessagesStorage().a.c(new oe7((Object) this, (Object) tL_contact, (Object) l55Var, (byte) 16));
                return;
            }
        }
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(zn7Var.getCurrentAccount());
        TLRPC.TL_contacts_resolvePhone tL_contacts_resolvePhone = new TLRPC.TL_contacts_resolvePhone();
        tL_contacts_resolvePhone.phone = d98.h(str, false);
        d.b = new jt2(connectionsManager, connectionsManager.sendRequest(tL_contacts_resolvePhone, new j75(this, d, l55Var, (byte) 24)), (byte) 5);
        d.d();
    }

    public final void m(s76 s76Var, CharacterStyle characterStyle, String str) {
        c C = c.C(this.a.getCurrentAccount());
        boolean isValidAddress = WalletEngine2.isValidAddress(str);
        TLRPC.User[] userArr = new TLRPC.User[1];
        k9a k9aVar = new k9a(this, s76Var, isValidAddress, str, userArr, characterStyle);
        if (!isValidAddress) {
            k9aVar.run();
            return;
        }
        dt1 d = d(s76Var, characterStyle);
        boolean[] zArr = {false};
        if (d != null) {
            d.b = new qm1(zArr, (byte) 7);
            d.d();
        }
        C.j0(new rm1(this, zArr, d, userArr, k9aVar, (byte) 8), str);
    }
}
