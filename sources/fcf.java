// default package

import android.content.SharedPreferences;
import android.content.res.Resources;
import android.icu.text.Collator;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.util.LongSparseArray;
import android.util.Pair;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import android.view.inputmethod.InputMethodSubtype;
import j$.util.Comparator$-CC;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.lang.Character;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.LocalTranslate.LocalTranslate;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class fcf extends ih0 {
    public static final List W = Arrays.asList("en", "ar", "zh", "fr", "de", "it", "ja", "ko", "pt", "ru", "es", "uk");
    public static final List X = Arrays.asList("af", "sq", "am", "ar", "hy", "az", "eu", "be", "bn", "bs", "bg", "ca", "ceb", "zh-cn", "zh", "zh-tw", "co", "hr", "cs", "da", "nl", "en", "eo", "et", "fi", "fr", "fy", "gl", "ka", "de", "el", "gu", "ht", "ha", "haw", "he", "hi", "hmn", "hu", "is", "ig", "id", "ga", "it", "ja", "jv", "kn", "kk", "km", "rw", "ko", "ku", "ky", "lo", "la", "lv", "lt", "lb", "mk", "mg", "ms", "ml", "mt", "mi", "mr", "mn", "my", "ne", "no", "ny", "or", "ps", "fa", "pl", "pt", "pt-br", "pa", "ro", "ru", "sm", "gd", "sr", "st", "sn", "sd", "si", "sk", "sl", "so", "es", "su", "sw", "sv", "tl", "tg", "ta", "tt", "te", "th", "tr", "tk", "uk", "ur", "ug", "uz", "vi", "cy", "xh", "yi", "yo", "zu");
    public static LinkedHashSet Y = null;
    public final HashSet H;
    public final HashSet I;
    public final HashMap J;
    public final HashMap K;
    public final HashSet L;
    public final HashMap M;
    public final HashMap N;
    public final HashSet O;
    public final ks4 P;
    public final HashMap Q;
    public final HashMap R;
    public final HashSet S;
    public final HashSet T;
    public final HashSet U;
    public final HashSet V;
    public final LongSparseArray a;
    public final HashSet b;
    public final HashMap c;
    public final HashMap d;
    public final HashMap e;
    public final HashMap f;
    public final HashSet h;
    public final rd7 n;
    public final Boolean[] r;
    public final Boolean[] s;
    public final ks4 w;
    public final Set x;
    public final ArrayList y;

    public fcf(rd7 rd7Var) {
        super(rd7Var.currentAccount);
        this.a = new LongSparseArray();
        this.b = new HashSet();
        this.c = new HashMap();
        this.d = new HashMap();
        this.e = new HashMap();
        this.f = new HashMap();
        this.h = new HashSet();
        this.r = new Boolean[2];
        this.s = new Boolean[2];
        this.w = new ks4(16, 0.75f, true, (byte) 4);
        this.x = DesugarCollections.synchronizedSet(new HashSet());
        this.y = new ArrayList();
        this.H = new HashSet();
        this.I = new HashSet();
        this.J = new HashMap();
        this.K = new HashMap();
        this.L = new HashSet();
        this.M = new HashMap();
        this.N = new HashMap();
        this.O = new HashSet();
        this.P = new ks4(16, 0.75f, true, (byte) 5);
        this.Q = new HashMap();
        this.R = new HashMap();
        this.S = new HashSet();
        this.T = new HashSet();
        this.U = new HashSet();
        this.V = new HashSet();
        this.n = rd7Var;
        pm.i3(new t9f(this, (byte) 5), 150L);
    }

    public static boolean B(n57 n57Var) {
        a9c a9cVar = n57Var.k;
        if (a9cVar == null || a9cVar.summary_from_language == null || n57Var.c4() || n57Var.G0 || n57Var.E4()) {
            return false;
        }
        int i = n57Var.D;
        return (i == 0 || i == 3 || i == 1 || i == 9 || i == 14 || i == 17) && !TextUtils.isEmpty(n57Var.k.message) && n57Var.k.message.length() > 100;
    }

    public static boolean C(n57 n57Var) {
        if (n57Var == null || n57Var.k == null || n57Var.c4() || n57Var.G0 || n57Var.E4() || (n57.r1(n57Var) instanceof kfc)) {
            return false;
        }
        int i = n57Var.D;
        if (i != 0 && i != 3 && i != 1 && i != 2 && i != 5 && i != 9 && i != 14 && i != 17 && i != 36) {
            return false;
        }
        if (TextUtils.isEmpty(n57Var.k.message) && !(n57.r1(n57Var) instanceof bfc)) {
            a9c a9cVar = n57Var.k;
            if (a9cVar.rich_message == null && (!a9cVar.voiceTranscriptionOpen || TextUtils.isEmpty(a9cVar.voiceTranscription) || !n57Var.k.voiceTranscriptionFinal)) {
                return false;
            }
        }
        return true;
    }

    public static String I(n57 n57Var) {
        return n57.E0(n57Var.k) + "_" + n57Var.j1();
    }

    public static String J(String str) {
        if (str == null) {
            return null;
        }
        if (str.contains("_")) {
            String[] split = str.split("_", 2);
            return split[0].toLowerCase() + "-" + split[1].toUpperCase();
        }
        if (!str.contains("-")) {
            return str;
        }
        String[] split2 = str.split("-", 2);
        return split2[0].toLowerCase() + "-" + split2[1].toUpperCase();
    }

    public static String V(int i, String str) {
        return i == 1 ? str.concat("_on_device") : str;
    }

    public static String l() {
        String str = md6.D0().B.f;
        return str != null ? str.split("_")[0] : str;
    }

    public static ArrayList p() {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            List list = X;
            if (i >= list.size()) {
                break;
            }
            ybf ybfVar = new ybf();
            String str = (String) list.get(i);
            ybfVar.a = str;
            if ("no".equals(str)) {
                ybfVar.a = "nb";
            }
            ybfVar.b = qaf.B0(qaf.H0(ybfVar.a, null, null));
            ybfVar.c = qaf.B0(qaf.T0(ybfVar.a, true));
            if (ybfVar.b != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(ybfVar.b);
                sb.append(" ");
                String str2 = ybfVar.c;
                if (str2 == null) {
                    str2 = "";
                }
                sb.append(str2);
                ybfVar.d = sb.toString().toLowerCase();
                arrayList.add(ybfVar);
            }
            i++;
        }
        if (Build.VERSION.SDK_INT < 24) {
            Collections.sort(arrayList, Comparator$-CC.comparing(new p10((byte) 16)));
            return arrayList;
        }
        final Collator collator = Collator.getInstance(Locale.getDefault());
        Collections.sort(arrayList, new Comparator() { // from class: kbf
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int compare;
                compare = collator.compare(((ybf) obj).b, ((ybf) obj2).b);
                return compare;
            }
        });
        return arrayList;
    }

    public static ArrayList q(String str) {
        ArrayList arrayList = new ArrayList();
        LinkedHashSet linkedHashSet = Y;
        if (linkedHashSet == null) {
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            try {
                linkedHashSet2.add(md6.D0().B.f);
            } catch (Exception e) {
                xc4.g(e, true);
            }
            try {
                linkedHashSet2.add(Resources.getSystem().getConfiguration().locale.getLanguage());
            } catch (Exception e2) {
                xc4.g(e2, true);
            }
            try {
                linkedHashSet2.addAll(re9.i0());
            } catch (Exception e3) {
                xc4.g(e3, true);
            }
            try {
                InputMethodManager inputMethodManager = (InputMethodManager) a.b.getSystemService("input_method");
                Iterator<InputMethodInfo> it = inputMethodManager.getEnabledInputMethodList().iterator();
                while (it.hasNext()) {
                    for (InputMethodSubtype inputMethodSubtype : inputMethodManager.getEnabledInputMethodSubtypeList(it.next(), true)) {
                        if ("keyboard".equals(inputMethodSubtype.getMode())) {
                            String locale = inputMethodSubtype.getLocale();
                            if (locale != null && locale.contains("_")) {
                                locale = locale.split("_")[0];
                            }
                            if (qaf.H0(locale, null, null) != null) {
                                linkedHashSet2.add(locale);
                            }
                        }
                    }
                }
            } catch (Exception e4) {
                xc4.g(e4, true);
            }
            Y = linkedHashSet2;
            linkedHashSet = linkedHashSet2;
        }
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            String str2 = (String) it2.next();
            if (!TextUtils.equals(str2, str) && (!"no".equals(str) || !"nb".equals(str2))) {
                if (!"nb".equals(str) || !"no".equals(str2)) {
                    ybf ybfVar = new ybf();
                    ybfVar.a = str2;
                    if ("no".equals(str2)) {
                        ybfVar.a = "nb";
                    }
                    ybfVar.b = qaf.B0(qaf.H0(ybfVar.a, null, null));
                    ybfVar.c = qaf.B0(qaf.T0(ybfVar.a, true));
                    if (ybfVar.b != null) {
                        ybfVar.d = (ybfVar.b + " " + ybfVar.c).toLowerCase();
                        arrayList.add(ybfVar);
                    }
                }
            }
        }
        return arrayList;
    }

    public final boolean A(String str) {
        if (getUserConfig().p() || LocalTranslate.g()) {
            return re9.i0().contains(str);
        }
        try {
            return TextUtils.equals(md6.D0().B.f, str);
        } catch (Exception unused) {
            return false;
        }
    }

    public final boolean D(long j) {
        if (this.h.contains(Long.valueOf(j))) {
            return true;
        }
        nlb P0 = getMessagesController().P0(-j);
        if (P0 != null) {
            return P0.translations_disabled;
        }
        x8d c2 = getMessagesController().c2(j);
        if (c2 != null) {
            return c2.translations_disabled;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x006f, code lost:
    
        if (F(n57.E0(r8.k)) != false) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean E(n57 n57Var) {
        a9c a9cVar;
        boolean z = true;
        if (n57Var != null && (a9cVar = n57Var.k) != null && a9cVar.summarizedOpen) {
            return this.L.contains(Integer.valueOf(Objects.hash(Long.valueOf(n57.E0(a9cVar)), Integer.valueOf(n57Var.j1()), Integer.valueOf(F(n57.E0(n57Var.k)) ? 1 : 0))));
        }
        synchronized (this) {
            if (n57Var != null) {
                a9c a9cVar2 = n57Var.k;
                if (a9cVar2 != null) {
                    if (((a9cVar2.voiceTranscriptionOpen && a9cVar2.voiceTranscriptionFinal) ? this.I : this.H).contains(Integer.valueOf(n57Var.j1()))) {
                    }
                }
            }
            z = false;
        }
        return z;
    }

    public final boolean F(long j) {
        if (z(j)) {
            return ((Boolean) this.a.get(j, Boolean.valueOf(u(j)))).booleanValue();
        }
        return false;
    }

    public final void G(n57 n57Var) {
        if (n57Var == null) {
            return;
        }
        Long valueOf = Long.valueOf(n57.E0(n57Var.k));
        HashMap hashMap = this.f;
        HashMap hashMap2 = (HashMap) hashMap.get(valueOf);
        if (hashMap2 == null) {
            Long valueOf2 = Long.valueOf(n57.E0(n57Var.k));
            HashMap hashMap3 = new HashMap();
            hashMap.put(valueOf2, hashMap3);
            hashMap2 = hashMap3;
        }
        hashMap2.put(Integer.valueOf(n57Var.j1()), n57Var);
    }

    public final void K() {
        d();
        HashMap hashMap = this.M;
        ArrayList arrayList = new ArrayList(hashMap.values());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
        hashMap.clear();
        LongSparseArray longSparseArray = this.a;
        for (int size2 = longSparseArray.size() - 1; size2 >= 0; size2--) {
            long keyAt = longSparseArray.keyAt(size2);
            if (((Boolean) longSparseArray.valueAt(size2)).booleanValue()) {
                jq7.f(this.currentAccount).k(jq7.R1, Long.valueOf(keyAt), Boolean.valueOf(F(keyAt)));
            }
        }
    }

    public final void L(n57 n57Var, String str, sbf sbfVar) {
        fcf fcfVar;
        Throwable th;
        acf acfVar;
        if (n57Var == null || n57Var.j1() < 0) {
            return;
        }
        long E0 = n57.E0(n57Var.k);
        synchronized (this) {
            try {
                try {
                    ArrayList arrayList = (ArrayList) this.Q.get(Long.valueOf(E0));
                    if (arrayList == null) {
                        try {
                            HashMap hashMap = this.Q;
                            Long valueOf = Long.valueOf(E0);
                            ArrayList arrayList2 = new ArrayList();
                            hashMap.put(valueOf, arrayList2);
                            arrayList = arrayList2;
                        } catch (Throwable th2) {
                            th = th2;
                            fcfVar = this;
                            throw th;
                        }
                    }
                    if (arrayList.isEmpty()) {
                        acfVar = new acf();
                        arrayList.add(acfVar);
                    } else {
                        acfVar = (acf) arrayList.get(arrayList.size() - 1);
                    }
                    if (acfVar.b.contains(Integer.valueOf(n57Var.j1()))) {
                        return;
                    }
                    fec r1 = n57.r1(n57Var);
                    if (r1 instanceof bfc) {
                        dcf a = dcf.a((bfc) r1);
                        dcf dcfVar = n57Var.k.translatedPoll;
                        try {
                            h1d h1dVar = a.a;
                            int length = h1dVar != null ? h1dVar.text.length() : 0;
                            for (int i = 0; i < a.b.size(); i++) {
                                length += ((boc) a.b.get(i)).text.text.length();
                            }
                            h1d h1dVar2 = a.c;
                            if (h1dVar2 != null) {
                                length += h1dVar2.text.length();
                            }
                            if (acfVar.g + length >= 25000 || acfVar.b.size() + 1 >= 20) {
                                pm.r(acfVar.a);
                                pm.h3(acfVar.a);
                                acfVar = new acf();
                                arrayList.add(acfVar);
                            }
                            ft9 ft9Var = acfVar.a;
                            if (ft9Var != null) {
                                pm.r(ft9Var);
                            }
                            this.H.add(Integer.valueOf(n57Var.j1()));
                            acfVar.b.add(Integer.valueOf(n57Var.j1()));
                            xc4.b("pending translation +" + n57Var.j1() + " poll message");
                            acfVar.c.add(new Pair(a, dcfVar));
                            acfVar.d.add(sbfVar);
                            acfVar.e = str;
                            acfVar.g = acfVar.g + length;
                            acf acfVar2 = acfVar;
                            ft9 ft9Var2 = new ft9((Object) this, E0, (Object) acfVar2, (byte) 16);
                            acfVar2.a = ft9Var2;
                            pm.i3(ft9Var2, acfVar2.f);
                            acfVar2.f /= 2;
                        } catch (Throwable th3) {
                            fcfVar = this;
                            th = th3;
                            throw th;
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th = th;
                    throw th;
                }
            } catch (Throwable th5) {
                th = th5;
                fcfVar = this;
                th = th;
                throw th;
            }
        }
    }

    public final void M(n57 n57Var, String str, xjf xjfVar) {
        byte b = 0;
        int hash = Objects.hash(Long.valueOf(n57.E0(n57Var.k)), Integer.valueOf(n57Var.j1()), Integer.valueOf(str != null ? 1 : 0));
        Integer valueOf = Integer.valueOf(hash);
        HashSet hashSet = this.L;
        if (hashSet.contains(valueOf)) {
            return;
        }
        hashSet.add(Integer.valueOf(hash));
        wfe wfeVar = new wfe();
        wfeVar.peer = rd7.w1(this.currentAccount).n1(n57.E0(n57Var.k));
        wfeVar.id = n57Var.j1();
        if (str != null) {
            wfeVar.to_lang = J(str);
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequestTyped(wfeVar, new mc(b), new co1(this, hash, xjfVar, (byte) 4));
    }

    public final void N(n57 n57Var, String str, ubf ubfVar) {
        HashMap hashMap;
        HashSet hashSet;
        ccf ccfVar;
        String str2;
        if (n57Var == null || n57Var.k == null || n57Var.j1() < 0) {
            return;
        }
        a9c a9cVar = n57Var.k;
        int i = 0;
        boolean z = a9cVar.voiceTranscription != null && a9cVar.voiceTranscriptionFinal && a9cVar.voiceTranscriptionOpen;
        long E0 = n57.E0(a9cVar);
        if (z) {
            hashMap = this.K;
            hashSet = this.I;
        } else {
            hashMap = this.J;
            hashSet = this.H;
        }
        HashMap hashMap2 = hashMap;
        HashSet hashSet2 = hashSet;
        h1d h1dVar = new h1d();
        a9c a9cVar2 = n57Var.k;
        if (z) {
            String str3 = a9cVar2.voiceTranscription;
            h1dVar.text = str3;
            if (TextUtils.isEmpty(str3)) {
                return;
            }
        } else {
            h1dVar.text = a9cVar2.message;
            h1dVar.entities = a9cVar2.entities;
        }
        synchronized (this) {
            ArrayList arrayList = (ArrayList) hashMap2.get(Long.valueOf(E0));
            if (arrayList == null) {
                Long valueOf = Long.valueOf(E0);
                ArrayList arrayList2 = new ArrayList();
                hashMap2.put(valueOf, arrayList2);
                arrayList = arrayList2;
            }
            if (arrayList.isEmpty()) {
                ccfVar = new ccf();
                arrayList.add(ccfVar);
            } else {
                ccfVar = (ccf) arrayList.get(arrayList.size() - 1);
            }
            if (ccfVar.b.contains(Integer.valueOf(n57Var.j1()))) {
                return;
            }
            a9c a9cVar3 = n57Var.k;
            if (z) {
                String str4 = a9cVar3.voiceTranscription;
                if (str4 != null) {
                    i = str4.length();
                }
            } else if (a9cVar3 == null || (str2 = a9cVar3.message) == null) {
                CharSequence charSequence = n57Var.z;
                if (charSequence != null) {
                    i = charSequence.length();
                } else {
                    CharSequence charSequence2 = n57Var.v;
                    if (charSequence2 != null) {
                        i = charSequence2.length();
                    }
                }
            } else {
                i = str2.length();
            }
            if (ccfVar.g + i >= 25000 || ccfVar.b.size() + 1 >= 20) {
                pm.r(ccfVar.a);
                pm.h3(ccfVar.a);
                ccfVar = new ccf();
                arrayList.add(ccfVar);
            }
            ccf ccfVar2 = ccfVar;
            yt0 yt0Var = ccfVar2.a;
            if (yt0Var != null) {
                pm.r(yt0Var);
            }
            hashSet2.add(Integer.valueOf(n57Var.j1()));
            ccfVar2.b.add(Integer.valueOf(n57Var.j1()));
            xc4.b("pending translation +" + n57Var.j1() + " message");
            ccfVar2.c.add(h1dVar);
            ccfVar2.d.add(ubfVar);
            ccfVar2.e = str;
            ccfVar2.g += i;
            yt0 yt0Var2 = new yt0((Object) this, (Object) hashMap2, E0, (Object) ccfVar2, z, (Object) hashSet2, (byte) 11);
            ccfVar2.a = yt0Var2;
            pm.i3(yt0Var2, ccfVar2.f);
            ccfVar2.f /= 2;
        }
    }

    public final void O(n57 n57Var, String str, boolean z) {
        String str2;
        xbf xbfVar;
        String str3;
        String str4;
        String str5;
        wbf wbfVar;
        String str6;
        int i;
        int i2;
        int i3;
        Float valueOf = Float.valueOf(1.0f);
        if (n57Var == null || n57Var.k == null || n57Var.j1() < 0) {
            return;
        }
        String I = I(n57Var);
        HashMap hashMap = this.M;
        if (hashMap.containsKey(I)) {
            return;
        }
        a9c a9cVar = n57Var.k;
        boolean z2 = a9cVar.voiceTranscription != null && a9cVar.voiceTranscriptionFinal && a9cVar.voiceTranscriptionOpen;
        long E0 = n57.E0(a9cVar);
        int j1 = n57Var.j1();
        HashSet hashSet = z2 ? this.I : this.H;
        h1d h1dVar = new h1d();
        a9c a9cVar2 = n57Var.k;
        if (z2) {
            str2 = a9cVar2.voiceTranscription;
            h1dVar.text = str2;
        } else {
            String str7 = a9cVar2.message;
            h1dVar.text = str7;
            h1dVar.entities = a9cVar2.entities;
            str2 = str7;
        }
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        String i4 = LocalTranslate.i(str);
        if (i4 == null) {
            U(E0, false);
            return;
        }
        String d = q06.d(h1dVar.text, h1dVar.entities);
        if (d.isEmpty()) {
            return;
        }
        Long valueOf2 = Long.valueOf(E0);
        ks4 ks4Var = this.P;
        xbf xbfVar2 = (xbf) ks4Var.get(valueOf2);
        if (xbfVar2 == null) {
            Long valueOf3 = Long.valueOf(E0);
            xbfVar = new xbf();
            ks4Var.put(valueOf3, xbfVar);
        } else {
            xbfVar = xbfVar2;
        }
        HashMap hashMap2 = xbfVar.c;
        HashMap hashMap3 = xbfVar.b;
        HashMap hashMap4 = xbfVar.a;
        ArrayList arrayList = new ArrayList(hashMap4.values());
        int size = arrayList.size();
        int i5 = 0;
        boolean z3 = false;
        while (i5 < size) {
            Object obj = arrayList.get(i5);
            i5++;
            wbf wbfVar2 = (wbf) obj;
            ArrayList arrayList2 = arrayList;
            if (wbfVar2.d) {
                arrayList = arrayList2;
            } else {
                if (wbfVar2.c) {
                    i2 = size;
                    i3 = i5;
                } else {
                    wbfVar2.c = true;
                    i2 = size;
                    i3 = i5;
                    LocalTranslate.b(new pa7(wbfVar2, xbfVar, (byte) 19), wbfVar2.a);
                }
                arrayList = arrayList2;
                size = i2;
                i5 = i3;
                z3 = true;
            }
        }
        if (z3) {
            if (hashMap3.containsKey(Integer.valueOf(j1))) {
                return;
            }
            hashMap3.put(Integer.valueOf(j1), new k71((Object) this, E0, (Object) n57Var, z, (byte) 10));
            return;
        }
        int i6 = j1;
        boolean z4 = z2;
        int i7 = 0;
        boolean z5 = d.codePointCount(0, d.length()) < 16;
        HashMap hashMap5 = new HashMap();
        Iterator it = hashMap4.values().iterator();
        int i8 = 0;
        String str8 = null;
        while (it.hasNext()) {
            Iterator it2 = it;
            wbf wbfVar3 = (wbf) it.next();
            int i9 = i6;
            String str9 = wbfVar3.e;
            if (str9 == null) {
                i6 = i9;
                it = it2;
            } else {
                Integer num = (Integer) hashMap5.get(str9);
                int intValue = (num == null ? 0 : num.intValue()) + 1;
                String str10 = d;
                HashMap hashMap6 = hashMap4;
                hashMap5.put(wbfVar3.e, Integer.valueOf(intValue));
                i7++;
                if (intValue > i8) {
                    str8 = wbfVar3.e;
                    i8 = intValue;
                }
                i6 = i9;
                it = it2;
                d = str10;
                hashMap4 = hashMap6;
            }
        }
        int i10 = i6;
        String str11 = d;
        HashMap hashMap7 = hashMap4;
        byte b = 5;
        String str12 = (i8 < 5 || ((float) i8) < ((float) i7) * 0.8f) ? null : str8;
        if (str12 != null) {
            Character.UnicodeScript b2 = xbf.b(str11);
            for (wbf wbfVar4 : hashMap7.values()) {
                if (str12.equals(wbfVar4.e) && wbfVar4.b == b2) {
                    str3 = str12;
                    break;
                }
            }
        }
        str3 = null;
        if ((str3 == null || !z5) && hashMap2.containsKey(Integer.valueOf(i10)) && (((str4 = (String) hashMap2.get(Integer.valueOf(i10))) == null || !(str4.equals(i4) || xc6.b(xc6.o(str4, i4)))) && !xbfVar.a(str4))) {
            return;
        }
        boolean z6 = !z4 && ((i = n57Var.D) == 0 || i == 19);
        boolean[] zArr = new boolean[1];
        Runnable[] runnableArr = new Runnable[1];
        yba ybaVar = new yba((Object) this, (Object) I, (Object) hashSet, i10, (byte) 18);
        xbf xbfVar3 = xbfVar;
        ar6 ar6Var = new ar6(this, I, n57Var, b);
        hashMap.put(I, new ug((Object) this, (Object) zArr, (Object) runnableArr, (Object) hashSet, i10, (Object) ar6Var, (byte) 14));
        String str13 = str3;
        boolean z7 = z5;
        gbf gbfVar = new gbf(this, zArr, z7, i4, xbfVar3, str13, z4, i10, ybaVar, n57Var, h1dVar, str, z, hashSet, runnableArr, z6, I, ar6Var, E0);
        if (z4) {
            str5 = null;
            wbfVar = null;
        } else {
            wbf wbfVar5 = (wbf) hashMap7.get(Integer.valueOf(i10));
            str5 = n57Var.k.originalLanguage;
            wbfVar = wbfVar5;
        }
        if (z7 && str13 != null) {
            gbfVar.a(str13, valueOf);
            return;
        }
        if (wbfVar != null && (str6 = wbfVar.e) != null) {
            n57Var.k.originalLanguage = str6;
            gbfVar.a(str6, Float.valueOf(wbfVar.f));
        } else if (TextUtils.isEmpty(str5) || "und".equals(str5)) {
            LocalTranslate.b(new ee2(z4, n57Var, gbfVar), str11);
        } else {
            gbfVar.a(str5, valueOf);
        }
    }

    public final void P() {
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        int i = 0;
        while (true) {
            LongSparseArray longSparseArray = this.a;
            if (i >= longSparseArray.size()) {
                break;
            }
            try {
                long keyAt = longSparseArray.keyAt(i);
                if (z) {
                    z = false;
                } else {
                    sb.append(";");
                }
                String str = (String) this.e.get(Long.valueOf(keyAt));
                if (str == null) {
                    str = "null";
                }
                String o = o(keyAt);
                String str2 = o != null ? o : "null";
                sb.append(keyAt);
                sb.append("=");
                sb.append(str);
                sb.append(">");
                sb.append(str2);
                if (!((Boolean) longSparseArray.valueAt(i)).booleanValue()) {
                    sb.append("!");
                }
            } catch (Exception unused) {
            }
            i++;
        }
        HashSet hashSet = new HashSet();
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            try {
                hashSet.add("" + it.next());
            } catch (Exception e) {
                xc4.g(e, true);
            }
        }
        rd7.w1(this.currentAccount).d4.edit().putString("translating_dialog_languages2", sb.toString()).putStringSet("hidden_translation_at", hashSet).apply();
    }

    public final void Q(boolean z) {
        boolean g = LocalTranslate.g();
        SharedPreferences.Editor edit = this.n.d4.edit();
        String V = V(g ? 1 : 0, "translate_chat_button");
        this.r[g ? 1 : 0] = Boolean.valueOf(z);
        edit.putBoolean(V, z).apply();
    }

    public final void R(boolean z) {
        boolean g = LocalTranslate.g();
        SharedPreferences.Editor edit = this.n.d4.edit();
        String V = V(g ? 1 : 0, "translate_button");
        this.s[g ? 1 : 0] = Boolean.valueOf(z);
        edit.putBoolean(V, z).apply();
    }

    public final void S(long j, String str) {
        fcf fcfVar;
        long j2;
        String str2;
        Boolean bool;
        if (TextUtils.equals(o(j), str)) {
            return;
        }
        if (F(j)) {
            fcfVar = this;
            j2 = j;
            str2 = str;
            pm.i3(new ge2((Object) fcfVar, j2, (Object) str2, (byte) 9), 150L);
        } else {
            fcfVar = this;
            j2 = j;
            str2 = str;
            synchronized (fcfVar) {
                fcfVar.d.put(Long.valueOf(j2), str2);
            }
        }
        fcfVar.e(j2);
        synchronized (fcfVar) {
            LongSparseArray longSparseArray = fcfVar.a;
            bool = Boolean.FALSE;
            longSparseArray.put(j2, bool);
        }
        jq7.f(fcfVar.currentAccount).k(jq7.R1, Long.valueOf(j2), bool);
        qaf.P0(str2);
    }

    public final void T(long j, boolean z, boolean z2) {
        cge cgeVar = new cge();
        cgeVar.peer = getMessagesController().n1(j);
        cgeVar.disabled = z;
        getConnectionsManager().sendRequest(cgeVar, null);
        nlb P0 = getMessagesController().P0(-j);
        if (P0 != null) {
            P0.translations_disabled = z;
            getMessagesStorage().U1(P0, true);
        }
        x8d c2 = getMessagesController().c2(j);
        if (c2 != null) {
            c2.translations_disabled = z;
            getMessagesStorage().r2(c2, true);
        }
        synchronized (this) {
            HashSet hashSet = this.h;
            if (z) {
                hashSet.add(Long.valueOf(j));
                this.a.remove(j);
            } else {
                hashSet.remove(Long.valueOf(j));
            }
        }
        P();
        if (z2) {
            return;
        }
        jq7.f(this.currentAccount).k(jq7.R1, Long.valueOf(j), Boolean.valueOf(F(j)));
    }

    public final boolean U(long j, boolean z) {
        boolean F = F(j);
        int i = jq7.R1;
        boolean z2 = true;
        LongSparseArray longSparseArray = this.a;
        if (z) {
            if (!F) {
                Boolean bool = Boolean.TRUE;
                longSparseArray.put(j, bool);
                jq7.f(this.currentAccount).k(i, Long.valueOf(j), bool);
            }
            z2 = false;
        } else {
            if (F) {
                Boolean bool2 = Boolean.FALSE;
                longSparseArray.put(j, bool2);
                jq7.f(this.currentAccount).k(i, Long.valueOf(j), bool2);
                e(j);
            }
            z2 = false;
        }
        P();
        return z2;
    }

    public final void W(n57 n57Var, bd8 bd8Var) {
        if (n57Var == null || n57Var.k == null) {
            return;
        }
        y21 y21Var = new y21(n57Var);
        String E0 = qaf.E0();
        a9c a9cVar = n57Var.k;
        if (a9cVar.translatedText != null && TextUtils.equals(a9cVar.translatedToLanguage, E0)) {
            bd8Var.run();
            return;
        }
        HashSet hashSet = this.V;
        if (hashSet.contains(y21Var)) {
            bd8Var.run();
            return;
        }
        hashSet.add(y21Var);
        ige igeVar = new ige();
        igeVar.flags |= 2;
        h1d h1dVar = new h1d();
        a9c a9cVar2 = n57Var.k;
        h1dVar.text = a9cVar2.message;
        ArrayList<wcc> arrayList = a9cVar2.entities;
        h1dVar.entities = arrayList;
        if (arrayList == null) {
            h1dVar.entities = new ArrayList<>();
        }
        igeVar.text.add(h1dVar);
        igeVar.to_lang = J(E0);
        getConnectionsManager().sendRequest(igeVar, new a87(this, n57Var, E0, y21Var, bd8Var, System.currentTimeMillis(), h1dVar));
    }

    public final void X(long j) {
        boolean z;
        if (z(j) && x(j)) {
            boolean contains = this.h.contains(Long.valueOf(j));
            nlb P0 = getMessagesController().P0(-j);
            if (P0 != null) {
                z = P0.translations_disabled;
            } else {
                x8d c2 = getMessagesController().c2(j);
                z = c2 != null ? c2.translations_disabled : false;
            }
            synchronized (this) {
                HashSet hashSet = this.h;
                if (z) {
                    hashSet.add(Long.valueOf(j));
                    this.a.remove(j);
                } else {
                    hashSet.remove(Long.valueOf(j));
                }
            }
            if (contains != z) {
                P();
                jq7.f(this.currentAccount).k(jq7.R1, Long.valueOf(j), Boolean.valueOf(F(j)));
            }
        }
    }

    public final void a(n57 n57Var, boolean z, h1d h1dVar, int i, String str, boolean z2, boolean z3) {
        long E0 = n57.E0(n57Var.k);
        a9c a9cVar = n57Var.k;
        a9cVar.translatedToLanguage = str;
        if (z) {
            a9cVar.translatedVoiceTranscription = h1dVar;
        } else {
            a9cVar.translatedText = h1dVar;
            a9cVar.translatedUntranslatedStart = i;
        }
        a9cVar.translatedPoll = null;
        if (z2) {
            G(n57Var);
        }
        if (z3) {
            getMessagesStorage().e2(E0, n57Var.k);
        }
        jq7.f(this.currentAccount).k(jq7.O1, n57Var);
        ArrayList arrayList = (ArrayList) this.n.X.f(E0);
        if (arrayList != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                n57 n57Var2 = (n57) arrayList.get(i2);
                if (n57Var2 != null && n57Var2.j1() == n57Var.j1() && n57Var2 != n57Var) {
                    if (i < 0) {
                        a9c a9cVar2 = n57Var2.k;
                        a9cVar2.translatedToLanguage = str;
                        if (z) {
                            a9cVar2.translatedVoiceTranscription = h1dVar;
                        } else {
                            a9cVar2.translatedText = h1dVar;
                            a9cVar2.translatedUntranslatedStart = -1;
                        }
                        a9cVar2.translatedPoll = null;
                        if (n57Var2.w6(false)) {
                            jq7.f(this.currentAccount).k(2, 0);
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
        }
    }

    public final boolean b(a9c a9cVar) {
        if (a9cVar != null && a9cVar.id > 0) {
            synchronized (this.w) {
                if (this.w.isEmpty()) {
                    return false;
                }
                zbf zbfVar = (zbf) this.w.get(n57.E0(a9cVar) + "_" + a9cVar.id);
                StringBuilder sb = new StringBuilder("apply ");
                sb.append(n57.E0(a9cVar));
                sb.append("_");
                sb.append(a9cVar.id);
                sb.append(" found=");
                sb.append(zbfVar != null);
                sb.append(" edit=");
                sb.append(a9cVar.edit_date);
                sb.append("/");
                sb.append(zbfVar == null ? 0 : zbfVar.a);
                sb.append(" has=");
                sb.append(a9cVar.translatedText != null);
                sb.append(" tlang=");
                sb.append(a9cVar.translatedToLanguage);
                sb.append(" chatTo=");
                sb.append(o(n57.E0(a9cVar)));
                sb.append(" translating=");
                sb.append(F(n57.E0(a9cVar)));
                Log.d("NEWSTR", sb.toString());
                if (zbfVar != null && zbfVar.a == a9cVar.edit_date && ((a9cVar.translatedText == null || !zbfVar.c.equals(a9cVar.translatedToLanguage)) && zbfVar.c.equals(o(n57.E0(a9cVar))))) {
                    a9cVar.translatedText = zbfVar.d;
                    a9cVar.translatedToLanguage = zbfVar.c;
                    a9cVar.translatedPoll = null;
                    if (a9cVar.originalLanguage == null) {
                        a9cVar.originalLanguage = zbfVar.b;
                    }
                    getMessagesStorage().e2(n57.E0(a9cVar), a9cVar);
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        if (android.text.TextUtils.equals(r0.translatedToLanguage, qaf.E0()) != false) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(n57 n57Var, String str) {
        String str2;
        a9c a9cVar = n57Var.k;
        if (a9cVar != null && (str2 = a9cVar.originalLanguage) != null) {
            str = str2;
        }
        if (a9cVar == null || TextUtils.isEmpty(a9cVar.message)) {
            return false;
        }
        if (str == null) {
            a9c a9cVar2 = n57Var.k;
            if (a9cVar2.translatedText != null) {
            }
        }
        if (str == null || A(n57Var.k.originalLanguage)) {
            return false;
        }
        return !n57Var.M2;
    }

    public final void d() {
        ArrayList arrayList = new ArrayList(this.M.values());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
        this.M.clear();
        synchronized (this) {
            for (ArrayList arrayList2 : this.J.values()) {
                if (arrayList2 != null) {
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = arrayList2.get(i2);
                        i2++;
                        ccf ccfVar = (ccf) obj2;
                        pm.r(ccfVar.a);
                        if (ccfVar.h != -1) {
                            getConnectionsManager().cancelRequest(ccfVar.h, true);
                            ArrayList arrayList3 = ccfVar.b;
                            int size3 = arrayList3.size();
                            int i3 = 0;
                            while (i3 < size3) {
                                Object obj3 = arrayList3.get(i3);
                                i3++;
                                this.H.remove((Integer) obj3);
                            }
                        }
                    }
                }
            }
            for (ArrayList arrayList4 : this.K.values()) {
                if (arrayList4 != null) {
                    int size4 = arrayList4.size();
                    int i4 = 0;
                    while (i4 < size4) {
                        Object obj4 = arrayList4.get(i4);
                        i4++;
                        ccf ccfVar2 = (ccf) obj4;
                        pm.r(ccfVar2.a);
                        if (ccfVar2.h != -1) {
                            getConnectionsManager().cancelRequest(ccfVar2.h, true);
                            ArrayList arrayList5 = ccfVar2.b;
                            int size5 = arrayList5.size();
                            int i5 = 0;
                            while (i5 < size5) {
                                Object obj5 = arrayList5.get(i5);
                                i5++;
                                this.I.remove((Integer) obj5);
                            }
                        }
                    }
                }
            }
            for (ArrayList arrayList6 : this.Q.values()) {
                if (arrayList6 != null) {
                    int size6 = arrayList6.size();
                    int i6 = 0;
                    while (i6 < size6) {
                        Object obj6 = arrayList6.get(i6);
                        i6++;
                        acf acfVar = (acf) obj6;
                        pm.r(acfVar.a);
                        if (acfVar.h != -1) {
                            getConnectionsManager().cancelRequest(acfVar.h, true);
                            ArrayList arrayList7 = acfVar.b;
                            int size7 = arrayList7.size();
                            int i7 = 0;
                            while (i7 < size7) {
                                Object obj7 = arrayList7.get(i7);
                                i7++;
                                this.H.remove((Integer) obj7);
                            }
                        }
                    }
                }
            }
            for (ArrayList arrayList8 : this.R.values()) {
                if (arrayList8 != null) {
                    int size8 = arrayList8.size();
                    int i8 = 0;
                    while (i8 < size8) {
                        Object obj8 = arrayList8.get(i8);
                        i8++;
                        bcf bcfVar = (bcf) obj8;
                        pm.r(bcfVar.a);
                        if (bcfVar.f != -1) {
                            getConnectionsManager().cancelRequest(bcfVar.f, true);
                            ArrayList arrayList9 = bcfVar.b;
                            int size9 = arrayList9.size();
                            int i9 = 0;
                            while (i9 < size9) {
                                Object obj9 = arrayList9.get(i9);
                                i9++;
                                this.H.remove((Integer) obj9);
                            }
                        }
                    }
                }
            }
        }
    }

    public final void e(long j) {
        Runnable runnable;
        String str = j + "_";
        HashMap hashMap = this.M;
        ArrayList arrayList = new ArrayList(hashMap.keySet());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            String str2 = (String) obj;
            if (str2.startsWith(str) && (runnable = (Runnable) hashMap.remove(str2)) != null) {
                runnable.run();
            }
        }
        synchronized (this) {
            ArrayList arrayList2 = (ArrayList) this.J.get(Long.valueOf(j));
            if (arrayList2 != null) {
                int size2 = arrayList2.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    ccf ccfVar = (ccf) obj2;
                    pm.r(ccfVar.a);
                    if (ccfVar.h != -1) {
                        getConnectionsManager().cancelRequest(ccfVar.h, true);
                        ArrayList arrayList3 = ccfVar.b;
                        int size3 = arrayList3.size();
                        int i3 = 0;
                        while (i3 < size3) {
                            Object obj3 = arrayList3.get(i3);
                            i3++;
                            this.H.remove((Integer) obj3);
                        }
                    }
                }
                this.J.remove(Long.valueOf(j));
            }
            ArrayList arrayList4 = (ArrayList) this.K.get(Long.valueOf(j));
            if (arrayList4 != null) {
                int size4 = arrayList4.size();
                int i4 = 0;
                while (i4 < size4) {
                    Object obj4 = arrayList4.get(i4);
                    i4++;
                    ccf ccfVar2 = (ccf) obj4;
                    pm.r(ccfVar2.a);
                    if (ccfVar2.h != -1) {
                        getConnectionsManager().cancelRequest(ccfVar2.h, true);
                        ArrayList arrayList5 = ccfVar2.b;
                        int size5 = arrayList5.size();
                        int i5 = 0;
                        while (i5 < size5) {
                            Object obj5 = arrayList5.get(i5);
                            i5++;
                            this.I.remove((Integer) obj5);
                        }
                    }
                }
                this.K.remove(Long.valueOf(j));
            }
            ArrayList arrayList6 = (ArrayList) this.Q.get(Long.valueOf(j));
            if (arrayList6 != null) {
                int size6 = arrayList6.size();
                int i6 = 0;
                while (i6 < size6) {
                    Object obj6 = arrayList6.get(i6);
                    i6++;
                    acf acfVar = (acf) obj6;
                    pm.r(acfVar.a);
                    if (acfVar.h != -1) {
                        getConnectionsManager().cancelRequest(acfVar.h, true);
                        ArrayList arrayList7 = acfVar.b;
                        int size7 = arrayList7.size();
                        int i7 = 0;
                        while (i7 < size7) {
                            Object obj7 = arrayList7.get(i7);
                            i7++;
                            this.H.remove((Integer) obj7);
                        }
                    }
                }
                this.Q.remove(Long.valueOf(j));
            }
            ArrayList arrayList8 = (ArrayList) this.R.get(Long.valueOf(j));
            if (arrayList8 != null) {
                int size8 = arrayList8.size();
                int i8 = 0;
                while (i8 < size8) {
                    Object obj8 = arrayList8.get(i8);
                    i8++;
                    bcf bcfVar = (bcf) obj8;
                    pm.r(bcfVar.a);
                    if (bcfVar.f != -1) {
                        getConnectionsManager().cancelRequest(bcfVar.f, true);
                        ArrayList arrayList9 = bcfVar.b;
                        int size9 = arrayList9.size();
                        int i9 = 0;
                        while (i9 < size9) {
                            Object obj9 = arrayList9.get(i9);
                            i9++;
                            this.H.remove((Integer) obj9);
                        }
                    }
                }
                this.R.remove(Long.valueOf(j));
            }
        }
    }

    public final void f(long j) {
        if (z(j)) {
            g(j);
        }
    }

    public final void g(long j) {
        if (((Boolean) this.a.get(j, Boolean.valueOf(u(j)))).booleanValue()) {
            getMessagesStorage().a.b(new obf(this, j, (byte) 1));
        }
    }

    public final void h(n57 n57Var) {
        a9c a9cVar;
        String str;
        String str2;
        if (n57Var == null || (a9cVar = n57Var.k) == null) {
            return;
        }
        long E0 = n57.E0(a9cVar);
        Long valueOf = Long.valueOf(E0);
        HashMap hashMap = this.c;
        ecf ecfVar = (ecf) hashMap.get(valueOf);
        if (ecfVar == null) {
            Long valueOf2 = Long.valueOf(E0);
            ecf ecfVar2 = new ecf();
            ecfVar2.a = new HashSet();
            ecfVar2.b = new HashSet();
            ecfVar2.c = new HashSet();
            hashMap.put(valueOf2, ecfVar2);
            ecfVar = ecfVar2;
        }
        HashSet hashSet = ecfVar.c;
        HashSet hashSet2 = ecfVar.a;
        HashSet hashSet3 = ecfVar.b;
        byte b = 0;
        boolean z = C(n57Var) && ((str2 = n57Var.k.originalLanguage) == null || "und".equals(str2));
        boolean z2 = (!C(n57Var) || (str = n57Var.k.originalLanguage) == null || "und".equals(str) || A(n57Var.k.originalLanguage)) ? false : true;
        if (z) {
            hashSet3.add(Integer.valueOf(n57Var.j1()));
        } else {
            (z2 ? hashSet2 : hashSet).add(Integer.valueOf(n57Var.j1()));
        }
        if (!z) {
            this.e.put(Long.valueOf(E0), n57Var.k.originalLanguage);
        }
        int size = hashSet2.size();
        int size2 = hashSet3.size();
        int size3 = size + size2 + hashSet.size();
        boolean u = u(E0);
        if (size3 >= (u ? 2 : 6)) {
            if (u) {
                if (size < 2.0f) {
                    return;
                }
            } else if (size / (size + r4) < 0.6f) {
                return;
            }
            if (size2 / size3 < (u ? 0.8f : 0.65f)) {
                this.b.add(Long.valueOf(E0));
                hashMap.remove(Long.valueOf(E0));
                pm.i3(new obf(this, E0, b), 450L);
            }
        }
    }

    public final void i() {
        synchronized (this) {
            this.c.clear();
            ArrayList arrayList = new ArrayList();
            Iterator it = this.b.iterator();
            while (it.hasNext()) {
                Long l = (Long) it.next();
                long longValue = l.longValue();
                String str = (String) this.e.get(l);
                if (str != null && A(str)) {
                    e(longValue);
                    this.a.remove(longValue);
                    arrayList.add(l);
                }
            }
            this.b.clear();
            P();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                Long l2 = (Long) obj;
                l2.getClass();
                jq7.f(this.currentAccount).k(jq7.R1, l2, Boolean.FALSE);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f7  */
    /* JADX WARN: Type inference failed for: r0v28, types: [ubf] */
    /* JADX WARN: Type inference failed for: r0v29, types: [sbf] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(n57 n57Var, boolean z, final boolean z2) {
        a9c a9cVar;
        final n57 n57Var2;
        dcf dcfVar;
        bcf bcfVar;
        dcf dcfVar2;
        String str;
        n57 n57Var3;
        if (n57Var == null || (a9cVar = n57Var.k) == null) {
            return;
        }
        final long E0 = n57.E0(a9cVar);
        if (z) {
            a9c a9cVar2 = n57Var.k;
            if (a9cVar2.summarizedOpen && a9cVar2.summaryText == null && (!F(E0) || !r(E0))) {
                rbf rbfVar = new rbf((Object) this, (Object) n57Var, E0, (byte) 0);
                E0 = E0;
                M(n57Var, null, rbfVar);
            }
        }
        if (z(E0)) {
            if (!z2 && (n57Var3 = n57Var.C) != null) {
                j(n57Var3, z, true);
            }
            if (C(n57Var)) {
                if (LocalTranslate.g() && !TextUtils.isEmpty(n57Var.k.message)) {
                    long E02 = n57.E0(n57Var.k);
                    ks4 ks4Var = this.P;
                    xbf xbfVar = (xbf) ks4Var.get(Long.valueOf(E02));
                    if (xbfVar == null) {
                        Long valueOf = Long.valueOf(E02);
                        xbfVar = new xbf();
                        ks4Var.put(valueOf, xbfVar);
                    }
                    HashMap hashMap = xbfVar.a;
                    if (!hashMap.containsKey(Integer.valueOf(n57Var.j1()))) {
                        a9c a9cVar3 = n57Var.k;
                        String d = q06.d(a9cVar3.message, a9cVar3.entities);
                        if (d.codePointCount(0, d.length()) >= 16) {
                            if (d.length() > 300) {
                                d = d.substring(0, d.offsetByCodePoints(0, d.codePointCount(0, jq7.W4)));
                            }
                            hashMap.put(Integer.valueOf(n57Var.j1()), new wbf(d));
                        }
                    }
                }
                if (!F(E0)) {
                    Pattern pattern = q06.a;
                    a9c a9cVar4 = n57Var.k;
                    if (a9cVar4 != null) {
                        if (!TextUtils.isEmpty(a9cVar4.message)) {
                            str = n57Var.k.message;
                        } else if (n57Var.D == 36 && !TextUtils.isEmpty(n57Var.v)) {
                            str = n57Var.v.toString();
                        }
                        a9c a9cVar5 = n57Var.k;
                        String d2 = q06.d(str, a9cVar5 != null ? a9cVar5.entities : null);
                        if (C(n57Var) || n57Var.k == null || TextUtils.isEmpty(d2)) {
                            return;
                        }
                        a9c a9cVar6 = n57Var.k;
                        if (a9cVar6.originalLanguage != null) {
                            h(n57Var);
                            return;
                        }
                        long E03 = n57.E0(a9cVar6);
                        int hash = Objects.hash(Long.valueOf(n57.E0(n57Var.k)), Integer.valueOf(n57Var.j1()));
                        if (x(E03) || this.y.contains(Integer.valueOf(hash))) {
                            return;
                        }
                        this.y.add(Integer.valueOf(hash));
                        Utilities.d.b(new jbf(this, d2, n57Var, E03, hash, (byte) 0));
                        return;
                    }
                    str = null;
                    a9c a9cVar52 = n57Var.k;
                    String d22 = q06.d(str, a9cVar52 != null ? a9cVar52.entities : null);
                    if (C(n57Var)) {
                        return;
                    } else {
                        return;
                    }
                }
                if (D(E0)) {
                    return;
                }
                if (r(E0) || !(n57Var.D == 36 || n57Var.k.summarizedOpen || (n57.r1(n57Var) instanceof bfc))) {
                    String o = o(E0);
                    if (!z2 && n57Var.D != 36) {
                        a9c a9cVar7 = n57Var.k;
                        if ((((a9cVar7.voiceTranscriptionOpen && a9cVar7.voiceTranscriptionFinal) ? a9cVar7.translatedVoiceTranscription : a9cVar7.translatedText) == null && a9cVar7.translatedPoll == null) || ((a9cVar7.translatedUntranslatedStart >= 0 && !this.M.containsKey(I(n57Var))) || (((dcfVar2 = n57Var.k.translatedPoll) != null && !dcf.b(n57Var, dcfVar2)) || !o.equals(n57Var.k.translatedToLanguage)))) {
                            int j1 = n57Var.j1();
                            HashMap hashMap2 = (HashMap) this.f.get(Long.valueOf(E0));
                            n57 n57Var4 = hashMap2 != null ? (n57) hashMap2.get(Integer.valueOf(j1)) : null;
                            if (n57Var4 != null) {
                                a9c a9cVar8 = n57Var.k;
                                a9c a9cVar9 = n57Var4.k;
                                a9cVar8.translatedToLanguage = a9cVar9.translatedToLanguage;
                                a9cVar8.translatedText = a9cVar9.translatedText;
                                a9cVar8.translatedPoll = a9cVar9.translatedPoll;
                                n57Var2 = n57Var4;
                                if (z || !F(E0)) {
                                }
                                int i = n57Var2.D;
                                a9c a9cVar10 = n57Var2.k;
                                if (i != 36) {
                                    if (a9cVar10.summarizedOpen) {
                                        if (a9cVar10.translatedSummaryText == null || !o.equals(a9cVar10.translatedSummaryLanguage)) {
                                            M(n57Var2, o, new tbf((Object) this, (Object) n57Var2, (Object) o, E0, (byte) 0));
                                            return;
                                        }
                                        return;
                                    }
                                    if (!(((a9cVar10.voiceTranscriptionOpen && a9cVar10.voiceTranscriptionFinal) ? a9cVar10.translatedVoiceTranscription : a9cVar10.translatedText) == null && a9cVar10.translatedPoll == null) && ((a9cVar10.translatedUntranslatedStart < 0 || this.M.containsKey(I(n57Var2))) && (((dcfVar = n57Var2.k.translatedPoll) == null || dcf.b(n57Var2, dcfVar)) && o.equals(n57Var2.k.translatedToLanguage)))) {
                                        if (z2) {
                                            G(n57Var2);
                                            return;
                                        }
                                        return;
                                    }
                                    jq7.f(this.currentAccount).k(jq7.P1, n57Var2);
                                    if (n57.r1(n57Var2) instanceof bfc) {
                                        final byte b = 1;
                                        L(n57Var2, o, new sjf(this) { // from class: sbf
                                            public final /* synthetic */ fcf b;

                                            {
                                                this.b = this;
                                            }

                                            @Override // sjf
                                            public final void a(Object obj, Object obj2, Object obj3) {
                                                byte b2 = b;
                                                long j = E0;
                                                boolean z3 = z2;
                                                n57 n57Var5 = n57Var2;
                                                fcf fcfVar = this.b;
                                                switch (b2) {
                                                    case 0:
                                                        Integer num = (Integer) obj;
                                                        prc prcVar = (prc) obj2;
                                                        String str2 = (String) obj3;
                                                        if (n57Var5.j1() != num.intValue()) {
                                                            xc4.d("wtf, asked to translate " + n57Var5.j1() + " rich message but got " + num + "!");
                                                        }
                                                        a9c a9cVar11 = n57Var5.k;
                                                        a9cVar11.translatedToLanguage = str2;
                                                        a9cVar11.translatedText = null;
                                                        a9cVar11.translatedVoiceTranscription = null;
                                                        a9cVar11.translatedPoll = null;
                                                        a9cVar11.translatedRichMessage = prcVar;
                                                        if (z3) {
                                                            fcfVar.G(n57Var5);
                                                        }
                                                        fcfVar.getMessagesStorage().e2(j, n57Var5.k);
                                                        jq7.f(fcfVar.currentAccount).k(jq7.O1, n57Var5);
                                                        ArrayList arrayList = (ArrayList) fcfVar.n.X.f(j);
                                                        if (arrayList != null) {
                                                            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                                                n57 n57Var6 = (n57) arrayList.get(i2);
                                                                if (n57Var6 != null && n57Var6.j1() == n57Var5.j1()) {
                                                                    a9c a9cVar12 = n57Var6.k;
                                                                    a9cVar12.translatedToLanguage = str2;
                                                                    a9cVar12.translatedRichMessage = prcVar;
                                                                    if (n57Var6.w6(false)) {
                                                                        jq7.f(fcfVar.currentAccount).k(2, 0);
                                                                        break;
                                                                    }
                                                                }
                                                            }
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        Integer num2 = (Integer) obj;
                                                        dcf dcfVar3 = (dcf) obj2;
                                                        String str3 = (String) obj3;
                                                        if (n57Var5.j1() != num2.intValue()) {
                                                            xc4.d("wtf, asked to translate " + n57Var5.j1() + " poll but got " + num2 + "!");
                                                        }
                                                        a9c a9cVar13 = n57Var5.k;
                                                        a9cVar13.translatedToLanguage = str3;
                                                        a9cVar13.translatedText = null;
                                                        a9cVar13.translatedVoiceTranscription = null;
                                                        a9cVar13.translatedPoll = dcfVar3;
                                                        if (z3) {
                                                            fcfVar.G(n57Var5);
                                                        }
                                                        fcfVar.getMessagesStorage().e2(j, n57Var5.k);
                                                        jq7.f(fcfVar.currentAccount).k(jq7.O1, n57Var5);
                                                        ArrayList arrayList2 = (ArrayList) fcfVar.n.X.f(j);
                                                        if (arrayList2 != null) {
                                                            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                                                n57 n57Var7 = (n57) arrayList2.get(i3);
                                                                if (n57Var7 != null && n57Var7.j1() == n57Var5.j1()) {
                                                                    a9c a9cVar14 = n57Var7.k;
                                                                    a9cVar14.translatedToLanguage = str3;
                                                                    a9cVar14.translatedText = null;
                                                                    a9cVar14.translatedVoiceTranscription = null;
                                                                    a9cVar14.translatedPoll = dcfVar3;
                                                                    if (n57Var7.w6(false)) {
                                                                        jq7.f(fcfVar.currentAccount).k(2, 0);
                                                                        break;
                                                                    }
                                                                }
                                                            }
                                                            break;
                                                        }
                                                        break;
                                                }
                                            }
                                        });
                                        return;
                                    }
                                    a9c a9cVar11 = n57Var2.k;
                                    if (!(a9cVar11.voiceTranscriptionOpen && a9cVar11.voiceTranscriptionFinal) && b(a9cVar11)) {
                                        if (z2) {
                                            G(n57Var2);
                                        }
                                        jq7.f(this.currentAccount).k(jq7.O1, n57Var2);
                                        return;
                                    } else if (LocalTranslate.g()) {
                                        O(n57Var2, o, z2);
                                        return;
                                    } else {
                                        N(n57Var2, o, new ujf() { // from class: ubf
                                            @Override // ujf
                                            public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
                                                Boolean bool = (Boolean) obj;
                                                Integer num = (Integer) obj2;
                                                h1d h1dVar = (h1d) obj3;
                                                String str2 = (String) obj4;
                                                n57 n57Var5 = n57Var2;
                                                if (n57Var5.j1() != num.intValue()) {
                                                    xc4.d("wtf, asked to translate " + n57Var5.j1() + " but got " + num + "!");
                                                }
                                                n57Var5.k.translatedToLanguage = str2;
                                                boolean booleanValue = bool.booleanValue();
                                                a9c a9cVar12 = n57Var5.k;
                                                if (booleanValue) {
                                                    a9cVar12.translatedVoiceTranscription = h1dVar;
                                                } else {
                                                    a9cVar12.translatedText = h1dVar;
                                                }
                                                a9cVar12.translatedPoll = null;
                                                fcf fcfVar = fcf.this;
                                                if (z2) {
                                                    fcfVar.G(n57Var5);
                                                }
                                                hg7 messagesStorage = fcfVar.getMessagesStorage();
                                                a9c a9cVar13 = n57Var5.k;
                                                long j = E0;
                                                messagesStorage.e2(j, a9cVar13);
                                                jq7.f(fcfVar.currentAccount).k(jq7.O1, n57Var5);
                                                ArrayList arrayList = (ArrayList) fcfVar.n.X.f(j);
                                                if (arrayList != null) {
                                                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                                        n57 n57Var6 = (n57) arrayList.get(i2);
                                                        if (n57Var6 != null && n57Var6.j1() == n57Var5.j1()) {
                                                            n57Var6.k.translatedToLanguage = str2;
                                                            boolean booleanValue2 = bool.booleanValue();
                                                            a9c a9cVar14 = n57Var6.k;
                                                            if (booleanValue2) {
                                                                a9cVar14.translatedVoiceTranscription = h1dVar;
                                                            } else {
                                                                a9cVar14.translatedText = h1dVar;
                                                            }
                                                            a9cVar14.translatedPoll = null;
                                                            if (n57Var6.w6(false)) {
                                                                jq7.f(fcfVar.currentAccount).k(2, 0);
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                    }
                                                }
                                            }
                                        });
                                        return;
                                    }
                                }
                                if (a9cVar10.translatedRichMessage == null || !o.equals(a9cVar10.translatedToLanguage)) {
                                    jq7.f(this.currentAccount).k(jq7.P1, n57Var2);
                                    final byte b2 = 0;
                                    sjf sjfVar = new sjf(this) { // from class: sbf
                                        public final /* synthetic */ fcf b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // sjf
                                        public final void a(Object obj, Object obj2, Object obj3) {
                                            byte b22 = b2;
                                            long j = E0;
                                            boolean z3 = z2;
                                            n57 n57Var5 = n57Var2;
                                            fcf fcfVar = this.b;
                                            switch (b22) {
                                                case 0:
                                                    Integer num = (Integer) obj;
                                                    prc prcVar = (prc) obj2;
                                                    String str2 = (String) obj3;
                                                    if (n57Var5.j1() != num.intValue()) {
                                                        xc4.d("wtf, asked to translate " + n57Var5.j1() + " rich message but got " + num + "!");
                                                    }
                                                    a9c a9cVar112 = n57Var5.k;
                                                    a9cVar112.translatedToLanguage = str2;
                                                    a9cVar112.translatedText = null;
                                                    a9cVar112.translatedVoiceTranscription = null;
                                                    a9cVar112.translatedPoll = null;
                                                    a9cVar112.translatedRichMessage = prcVar;
                                                    if (z3) {
                                                        fcfVar.G(n57Var5);
                                                    }
                                                    fcfVar.getMessagesStorage().e2(j, n57Var5.k);
                                                    jq7.f(fcfVar.currentAccount).k(jq7.O1, n57Var5);
                                                    ArrayList arrayList = (ArrayList) fcfVar.n.X.f(j);
                                                    if (arrayList != null) {
                                                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                                            n57 n57Var6 = (n57) arrayList.get(i2);
                                                            if (n57Var6 != null && n57Var6.j1() == n57Var5.j1()) {
                                                                a9c a9cVar12 = n57Var6.k;
                                                                a9cVar12.translatedToLanguage = str2;
                                                                a9cVar12.translatedRichMessage = prcVar;
                                                                if (n57Var6.w6(false)) {
                                                                    jq7.f(fcfVar.currentAccount).k(2, 0);
                                                                    break;
                                                                }
                                                            }
                                                        }
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    Integer num2 = (Integer) obj;
                                                    dcf dcfVar3 = (dcf) obj2;
                                                    String str3 = (String) obj3;
                                                    if (n57Var5.j1() != num2.intValue()) {
                                                        xc4.d("wtf, asked to translate " + n57Var5.j1() + " poll but got " + num2 + "!");
                                                    }
                                                    a9c a9cVar13 = n57Var5.k;
                                                    a9cVar13.translatedToLanguage = str3;
                                                    a9cVar13.translatedText = null;
                                                    a9cVar13.translatedVoiceTranscription = null;
                                                    a9cVar13.translatedPoll = dcfVar3;
                                                    if (z3) {
                                                        fcfVar.G(n57Var5);
                                                    }
                                                    fcfVar.getMessagesStorage().e2(j, n57Var5.k);
                                                    jq7.f(fcfVar.currentAccount).k(jq7.O1, n57Var5);
                                                    ArrayList arrayList2 = (ArrayList) fcfVar.n.X.f(j);
                                                    if (arrayList2 != null) {
                                                        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                                            n57 n57Var7 = (n57) arrayList2.get(i3);
                                                            if (n57Var7 != null && n57Var7.j1() == n57Var5.j1()) {
                                                                a9c a9cVar14 = n57Var7.k;
                                                                a9cVar14.translatedToLanguage = str3;
                                                                a9cVar14.translatedText = null;
                                                                a9cVar14.translatedVoiceTranscription = null;
                                                                a9cVar14.translatedPoll = dcfVar3;
                                                                if (n57Var7.w6(false)) {
                                                                    jq7.f(fcfVar.currentAccount).k(2, 0);
                                                                    break;
                                                                }
                                                            }
                                                        }
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    };
                                    if (n57Var2.k == null || n57Var2.j1() < 0) {
                                        return;
                                    }
                                    a9c a9cVar12 = n57Var2.k;
                                    if (a9cVar12.rich_message != null) {
                                        long E04 = n57.E0(a9cVar12);
                                        synchronized (this) {
                                            ArrayList arrayList = (ArrayList) this.R.get(Long.valueOf(E04));
                                            if (arrayList == null) {
                                                HashMap hashMap3 = this.R;
                                                Long valueOf2 = Long.valueOf(E04);
                                                ArrayList arrayList2 = new ArrayList();
                                                hashMap3.put(valueOf2, arrayList2);
                                                arrayList = arrayList2;
                                            }
                                            if (arrayList.isEmpty()) {
                                                bcfVar = new bcf();
                                                arrayList.add(bcfVar);
                                            } else {
                                                bcfVar = (bcf) arrayList.get(arrayList.size() - 1);
                                            }
                                            if (bcfVar.b.contains(Integer.valueOf(n57Var2.j1()))) {
                                                return;
                                            }
                                            if (bcfVar.b.size() + 1 >= 20) {
                                                pm.r(bcfVar.a);
                                                pm.h3(bcfVar.a);
                                                bcfVar = new bcf();
                                                arrayList.add(bcfVar);
                                            }
                                            ft9 ft9Var = bcfVar.a;
                                            if (ft9Var != null) {
                                                pm.r(ft9Var);
                                            }
                                            this.H.add(Integer.valueOf(n57Var2.j1()));
                                            bcfVar.b.add(Integer.valueOf(n57Var2.j1()));
                                            xc4.b("pending translation +" + n57Var2.j1() + " rich message");
                                            bcfVar.c.add(sjfVar);
                                            bcfVar.d = o;
                                            bcf bcfVar2 = bcfVar;
                                            ft9 ft9Var2 = new ft9((Object) this, E04, (Object) bcfVar2, (byte) 15);
                                            bcfVar2.a = ft9Var2;
                                            pm.i3(ft9Var2, bcfVar2.e);
                                            bcfVar2.e /= 2;
                                            return;
                                        }
                                    }
                                    return;
                                }
                                return;
                            }
                        }
                    }
                    n57Var2 = n57Var;
                    if (z) {
                    }
                }
            }
        }
    }

    public final void k() {
        d();
        rd7.w1(this.currentAccount).d4.edit().remove("translating_dialog_languages2").remove("hidden_translation_at").apply();
        this.a.clear();
        this.b.clear();
        this.c.clear();
        this.d.clear();
        this.e.clear();
        this.P.clear();
        this.f.clear();
        this.h.clear();
        this.x.clear();
        this.H.clear();
        this.I.clear();
    }

    public final void m(n57 n57Var, lo2 lo2Var) {
        a9c a9cVar = n57Var.k;
        if (a9cVar != null) {
            Pattern pattern = q06.a;
            if (TextUtils.isEmpty(a9cVar.message)) {
                return;
            }
            if (!TextUtils.isEmpty(n57Var.k.originalLanguage)) {
                lo2Var.a(n57Var.k.originalLanguage);
                return;
            }
            y21 y21Var = new y21(n57Var);
            HashSet hashSet = this.U;
            if (hashSet.contains(y21Var)) {
                return;
            }
            hashSet.add(y21Var);
            q06.b(n57Var.k.message, new hbf(this, n57Var, y21Var, lo2Var), new hbf(this, n57Var, y21Var, lo2Var), false);
        }
    }

    public final void n(i0d i0dVar) {
        String str;
        if (i0dVar == null || i0dVar.detectedLng != null || (str = i0dVar.caption) == null || str.length() == 0) {
            return;
        }
        Pattern pattern = q06.a;
        kci kciVar = new kci((byte) 29);
        HashSet hashSet = this.S;
        if (hashSet.contains(kciVar)) {
            return;
        }
        hashSet.add(kciVar);
        q06.b(i0dVar.caption, new qbf(this, i0dVar, kciVar), new qbf(this, i0dVar, kciVar), false);
    }

    public final String o(long j) {
        String str = (String) this.d.get(Long.valueOf(j));
        if (str == null && ((str = qaf.E0()) == null || str.equals((String) this.e.get(Long.valueOf(j))))) {
            str = l();
        }
        return "nb".equals(str) ? "no" : str;
    }

    public final boolean r(long j) {
        jlb O0;
        if (getUserConfig().p() || ((O0 = getMessagesController().O0(Long.valueOf(-j))) != null && O0.autotranslation)) {
            return true;
        }
        if (!this.x.contains(Long.valueOf(j))) {
            return false;
        }
        rd7 messagesController = getMessagesController();
        return messagesController.getUserConfig().p() || messagesController.r4.w0.f;
    }

    public final boolean s(long j) {
        return LocalTranslate.g() || r(j);
    }

    public final void t(n57 n57Var) {
        a9c a9cVar = n57Var.k;
        if (a9cVar != null) {
            long E0 = n57.E0(a9cVar);
            if (z(E0)) {
                a9c a9cVar2 = n57Var.k;
                a9cVar2.translatedToLanguage = null;
                a9cVar2.translatedText = null;
                a9cVar2.translatedVoiceTranscription = null;
                a9cVar2.translatedPoll = null;
                a9cVar2.summaryText = null;
                a9cVar2.translatedSummaryText = null;
                a9cVar2.translatedSummaryLanguage = null;
                getMessagesStorage().e2(E0, n57Var.k);
                pm.h3(new ge2((Object) this, (Object) n57Var, E0, (byte) 8));
            }
        }
    }

    public final boolean u(long j) {
        jlb O0;
        return x(j) && (O0 = getMessagesController().O0(Long.valueOf(-j))) != null && O0.autotranslation;
    }

    public final boolean v() {
        if ("disabled".equals((String) getMessagesController().r4.c3.g)) {
            return false;
        }
        boolean g = LocalTranslate.g();
        Boolean[] boolArr = this.r;
        Boolean bool = boolArr[g ? 1 : 0];
        if (bool == null) {
            bool = Boolean.valueOf(this.n.d4.getBoolean(V(g ? 1 : 0, "translate_chat_button"), true));
            boolArr[g ? 1 : 0] = bool;
        }
        return bool.booleanValue();
    }

    public final boolean w() {
        Boolean[] boolArr = this.s;
        if ("disabled".equals((String) getMessagesController().r4.b3.g)) {
            return false;
        }
        boolean g = LocalTranslate.g();
        Boolean bool = boolArr[g ? 1 : 0];
        if (bool == null) {
            bool = Boolean.valueOf(this.n.d4.getBoolean(V(g ? 1 : 0, "translate_button"), g || rd7.g1().getBoolean("translate_button", false)));
            boolArr[g ? 1 : 0] = bool;
        }
        return bool.booleanValue();
    }

    public final boolean x(long j) {
        return this.b.contains(Long.valueOf(j)) && z(j) && !pth.B(j) && getUserConfig().e() != j;
    }

    public final boolean y() {
        if (v()) {
            return yhf.h(this.currentAccount).p() || LocalTranslate.g();
        }
        return false;
    }

    public final boolean z(long j) {
        if (v()) {
            return s(j);
        }
        return false;
    }
}
