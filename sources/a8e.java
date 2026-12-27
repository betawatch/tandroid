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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class a8e extends d01 implements a38 {
    public static final String[] Q1 = {"Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/96.0.4664.45 Safari/537.36", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/96.0.4664.110 Safari/537.36", "Mozilla/5.0 (Windows NT 10.0; Win64; x64; rv:94.0) Gecko/20100101 Firefox/94.0", "Mozilla/5.0 (Windows NT 10.0; Win64; x64; rv:95.0) Gecko/20100101 Firefox/95.0", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/96.0.4664.93 Safari/537.36", "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/96.0.4664.55 Safari/537.36"};
    public static HashMap R1;
    public final Drawable A1;
    public int B1;
    public int C1;
    public boolean D1;
    public boolean E1;
    public final l7e F1;
    public final z7e G1;
    public final qpd H1;
    public final bqd I1;
    public final View J1;
    public final TextView K1;
    public e L1;
    public rhe M1;
    public boolean N1;
    public final go O1;
    public Boolean P1;
    public Integer k1;
    public final CharSequence l1;
    public final TLRPC.InputPeer m1;
    public final int n1;
    public final boolean o1;
    public final r7c p1;
    public final e1a q1;
    public final e1a r1;
    public final String s1;
    public String t1;
    public String u1;
    public final x7e v1;
    public final w8 w1;
    public final k7e x1;
    public final pj6 y1;
    public final Drawable z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a8e(Context context, String str, String str2, CharSequence charSequence, TLRPC.InputPeer inputPeer, int i, boolean z, r7c r7cVar) {
        super(1, (krd) null, context, false);
        byte b = 0;
        this.D1 = ord.I.o();
        this.N1 = true;
        this.v0 = 0;
        D();
        this.l1 = charSequence;
        this.m1 = inputPeer;
        this.n1 = i;
        this.o1 = z;
        this.p1 = r7cVar;
        this.s1 = str;
        this.t1 = str2;
        t7e t7eVar = new t7e(this, context);
        this.b = t7eVar;
        this.O1 = new go(320L, t7eVar, d93.h);
        w8 w8Var = new w8(context);
        this.w1 = w8Var;
        w8Var.setPadding(an.M(22.0f), an.M(12.0f), an.M(22.0f), an.M(6.0f));
        w8Var.setTextSize(1, pxa.S0);
        int i2 = ord.d5;
        qsd.X(w8Var, i2, null);
        msd K = qsd.K(0.2f, i2);
        qsd.n(w8Var, 2, K.a, -1, 2, K.d, null);
        w8Var.setText(p24.m(charSequence == null ? "" : charSequence.toString(), w8Var.getPaint().getFontMetricsInt(), true, null, 0));
        this.x1 = new k7e(context);
        pj6 pj6Var = new pj6(context, null);
        this.y1 = pj6Var;
        pj6Var.setDisablePaddingsOffsetY(true);
        pj6Var.setPadding(an.M(22.0f), an.M(12.0f), an.M(22.0f), an.M(6.0f));
        pj6Var.setTextSize(1, pxa.S0);
        qsd.X(pj6Var, i2, null);
        qsd.G(pj6Var, ord.Rc, null);
        pj6Var.setTextIsSelectable(true);
        qsd.C(pj6Var, ord.fg, null);
        int u0 = ord.u0(ord.gg, this.K0);
        this.C1 = u0;
        try {
            if (Build.VERSION.SDK_INT >= 29 && !ach.b()) {
                Drawable textSelectHandleLeft = pj6Var.getTextSelectHandleLeft();
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                textSelectHandleLeft.setColorFilter(u0, mode);
                pj6Var.setTextSelectHandleLeft(textSelectHandleLeft);
                this.z1 = textSelectHandleLeft;
                Drawable textSelectHandleRight = pj6Var.getTextSelectHandleRight();
                textSelectHandleRight.setColorFilter(u0, mode);
                pj6Var.setTextSelectHandleRight(textSelectHandleRight);
                this.A1 = textSelectHandleRight;
            }
        } catch (Exception unused) {
        }
        this.x1.addView(this.y1, tzg.c(-1.0f, -1));
        if (this.p1 != null) {
            e1a e1aVar = new e1a(this.a, null, context);
            this.q1 = e1aVar;
            e1aVar.setPadding(an.M(22.0f), an.M(12.0f), an.M(22.0f), an.M(6.0f));
            e1aVar.set(this.p1);
            e1aVar.setTranslationLoading(true);
            e1a e1aVar2 = new e1a(this.a, null, context);
            this.r1 = e1aVar2;
            e1aVar2.setPadding(an.M(22.0f), an.M(12.0f), an.M(22.0f), an.M(6.0f));
        }
        l7e l7eVar = new l7e(this, context);
        this.F1 = l7eVar;
        l7eVar.setOverScrollMode(1);
        l7eVar.setPadding(0, an.M(56.0f) + an.m, 0, an.M(80.0f));
        l7eVar.setClipToPadding(true);
        xh6 xh6Var = new xh6();
        l7eVar.setLayoutManager(xh6Var);
        View view = this.p1 != null ? this.q1 : this.w1;
        z7e z7eVar = new z7e();
        z7eVar.e = 1;
        z7eVar.c = context;
        z7eVar.d = view;
        this.G1 = z7eVar;
        l7eVar.setAdapter(z7eVar);
        l7eVar.setOnScrollListener(new m7e(this));
        n7e n7eVar = new n7e(this);
        n7eVar.n(180L);
        n7eVar.o(new LinearInterpolator());
        l7eVar.setItemAnimator(n7eVar);
        this.b.addView(l7eVar, tzg.e(-1, -2, 80));
        qpd qpdVar = new qpd();
        this.H1 = qpdVar;
        qpdVar.Q(l7eVar);
        qpdVar.z0 = xh6Var;
        bqd m = qpdVar.m(context);
        this.I1 = m;
        an.F2(m);
        this.b.addView(m, tzg.e(-1, -1, e38.D1));
        e1a e1aVar3 = this.r1;
        if (e1aVar3 != null) {
            e1aVar3.setTextSelectionHelper(qpdVar);
        }
        x7e x7eVar = new x7e(this, context);
        this.v1 = x7eVar;
        this.b.addView(x7eVar, tzg.e(-1, 78, 55));
        FrameLayout frameLayout = new FrameLayout(context);
        qsd.h(ord.b5, null, frameLayout);
        View view2 = new View(context);
        this.J1 = view2;
        qsd.h(ord.P5, null, view2);
        view2.setAlpha(0.0f);
        frameLayout.addView(view2, tzg.a(-1.0f, an.i1() / an.O(1.0f), 55));
        TextView textView = new TextView(context);
        this.K1 = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(17);
        qsd.X(textView, ord.Bi, null);
        textView.setTypeface(an.o());
        textView.setTextSize(1, 14.0f);
        textView.setText(qo6.M0(2131751960, null));
        int v0 = ord.v0(null, ord.xi, false);
        this.B1 = v0;
        textView.setBackground(grd.e(v0, 24.0f));
        textView.setOnClickListener(new i7e(this, b));
        frameLayout.addView(textView, tzg.d(-1, 48.0f, 87, 16.0f, 16.0f, 16.0f, 16.0f));
        this.b.addView(frameLayout, tzg.e(-1, -2, 87));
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
        return kq7.g1().getString("translate_to_language", qo6.D0().y.getLanguage());
    }

    public static HashMap E0(CharSequence charSequence) {
        HashMap hashMap = new HashMap();
        if (charSequence != null) {
            ArrayList j = p24.j(charSequence, null);
            String charSequence2 = charSequence.toString();
            for (int i = 0; i < j.size(); i++) {
                n24 n24Var = (n24) j.get(i);
                if (n24Var != null && n24Var.c != null) {
                    String substring = charSequence2.substring(n24Var.a, n24Var.b);
                    ArrayList arrayList = (ArrayList) hashMap.get(substring);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        hashMap.put(substring, arrayList);
                    }
                    arrayList.add(n24Var);
                }
            }
        }
        return hashMap;
    }

    public static String G0(String str, boolean[] zArr, boolean[] zArr2) {
        no6 no6Var;
        String str2;
        if (str == null || str.equals("und") || str.equals(CallAudioDevice.NAME_AUTO)) {
            return null;
        }
        String str3 = str.split("_")[0];
        if ("nb".equals(str3)) {
            str3 = "no";
        }
        if (zArr != null) {
            String N0 = qo6.N0("TranslateLanguage" + str3.toUpperCase());
            boolean startsWith = N0.startsWith("LOC_ERR");
            zArr[0] = startsWith ^ true;
            if (!startsWith) {
                return N0;
            }
        }
        if (zArr2 != null) {
            String N02 = qo6.N0("TranslateLanguageGenitive" + str3.toUpperCase());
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
        no6 no6Var2 = qo6.D0().B;
        Iterator it = qo6.D0().N.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                no6Var = null;
                break;
            }
            no6Var = (no6) it.next();
            String str4 = no6Var.d;
            if (str4 != null && str4.equals("remote") && ((str2 = no6Var.c) == null || !str2.endsWith("_raw"))) {
                String str5 = no6Var.f;
                if (str5 != null && str5.equals(str)) {
                    break;
                }
            }
        }
        if (no6Var == null) {
            return null;
        }
        return (no6Var2 == null || !"en".equals(no6Var2.f)) ? no6Var.a : no6Var.b;
    }

    public static String H0(String str) {
        String G0 = G0(str, null, null);
        if (G0 == null) {
            return null;
        }
        return G0.substring(0, 1).toUpperCase() + G0.substring(1);
    }

    public static TLRPC.TL_textWithEntities I0(TLRPC.TL_textWithEntities tL_textWithEntities, TLRPC.TL_textWithEntities tL_textWithEntities2) {
        n24 n24Var;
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
                                n24 n24Var2 = (n24) arrayList2.get(i5);
                                int i6 = n24Var2.a;
                                int i7 = messageEntity2.offset;
                                if (i6 == i7 && n24Var2.b == i7 + messageEntity2.length) {
                                    break;
                                }
                                i5++;
                            }
                            if (i5 >= 0 && i5 < arrayList3.size() && (n24Var = (n24) arrayList3.get(i5)) != null) {
                                int i8 = n24Var.b;
                                int i9 = n24Var.a;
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
        kq7.g1().edit().putString("translate_to_language", str).apply();
    }

    public static q7e M0(Activity activity, rx1 rx1Var, TLRPC.InputPeer inputPeer, int i, boolean z, String str, String str2, CharSequence charSequence, boolean z2, ar1 ar1Var, Runnable runnable) {
        q7e q7eVar = new q7e(activity, str, str2, charSequence, inputPeer, i, z, runnable);
        q7eVar.K0(z2);
        q7eVar.L1 = rx1Var;
        q7eVar.M1 = ar1Var;
        if (rx1Var.getParentActivity() != null) {
            rx1Var.showDialog(q7eVar);
        }
        return q7eVar;
    }

    public static void N0(Context context, e eVar, String str, String str2, CharSequence charSequence, v42 v42Var, oub oubVar) {
        if (context == null) {
            return;
        }
        s7e s7eVar = new s7e(context, str, str2, charSequence, oubVar);
        s7eVar.K0(false);
        s7eVar.L1 = eVar;
        s7eVar.M1 = v42Var;
        if (eVar == null) {
            s7eVar.show();
        } else if (eVar.getParentActivity() != null) {
            eVar.showDialog(s7eVar);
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

    public static void z0(String str, String str2, String str3, jhe jheVar) {
        if (str2 == null) {
            nzg.b(str, new j7e(jheVar, str, str3), new j7e(jheVar, str, str3), false);
            return;
        }
        String encode = Uri.encode(str);
        if (encode.length() <= 5000) {
            new p7e(str2, str3, encode, jheVar).start();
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
            jhe jheVar2 = jheVar;
            new p7e(str2, str3, (String) arrayList.get(i4), new e((Object) zArr, (Object) arrayList2, i4, (Object) jheVar2, (byte) 10)).start();
            i4++;
            jheVar = jheVar2;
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
        l7e l7eVar = this.F1;
        float top = l7eVar.getTop();
        if (l7eVar.getChildCount() >= 1) {
            top += Math.max(0, l7eVar.getChildAt(l7eVar.getChildCount() - 1).getTop());
        }
        float max = Math.max(0.0f, top - an.M(78.0f));
        if (z && (goVar = this.O1) != null) {
            if (!l7eVar.M1 && !this.E1) {
                return goVar.f(false, max);
            }
            goVar.f(true, max);
        }
        return max;
    }

    public final boolean F0() {
        l7e l7eVar;
        float f = 0.0f;
        int i = 0;
        while (true) {
            l7eVar = this.F1;
            if (i >= l7eVar.getChildCount()) {
                break;
            }
            if (RecyclerView.U(l7eVar.getChildAt(i)) == 1) {
                f += r3.getHeight();
            }
            i++;
        }
        return f >= ((float) ((l7eVar.getHeight() - l7eVar.getPaddingTop()) - l7eVar.getPaddingBottom()));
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
        return p24.m(spannableStringBuilder, this.y1.getPaint().getFontMetricsInt(), true, null, 0);
    }

    public final void K0(boolean z) {
        pj6 pj6Var = this.y1;
        if (pj6Var != null) {
            pj6Var.setTextIsSelectable(!z);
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
        if ("alternative".equalsIgnoreCase(kq7.w1(this.a).r4.a3.f)) {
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
            dcd dcdVar = new dcd();
            dcdVar.flags |= 1;
            dcdVar.peer = this.m1;
            dcdVar.id.add(Integer.valueOf(this.n1));
            dcdVar.to_lang = l9e.F(str);
            this.k1 = Integer.valueOf(ConnectionsManager.getInstance(this.a).sendRequest(dcdVar, new sja(this, (byte) 16)));
            return;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence charSequence = this.l1;
        tL_textWithEntities.text = charSequence == null ? "" : charSequence.toString();
        if (this.o1 && this.m1 != null) {
            sbd sbdVar = new sbd();
            sbdVar.peer = this.m1;
            sbdVar.id = this.n1;
            sbdVar.to_lang = l9e.F(str);
            this.k1 = Integer.valueOf(ConnectionsManager.getInstance(this.a).sendRequestTyped(sbdVar, new oc(b), new en7(this, tL_textWithEntities, (byte) 18)));
            return;
        }
        ecd ecdVar = new ecd();
        TLRPC.InputPeer inputPeer = this.m1;
        int i = ecdVar.flags;
        if (inputPeer != null) {
            ecdVar.flags = i | 1;
            ecdVar.peer = inputPeer;
            ecdVar.id.add(Integer.valueOf(this.n1));
        } else {
            ecdVar.flags = i | 2;
            ecdVar.text.add(tL_textWithEntities);
        }
        ecdVar.to_lang = l9e.F(str);
        this.k1 = Integer.valueOf(ConnectionsManager.getInstance(this.a).sendRequest(ecdVar, new x3b(this, tL_textWithEntities, (byte) 23)));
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
        z0(charSequence2, str, "nb".equals(str2) ? "no" : str2, new sib(this, (byte) 10));
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.r4) {
            this.w1.invalidate();
            this.y1.invalidate();
        }
    }

    @Override // d01, android.app.Dialog, android.content.DialogInterface, si0
    public void dismiss() {
        super.dismiss();
        e38.e().n(this, e38.r4);
        e38.e().n(this, e38.R5);
        e38.e().n(this, e38.Q5);
    }

    @Override // d01
    public final void m0() {
        try {
            super.m0();
            int v0 = ord.v0(null, ord.xi, false);
            TextView textView = this.K1;
            if (textView != null && (v0 != this.B1 || this.D1 != ord.I.o())) {
                this.B1 = v0;
                this.D1 = ord.I.o();
                textView.setBackground(grd.e(v0, 24.0f));
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
        try {
            int u0 = ord.u0(ord.gg, this.K0);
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
            mk4.g(e2, true);
        }
    }

    @Override // d01, android.app.Dialog
    public final void show() {
        super.show();
        e38.e().b(this, e38.r4);
        e38.e().b(this, e38.R5);
        e38.e().b(this, e38.Q5);
    }

    @Override // d01
    public final boolean z() {
        return false;
    }
}
