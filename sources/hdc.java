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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class hdc extends zg0 {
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
    public final li7 n;
    public Boolean r;
    public Boolean s;
    public final zu4 w;
    public final ArrayList x;
    public final HashSet y;

    public hdc(li7 li7Var) {
        super(li7Var.currentAccount);
        this.a = new LongSparseArray();
        this.b = new HashSet();
        this.c = new HashMap();
        this.d = new HashMap();
        this.e = new HashMap();
        this.f = new HashMap();
        this.h = new HashSet();
        this.w = new zu4(16, 0.75f, true, (byte) 4);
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
        this.n = li7Var;
        am.g3(new hub(this, (byte) 19), 150L);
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
        String str = jh6.D0().B.f;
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
            zcc zccVar = new zcc();
            String str = (String) list.get(i);
            zccVar.a = str;
            if ("no".equals(str)) {
                zccVar.a = "nb";
            }
            zccVar.b = xbc.A0(xbc.F0(zccVar.a, null, null, false));
            zccVar.c = xbc.A0(xbc.N0(zccVar.a, true, Locale.getDefault()));
            if (zccVar.b != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(zccVar.b);
                sb.append(" ");
                String str2 = zccVar.c;
                if (str2 == null) {
                    str2 = "";
                }
                sb.append(str2);
                zccVar.d = sb.toString().toLowerCase();
                arrayList.add(zccVar);
            }
            i++;
        }
        if (Build.VERSION.SDK_INT < 24) {
            Collections.sort(arrayList, Comparator$-CC.comparing(new g10((byte) 16)));
            return arrayList;
        }
        final Collator collator = Collator.getInstance(Locale.getDefault());
        Collections.sort(arrayList, new Comparator() { // from class: occ
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int compare;
                compare = collator.compare(((zcc) obj).b, ((zcc) obj2).b);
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
                linkedHashSet2.add(jh6.D0().B.f);
            } catch (Exception e) {
                lf4.g(e, true);
            }
            try {
                linkedHashSet2.add(Resources.getSystem().getConfiguration().locale.getLanguage());
            } catch (Exception e2) {
                lf4.g(e2, true);
            }
            try {
                linkedHashSet2.addAll(sl9.d0());
            } catch (Exception e3) {
                lf4.g(e3, true);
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
                            if (xbc.F0(locale, null, null, false) != null) {
                                linkedHashSet2.add(locale);
                            }
                        }
                    }
                }
            } catch (Exception e4) {
                lf4.g(e4, true);
            }
            Q = linkedHashSet2;
            linkedHashSet = linkedHashSet2;
        }
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            String str2 = (String) it2.next();
            if (!TextUtils.equals(str2, str) && (!"no".equals(str) || !"nb".equals(str2))) {
                if (!"nb".equals(str) || !"no".equals(str2)) {
                    zcc zccVar = new zcc();
                    zccVar.a = str2;
                    if ("no".equals(str2)) {
                        zccVar.a = "nb";
                    }
                    zccVar.b = xbc.A0(xbc.F0(zccVar.a, null, null, false));
                    zccVar.c = xbc.A0(xbc.N0(zccVar.a, true, Locale.getDefault()));
                    if (zccVar.b != null) {
                        zccVar.d = (zccVar.b + " " + zccVar.c).toLowerCase();
                        arrayList.add(zccVar);
                    }
                }
            }
        }
        return arrayList;
    }

    public static boolean x(ca7 ca7Var) {
        TLRPC.Message message;
        if (ca7Var == null || (message = ca7Var.k) == null || message.summary_from_language == null || ca7Var.P3() || ca7Var.G0 || ca7Var.r4()) {
            return false;
        }
        int i = ca7Var.D;
        return (i == 0 || i == 3 || i == 1 || i == 9 || i == 14 || i == 17) && !TextUtils.isEmpty(ca7Var.k.message) && ca7Var.k.message.length() > 100;
    }

    public static boolean y(ca7 ca7Var) {
        if (ca7Var == null || ca7Var.k == null || ca7Var.P3() || ca7Var.G0 || ca7Var.r4() || (ca7.n1(ca7Var) instanceof TLRPC.TL_messageMediaWidget)) {
            return false;
        }
        int i = ca7Var.D;
        if (i != 0 && i != 3 && i != 1 && i != 2 && i != 5 && i != 9 && i != 14 && i != 17 && i != 36) {
            return false;
        }
        if (TextUtils.isEmpty(ca7Var.k.message) && !(ca7.n1(ca7Var) instanceof TLRPC.TL_messageMediaPoll)) {
            TLRPC.Message message = ca7Var.k;
            if (message.rich_message == null && (!message.voiceTranscriptionOpen || TextUtils.isEmpty(message.voiceTranscription) || !ca7Var.k.voiceTranscriptionFinal)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x006f, code lost:
    
        if (B(ca7.B0(r8.k)) != false) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A(ca7 ca7Var) {
        TLRPC.Message message;
        boolean z = true;
        if (ca7Var != null && (message = ca7Var.k) != null && message.summarizedOpen) {
            return this.H.contains(Integer.valueOf(Objects.hash(Long.valueOf(ca7.B0(message)), Integer.valueOf(ca7Var.f1()), Integer.valueOf(B(ca7.B0(ca7Var.k)) ? 1 : 0))));
        }
        synchronized (this) {
            if (ca7Var != null) {
                TLRPC.Message message2 = ca7Var.k;
                if (message2 != null) {
                    if (((message2.voiceTranscriptionOpen && message2.voiceTranscriptionFinal) ? this.E : this.y).contains(Integer.valueOf(ca7Var.f1()))) {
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

    public final void C(ca7 ca7Var) {
        if (ca7Var == null) {
            return;
        }
        Long valueOf = Long.valueOf(ca7.B0(ca7Var.k));
        HashMap hashMap = this.f;
        HashMap hashMap2 = (HashMap) hashMap.get(valueOf);
        if (hashMap2 == null) {
            Long valueOf2 = Long.valueOf(ca7.B0(ca7Var.k));
            HashMap hashMap3 = new HashMap();
            hashMap.put(valueOf2, hashMap3);
            hashMap2 = hashMap3;
        }
        hashMap2.put(Integer.valueOf(ca7Var.f1()), ca7Var);
    }

    public final void F(ca7 ca7Var, String str, wcc wccVar) {
        hdc hdcVar;
        Throwable th;
        bdc bdcVar;
        if (ca7Var == null || ca7Var.f1() < 0) {
            return;
        }
        long B0 = ca7.B0(ca7Var.k);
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
                            hdcVar = this;
                            throw th;
                        }
                    }
                    if (arrayList.isEmpty()) {
                        bdcVar = new bdc();
                        arrayList.add(bdcVar);
                    } else {
                        bdcVar = (bdc) arrayList.get(arrayList.size() - 1);
                    }
                    if (bdcVar.b.contains(Integer.valueOf(ca7Var.f1()))) {
                        return;
                    }
                    TLRPC.MessageMedia n1 = ca7.n1(ca7Var);
                    if (n1 instanceof TLRPC.TL_messageMediaPoll) {
                        edc a = edc.a((TLRPC.TL_messageMediaPoll) n1);
                        edc edcVar = ca7Var.k.translatedPoll;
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
                            if (bdcVar.g + length >= 25000 || bdcVar.b.size() + 1 >= 20) {
                                am.r(bdcVar.a);
                                am.f3(bdcVar.a);
                                bdcVar = new bdc();
                                arrayList.add(bdcVar);
                            }
                            tdb tdbVar = bdcVar.a;
                            if (tdbVar != null) {
                                am.r(tdbVar);
                            }
                            this.y.add(Integer.valueOf(ca7Var.f1()));
                            bdcVar.b.add(Integer.valueOf(ca7Var.f1()));
                            lf4.b("pending translation +" + ca7Var.f1() + " poll message");
                            bdcVar.c.add(new Pair(a, edcVar));
                            bdcVar.d.add(wccVar);
                            bdcVar.e = str;
                            bdcVar.g = bdcVar.g + length;
                            bdc bdcVar2 = bdcVar;
                            tdb tdbVar2 = new tdb((Object) this, B0, (Object) bdcVar2, (byte) 10);
                            bdcVar2.a = tdbVar2;
                            am.g3(tdbVar2, bdcVar2.f);
                            bdcVar2.f /= 2;
                        } catch (Throwable th3) {
                            hdcVar = this;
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
                hdcVar = this;
                th = th;
                throw th;
            }
        }
    }

    public final void G(ca7 ca7Var, String str, xkc xkcVar) {
        byte b = 0;
        int hash = Objects.hash(Long.valueOf(ca7.B0(ca7Var.k)), Integer.valueOf(ca7Var.f1()), Integer.valueOf(str != null ? 1 : 0));
        Integer valueOf = Integer.valueOf(hash);
        HashSet hashSet = this.H;
        if (hashSet.contains(valueOf)) {
            return;
        }
        hashSet.add(Integer.valueOf(hash));
        TLRPC.TL_messages_summarizeText tL_messages_summarizeText = new TLRPC.TL_messages_summarizeText();
        tL_messages_summarizeText.peer = li7.s1(this.currentAccount).j1(ca7.B0(ca7Var.k));
        tL_messages_summarizeText.id = ca7Var.f1();
        if (str != null) {
            tL_messages_summarizeText.flags |= 1;
            tL_messages_summarizeText.to_lang = E(str);
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequestTyped(tL_messages_summarizeText, new sc(b), new ap1((Object) this, hash, (Object) xkcVar, (byte) 4));
    }

    public final void H(ca7 ca7Var, String str, ycc yccVar) {
        HashMap hashMap;
        HashSet hashSet;
        ddc ddcVar;
        String str2;
        if (ca7Var == null || ca7Var.k == null || ca7Var.f1() < 0) {
            return;
        }
        TLRPC.Message message = ca7Var.k;
        int i = 0;
        boolean z = message.voiceTranscription != null && message.voiceTranscriptionFinal && message.voiceTranscriptionOpen;
        long B0 = ca7.B0(message);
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
        TLRPC.Message message2 = ca7Var.k;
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
                ddcVar = new ddc();
                arrayList.add(ddcVar);
            } else {
                ddcVar = (ddc) arrayList.get(arrayList.size() - 1);
            }
            if (ddcVar.b.contains(Integer.valueOf(ca7Var.f1()))) {
                return;
            }
            TLRPC.Message message3 = ca7Var.k;
            if (z) {
                String str4 = message3.voiceTranscription;
                if (str4 != null) {
                    i = str4.length();
                }
            } else if (message3 == null || (str2 = message3.message) == null) {
                CharSequence charSequence = ca7Var.z;
                if (charSequence != null) {
                    i = charSequence.length();
                } else {
                    CharSequence charSequence2 = ca7Var.v;
                    if (charSequence2 != null) {
                        i = charSequence2.length();
                    }
                }
            } else {
                i = str2.length();
            }
            if (ddcVar.g + i >= 25000 || ddcVar.b.size() + 1 >= 20) {
                am.r(ddcVar.a);
                am.f3(ddcVar.a);
                ddcVar = new ddc();
                arrayList.add(ddcVar);
            }
            ddc ddcVar2 = ddcVar;
            du0 du0Var = ddcVar2.a;
            if (du0Var != null) {
                am.r(du0Var);
            }
            hashSet2.add(Integer.valueOf(ca7Var.f1()));
            ddcVar2.b.add(Integer.valueOf(ca7Var.f1()));
            lf4.b("pending translation +" + ca7Var.f1() + " message");
            ddcVar2.c.add(tL_textWithEntities);
            ddcVar2.d.add(yccVar);
            ddcVar2.e = str;
            ddcVar2.g += i;
            du0 du0Var2 = new du0((Object) this, (Object) hashMap2, B0, (Object) ddcVar2, z, (Object) hashSet2, (byte) 11);
            ddcVar2.a = du0Var2;
            am.g3(du0Var2, ddcVar2.f);
            ddcVar2.f /= 2;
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
                lf4.g(e, true);
            }
        }
        li7.s1(this.currentAccount).a4.edit().putString("translating_dialog_languages2", sb.toString()).putStringSet("hidden_translation_at", hashSet).apply();
    }

    public final void J(long j, String str) {
        hdc hdcVar;
        long j2;
        String str2;
        Boolean bool;
        if (TextUtils.equals(m(j), str)) {
            return;
        }
        if (B(j)) {
            hdcVar = this;
            j2 = j;
            str2 = str;
            am.g3(new sg2((Object) hdcVar, j2, (Object) str2, (byte) 9), 150L);
        } else {
            hdcVar = this;
            j2 = j;
            str2 = str;
            synchronized (hdcVar) {
                hdcVar.d.put(Long.valueOf(j2), str2);
            }
        }
        hdcVar.c(j2);
        synchronized (hdcVar) {
            LongSparseArray longSparseArray = hdcVar.a;
            bool = Boolean.FALSE;
            longSparseArray.put(j2, bool);
        }
        ru7.f(hdcVar.currentAccount).k(ru7.R1, Long.valueOf(j2), bool);
        xbc.K0(str2);
    }

    public final void K(long j, boolean z, boolean z2) {
        TLRPC.TL_messages_togglePeerTranslations tL_messages_togglePeerTranslations = new TLRPC.TL_messages_togglePeerTranslations();
        tL_messages_togglePeerTranslations.peer = getMessagesController().j1(j);
        tL_messages_togglePeerTranslations.disabled = z;
        getConnectionsManager().sendRequest(tL_messages_togglePeerTranslations, null);
        TLRPC.ChatFull N0 = getMessagesController().N0(-j);
        if (N0 != null) {
            N0.translations_disabled = z;
            getMessagesStorage().Q1(N0, true);
        }
        TLRPC.UserFull Y1 = getMessagesController().Y1(j);
        if (Y1 != null) {
            Y1.translations_disabled = z;
            getMessagesStorage().m2(Y1, true);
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
        ru7.f(this.currentAccount).k(ru7.R1, Long.valueOf(j), Boolean.valueOf(B(j)));
    }

    public final boolean L(long j, boolean z) {
        boolean B = B(j);
        int i = ru7.R1;
        boolean z2 = true;
        LongSparseArray longSparseArray = this.a;
        if (z) {
            if (!B) {
                Boolean bool = Boolean.TRUE;
                longSparseArray.put(j, bool);
                ru7.f(this.currentAccount).k(i, Long.valueOf(j), bool);
            }
            z2 = false;
        } else {
            if (B) {
                Boolean bool2 = Boolean.FALSE;
                longSparseArray.put(j, bool2);
                ru7.f(this.currentAccount).k(i, Long.valueOf(j), bool2);
                c(j);
            }
            z2 = false;
        }
        I();
        return z2;
    }

    public final void M(ca7 ca7Var, ai8 ai8Var) {
        if (ca7Var == null || ca7Var.k == null) {
            return;
        }
        e31 e31Var = new e31(ca7Var);
        String C0 = xbc.C0();
        TLRPC.Message message = ca7Var.k;
        if (message.translatedText != null && TextUtils.equals(message.translatedToLanguage, C0)) {
            ai8Var.run();
            return;
        }
        HashSet hashSet = this.N;
        if (hashSet.contains(e31Var)) {
            ai8Var.run();
            return;
        }
        hashSet.add(e31Var);
        TLRPC.TL_messages_translateText tL_messages_translateText = new TLRPC.TL_messages_translateText();
        tL_messages_translateText.flags |= 2;
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        TLRPC.Message message2 = ca7Var.k;
        tL_textWithEntities.text = message2.message;
        ArrayList<TLRPC.MessageEntity> arrayList = message2.entities;
        tL_textWithEntities.entities = arrayList;
        if (arrayList == null) {
            tL_textWithEntities.entities = new ArrayList<>();
        }
        tL_messages_translateText.text.add(tL_textWithEntities);
        tL_messages_translateText.to_lang = E(C0);
        getConnectionsManager().sendRequest(tL_messages_translateText, new lf7(this, ca7Var, C0, e31Var, ai8Var, System.currentTimeMillis(), tL_textWithEntities));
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
                ru7.f(this.currentAccount).k(ru7.R1, Long.valueOf(j), Boolean.valueOf(B(j)));
            }
        }
    }

    public final boolean a(TLRPC.Message message) {
        if (message != null && message.id > 0) {
            synchronized (this.w) {
                if (this.w.isEmpty()) {
                    return false;
                }
                adc adcVar = (adc) this.w.get(ca7.B0(message) + "_" + message.id);
                StringBuilder sb = new StringBuilder("apply ");
                sb.append(ca7.B0(message));
                sb.append("_");
                sb.append(message.id);
                sb.append(" found=");
                sb.append(adcVar != null);
                sb.append(" edit=");
                sb.append(message.edit_date);
                sb.append("/");
                sb.append(adcVar == null ? 0 : adcVar.a);
                sb.append(" has=");
                sb.append(message.translatedText != null);
                sb.append(" tlang=");
                sb.append(message.translatedToLanguage);
                sb.append(" chatTo=");
                sb.append(m(ca7.B0(message)));
                sb.append(" translating=");
                sb.append(B(ca7.B0(message)));
                Log.d("NEWSTR", sb.toString());
                if (adcVar != null && adcVar.a == message.edit_date && ((message.translatedText == null || !adcVar.c.equals(message.translatedToLanguage)) && adcVar.c.equals(m(ca7.B0(message))))) {
                    message.translatedText = adcVar.d;
                    message.translatedToLanguage = adcVar.c;
                    message.translatedPoll = null;
                    if (message.originalLanguage == null) {
                        message.originalLanguage = adcVar.b;
                    }
                    getMessagesStorage().a2(ca7.B0(message), message);
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        if (android.text.TextUtils.equals(r0.translatedToLanguage, xbc.C0()) != false) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(ca7 ca7Var, String str) {
        String str2;
        TLRPC.Message message = ca7Var.k;
        if (message != null && (str2 = message.originalLanguage) != null) {
            str = str2;
        }
        if (message == null || TextUtils.isEmpty(message.message)) {
            return false;
        }
        if (str == null) {
            TLRPC.Message message2 = ca7Var.k;
            if (message2.translatedText != null) {
            }
        }
        if (str == null || w(ca7Var.k.originalLanguage)) {
            return false;
        }
        return !ca7Var.L2;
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
                    ddc ddcVar = (ddc) obj;
                    am.r(ddcVar.a);
                    if (ddcVar.h != -1) {
                        getConnectionsManager().cancelRequest(ddcVar.h, true);
                        ArrayList arrayList2 = ddcVar.b;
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
                    ddc ddcVar2 = (ddc) obj3;
                    am.r(ddcVar2.a);
                    if (ddcVar2.h != -1) {
                        getConnectionsManager().cancelRequest(ddcVar2.h, true);
                        ArrayList arrayList4 = ddcVar2.b;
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
                    bdc bdcVar = (bdc) obj5;
                    am.r(bdcVar.a);
                    if (bdcVar.h != -1) {
                        getConnectionsManager().cancelRequest(bdcVar.h, true);
                        ArrayList arrayList6 = bdcVar.b;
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
                    cdc cdcVar = (cdc) obj7;
                    am.r(cdcVar.a);
                    if (cdcVar.f != -1) {
                        getConnectionsManager().cancelRequest(cdcVar.f, true);
                        ArrayList arrayList8 = cdcVar.b;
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
            getMessagesStorage().a.b(new qcc(this, j, (byte) 1));
        }
    }

    public final void f(ca7 ca7Var) {
        TLRPC.Message message;
        String str;
        String str2;
        if (ca7Var == null || (message = ca7Var.k) == null) {
            return;
        }
        long B0 = ca7.B0(message);
        Long valueOf = Long.valueOf(B0);
        HashMap hashMap = this.c;
        gdc gdcVar = (gdc) hashMap.get(valueOf);
        if (gdcVar == null) {
            Long valueOf2 = Long.valueOf(B0);
            gdc gdcVar2 = new gdc();
            gdcVar2.a = new HashSet();
            gdcVar2.b = new HashSet();
            gdcVar2.c = new HashSet();
            hashMap.put(valueOf2, gdcVar2);
            gdcVar = gdcVar2;
        }
        HashSet hashSet = gdcVar.c;
        HashSet hashSet2 = gdcVar.a;
        HashSet hashSet3 = gdcVar.b;
        byte b = 0;
        boolean z = y(ca7Var) && ((str2 = ca7Var.k.originalLanguage) == null || "und".equals(str2));
        boolean z2 = (!y(ca7Var) || (str = ca7Var.k.originalLanguage) == null || "und".equals(str) || w(ca7Var.k.originalLanguage)) ? false : true;
        if (z) {
            hashSet3.add(Integer.valueOf(ca7Var.f1()));
        } else {
            (z2 ? hashSet2 : hashSet).add(Integer.valueOf(ca7Var.f1()));
        }
        if (!z) {
            this.e.put(Long.valueOf(B0), ca7Var.k.originalLanguage);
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
                am.g3(new qcc(this, B0, b), 450L);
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
                ru7.f(this.currentAccount).k(ru7.R1, l2, Boolean.FALSE);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v24, types: [ycc] */
    /* JADX WARN: Type inference failed for: r0v25, types: [wcc] */
    public final void h(ca7 ca7Var, boolean z, final boolean z2) {
        TLRPC.Message message;
        final ca7 ca7Var2;
        edc edcVar;
        cdc cdcVar;
        edc edcVar2;
        ca7 ca7Var3;
        if (ca7Var == null || (message = ca7Var.k) == null) {
            return;
        }
        final long B0 = ca7.B0(message);
        r7 = null;
        r7 = null;
        String str = null;
        if (z) {
            TLRPC.Message message2 = ca7Var.k;
            if (message2.summarizedOpen && message2.summaryText == null && !B(ca7.B0(message2))) {
                vcc vccVar = new vcc((Object) this, (Object) ca7Var, B0, (byte) 0);
                B0 = B0;
                G(ca7Var, null, vccVar);
            }
        }
        if (v(B0)) {
            if (!z2 && (ca7Var3 = ca7Var.C) != null) {
                h(ca7Var3, z, true);
            }
            if (y(ca7Var)) {
                if (!B(B0)) {
                    TLRPC.Message message3 = ca7Var.k;
                    if (message3 != null) {
                        if (!TextUtils.isEmpty(message3.message)) {
                            str = ca7Var.k.message;
                        } else if (ca7Var.D == 36 && !TextUtils.isEmpty(ca7Var.v)) {
                            str = ca7Var.v.toString();
                        }
                    }
                    if (!y(ca7Var) || ca7Var.k == null || TextUtils.isEmpty(str)) {
                        return;
                    }
                    TLRPC.Message message4 = ca7Var.k;
                    if (message4.originalLanguage != null) {
                        f(ca7Var);
                        return;
                    }
                    long B02 = ca7.B0(message4);
                    int hash = Objects.hash(Long.valueOf(ca7.B0(ca7Var.k)), Integer.valueOf(ca7Var.f1()));
                    if (t(B02) || this.x.contains(Integer.valueOf(hash))) {
                        return;
                    }
                    this.x.add(Integer.valueOf(hash));
                    Utilities.d.b(new ncc(this, str, ca7Var, B02, hash, (byte) 0));
                    return;
                }
                if (z(B0)) {
                    return;
                }
                String m = m(B0);
                if (!z2 && ca7Var.D != 36) {
                    TLRPC.Message message5 = ca7Var.k;
                    if ((((message5.voiceTranscriptionOpen && message5.voiceTranscriptionFinal) ? message5.translatedVoiceTranscription : message5.translatedText) == null && message5.translatedPoll == null) || (((edcVar2 = message5.translatedPoll) != null && !edc.b(ca7Var, edcVar2)) || !m.equals(ca7Var.k.translatedToLanguage))) {
                        int f1 = ca7Var.f1();
                        HashMap hashMap = (HashMap) this.f.get(Long.valueOf(B0));
                        ca7 ca7Var4 = hashMap != null ? (ca7) hashMap.get(Integer.valueOf(f1)) : null;
                        if (ca7Var4 != null) {
                            TLRPC.Message message6 = ca7Var.k;
                            TLRPC.Message message7 = ca7Var4.k;
                            message6.translatedToLanguage = message7.translatedToLanguage;
                            message6.translatedText = message7.translatedText;
                            message6.translatedPoll = message7.translatedPoll;
                            ca7Var2 = ca7Var4;
                            if (z || !B(B0)) {
                            }
                            int i = ca7Var2.D;
                            TLRPC.Message message8 = ca7Var2.k;
                            if (i != 36) {
                                if (message8.summarizedOpen) {
                                    if (message8.translatedSummaryText == null || !m.equals(message8.translatedSummaryLanguage)) {
                                        G(ca7Var2, m, new xcc((Object) this, (Object) ca7Var2, (Object) m, B0, (byte) 0));
                                        return;
                                    }
                                    return;
                                }
                                if (!(((message8.voiceTranscriptionOpen && message8.voiceTranscriptionFinal) ? message8.translatedVoiceTranscription : message8.translatedText) == null && message8.translatedPoll == null) && (((edcVar = message8.translatedPoll) == null || edc.b(ca7Var2, edcVar)) && m.equals(ca7Var2.k.translatedToLanguage))) {
                                    if (z2) {
                                        C(ca7Var2);
                                        return;
                                    }
                                    return;
                                }
                                ru7.f(this.currentAccount).k(ru7.P1, ca7Var2);
                                if (ca7.n1(ca7Var2) instanceof TLRPC.TL_messageMediaPoll) {
                                    final byte b = 1;
                                    F(ca7Var2, m, new skc(this) { // from class: wcc
                                        public final /* synthetic */ hdc b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // skc
                                        public final void a(Object obj, Object obj2, Object obj3) {
                                            byte b2 = b;
                                            long j = B0;
                                            boolean z3 = z2;
                                            ca7 ca7Var5 = ca7Var2;
                                            hdc hdcVar = this.b;
                                            switch (b2) {
                                                case 0:
                                                    Integer num = (Integer) obj;
                                                    TL_iv.RichMessage richMessage = (TL_iv.RichMessage) obj2;
                                                    String str2 = (String) obj3;
                                                    if (ca7Var5.f1() != num.intValue()) {
                                                        lf4.d("wtf, asked to translate " + ca7Var5.f1() + " rich message but got " + num + "!");
                                                    }
                                                    TLRPC.Message message9 = ca7Var5.k;
                                                    message9.translatedToLanguage = str2;
                                                    message9.translatedText = null;
                                                    message9.translatedVoiceTranscription = null;
                                                    message9.translatedPoll = null;
                                                    message9.translatedRichMessage = richMessage;
                                                    if (z3) {
                                                        hdcVar.C(ca7Var5);
                                                    }
                                                    hdcVar.getMessagesStorage().a2(j, ca7Var5.k);
                                                    ru7.f(hdcVar.currentAccount).k(ru7.O1, ca7Var5);
                                                    ArrayList arrayList = (ArrayList) hdcVar.n.U.f(j);
                                                    if (arrayList != null) {
                                                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                                            ca7 ca7Var6 = (ca7) arrayList.get(i2);
                                                            if (ca7Var6 != null && ca7Var6.f1() == ca7Var5.f1()) {
                                                                TLRPC.Message message10 = ca7Var6.k;
                                                                message10.translatedToLanguage = str2;
                                                                message10.translatedRichMessage = richMessage;
                                                                if (ca7Var6.i6(false)) {
                                                                    ru7.f(hdcVar.currentAccount).k(2, 0);
                                                                    break;
                                                                }
                                                            }
                                                        }
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    Integer num2 = (Integer) obj;
                                                    edc edcVar3 = (edc) obj2;
                                                    String str3 = (String) obj3;
                                                    if (ca7Var5.f1() != num2.intValue()) {
                                                        lf4.d("wtf, asked to translate " + ca7Var5.f1() + " poll but got " + num2 + "!");
                                                    }
                                                    TLRPC.Message message11 = ca7Var5.k;
                                                    message11.translatedToLanguage = str3;
                                                    message11.translatedText = null;
                                                    message11.translatedVoiceTranscription = null;
                                                    message11.translatedPoll = edcVar3;
                                                    if (z3) {
                                                        hdcVar.C(ca7Var5);
                                                    }
                                                    hdcVar.getMessagesStorage().a2(j, ca7Var5.k);
                                                    ru7.f(hdcVar.currentAccount).k(ru7.O1, ca7Var5);
                                                    ArrayList arrayList2 = (ArrayList) hdcVar.n.U.f(j);
                                                    if (arrayList2 != null) {
                                                        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                                            ca7 ca7Var7 = (ca7) arrayList2.get(i3);
                                                            if (ca7Var7 != null && ca7Var7.f1() == ca7Var5.f1()) {
                                                                TLRPC.Message message12 = ca7Var7.k;
                                                                message12.translatedToLanguage = str3;
                                                                message12.translatedText = null;
                                                                message12.translatedVoiceTranscription = null;
                                                                message12.translatedPoll = edcVar3;
                                                                if (ca7Var7.i6(false)) {
                                                                    ru7.f(hdcVar.currentAccount).k(2, 0);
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
                                TLRPC.Message message9 = ca7Var2.k;
                                if ((message9.voiceTranscriptionOpen && message9.voiceTranscriptionFinal) || !a(message9)) {
                                    H(ca7Var2, m, new ukc() { // from class: ycc
                                        @Override // ukc
                                        public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
                                            Boolean bool = (Boolean) obj;
                                            Integer num = (Integer) obj2;
                                            TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj3;
                                            String str2 = (String) obj4;
                                            ca7 ca7Var5 = ca7Var2;
                                            if (ca7Var5.f1() != num.intValue()) {
                                                lf4.d("wtf, asked to translate " + ca7Var5.f1() + " but got " + num + "!");
                                            }
                                            ca7Var5.k.translatedToLanguage = str2;
                                            boolean booleanValue = bool.booleanValue();
                                            TLRPC.Message message10 = ca7Var5.k;
                                            if (booleanValue) {
                                                message10.translatedVoiceTranscription = tL_textWithEntities;
                                            } else {
                                                message10.translatedText = tL_textWithEntities;
                                            }
                                            message10.translatedPoll = null;
                                            hdc hdcVar = hdc.this;
                                            if (z2) {
                                                hdcVar.C(ca7Var5);
                                            }
                                            zk7 messagesStorage = hdcVar.getMessagesStorage();
                                            TLRPC.Message message11 = ca7Var5.k;
                                            long j = B0;
                                            messagesStorage.a2(j, message11);
                                            ru7.f(hdcVar.currentAccount).k(ru7.O1, ca7Var5);
                                            ArrayList arrayList = (ArrayList) hdcVar.n.U.f(j);
                                            if (arrayList != null) {
                                                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                                    ca7 ca7Var6 = (ca7) arrayList.get(i2);
                                                    if (ca7Var6 != null && ca7Var6.f1() == ca7Var5.f1()) {
                                                        ca7Var6.k.translatedToLanguage = str2;
                                                        boolean booleanValue2 = bool.booleanValue();
                                                        TLRPC.Message message12 = ca7Var6.k;
                                                        if (booleanValue2) {
                                                            message12.translatedVoiceTranscription = tL_textWithEntities;
                                                        } else {
                                                            message12.translatedText = tL_textWithEntities;
                                                        }
                                                        message12.translatedPoll = null;
                                                        if (ca7Var6.i6(false)) {
                                                            ru7.f(hdcVar.currentAccount).k(2, 0);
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
                                    C(ca7Var2);
                                }
                                ru7.f(this.currentAccount).k(ru7.O1, ca7Var2);
                                return;
                            }
                            if (message8.translatedRichMessage == null || !m.equals(message8.translatedToLanguage)) {
                                ru7.f(this.currentAccount).k(ru7.P1, ca7Var2);
                                final byte b2 = 0;
                                skc skcVar = new skc(this) { // from class: wcc
                                    public final /* synthetic */ hdc b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // skc
                                    public final void a(Object obj, Object obj2, Object obj3) {
                                        byte b22 = b2;
                                        long j = B0;
                                        boolean z3 = z2;
                                        ca7 ca7Var5 = ca7Var2;
                                        hdc hdcVar = this.b;
                                        switch (b22) {
                                            case 0:
                                                Integer num = (Integer) obj;
                                                TL_iv.RichMessage richMessage = (TL_iv.RichMessage) obj2;
                                                String str2 = (String) obj3;
                                                if (ca7Var5.f1() != num.intValue()) {
                                                    lf4.d("wtf, asked to translate " + ca7Var5.f1() + " rich message but got " + num + "!");
                                                }
                                                TLRPC.Message message92 = ca7Var5.k;
                                                message92.translatedToLanguage = str2;
                                                message92.translatedText = null;
                                                message92.translatedVoiceTranscription = null;
                                                message92.translatedPoll = null;
                                                message92.translatedRichMessage = richMessage;
                                                if (z3) {
                                                    hdcVar.C(ca7Var5);
                                                }
                                                hdcVar.getMessagesStorage().a2(j, ca7Var5.k);
                                                ru7.f(hdcVar.currentAccount).k(ru7.O1, ca7Var5);
                                                ArrayList arrayList = (ArrayList) hdcVar.n.U.f(j);
                                                if (arrayList != null) {
                                                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                                        ca7 ca7Var6 = (ca7) arrayList.get(i2);
                                                        if (ca7Var6 != null && ca7Var6.f1() == ca7Var5.f1()) {
                                                            TLRPC.Message message10 = ca7Var6.k;
                                                            message10.translatedToLanguage = str2;
                                                            message10.translatedRichMessage = richMessage;
                                                            if (ca7Var6.i6(false)) {
                                                                ru7.f(hdcVar.currentAccount).k(2, 0);
                                                                break;
                                                            }
                                                        }
                                                    }
                                                    break;
                                                }
                                                break;
                                            default:
                                                Integer num2 = (Integer) obj;
                                                edc edcVar3 = (edc) obj2;
                                                String str3 = (String) obj3;
                                                if (ca7Var5.f1() != num2.intValue()) {
                                                    lf4.d("wtf, asked to translate " + ca7Var5.f1() + " poll but got " + num2 + "!");
                                                }
                                                TLRPC.Message message11 = ca7Var5.k;
                                                message11.translatedToLanguage = str3;
                                                message11.translatedText = null;
                                                message11.translatedVoiceTranscription = null;
                                                message11.translatedPoll = edcVar3;
                                                if (z3) {
                                                    hdcVar.C(ca7Var5);
                                                }
                                                hdcVar.getMessagesStorage().a2(j, ca7Var5.k);
                                                ru7.f(hdcVar.currentAccount).k(ru7.O1, ca7Var5);
                                                ArrayList arrayList2 = (ArrayList) hdcVar.n.U.f(j);
                                                if (arrayList2 != null) {
                                                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                                        ca7 ca7Var7 = (ca7) arrayList2.get(i3);
                                                        if (ca7Var7 != null && ca7Var7.f1() == ca7Var5.f1()) {
                                                            TLRPC.Message message12 = ca7Var7.k;
                                                            message12.translatedToLanguage = str3;
                                                            message12.translatedText = null;
                                                            message12.translatedVoiceTranscription = null;
                                                            message12.translatedPoll = edcVar3;
                                                            if (ca7Var7.i6(false)) {
                                                                ru7.f(hdcVar.currentAccount).k(2, 0);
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
                                if (ca7Var2.k == null || ca7Var2.f1() < 0) {
                                    return;
                                }
                                TLRPC.Message message10 = ca7Var2.k;
                                if (message10.rich_message != null) {
                                    long B03 = ca7.B0(message10);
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
                                            cdcVar = new cdc();
                                            arrayList.add(cdcVar);
                                        } else {
                                            cdcVar = (cdc) arrayList.get(arrayList.size() - 1);
                                        }
                                        if (cdcVar.b.contains(Integer.valueOf(ca7Var2.f1()))) {
                                            return;
                                        }
                                        if (cdcVar.b.size() + 1 >= 20) {
                                            am.r(cdcVar.a);
                                            am.f3(cdcVar.a);
                                            cdcVar = new cdc();
                                            arrayList.add(cdcVar);
                                        }
                                        tdb tdbVar = cdcVar.a;
                                        if (tdbVar != null) {
                                            am.r(tdbVar);
                                        }
                                        this.y.add(Integer.valueOf(ca7Var2.f1()));
                                        cdcVar.b.add(Integer.valueOf(ca7Var2.f1()));
                                        lf4.b("pending translation +" + ca7Var2.f1() + " rich message");
                                        cdcVar.c.add(skcVar);
                                        cdcVar.d = m;
                                        cdc cdcVar2 = cdcVar;
                                        tdb tdbVar2 = new tdb((Object) this, B03, (Object) cdcVar2, (byte) 9);
                                        cdcVar2.a = tdbVar2;
                                        am.g3(tdbVar2, cdcVar2.e);
                                        cdcVar2.e /= 2;
                                        return;
                                    }
                                }
                                return;
                            }
                            return;
                        }
                    }
                }
                ca7Var2 = ca7Var;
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
                        ddc ddcVar = (ddc) obj;
                        am.r(ddcVar.a);
                        if (ddcVar.h != -1) {
                            getConnectionsManager().cancelRequest(ddcVar.h, true);
                            ArrayList arrayList2 = ddcVar.b;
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
                        ddc ddcVar2 = (ddc) obj3;
                        am.r(ddcVar2.a);
                        if (ddcVar2.h != -1) {
                            getConnectionsManager().cancelRequest(ddcVar2.h, true);
                            ArrayList arrayList4 = ddcVar2.b;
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
                        bdc bdcVar = (bdc) obj5;
                        am.r(bdcVar.a);
                        if (bdcVar.h != -1) {
                            getConnectionsManager().cancelRequest(bdcVar.h, true);
                            ArrayList arrayList6 = bdcVar.b;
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
                        cdc cdcVar = (cdc) obj7;
                        am.r(cdcVar.a);
                        if (cdcVar.f != -1) {
                            getConnectionsManager().cancelRequest(cdcVar.f, true);
                            ArrayList arrayList8 = cdcVar.b;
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
        li7.s1(this.currentAccount).a4.edit().remove("translating_dialog_languages2").remove("hidden_translation_at").apply();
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

    public final void k(ca7 ca7Var, yq2 yq2Var) {
        TLRPC.Message message = ca7Var.k;
        if (message == null || TextUtils.isEmpty(message.message)) {
            return;
        }
        if (!TextUtils.isEmpty(ca7Var.k.originalLanguage)) {
            yq2Var.a(ca7Var.k.originalLanguage);
            return;
        }
        e31 e31Var = new e31(ca7Var);
        HashSet hashSet = this.M;
        if (hashSet.contains(e31Var)) {
            return;
        }
        hashSet.add(e31Var);
        q0f.b(ca7Var.k.message, new mcc(this, ca7Var, e31Var, yq2Var), new mcc(this, ca7Var, e31Var, yq2Var), false);
    }

    public final void l(TL_stories.StoryItem storyItem) {
        String str;
        if (storyItem == null || storyItem.detectedLng != null || (str = storyItem.caption) == null || str.length() == 0) {
            return;
        }
        fdc fdcVar = new fdc();
        HashSet hashSet = this.K;
        if (hashSet.contains(fdcVar)) {
            return;
        }
        hashSet.add(fdcVar);
        q0f.b(storyItem.caption, new ucc(this, storyItem, fdcVar), new ucc(this, storyItem, fdcVar), false);
    }

    public final String m(long j) {
        String str = (String) this.d.get(Long.valueOf(j));
        if (str == null && ((str = xbc.C0()) == null || str.equals((String) this.e.get(Long.valueOf(j))))) {
            str = j();
        }
        return "nb".equals(str) ? "no" : str;
    }

    public final void p(ca7 ca7Var) {
        TLRPC.Message message = ca7Var.k;
        if (message != null) {
            long B0 = ca7.B0(message);
            if (v(B0)) {
                TLRPC.Message message2 = ca7Var.k;
                message2.translatedToLanguage = null;
                message2.translatedText = null;
                message2.translatedVoiceTranscription = null;
                message2.translatedPoll = null;
                message2.summaryText = null;
                message2.translatedSummaryText = null;
                message2.translatedSummaryLanguage = null;
                getMessagesStorage().a2(B0, ca7Var.k);
                am.f3(new sg2((Object) this, (Object) ca7Var, B0, (byte) 8));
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
            bool = Boolean.valueOf(this.n.a4.getBoolean("translate_button", li7.e1().getBoolean("translate_button", false)));
            this.s = bool;
        }
        return bool.booleanValue();
    }

    public final boolean t(long j) {
        return this.b.contains(Long.valueOf(j)) && v(j) && !fi3.B(j) && getUserConfig().e() != j;
    }

    public final boolean u() {
        return r() && djc.h(this.currentAccount).p();
    }

    public final boolean v(long j) {
        if (!r()) {
            return false;
        }
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
        if (djc.h(this.currentAccount).p()) {
            return true;
        }
        return M0 != null && M0.autotranslation;
    }

    public final boolean w(String str) {
        if (getUserConfig().p()) {
            return sl9.d0().contains(str);
        }
        try {
            return TextUtils.equals(jh6.D0().B.f, str);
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
