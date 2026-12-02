// default package

import android.content.res.Resources;
import android.icu.text.Collator;
import android.os.Build;
import android.text.TextUtils;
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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class gac extends bg0 {
    public static final List N = Arrays.asList("en", "ar", "zh", "fr", "de", "it", "ja", "ko", "pt", "ru", "es", "uk");
    public static final List O = Arrays.asList("af", "sq", "am", "ar", "hy", "az", "eu", "be", "bn", "bs", "bg", "ca", "ceb", "zh-cn", "zh", "zh-tw", "co", "hr", "cs", "da", "nl", "en", "eo", "et", "fi", "fr", "fy", "gl", "ka", "de", "el", "gu", "ht", "ha", "haw", "he", "hi", "hmn", "hu", "is", "ig", "id", "ga", "it", "ja", "jv", "kn", "kk", "km", "rw", "ko", "ku", "ky", "lo", "la", "lv", "lt", "lb", "mk", "mg", "ms", "ml", "mt", "mi", "mr", "mn", "my", "ne", "no", "ny", "or", "ps", "fa", "pl", "pt", "pt-br", "pa", "ro", "ru", "sm", "gd", "sr", "st", "sn", "sd", "si", "sk", "sl", "so", "es", "su", "sw", "sv", "tl", "tg", "ta", "tt", "te", "th", "tr", "tk", "uk", "ur", "ug", "uz", "vi", "cy", "xh", "yi", "yo", "zu");
    public static LinkedHashSet P = null;
    public final HashMap E;
    public final HashMap F;
    public final HashSet G;
    public final HashMap H;
    public final HashMap I;
    public final HashSet J;
    public final HashSet K;
    public final HashSet L;
    public final HashSet M;
    public final LongSparseArray a;
    public final HashSet b;
    public final HashMap c;
    public final HashMap d;
    public final HashMap e;
    public final HashMap f;
    public final HashSet h;
    public final fg7 n;
    public Boolean r;
    public Boolean s;
    public final ArrayList w;
    public final HashSet x;
    public final HashSet y;

    public gac(fg7 fg7Var) {
        super(fg7Var.currentAccount);
        this.a = new LongSparseArray();
        this.b = new HashSet();
        this.c = new HashMap();
        this.d = new HashMap();
        this.e = new HashMap();
        this.f = new HashMap();
        this.h = new HashSet();
        this.w = new ArrayList();
        this.x = new HashSet();
        this.y = new HashSet();
        this.E = new HashMap();
        this.F = new HashMap();
        this.G = new HashSet();
        this.H = new HashMap();
        this.I = new HashMap();
        this.J = new HashSet();
        this.K = new HashSet();
        this.L = new HashSet();
        this.M = new HashSet();
        this.n = fg7Var;
        gl.e3(new hxb(this, (byte) 11), 150L);
    }

    public static String D(String str) {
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

    public static String i() {
        String str = ue6.D0().B.f;
        return str != null ? str.split("_")[0] : str;
    }

    public static ArrayList m() {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            List list = O;
            if (i >= list.size()) {
                break;
            }
            z9c z9cVar = new z9c();
            String str = (String) list.get(i);
            z9cVar.a = str;
            if ("no".equals(str)) {
                z9cVar.a = "nb";
            }
            z9cVar.b = w8c.z0(w8c.E0(z9cVar.a, null, null));
            z9cVar.c = w8c.z0(w8c.M0(z9cVar.a, true));
            if (z9cVar.b != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(z9cVar.b);
                sb.append(" ");
                String str2 = z9cVar.c;
                if (str2 == null) {
                    str2 = "";
                }
                sb.append(str2);
                z9cVar.d = sb.toString().toLowerCase();
                arrayList.add(z9cVar);
            }
            i++;
        }
        if (Build.VERSION.SDK_INT < 24) {
            Collections.sort(arrayList, Comparator$-CC.comparing(new j00((byte) 16)));
            return arrayList;
        }
        final Collator collator = Collator.getInstance(Locale.getDefault());
        Collections.sort(arrayList, new Comparator() { // from class: o9c
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int compare;
                compare = collator.compare(((z9c) obj).b, ((z9c) obj2).b);
                return compare;
            }
        });
        return arrayList;
    }

    public static ArrayList n(String str) {
        ArrayList arrayList = new ArrayList();
        LinkedHashSet linkedHashSet = P;
        if (linkedHashSet == null) {
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            try {
                linkedHashSet2.add(ue6.D0().B.f);
            } catch (Exception e) {
                zd4.g(e, true);
            }
            try {
                linkedHashSet2.add(Resources.getSystem().getConfiguration().locale.getLanguage());
            } catch (Exception e2) {
                zd4.g(e2, true);
            }
            try {
                linkedHashSet2.addAll(zi9.c0());
            } catch (Exception e3) {
                zd4.g(e3, true);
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
                            if (w8c.E0(locale, null, null) != null) {
                                linkedHashSet2.add(locale);
                            }
                        }
                    }
                }
            } catch (Exception e4) {
                zd4.g(e4, true);
            }
            P = linkedHashSet2;
            linkedHashSet = linkedHashSet2;
        }
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            String str2 = (String) it2.next();
            if (!TextUtils.equals(str2, str) && (!"no".equals(str) || !"nb".equals(str2))) {
                if (!"nb".equals(str) || !"no".equals(str2)) {
                    z9c z9cVar = new z9c();
                    z9cVar.a = str2;
                    if ("no".equals(str2)) {
                        z9cVar.a = "nb";
                    }
                    z9cVar.b = w8c.z0(w8c.E0(z9cVar.a, null, null));
                    z9cVar.c = w8c.z0(w8c.M0(z9cVar.a, true));
                    if (z9cVar.b != null) {
                        z9cVar.d = (z9cVar.b + " " + z9cVar.c).toLowerCase();
                        arrayList.add(z9cVar);
                    }
                }
            }
        }
        return arrayList;
    }

    public static boolean w(z77 z77Var) {
        TLRPC.Message message;
        if (z77Var == null || (message = z77Var.k) == null || message.summary_from_language == null || z77Var.O3() || z77Var.G0 || z77Var.q4()) {
            return false;
        }
        int i = z77Var.D;
        return (i == 0 || i == 3 || i == 1 || i == 9 || i == 14 || i == 17) && !TextUtils.isEmpty(z77Var.k.message) && z77Var.k.message.length() > 100;
    }

    public static boolean x(z77 z77Var) {
        if (z77Var == null || z77Var.k == null || z77Var.O3() || z77Var.G0 || z77Var.q4() || (z77.m1(z77Var) instanceof TLRPC.TL_messageMediaWidget)) {
            return false;
        }
        int i = z77Var.D;
        if (i != 0 && i != 3 && i != 1 && i != 2 && i != 5 && i != 9 && i != 14 && i != 17 && i != 36) {
            return false;
        }
        if (TextUtils.isEmpty(z77Var.k.message) && !(z77.m1(z77Var) instanceof TLRPC.TL_messageMediaPoll)) {
            TLRPC.Message message = z77Var.k;
            if (message.rich_message == null && (!message.voiceTranscriptionOpen || TextUtils.isEmpty(message.voiceTranscription) || !z77Var.k.voiceTranscriptionFinal)) {
                return false;
            }
        }
        return true;
    }

    public final boolean A(long j) {
        if (u(j)) {
            return ((Boolean) this.a.get(j, Boolean.valueOf(p(j)))).booleanValue();
        }
        return false;
    }

    public final void B(z77 z77Var) {
        if (z77Var == null) {
            return;
        }
        Long valueOf = Long.valueOf(z77.B0(z77Var.k));
        HashMap hashMap = this.f;
        HashMap hashMap2 = (HashMap) hashMap.get(valueOf);
        if (hashMap2 == null) {
            Long valueOf2 = Long.valueOf(z77.B0(z77Var.k));
            HashMap hashMap3 = new HashMap();
            hashMap.put(valueOf2, hashMap3);
            hashMap2 = hashMap3;
        }
        hashMap2.put(Integer.valueOf(z77Var.e1()), z77Var);
    }

    public final void E(z77 z77Var, String str, w9c w9cVar) {
        gac gacVar;
        Throwable th;
        aac aacVar;
        if (z77Var == null || z77Var.e1() < 0) {
            return;
        }
        long B0 = z77.B0(z77Var.k);
        synchronized (this) {
            try {
                try {
                    ArrayList arrayList = (ArrayList) this.H.get(Long.valueOf(B0));
                    if (arrayList == null) {
                        try {
                            HashMap hashMap = this.H;
                            Long valueOf = Long.valueOf(B0);
                            ArrayList arrayList2 = new ArrayList();
                            hashMap.put(valueOf, arrayList2);
                            arrayList = arrayList2;
                        } catch (Throwable th2) {
                            th = th2;
                            gacVar = this;
                            throw th;
                        }
                    }
                    if (arrayList.isEmpty()) {
                        aacVar = new aac();
                        arrayList.add(aacVar);
                    } else {
                        aacVar = (aac) arrayList.get(arrayList.size() - 1);
                    }
                    if (aacVar.b.contains(Integer.valueOf(z77Var.e1()))) {
                        return;
                    }
                    TLRPC.MessageMedia m1 = z77.m1(z77Var);
                    if (m1 instanceof TLRPC.TL_messageMediaPoll) {
                        dac a = dac.a((TLRPC.TL_messageMediaPoll) m1);
                        dac dacVar = z77Var.k.translatedPoll;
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
                            if (aacVar.g + length >= 25000 || aacVar.b.size() + 1 >= 20) {
                                gl.r(aacVar.a);
                                gl.d3(aacVar.a);
                                aacVar = new aac();
                                arrayList.add(aacVar);
                            }
                            lab labVar = aacVar.a;
                            if (labVar != null) {
                                gl.r(labVar);
                            }
                            this.x.add(Integer.valueOf(z77Var.e1()));
                            aacVar.b.add(Integer.valueOf(z77Var.e1()));
                            zd4.b("pending translation +" + z77Var.e1() + " poll message");
                            aacVar.c.add(new Pair(a, dacVar));
                            aacVar.d.add(w9cVar);
                            aacVar.e = str;
                            aacVar.g = aacVar.g + length;
                            aac aacVar2 = aacVar;
                            lab labVar2 = new lab((Object) this, B0, (Object) aacVar2, (byte) 10);
                            aacVar2.a = labVar2;
                            gl.e3(labVar2, aacVar2.f);
                            aacVar2.f /= 2;
                        } catch (Throwable th3) {
                            gacVar = this;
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
                gacVar = this;
                th = th;
                throw th;
            }
        }
    }

    public final void F(z77 z77Var, String str, vhc vhcVar) {
        byte b = 0;
        int hash = Objects.hash(Long.valueOf(z77.B0(z77Var.k)), Integer.valueOf(z77Var.e1()), Integer.valueOf(str != null ? 1 : 0));
        Integer valueOf = Integer.valueOf(hash);
        HashSet hashSet = this.G;
        if (hashSet.contains(valueOf)) {
            return;
        }
        hashSet.add(Integer.valueOf(hash));
        TLRPC.TL_messages_summarizeText tL_messages_summarizeText = new TLRPC.TL_messages_summarizeText();
        tL_messages_summarizeText.peer = fg7.s1(this.currentAccount).j1(z77.B0(z77Var.k));
        tL_messages_summarizeText.id = z77Var.e1();
        if (str != null) {
            tL_messages_summarizeText.flags |= 1;
            tL_messages_summarizeText.to_lang = D(str);
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequestTyped(tL_messages_summarizeText, new hc(b), new do1((Object) this, hash, (Object) vhcVar, (byte) 4));
    }

    public final void G(z77 z77Var, String str, y9c y9cVar) {
        HashMap hashMap;
        HashSet hashSet;
        cac cacVar;
        String str2;
        if (z77Var == null || z77Var.k == null || z77Var.e1() < 0) {
            return;
        }
        TLRPC.Message message = z77Var.k;
        int i = 0;
        boolean z = message.voiceTranscription != null && message.voiceTranscriptionFinal && message.voiceTranscriptionOpen;
        long B0 = z77.B0(message);
        if (z) {
            hashMap = this.F;
            hashSet = this.y;
        } else {
            hashMap = this.E;
            hashSet = this.x;
        }
        HashMap hashMap2 = hashMap;
        HashSet hashSet2 = hashSet;
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        TLRPC.Message message2 = z77Var.k;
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
                cacVar = new cac();
                arrayList.add(cacVar);
            } else {
                cacVar = (cac) arrayList.get(arrayList.size() - 1);
            }
            if (cacVar.b.contains(Integer.valueOf(z77Var.e1()))) {
                return;
            }
            TLRPC.Message message3 = z77Var.k;
            if (z) {
                String str4 = message3.voiceTranscription;
                if (str4 != null) {
                    i = str4.length();
                }
            } else if (message3 == null || (str2 = message3.message) == null) {
                CharSequence charSequence = z77Var.z;
                if (charSequence != null) {
                    i = charSequence.length();
                } else {
                    CharSequence charSequence2 = z77Var.v;
                    if (charSequence2 != null) {
                        i = charSequence2.length();
                    }
                }
            } else {
                i = str2.length();
            }
            if (cacVar.g + i >= 25000 || cacVar.b.size() + 1 >= 20) {
                gl.r(cacVar.a);
                gl.d3(cacVar.a);
                cacVar = new cac();
                arrayList.add(cacVar);
            }
            cac cacVar2 = cacVar;
            gt0 gt0Var = cacVar2.a;
            if (gt0Var != null) {
                gl.r(gt0Var);
            }
            hashSet2.add(Integer.valueOf(z77Var.e1()));
            cacVar2.b.add(Integer.valueOf(z77Var.e1()));
            zd4.b("pending translation +" + z77Var.e1() + " message");
            cacVar2.c.add(tL_textWithEntities);
            cacVar2.d.add(y9cVar);
            cacVar2.e = str;
            cacVar2.g += i;
            gt0 gt0Var2 = new gt0((Object) this, (Object) hashMap2, B0, (Object) cacVar2, z, (Object) hashSet2, (byte) 11);
            cacVar2.a = gt0Var2;
            gl.e3(gt0Var2, cacVar2.f);
            cacVar2.f /= 2;
        }
    }

    public final void H() {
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
                String l = l(keyAt);
                String str2 = l != null ? l : "null";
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
                zd4.g(e, true);
            }
        }
        fg7.s1(this.currentAccount).Y3.edit().putString("translating_dialog_languages2", sb.toString()).putStringSet("hidden_translation_at", hashSet).apply();
    }

    public final void I(long j, String str) {
        gac gacVar;
        long j2;
        String str2;
        Boolean bool;
        if (TextUtils.equals(l(j), str)) {
            return;
        }
        if (A(j)) {
            gacVar = this;
            j2 = j;
            str2 = str;
            gl.e3(new xf2((Object) gacVar, j2, (Object) str2, (byte) 9), 150L);
        } else {
            gacVar = this;
            j2 = j;
            str2 = str;
            synchronized (gacVar) {
                gacVar.d.put(Long.valueOf(j2), str2);
            }
        }
        gacVar.b(j2);
        synchronized (gacVar) {
            LongSparseArray longSparseArray = gacVar.a;
            bool = Boolean.FALSE;
            longSparseArray.put(j2, bool);
        }
        or7.f(gacVar.currentAccount).k(or7.P1, Long.valueOf(j2), bool);
        w8c.J0(str2);
    }

    public final void J(long j, boolean z, boolean z2) {
        TLRPC.TL_messages_togglePeerTranslations tL_messages_togglePeerTranslations = new TLRPC.TL_messages_togglePeerTranslations();
        tL_messages_togglePeerTranslations.peer = getMessagesController().j1(j);
        tL_messages_togglePeerTranslations.disabled = z;
        getConnectionsManager().sendRequest(tL_messages_togglePeerTranslations, null);
        TLRPC.ChatFull N0 = getMessagesController().N0(-j);
        if (N0 != null) {
            N0.translations_disabled = z;
            getMessagesStorage().P1(N0, true);
        }
        TLRPC.UserFull Y1 = getMessagesController().Y1(j);
        if (Y1 != null) {
            Y1.translations_disabled = z;
            getMessagesStorage().l2(Y1, true);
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
        H();
        if (z2) {
            return;
        }
        or7.f(this.currentAccount).k(or7.P1, Long.valueOf(j), Boolean.valueOf(A(j)));
    }

    public final boolean K(long j, boolean z) {
        boolean A = A(j);
        int i = or7.P1;
        boolean z2 = true;
        LongSparseArray longSparseArray = this.a;
        if (z) {
            if (!A) {
                Boolean bool = Boolean.TRUE;
                longSparseArray.put(j, bool);
                or7.f(this.currentAccount).k(i, Long.valueOf(j), bool);
            }
            z2 = false;
        } else {
            if (A) {
                Boolean bool2 = Boolean.FALSE;
                longSparseArray.put(j, bool2);
                or7.f(this.currentAccount).k(i, Long.valueOf(j), bool2);
                b(j);
            }
            z2 = false;
        }
        H();
        return z2;
    }

    public final void L(z77 z77Var, ze8 ze8Var) {
        if (z77Var == null || z77Var.k == null) {
            return;
        }
        h21 h21Var = new h21(z77Var);
        String B0 = w8c.B0();
        TLRPC.Message message = z77Var.k;
        if (message.translatedText != null && TextUtils.equals(message.translatedToLanguage, B0)) {
            ze8Var.run();
            return;
        }
        HashSet hashSet = this.M;
        if (hashSet.contains(h21Var)) {
            ze8Var.run();
            return;
        }
        hashSet.add(h21Var);
        TLRPC.TL_messages_translateText tL_messages_translateText = new TLRPC.TL_messages_translateText();
        tL_messages_translateText.flags |= 2;
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        TLRPC.Message message2 = z77Var.k;
        tL_textWithEntities.text = message2.message;
        ArrayList<TLRPC.MessageEntity> arrayList = message2.entities;
        tL_textWithEntities.entities = arrayList;
        if (arrayList == null) {
            tL_textWithEntities.entities = new ArrayList<>();
        }
        tL_messages_translateText.text.add(tL_textWithEntities);
        tL_messages_translateText.to_lang = D(B0);
        getConnectionsManager().sendRequest(tL_messages_translateText, new fd7(this, z77Var, B0, h21Var, ze8Var, System.currentTimeMillis(), tL_textWithEntities));
    }

    public final void M(long j) {
        boolean z;
        if (u(j) && s(j)) {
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
                H();
                or7.f(this.currentAccount).k(or7.P1, Long.valueOf(j), Boolean.valueOf(A(j)));
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        if (android.text.TextUtils.equals(r0.translatedToLanguage, w8c.B0()) != false) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(z77 z77Var, String str) {
        String str2;
        TLRPC.Message message = z77Var.k;
        if (message != null && (str2 = message.originalLanguage) != null) {
            str = str2;
        }
        if (message == null || TextUtils.isEmpty(message.message)) {
            return false;
        }
        if (str == null) {
            TLRPC.Message message2 = z77Var.k;
            if (message2.translatedText != null) {
            }
        }
        if (str == null || v(z77Var.k.originalLanguage)) {
            return false;
        }
        return !z77Var.L2;
    }

    public final void b(long j) {
        synchronized (this) {
            ArrayList arrayList = (ArrayList) this.E.get(Long.valueOf(j));
            if (arrayList != null) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    cac cacVar = (cac) obj;
                    gl.r(cacVar.a);
                    if (cacVar.h != -1) {
                        getConnectionsManager().cancelRequest(cacVar.h, true);
                        ArrayList arrayList2 = cacVar.b;
                        int size2 = arrayList2.size();
                        int i2 = 0;
                        while (i2 < size2) {
                            Object obj2 = arrayList2.get(i2);
                            i2++;
                            this.x.remove((Integer) obj2);
                        }
                    }
                }
                this.E.remove(Long.valueOf(j));
            }
            ArrayList arrayList3 = (ArrayList) this.F.get(Long.valueOf(j));
            if (arrayList3 != null) {
                int size3 = arrayList3.size();
                int i3 = 0;
                while (i3 < size3) {
                    Object obj3 = arrayList3.get(i3);
                    i3++;
                    cac cacVar2 = (cac) obj3;
                    gl.r(cacVar2.a);
                    if (cacVar2.h != -1) {
                        getConnectionsManager().cancelRequest(cacVar2.h, true);
                        ArrayList arrayList4 = cacVar2.b;
                        int size4 = arrayList4.size();
                        int i4 = 0;
                        while (i4 < size4) {
                            Object obj4 = arrayList4.get(i4);
                            i4++;
                            this.y.remove((Integer) obj4);
                        }
                    }
                }
                this.F.remove(Long.valueOf(j));
            }
            ArrayList arrayList5 = (ArrayList) this.H.get(Long.valueOf(j));
            if (arrayList5 != null) {
                int size5 = arrayList5.size();
                int i5 = 0;
                while (i5 < size5) {
                    Object obj5 = arrayList5.get(i5);
                    i5++;
                    aac aacVar = (aac) obj5;
                    gl.r(aacVar.a);
                    if (aacVar.h != -1) {
                        getConnectionsManager().cancelRequest(aacVar.h, true);
                        ArrayList arrayList6 = aacVar.b;
                        int size6 = arrayList6.size();
                        int i6 = 0;
                        while (i6 < size6) {
                            Object obj6 = arrayList6.get(i6);
                            i6++;
                            this.x.remove((Integer) obj6);
                        }
                    }
                }
                this.H.remove(Long.valueOf(j));
            }
            ArrayList arrayList7 = (ArrayList) this.I.get(Long.valueOf(j));
            if (arrayList7 != null) {
                int size7 = arrayList7.size();
                int i7 = 0;
                while (i7 < size7) {
                    Object obj7 = arrayList7.get(i7);
                    i7++;
                    bac bacVar = (bac) obj7;
                    gl.r(bacVar.a);
                    if (bacVar.f != -1) {
                        getConnectionsManager().cancelRequest(bacVar.f, true);
                        ArrayList arrayList8 = bacVar.b;
                        int size8 = arrayList8.size();
                        int i8 = 0;
                        while (i8 < size8) {
                            Object obj8 = arrayList8.get(i8);
                            i8++;
                            this.x.remove((Integer) obj8);
                        }
                    }
                }
                this.I.remove(Long.valueOf(j));
            }
        }
    }

    public final void c(long j) {
        if (u(j)) {
            d(j);
        }
    }

    public final void d(long j) {
        if (((Boolean) this.a.get(j, Boolean.valueOf(p(j)))).booleanValue()) {
            getMessagesStorage().a.c(new q9c(this, j, (byte) 1));
        }
    }

    public final void e(z77 z77Var) {
        TLRPC.Message message;
        String str;
        String str2;
        if (z77Var == null || (message = z77Var.k) == null) {
            return;
        }
        long B0 = z77.B0(message);
        Long valueOf = Long.valueOf(B0);
        HashMap hashMap = this.c;
        fac facVar = (fac) hashMap.get(valueOf);
        if (facVar == null) {
            Long valueOf2 = Long.valueOf(B0);
            fac facVar2 = new fac();
            facVar2.a = new HashSet();
            facVar2.b = new HashSet();
            facVar2.c = new HashSet();
            hashMap.put(valueOf2, facVar2);
            facVar = facVar2;
        }
        HashSet hashSet = facVar.c;
        HashSet hashSet2 = facVar.a;
        HashSet hashSet3 = facVar.b;
        byte b = 0;
        boolean z = x(z77Var) && ((str2 = z77Var.k.originalLanguage) == null || "und".equals(str2));
        boolean z2 = (!x(z77Var) || (str = z77Var.k.originalLanguage) == null || "und".equals(str) || v(z77Var.k.originalLanguage)) ? false : true;
        if (z) {
            hashSet3.add(Integer.valueOf(z77Var.e1()));
        } else {
            (z2 ? hashSet2 : hashSet).add(Integer.valueOf(z77Var.e1()));
        }
        if (!z) {
            this.e.put(Long.valueOf(B0), z77Var.k.originalLanguage);
        }
        int size = hashSet2.size();
        int size2 = hashSet3.size();
        int size3 = size + size2 + hashSet.size();
        boolean p = p(B0);
        if (size3 >= (p ? 2 : 6)) {
            if (p) {
                if (size < 2.0f) {
                    return;
                }
            } else if (size / (size + r4) < 0.6f) {
                return;
            }
            if (size2 / size3 < (p ? 0.8f : 0.65f)) {
                this.b.add(Long.valueOf(B0));
                hashMap.remove(Long.valueOf(B0));
                gl.e3(new q9c(this, B0, b), 450L);
            }
        }
    }

    public final void f() {
        synchronized (this) {
            this.c.clear();
            ArrayList arrayList = new ArrayList();
            Iterator it = this.b.iterator();
            while (it.hasNext()) {
                Long l = (Long) it.next();
                long longValue = l.longValue();
                String str = (String) this.e.get(l);
                if (str != null && v(str)) {
                    b(longValue);
                    this.a.remove(longValue);
                    arrayList.add(l);
                }
            }
            this.b.clear();
            H();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                Long l2 = (Long) obj;
                l2.getClass();
                or7.f(this.currentAccount).k(or7.P1, l2, Boolean.FALSE);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20, types: [y9c] */
    /* JADX WARN: Type inference failed for: r0v21, types: [w9c] */
    public final void g(z77 z77Var, boolean z, final boolean z2) {
        TLRPC.Message message;
        final z77 z77Var2;
        dac dacVar;
        bac bacVar;
        dac dacVar2;
        z77 z77Var3;
        if (z77Var == null || (message = z77Var.k) == null) {
            return;
        }
        final long B0 = z77.B0(message);
        r7 = null;
        r7 = null;
        String str = null;
        if (z) {
            TLRPC.Message message2 = z77Var.k;
            if (message2.summarizedOpen && message2.summaryText == null && !A(z77.B0(message2))) {
                v9c v9cVar = new v9c((Object) this, (Object) z77Var, B0, (byte) 0);
                B0 = B0;
                F(z77Var, null, v9cVar);
            }
        }
        if (u(B0)) {
            if (!z2 && (z77Var3 = z77Var.C) != null) {
                g(z77Var3, z, true);
            }
            if (x(z77Var)) {
                if (!A(B0)) {
                    TLRPC.Message message3 = z77Var.k;
                    if (message3 != null) {
                        if (!TextUtils.isEmpty(message3.message)) {
                            str = z77Var.k.message;
                        } else if (z77Var.D == 36 && !TextUtils.isEmpty(z77Var.v)) {
                            str = z77Var.v.toString();
                        }
                    }
                    if (!x(z77Var) || z77Var.k == null || TextUtils.isEmpty(str)) {
                        return;
                    }
                    TLRPC.Message message4 = z77Var.k;
                    if (message4.originalLanguage != null) {
                        e(z77Var);
                        return;
                    }
                    long B02 = z77.B0(message4);
                    int hash = Objects.hash(Long.valueOf(z77.B0(z77Var.k)), Integer.valueOf(z77Var.e1()));
                    if (s(B02) || this.w.contains(Integer.valueOf(hash))) {
                        return;
                    }
                    this.w.add(Integer.valueOf(hash));
                    Utilities.d.c(new n9c(this, str, z77Var, B02, hash, (byte) 0));
                    return;
                }
                if (y(B0)) {
                    return;
                }
                String l = l(B0);
                if (!z2 && z77Var.D != 36) {
                    TLRPC.Message message5 = z77Var.k;
                    if ((((message5.voiceTranscriptionOpen && message5.voiceTranscriptionFinal) ? message5.translatedVoiceTranscription : message5.translatedText) == null && message5.translatedPoll == null) || (((dacVar2 = message5.translatedPoll) != null && !dac.b(z77Var, dacVar2)) || !l.equals(z77Var.k.translatedToLanguage))) {
                        int e1 = z77Var.e1();
                        HashMap hashMap = (HashMap) this.f.get(Long.valueOf(B0));
                        z77 z77Var4 = hashMap != null ? (z77) hashMap.get(Integer.valueOf(e1)) : null;
                        if (z77Var4 != null) {
                            TLRPC.Message message6 = z77Var.k;
                            TLRPC.Message message7 = z77Var4.k;
                            message6.translatedToLanguage = message7.translatedToLanguage;
                            message6.translatedText = message7.translatedText;
                            message6.translatedPoll = message7.translatedPoll;
                            z77Var2 = z77Var4;
                            if (z || !A(B0)) {
                            }
                            int i = z77Var2.D;
                            TLRPC.Message message8 = z77Var2.k;
                            if (i != 36) {
                                if (message8.summarizedOpen) {
                                    if (message8.translatedSummaryText == null || !l.equals(message8.translatedSummaryLanguage)) {
                                        F(z77Var2, l, new x9c((Object) this, (Object) z77Var2, (Object) l, B0, (byte) 0));
                                        return;
                                    }
                                    return;
                                }
                                if (!(((message8.voiceTranscriptionOpen && message8.voiceTranscriptionFinal) ? message8.translatedVoiceTranscription : message8.translatedText) == null && message8.translatedPoll == null) && (((dacVar = message8.translatedPoll) == null || dac.b(z77Var2, dacVar)) && l.equals(z77Var2.k.translatedToLanguage))) {
                                    if (z2) {
                                        B(z77Var2);
                                        return;
                                    }
                                    return;
                                } else {
                                    or7.f(this.currentAccount).k(or7.N1, z77Var2);
                                    if (!(z77.m1(z77Var2) instanceof TLRPC.TL_messageMediaPoll)) {
                                        G(z77Var2, l, new shc() { // from class: y9c
                                            @Override // shc
                                            public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
                                                Boolean bool = (Boolean) obj;
                                                Integer num = (Integer) obj2;
                                                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj3;
                                                String str2 = (String) obj4;
                                                z77 z77Var5 = z77Var2;
                                                if (z77Var5.e1() != num.intValue()) {
                                                    zd4.d("wtf, asked to translate " + z77Var5.e1() + " but got " + num + "!");
                                                }
                                                z77Var5.k.translatedToLanguage = str2;
                                                boolean booleanValue = bool.booleanValue();
                                                TLRPC.Message message9 = z77Var5.k;
                                                if (booleanValue) {
                                                    message9.translatedVoiceTranscription = tL_textWithEntities;
                                                } else {
                                                    message9.translatedText = tL_textWithEntities;
                                                }
                                                message9.translatedPoll = null;
                                                gac gacVar = gac.this;
                                                if (z2) {
                                                    gacVar.B(z77Var5);
                                                }
                                                vi7 messagesStorage = gacVar.getMessagesStorage();
                                                TLRPC.Message message10 = z77Var5.k;
                                                long j = B0;
                                                messagesStorage.Z1(j, message10);
                                                or7.f(gacVar.currentAccount).k(or7.M1, z77Var5);
                                                ArrayList arrayList = (ArrayList) gacVar.n.S.f(j);
                                                if (arrayList != null) {
                                                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                                        z77 z77Var6 = (z77) arrayList.get(i2);
                                                        if (z77Var6 != null && z77Var6.e1() == z77Var5.e1()) {
                                                            z77Var6.k.translatedToLanguage = str2;
                                                            boolean booleanValue2 = bool.booleanValue();
                                                            TLRPC.Message message11 = z77Var6.k;
                                                            if (booleanValue2) {
                                                                message11.translatedVoiceTranscription = tL_textWithEntities;
                                                            } else {
                                                                message11.translatedText = tL_textWithEntities;
                                                            }
                                                            message11.translatedPoll = null;
                                                            if (z77Var6.f6(false)) {
                                                                or7.f(gacVar.currentAccount).k(2, 0);
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                    }
                                                }
                                            }
                                        });
                                        return;
                                    } else {
                                        final byte b = 1;
                                        E(z77Var2, l, new qhc(this) { // from class: w9c
                                            public final /* synthetic */ gac b;

                                            {
                                                this.b = this;
                                            }

                                            @Override // qhc
                                            public final void a(Object obj, Object obj2, Object obj3) {
                                                byte b2 = b;
                                                long j = B0;
                                                boolean z3 = z2;
                                                z77 z77Var5 = z77Var2;
                                                gac gacVar = this.b;
                                                switch (b2) {
                                                    case 0:
                                                        Integer num = (Integer) obj;
                                                        TL_iv.RichMessage richMessage = (TL_iv.RichMessage) obj2;
                                                        String str2 = (String) obj3;
                                                        if (z77Var5.e1() != num.intValue()) {
                                                            zd4.d("wtf, asked to translate " + z77Var5.e1() + " rich message but got " + num + "!");
                                                        }
                                                        TLRPC.Message message9 = z77Var5.k;
                                                        message9.translatedToLanguage = str2;
                                                        message9.translatedText = null;
                                                        message9.translatedVoiceTranscription = null;
                                                        message9.translatedPoll = null;
                                                        message9.translatedRichMessage = richMessage;
                                                        if (z3) {
                                                            gacVar.B(z77Var5);
                                                        }
                                                        gacVar.getMessagesStorage().Z1(j, z77Var5.k);
                                                        or7.f(gacVar.currentAccount).k(or7.M1, z77Var5);
                                                        ArrayList arrayList = (ArrayList) gacVar.n.S.f(j);
                                                        if (arrayList != null) {
                                                            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                                                z77 z77Var6 = (z77) arrayList.get(i2);
                                                                if (z77Var6 != null && z77Var6.e1() == z77Var5.e1()) {
                                                                    TLRPC.Message message10 = z77Var6.k;
                                                                    message10.translatedToLanguage = str2;
                                                                    message10.translatedRichMessage = richMessage;
                                                                    if (z77Var6.f6(false)) {
                                                                        or7.f(gacVar.currentAccount).k(2, 0);
                                                                        break;
                                                                    }
                                                                }
                                                            }
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        Integer num2 = (Integer) obj;
                                                        dac dacVar3 = (dac) obj2;
                                                        String str3 = (String) obj3;
                                                        if (z77Var5.e1() != num2.intValue()) {
                                                            zd4.d("wtf, asked to translate " + z77Var5.e1() + " poll but got " + num2 + "!");
                                                        }
                                                        TLRPC.Message message11 = z77Var5.k;
                                                        message11.translatedToLanguage = str3;
                                                        message11.translatedText = null;
                                                        message11.translatedVoiceTranscription = null;
                                                        message11.translatedPoll = dacVar3;
                                                        if (z3) {
                                                            gacVar.B(z77Var5);
                                                        }
                                                        gacVar.getMessagesStorage().Z1(j, z77Var5.k);
                                                        or7.f(gacVar.currentAccount).k(or7.M1, z77Var5);
                                                        ArrayList arrayList2 = (ArrayList) gacVar.n.S.f(j);
                                                        if (arrayList2 != null) {
                                                            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                                                z77 z77Var7 = (z77) arrayList2.get(i3);
                                                                if (z77Var7 != null && z77Var7.e1() == z77Var5.e1()) {
                                                                    TLRPC.Message message12 = z77Var7.k;
                                                                    message12.translatedToLanguage = str3;
                                                                    message12.translatedText = null;
                                                                    message12.translatedVoiceTranscription = null;
                                                                    message12.translatedPoll = dacVar3;
                                                                    if (z77Var7.f6(false)) {
                                                                        or7.f(gacVar.currentAccount).k(2, 0);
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
                                }
                            }
                            if (message8.translatedRichMessage == null || !l.equals(message8.translatedToLanguage)) {
                                or7.f(this.currentAccount).k(or7.N1, z77Var2);
                                final byte b2 = 0;
                                qhc qhcVar = new qhc(this) { // from class: w9c
                                    public final /* synthetic */ gac b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // qhc
                                    public final void a(Object obj, Object obj2, Object obj3) {
                                        byte b22 = b2;
                                        long j = B0;
                                        boolean z3 = z2;
                                        z77 z77Var5 = z77Var2;
                                        gac gacVar = this.b;
                                        switch (b22) {
                                            case 0:
                                                Integer num = (Integer) obj;
                                                TL_iv.RichMessage richMessage = (TL_iv.RichMessage) obj2;
                                                String str2 = (String) obj3;
                                                if (z77Var5.e1() != num.intValue()) {
                                                    zd4.d("wtf, asked to translate " + z77Var5.e1() + " rich message but got " + num + "!");
                                                }
                                                TLRPC.Message message9 = z77Var5.k;
                                                message9.translatedToLanguage = str2;
                                                message9.translatedText = null;
                                                message9.translatedVoiceTranscription = null;
                                                message9.translatedPoll = null;
                                                message9.translatedRichMessage = richMessage;
                                                if (z3) {
                                                    gacVar.B(z77Var5);
                                                }
                                                gacVar.getMessagesStorage().Z1(j, z77Var5.k);
                                                or7.f(gacVar.currentAccount).k(or7.M1, z77Var5);
                                                ArrayList arrayList = (ArrayList) gacVar.n.S.f(j);
                                                if (arrayList != null) {
                                                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                                        z77 z77Var6 = (z77) arrayList.get(i2);
                                                        if (z77Var6 != null && z77Var6.e1() == z77Var5.e1()) {
                                                            TLRPC.Message message10 = z77Var6.k;
                                                            message10.translatedToLanguage = str2;
                                                            message10.translatedRichMessage = richMessage;
                                                            if (z77Var6.f6(false)) {
                                                                or7.f(gacVar.currentAccount).k(2, 0);
                                                                break;
                                                            }
                                                        }
                                                    }
                                                    break;
                                                }
                                                break;
                                            default:
                                                Integer num2 = (Integer) obj;
                                                dac dacVar3 = (dac) obj2;
                                                String str3 = (String) obj3;
                                                if (z77Var5.e1() != num2.intValue()) {
                                                    zd4.d("wtf, asked to translate " + z77Var5.e1() + " poll but got " + num2 + "!");
                                                }
                                                TLRPC.Message message11 = z77Var5.k;
                                                message11.translatedToLanguage = str3;
                                                message11.translatedText = null;
                                                message11.translatedVoiceTranscription = null;
                                                message11.translatedPoll = dacVar3;
                                                if (z3) {
                                                    gacVar.B(z77Var5);
                                                }
                                                gacVar.getMessagesStorage().Z1(j, z77Var5.k);
                                                or7.f(gacVar.currentAccount).k(or7.M1, z77Var5);
                                                ArrayList arrayList2 = (ArrayList) gacVar.n.S.f(j);
                                                if (arrayList2 != null) {
                                                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                                        z77 z77Var7 = (z77) arrayList2.get(i3);
                                                        if (z77Var7 != null && z77Var7.e1() == z77Var5.e1()) {
                                                            TLRPC.Message message12 = z77Var7.k;
                                                            message12.translatedToLanguage = str3;
                                                            message12.translatedText = null;
                                                            message12.translatedVoiceTranscription = null;
                                                            message12.translatedPoll = dacVar3;
                                                            if (z77Var7.f6(false)) {
                                                                or7.f(gacVar.currentAccount).k(2, 0);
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
                                if (z77Var2.k == null || z77Var2.e1() < 0) {
                                    return;
                                }
                                TLRPC.Message message9 = z77Var2.k;
                                if (message9.rich_message != null) {
                                    long B03 = z77.B0(message9);
                                    synchronized (this) {
                                        ArrayList arrayList = (ArrayList) this.I.get(Long.valueOf(B03));
                                        if (arrayList == null) {
                                            HashMap hashMap2 = this.I;
                                            Long valueOf = Long.valueOf(B03);
                                            ArrayList arrayList2 = new ArrayList();
                                            hashMap2.put(valueOf, arrayList2);
                                            arrayList = arrayList2;
                                        }
                                        if (arrayList.isEmpty()) {
                                            bacVar = new bac();
                                            arrayList.add(bacVar);
                                        } else {
                                            bacVar = (bac) arrayList.get(arrayList.size() - 1);
                                        }
                                        if (bacVar.b.contains(Integer.valueOf(z77Var2.e1()))) {
                                            return;
                                        }
                                        if (bacVar.b.size() + 1 >= 20) {
                                            gl.r(bacVar.a);
                                            gl.d3(bacVar.a);
                                            bacVar = new bac();
                                            arrayList.add(bacVar);
                                        }
                                        lab labVar = bacVar.a;
                                        if (labVar != null) {
                                            gl.r(labVar);
                                        }
                                        this.x.add(Integer.valueOf(z77Var2.e1()));
                                        bacVar.b.add(Integer.valueOf(z77Var2.e1()));
                                        zd4.b("pending translation +" + z77Var2.e1() + " rich message");
                                        bacVar.c.add(qhcVar);
                                        bacVar.d = l;
                                        bac bacVar2 = bacVar;
                                        lab labVar2 = new lab((Object) this, B03, (Object) bacVar2, (byte) 9);
                                        bacVar2.a = labVar2;
                                        gl.e3(labVar2, bacVar2.e);
                                        bacVar2.e /= 2;
                                        return;
                                    }
                                }
                                return;
                            }
                            return;
                        }
                    }
                }
                z77Var2 = z77Var;
                if (z) {
                }
            }
        }
    }

    public final void h() {
        synchronized (this) {
            for (ArrayList arrayList : this.E.values()) {
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        cac cacVar = (cac) obj;
                        gl.r(cacVar.a);
                        if (cacVar.h != -1) {
                            getConnectionsManager().cancelRequest(cacVar.h, true);
                            ArrayList arrayList2 = cacVar.b;
                            int size2 = arrayList2.size();
                            int i2 = 0;
                            while (i2 < size2) {
                                Object obj2 = arrayList2.get(i2);
                                i2++;
                                this.x.remove((Integer) obj2);
                            }
                        }
                    }
                }
            }
            for (ArrayList arrayList3 : this.F.values()) {
                if (arrayList3 != null) {
                    int size3 = arrayList3.size();
                    int i3 = 0;
                    while (i3 < size3) {
                        Object obj3 = arrayList3.get(i3);
                        i3++;
                        cac cacVar2 = (cac) obj3;
                        gl.r(cacVar2.a);
                        if (cacVar2.h != -1) {
                            getConnectionsManager().cancelRequest(cacVar2.h, true);
                            ArrayList arrayList4 = cacVar2.b;
                            int size4 = arrayList4.size();
                            int i4 = 0;
                            while (i4 < size4) {
                                Object obj4 = arrayList4.get(i4);
                                i4++;
                                this.y.remove((Integer) obj4);
                            }
                        }
                    }
                }
            }
            for (ArrayList arrayList5 : this.H.values()) {
                if (arrayList5 != null) {
                    int size5 = arrayList5.size();
                    int i5 = 0;
                    while (i5 < size5) {
                        Object obj5 = arrayList5.get(i5);
                        i5++;
                        aac aacVar = (aac) obj5;
                        gl.r(aacVar.a);
                        if (aacVar.h != -1) {
                            getConnectionsManager().cancelRequest(aacVar.h, true);
                            ArrayList arrayList6 = aacVar.b;
                            int size6 = arrayList6.size();
                            int i6 = 0;
                            while (i6 < size6) {
                                Object obj6 = arrayList6.get(i6);
                                i6++;
                                this.x.remove((Integer) obj6);
                            }
                        }
                    }
                }
            }
            for (ArrayList arrayList7 : this.I.values()) {
                if (arrayList7 != null) {
                    int size7 = arrayList7.size();
                    int i7 = 0;
                    while (i7 < size7) {
                        Object obj7 = arrayList7.get(i7);
                        i7++;
                        bac bacVar = (bac) obj7;
                        gl.r(bacVar.a);
                        if (bacVar.f != -1) {
                            getConnectionsManager().cancelRequest(bacVar.f, true);
                            ArrayList arrayList8 = bacVar.b;
                            int size8 = arrayList8.size();
                            int i8 = 0;
                            while (i8 < size8) {
                                Object obj8 = arrayList8.get(i8);
                                i8++;
                                this.x.remove((Integer) obj8);
                            }
                        }
                    }
                }
            }
        }
        fg7.s1(this.currentAccount).Y3.edit().remove("translating_dialog_languages2").remove("hidden_translation_at").apply();
        this.a.clear();
        this.b.clear();
        this.c.clear();
        this.d.clear();
        this.e.clear();
        this.f.clear();
        this.h.clear();
        this.x.clear();
        this.y.clear();
    }

    public final void j(z77 z77Var, cq2 cq2Var) {
        TLRPC.Message message = z77Var.k;
        if (message == null || TextUtils.isEmpty(message.message)) {
            return;
        }
        if (!TextUtils.isEmpty(z77Var.k.originalLanguage)) {
            cq2Var.a(z77Var.k.originalLanguage);
            return;
        }
        h21 h21Var = new h21(z77Var);
        HashSet hashSet = this.L;
        if (hashSet.contains(h21Var)) {
            return;
        }
        hashSet.add(h21Var);
        mxe.b(z77Var.k.message, new m9c(this, z77Var, h21Var, cq2Var), new m9c(this, z77Var, h21Var, cq2Var), false);
    }

    public final void k(TL_stories.StoryItem storyItem) {
        String str;
        if (storyItem == null || storyItem.detectedLng != null || (str = storyItem.caption) == null || str.length() == 0) {
            return;
        }
        eac eacVar = new eac();
        HashSet hashSet = this.J;
        if (hashSet.contains(eacVar)) {
            return;
        }
        hashSet.add(eacVar);
        mxe.b(storyItem.caption, new u9c(this, storyItem, eacVar), new u9c(this, storyItem, eacVar), false);
    }

    public final String l(long j) {
        String str = (String) this.d.get(Long.valueOf(j));
        if (str == null && ((str = w8c.B0()) == null || str.equals((String) this.e.get(Long.valueOf(j))))) {
            str = i();
        }
        return "nb".equals(str) ? "no" : str;
    }

    public final void o(z77 z77Var) {
        TLRPC.Message message = z77Var.k;
        if (message != null) {
            long B0 = z77.B0(message);
            if (u(B0)) {
                TLRPC.Message message2 = z77Var.k;
                message2.translatedToLanguage = null;
                message2.translatedText = null;
                message2.translatedVoiceTranscription = null;
                message2.translatedPoll = null;
                message2.summaryText = null;
                message2.translatedSummaryText = null;
                message2.translatedSummaryLanguage = null;
                getMessagesStorage().Z1(B0, z77Var.k);
                gl.d3(new xf2((Object) this, (Object) z77Var, B0, (byte) 8));
            }
        }
    }

    public final boolean p(long j) {
        TLRPC.Chat M0;
        return s(j) && (M0 = getMessagesController().M0(Long.valueOf(-j))) != null && M0.autotranslation;
    }

    public final boolean q() {
        if (!getMessagesController().M2()) {
            return false;
        }
        Boolean bool = this.r;
        if (bool == null) {
            bool = Boolean.valueOf(this.n.Y3.getBoolean("translate_chat_button", true));
            this.r = bool;
        }
        return bool.booleanValue();
    }

    public final boolean r() {
        if (!getMessagesController().N2()) {
            return false;
        }
        Boolean bool = this.s;
        if (bool == null) {
            bool = Boolean.valueOf(this.n.Y3.getBoolean("translate_button", fg7.e1().getBoolean("translate_button", false)));
            this.s = bool;
        }
        return bool.booleanValue();
    }

    public final boolean s(long j) {
        return this.b.contains(Long.valueOf(j)) && u(j) && !bh3.B(j) && getUserConfig().e() != j;
    }

    public final boolean t() {
        return q() && dgc.h(this.currentAccount).p();
    }

    public final boolean u(long j) {
        if (!q()) {
            return false;
        }
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
        if (dgc.h(this.currentAccount).p()) {
            return true;
        }
        return M0 != null && M0.autotranslation;
    }

    public final boolean v(String str) {
        if (getUserConfig().p()) {
            return zi9.c0().contains(str);
        }
        try {
            return TextUtils.equals(ue6.D0().B.f, str);
        } catch (Exception unused) {
            return false;
        }
    }

    public final boolean y(long j) {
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

    /* JADX WARN: Code restructure failed: missing block: B:30:0x006f, code lost:
    
        if (A(z77.B0(r8.k)) != false) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean z(z77 z77Var) {
        TLRPC.Message message;
        boolean z = true;
        if (z77Var != null && (message = z77Var.k) != null && message.summarizedOpen) {
            return this.G.contains(Integer.valueOf(Objects.hash(Long.valueOf(z77.B0(message)), Integer.valueOf(z77Var.e1()), Integer.valueOf(A(z77.B0(z77Var.k)) ? 1 : 0))));
        }
        synchronized (this) {
            if (z77Var != null) {
                TLRPC.Message message2 = z77Var.k;
                if (message2 != null) {
                    if (((message2.voiceTranscriptionOpen && message2.voiceTranscriptionFinal) ? this.y : this.x).contains(Integer.valueOf(z77Var.e1()))) {
                    }
                }
            }
            z = false;
        }
        return z;
    }
}
