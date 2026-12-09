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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class nt7 {
    public final zs7 a;
    public final iwb b;
    public final dp6 c;
    public lu1 d;

    public nt7(zs7 zs7Var, iwb iwbVar, dp6 dp6Var) {
        this.a = zs7Var;
        this.b = iwbVar;
        this.c = dp6Var;
    }

    public final xi7 a() {
        return xi7.s1(this.a.getCurrentAccount());
    }

    public final void b(pa7 pa7Var, vgc vgcVar) {
        if (pa7Var != null) {
            TLRPC.Message message = pa7Var.k;
            if (message != null && message.noforwards) {
                return;
            }
            xi7 a = a();
            if (a.m2(a.M0(Long.valueOf(-pa7.B0(pa7Var.k))))) {
                return;
            }
        }
        vgcVar.a();
        m41.b0(this.a).i(kh6.M0(2131743780, null)).j();
    }

    public final boolean c(pa7 pa7Var, CharacterStyle characterStyle) {
        if (characterStyle instanceof ClickableSpan) {
            return ((us7) this.c.b).X1(pa7Var, (ClickableSpan) characterStyle);
        }
        return false;
    }

    public final lu1 d(ic6 ic6Var, CharacterStyle characterStyle) {
        lu1 lu1Var = this.d;
        if (lu1Var != null) {
            lu1Var.a(true);
            this.d = null;
        }
        if (ic6Var == null || characterStyle == null) {
            return null;
        }
        lu1 lu1Var2 = new lu1(ic6Var, characterStyle);
        this.d = lu1Var2;
        return lu1Var2;
    }

    public final j2a e(wz5 wz5Var) {
        j2a j2aVar = new j2a(this.a.getParentActivity(), this.b);
        wz5Var.p = new pn1(j2aVar, (byte) 0);
        return j2aVar;
    }

    public final void f(ic6 ic6Var, pa7 pa7Var, ArrayList arrayList, CharacterStyle characterStyle, boolean z) {
        if (characterStyle != null) {
            e eVar = this.a;
            if (eVar.getParentActivity() != null) {
                if (characterStyle instanceof vgc) {
                    b(pa7Var, (vgc) characterStyle);
                    return;
                }
                if (characterStyle instanceof zgc) {
                    TLRPC.User X1 = a().X1(Utilities.A(((zgc) characterStyle).getURL()));
                    if (X1 != null) {
                        a().J3(X1, null, eVar, 0);
                        return;
                    }
                    return;
                }
                if (characterStyle instanceof xr4) {
                    xr4 xr4Var = (xr4) characterStyle;
                    j(ic6Var, pa7Var, arrayList, xr4Var, xr4Var.b);
                    return;
                }
                if (!(characterStyle instanceof wgc)) {
                    if (!(characterStyle instanceof URLSpan)) {
                        if (characterStyle instanceof ClickableSpan) {
                            ((ClickableSpan) characterStyle).onClick(ic6Var);
                            return;
                        }
                        return;
                    }
                    String url = ((URLSpan) characterStyle).getURL();
                    if (url != null) {
                        if (url.startsWith("tel:")) {
                            l(ic6Var, characterStyle, url.substring(4));
                            return;
                        }
                        if (!url.matches("(?i)^(https?://)?(t\\.me|telegram\\.me|telegram\\.dog)/getpremium([/?#].*)?$")) {
                            g(url, characterStyle, ic6Var, v11.A(url) ? false : !z && (((characterStyle instanceof ygc) && !url.startsWith("mailto:")) || bm.G3(url)));
                            return;
                        }
                        Activity parentActivity = eVar.getParentActivity();
                        if (!url.contains("://")) {
                            url = "https://".concat(url);
                        }
                        v11.u(parentActivity, url);
                        return;
                    }
                    return;
                }
                String url2 = ((wgc) characterStyle).getURL();
                if (url2 != null) {
                    if (url2.startsWith("tel:")) {
                        l(ic6Var, characterStyle, url2.substring(4));
                        return;
                    }
                    if (url2.startsWith("tonaddress:")) {
                        m(ic6Var, characterStyle, url2.substring(11));
                        return;
                    }
                    if (url2.startsWith("card:")) {
                        i(ic6Var, characterStyle, url2.substring(5));
                        return;
                    }
                    if (url2.startsWith("/") || url2.startsWith(MediaStreamTrack.VIDEO_TRACK_KIND) || url2.startsWith(MediaStreamTrack.AUDIO_TRACK_KIND)) {
                        return;
                    }
                    String c = v11.c(url2);
                    if (c != null) {
                        String lowerCase = c.toLowerCase();
                        if (url2.startsWith("@")) {
                            a().I3(lowerCase, eVar, 0, d(ic6Var, characterStyle));
                            return;
                        } else {
                            g(url2, characterStyle, ic6Var, false);
                            return;
                        }
                    }
                    if (url2.startsWith("#") || url2.startsWith("$")) {
                        eVar.presentFragment(new hk5(url2, this.b));
                    } else {
                        g(url2, characterStyle, ic6Var, false);
                    }
                }
            }
        }
    }

    public final void g(String str, CharacterStyle characterStyle, ic6 ic6Var, boolean z) {
        fvb fvbVar;
        zs7 zs7Var = this.a;
        if (z || bm.G3(str)) {
            dk.o0(zs7Var, str, true, true, true, (!(characterStyle instanceof ygc) || (fvbVar = ((ygc) characterStyle).a) == null || (fvbVar.a & 1024) == 0) ? false : true, d(ic6Var, characterStyle), null, this.b);
        } else {
            v11.s(zs7Var.getParentActivity(), Uri.parse(str), true, true, d(ic6Var, characterStyle));
        }
    }

    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v5 */
    public final void h(j2a j2aVar, wz5 wz5Var, ic6 ic6Var, CharacterStyle characterStyle, SpannableString spannableString) {
        Layout layout;
        RectF rectF;
        Layout layout2;
        ?? r13;
        j2aVar.e(wz5Var);
        int w0 = nwb.w0(nwb.d6, this.b);
        if (characterStyle != null && (layout = ic6Var.getLayout()) != null && (layout.getText() instanceof Spanned)) {
            int spanStart = ((Spanned) layout.getText()).getSpanStart(characterStyle);
            int spanEnd = ((Spanned) layout.getText()).getSpanEnd(characterStyle);
            if (spanStart >= 0 && spanEnd > spanStart) {
                float totalPaddingLeft = ic6Var.getTotalPaddingLeft() - ic6Var.getScrollX();
                float totalPaddingTop = ic6Var.getTotalPaddingTop() - ic6Var.getScrollY();
                if (spannableString != null) {
                    int lineForOffset = layout.getLineForOffset(spanStart);
                    totalPaddingTop += layout.getLineTop(lineForOffset);
                    float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
                    float lineWidth = layout.getLineWidth(lineForOffset);
                    yb6 yb6Var = new yb6(true);
                    yb6Var.d(layout, spanStart, 0.0f);
                    layout.getSelectionPath(spanStart, spanEnd, yb6Var);
                    RectF rectF2 = new RectF();
                    yb6Var.computeBounds(rectF2, true);
                    Layout h5 = pa7.h5(spannableString, layout.getPaint(), layout.getWidth(), 0.0f, false);
                    int length = spannableString.length();
                    float width = h5.getWidth();
                    float f = 0.0f;
                    for (int i = 0; i < h5.getLineCount(); i++) {
                        width = Math.min(width, h5.getLineLeft(i));
                        f = Math.max(f, h5.getLineRight(i));
                    }
                    totalPaddingLeft += Math.max(0.0f, Math.min(primaryHorizontal, lineWidth - Math.max(0.0f, f - width)));
                    rectF = rectF2;
                    spanEnd = length;
                    spanStart = 0;
                    layout2 = h5;
                } else {
                    rectF = null;
                    layout2 = layout;
                }
                Paint paint = new Paint(1);
                paint.setColor(w0);
                paint.setPathEffect(new CornerPathEffect(bm.M(5.0f)));
                yb6 yb6Var2 = new yb6(true);
                yb6Var2.c = true;
                yb6Var2.d(layout2, spanStart, 0.0f);
                layout2.getSelectionPath(spanStart, spanEnd, yb6Var2);
                yb6Var2.a();
                RectF rectF3 = new RectF();
                yb6Var2.computeBounds(rectF3, true);
                TextPaint textPaint = new TextPaint(layout2.getPaint());
                textPaint.set(layout2.getPaint());
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(bn.cloneSpans(layout2.getText(), -1, textPaint.getFontMetricsInt()));
                if (spanStart > 0) {
                    r13 = 0;
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(0), 0, spanStart, 33);
                } else {
                    r13 = 0;
                }
                if (spanEnd < spannableStringBuilder.length()) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan((int) r13), spanEnd, spannableStringBuilder.length(), 33);
                }
                StaticLayout h52 = spannableString != null ? pa7.h5(spannableStringBuilder, textPaint, layout2.getWidth(), 0.0f, r13) : StaticLayout.Builder.obtain(spannableStringBuilder, r13, spannableStringBuilder.length(), textPaint, Math.max(1, layout2.getWidth())).setAlignment(layout2.getAlignment()).setLineSpacing(ic6Var.getLineSpacingExtra(), ic6Var.getLineSpacingMultiplier()).setIncludePad(ic6Var.getIncludeFontPadding()).setBreakStrategy(ic6Var.getBreakStrategy()).setHyphenationFrequency(ic6Var.getHyphenationFrequency()).build();
                int[] iArr = new int[2];
                ic6Var.getLocationOnScreen(iArr);
                j2aVar.F = new h2a(yb6Var2, new int[]{iArr[0] + ((int) totalPaddingLeft), iArr[1] + ((int) totalPaddingTop)}, paint, h52);
                int M = (int) ((bm.M(5.0f) / 2.0f) + iArr[0] + totalPaddingLeft + rectF3.left);
                int i2 = (int) (iArr[1] + totalPaddingTop + rectF3.top);
                j2aVar.F.setBounds(M, i2, ((int) rectF3.width()) + M, ((int) rectF3.height()) + i2);
                if (spannableString != null) {
                    float f2 = M;
                    float width2 = rectF3.width() + f2;
                    Point point = bm.q;
                    if (width2 > point.x - bm.M(8.0f)) {
                        j2aVar.I -= (rectF3.width() + f2) - (point.x - bm.M(8.0f));
                    }
                    float f3 = i2;
                    if (rectF3.height() + f3 > ((point.y - bm.m) - bm.n) - bm.M(8.0f)) {
                        j2aVar.J -= (rectF3.height() + f3) - (((point.y - bm.m) - bm.n) - bm.M(8.0f));
                    }
                    if (rectF != null) {
                        j2aVar.K = rectF.width() / rectF3.width();
                        j2aVar.L = rectF.height() / rectF3.height();
                    }
                }
            }
        }
        this.a.showDialog(j2aVar);
    }

    public final void i(ic6 ic6Var, CharacterStyle characterStyle, String str) {
        lu1 d = d(ic6Var, characterStyle);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.a.getCurrentAccount());
        TLRPC.TL_payments_getBankCardData tL_payments_getBankCardData = new TLRPC.TL_payments_getBankCardData();
        tL_payments_getBankCardData.number = str;
        d.b = new gv2(connectionsManager, connectionsManager.sendRequest(tL_payments_getBankCardData, new qo0((Object) this, (Object) d, (Object) ic6Var, (Object) str, (Object) characterStyle, (byte) 12), null, null, 0, a().u3, 1, true), (byte) 4);
        d.d();
    }

    public final void j(ic6 ic6Var, pa7 pa7Var, ArrayList arrayList, CharacterStyle characterStyle, TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate) {
        if (tL_messageEntityFormattedDate == null || pa7Var == null) {
            return;
        }
        ArrayList arrayList2 = (arrayList == null || arrayList.isEmpty()) ? new ArrayList(Collections.singletonList(pa7Var)) : arrayList;
        zs7 zs7Var = this.a;
        long e = njc.h(zs7Var.getCurrentAccount()).e();
        String A = kh6.A(tL_messageEntityFormattedDate, System.currentTimeMillis(), Locale.getDefault(), true);
        wz5 L = wz5.L(zs7Var, ic6Var);
        j2a e2 = e(L);
        L.b(R.drawable.msg_copy, kh6.M0(2131745998, null), new kt7(this, e2, A, (byte) 3), false);
        L.b(R.drawable.msg_calendar2, kh6.M0(2131745999, null), new lf7((Object) this, (Object) L, (Object) pa7Var, A, (TLObject) tL_messageEntityFormattedDate, (Object) e2, (byte) 22), false);
        L.b(R.drawable.msg_notifications, kh6.M0(2131745997, null), new zn1((Object) this, (Object) L, e, (Object) tL_messageEntityFormattedDate, (Object) arrayList2, (Object) e2, (byte) 3), false);
        SpannableString spannableString = new SpannableString(A);
        spannableString.setSpan(characterStyle, 0, spannableString.length(), 33);
        h(e2, L, ic6Var, characterStyle, spannableString);
    }

    public final void k(ic6 ic6Var, pa7 pa7Var, ArrayList arrayList, CharacterStyle characterStyle, final String str) {
        sj7 sj7Var;
        boolean z;
        CharacterStyle characterStyle2;
        boolean z2;
        final sj7 sj7Var2;
        final Activity activity;
        zs7 zs7Var;
        int i;
        SpannableString spannableString;
        ic6 ic6Var2;
        nt7 nt7Var;
        SpannableString spannableString2;
        CharacterStyle characterStyle3;
        wz5 wz5Var;
        j2a j2aVar;
        SpannableString spannableString3;
        zs7 zs7Var2 = this.a;
        Activity parentActivity = zs7Var2.getParentActivity();
        sj7 sj7Var3 = new sj7(this, pa7Var, characterStyle, (byte) 15);
        wz5 L = wz5.L(zs7Var2, ic6Var);
        j2a e = e(L);
        boolean g = v11.g(Uri.parse(str), false, null);
        boolean T2 = a().T2(str);
        if (!T2 || g) {
            sj7Var = sj7Var3;
            z = false;
        } else {
            sj7Var = sj7Var3;
            z = true;
        }
        boolean z3 = str.startsWith("#") || str.startsWith("$");
        boolean startsWith = str.startsWith("mailto:");
        if (startsWith) {
            characterStyle2 = characterStyle;
            z2 = z;
            sj7Var2 = sj7Var;
            activity = parentActivity;
            zs7Var = zs7Var2;
            i = R.drawable.msg_openin;
        } else {
            int i2 = (!z || z3) ? R.drawable.msg_openin : R.drawable.menu_website;
            String M0 = kh6.M0((!z || z3) ? 2131747483 : 2131747457, null);
            boolean z4 = z3;
            characterStyle2 = characterStyle;
            zs7Var = zs7Var2;
            i = R.drawable.msg_openin;
            ze7 ze7Var = new ze7(this, z, z4, sj7Var, parentActivity, str, pa7Var, characterStyle2, ic6Var, arrayList);
            z2 = z;
            z3 = z4;
            sj7Var2 = sj7Var;
            activity = parentActivity;
            L.b(i2, M0, ze7Var, false);
        }
        if ((z2 && !z3) || startsWith) {
            final byte b = 0;
            L.b(i, kh6.M0(2131747459, null), new Runnable(this) { // from class: mt7
                public final /* synthetic */ nt7 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b) {
                        case 0:
                            nt7 nt7Var2 = this.b;
                            boolean R2 = nt7Var2.a().R2(true);
                            sj7 sj7Var4 = sj7Var2;
                            Activity activity2 = activity;
                            String str2 = str;
                            if (!R2) {
                                dk.l0(activity2, nt7Var2.b, str2, true, new wv0((Object) nt7Var2, str2, (Object) sj7Var4, (Object) activity2, (byte) 13));
                                break;
                            } else {
                                sj7Var4.run();
                                v11.o(activity2, str2, false, null);
                                break;
                            }
                        default:
                            nt7 nt7Var3 = this.b;
                            boolean R22 = nt7Var3.a().R2(false);
                            sj7 sj7Var5 = sj7Var2;
                            String str3 = str;
                            if (!R22) {
                                iwb iwbVar = nt7Var3.b;
                                Activity activity3 = activity;
                                dk.l0(activity3, iwbVar, str3, false, new p(nt7Var3, str3, sj7Var5, activity3));
                                break;
                            } else {
                                sj7Var5.run();
                                v11.p(str3);
                                break;
                            }
                    }
                }
            }, false);
        } else if (!startsWith && !z3 && !g && !T2) {
            final byte b2 = 1;
            L.b(R.drawable.menu_website, kh6.M0(2131747457, null), new Runnable(this) { // from class: mt7
                public final /* synthetic */ nt7 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b2) {
                        case 0:
                            nt7 nt7Var2 = this.b;
                            boolean R2 = nt7Var2.a().R2(true);
                            sj7 sj7Var4 = sj7Var2;
                            Activity activity2 = activity;
                            String str2 = str;
                            if (!R2) {
                                dk.l0(activity2, nt7Var2.b, str2, true, new wv0((Object) nt7Var2, str2, (Object) sj7Var4, (Object) activity2, (byte) 13));
                                break;
                            } else {
                                sj7Var4.run();
                                v11.o(activity2, str2, false, null);
                                break;
                            }
                        default:
                            nt7 nt7Var3 = this.b;
                            boolean R22 = nt7Var3.a().R2(false);
                            sj7 sj7Var5 = sj7Var2;
                            String str3 = str;
                            if (!R22) {
                                iwb iwbVar = nt7Var3.b;
                                Activity activity3 = activity;
                                dk.l0(activity3, iwbVar, str3, false, new p(nt7Var3, str3, sj7Var5, activity3));
                                break;
                            } else {
                                sj7Var5.run();
                                v11.p(str3);
                                break;
                            }
                    }
                }
            }, false);
        }
        boolean z5 = z3;
        L.b(R.drawable.msg_copy, kh6.M0(z3 ? 2131751721 : startsWith ? 2131751719 : 2131751720, null), new mb1((Object) this, startsWith, str, z5, (byte) 4), false);
        byte b3 = 7;
        if (!T2 || z5 || startsWith || str.startsWith("tg:") || !(zs7Var.getFragmentView() instanceof FrameLayout)) {
            spannableString = null;
        } else {
            spannableString = null;
            L.b(R.drawable.outline_saved_24, kh6.M0(2131742432, null), new jt7(this, str, b3), false);
        }
        if (startsWith) {
            spannableString3 = new SpannableString(str.substring(7));
            spannableString3.setSpan(characterStyle2, 0, spannableString3.length(), 33);
        } else {
            if (!(characterStyle2 instanceof ygc)) {
                ic6Var2 = ic6Var;
                nt7Var = this;
                spannableString2 = spannableString;
                characterStyle3 = characterStyle2;
                wz5Var = L;
                j2aVar = e;
                nt7Var.h(j2aVar, wz5Var, ic6Var2, characterStyle3, spannableString2);
            }
            String d = v11.d(((ygc) characterStyle2).getURL(), true);
            if (d.length() > 204) {
                d = d.substring(0, dv7.h3).concat("…");
            }
            spannableString3 = new SpannableString(d);
            spannableString3.setSpan(characterStyle2, 0, spannableString3.length(), 33);
        }
        ic6Var2 = ic6Var;
        nt7Var = this;
        characterStyle3 = characterStyle2;
        wz5Var = L;
        j2aVar = e;
        spannableString2 = spannableString3;
        nt7Var.h(j2aVar, wz5Var, ic6Var2, characterStyle3, spannableString2);
    }

    public final void l(ic6 ic6Var, CharacterStyle characterStyle, String str) {
        lu1 d = d(ic6Var, characterStyle);
        zs7 zs7Var = this.a;
        sx2 r = sx2.r(zs7Var.getCurrentAccount());
        TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) r.l0.get(ze8.i(str, false));
        aa5 aa5Var = new aa5(this, ic6Var, str, tL_contact, r, characterStyle, (byte) 4);
        if (tL_contact != null) {
            TLRPC.User X1 = a().X1(Long.valueOf(tL_contact.user_id));
            if (X1 != null) {
                aa5Var.a(X1);
                return;
            } else {
                zs7Var.getMessagesStorage().a.b(new sj7(this, tL_contact, aa5Var, (byte) 16));
                return;
            }
        }
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(zs7Var.getCurrentAccount());
        TLRPC.TL_contacts_resolvePhone tL_contacts_resolvePhone = new TLRPC.TL_contacts_resolvePhone();
        tL_contacts_resolvePhone.phone = ze8.i(str, false);
        d.b = new gv2(connectionsManager, connectionsManager.sendRequest(tL_contacts_resolvePhone, new zb5(this, d, aa5Var, (byte) 24)), (byte) 5);
        d.d();
    }

    public final void m(ic6 ic6Var, CharacterStyle characterStyle, String str) {
        c D = c.D(this.a.getCurrentAccount());
        boolean isValidAddress = WalletEngine2.isValidAddress(str);
        TLRPC.User[] userArr = new TLRPC.User[1];
        xea xeaVar = new xea(this, ic6Var, isValidAddress, str, userArr, characterStyle);
        if (!isValidAddress) {
            xeaVar.run();
            return;
        }
        lu1 d = d(ic6Var, characterStyle);
        boolean[] zArr = {false};
        if (d != null) {
            d.b = new ao1(zArr, (byte) 7);
            d.d();
        }
        D.m0(new bo1(this, zArr, d, userArr, xeaVar, (byte) 8), str);
    }
}
