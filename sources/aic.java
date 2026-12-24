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
import org.telegram.tlgen.TLMethod_messages_summarizeText;
import org.telegram.tlgen.TLMethod_messages_togglePeerTranslations;
import org.telegram.tlgen.TLMethod_messages_translateText;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class aic extends zg0 {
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
    public final pk7 n;
    public Boolean r;
    public Boolean s;
    public final xv4 w;
    public final ArrayList x;
    public final HashSet y;

    public aic(pk7 pk7Var) {
        super(pk7Var.currentAccount);
        this.a = new LongSparseArray();
        this.b = new HashSet();
        this.c = new HashMap();
        this.d = new HashMap();
        this.e = new HashMap();
        this.f = new HashMap();
        this.h = new HashSet();
        this.w = new xv4(16, 0.75f, true, (byte) 4);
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
        this.n = pk7Var;
        bm.h3(new eyb(this, (byte) 20), 150L);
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
        String str = wi6.D0().B.f;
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
            shc shcVar = new shc();
            String str = (String) list.get(i);
            shcVar.a = str;
            if ("no".equals(str)) {
                shcVar.a = "nb";
            }
            shcVar.b = qgc.B0(qgc.G0(shcVar.a, null, null));
            shcVar.c = qgc.B0(qgc.O0(shcVar.a, true));
            if (shcVar.b != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(shcVar.b);
                sb.append(" ");
                String str2 = shcVar.c;
                if (str2 == null) {
                    str2 = "";
                }
                sb.append(str2);
                shcVar.d = sb.toString().toLowerCase();
                arrayList.add(shcVar);
            }
            i++;
        }
        if (Build.VERSION.SDK_INT < 24) {
            Collections.sort(arrayList, Comparator$-CC.comparing(new h10((byte) 16)));
            return arrayList;
        }
        final Collator collator = Collator.getInstance(Locale.getDefault());
        Collections.sort(arrayList, new Comparator() { // from class: hhc
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int compare;
                compare = collator.compare(((shc) obj).b, ((shc) obj2).b);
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
                linkedHashSet2.add(wi6.D0().B.f);
            } catch (Exception e) {
                zf4.g(e, true);
            }
            try {
                linkedHashSet2.add(Resources.getSystem().getConfiguration().locale.getLanguage());
            } catch (Exception e2) {
                zf4.g(e2, true);
            }
            try {
                linkedHashSet2.addAll(yo9.c0());
            } catch (Exception e3) {
                zf4.g(e3, true);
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
                            if (qgc.G0(locale, null, null) != null) {
                                linkedHashSet2.add(locale);
                            }
                        }
                    }
                }
            } catch (Exception e4) {
                zf4.g(e4, true);
            }
            Q = linkedHashSet2;
            linkedHashSet = linkedHashSet2;
        }
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            String str2 = (String) it2.next();
            if (!TextUtils.equals(str2, str) && (!"no".equals(str) || !"nb".equals(str2))) {
                if (!"nb".equals(str) || !"no".equals(str2)) {
                    shc shcVar = new shc();
                    shcVar.a = str2;
                    if ("no".equals(str2)) {
                        shcVar.a = "nb";
                    }
                    shcVar.b = qgc.B0(qgc.G0(shcVar.a, null, null));
                    shcVar.c = qgc.B0(qgc.O0(shcVar.a, true));
                    if (shcVar.b != null) {
                        shcVar.d = (shcVar.b + " " + shcVar.c).toLowerCase();
                        arrayList.add(shcVar);
                    }
                }
            }
        }
        return arrayList;
    }

    public static boolean x(fc7 fc7Var) {
        TLRPC.Message message = fc7Var.k;
        if (message == null || message.summary_from_language == null || fc7Var.Y3() || fc7Var.G0 || fc7Var.A4()) {
            return false;
        }
        int i = fc7Var.D;
        return (i == 0 || i == 3 || i == 1 || i == 9 || i == 14 || i == 17) && !TextUtils.isEmpty(fc7Var.k.message) && fc7Var.k.message.length() > 100;
    }

    public static boolean y(fc7 fc7Var) {
        if (fc7Var == null || fc7Var.k == null || fc7Var.Y3() || fc7Var.G0 || fc7Var.A4() || (fc7.q1(fc7Var) instanceof TLRPC.TL_messageMediaWidget)) {
            return false;
        }
        int i = fc7Var.D;
        if (i != 0 && i != 3 && i != 1 && i != 2 && i != 5 && i != 9 && i != 14 && i != 17 && i != 36) {
            return false;
        }
        if (TextUtils.isEmpty(fc7Var.k.message) && !(fc7.q1(fc7Var) instanceof TLRPC.TL_messageMediaPoll)) {
            TLRPC.Message message = fc7Var.k;
            if (message.rich_message == null && (!message.voiceTranscriptionOpen || TextUtils.isEmpty(message.voiceTranscription) || !fc7Var.k.voiceTranscriptionFinal)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x006f, code lost:
    
        if (B(fc7.E0(r8.k)) != false) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A(fc7 fc7Var) {
        TLRPC.Message message;
        boolean z = true;
        if (fc7Var != null && (message = fc7Var.k) != null && message.summarizedOpen) {
            return this.H.contains(Integer.valueOf(Objects.hash(Long.valueOf(fc7.E0(message)), Integer.valueOf(fc7Var.i1()), Integer.valueOf(B(fc7.E0(fc7Var.k)) ? 1 : 0))));
        }
        synchronized (this) {
            if (fc7Var != null) {
                TLRPC.Message message2 = fc7Var.k;
                if (message2 != null) {
                    if (((message2.voiceTranscriptionOpen && message2.voiceTranscriptionFinal) ? this.E : this.y).contains(Integer.valueOf(fc7Var.i1()))) {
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

    public final void C(fc7 fc7Var) {
        if (fc7Var == null) {
            return;
        }
        Long valueOf = Long.valueOf(fc7.E0(fc7Var.k));
        HashMap hashMap = this.f;
        HashMap hashMap2 = (HashMap) hashMap.get(valueOf);
        if (hashMap2 == null) {
            Long valueOf2 = Long.valueOf(fc7.E0(fc7Var.k));
            HashMap hashMap3 = new HashMap();
            hashMap.put(valueOf2, hashMap3);
            hashMap2 = hashMap3;
        }
        hashMap2.put(Integer.valueOf(fc7Var.i1()), fc7Var);
    }

    public final void F(fc7 fc7Var, String str, phc phcVar) {
        aic aicVar;
        Throwable th;
        uhc uhcVar;
        if (fc7Var == null || fc7Var.i1() < 0) {
            return;
        }
        long E0 = fc7.E0(fc7Var.k);
        synchronized (this) {
            try {
                try {
                    ArrayList arrayList = (ArrayList) this.I.get(Long.valueOf(E0));
                    if (arrayList == null) {
                        try {
                            HashMap hashMap = this.I;
                            Long valueOf = Long.valueOf(E0);
                            ArrayList arrayList2 = new ArrayList();
                            hashMap.put(valueOf, arrayList2);
                            arrayList = arrayList2;
                        } catch (Throwable th2) {
                            th = th2;
                            aicVar = this;
                            throw th;
                        }
                    }
                    if (arrayList.isEmpty()) {
                        uhcVar = new uhc();
                        arrayList.add(uhcVar);
                    } else {
                        uhcVar = (uhc) arrayList.get(arrayList.size() - 1);
                    }
                    if (uhcVar.b.contains(Integer.valueOf(fc7Var.i1()))) {
                        return;
                    }
                    TLRPC.MessageMedia q1 = fc7.q1(fc7Var);
                    if (q1 instanceof TLRPC.TL_messageMediaPoll) {
                        xhc a = xhc.a((TLRPC.TL_messageMediaPoll) q1);
                        xhc xhcVar = fc7Var.k.translatedPoll;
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
                            if (uhcVar.g + length >= 25000 || uhcVar.b.size() + 1 >= 20) {
                                bm.r(uhcVar.a);
                                bm.g3(uhcVar.a);
                                uhcVar = new uhc();
                                arrayList.add(uhcVar);
                            }
                            fhb fhbVar = uhcVar.a;
                            if (fhbVar != null) {
                                bm.r(fhbVar);
                            }
                            this.y.add(Integer.valueOf(fc7Var.i1()));
                            uhcVar.b.add(Integer.valueOf(fc7Var.i1()));
                            zf4.b("pending translation +" + fc7Var.i1() + " poll message");
                            uhcVar.c.add(new Pair(a, xhcVar));
                            uhcVar.d.add(phcVar);
                            uhcVar.e = str;
                            uhcVar.g = uhcVar.g + length;
                            uhc uhcVar2 = uhcVar;
                            fhb fhbVar2 = new fhb((Object) this, E0, (Object) uhcVar2, (byte) 10);
                            uhcVar2.a = fhbVar2;
                            bm.h3(fhbVar2, uhcVar2.f);
                            uhcVar2.f /= 2;
                        } catch (Throwable th3) {
                            aicVar = this;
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
                aicVar = this;
                th = th;
                throw th;
            }
        }
    }

    public final void G(fc7 fc7Var, String str, cqc cqcVar) {
        byte b = 0;
        int hash = Objects.hash(Long.valueOf(fc7.E0(fc7Var.k)), Integer.valueOf(fc7Var.i1()), Integer.valueOf(str != null ? 1 : 0));
        Integer valueOf = Integer.valueOf(hash);
        HashSet hashSet = this.H;
        if (hashSet.contains(valueOf)) {
            return;
        }
        hashSet.add(Integer.valueOf(hash));
        TLMethod_messages_summarizeText tLMethod_messages_summarizeText = new TLMethod_messages_summarizeText();
        tLMethod_messages_summarizeText.peer = pk7.u1(this.currentAccount).l1(fc7.E0(fc7Var.k));
        tLMethod_messages_summarizeText.id = fc7Var.i1();
        if (str != null) {
            tLMethod_messages_summarizeText.to_lang = E(str);
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequestTyped(tLMethod_messages_summarizeText, new tc(b), new vo1(this, hash, cqcVar, (byte) 4));
    }

    public final void H(fc7 fc7Var, String str, rhc rhcVar) {
        HashMap hashMap;
        HashSet hashSet;
        whc whcVar;
        String str2;
        if (fc7Var == null || fc7Var.k == null || fc7Var.i1() < 0) {
            return;
        }
        TLRPC.Message message = fc7Var.k;
        int i = 0;
        boolean z = message.voiceTranscription != null && message.voiceTranscriptionFinal && message.voiceTranscriptionOpen;
        long E0 = fc7.E0(message);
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
        TLRPC.Message message2 = fc7Var.k;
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
            ArrayList arrayList = (ArrayList) hashMap2.get(Long.valueOf(E0));
            if (arrayList == null) {
                Long valueOf = Long.valueOf(E0);
                ArrayList arrayList2 = new ArrayList();
                hashMap2.put(valueOf, arrayList2);
                arrayList = arrayList2;
            }
            if (arrayList.isEmpty()) {
                whcVar = new whc();
                arrayList.add(whcVar);
            } else {
                whcVar = (whc) arrayList.get(arrayList.size() - 1);
            }
            if (whcVar.b.contains(Integer.valueOf(fc7Var.i1()))) {
                return;
            }
            TLRPC.Message message3 = fc7Var.k;
            if (z) {
                String str4 = message3.voiceTranscription;
                if (str4 != null) {
                    i = str4.length();
                }
            } else if (message3 == null || (str2 = message3.message) == null) {
                CharSequence charSequence = fc7Var.z;
                if (charSequence != null) {
                    i = charSequence.length();
                } else {
                    CharSequence charSequence2 = fc7Var.v;
                    if (charSequence2 != null) {
                        i = charSequence2.length();
                    }
                }
            } else {
                i = str2.length();
            }
            if (whcVar.g + i >= 25000 || whcVar.b.size() + 1 >= 20) {
                bm.r(whcVar.a);
                bm.g3(whcVar.a);
                whcVar = new whc();
                arrayList.add(whcVar);
            }
            whc whcVar2 = whcVar;
            zt0 zt0Var = whcVar2.a;
            if (zt0Var != null) {
                bm.r(zt0Var);
            }
            hashSet2.add(Integer.valueOf(fc7Var.i1()));
            whcVar2.b.add(Integer.valueOf(fc7Var.i1()));
            zf4.b("pending translation +" + fc7Var.i1() + " message");
            whcVar2.c.add(tL_textWithEntities);
            whcVar2.d.add(rhcVar);
            whcVar2.e = str;
            whcVar2.g += i;
            zt0 zt0Var2 = new zt0((Object) this, (Object) hashMap2, E0, (Object) whcVar2, z, (Object) hashSet2, (byte) 11);
            whcVar2.a = zt0Var2;
            bm.h3(zt0Var2, whcVar2.f);
            whcVar2.f /= 2;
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
                zf4.g(e, true);
            }
        }
        pk7.u1(this.currentAccount).a4.edit().putString("translating_dialog_languages2", sb.toString()).putStringSet("hidden_translation_at", hashSet).apply();
    }

    public final void J(long j, String str) {
        aic aicVar;
        long j2;
        String str2;
        Boolean bool;
        if (TextUtils.equals(m(j), str)) {
            return;
        }
        if (B(j)) {
            aicVar = this;
            j2 = j;
            str2 = str;
            bm.h3(new bh2((Object) aicVar, j2, (Object) str2, (byte) 9), 150L);
        } else {
            aicVar = this;
            j2 = j;
            str2 = str;
            synchronized (aicVar) {
                aicVar.d.put(Long.valueOf(j2), str2);
            }
        }
        aicVar.c(j2);
        synchronized (aicVar) {
            LongSparseArray longSparseArray = aicVar.a;
            bool = Boolean.FALSE;
            longSparseArray.put(j2, bool);
        }
        xw7.f(aicVar.currentAccount).k(xw7.R1, Long.valueOf(j2), bool);
        qgc.L0(str2);
    }

    public final void K(long j, boolean z, boolean z2) {
        TLMethod_messages_togglePeerTranslations tLMethod_messages_togglePeerTranslations = new TLMethod_messages_togglePeerTranslations();
        tLMethod_messages_togglePeerTranslations.peer = getMessagesController().l1(j);
        tLMethod_messages_togglePeerTranslations.disabled = z;
        getConnectionsManager().sendRequest(tLMethod_messages_togglePeerTranslations, null);
        TLRPC.ChatFull N0 = getMessagesController().N0(-j);
        if (N0 != null) {
            N0.translations_disabled = z;
            getMessagesStorage().S1(N0, true);
        }
        TLRPC.UserFull a2 = getMessagesController().a2(j);
        if (a2 != null) {
            a2.translations_disabled = z;
            getMessagesStorage().p2(a2, true);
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
        xw7.f(this.currentAccount).k(xw7.R1, Long.valueOf(j), Boolean.valueOf(B(j)));
    }

    public final boolean L(long j, boolean z) {
        boolean B = B(j);
        int i = xw7.R1;
        boolean z2 = true;
        LongSparseArray longSparseArray = this.a;
        if (z) {
            if (!B) {
                Boolean bool = Boolean.TRUE;
                longSparseArray.put(j, bool);
                xw7.f(this.currentAccount).k(i, Long.valueOf(j), bool);
            }
            z2 = false;
        } else {
            if (B) {
                Boolean bool2 = Boolean.FALSE;
                longSparseArray.put(j, bool2);
                xw7.f(this.currentAccount).k(i, Long.valueOf(j), bool2);
                c(j);
            }
            z2 = false;
        }
        I();
        return z2;
    }

    public final void M(fc7 fc7Var, xk8 xk8Var) {
        if (fc7Var == null || fc7Var.k == null) {
            return;
        }
        b31 b31Var = new b31(fc7Var);
        String D0 = qgc.D0();
        TLRPC.Message message = fc7Var.k;
        if (message.translatedText != null && TextUtils.equals(message.translatedToLanguage, D0)) {
            xk8Var.run();
            return;
        }
        HashSet hashSet = this.N;
        if (hashSet.contains(b31Var)) {
            xk8Var.run();
            return;
        }
        hashSet.add(b31Var);
        TLMethod_messages_translateText tLMethod_messages_translateText = new TLMethod_messages_translateText();
        tLMethod_messages_translateText.flags |= 2;
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        TLRPC.Message message2 = fc7Var.k;
        tL_textWithEntities.text = message2.message;
        ArrayList<TLRPC.MessageEntity> arrayList = message2.entities;
        tL_textWithEntities.entities = arrayList;
        if (arrayList == null) {
            tL_textWithEntities.entities = new ArrayList<>();
        }
        tLMethod_messages_translateText.text.add(tL_textWithEntities);
        tLMethod_messages_translateText.to_lang = E(D0);
        getConnectionsManager().sendRequest(tLMethod_messages_translateText, new nh7(this, fc7Var, D0, b31Var, xk8Var, System.currentTimeMillis(), tL_textWithEntities));
    }

    public final void N(long j) {
        boolean z;
        if (v(j) && t(j)) {
            boolean contains = this.h.contains(Long.valueOf(j));
            TLRPC.ChatFull N0 = getMessagesController().N0(-j);
            if (N0 != null) {
                z = N0.translations_disabled;
            } else {
                TLRPC.UserFull a2 = getMessagesController().a2(j);
                z = a2 != null ? a2.translations_disabled : false;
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
                xw7.f(this.currentAccount).k(xw7.R1, Long.valueOf(j), Boolean.valueOf(B(j)));
            }
        }
    }

    public final boolean a(TLRPC.Message message) {
        if (message != null && message.id > 0) {
            synchronized (this.w) {
                if (this.w.isEmpty()) {
                    return false;
                }
                thc thcVar = (thc) this.w.get(fc7.E0(message) + "_" + message.id);
                StringBuilder sb = new StringBuilder("apply ");
                sb.append(fc7.E0(message));
                sb.append("_");
                sb.append(message.id);
                sb.append(" found=");
                sb.append(thcVar != null);
                sb.append(" edit=");
                sb.append(message.edit_date);
                sb.append("/");
                sb.append(thcVar == null ? 0 : thcVar.a);
                sb.append(" has=");
                sb.append(message.translatedText != null);
                sb.append(" tlang=");
                sb.append(message.translatedToLanguage);
                sb.append(" chatTo=");
                sb.append(m(fc7.E0(message)));
                sb.append(" translating=");
                sb.append(B(fc7.E0(message)));
                Log.d("NEWSTR", sb.toString());
                if (thcVar != null && thcVar.a == message.edit_date && ((message.translatedText == null || !thcVar.c.equals(message.translatedToLanguage)) && thcVar.c.equals(m(fc7.E0(message))))) {
                    message.translatedText = thcVar.d;
                    message.translatedToLanguage = thcVar.c;
                    message.translatedPoll = null;
                    if (message.originalLanguage == null) {
                        message.originalLanguage = thcVar.b;
                    }
                    getMessagesStorage().c2(fc7.E0(message), message);
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        if (android.text.TextUtils.equals(r0.translatedToLanguage, qgc.D0()) != false) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(fc7 fc7Var, String str) {
        String str2;
        TLRPC.Message message = fc7Var.k;
        if (message != null && (str2 = message.originalLanguage) != null) {
            str = str2;
        }
        if (message == null || TextUtils.isEmpty(message.message)) {
            return false;
        }
        if (str == null) {
            TLRPC.Message message2 = fc7Var.k;
            if (message2.translatedText != null) {
            }
        }
        if (str == null || w(fc7Var.k.originalLanguage)) {
            return false;
        }
        return !fc7Var.M2;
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
                    whc whcVar = (whc) obj;
                    bm.r(whcVar.a);
                    if (whcVar.h != -1) {
                        getConnectionsManager().cancelRequest(whcVar.h, true);
                        ArrayList arrayList2 = whcVar.b;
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
                    whc whcVar2 = (whc) obj3;
                    bm.r(whcVar2.a);
                    if (whcVar2.h != -1) {
                        getConnectionsManager().cancelRequest(whcVar2.h, true);
                        ArrayList arrayList4 = whcVar2.b;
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
                    uhc uhcVar = (uhc) obj5;
                    bm.r(uhcVar.a);
                    if (uhcVar.h != -1) {
                        getConnectionsManager().cancelRequest(uhcVar.h, true);
                        ArrayList arrayList6 = uhcVar.b;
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
                    vhc vhcVar = (vhc) obj7;
                    bm.r(vhcVar.a);
                    if (vhcVar.f != -1) {
                        getConnectionsManager().cancelRequest(vhcVar.f, true);
                        ArrayList arrayList8 = vhcVar.b;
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
            getMessagesStorage().a.b(new jhc(this, j, (byte) 1));
        }
    }

    public final void f(fc7 fc7Var) {
        TLRPC.Message message;
        String str;
        String str2;
        if (fc7Var == null || (message = fc7Var.k) == null) {
            return;
        }
        long E0 = fc7.E0(message);
        Long valueOf = Long.valueOf(E0);
        HashMap hashMap = this.c;
        zhc zhcVar = (zhc) hashMap.get(valueOf);
        if (zhcVar == null) {
            Long valueOf2 = Long.valueOf(E0);
            zhc zhcVar2 = new zhc();
            zhcVar2.a = new HashSet();
            zhcVar2.b = new HashSet();
            zhcVar2.c = new HashSet();
            hashMap.put(valueOf2, zhcVar2);
            zhcVar = zhcVar2;
        }
        HashSet hashSet = zhcVar.c;
        HashSet hashSet2 = zhcVar.a;
        HashSet hashSet3 = zhcVar.b;
        byte b = 0;
        boolean z = y(fc7Var) && ((str2 = fc7Var.k.originalLanguage) == null || "und".equals(str2));
        boolean z2 = (!y(fc7Var) || (str = fc7Var.k.originalLanguage) == null || "und".equals(str) || w(fc7Var.k.originalLanguage)) ? false : true;
        if (z) {
            hashSet3.add(Integer.valueOf(fc7Var.i1()));
        } else {
            (z2 ? hashSet2 : hashSet).add(Integer.valueOf(fc7Var.i1()));
        }
        if (!z) {
            this.e.put(Long.valueOf(E0), fc7Var.k.originalLanguage);
        }
        int size = hashSet2.size();
        int size2 = hashSet3.size();
        int size3 = size + size2 + hashSet.size();
        boolean q = q(E0);
        if (size3 >= (q ? 2 : 6)) {
            if (q) {
                if (size < 2.0f) {
                    return;
                }
            } else if (size / (size + r4) < 0.6f) {
                return;
            }
            if (size2 / size3 < (q ? 0.8f : 0.65f)) {
                this.b.add(Long.valueOf(E0));
                hashMap.remove(Long.valueOf(E0));
                bm.h3(new jhc(this, E0, b), 450L);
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
                xw7.f(this.currentAccount).k(xw7.R1, l2, Boolean.FALSE);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v24, types: [rhc] */
    /* JADX WARN: Type inference failed for: r0v25, types: [phc] */
    public final void h(fc7 fc7Var, boolean z, final boolean z2) {
        TLRPC.Message message;
        final fc7 fc7Var2;
        xhc xhcVar;
        vhc vhcVar;
        xhc xhcVar2;
        fc7 fc7Var3;
        if (fc7Var == null || (message = fc7Var.k) == null) {
            return;
        }
        final long E0 = fc7.E0(message);
        r7 = null;
        r7 = null;
        String str = null;
        if (z) {
            TLRPC.Message message2 = fc7Var.k;
            if (message2.summarizedOpen && message2.summaryText == null && !B(fc7.E0(message2))) {
                ohc ohcVar = new ohc((Object) this, (Object) fc7Var, E0, (byte) 0);
                E0 = E0;
                G(fc7Var, null, ohcVar);
            }
        }
        if (v(E0)) {
            if (!z2 && (fc7Var3 = fc7Var.C) != null) {
                h(fc7Var3, z, true);
            }
            if (y(fc7Var)) {
                if (!B(E0)) {
                    TLRPC.Message message3 = fc7Var.k;
                    if (message3 != null) {
                        if (!TextUtils.isEmpty(message3.message)) {
                            str = fc7Var.k.message;
                        } else if (fc7Var.D == 36 && !TextUtils.isEmpty(fc7Var.v)) {
                            str = fc7Var.v.toString();
                        }
                    }
                    if (!y(fc7Var) || fc7Var.k == null || TextUtils.isEmpty(str)) {
                        return;
                    }
                    TLRPC.Message message4 = fc7Var.k;
                    if (message4.originalLanguage != null) {
                        f(fc7Var);
                        return;
                    }
                    long E02 = fc7.E0(message4);
                    int hash = Objects.hash(Long.valueOf(fc7.E0(fc7Var.k)), Integer.valueOf(fc7Var.i1()));
                    if (t(E02) || this.x.contains(Integer.valueOf(hash))) {
                        return;
                    }
                    this.x.add(Integer.valueOf(hash));
                    Utilities.d.b(new ghc(this, str, fc7Var, E02, hash, (byte) 0));
                    return;
                }
                if (z(E0)) {
                    return;
                }
                String m = m(E0);
                if (!z2 && fc7Var.D != 36) {
                    TLRPC.Message message5 = fc7Var.k;
                    if ((((message5.voiceTranscriptionOpen && message5.voiceTranscriptionFinal) ? message5.translatedVoiceTranscription : message5.translatedText) == null && message5.translatedPoll == null) || (((xhcVar2 = message5.translatedPoll) != null && !xhc.b(fc7Var, xhcVar2)) || !m.equals(fc7Var.k.translatedToLanguage))) {
                        int i1 = fc7Var.i1();
                        HashMap hashMap = (HashMap) this.f.get(Long.valueOf(E0));
                        fc7 fc7Var4 = hashMap != null ? (fc7) hashMap.get(Integer.valueOf(i1)) : null;
                        if (fc7Var4 != null) {
                            TLRPC.Message message6 = fc7Var.k;
                            TLRPC.Message message7 = fc7Var4.k;
                            message6.translatedToLanguage = message7.translatedToLanguage;
                            message6.translatedText = message7.translatedText;
                            message6.translatedPoll = message7.translatedPoll;
                            fc7Var2 = fc7Var4;
                            if (z || !B(E0)) {
                            }
                            int i = fc7Var2.D;
                            TLRPC.Message message8 = fc7Var2.k;
                            if (i != 36) {
                                if (message8.summarizedOpen) {
                                    if (message8.translatedSummaryText == null || !m.equals(message8.translatedSummaryLanguage)) {
                                        G(fc7Var2, m, new qhc((Object) this, (Object) fc7Var2, (Object) m, E0, (byte) 0));
                                        return;
                                    }
                                    return;
                                }
                                if (!(((message8.voiceTranscriptionOpen && message8.voiceTranscriptionFinal) ? message8.translatedVoiceTranscription : message8.translatedText) == null && message8.translatedPoll == null) && (((xhcVar = message8.translatedPoll) == null || xhc.b(fc7Var2, xhcVar)) && m.equals(fc7Var2.k.translatedToLanguage))) {
                                    if (z2) {
                                        C(fc7Var2);
                                        return;
                                    }
                                    return;
                                }
                                xw7.f(this.currentAccount).k(xw7.P1, fc7Var2);
                                if (fc7.q1(fc7Var2) instanceof TLRPC.TL_messageMediaPoll) {
                                    final byte b = 1;
                                    F(fc7Var2, m, new xpc(this) { // from class: phc
                                        public final /* synthetic */ aic b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // xpc
                                        public final void a(Object obj, Object obj2, Object obj3) {
                                            byte b2 = b;
                                            long j = E0;
                                            boolean z3 = z2;
                                            fc7 fc7Var5 = fc7Var2;
                                            aic aicVar = this.b;
                                            switch (b2) {
                                                case 0:
                                                    Integer num = (Integer) obj;
                                                    TL_iv.RichMessage richMessage = (TL_iv.RichMessage) obj2;
                                                    String str2 = (String) obj3;
                                                    if (fc7Var5.i1() != num.intValue()) {
                                                        zf4.d("wtf, asked to translate " + fc7Var5.i1() + " rich message but got " + num + "!");
                                                    }
                                                    TLRPC.Message message9 = fc7Var5.k;
                                                    message9.translatedToLanguage = str2;
                                                    message9.translatedText = null;
                                                    message9.translatedVoiceTranscription = null;
                                                    message9.translatedPoll = null;
                                                    message9.translatedRichMessage = richMessage;
                                                    if (z3) {
                                                        aicVar.C(fc7Var5);
                                                    }
                                                    aicVar.getMessagesStorage().c2(j, fc7Var5.k);
                                                    xw7.f(aicVar.currentAccount).k(xw7.O1, fc7Var5);
                                                    ArrayList arrayList = (ArrayList) aicVar.n.U.f(j);
                                                    if (arrayList != null) {
                                                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                                            fc7 fc7Var6 = (fc7) arrayList.get(i2);
                                                            if (fc7Var6 != null && fc7Var6.i1() == fc7Var5.i1()) {
                                                                TLRPC.Message message10 = fc7Var6.k;
                                                                message10.translatedToLanguage = str2;
                                                                message10.translatedRichMessage = richMessage;
                                                                if (fc7Var6.s6(false)) {
                                                                    xw7.f(aicVar.currentAccount).k(2, 0);
                                                                    break;
                                                                }
                                                            }
                                                        }
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    Integer num2 = (Integer) obj;
                                                    xhc xhcVar3 = (xhc) obj2;
                                                    String str3 = (String) obj3;
                                                    if (fc7Var5.i1() != num2.intValue()) {
                                                        zf4.d("wtf, asked to translate " + fc7Var5.i1() + " poll but got " + num2 + "!");
                                                    }
                                                    TLRPC.Message message11 = fc7Var5.k;
                                                    message11.translatedToLanguage = str3;
                                                    message11.translatedText = null;
                                                    message11.translatedVoiceTranscription = null;
                                                    message11.translatedPoll = xhcVar3;
                                                    if (z3) {
                                                        aicVar.C(fc7Var5);
                                                    }
                                                    aicVar.getMessagesStorage().c2(j, fc7Var5.k);
                                                    xw7.f(aicVar.currentAccount).k(xw7.O1, fc7Var5);
                                                    ArrayList arrayList2 = (ArrayList) aicVar.n.U.f(j);
                                                    if (arrayList2 != null) {
                                                        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                                            fc7 fc7Var7 = (fc7) arrayList2.get(i3);
                                                            if (fc7Var7 != null && fc7Var7.i1() == fc7Var5.i1()) {
                                                                TLRPC.Message message12 = fc7Var7.k;
                                                                message12.translatedToLanguage = str3;
                                                                message12.translatedText = null;
                                                                message12.translatedVoiceTranscription = null;
                                                                message12.translatedPoll = xhcVar3;
                                                                if (fc7Var7.s6(false)) {
                                                                    xw7.f(aicVar.currentAccount).k(2, 0);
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
                                TLRPC.Message message9 = fc7Var2.k;
                                if ((message9.voiceTranscriptionOpen && message9.voiceTranscriptionFinal) || !a(message9)) {
                                    H(fc7Var2, m, new zpc() { // from class: rhc
                                        @Override // zpc
                                        public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
                                            Boolean bool = (Boolean) obj;
                                            Integer num = (Integer) obj2;
                                            TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj3;
                                            String str2 = (String) obj4;
                                            fc7 fc7Var5 = fc7Var2;
                                            if (fc7Var5.i1() != num.intValue()) {
                                                zf4.d("wtf, asked to translate " + fc7Var5.i1() + " but got " + num + "!");
                                            }
                                            fc7Var5.k.translatedToLanguage = str2;
                                            boolean booleanValue = bool.booleanValue();
                                            TLRPC.Message message10 = fc7Var5.k;
                                            if (booleanValue) {
                                                message10.translatedVoiceTranscription = tL_textWithEntities;
                                            } else {
                                                message10.translatedText = tL_textWithEntities;
                                            }
                                            message10.translatedPoll = null;
                                            aic aicVar = aic.this;
                                            if (z2) {
                                                aicVar.C(fc7Var5);
                                            }
                                            en7 messagesStorage = aicVar.getMessagesStorage();
                                            TLRPC.Message message11 = fc7Var5.k;
                                            long j = E0;
                                            messagesStorage.c2(j, message11);
                                            xw7.f(aicVar.currentAccount).k(xw7.O1, fc7Var5);
                                            ArrayList arrayList = (ArrayList) aicVar.n.U.f(j);
                                            if (arrayList != null) {
                                                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                                    fc7 fc7Var6 = (fc7) arrayList.get(i2);
                                                    if (fc7Var6 != null && fc7Var6.i1() == fc7Var5.i1()) {
                                                        fc7Var6.k.translatedToLanguage = str2;
                                                        boolean booleanValue2 = bool.booleanValue();
                                                        TLRPC.Message message12 = fc7Var6.k;
                                                        if (booleanValue2) {
                                                            message12.translatedVoiceTranscription = tL_textWithEntities;
                                                        } else {
                                                            message12.translatedText = tL_textWithEntities;
                                                        }
                                                        message12.translatedPoll = null;
                                                        if (fc7Var6.s6(false)) {
                                                            xw7.f(aicVar.currentAccount).k(2, 0);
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
                                    C(fc7Var2);
                                }
                                xw7.f(this.currentAccount).k(xw7.O1, fc7Var2);
                                return;
                            }
                            if (message8.translatedRichMessage == null || !m.equals(message8.translatedToLanguage)) {
                                xw7.f(this.currentAccount).k(xw7.P1, fc7Var2);
                                final byte b2 = 0;
                                xpc xpcVar = new xpc(this) { // from class: phc
                                    public final /* synthetic */ aic b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // xpc
                                    public final void a(Object obj, Object obj2, Object obj3) {
                                        byte b22 = b2;
                                        long j = E0;
                                        boolean z3 = z2;
                                        fc7 fc7Var5 = fc7Var2;
                                        aic aicVar = this.b;
                                        switch (b22) {
                                            case 0:
                                                Integer num = (Integer) obj;
                                                TL_iv.RichMessage richMessage = (TL_iv.RichMessage) obj2;
                                                String str2 = (String) obj3;
                                                if (fc7Var5.i1() != num.intValue()) {
                                                    zf4.d("wtf, asked to translate " + fc7Var5.i1() + " rich message but got " + num + "!");
                                                }
                                                TLRPC.Message message92 = fc7Var5.k;
                                                message92.translatedToLanguage = str2;
                                                message92.translatedText = null;
                                                message92.translatedVoiceTranscription = null;
                                                message92.translatedPoll = null;
                                                message92.translatedRichMessage = richMessage;
                                                if (z3) {
                                                    aicVar.C(fc7Var5);
                                                }
                                                aicVar.getMessagesStorage().c2(j, fc7Var5.k);
                                                xw7.f(aicVar.currentAccount).k(xw7.O1, fc7Var5);
                                                ArrayList arrayList = (ArrayList) aicVar.n.U.f(j);
                                                if (arrayList != null) {
                                                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                                        fc7 fc7Var6 = (fc7) arrayList.get(i2);
                                                        if (fc7Var6 != null && fc7Var6.i1() == fc7Var5.i1()) {
                                                            TLRPC.Message message10 = fc7Var6.k;
                                                            message10.translatedToLanguage = str2;
                                                            message10.translatedRichMessage = richMessage;
                                                            if (fc7Var6.s6(false)) {
                                                                xw7.f(aicVar.currentAccount).k(2, 0);
                                                                break;
                                                            }
                                                        }
                                                    }
                                                    break;
                                                }
                                                break;
                                            default:
                                                Integer num2 = (Integer) obj;
                                                xhc xhcVar3 = (xhc) obj2;
                                                String str3 = (String) obj3;
                                                if (fc7Var5.i1() != num2.intValue()) {
                                                    zf4.d("wtf, asked to translate " + fc7Var5.i1() + " poll but got " + num2 + "!");
                                                }
                                                TLRPC.Message message11 = fc7Var5.k;
                                                message11.translatedToLanguage = str3;
                                                message11.translatedText = null;
                                                message11.translatedVoiceTranscription = null;
                                                message11.translatedPoll = xhcVar3;
                                                if (z3) {
                                                    aicVar.C(fc7Var5);
                                                }
                                                aicVar.getMessagesStorage().c2(j, fc7Var5.k);
                                                xw7.f(aicVar.currentAccount).k(xw7.O1, fc7Var5);
                                                ArrayList arrayList2 = (ArrayList) aicVar.n.U.f(j);
                                                if (arrayList2 != null) {
                                                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                                        fc7 fc7Var7 = (fc7) arrayList2.get(i3);
                                                        if (fc7Var7 != null && fc7Var7.i1() == fc7Var5.i1()) {
                                                            TLRPC.Message message12 = fc7Var7.k;
                                                            message12.translatedToLanguage = str3;
                                                            message12.translatedText = null;
                                                            message12.translatedVoiceTranscription = null;
                                                            message12.translatedPoll = xhcVar3;
                                                            if (fc7Var7.s6(false)) {
                                                                xw7.f(aicVar.currentAccount).k(2, 0);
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
                                if (fc7Var2.k == null || fc7Var2.i1() < 0) {
                                    return;
                                }
                                TLRPC.Message message10 = fc7Var2.k;
                                if (message10.rich_message != null) {
                                    long E03 = fc7.E0(message10);
                                    synchronized (this) {
                                        ArrayList arrayList = (ArrayList) this.J.get(Long.valueOf(E03));
                                        if (arrayList == null) {
                                            HashMap hashMap2 = this.J;
                                            Long valueOf = Long.valueOf(E03);
                                            ArrayList arrayList2 = new ArrayList();
                                            hashMap2.put(valueOf, arrayList2);
                                            arrayList = arrayList2;
                                        }
                                        if (arrayList.isEmpty()) {
                                            vhcVar = new vhc();
                                            arrayList.add(vhcVar);
                                        } else {
                                            vhcVar = (vhc) arrayList.get(arrayList.size() - 1);
                                        }
                                        if (vhcVar.b.contains(Integer.valueOf(fc7Var2.i1()))) {
                                            return;
                                        }
                                        if (vhcVar.b.size() + 1 >= 20) {
                                            bm.r(vhcVar.a);
                                            bm.g3(vhcVar.a);
                                            vhcVar = new vhc();
                                            arrayList.add(vhcVar);
                                        }
                                        fhb fhbVar = vhcVar.a;
                                        if (fhbVar != null) {
                                            bm.r(fhbVar);
                                        }
                                        this.y.add(Integer.valueOf(fc7Var2.i1()));
                                        vhcVar.b.add(Integer.valueOf(fc7Var2.i1()));
                                        zf4.b("pending translation +" + fc7Var2.i1() + " rich message");
                                        vhcVar.c.add(xpcVar);
                                        vhcVar.d = m;
                                        vhc vhcVar2 = vhcVar;
                                        fhb fhbVar2 = new fhb((Object) this, E03, (Object) vhcVar2, (byte) 9);
                                        vhcVar2.a = fhbVar2;
                                        bm.h3(fhbVar2, vhcVar2.e);
                                        vhcVar2.e /= 2;
                                        return;
                                    }
                                }
                                return;
                            }
                            return;
                        }
                    }
                }
                fc7Var2 = fc7Var;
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
                        whc whcVar = (whc) obj;
                        bm.r(whcVar.a);
                        if (whcVar.h != -1) {
                            getConnectionsManager().cancelRequest(whcVar.h, true);
                            ArrayList arrayList2 = whcVar.b;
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
                        whc whcVar2 = (whc) obj3;
                        bm.r(whcVar2.a);
                        if (whcVar2.h != -1) {
                            getConnectionsManager().cancelRequest(whcVar2.h, true);
                            ArrayList arrayList4 = whcVar2.b;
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
                        uhc uhcVar = (uhc) obj5;
                        bm.r(uhcVar.a);
                        if (uhcVar.h != -1) {
                            getConnectionsManager().cancelRequest(uhcVar.h, true);
                            ArrayList arrayList6 = uhcVar.b;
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
                        vhc vhcVar = (vhc) obj7;
                        bm.r(vhcVar.a);
                        if (vhcVar.f != -1) {
                            getConnectionsManager().cancelRequest(vhcVar.f, true);
                            ArrayList arrayList8 = vhcVar.b;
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
        pk7.u1(this.currentAccount).a4.edit().remove("translating_dialog_languages2").remove("hidden_translation_at").apply();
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

    public final void k(fc7 fc7Var, ir2 ir2Var) {
        TLRPC.Message message = fc7Var.k;
        if (message == null || TextUtils.isEmpty(message.message)) {
            return;
        }
        if (!TextUtils.isEmpty(fc7Var.k.originalLanguage)) {
            ir2Var.a(fc7Var.k.originalLanguage);
            return;
        }
        b31 b31Var = new b31(fc7Var);
        HashSet hashSet = this.M;
        if (hashSet.contains(b31Var)) {
            return;
        }
        hashSet.add(b31Var);
        e6f.b(fc7Var.k.message, new fhc(this, fc7Var, b31Var, ir2Var), new fhc(this, fc7Var, b31Var, ir2Var), false);
    }

    public final void l(TL_stories.StoryItem storyItem) {
        String str;
        if (storyItem == null || storyItem.detectedLng != null || (str = storyItem.caption) == null || str.length() == 0) {
            return;
        }
        yhc yhcVar = new yhc();
        HashSet hashSet = this.K;
        if (hashSet.contains(yhcVar)) {
            return;
        }
        hashSet.add(yhcVar);
        e6f.b(storyItem.caption, new nhc(this, storyItem, yhcVar), new nhc(this, storyItem, yhcVar), false);
    }

    public final String m(long j) {
        String str = (String) this.d.get(Long.valueOf(j));
        if (str == null && ((str = qgc.D0()) == null || str.equals((String) this.e.get(Long.valueOf(j))))) {
            str = j();
        }
        return "nb".equals(str) ? "no" : str;
    }

    public final void p(fc7 fc7Var) {
        TLRPC.Message message = fc7Var.k;
        if (message != null) {
            long E0 = fc7.E0(message);
            if (v(E0)) {
                TLRPC.Message message2 = fc7Var.k;
                message2.translatedToLanguage = null;
                message2.translatedText = null;
                message2.translatedVoiceTranscription = null;
                message2.translatedPoll = null;
                message2.summaryText = null;
                message2.translatedSummaryText = null;
                message2.translatedSummaryLanguage = null;
                getMessagesStorage().c2(E0, fc7Var.k);
                bm.g3(new bh2((Object) this, (Object) fc7Var, E0, (byte) 8));
            }
        }
    }

    public final boolean q(long j) {
        TLRPC.Chat M0;
        return t(j) && (M0 = getMessagesController().M0(Long.valueOf(-j))) != null && M0.autotranslation;
    }

    public final boolean r() {
        if (!getMessagesController().N2()) {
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
        if (!getMessagesController().O2()) {
            return false;
        }
        Boolean bool = this.s;
        if (bool == null) {
            bool = Boolean.valueOf(this.n.a4.getBoolean("translate_button", pk7.e1().getBoolean("translate_button", false)));
            this.s = bool;
        }
        return bool.booleanValue();
    }

    public final boolean t(long j) {
        return this.b.contains(Long.valueOf(j)) && v(j) && !qi3.B(j) && getUserConfig().e() != j;
    }

    public final boolean u() {
        return r() && znc.h(this.currentAccount).p();
    }

    public final boolean v(long j) {
        if (!r()) {
            return false;
        }
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
        if (znc.h(this.currentAccount).p()) {
            return true;
        }
        return M0 != null && M0.autotranslation;
    }

    public final boolean w(String str) {
        if (getUserConfig().p()) {
            return yo9.c0().contains(str);
        }
        try {
            return TextUtils.equals(wi6.D0().B.f, str);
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
        TLRPC.UserFull a2 = getMessagesController().a2(j);
        if (a2 != null) {
            return a2.translations_disabled;
        }
        return false;
    }
}
