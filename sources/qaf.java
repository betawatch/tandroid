// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LocalTranslate.LocalTranslate;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class qaf extends ny0 implements fq7 {
    public static final String[] d2 = {"Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/96.0.4664.45 Safari/537.36", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/96.0.4664.110 Safari/537.36", "Mozilla/5.0 (Windows NT 10.0; Win64; x64; rv:94.0) Gecko/20100101 Firefox/94.0", "Mozilla/5.0 (Windows NT 10.0; Win64; x64; rv:95.0) Gecko/20100101 Firefox/95.0", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/96.0.4664.93 Safari/537.36", "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/96.0.4664.55 Safari/537.36"};
    public static HashMap e2;
    public final Drawable A1;
    public int B1;
    public int C1;
    public boolean D1;
    public boolean E1;
    public final b78 F1;
    public final paf G1;
    public final fte H1;
    public final pte I1;
    public final View J1;
    public final TextView K1;
    public e L1;
    public yjf M1;
    public boolean N1;
    public final ArrayList O1;
    public y06 P1;
    public hab Q1;
    public int R1;
    public boolean S1;
    public z9f T1;
    public final t9f U1;
    public gaf V1;
    public fu9 W1;
    public n57 X1;
    public ArrayList Y1;
    public kn1 Z1;
    public boolean a2;
    public final un b2;
    public Boolean c2;
    public Integer k1;
    public final CharSequence l1;
    public final r2c m1;
    public final int n1;
    public final boolean o1;
    public final prc p1;
    public final sj9 q1;
    public final sj9 r1;
    public final String s1;
    public String t1;
    public String u1;
    public final naf v1;
    public final w8 w1;
    public final eg8 x1;
    public final x76 y1;
    public final Drawable z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qaf(Context context, String str, String str2, CharSequence charSequence, ArrayList arrayList, r2c r2cVar, int i, boolean z, prc prcVar) {
        super(1, (ave) null, context, false);
        byte b = 1;
        this.D1 = eve.I.o();
        this.N1 = true;
        this.U1 = new t9f(this, b);
        this.v0 = 0;
        D();
        this.l1 = charSequence;
        this.O1 = arrayList;
        this.m1 = r2cVar;
        this.n1 = i;
        this.o1 = z;
        this.p1 = prcVar;
        this.s1 = str;
        this.t1 = str2;
        haf hafVar = new haf(this, context);
        this.b = hafVar;
        this.b2 = new un(320L, hafVar, q33.h);
        w8 w8Var = new w8(context);
        this.w1 = w8Var;
        w8Var.setPadding(pm.M(22.0f), pm.M(12.0f), pm.M(22.0f), pm.M(6.0f));
        w8Var.setTextSize(1, yda.S0);
        int i2 = eve.d5;
        fwe.X(w8Var, i2, null);
        bwe K = fwe.K(0.2f, i2);
        fwe.n(w8Var, 2, K.a, -1, 2, K.d, null);
        w8Var.setText(lw3.m(charSequence == null ? "" : charSequence.toString(), w8Var.getPaint().getFontMetricsInt(), true, null, 0));
        this.x1 = new eg8(context, (byte) 25);
        x76 x76Var = new x76(context, null);
        this.y1 = x76Var;
        x76Var.setDisablePaddingsOffsetY(true);
        x76Var.setPadding(pm.M(22.0f), pm.M(12.0f), pm.M(22.0f), pm.M(6.0f));
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 28) {
            x76Var.setFallbackLineSpacing(false);
        }
        x76Var.setTextSize(1, yda.S0);
        fwe.X(x76Var, i2, null);
        fwe.G(x76Var, eve.Rc, null);
        x76Var.setTextIsSelectable(true);
        x76Var.setOnLinkLongPressListener(new nn8(this, (byte) 2));
        fwe.C(x76Var, eve.fg, null);
        int u0 = eve.u0(eve.gg, this.K0);
        this.C1 = u0;
        if (i3 >= 29) {
            try {
                if (!dgi.b()) {
                    Drawable textSelectHandleLeft = x76Var.getTextSelectHandleLeft();
                    PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                    textSelectHandleLeft.setColorFilter(u0, mode);
                    x76Var.setTextSelectHandleLeft(textSelectHandleLeft);
                    this.z1 = textSelectHandleLeft;
                    Drawable textSelectHandleRight = x76Var.getTextSelectHandleRight();
                    textSelectHandleRight.setColorFilter(u0, mode);
                    x76Var.setTextSelectHandleRight(textSelectHandleRight);
                    this.A1 = textSelectHandleRight;
                }
            } catch (Exception unused) {
            }
        }
        this.x1.addView(this.y1, f2i.c(-1.0f, -1));
        if (this.p1 != null) {
            sj9 sj9Var = new sj9(this.a, null, context);
            this.q1 = sj9Var;
            sj9Var.setPadding(pm.M(22.0f), pm.M(12.0f), pm.M(22.0f), pm.M(6.0f));
            sj9Var.set(this.p1);
            sj9Var.setTranslationLoading(true);
            sj9 sj9Var2 = new sj9(this.a, null, context);
            this.r1 = sj9Var2;
            sj9Var2.setPadding(pm.M(22.0f), pm.M(12.0f), pm.M(22.0f), pm.M(6.0f));
        }
        b78 b78Var = new b78((byte) 10, context, this);
        this.F1 = b78Var;
        b78Var.setOverScrollMode(1);
        b78Var.setPadding(0, pm.M(56.0f) + pm.m, 0, pm.M(80.0f));
        b78Var.setClipToPadding(true);
        h66 h66Var = new h66();
        b78Var.setLayoutManager(h66Var);
        View view = this.p1 != null ? this.q1 : this.w1;
        paf pafVar = new paf();
        pafVar.e = 1;
        pafVar.c = context;
        pafVar.d = view;
        this.G1 = pafVar;
        b78Var.setAdapter(pafVar);
        pafVar.f = b78Var;
        b78Var.setOnScrollListener(new uha(this, (byte) 15));
        daf dafVar = new daf(this);
        dafVar.n(180L);
        dafVar.o(new LinearInterpolator());
        b78Var.setItemAnimator(dafVar);
        this.b.addView(b78Var, f2i.e(-1, -2, 80));
        fte fteVar = new fte();
        this.H1 = fteVar;
        fteVar.Q(b78Var);
        fteVar.z0 = h66Var;
        pte m = fteVar.m(context);
        this.I1 = m;
        pm.F2(m);
        this.b.addView(m, f2i.e(-1, -1, jq7.D1));
        sj9 sj9Var3 = this.r1;
        if (sj9Var3 != null) {
            sj9Var3.setTextSelectionHelper(fteVar);
        }
        naf nafVar = new naf(this, context);
        this.v1 = nafVar;
        this.b.addView(nafVar, f2i.e(-1, 78, 55));
        FrameLayout frameLayout = new FrameLayout(context);
        fwe.h(eve.b5, null, frameLayout);
        View view2 = new View(context);
        this.J1 = view2;
        fwe.h(eve.P5, null, view2);
        view2.setAlpha(0.0f);
        frameLayout.addView(view2, f2i.a(-1.0f, pm.i1() / pm.O(1.0f), 55));
        TextView textView = new TextView(context);
        this.K1 = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(17);
        fwe.X(textView, eve.Bi, null);
        textView.setTypeface(pm.o());
        textView.setTextSize(1, 14.0f);
        textView.setText(md6.M0(2131751960, null));
        int v0 = eve.v0(null, eve.xi, false);
        this.B1 = v0;
        textView.setBackground(wue.e(v0, 24.0f));
        textView.setOnClickListener(new t4f(this, b));
        frameLayout.addView(textView, f2i.d(-1, 48.0f, 87, 16.0f, 16.0f, 16.0f, 16.0f));
        this.b.addView(frameLayout, f2i.e(-1, -2, 87));
        U0();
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

    public static String E0() {
        return rd7.g1().getString("translate_to_language", md6.D0().y.getLanguage());
    }

    public static HashMap F0(CharSequence charSequence) {
        HashMap hashMap = new HashMap();
        if (charSequence != null) {
            ArrayList j = lw3.j(charSequence, null);
            String charSequence2 = charSequence.toString();
            for (int i = 0; i < j.size(); i++) {
                jw3 jw3Var = (jw3) j.get(i);
                if (jw3Var != null && jw3Var.c != null) {
                    String substring = charSequence2.substring(jw3Var.a, jw3Var.b);
                    ArrayList arrayList = (ArrayList) hashMap.get(substring);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        hashMap.put(substring, arrayList);
                    }
                    arrayList.add(jw3Var);
                }
            }
        }
        return hashMap;
    }

    public static String H0(String str, boolean[] zArr, boolean[] zArr2) {
        jd6 jd6Var;
        String str2;
        if (str == null || str.equals("und") || str.equals(CallAudioDevice.NAME_AUTO)) {
            return null;
        }
        String str3 = str.split("_")[0];
        if ("nb".equals(str3)) {
            str3 = "no";
        }
        if (zArr != null) {
            String N0 = md6.N0("TranslateLanguage" + str3.toUpperCase());
            boolean startsWith = N0.startsWith("LOC_ERR");
            zArr[0] = startsWith ^ true;
            if (!startsWith) {
                return N0;
            }
        }
        if (zArr2 != null) {
            String N02 = md6.N0("TranslateLanguageGenitive" + str3.toUpperCase());
            boolean startsWith2 = N02.startsWith("LOC_ERR");
            zArr2[0] = startsWith2 ^ true;
            if (!startsWith2) {
                return N02;
            }
        }
        String T0 = T0(str, false);
        if (T0 == null) {
            T0 = T0(str3, false);
        }
        if (T0 != null) {
            return T0;
        }
        if ("no".equals(str)) {
            str = "nb";
        }
        jd6 jd6Var2 = md6.D0().B;
        Iterator it = md6.D0().N.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                jd6Var = null;
                break;
            }
            jd6Var = (jd6) it.next();
            String str4 = jd6Var.d;
            if (str4 != null && str4.equals("remote") && ((str2 = jd6Var.c) == null || !str2.endsWith("_raw"))) {
                String str5 = jd6Var.f;
                if (str5 != null && str5.equals(str)) {
                    break;
                }
            }
        }
        if (jd6Var != null) {
            return (jd6Var2 == null || !"en".equals(jd6Var2.f)) ? jd6Var.a : jd6Var.b;
        }
        if (!TextUtils.isEmpty(str3) && !str3.contains("-")) {
            try {
                String displayLanguage = new Locale(str3).getDisplayLanguage(Locale.getDefault());
                if (!TextUtils.isEmpty(displayLanguage)) {
                    if (!displayLanguage.equalsIgnoreCase(str3)) {
                        return displayLanguage;
                    }
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public static String I0(String str) {
        String H0 = H0(str, null, null);
        if (H0 == null) {
            return null;
        }
        return H0.substring(0, 1).toUpperCase() + H0.substring(1);
    }

    public static h1d L0(h1d h1dVar, h1d h1dVar2) {
        jw3 jw3Var;
        ArrayList<wcc> arrayList;
        if (h1dVar2 == null || h1dVar2.text == null) {
            return null;
        }
        for (int i = 0; i < h1dVar2.entities.size(); i++) {
            wcc wccVar = h1dVar2.entities.get(i);
            if (wccVar instanceof udc) {
                if (wccVar.url != null) {
                    String str = h1dVar2.text;
                    int i2 = wccVar.offset;
                    String substring = str.substring(i2, wccVar.length + i2);
                    if (TextUtils.equals(substring, wccVar.url)) {
                        ydc ydcVar = new ydc();
                        ydcVar.offset = wccVar.offset;
                        ydcVar.length = wccVar.length;
                        h1dVar2.entities.set(i, ydcVar);
                    } else if (wccVar.url.startsWith("https://t.me/") && substring.startsWith("@") && TextUtils.equals(substring.substring(1), wccVar.url.substring(13))) {
                        ndc ndcVar = new ndc();
                        ndcVar.offset = wccVar.offset;
                        ndcVar.length = wccVar.length;
                        h1dVar2.entities.set(i, ndcVar);
                    }
                }
            } else if ((wccVar instanceof rdc) && h1dVar != null && (arrayList = h1dVar.entities) != null && i < arrayList.size() && (h1dVar.entities.get(i) instanceof rdc)) {
                wccVar.language = h1dVar.entities.get(i).language;
            }
        }
        if (h1dVar != null && h1dVar.text != null && !h1dVar.entities.isEmpty()) {
            HashMap F0 = F0(h1dVar.text);
            HashMap F02 = F0(h1dVar2.text);
            for (int i3 = 0; i3 < h1dVar.entities.size(); i3++) {
                wcc wccVar2 = h1dVar.entities.get(i3);
                if (wccVar2 instanceof fdc) {
                    String str2 = h1dVar.text;
                    int i4 = wccVar2.offset;
                    String substring2 = str2.substring(i4, wccVar2.length + i4);
                    if (!TextUtils.isEmpty(substring2)) {
                        ArrayList arrayList2 = (ArrayList) F0.get(substring2);
                        ArrayList arrayList3 = (ArrayList) F02.get(substring2);
                        if (arrayList2 != null && arrayList3 != null) {
                            int i5 = 0;
                            while (true) {
                                if (i5 >= arrayList2.size()) {
                                    i5 = -1;
                                    break;
                                }
                                jw3 jw3Var2 = (jw3) arrayList2.get(i5);
                                int i6 = jw3Var2.a;
                                int i7 = wccVar2.offset;
                                if (i6 == i7 && jw3Var2.b == i7 + wccVar2.length) {
                                    break;
                                }
                                i5++;
                            }
                            if (i5 >= 0 && i5 < arrayList3.size() && (jw3Var = (jw3) arrayList3.get(i5)) != null) {
                                int i8 = jw3Var.b;
                                int i9 = jw3Var.a;
                                int i10 = 0;
                                while (true) {
                                    if (i10 >= h1dVar2.entities.size()) {
                                        fdc fdcVar = new fdc();
                                        fdc fdcVar2 = (fdc) wccVar2;
                                        fdcVar.document_id = fdcVar2.document_id;
                                        fdcVar.document = fdcVar2.document;
                                        fdcVar.offset = i9;
                                        fdcVar.length = i8 - i9;
                                        h1dVar2.entities.add(fdcVar);
                                        break;
                                    }
                                    wcc wccVar3 = h1dVar2.entities.get(i10);
                                    if (wccVar3 instanceof fdc) {
                                        int i11 = wccVar3.offset;
                                        if (!pm.D1(i9, i8, i11, wccVar3.length + i11)) {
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
        return h1dVar2;
    }

    public static void O0(c8 c8Var, String str, String str2) {
        int v = xc6.v(str);
        String[] strArr = str == null ? null : (String[]) xc6.d.get(str);
        if (strArr != null && v >= 0 && v < strArr.length) {
            str = strArr[v];
        }
        String t = on3.t(str);
        CharSequence charSequence = str2;
        if (t != null) {
            charSequence = lw3.m(tm6.p(t, "  ", str2), c8Var.getTextView().getPaint().getFontMetricsInt(), false, null, 0);
        }
        c8Var.setText(charSequence);
        jq7.i(c8Var.getTextView());
    }

    public static void P0(String str) {
        rd7.g1().edit().putString("translate_to_language", str).apply();
    }

    public static caf Q0(Activity activity, ku1 ku1Var, r2c r2cVar, int i, boolean z, String str, String str2, CharSequence charSequence, ArrayList arrayList, boolean z2, uo1 uo1Var, Runnable runnable) {
        caf cafVar = new caf(activity, str, str2, charSequence, arrayList, r2cVar, i, z, runnable);
        cafVar.N0(z2);
        cafVar.L1 = ku1Var;
        cafVar.M1 = uo1Var;
        if (ku1Var.getParentActivity() != null) {
            ku1Var.showDialog(cafVar);
        }
        return cafVar;
    }

    public static void R0(Context context, e eVar, String str, String str2, CharSequence charSequence, h12 h12Var, x7b x7bVar) {
        if (context == null) {
            return;
        }
        caf cafVar = new caf(context, str, str2, charSequence, x7bVar);
        cafVar.N0(false);
        cafVar.L1 = eVar;
        cafVar.M1 = h12Var;
        if (eVar == null) {
            cafVar.show();
        } else if (eVar.getParentActivity() != null) {
            eVar.showDialog(cafVar);
        }
    }

    public static String T0(String str, boolean z) {
        if (str == null) {
            return null;
        }
        if (e2 == null) {
            e2 = new HashMap();
            try {
                Locale[] availableLocales = Locale.getAvailableLocales();
                for (int i = 0; i < availableLocales.length; i++) {
                    e2.put(availableLocales[i].getLanguage(), availableLocales[i]);
                    String country = availableLocales[i].getCountry();
                    if (country != null && country.length() > 0) {
                        e2.put(availableLocales[i].getLanguage() + "-" + country.toLowerCase(), availableLocales[i]);
                    }
                }
            } catch (Exception unused) {
            }
        }
        String lowerCase = str.replace("_", "-").toLowerCase();
        try {
            Locale locale = (Locale) e2.get(lowerCase);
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

    public static void z0(String str, String str2, String str3, qjf qjfVar) {
        if (str2 == null) {
            q06.b(str, new baf(qjfVar, str, str3), new baf(qjfVar, str, str3), false);
            return;
        }
        String encode = Uri.encode(str);
        if (encode.length() <= 5000) {
            new faf(str2, str3, encode, qjfVar).start();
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
            qjf qjfVar2 = qjfVar;
            new faf(str2, str3, (String) arrayList.get(i4), new e((Object) zArr, (Object) arrayList2, i4, (Object) qjfVar2, (byte) 10)).start();
            i4++;
            qjfVar = qjfVar2;
        }
    }

    @Override // ny0
    public final void C() {
        if (this.k1 != null) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.k1.intValue(), true);
            this.k1 = null;
        }
        this.R1++;
        pm.r(this.U1);
        this.T1 = null;
        y06 y06Var = this.P1;
        if (y06Var != null) {
            y06Var.run();
            this.P1 = null;
        }
        fu9 fu9Var = this.W1;
        if (fu9Var != null) {
            fu9Var.dismiss();
            this.W1 = null;
        }
        super.C();
    }

    public final void C0(cff cffVar) {
        if (this.a2) {
            return;
        }
        cffVar.a();
        new d41((FrameLayout) this.b, this.K0).i(md6.M0(2131743545, null)).j();
    }

    public final float D0(boolean z) {
        un unVar;
        b78 b78Var = this.F1;
        float top = b78Var.getTop();
        if (b78Var.getChildCount() >= 1) {
            top += Math.max(0, b78Var.getChildAt(b78Var.getChildCount() - 1).getTop());
        }
        float max = Math.max(0.0f, top - pm.M(78.0f));
        float paddingTop = b78Var.getPaddingTop() - pm.M(78.0f);
        float f = pm.m;
        if (paddingTop > 0.0f && paddingTop < f && max < f) {
            max = Math.max(0.0f, ((max - paddingTop) / (f - paddingTop)) * f);
        }
        if (z && (unVar = this.b2) != null) {
            if (!b78Var.M1 && !this.E1) {
                return unVar.f(false, max);
            }
            unVar.f(true, max);
        }
        return max;
    }

    public final boolean G0() {
        b78 b78Var;
        float f = 0.0f;
        int i = 0;
        while (true) {
            b78Var = this.F1;
            if (i >= b78Var.getChildCount()) {
                break;
            }
            if (RecyclerView.U(b78Var.getChildAt(i)) == 1) {
                f += r3.getHeight();
            }
            i++;
        }
        return f >= ((float) ((b78Var.getHeight() - b78Var.getPaddingTop()) - b78Var.getPaddingBottom()));
    }

    public final CharSequence J0(h1d h1dVar) {
        String str = h1dVar.text;
        if (str == null) {
            str = "";
        }
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
        n57.b(valueOf, h1dVar.entities, false, true, false, false, 0);
        CharSequence M0 = M0(valueOf);
        try {
            return n57.Q5(M0, h1dVar.entities, this.y1.getPaint().getFontMetricsInt(), false);
        } catch (Exception e) {
            xc4.g(e, true);
            return M0;
        }
    }

    public final void K0(URLSpan uRLSpan, View view) {
        yjf yjfVar = this.M1;
        if (yjfVar != null) {
            if (((Boolean) yjfVar.a(uRLSpan)).booleanValue()) {
                dismiss();
            }
        } else {
            e eVar = this.L1;
            if (eVar != null) {
                sk.n0(eVar, uRLSpan.getURL(), false, false);
            } else {
                uRLSpan.onClick(view);
            }
        }
    }

    public final CharSequence M0(CharSequence charSequence) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        for (CharacterStyle characterStyle : (CharacterStyle[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), CharacterStyle.class)) {
            int spanStart = spannableStringBuilder.getSpanStart(characterStyle);
            int spanEnd = spannableStringBuilder.getSpanEnd(characterStyle);
            if (spanStart != -1 && spanEnd != -1) {
                if (characterStyle instanceof URLSpan) {
                    spannableStringBuilder.removeSpan(characterStyle);
                } else if (!(characterStyle instanceof cff)) {
                }
                spannableStringBuilder.setSpan(new oaf(this, characterStyle), spanStart, spanEnd, 33);
            }
        }
        return lw3.m(spannableStringBuilder, this.y1.getPaint().getFontMetricsInt(), true, null, 0);
    }

    public final void N0(boolean z) {
        this.a2 = z;
        x76 x76Var = this.y1;
        if (x76Var != null) {
            x76Var.setTextIsSelectable(!z);
        }
        if (z) {
            getWindow().addFlags(TLObject.FLAG_13);
            pm.j2();
        } else {
            getWindow().clearFlags(TLObject.FLAG_13);
            pm.j2();
        }
    }

    public final void S0() {
        this.y1.setVisibility(0);
        hab habVar = this.Q1;
        if (habVar != null) {
            habVar.setVisibility(8);
        }
    }

    public final void U0() {
        byte b = 1;
        if (this.k1 != null) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.k1.intValue(), true);
            this.k1 = null;
        }
        y06 y06Var = this.P1;
        if (y06Var != null) {
            y06Var.run();
            this.P1 = null;
        }
        this.R1++;
        if (LocalTranslate.g() && this.p1 == null && !this.o1) {
            String str = this.s1;
            int i = this.R1;
            h1d h1dVar = new h1d();
            CharSequence charSequence = this.l1;
            h1dVar.text = charSequence != null ? charSequence.toString() : "";
            ArrayList<wcc> arrayList = this.O1;
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            h1dVar.entities = arrayList;
            String i2 = LocalTranslate.i(this.t1);
            if (i2 == null) {
                if (this.N1) {
                    dismiss();
                    return;
                }
                jaf jafVar = this.v1.f;
                String str2 = this.u1;
                this.t1 = str2;
                jafVar.setText(H0(str2, null, null));
                return;
            }
            lo2 lo2Var = new lo2((Object) this, i, (Object) i2, (Object) h1dVar, (byte) 10);
            if (str == null || "und".equals(str) || LocalTranslate.i(str) == null) {
                LocalTranslate.b(new sw4(lo2Var, b), h1dVar.text);
                return;
            } else {
                lo2Var.a(str);
                return;
            }
        }
        if ("alternative".equalsIgnoreCase((String) rd7.w1(this.a).r4.b3.g)) {
            V0();
            return;
        }
        String str3 = this.t1;
        byte b2 = 0;
        if (str3 != null) {
            str3 = str3.split("_")[0];
        }
        if ("nb".equals(str3)) {
            str3 = "no";
        }
        if (this.p1 != null && this.m1 != null) {
            hge hgeVar = new hge();
            hgeVar.flags |= 1;
            hgeVar.peer = this.m1;
            hgeVar.id.add(Integer.valueOf(this.n1));
            hgeVar.to_lang = fcf.J(str3);
            this.k1 = Integer.valueOf(ConnectionsManager.getInstance(this.a).sendRequest(hgeVar, new xfa(this, (byte) 15)));
            return;
        }
        h1d h1dVar2 = new h1d();
        CharSequence charSequence2 = this.l1;
        h1dVar2.text = charSequence2 != null ? charSequence2.toString() : "";
        if (this.o1 && this.m1 != null) {
            wfe wfeVar = new wfe();
            wfeVar.peer = this.m1;
            wfeVar.id = this.n1;
            wfeVar.to_lang = fcf.J(str3);
            this.k1 = Integer.valueOf(ConnectionsManager.getInstance(this.a).sendRequestTyped(wfeVar, new mc(b2), new pa7(this, h1dVar2, (byte) 18)));
            return;
        }
        ige igeVar = new ige();
        r2c r2cVar = this.m1;
        int i3 = igeVar.flags;
        if (r2cVar != null) {
            igeVar.flags = i3 | 1;
            igeVar.peer = r2cVar;
            igeVar.id.add(Integer.valueOf(this.n1));
        } else {
            igeVar.flags = i3 | 2;
            igeVar.text.add(h1dVar2);
        }
        igeVar.to_lang = fcf.J(str3);
        this.k1 = Integer.valueOf(ConnectionsManager.getInstance(this.a).sendRequest(igeVar, new fja(this, h1dVar2, (byte) 23)));
    }

    public final void V0() {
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
        z0(charSequence2, str, "nb".equals(str2) ? "no" : str2, new kxa(this, (byte) 10));
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.r4) {
            this.w1.invalidate();
            this.y1.invalidate();
        }
    }

    @Override // ny0, android.app.Dialog, android.content.DialogInterface, sh0
    public void dismiss() {
        super.dismiss();
        jq7.e().n(this, jq7.r4);
        jq7.e().n(this, jq7.R5);
        jq7.e().n(this, jq7.Q5);
    }

    @Override // ny0
    public final void j0() {
        t9f t9fVar = this.U1;
        pm.r(t9fVar);
        t9fVar.run();
    }

    @Override // ny0
    public final void m0() {
        try {
            super.m0();
            int v0 = eve.v0(null, eve.xi, false);
            TextView textView = this.K1;
            if (textView != null && (v0 != this.B1 || this.D1 != eve.I.o())) {
                this.B1 = v0;
                this.D1 = eve.I.o();
                textView.setBackground(wue.e(v0, 24.0f));
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
        try {
            int u0 = eve.u0(eve.gg, this.K0);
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
        } catch (Exception e3) {
            xc4.g(e3, true);
        }
    }

    @Override // ny0, android.app.Dialog
    public final void show() {
        super.show();
        jq7.e().b(this, jq7.r4);
        jq7.e().b(this, jq7.R5);
        jq7.e().b(this, jq7.Q5);
    }

    @Override // ny0
    public final boolean z() {
        return false;
    }
}
