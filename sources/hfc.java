// default package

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
import j$.util.Objects;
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
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class hfc extends zg0 {
    public static final List O = Arrays.asList("en", "ar", "zh", "fr", "de", "it", "ja", "ko", "pt", "ru", "es", "uk");
    public static final List P = Arrays.asList("af", "sq", "am", "ar", "hy", "az", "eu", "be", "bn", "bs", "bg", "ca", "ceb", "zh-cn", "zh", "zh-tw", "co", "hr", "cs", "da", "nl", "en", "eo", "et", "fi", "fr", "fy", "gl", "ka", "de", "el", "gu", "ht", "ha", "haw", "he", "hi", "hmn", "hu", "is", "ig", "id", "ga", "it", "ja", "jv", "kn", "kk", "km", "rw", "ko", "ku", "ky", "lo", "la", "lv", "lt", "lb", "mk", "mg", "ms", "ml", "mt", "mi", "mr", "mn", "my", "ne", "no", "ny", "or", "ps", "fa", "pl", "pt", "pt-br", "pa", "ro", "ru", "sm", "gd", "sr", "st", "sn", "sd", "si", "sk", "sl", "so", "es", "su", "sw", "sv", "tl", "tg", "ta", "tt", "te", "th", "tr", "tk", "uk", "ur", "ug", "uz", "vi", "cy", "xh", "yi", "yo", "zu");
    public static LinkedHashSet Q = null;
    public final HashSet E;
    public final HashMap F;
    public final HashMap G;
    public final HashSet H;
    public final HashMap I;
    public final HashMap J;
    public final HashSet K;
    public final HashSet L;
    public final HashSet M;
    public final HashSet N;
    public final LongSparseArray a;
    public final HashSet b;
    public final HashMap c;
    public final HashMap d;
    public final HashMap e;
    public final HashMap f;
    public final HashSet h;
    public final lj7 n;
    public Boolean r;
    public Boolean s;
    public final pv4 w;
    public final ArrayList x;
    public final HashSet y;

    public hfc(lj7 lj7Var) {
        super(lj7Var.currentAccount);
        this.a = new LongSparseArray();
        this.b = new HashSet();
        this.c = new HashMap();
        this.d = new HashMap();
        this.e = new HashMap();
        this.f = new HashMap();
        this.h = new HashSet();
        this.w = new pv4(16, 0.75f, true, (byte) 4);
        this.x = new ArrayList();
        this.y = new HashSet();
        this.E = new HashSet();
        this.F = new HashMap();
        this.G = new HashMap();
        this.H = new HashSet();
        this.I = new HashMap();
        this.J = new HashMap();
        this.K = new HashSet();
        this.L = new HashSet();
        this.M = new HashSet();
        this.N = new HashSet();
        this.n = lj7Var;
        bm.g3(new cub(this, (byte) 22), 150L);
    }

    public static String E(String str) {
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

    public static String j() {
        String str = hi6.D0().B.f;
        return str != null ? str.split("_")[0] : str;
    }

    public static ArrayList n() {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            List list = P;
            if (i >= list.size()) {
                break;
            }
            zec zecVar = new zec();
            String str = (String) list.get(i);
            zecVar.a = str;
            if ("no".equals(str)) {
                zecVar.a = "nb";
            }
            zecVar.b = xdc.A0(xdc.F0(zecVar.a, null, null, false));
            zecVar.c = xdc.A0(xdc.N0(zecVar.a, true, Locale.getDefault()));
            if (zecVar.b != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(zecVar.b);
                sb.append(" ");
                String str2 = zecVar.c;
                if (str2 == null) {
                    str2 = "";
                }
                sb.append(str2);
                zecVar.d = sb.toString().toLowerCase();
                arrayList.add(zecVar);
            }
            i++;
        }
        if (Build.VERSION.SDK_INT < 24) {
            Collections.sort(arrayList, Comparator$-CC.comparing(new h10((byte) 16)));
            return arrayList;
        }
        final Collator collator = Collator.getInstance(Locale.getDefault());
        Collections.sort(arrayList, new Comparator() { // from class: oec
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int compare;
                compare = collator.compare(((zec) obj).b, ((zec) obj2).b);
                return compare;
            }
        });
        return arrayList;
    }

    public static ArrayList o(String str) {
        ArrayList arrayList = new ArrayList();
        LinkedHashSet linkedHashSet = Q;
        if (linkedHashSet == null) {
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            try {
                linkedHashSet2.add(hi6.D0().B.f);
            } catch (Exception e) {
                bg4.g(e, true);
            }
            try {
                linkedHashSet2.add(Resources.getSystem().getConfiguration().locale.getLanguage());
            } catch (Exception e2) {
                bg4.g(e2, true);
            }
            try {
                linkedHashSet2.addAll(ym9.d0());
            } catch (Exception e3) {
                bg4.g(e3, true);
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
                            if (xdc.F0(locale, null, null, false) != null) {
                                linkedHashSet2.add(locale);
                            }
                        }
                    }
                }
            } catch (Exception e4) {
                bg4.g(e4, true);
            }
            Q = linkedHashSet2;
            linkedHashSet = linkedHashSet2;
        }
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            String str2 = (String) it2.next();
            if (!TextUtils.equals(str2, str) && (!"no".equals(str) || !"nb".equals(str2))) {
                if (!"nb".equals(str) || !"no".equals(str2)) {
                    zec zecVar = new zec();
                    zecVar.a = str2;
                    if ("no".equals(str2)) {
                        zecVar.a = "nb";
                    }
                    zecVar.b = xdc.A0(xdc.F0(zecVar.a, null, null, false));
                    zecVar.c = xdc.A0(xdc.N0(zecVar.a, true, Locale.getDefault()));
                    if (zecVar.b != null) {
                        zecVar.d = (zecVar.b + " " + zecVar.c).toLowerCase();
                        arrayList.add(zecVar);
                    }
                }
            }
        }
        return arrayList;
    }

    public static boolean x(ab7 ab7Var) {
        TLRPC.Message message;
        if (ab7Var == null || (message = ab7Var.k) == null || message.summary_from_language == null || ab7Var.Q3() || ab7Var.G0 || ab7Var.s4()) {
            return false;
        }
        int i = ab7Var.D;
        return (i == 0 || i == 3 || i == 1 || i == 9 || i == 14 || i == 17) && !TextUtils.isEmpty(ab7Var.k.message) && ab7Var.k.message.length() > 100;
    }

    public static boolean y(ab7 ab7Var) {
        if (ab7Var == null || ab7Var.k == null || ab7Var.Q3() || ab7Var.G0 || ab7Var.s4() || (ab7.n1(ab7Var) instanceof TLRPC.TL_messageMediaWidget)) {
            return false;
        }
        int i = ab7Var.D;
        if (i != 0 && i != 3 && i != 1 && i != 2 && i != 5 && i != 9 && i != 14 && i != 17 && i != 36) {
            return false;
        }
        if (TextUtils.isEmpty(ab7Var.k.message) && !(ab7.n1(ab7Var) instanceof TLRPC.TL_messageMediaPoll)) {
            TLRPC.Message message = ab7Var.k;
            if (message.rich_message == null && (!message.voiceTranscriptionOpen || TextUtils.isEmpty(message.voiceTranscription) || !ab7Var.k.voiceTranscriptionFinal)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x006f, code lost:
    
        if (B(ab7.B0(r8.k)) != false) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A(ab7 ab7Var) {
        TLRPC.Message message;
        boolean z = true;
        if (ab7Var != null && (message = ab7Var.k) != null && message.summarizedOpen) {
            return this.H.contains(Integer.valueOf(Objects.hash(Long.valueOf(ab7.B0(message)), Integer.valueOf(ab7Var.f1()), Integer.valueOf(B(ab7.B0(ab7Var.k)) ? 1 : 0))));
        }
        synchronized (this) {
            if (ab7Var != null) {
                TLRPC.Message message2 = ab7Var.k;
                if (message2 != null) {
                    if (((message2.voiceTranscriptionOpen && message2.voiceTranscriptionFinal) ? this.E : this.y).contains(Integer.valueOf(ab7Var.f1()))) {
                    }
                }
            }
            z = false;
        }
        return z;
    }

    public final boolean B(long j) {
        if (v(j)) {
            return ((Boolean) this.a.get(j, Boolean.valueOf(q(j)))).booleanValue();
        }
        return false;
    }

    public final void C(ab7 ab7Var) {
        if (ab7Var == null) {
            return;
        }
        Long valueOf = Long.valueOf(ab7.B0(ab7Var.k));
        HashMap hashMap = this.f;
        HashMap hashMap2 = (HashMap) hashMap.get(valueOf);
        if (hashMap2 == null) {
            Long valueOf2 = Long.valueOf(ab7.B0(ab7Var.k));
            HashMap hashMap3 = new HashMap();
            hashMap.put(valueOf2, hashMap3);
            hashMap2 = hashMap3;
        }
        hashMap2.put(Integer.valueOf(ab7Var.f1()), ab7Var);
    }

    public final void F(ab7 ab7Var, String str, wec wecVar) {
        hfc hfcVar;
        Throwable th;
        bfc bfcVar;
        if (ab7Var == null || ab7Var.f1() < 0) {
            return;
        }
        long B0 = ab7.B0(ab7Var.k);
        synchronized (this) {
            try {
                try {
                    ArrayList arrayList = (ArrayList) this.I.get(Long.valueOf(B0));
                    if (arrayList == null) {
                        try {
                            HashMap hashMap = this.I;
                            Long valueOf = Long.valueOf(B0);
                            ArrayList arrayList2 = new ArrayList();
                            hashMap.put(valueOf, arrayList2);
                            arrayList = arrayList2;
                        } catch (Throwable th2) {
                            th = th2;
                            hfcVar = this;
                            throw th;
                        }
                    }
                    if (arrayList.isEmpty()) {
                        bfcVar = new bfc();
                        arrayList.add(bfcVar);
                    } else {
                        bfcVar = (bfc) arrayList.get(arrayList.size() - 1);
                    }
                    if (bfcVar.b.contains(Integer.valueOf(ab7Var.f1()))) {
                        return;
                    }
                    TLRPC.MessageMedia n1 = ab7.n1(ab7Var);
                    if (n1 instanceof TLRPC.TL_messageMediaPoll) {
                        efc a = efc.a((TLRPC.TL_messageMediaPoll) n1);
                        efc efcVar = ab7Var.k.translatedPoll;
                        try {
                            TLRPC.TL_textWithEntities tL_textWithEntities = a.a;
                            int length = tL_textWithEntities != null ? tL_textWithEntities.text.length() : 0;
                            for (int i = 0; i < a.b.size(); i++) {
                                length += ((TLRPC.PollAnswer) a.b.get(i)).text.text.length();
                            }
                            TLRPC.TL_textWithEntities tL_textWithEntities2 = a.c;
                            if (tL_textWithEntities2 != null) {
                                length += tL_textWithEntities2.text.length();
                            }
                            if (bfcVar.g + length >= 25000 || bfcVar.b.size() + 1 >= 20) {
                                bm.r(bfcVar.a);
                                bm.f3(bfcVar.a);
                                bfcVar = new bfc();
                                arrayList.add(bfcVar);
                            }
                            ifb ifbVar = bfcVar.a;
                            if (ifbVar != null) {
                                bm.r(ifbVar);
                            }
                            this.y.add(Integer.valueOf(ab7Var.f1()));
                            bfcVar.b.add(Integer.valueOf(ab7Var.f1()));
                            bg4.b("pending translation +" + ab7Var.f1() + " poll message");
                            bfcVar.c.add(new Pair(a, efcVar));
                            bfcVar.d.add(wecVar);
                            bfcVar.e = str;
                            bfcVar.g = bfcVar.g + length;
                            bfc bfcVar2 = bfcVar;
                            ifb ifbVar2 = new ifb((Object) this, B0, (Object) bfcVar2, (byte) 10);
                            bfcVar2.a = ifbVar2;
                            bm.g3(ifbVar2, bfcVar2.f);
                            bfcVar2.f /= 2;
                        } catch (Throwable th3) {
                            hfcVar = this;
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
                hfcVar = this;
                th = th;
                throw th;
            }
        }
    }

    public final void G(ab7 ab7Var, String str, xmc xmcVar) {
        byte b = 0;
        int hash = Objects.hash(Long.valueOf(ab7.B0(ab7Var.k)), Integer.valueOf(ab7Var.f1()), Integer.valueOf(str != null ? 1 : 0));
        Integer valueOf = Integer.valueOf(hash);
        HashSet hashSet = this.H;
        if (hashSet.contains(valueOf)) {
            return;
        }
        hashSet.add(Integer.valueOf(hash));
        TLRPC.TL_messages_summarizeText tL_messages_summarizeText = new TLRPC.TL_messages_summarizeText();
        tL_messages_summarizeText.peer = lj7.s1(this.currentAccount).j1(ab7.B0(ab7Var.k));
        tL_messages_summarizeText.id = ab7Var.f1();
        if (str != null) {
            tL_messages_summarizeText.flags |= 1;
            tL_messages_summarizeText.to_lang = E(str);
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequestTyped(tL_messages_summarizeText, new tc(b), new yo1((Object) this, hash, (Object) xmcVar, (byte) 4));
    }

    public final void H(ab7 ab7Var, String str, yec yecVar) {
        HashMap hashMap;
        HashSet hashSet;
        dfc dfcVar;
        String str2;
        if (ab7Var == null || ab7Var.k == null || ab7Var.f1() < 0) {
            return;
        }
        TLRPC.Message message = ab7Var.k;
        int i = 0;
        boolean z = message.voiceTranscription != null && message.voiceTranscriptionFinal && message.voiceTranscriptionOpen;
        long B0 = ab7.B0(message);
        if (z) {
            hashMap = this.G;
            hashSet = this.E;
        } else {
            hashMap = this.F;
            hashSet = this.y;
        }
        HashMap hashMap2 = hashMap;
        HashSet hashSet2 = hashSet;
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        TLRPC.Message message2 = ab7Var.k;
        if (z) {
            String str3 = message2.voiceTranscription;
            tL_textWithEntities.text = str3;
            if (TextUtils.isEmpty(str3)) {
                return;
            }
        } else {
            tL_textWithEntities.text = message2.message;
            tL_textWithEntities.entities = message2.entities;
        }
        synchronized (this) {
            ArrayList arrayList = (ArrayList) hashMap2.get(Long.valueOf(B0));
            if (arrayList == null) {
                Long valueOf = Long.valueOf(B0);
                ArrayList arrayList2 = new ArrayList();
                hashMap2.put(valueOf, arrayList2);
                arrayList = arrayList2;
            }
            if (arrayList.isEmpty()) {
                dfcVar = new dfc();
                arrayList.add(dfcVar);
            } else {
                dfcVar = (dfc) arrayList.get(arrayList.size() - 1);
            }
            if (dfcVar.b.contains(Integer.valueOf(ab7Var.f1()))) {
                return;
            }
            TLRPC.Message message3 = ab7Var.k;
            if (z) {
                String str4 = message3.voiceTranscription;
                if (str4 != null) {
                    i = str4.length();
                }
            } else if (message3 == null || (str2 = message3.message) == null) {
                CharSequence charSequence = ab7Var.z;
                if (charSequence != null) {
                    i = charSequence.length();
                } else {
                    CharSequence charSequence2 = ab7Var.v;
                    if (charSequence2 != null) {
                        i = charSequence2.length();
                    }
                }
            } else {
                i = str2.length();
            }
            if (dfcVar.g + i >= 25000 || dfcVar.b.size() + 1 >= 20) {
                bm.r(dfcVar.a);
                bm.f3(dfcVar.a);
                dfcVar = new dfc();
                arrayList.add(dfcVar);
            }
            dfc dfcVar2 = dfcVar;
            du0 du0Var = dfcVar2.a;
            if (du0Var != null) {
                bm.r(du0Var);
            }
            hashSet2.add(Integer.valueOf(ab7Var.f1()));
            dfcVar2.b.add(Integer.valueOf(ab7Var.f1()));
            bg4.b("pending translation +" + ab7Var.f1() + " message");
            dfcVar2.c.add(tL_textWithEntities);
            dfcVar2.d.add(yecVar);
            dfcVar2.e = str;
            dfcVar2.g += i;
            du0 du0Var2 = new du0((Object) this, (Object) hashMap2, B0, (Object) dfcVar2, z, (Object) hashSet2, (byte) 11);
            dfcVar2.a = du0Var2;
            bm.g3(du0Var2, dfcVar2.f);
            dfcVar2.f /= 2;
        }
    }

    public final void I() {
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
                String m = m(keyAt);
                String str2 = m != null ? m : "null";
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
                bg4.g(e, true);
            }
        }
        lj7.s1(this.currentAccount).a4.edit().putString("translating_dialog_languages2", sb.toString()).putStringSet("hidden_translation_at", hashSet).apply();
    }

    public final void J(long j, String str) {
        hfc hfcVar;
        long j2;
        String str2;
        Boolean bool;
        if (TextUtils.equals(m(j), str)) {
            return;
        }
        if (B(j)) {
            hfcVar = this;
            j2 = j;
            str2 = str;
            bm.g3(new bh2((Object) hfcVar, j2, (Object) str2, (byte) 9), 150L);
        } else {
            hfcVar = this;
            j2 = j;
            str2 = str;
            synchronized (hfcVar) {
                hfcVar.d.put(Long.valueOf(j2), str2);
            }
        }
        hfcVar.c(j2);
        synchronized (hfcVar) {
            LongSparseArray longSparseArray = hfcVar.a;
            bool = Boolean.FALSE;
            longSparseArray.put(j2, bool);
        }
        rv7.f(hfcVar.currentAccount).k(rv7.R1, Long.valueOf(j2), bool);
        xdc.K0(str2);
    }

    public final void K(long j, boolean z, boolean z2) {
        TLRPC.TL_messages_togglePeerTranslations tL_messages_togglePeerTranslations = new TLRPC.TL_messages_togglePeerTranslations();
        tL_messages_togglePeerTranslations.peer = getMessagesController().j1(j);
        tL_messages_togglePeerTranslations.disabled = z;
        getConnectionsManager().sendRequest(tL_messages_togglePeerTranslations, null);
        TLRPC.ChatFull N0 = getMessagesController().N0(-j);
        if (N0 != null) {
            N0.translations_disabled = z;
            getMessagesStorage().S1(N0, true);
        }
        TLRPC.UserFull Y1 = getMessagesController().Y1(j);
        if (Y1 != null) {
            Y1.translations_disabled = z;
            getMessagesStorage().p2(Y1, true);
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
        I();
        if (z2) {
            return;
        }
        rv7.f(this.currentAccount).k(rv7.R1, Long.valueOf(j), Boolean.valueOf(B(j)));
    }

    public final boolean L(long j, boolean z) {
        boolean B = B(j);
        int i = rv7.R1;
        boolean z2 = true;
        LongSparseArray longSparseArray = this.a;
        if (z) {
            if (!B) {
                Boolean bool = Boolean.TRUE;
                longSparseArray.put(j, bool);
                rv7.f(this.currentAccount).k(i, Long.valueOf(j), bool);
            }
            z2 = false;
        } else {
            if (B) {
                Boolean bool2 = Boolean.FALSE;
                longSparseArray.put(j, bool2);
                rv7.f(this.currentAccount).k(i, Long.valueOf(j), bool2);
                c(j);
            }
            z2 = false;
        }
        I();
        return z2;
    }

    public final void M(ab7 ab7Var, ej8 ej8Var) {
        if (ab7Var == null || ab7Var.k == null) {
            return;
        }
        e31 e31Var = new e31(ab7Var);
        String C0 = xdc.C0();
        TLRPC.Message message = ab7Var.k;
        if (message.translatedText != null && TextUtils.equals(message.translatedToLanguage, C0)) {
            ej8Var.run();
            return;
        }
        HashSet hashSet = this.N;
        if (hashSet.contains(e31Var)) {
            ej8Var.run();
            return;
        }
        hashSet.add(e31Var);
        TLRPC.TL_messages_translateText tL_messages_translateText = new TLRPC.TL_messages_translateText();
        tL_messages_translateText.flags |= 2;
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        TLRPC.Message message2 = ab7Var.k;
        tL_textWithEntities.text = message2.message;
        ArrayList<TLRPC.MessageEntity> arrayList = message2.entities;
        tL_textWithEntities.entities = arrayList;
        if (arrayList == null) {
            tL_textWithEntities.entities = new ArrayList<>();
        }
        tL_messages_translateText.text.add(tL_textWithEntities);
        tL_messages_translateText.to_lang = E(C0);
        getConnectionsManager().sendRequest(tL_messages_translateText, new lg7(this, ab7Var, C0, e31Var, ej8Var, System.currentTimeMillis(), tL_textWithEntities));
    }

    public final void N(long j) {
        boolean z;
        if (v(j) && t(j)) {
            boolean contains = this.h.contains(Long.valueOf(j));
            TLRPC.ChatFull N0 = getMessagesController().N0(-j);
            if (N0 != null) {
                z = N0.translations_disabled;
            } else {
                TLRPC.UserFull Y1 = getMessagesController().Y1(j);
                z = Y1 != null ? Y1.translations_disabled : false;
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
                I();
                rv7.f(this.currentAccount).k(rv7.R1, Long.valueOf(j), Boolean.valueOf(B(j)));
            }
        }
    }

    public final boolean a(TLRPC.Message message) {
        if (message != null && message.id > 0) {
            synchronized (this.w) {
                if (this.w.isEmpty()) {
                    return false;
                }
                afc afcVar = (afc) this.w.get(ab7.B0(message) + "_" + message.id);
                StringBuilder sb = new StringBuilder("apply ");
                sb.append(ab7.B0(message));
                sb.append("_");
                sb.append(message.id);
                sb.append(" found=");
                sb.append(afcVar != null);
                sb.append(" edit=");
                sb.append(message.edit_date);
                sb.append("/");
                sb.append(afcVar == null ? 0 : afcVar.a);
                sb.append(" has=");
                sb.append(message.translatedText != null);
                sb.append(" tlang=");
                sb.append(message.translatedToLanguage);
                sb.append(" chatTo=");
                sb.append(m(ab7.B0(message)));
                sb.append(" translating=");
                sb.append(B(ab7.B0(message)));
                Log.d("NEWSTR", sb.toString());
                if (afcVar != null && afcVar.a == message.edit_date && ((message.translatedText == null || !afcVar.c.equals(message.translatedToLanguage)) && afcVar.c.equals(m(ab7.B0(message))))) {
                    message.translatedText = afcVar.d;
                    message.translatedToLanguage = afcVar.c;
                    message.translatedPoll = null;
                    if (message.originalLanguage == null) {
                        message.originalLanguage = afcVar.b;
                    }
                    getMessagesStorage().c2(ab7.B0(message), message);
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        if (android.text.TextUtils.equals(r0.translatedToLanguage, xdc.C0()) != false) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(ab7 ab7Var, String str) {
        String str2;
        TLRPC.Message message = ab7Var.k;
        if (message != null && (str2 = message.originalLanguage) != null) {
            str = str2;
        }
        if (message == null || TextUtils.isEmpty(message.message)) {
            return false;
        }
        if (str == null) {
            TLRPC.Message message2 = ab7Var.k;
            if (message2.translatedText != null) {
            }
        }
        if (str == null || w(ab7Var.k.originalLanguage)) {
            return false;
        }
        return !ab7Var.L2;
    }

    public final void c(long j) {
        synchronized (this) {
            ArrayList arrayList = (ArrayList) this.F.get(Long.valueOf(j));
            if (arrayList != null) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    dfc dfcVar = (dfc) obj;
                    bm.r(dfcVar.a);
                    if (dfcVar.h != -1) {
                        getConnectionsManager().cancelRequest(dfcVar.h, true);
                        ArrayList arrayList2 = dfcVar.b;
                        int size2 = arrayList2.size();
                        int i2 = 0;
                        while (i2 < size2) {
                            Object obj2 = arrayList2.get(i2);
                            i2++;
                            this.y.remove((Integer) obj2);
                        }
                    }
                }
                this.F.remove(Long.valueOf(j));
            }
            ArrayList arrayList3 = (ArrayList) this.G.get(Long.valueOf(j));
            if (arrayList3 != null) {
                int size3 = arrayList3.size();
                int i3 = 0;
                while (i3 < size3) {
                    Object obj3 = arrayList3.get(i3);
                    i3++;
                    dfc dfcVar2 = (dfc) obj3;
                    bm.r(dfcVar2.a);
                    if (dfcVar2.h != -1) {
                        getConnectionsManager().cancelRequest(dfcVar2.h, true);
                        ArrayList arrayList4 = dfcVar2.b;
                        int size4 = arrayList4.size();
                        int i4 = 0;
                        while (i4 < size4) {
                            Object obj4 = arrayList4.get(i4);
                            i4++;
                            this.E.remove((Integer) obj4);
                        }
                    }
                }
                this.G.remove(Long.valueOf(j));
            }
            ArrayList arrayList5 = (ArrayList) this.I.get(Long.valueOf(j));
            if (arrayList5 != null) {
                int size5 = arrayList5.size();
                int i5 = 0;
                while (i5 < size5) {
                    Object obj5 = arrayList5.get(i5);
                    i5++;
                    bfc bfcVar = (bfc) obj5;
                    bm.r(bfcVar.a);
                    if (bfcVar.h != -1) {
                        getConnectionsManager().cancelRequest(bfcVar.h, true);
                        ArrayList arrayList6 = bfcVar.b;
                        int size6 = arrayList6.size();
                        int i6 = 0;
                        while (i6 < size6) {
                            Object obj6 = arrayList6.get(i6);
                            i6++;
                            this.y.remove((Integer) obj6);
                        }
                    }
                }
                this.I.remove(Long.valueOf(j));
            }
            ArrayList arrayList7 = (ArrayList) this.J.get(Long.valueOf(j));
            if (arrayList7 != null) {
                int size7 = arrayList7.size();
                int i7 = 0;
                while (i7 < size7) {
                    Object obj7 = arrayList7.get(i7);
                    i7++;
                    cfc cfcVar = (cfc) obj7;
                    bm.r(cfcVar.a);
                    if (cfcVar.f != -1) {
                        getConnectionsManager().cancelRequest(cfcVar.f, true);
                        ArrayList arrayList8 = cfcVar.b;
                        int size8 = arrayList8.size();
                        int i8 = 0;
                        while (i8 < size8) {
                            Object obj8 = arrayList8.get(i8);
                            i8++;
                            this.y.remove((Integer) obj8);
                        }
                    }
                }
                this.J.remove(Long.valueOf(j));
            }
        }
    }

    public final void d(long j) {
        if (v(j)) {
            e(j);
        }
    }

    public final void e(long j) {
        if (((Boolean) this.a.get(j, Boolean.valueOf(q(j)))).booleanValue()) {
            getMessagesStorage().a.b(new qec(this, j, (byte) 1));
        }
    }

    public final void f(ab7 ab7Var) {
        TLRPC.Message message;
        String str;
        String str2;
        if (ab7Var == null || (message = ab7Var.k) == null) {
            return;
        }
        long B0 = ab7.B0(message);
        Long valueOf = Long.valueOf(B0);
        HashMap hashMap = this.c;
        gfc gfcVar = (gfc) hashMap.get(valueOf);
        if (gfcVar == null) {
            Long valueOf2 = Long.valueOf(B0);
            gfc gfcVar2 = new gfc();
            gfcVar2.a = new HashSet();
            gfcVar2.b = new HashSet();
            gfcVar2.c = new HashSet();
            hashMap.put(valueOf2, gfcVar2);
            gfcVar = gfcVar2;
        }
        HashSet hashSet = gfcVar.c;
        HashSet hashSet2 = gfcVar.a;
        HashSet hashSet3 = gfcVar.b;
        byte b = 0;
        boolean z = y(ab7Var) && ((str2 = ab7Var.k.originalLanguage) == null || "und".equals(str2));
        boolean z2 = (!y(ab7Var) || (str = ab7Var.k.originalLanguage) == null || "und".equals(str) || w(ab7Var.k.originalLanguage)) ? false : true;
        if (z) {
            hashSet3.add(Integer.valueOf(ab7Var.f1()));
        } else {
            (z2 ? hashSet2 : hashSet).add(Integer.valueOf(ab7Var.f1()));
        }
        if (!z) {
            this.e.put(Long.valueOf(B0), ab7Var.k.originalLanguage);
        }
        int size = hashSet2.size();
        int size2 = hashSet3.size();
        int size3 = size + size2 + hashSet.size();
        boolean q = q(B0);
        if (size3 >= (q ? 2 : 6)) {
            if (q) {
                if (size < 2.0f) {
                    return;
                }
            } else if (size / (size + r4) < 0.6f) {
                return;
            }
            if (size2 / size3 < (q ? 0.8f : 0.65f)) {
                this.b.add(Long.valueOf(B0));
                hashMap.remove(Long.valueOf(B0));
                bm.g3(new qec(this, B0, b), 450L);
            }
        }
    }

    public final void g() {
        synchronized (this) {
            this.c.clear();
            ArrayList arrayList = new ArrayList();
            Iterator it = this.b.iterator();
            while (it.hasNext()) {
                Long l = (Long) it.next();
                long longValue = l.longValue();
                String str = (String) this.e.get(l);
                if (str != null && w(str)) {
                    c(longValue);
                    this.a.remove(longValue);
                    arrayList.add(l);
                }
            }
            this.b.clear();
            I();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                Long l2 = (Long) obj;
                l2.getClass();
                rv7.f(this.currentAccount).k(rv7.R1, l2, Boolean.FALSE);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v24, types: [yec] */
    /* JADX WARN: Type inference failed for: r0v25, types: [wec] */
    public final void h(ab7 ab7Var, boolean z, final boolean z2) {
        TLRPC.Message message;
        final ab7 ab7Var2;
        efc efcVar;
        cfc cfcVar;
        efc efcVar2;
        ab7 ab7Var3;
        if (ab7Var == null || (message = ab7Var.k) == null) {
            return;
        }
        final long B0 = ab7.B0(message);
        r7 = null;
        r7 = null;
        String str = null;
        if (z) {
            TLRPC.Message message2 = ab7Var.k;
            if (message2.summarizedOpen && message2.summaryText == null && !B(ab7.B0(message2))) {
                vec vecVar = new vec((Object) this, (Object) ab7Var, B0, (byte) 0);
                B0 = B0;
                G(ab7Var, null, vecVar);
            }
        }
        if (v(B0)) {
            if (!z2 && (ab7Var3 = ab7Var.C) != null) {
                h(ab7Var3, z, true);
            }
            if (y(ab7Var)) {
                if (!B(B0)) {
                    TLRPC.Message message3 = ab7Var.k;
                    if (message3 != null) {
                        if (!TextUtils.isEmpty(message3.message)) {
                            str = ab7Var.k.message;
                        } else if (ab7Var.D == 36 && !TextUtils.isEmpty(ab7Var.v)) {
                            str = ab7Var.v.toString();
                        }
                    }
                    if (!y(ab7Var) || ab7Var.k == null || TextUtils.isEmpty(str)) {
                        return;
                    }
                    TLRPC.Message message4 = ab7Var.k;
                    if (message4.originalLanguage != null) {
                        f(ab7Var);
                        return;
                    }
                    long B02 = ab7.B0(message4);
                    int hash = Objects.hash(Long.valueOf(ab7.B0(ab7Var.k)), Integer.valueOf(ab7Var.f1()));
                    if (t(B02) || this.x.contains(Integer.valueOf(hash))) {
                        return;
                    }
                    this.x.add(Integer.valueOf(hash));
                    Utilities.d.b(new nec(this, str, ab7Var, B02, hash, (byte) 0));
                    return;
                }
                if (z(B0)) {
                    return;
                }
                String m = m(B0);
                if (!z2 && ab7Var.D != 36) {
                    TLRPC.Message message5 = ab7Var.k;
                    if ((((message5.voiceTranscriptionOpen && message5.voiceTranscriptionFinal) ? message5.translatedVoiceTranscription : message5.translatedText) == null && message5.translatedPoll == null) || (((efcVar2 = message5.translatedPoll) != null && !efc.b(ab7Var, efcVar2)) || !m.equals(ab7Var.k.translatedToLanguage))) {
                        int f1 = ab7Var.f1();
                        HashMap hashMap = (HashMap) this.f.get(Long.valueOf(B0));
                        ab7 ab7Var4 = hashMap != null ? (ab7) hashMap.get(Integer.valueOf(f1)) : null;
                        if (ab7Var4 != null) {
                            TLRPC.Message message6 = ab7Var.k;
                            TLRPC.Message message7 = ab7Var4.k;
                            message6.translatedToLanguage = message7.translatedToLanguage;
                            message6.translatedText = message7.translatedText;
                            message6.translatedPoll = message7.translatedPoll;
                            ab7Var2 = ab7Var4;
                            if (z || !B(B0)) {
                            }
                            int i = ab7Var2.D;
                            TLRPC.Message message8 = ab7Var2.k;
                            if (i != 36) {
                                if (message8.summarizedOpen) {
                                    if (message8.translatedSummaryText == null || !m.equals(message8.translatedSummaryLanguage)) {
                                        G(ab7Var2, m, new xec((Object) this, (Object) ab7Var2, (Object) m, B0, (byte) 0));
                                        return;
                                    }
                                    return;
                                }
                                if (!(((message8.voiceTranscriptionOpen && message8.voiceTranscriptionFinal) ? message8.translatedVoiceTranscription : message8.translatedText) == null && message8.translatedPoll == null) && (((efcVar = message8.translatedPoll) == null || efc.b(ab7Var2, efcVar)) && m.equals(ab7Var2.k.translatedToLanguage))) {
                                    if (z2) {
                                        C(ab7Var2);
                                        return;
                                    }
                                    return;
                                }
                                rv7.f(this.currentAccount).k(rv7.P1, ab7Var2);
                                if (ab7.n1(ab7Var2) instanceof TLRPC.TL_messageMediaPoll) {
                                    final byte b = 1;
                                    F(ab7Var2, m, new smc(this) { // from class: wec
                                        public final /* synthetic */ hfc b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // smc
                                        public final void a(Object obj, Object obj2, Object obj3) {
                                            byte b2 = b;
                                            long j = B0;
                                            boolean z3 = z2;
                                            ab7 ab7Var5 = ab7Var2;
                                            hfc hfcVar = this.b;
                                            switch (b2) {
                                                case 0:
                                                    Integer num = (Integer) obj;
                                                    TL_iv.RichMessage richMessage = (TL_iv.RichMessage) obj2;
                                                    String str2 = (String) obj3;
                                                    if (ab7Var5.f1() != num.intValue()) {
                                                        bg4.d("wtf, asked to translate " + ab7Var5.f1() + " rich message but got " + num + "!");
                                                    }
                                                    TLRPC.Message message9 = ab7Var5.k;
                                                    message9.translatedToLanguage = str2;
                                                    message9.translatedText = null;
                                                    message9.translatedVoiceTranscription = null;
                                                    message9.translatedPoll = null;
                                                    message9.translatedRichMessage = richMessage;
                                                    if (z3) {
                                                        hfcVar.C(ab7Var5);
                                                    }
                                                    hfcVar.getMessagesStorage().c2(j, ab7Var5.k);
                                                    rv7.f(hfcVar.currentAccount).k(rv7.O1, ab7Var5);
                                                    ArrayList arrayList = (ArrayList) hfcVar.n.U.f(j);
                                                    if (arrayList != null) {
                                                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                                            ab7 ab7Var6 = (ab7) arrayList.get(i2);
                                                            if (ab7Var6 != null && ab7Var6.f1() == ab7Var5.f1()) {
                                                                TLRPC.Message message10 = ab7Var6.k;
                                                                message10.translatedToLanguage = str2;
                                                                message10.translatedRichMessage = richMessage;
                                                                if (ab7Var6.k6(false)) {
                                                                    rv7.f(hfcVar.currentAccount).k(2, 0);
                                                                    break;
                                                                }
                                                            }
                                                        }
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    Integer num2 = (Integer) obj;
                                                    efc efcVar3 = (efc) obj2;
                                                    String str3 = (String) obj3;
                                                    if (ab7Var5.f1() != num2.intValue()) {
                                                        bg4.d("wtf, asked to translate " + ab7Var5.f1() + " poll but got " + num2 + "!");
                                                    }
                                                    TLRPC.Message message11 = ab7Var5.k;
                                                    message11.translatedToLanguage = str3;
                                                    message11.translatedText = null;
                                                    message11.translatedVoiceTranscription = null;
                                                    message11.translatedPoll = efcVar3;
                                                    if (z3) {
                                                        hfcVar.C(ab7Var5);
                                                    }
                                                    hfcVar.getMessagesStorage().c2(j, ab7Var5.k);
                                                    rv7.f(hfcVar.currentAccount).k(rv7.O1, ab7Var5);
                                                    ArrayList arrayList2 = (ArrayList) hfcVar.n.U.f(j);
                                                    if (arrayList2 != null) {
                                                        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                                            ab7 ab7Var7 = (ab7) arrayList2.get(i3);
                                                            if (ab7Var7 != null && ab7Var7.f1() == ab7Var5.f1()) {
                                                                TLRPC.Message message12 = ab7Var7.k;
                                                                message12.translatedToLanguage = str3;
                                                                message12.translatedText = null;
                                                                message12.translatedVoiceTranscription = null;
                                                                message12.translatedPoll = efcVar3;
                                                                if (ab7Var7.k6(false)) {
                                                                    rv7.f(hfcVar.currentAccount).k(2, 0);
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
                                TLRPC.Message message9 = ab7Var2.k;
                                if ((message9.voiceTranscriptionOpen && message9.voiceTranscriptionFinal) || !a(message9)) {
                                    H(ab7Var2, m, new umc() { // from class: yec
                                        @Override // umc
                                        public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
                                            Boolean bool = (Boolean) obj;
                                            Integer num = (Integer) obj2;
                                            TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj3;
                                            String str2 = (String) obj4;
                                            ab7 ab7Var5 = ab7Var2;
                                            if (ab7Var5.f1() != num.intValue()) {
                                                bg4.d("wtf, asked to translate " + ab7Var5.f1() + " but got " + num + "!");
                                            }
                                            ab7Var5.k.translatedToLanguage = str2;
                                            boolean booleanValue = bool.booleanValue();
                                            TLRPC.Message message10 = ab7Var5.k;
                                            if (booleanValue) {
                                                message10.translatedVoiceTranscription = tL_textWithEntities;
                                            } else {
                                                message10.translatedText = tL_textWithEntities;
                                            }
                                            message10.translatedPoll = null;
                                            hfc hfcVar = hfc.this;
                                            if (z2) {
                                                hfcVar.C(ab7Var5);
                                            }
                                            zl7 messagesStorage = hfcVar.getMessagesStorage();
                                            TLRPC.Message message11 = ab7Var5.k;
                                            long j = B0;
                                            messagesStorage.c2(j, message11);
                                            rv7.f(hfcVar.currentAccount).k(rv7.O1, ab7Var5);
                                            ArrayList arrayList = (ArrayList) hfcVar.n.U.f(j);
                                            if (arrayList != null) {
                                                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                                    ab7 ab7Var6 = (ab7) arrayList.get(i2);
                                                    if (ab7Var6 != null && ab7Var6.f1() == ab7Var5.f1()) {
                                                        ab7Var6.k.translatedToLanguage = str2;
                                                        boolean booleanValue2 = bool.booleanValue();
                                                        TLRPC.Message message12 = ab7Var6.k;
                                                        if (booleanValue2) {
                                                            message12.translatedVoiceTranscription = tL_textWithEntities;
                                                        } else {
                                                            message12.translatedText = tL_textWithEntities;
                                                        }
                                                        message12.translatedPoll = null;
                                                        if (ab7Var6.k6(false)) {
                                                            rv7.f(hfcVar.currentAccount).k(2, 0);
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
                                if (z2) {
                                    C(ab7Var2);
                                }
                                rv7.f(this.currentAccount).k(rv7.O1, ab7Var2);
                                return;
                            }
                            if (message8.translatedRichMessage == null || !m.equals(message8.translatedToLanguage)) {
                                rv7.f(this.currentAccount).k(rv7.P1, ab7Var2);
                                final byte b2 = 0;
                                smc smcVar = new smc(this) { // from class: wec
                                    public final /* synthetic */ hfc b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // smc
                                    public final void a(Object obj, Object obj2, Object obj3) {
                                        byte b22 = b2;
                                        long j = B0;
                                        boolean z3 = z2;
                                        ab7 ab7Var5 = ab7Var2;
                                        hfc hfcVar = this.b;
                                        switch (b22) {
                                            case 0:
                                                Integer num = (Integer) obj;
                                                TL_iv.RichMessage richMessage = (TL_iv.RichMessage) obj2;
                                                String str2 = (String) obj3;
                                                if (ab7Var5.f1() != num.intValue()) {
                                                    bg4.d("wtf, asked to translate " + ab7Var5.f1() + " rich message but got " + num + "!");
                                                }
                                                TLRPC.Message message92 = ab7Var5.k;
                                                message92.translatedToLanguage = str2;
                                                message92.translatedText = null;
                                                message92.translatedVoiceTranscription = null;
                                                message92.translatedPoll = null;
                                                message92.translatedRichMessage = richMessage;
                                                if (z3) {
                                                    hfcVar.C(ab7Var5);
                                                }
                                                hfcVar.getMessagesStorage().c2(j, ab7Var5.k);
                                                rv7.f(hfcVar.currentAccount).k(rv7.O1, ab7Var5);
                                                ArrayList arrayList = (ArrayList) hfcVar.n.U.f(j);
                                                if (arrayList != null) {
                                                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                                        ab7 ab7Var6 = (ab7) arrayList.get(i2);
                                                        if (ab7Var6 != null && ab7Var6.f1() == ab7Var5.f1()) {
                                                            TLRPC.Message message10 = ab7Var6.k;
                                                            message10.translatedToLanguage = str2;
                                                            message10.translatedRichMessage = richMessage;
                                                            if (ab7Var6.k6(false)) {
                                                                rv7.f(hfcVar.currentAccount).k(2, 0);
                                                                break;
                                                            }
                                                        }
                                                    }
                                                    break;
                                                }
                                                break;
                                            default:
                                                Integer num2 = (Integer) obj;
                                                efc efcVar3 = (efc) obj2;
                                                String str3 = (String) obj3;
                                                if (ab7Var5.f1() != num2.intValue()) {
                                                    bg4.d("wtf, asked to translate " + ab7Var5.f1() + " poll but got " + num2 + "!");
                                                }
                                                TLRPC.Message message11 = ab7Var5.k;
                                                message11.translatedToLanguage = str3;
                                                message11.translatedText = null;
                                                message11.translatedVoiceTranscription = null;
                                                message11.translatedPoll = efcVar3;
                                                if (z3) {
                                                    hfcVar.C(ab7Var5);
                                                }
                                                hfcVar.getMessagesStorage().c2(j, ab7Var5.k);
                                                rv7.f(hfcVar.currentAccount).k(rv7.O1, ab7Var5);
                                                ArrayList arrayList2 = (ArrayList) hfcVar.n.U.f(j);
                                                if (arrayList2 != null) {
                                                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                                        ab7 ab7Var7 = (ab7) arrayList2.get(i3);
                                                        if (ab7Var7 != null && ab7Var7.f1() == ab7Var5.f1()) {
                                                            TLRPC.Message message12 = ab7Var7.k;
                                                            message12.translatedToLanguage = str3;
                                                            message12.translatedText = null;
                                                            message12.translatedVoiceTranscription = null;
                                                            message12.translatedPoll = efcVar3;
                                                            if (ab7Var7.k6(false)) {
                                                                rv7.f(hfcVar.currentAccount).k(2, 0);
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
                                if (ab7Var2.k == null || ab7Var2.f1() < 0) {
                                    return;
                                }
                                TLRPC.Message message10 = ab7Var2.k;
                                if (message10.rich_message != null) {
                                    long B03 = ab7.B0(message10);
                                    synchronized (this) {
                                        ArrayList arrayList = (ArrayList) this.J.get(Long.valueOf(B03));
                                        if (arrayList == null) {
                                            HashMap hashMap2 = this.J;
                                            Long valueOf = Long.valueOf(B03);
                                            ArrayList arrayList2 = new ArrayList();
                                            hashMap2.put(valueOf, arrayList2);
                                            arrayList = arrayList2;
                                        }
                                        if (arrayList.isEmpty()) {
                                            cfcVar = new cfc();
                                            arrayList.add(cfcVar);
                                        } else {
                                            cfcVar = (cfc) arrayList.get(arrayList.size() - 1);
                                        }
                                        if (cfcVar.b.contains(Integer.valueOf(ab7Var2.f1()))) {
                                            return;
                                        }
                                        if (cfcVar.b.size() + 1 >= 20) {
                                            bm.r(cfcVar.a);
                                            bm.f3(cfcVar.a);
                                            cfcVar = new cfc();
                                            arrayList.add(cfcVar);
                                        }
                                        ifb ifbVar = cfcVar.a;
                                        if (ifbVar != null) {
                                            bm.r(ifbVar);
                                        }
                                        this.y.add(Integer.valueOf(ab7Var2.f1()));
                                        cfcVar.b.add(Integer.valueOf(ab7Var2.f1()));
                                        bg4.b("pending translation +" + ab7Var2.f1() + " rich message");
                                        cfcVar.c.add(smcVar);
                                        cfcVar.d = m;
                                        cfc cfcVar2 = cfcVar;
                                        ifb ifbVar2 = new ifb((Object) this, B03, (Object) cfcVar2, (byte) 9);
                                        cfcVar2.a = ifbVar2;
                                        bm.g3(ifbVar2, cfcVar2.e);
                                        cfcVar2.e /= 2;
                                        return;
                                    }
                                }
                                return;
                            }
                            return;
                        }
                    }
                }
                ab7Var2 = ab7Var;
                if (z) {
                }
            }
        }
    }

    public final void i() {
        synchronized (this) {
            for (ArrayList arrayList : this.F.values()) {
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        dfc dfcVar = (dfc) obj;
                        bm.r(dfcVar.a);
                        if (dfcVar.h != -1) {
                            getConnectionsManager().cancelRequest(dfcVar.h, true);
                            ArrayList arrayList2 = dfcVar.b;
                            int size2 = arrayList2.size();
                            int i2 = 0;
                            while (i2 < size2) {
                                Object obj2 = arrayList2.get(i2);
                                i2++;
                                this.y.remove((Integer) obj2);
                            }
                        }
                    }
                }
            }
            for (ArrayList arrayList3 : this.G.values()) {
                if (arrayList3 != null) {
                    int size3 = arrayList3.size();
                    int i3 = 0;
                    while (i3 < size3) {
                        Object obj3 = arrayList3.get(i3);
                        i3++;
                        dfc dfcVar2 = (dfc) obj3;
                        bm.r(dfcVar2.a);
                        if (dfcVar2.h != -1) {
                            getConnectionsManager().cancelRequest(dfcVar2.h, true);
                            ArrayList arrayList4 = dfcVar2.b;
                            int size4 = arrayList4.size();
                            int i4 = 0;
                            while (i4 < size4) {
                                Object obj4 = arrayList4.get(i4);
                                i4++;
                                this.E.remove((Integer) obj4);
                            }
                        }
                    }
                }
            }
            for (ArrayList arrayList5 : this.I.values()) {
                if (arrayList5 != null) {
                    int size5 = arrayList5.size();
                    int i5 = 0;
                    while (i5 < size5) {
                        Object obj5 = arrayList5.get(i5);
                        i5++;
                        bfc bfcVar = (bfc) obj5;
                        bm.r(bfcVar.a);
                        if (bfcVar.h != -1) {
                            getConnectionsManager().cancelRequest(bfcVar.h, true);
                            ArrayList arrayList6 = bfcVar.b;
                            int size6 = arrayList6.size();
                            int i6 = 0;
                            while (i6 < size6) {
                                Object obj6 = arrayList6.get(i6);
                                i6++;
                                this.y.remove((Integer) obj6);
                            }
                        }
                    }
                }
            }
            for (ArrayList arrayList7 : this.J.values()) {
                if (arrayList7 != null) {
                    int size7 = arrayList7.size();
                    int i7 = 0;
                    while (i7 < size7) {
                        Object obj7 = arrayList7.get(i7);
                        i7++;
                        cfc cfcVar = (cfc) obj7;
                        bm.r(cfcVar.a);
                        if (cfcVar.f != -1) {
                            getConnectionsManager().cancelRequest(cfcVar.f, true);
                            ArrayList arrayList8 = cfcVar.b;
                            int size8 = arrayList8.size();
                            int i8 = 0;
                            while (i8 < size8) {
                                Object obj8 = arrayList8.get(i8);
                                i8++;
                                this.y.remove((Integer) obj8);
                            }
                        }
                    }
                }
            }
        }
        lj7.s1(this.currentAccount).a4.edit().remove("translating_dialog_languages2").remove("hidden_translation_at").apply();
        this.a.clear();
        this.b.clear();
        this.c.clear();
        this.d.clear();
        this.e.clear();
        this.f.clear();
        this.h.clear();
        this.y.clear();
        this.E.clear();
    }

    public final void k(ab7 ab7Var, kr2 kr2Var) {
        TLRPC.Message message = ab7Var.k;
        if (message == null || TextUtils.isEmpty(message.message)) {
            return;
        }
        if (!TextUtils.isEmpty(ab7Var.k.originalLanguage)) {
            kr2Var.a(ab7Var.k.originalLanguage);
            return;
        }
        e31 e31Var = new e31(ab7Var);
        HashSet hashSet = this.M;
        if (hashSet.contains(e31Var)) {
            return;
        }
        hashSet.add(e31Var);
        a3f.b(ab7Var.k.message, new mec(this, ab7Var, e31Var, kr2Var), new mec(this, ab7Var, e31Var, kr2Var), false);
    }

    public final void l(TL_stories.StoryItem storyItem) {
        String str;
        if (storyItem == null || storyItem.detectedLng != null || (str = storyItem.caption) == null || str.length() == 0) {
            return;
        }
        ffc ffcVar = new ffc();
        HashSet hashSet = this.K;
        if (hashSet.contains(ffcVar)) {
            return;
        }
        hashSet.add(ffcVar);
        a3f.b(storyItem.caption, new uec(this, storyItem, ffcVar), new uec(this, storyItem, ffcVar), false);
    }

    public final String m(long j) {
        String str = (String) this.d.get(Long.valueOf(j));
        if (str == null && ((str = xdc.C0()) == null || str.equals((String) this.e.get(Long.valueOf(j))))) {
            str = j();
        }
        return "nb".equals(str) ? "no" : str;
    }

    public final void p(ab7 ab7Var) {
        TLRPC.Message message = ab7Var.k;
        if (message != null) {
            long B0 = ab7.B0(message);
            if (v(B0)) {
                TLRPC.Message message2 = ab7Var.k;
                message2.translatedToLanguage = null;
                message2.translatedText = null;
                message2.translatedVoiceTranscription = null;
                message2.translatedPoll = null;
                message2.summaryText = null;
                message2.translatedSummaryText = null;
                message2.translatedSummaryLanguage = null;
                getMessagesStorage().c2(B0, ab7Var.k);
                bm.f3(new bh2((Object) this, (Object) ab7Var, B0, (byte) 8));
            }
        }
    }

    public final boolean q(long j) {
        TLRPC.Chat M0;
        return t(j) && (M0 = getMessagesController().M0(Long.valueOf(-j))) != null && M0.autotranslation;
    }

    public final boolean r() {
        if (!getMessagesController().M2()) {
            return false;
        }
        Boolean bool = this.r;
        if (bool == null) {
            bool = Boolean.valueOf(this.n.a4.getBoolean("translate_chat_button", true));
            this.r = bool;
        }
        return bool.booleanValue();
    }

    public final boolean s() {
        if (!getMessagesController().N2()) {
            return false;
        }
        Boolean bool = this.s;
        if (bool == null) {
            bool = Boolean.valueOf(this.n.a4.getBoolean("translate_button", lj7.e1().getBoolean("translate_button", false)));
            this.s = bool;
        }
        return bool.booleanValue();
    }

    public final boolean t(long j) {
        return this.b.contains(Long.valueOf(j)) && v(j) && !si3.B(j) && getUserConfig().e() != j;
    }

    public final boolean u() {
        return r() && dlc.h(this.currentAccount).p();
    }

    public final boolean v(long j) {
        if (!r()) {
            return false;
        }
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
        if (dlc.h(this.currentAccount).p()) {
            return true;
        }
        return M0 != null && M0.autotranslation;
    }

    public final boolean w(String str) {
        if (getUserConfig().p()) {
            return ym9.d0().contains(str);
        }
        try {
            return TextUtils.equals(hi6.D0().B.f, str);
        } catch (Exception unused) {
            return false;
        }
    }

    public final boolean z(long j) {
        if (this.h.contains(Long.valueOf(j))) {
            return true;
        }
        TLRPC.ChatFull N0 = getMessagesController().N0(-j);
        if (N0 != null) {
            return N0.translations_disabled;
        }
        TLRPC.UserFull Y1 = getMessagesController().Y1(j);
        if (Y1 != null) {
            return Y1.translations_disabled;
        }
        return false;
    }
}
