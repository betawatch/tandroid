// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.URLSpan;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import org.telegram.messenger.voip.CallAudioDevice;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class o6e extends d01 implements m28 {
    public static final String[] Q1 = {"Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/96.0.4664.45 Safari/537.36", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/96.0.4664.110 Safari/537.36", "Mozilla/5.0 (Windows NT 10.0; Win64; x64; rv:94.0) Gecko/20100101 Firefox/94.0", "Mozilla/5.0 (Windows NT 10.0; Win64; x64; rv:95.0) Gecko/20100101 Firefox/95.0", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/96.0.4664.93 Safari/537.36", "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/96.0.4664.55 Safari/537.36"};
    public static HashMap R1;
    public final Drawable A1;
    public int B1;
    public int C1;
    public boolean D1;
    public boolean E1;
    public final z5e F1;
    public final n6e G1;
    public final hod H1;
    public final sod I1;
    public final View J1;
    public final TextView K1;
    public e L1;
    public fge M1;
    public boolean N1;
    public final go O1;
    public Boolean P1;
    public Integer k1;
    public final CharSequence l1;
    public final TLRPC.InputPeer m1;
    public final int n1;
    public final boolean o1;
    public final j6c p1;
    public final f0a q1;
    public final f0a r1;
    public final String s1;
    public String t1;
    public String u1;
    public final l6e v1;
    public final w8 w1;
    public final y5e x1;
    public final nj6 y1;
    public final Drawable z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o6e(Context context, String str, String str2, CharSequence charSequence, TLRPC.InputPeer inputPeer, int i, boolean z, j6c j6cVar) {
        super(1, (bqd) null, context, false);
        byte b = 0;
        this.D1 = fqd.I.o();
        this.N1 = true;
        this.v0 = 0;
        D();
        this.l1 = charSequence;
        this.m1 = inputPeer;
        this.n1 = i;
        this.o1 = z;
        this.p1 = j6cVar;
        this.s1 = str;
        this.t1 = str2;
        h6e h6eVar = new h6e(this, context);
        this.b = h6eVar;
        this.O1 = new go(320L, h6eVar, c93.h);
        w8 w8Var = new w8(context);
        this.w1 = w8Var;
        w8Var.setPadding(an.M(22.0f), an.M(12.0f), an.M(22.0f), an.M(6.0f));
        w8Var.setTextSize(1, pwa.S0);
        int i2 = fqd.d5;
        hrd.X(w8Var, i2, null);
        drd K = hrd.K(0.2f, i2);
        hrd.n(w8Var, 2, K.a, -1, 2, K.d, null);
        w8Var.setText(o24.m(charSequence == null ? "" : charSequence.toString(), w8Var.getPaint().getFontMetricsInt(), true, null, 0));
        this.x1 = new y5e(context);
        nj6 nj6Var = new nj6(context, null);
        this.y1 = nj6Var;
        nj6Var.setDisablePaddingsOffsetY(true);
        nj6Var.setPadding(an.M(22.0f), an.M(12.0f), an.M(22.0f), an.M(6.0f));
        nj6Var.setTextSize(1, pwa.S0);
        hrd.X(nj6Var, i2, null);
        hrd.G(nj6Var, fqd.Rc, null);
        nj6Var.setTextIsSelectable(true);
        hrd.C(nj6Var, fqd.fg, null);
        int u0 = fqd.u0(fqd.gg, this.K0);
        this.C1 = u0;
        try {
            if (Build.VERSION.SDK_INT >= 29 && !mah.b()) {
                Drawable textSelectHandleLeft = nj6Var.getTextSelectHandleLeft();
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                textSelectHandleLeft.setColorFilter(u0, mode);
                nj6Var.setTextSelectHandleLeft(textSelectHandleLeft);
                this.z1 = textSelectHandleLeft;
                Drawable textSelectHandleRight = nj6Var.getTextSelectHandleRight();
                textSelectHandleRight.setColorFilter(u0, mode);
                nj6Var.setTextSelectHandleRight(textSelectHandleRight);
                this.A1 = textSelectHandleRight;
            }
        } catch (Exception unused) {
        }
        this.x1.addView(this.y1, hyg.c(-1.0f, -1));
        if (this.p1 != null) {
            f0a f0aVar = new f0a(this.a, null, context);
            this.q1 = f0aVar;
            f0aVar.setPadding(an.M(22.0f), an.M(12.0f), an.M(22.0f), an.M(6.0f));
            f0aVar.set(this.p1);
            f0aVar.setTranslationLoading(true);
            f0a f0aVar2 = new f0a(this.a, null, context);
            this.r1 = f0aVar2;
            f0aVar2.setPadding(an.M(22.0f), an.M(12.0f), an.M(22.0f), an.M(6.0f));
        }
        z5e z5eVar = new z5e(this, context);
        this.F1 = z5eVar;
        z5eVar.setOverScrollMode(1);
        z5eVar.setPadding(0, an.M(56.0f) + an.m, 0, an.M(80.0f));
        z5eVar.setClipToPadding(true);
        vh6 vh6Var = new vh6();
        z5eVar.setLayoutManager(vh6Var);
        View view = this.p1 != null ? this.q1 : this.w1;
        n6e n6eVar = new n6e();
        n6eVar.e = 1;
        n6eVar.c = context;
        n6eVar.d = view;
        this.G1 = n6eVar;
        z5eVar.setAdapter(n6eVar);
        z5eVar.setOnScrollListener(new a6e(this));
        b6e b6eVar = new b6e(this);
        b6eVar.n(180L);
        b6eVar.o(new LinearInterpolator());
        z5eVar.setItemAnimator(b6eVar);
        this.b.addView(z5eVar, hyg.e(-1, -2, 80));
        hod hodVar = new hod();
        this.H1 = hodVar;
        hodVar.Q(z5eVar);
        hodVar.z0 = vh6Var;
        sod m = hodVar.m(context);
        this.I1 = m;
        an.F2(m);
        this.b.addView(m, hyg.e(-1, -1, q28.D1));
        f0a f0aVar3 = this.r1;
        if (f0aVar3 != null) {
            f0aVar3.setTextSelectionHelper(hodVar);
        }
        l6e l6eVar = new l6e(this, context);
        this.v1 = l6eVar;
        this.b.addView(l6eVar, hyg.e(-1, 78, 55));
        FrameLayout frameLayout = new FrameLayout(context);
        hrd.h(fqd.b5, null, frameLayout);
        View view2 = new View(context);
        this.J1 = view2;
        hrd.h(fqd.P5, null, view2);
        view2.setAlpha(0.0f);
        frameLayout.addView(view2, hyg.a(-1.0f, an.i1() / an.O(1.0f), 55));
        TextView textView = new TextView(context);
        this.K1 = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(17);
        hrd.X(textView, fqd.Bi, null);
        textView.setTypeface(an.o());
        textView.setTextSize(1, 14.0f);
        textView.setText(oo6.M0(2131751960, null));
        int v0 = fqd.v0(null, fqd.xi, false);
        this.B1 = v0;
        textView.setBackground(xpd.e(v0, 24.0f));
        textView.setOnClickListener(new w5e(this, b));
        frameLayout.addView(textView, hyg.d(-1, 48.0f, 87, 16.0f, 16.0f, 16.0f, 16.0f));
        this.b.addView(frameLayout, hyg.e(-1, -2, 87));
        P0();
    }

    public static SpannableStringBuilder A0(SpannableStringBuilder spannableStringBuilder) {
        if (spannableStringBuilder.length() <= 0) {
            return null;
        }
        spannableStringBuilder.replace(0, 1, (CharSequence) spannableStringBuilder.toString().substring(0, 1).toUpperCase());
        return spannableStringBuilder;
    }

    public static String B0(String str) {
        if (str == null || str.length() <= 0) {
            return null;
        }
        return str.substring(0, 1).toUpperCase() + str.substring(1);
    }

    public static String D0() {
        return wp7.g1().getString("translate_to_language", oo6.D0().y.getLanguage());
    }

    public static HashMap E0(CharSequence charSequence) {
        HashMap hashMap = new HashMap();
        if (charSequence != null) {
            ArrayList j = o24.j(charSequence, null);
            String charSequence2 = charSequence.toString();
            for (int i = 0; i < j.size(); i++) {
                m24 m24Var = (m24) j.get(i);
                if (m24Var != null && m24Var.c != null) {
                    String substring = charSequence2.substring(m24Var.a, m24Var.b);
                    ArrayList arrayList = (ArrayList) hashMap.get(substring);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        hashMap.put(substring, arrayList);
                    }
                    arrayList.add(m24Var);
                }
            }
        }
        return hashMap;
    }

    public static String G0(String str, boolean[] zArr, boolean[] zArr2) {
        lo6 lo6Var;
        String str2;
        if (str == null || str.equals("und") || str.equals(CallAudioDevice.NAME_AUTO)) {
            return null;
        }
        String str3 = str.split("_")[0];
        if ("nb".equals(str3)) {
            str3 = "no";
        }
        if (zArr != null) {
            String N0 = oo6.N0("TranslateLanguage" + str3.toUpperCase());
            boolean startsWith = N0.startsWith("LOC_ERR");
            zArr[0] = startsWith ^ true;
            if (!startsWith) {
                return N0;
            }
        }
        if (zArr2 != null) {
            String N02 = oo6.N0("TranslateLanguageGenitive" + str3.toUpperCase());
            boolean startsWith2 = N02.startsWith("LOC_ERR");
            zArr2[0] = startsWith2 ^ true;
            if (!startsWith2) {
                return N02;
            }
        }
        String O0 = O0(str, false);
        if (O0 == null) {
            O0 = O0(str3, false);
        }
        if (O0 != null) {
            return O0;
        }
        if ("no".equals(str)) {
            str = "nb";
        }
        lo6 lo6Var2 = oo6.D0().B;
        Iterator it = oo6.D0().N.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                lo6Var = null;
                break;
            }
            lo6Var = (lo6) it.next();
            String str4 = lo6Var.d;
            if (str4 != null && str4.equals("remote") && ((str2 = lo6Var.c) == null || !str2.endsWith("_raw"))) {
                String str5 = lo6Var.f;
                if (str5 != null && str5.equals(str)) {
                    break;
                }
            }
        }
        if (lo6Var == null) {
            return null;
        }
        return (lo6Var2 == null || !"en".equals(lo6Var2.f)) ? lo6Var.a : lo6Var.b;
    }

    public static String H0(String str) {
        String G0 = G0(str, null, null);
        if (G0 == null) {
            return null;
        }
        return G0.substring(0, 1).toUpperCase() + G0.substring(1);
    }

    public static TLRPC.TL_textWithEntities I0(TLRPC.TL_textWithEntities tL_textWithEntities, TLRPC.TL_textWithEntities tL_textWithEntities2) {
        m24 m24Var;
        ArrayList<TLRPC.MessageEntity> arrayList;
        if (tL_textWithEntities2 == null || tL_textWithEntities2.text == null) {
            return null;
        }
        for (int i = 0; i < tL_textWithEntities2.entities.size(); i++) {
            TLRPC.MessageEntity messageEntity = tL_textWithEntities2.entities.get(i);
            if (messageEntity instanceof TLRPC.TL_messageEntityTextUrl) {
                if (messageEntity.url != null) {
                    String str = tL_textWithEntities2.text;
                    int i2 = messageEntity.offset;
                    String substring = str.substring(i2, messageEntity.length + i2);
                    if (TextUtils.equals(substring, messageEntity.url)) {
                        TLRPC.TL_messageEntityUrl tL_messageEntityUrl = new TLRPC.TL_messageEntityUrl();
                        tL_messageEntityUrl.offset = messageEntity.offset;
                        tL_messageEntityUrl.length = messageEntity.length;
                        tL_textWithEntities2.entities.set(i, tL_messageEntityUrl);
                    } else if (messageEntity.url.startsWith("https://t.me/") && substring.startsWith("@") && TextUtils.equals(substring.substring(1), messageEntity.url.substring(13))) {
                        TLRPC.TL_messageEntityMention tL_messageEntityMention = new TLRPC.TL_messageEntityMention();
                        tL_messageEntityMention.offset = messageEntity.offset;
                        tL_messageEntityMention.length = messageEntity.length;
                        tL_textWithEntities2.entities.set(i, tL_messageEntityMention);
                    }
                }
            } else if ((messageEntity instanceof TLRPC.TL_messageEntityPre) && tL_textWithEntities != null && (arrayList = tL_textWithEntities.entities) != null && i < arrayList.size() && (tL_textWithEntities.entities.get(i) instanceof TLRPC.TL_messageEntityPre)) {
                messageEntity.language = tL_textWithEntities.entities.get(i).language;
            }
        }
        if (tL_textWithEntities != null && tL_textWithEntities.text != null && !tL_textWithEntities.entities.isEmpty()) {
            HashMap E0 = E0(tL_textWithEntities.text);
            HashMap E02 = E0(tL_textWithEntities2.text);
            for (int i3 = 0; i3 < tL_textWithEntities.entities.size(); i3++) {
                TLRPC.MessageEntity messageEntity2 = tL_textWithEntities.entities.get(i3);
                if (messageEntity2 instanceof TLRPC.TL_messageEntityCustomEmoji) {
                    String str2 = tL_textWithEntities.text;
                    int i4 = messageEntity2.offset;
                    String substring2 = str2.substring(i4, messageEntity2.length + i4);
                    if (!TextUtils.isEmpty(substring2)) {
                        ArrayList arrayList2 = (ArrayList) E0.get(substring2);
                        ArrayList arrayList3 = (ArrayList) E02.get(substring2);
                        if (arrayList2 != null && arrayList3 != null) {
                            int i5 = 0;
                            while (true) {
                                if (i5 >= arrayList2.size()) {
                                    i5 = -1;
                                    break;
                                }
                                m24 m24Var2 = (m24) arrayList2.get(i5);
                                int i6 = m24Var2.a;
                                int i7 = messageEntity2.offset;
                                if (i6 == i7 && m24Var2.b == i7 + messageEntity2.length) {
                                    break;
                                }
                                i5++;
                            }
                            if (i5 >= 0 && i5 < arrayList3.size() && (m24Var = (m24) arrayList3.get(i5)) != null) {
                                int i8 = m24Var.b;
                                int i9 = m24Var.a;
                                int i10 = 0;
                                while (true) {
                                    if (i10 >= tL_textWithEntities2.entities.size()) {
                                        TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
                                        TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji2 = (TLRPC.TL_messageEntityCustomEmoji) messageEntity2;
                                        tL_messageEntityCustomEmoji.document_id = tL_messageEntityCustomEmoji2.document_id;
                                        tL_messageEntityCustomEmoji.document = tL_messageEntityCustomEmoji2.document;
                                        tL_messageEntityCustomEmoji.offset = i9;
                                        tL_messageEntityCustomEmoji.length = i8 - i9;
                                        tL_textWithEntities2.entities.add(tL_messageEntityCustomEmoji);
                                        break;
                                    }
                                    TLRPC.MessageEntity messageEntity3 = tL_textWithEntities2.entities.get(i10);
                                    if (messageEntity3 instanceof TLRPC.TL_messageEntityCustomEmoji) {
                                        int i11 = messageEntity3.offset;
                                        if (!an.D1(i9, i8, i11, messageEntity3.length + i11)) {
                                        }
                                    }
                                    i10++;
                                }
                            }
                        }
                    }
                }
            }
        }
        return tL_textWithEntities2;
    }

    public static void L0(String str) {
        wp7.g1().edit().putString("translate_to_language", str).apply();
    }

    public static e6e M0(Activity activity, qx1 qx1Var, TLRPC.InputPeer inputPeer, int i, boolean z, String str, String str2, CharSequence charSequence, boolean z2, zq1 zq1Var, Runnable runnable) {
        e6e e6eVar = new e6e(activity, str, str2, charSequence, inputPeer, i, z, runnable);
        e6eVar.K0(z2);
        e6eVar.L1 = qx1Var;
        e6eVar.M1 = zq1Var;
        if (qx1Var.getParentActivity() != null) {
            qx1Var.showDialog(e6eVar);
        }
        return e6eVar;
    }

    public static void N0(Context context, e eVar, String str, String str2, CharSequence charSequence, u42 u42Var, ptb ptbVar) {
        if (context == null) {
            return;
        }
        g6e g6eVar = new g6e(context, str, str2, charSequence, ptbVar);
        g6eVar.K0(false);
        g6eVar.L1 = eVar;
        g6eVar.M1 = u42Var;
        if (eVar == null) {
            g6eVar.show();
        } else if (eVar.getParentActivity() != null) {
            eVar.showDialog(g6eVar);
        }
    }

    public static String O0(String str, boolean z) {
        if (str == null) {
            return null;
        }
        if (R1 == null) {
            R1 = new HashMap();
            try {
                Locale[] availableLocales = Locale.getAvailableLocales();
                for (int i = 0; i < availableLocales.length; i++) {
                    R1.put(availableLocales[i].getLanguage(), availableLocales[i]);
                    String country = availableLocales[i].getCountry();
                    if (country != null && country.length() > 0) {
                        R1.put(availableLocales[i].getLanguage() + "-" + country.toLowerCase(), availableLocales[i]);
                    }
                }
            } catch (Exception unused) {
            }
        }
        String lowerCase = str.replace("_", "-").toLowerCase();
        try {
            Locale locale = (Locale) R1.get(lowerCase);
            if (locale == null) {
                return null;
            }
            String displayLanguage = locale.getDisplayLanguage(z ? locale : Locale.getDefault());
            if (!lowerCase.contains("-")) {
                return displayLanguage;
            }
            String displayCountry = locale.getDisplayCountry(z ? locale : Locale.getDefault());
            if (TextUtils.isEmpty(displayCountry)) {
                return displayLanguage;
            }
            return displayLanguage + " (" + displayCountry + ")";
        } catch (Exception unused2) {
            return null;
        }
    }

    public static void z0(String str, String str2, String str3, xfe xfeVar) {
        if (str2 == null) {
            cyg.b(str, new x5e(xfeVar, str, str3), new x5e(xfeVar, str, str3), false);
            return;
        }
        String encode = Uri.encode(str);
        if (encode.length() <= 5000) {
            new d6e(str2, str3, encode, xfeVar).start();
            return;
        }
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i < encode.length()) {
            int min = Math.min(i + 5000, encode.length());
            int i2 = min - 1;
            int lastIndexOf = encode.lastIndexOf("%0A", i2);
            if (lastIndexOf < i) {
                lastIndexOf = -1;
            }
            if (lastIndexOf == -1) {
                int lastIndexOf2 = encode.lastIndexOf("%20", i2);
                lastIndexOf = lastIndexOf2 >= i ? lastIndexOf2 : -1;
            }
            if (lastIndexOf != -1) {
                min = lastIndexOf + 3;
            }
            arrayList.add(encode.substring(i, min));
            i = min;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            arrayList2.add(null);
        }
        boolean[] zArr = new boolean[1];
        int i4 = 0;
        while (i4 < arrayList.size()) {
            xfe xfeVar2 = xfeVar;
            new d6e(str2, str3, (String) arrayList.get(i4), new e((Object) zArr, (Object) arrayList2, i4, (Object) xfeVar2, (byte) 10)).start();
            i4++;
            xfeVar = xfeVar2;
        }
    }

    @Override // d01
    public final void C() {
        if (this.k1 != null) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.k1.intValue(), true);
            this.k1 = null;
        }
        super.C();
    }

    public final float C0(boolean z) {
        go goVar;
        z5e z5eVar = this.F1;
        float top = z5eVar.getTop();
        if (z5eVar.getChildCount() >= 1) {
            top += Math.max(0, z5eVar.getChildAt(z5eVar.getChildCount() - 1).getTop());
        }
        float max = Math.max(0.0f, top - an.M(78.0f));
        if (z && (goVar = this.O1) != null) {
            if (!z5eVar.M1 && !this.E1) {
                return goVar.f(false, max);
            }
            goVar.f(true, max);
        }
        return max;
    }

    public final boolean F0() {
        z5e z5eVar;
        float f = 0.0f;
        int i = 0;
        while (true) {
            z5eVar = this.F1;
            if (i >= z5eVar.getChildCount()) {
                break;
            }
            if (RecyclerView.U(z5eVar.getChildAt(i)) == 1) {
                f += r3.getHeight();
            }
            i++;
        }
        return f >= ((float) ((z5eVar.getHeight() - z5eVar.getPaddingTop()) - z5eVar.getPaddingBottom()));
    }

    public final CharSequence J0(CharSequence charSequence) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        if (this.M1 != null || this.L1 != null) {
            for (URLSpan uRLSpan : (URLSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), URLSpan.class)) {
                int spanStart = spannableStringBuilder.getSpanStart(uRLSpan);
                int spanEnd = spannableStringBuilder.getSpanEnd(uRLSpan);
                if (spanStart != -1 && spanEnd != -1) {
                    spannableStringBuilder.removeSpan(uRLSpan);
                    spannableStringBuilder.setSpan(new q1((Object) this, (Object) uRLSpan, (byte) 9), spanStart, spanEnd, 33);
                }
            }
        }
        return o24.m(spannableStringBuilder, this.y1.getPaint().getFontMetricsInt(), true, null, 0);
    }

    public final void K0(boolean z) {
        nj6 nj6Var = this.y1;
        if (nj6Var != null) {
            nj6Var.setTextIsSelectable(!z);
        }
        if (z) {
            getWindow().addFlags(TLObject.FLAG_13);
            an.j2();
        } else {
            getWindow().clearFlags(TLObject.FLAG_13);
            an.j2();
        }
    }

    public final void P0() {
        if (this.k1 != null) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.k1.intValue(), true);
            this.k1 = null;
        }
        if ("alternative".equalsIgnoreCase(wp7.w1(this.a).r4.Z2.f)) {
            Q0();
            return;
        }
        String str = this.t1;
        byte b = 0;
        if (str != null) {
            str = str.split("_")[0];
        }
        if ("nb".equals(str)) {
            str = "no";
        }
        if (this.p1 != null && this.m1 != null) {
            tad tadVar = new tad();
            tadVar.flags |= 1;
            tadVar.peer = this.m1;
            tadVar.id.add(Integer.valueOf(this.n1));
            tadVar.to_lang = z7e.F(str);
            this.k1 = Integer.valueOf(ConnectionsManager.getInstance(this.a).sendRequest(tadVar, new sia(this, (byte) 16)));
            return;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence charSequence = this.l1;
        tL_textWithEntities.text = charSequence == null ? "" : charSequence.toString();
        if (this.o1 && this.m1 != null) {
            iad iadVar = new iad();
            iadVar.peer = this.m1;
            iadVar.id = this.n1;
            iadVar.to_lang = z7e.F(str);
            this.k1 = Integer.valueOf(ConnectionsManager.getInstance(this.a).sendRequestTyped(iadVar, new oc(b), new pm7(this, tL_textWithEntities, (byte) 18)));
            return;
        }
        uad uadVar = new uad();
        TLRPC.InputPeer inputPeer = this.m1;
        int i = uadVar.flags;
        if (inputPeer != null) {
            uadVar.flags = i | 1;
            uadVar.peer = inputPeer;
            uadVar.id.add(Integer.valueOf(this.n1));
        } else {
            uadVar.flags = i | 2;
            uadVar.text.add(tL_textWithEntities);
        }
        uadVar.to_lang = z7e.F(str);
        this.k1 = Integer.valueOf(ConnectionsManager.getInstance(this.a).sendRequest(uadVar, new z2b(this, tL_textWithEntities, (byte) 22)));
    }

    public final void Q0() {
        CharSequence charSequence = this.l1;
        String charSequence2 = charSequence == null ? "" : charSequence.toString();
        String str = this.s1;
        if (str != null) {
            str = str.split("_")[0];
        }
        if ("nb".equals(str)) {
            str = "no";
        }
        String str2 = this.t1;
        if (str2 != null) {
            str2 = str2.split("_")[0];
        }
        z0(charSequence2, str, "nb".equals(str2) ? "no" : str2, new thb(this, (byte) 10));
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.r4) {
            this.w1.invalidate();
            this.y1.invalidate();
        }
    }

    @Override // d01, android.app.Dialog, android.content.DialogInterface, si0
    public void dismiss() {
        super.dismiss();
        q28.e().n(this, q28.r4);
        q28.e().n(this, q28.R5);
        q28.e().n(this, q28.Q5);
    }

    @Override // d01
    public final void m0() {
        try {
            super.m0();
            int v0 = fqd.v0(null, fqd.xi, false);
            TextView textView = this.K1;
            if (textView != null && (v0 != this.B1 || this.D1 != fqd.I.o())) {
                this.B1 = v0;
                this.D1 = fqd.I.o();
                textView.setBackground(xpd.e(v0, 24.0f));
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
        try {
            int u0 = fqd.u0(fqd.gg, this.K0);
            if (u0 != this.C1) {
                this.C1 = u0;
                Drawable drawable = this.z1;
                if (drawable != null) {
                    drawable.setColorFilter(u0, PorterDuff.Mode.SRC_IN);
                }
                Drawable drawable2 = this.A1;
                if (drawable2 != null) {
                    drawable2.setColorFilter(u0, PorterDuff.Mode.SRC_IN);
                }
            }
        } catch (Exception e2) {
            lk4.g(e2, true);
        }
    }

    @Override // d01, android.app.Dialog
    public final void show() {
        super.show();
        q28.e().b(this, q28.r4);
        q28.e().b(this, q28.R5);
        q28.e().b(this, q28.Q5);
    }

    @Override // d01
    public final boolean z() {
        return false;
    }
}
