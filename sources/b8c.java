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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class b8c extends rg0 {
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
    public final ye7 n;
    public Boolean r;
    public Boolean s;
    public final ArrayList w;
    public final HashSet x;
    public final HashSet y;

    public b8c(ye7 ye7Var) {
        super(ye7Var.currentAccount);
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
        this.n = ye7Var;
        hm.d3(new l0c(this, (byte) 7), 150L);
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
        String str = nd6.D0().B.f;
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
            u7c u7cVar = new u7c();
            String str = (String) list.get(i);
            u7cVar.a = str;
            if ("no".equals(str)) {
                u7cVar.a = "nb";
            }
            u7cVar.b = s6c.F0(s6c.K0(u7cVar.a, null, null));
            u7cVar.c = s6c.F0(s6c.S0(u7cVar.a, true));
            if (u7cVar.b != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(u7cVar.b);
                sb.append(" ");
                String str2 = u7cVar.c;
                if (str2 == null) {
                    str2 = "";
                }
                sb.append(str2);
                u7cVar.d = sb.toString().toLowerCase();
                arrayList.add(u7cVar);
            }
            i++;
        }
        if (Build.VERSION.SDK_INT < 24) {
            Collections.sort(arrayList, Comparator$-CC.comparing(new x00((byte) 16)));
            return arrayList;
        }
        final Collator collator = Collator.getInstance(Locale.getDefault());
        Collections.sort(arrayList, new Comparator() { // from class: j7c
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int compare;
                compare = collator.compare(((u7c) obj).b, ((u7c) obj2).b);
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
                linkedHashSet2.add(nd6.D0().B.f);
            } catch (Exception e) {
                fd4.g(e, true);
            }
            try {
                linkedHashSet2.add(Resources.getSystem().getConfiguration().locale.getLanguage());
            } catch (Exception e2) {
                fd4.g(e2, true);
            }
            try {
                linkedHashSet2.addAll(yg9.c0());
            } catch (Exception e3) {
                fd4.g(e3, true);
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
                            if (s6c.K0(locale, null, null) != null) {
                                linkedHashSet2.add(locale);
                            }
                        }
                    }
                }
            } catch (Exception e4) {
                fd4.g(e4, true);
            }
            P = linkedHashSet2;
            linkedHashSet = linkedHashSet2;
        }
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            String str2 = (String) it2.next();
            if (!TextUtils.equals(str2, str) && (!"no".equals(str) || !"nb".equals(str2))) {
                if (!"nb".equals(str) || !"no".equals(str2)) {
                    u7c u7cVar = new u7c();
                    u7cVar.a = str2;
                    if ("no".equals(str2)) {
                        u7cVar.a = "nb";
                    }
                    u7cVar.b = s6c.F0(s6c.K0(u7cVar.a, null, null));
                    u7cVar.c = s6c.F0(s6c.S0(u7cVar.a, true));
                    if (u7cVar.b != null) {
                        u7cVar.d = (u7cVar.b + " " + u7cVar.c).toLowerCase();
                        arrayList.add(u7cVar);
                    }
                }
            }
        }
        return arrayList;
    }

    public static boolean w(s67 s67Var) {
        TLRPC.Message message;
        if (s67Var == null || (message = s67Var.k) == null || message.summary_from_language == null || s67Var.O3() || s67Var.G0 || s67Var.q4()) {
            return false;
        }
        int i = s67Var.D;
        return (i == 0 || i == 3 || i == 1 || i == 9 || i == 14 || i == 17) && !TextUtils.isEmpty(s67Var.k.message) && s67Var.k.message.length() > 100;
    }

    public static boolean x(s67 s67Var) {
        if (s67Var == null || s67Var.k == null || s67Var.O3() || s67Var.G0 || s67Var.q4() || (s67.m1(s67Var) instanceof TLRPC.TL_messageMediaWidget)) {
            return false;
        }
        int i = s67Var.D;
        if (i != 0 && i != 3 && i != 1 && i != 2 && i != 5 && i != 9 && i != 14 && i != 17 && i != 36) {
            return false;
        }
        if (TextUtils.isEmpty(s67Var.k.message) && !(s67.m1(s67Var) instanceof TLRPC.TL_messageMediaPoll)) {
            TLRPC.Message message = s67Var.k;
            if (message.rich_message == null && (!message.voiceTranscriptionOpen || TextUtils.isEmpty(message.voiceTranscription) || !s67Var.k.voiceTranscriptionFinal)) {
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

    public final void B(s67 s67Var) {
        if (s67Var == null) {
            return;
        }
        Long valueOf = Long.valueOf(s67.B0(s67Var.k));
        HashMap hashMap = this.f;
        HashMap hashMap2 = (HashMap) hashMap.get(valueOf);
        if (hashMap2 == null) {
            Long valueOf2 = Long.valueOf(s67.B0(s67Var.k));
            HashMap hashMap3 = new HashMap();
            hashMap.put(valueOf2, hashMap3);
            hashMap2 = hashMap3;
        }
        hashMap2.put(Integer.valueOf(s67Var.e1()), s67Var);
    }

    public final void E(s67 s67Var, String str, r7c r7cVar) {
        b8c b8cVar;
        Throwable th;
        v7c v7cVar;
        if (s67Var == null || s67Var.e1() < 0) {
            return;
        }
        long B0 = s67.B0(s67Var.k);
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
                            b8cVar = this;
                            throw th;
                        }
                    }
                    if (arrayList.isEmpty()) {
                        v7cVar = new v7c();
                        arrayList.add(v7cVar);
                    } else {
                        v7cVar = (v7c) arrayList.get(arrayList.size() - 1);
                    }
                    if (v7cVar.b.contains(Integer.valueOf(s67Var.e1()))) {
                        return;
                    }
                    TLRPC.MessageMedia m1 = s67.m1(s67Var);
                    if (m1 instanceof TLRPC.TL_messageMediaPoll) {
                        y7c a = y7c.a((TLRPC.TL_messageMediaPoll) m1);
                        y7c y7cVar = s67Var.k.translatedPoll;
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
                            if (v7cVar.g + length >= 25000 || v7cVar.b.size() + 1 >= 20) {
                                hm.r(v7cVar.a);
                                hm.c3(v7cVar.a);
                                v7cVar = new v7c();
                                arrayList.add(v7cVar);
                            }
                            g8b g8bVar = v7cVar.a;
                            if (g8bVar != null) {
                                hm.r(g8bVar);
                            }
                            this.x.add(Integer.valueOf(s67Var.e1()));
                            v7cVar.b.add(Integer.valueOf(s67Var.e1()));
                            fd4.b("pending translation +" + s67Var.e1() + " poll message");
                            v7cVar.c.add(new Pair(a, y7cVar));
                            v7cVar.d.add(r7cVar);
                            v7cVar.e = str;
                            v7cVar.g = v7cVar.g + length;
                            v7c v7cVar2 = v7cVar;
                            g8b g8bVar2 = new g8b((Object) this, B0, (Object) v7cVar2, (byte) 10);
                            v7cVar2.a = g8bVar2;
                            hm.d3(g8bVar2, v7cVar2.f);
                            v7cVar2.f /= 2;
                        } catch (Throwable th3) {
                            b8cVar = this;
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
                b8cVar = this;
                th = th;
                throw th;
            }
        }
    }

    public final void F(s67 s67Var, String str, rfc rfcVar) {
        byte b = 0;
        int hash = Objects.hash(Long.valueOf(s67.B0(s67Var.k)), Integer.valueOf(s67Var.e1()), Integer.valueOf(str != null ? 1 : 0));
        Integer valueOf = Integer.valueOf(hash);
        HashSet hashSet = this.G;
        if (hashSet.contains(valueOf)) {
            return;
        }
        hashSet.add(Integer.valueOf(hash));
        TLRPC.TL_messages_summarizeText tL_messages_summarizeText = new TLRPC.TL_messages_summarizeText();
        tL_messages_summarizeText.peer = ye7.t1(this.currentAccount).k1(s67.B0(s67Var.k));
        tL_messages_summarizeText.id = s67Var.e1();
        if (str != null) {
            tL_messages_summarizeText.flags |= 1;
            tL_messages_summarizeText.to_lang = D(str);
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequestTyped(tL_messages_summarizeText, new lc(b), new po1((Object) this, hash, (Object) rfcVar, (byte) 4));
    }

    public final void G(s67 s67Var, String str, t7c t7cVar) {
        HashMap hashMap;
        HashSet hashSet;
        x7c x7cVar;
        String str2;
        if (s67Var == null || s67Var.k == null || s67Var.e1() < 0) {
            return;
        }
        TLRPC.Message message = s67Var.k;
        int i = 0;
        boolean z = message.voiceTranscription != null && message.voiceTranscriptionFinal && message.voiceTranscriptionOpen;
        long B0 = s67.B0(message);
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
        TLRPC.Message message2 = s67Var.k;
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
                x7cVar = new x7c();
                arrayList.add(x7cVar);
            } else {
                x7cVar = (x7c) arrayList.get(arrayList.size() - 1);
            }
            if (x7cVar.b.contains(Integer.valueOf(s67Var.e1()))) {
                return;
            }
            TLRPC.Message message3 = s67Var.k;
            if (z) {
                String str4 = message3.voiceTranscription;
                if (str4 != null) {
                    i = str4.length();
                }
            } else if (message3 == null || (str2 = message3.message) == null) {
                CharSequence charSequence = s67Var.z;
                if (charSequence != null) {
                    i = charSequence.length();
                } else {
                    CharSequence charSequence2 = s67Var.v;
                    if (charSequence2 != null) {
                        i = charSequence2.length();
                    }
                }
            } else {
                i = str2.length();
            }
            if (x7cVar.g + i >= 25000 || x7cVar.b.size() + 1 >= 20) {
                hm.r(x7cVar.a);
                hm.c3(x7cVar.a);
                x7cVar = new x7c();
                arrayList.add(x7cVar);
            }
            x7c x7cVar2 = x7cVar;
            vt0 vt0Var = x7cVar2.a;
            if (vt0Var != null) {
                hm.r(vt0Var);
            }
            hashSet2.add(Integer.valueOf(s67Var.e1()));
            x7cVar2.b.add(Integer.valueOf(s67Var.e1()));
            fd4.b("pending translation +" + s67Var.e1() + " message");
            x7cVar2.c.add(tL_textWithEntities);
            x7cVar2.d.add(t7cVar);
            x7cVar2.e = str;
            x7cVar2.g += i;
            vt0 vt0Var2 = new vt0((Object) this, (Object) hashMap2, B0, (Object) x7cVar2, z, (Object) hashSet2, (byte) 11);
            x7cVar2.a = vt0Var2;
            hm.d3(vt0Var2, x7cVar2.f);
            x7cVar2.f /= 2;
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
                fd4.g(e, true);
            }
        }
        ye7.t1(this.currentAccount).Y3.edit().putString("translating_dialog_languages2", sb.toString()).putStringSet("hidden_translation_at", hashSet).apply();
    }

    public final void I(long j, String str) {
        b8c b8cVar;
        long j2;
        String str2;
        Boolean bool;
        if (TextUtils.equals(l(j), str)) {
            return;
        }
        if (A(j)) {
            b8cVar = this;
            j2 = j;
            str2 = str;
            hm.d3(new ag2((Object) b8cVar, j2, (Object) str2, (byte) 9), 150L);
        } else {
            b8cVar = this;
            j2 = j;
            str2 = str;
            synchronized (b8cVar) {
                b8cVar.d.put(Long.valueOf(j2), str2);
            }
        }
        b8cVar.b(j2);
        synchronized (b8cVar) {
            LongSparseArray longSparseArray = b8cVar.a;
            bool = Boolean.FALSE;
            longSparseArray.put(j2, bool);
        }
        op7.f(b8cVar.currentAccount).k(op7.P1, Long.valueOf(j2), bool);
        s6c.P0(str2);
    }

    public final void J(long j, boolean z, boolean z2) {
        TLRPC.TL_messages_togglePeerTranslations tL_messages_togglePeerTranslations = new TLRPC.TL_messages_togglePeerTranslations();
        tL_messages_togglePeerTranslations.peer = getMessagesController().k1(j);
        tL_messages_togglePeerTranslations.disabled = z;
        getConnectionsManager().sendRequest(tL_messages_togglePeerTranslations, null);
        TLRPC.ChatFull O0 = getMessagesController().O0(-j);
        if (O0 != null) {
            O0.translations_disabled = z;
            getMessagesStorage().P1(O0, true);
        }
        TLRPC.UserFull Z1 = getMessagesController().Z1(j);
        if (Z1 != null) {
            Z1.translations_disabled = z;
            getMessagesStorage().l2(Z1, true);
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
        op7.f(this.currentAccount).k(op7.P1, Long.valueOf(j), Boolean.valueOf(A(j)));
    }

    public final boolean K(long j, boolean z) {
        boolean A = A(j);
        int i = op7.P1;
        boolean z2 = true;
        LongSparseArray longSparseArray = this.a;
        if (z) {
            if (!A) {
                Boolean bool = Boolean.TRUE;
                longSparseArray.put(j, bool);
                op7.f(this.currentAccount).k(i, Long.valueOf(j), bool);
            }
            z2 = false;
        } else {
            if (A) {
                Boolean bool2 = Boolean.FALSE;
                longSparseArray.put(j, bool2);
                op7.f(this.currentAccount).k(i, Long.valueOf(j), bool2);
                b(j);
            }
            z2 = false;
        }
        H();
        return z2;
    }

    public final void L(s67 s67Var, wc8 wc8Var) {
        if (s67Var == null || s67Var.k == null) {
            return;
        }
        v21 v21Var = new v21(s67Var);
        String H0 = s6c.H0();
        TLRPC.Message message = s67Var.k;
        if (message.translatedText != null && TextUtils.equals(message.translatedToLanguage, H0)) {
            wc8Var.run();
            return;
        }
        HashSet hashSet = this.M;
        if (hashSet.contains(v21Var)) {
            wc8Var.run();
            return;
        }
        hashSet.add(v21Var);
        TLRPC.TL_messages_translateText tL_messages_translateText = new TLRPC.TL_messages_translateText();
        tL_messages_translateText.flags |= 2;
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        TLRPC.Message message2 = s67Var.k;
        tL_textWithEntities.text = message2.message;
        ArrayList<TLRPC.MessageEntity> arrayList = message2.entities;
        tL_textWithEntities.entities = arrayList;
        if (arrayList == null) {
            tL_textWithEntities.entities = new ArrayList<>();
        }
        tL_messages_translateText.text.add(tL_textWithEntities);
        tL_messages_translateText.to_lang = D(H0);
        getConnectionsManager().sendRequest(tL_messages_translateText, new zb7(this, s67Var, H0, v21Var, wc8Var, System.currentTimeMillis(), tL_textWithEntities));
    }

    public final void M(long j) {
        boolean z;
        if (u(j) && s(j)) {
            boolean contains = this.h.contains(Long.valueOf(j));
            TLRPC.ChatFull O0 = getMessagesController().O0(-j);
            if (O0 != null) {
                z = O0.translations_disabled;
            } else {
                TLRPC.UserFull Z1 = getMessagesController().Z1(j);
                z = Z1 != null ? Z1.translations_disabled : false;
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
                op7.f(this.currentAccount).k(op7.P1, Long.valueOf(j), Boolean.valueOf(A(j)));
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        if (android.text.TextUtils.equals(r0.translatedToLanguage, s6c.H0()) != false) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(s67 s67Var, String str) {
        String str2;
        TLRPC.Message message = s67Var.k;
        if (message != null && (str2 = message.originalLanguage) != null) {
            str = str2;
        }
        if (message == null || TextUtils.isEmpty(message.message)) {
            return false;
        }
        if (str == null) {
            TLRPC.Message message2 = s67Var.k;
            if (message2.translatedText != null) {
            }
        }
        if (str == null || v(s67Var.k.originalLanguage)) {
            return false;
        }
        return !s67Var.L2;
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
                    x7c x7cVar = (x7c) obj;
                    hm.r(x7cVar.a);
                    if (x7cVar.h != -1) {
                        getConnectionsManager().cancelRequest(x7cVar.h, true);
                        ArrayList arrayList2 = x7cVar.b;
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
                    x7c x7cVar2 = (x7c) obj3;
                    hm.r(x7cVar2.a);
                    if (x7cVar2.h != -1) {
                        getConnectionsManager().cancelRequest(x7cVar2.h, true);
                        ArrayList arrayList4 = x7cVar2.b;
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
                    v7c v7cVar = (v7c) obj5;
                    hm.r(v7cVar.a);
                    if (v7cVar.h != -1) {
                        getConnectionsManager().cancelRequest(v7cVar.h, true);
                        ArrayList arrayList6 = v7cVar.b;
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
                    w7c w7cVar = (w7c) obj7;
                    hm.r(w7cVar.a);
                    if (w7cVar.f != -1) {
                        getConnectionsManager().cancelRequest(w7cVar.f, true);
                        ArrayList arrayList8 = w7cVar.b;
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
            getMessagesStorage().a.c(new l7c(this, j, (byte) 1));
        }
    }

    public final void e(s67 s67Var) {
        TLRPC.Message message;
        String str;
        String str2;
        if (s67Var == null || (message = s67Var.k) == null) {
            return;
        }
        long B0 = s67.B0(message);
        Long valueOf = Long.valueOf(B0);
        HashMap hashMap = this.c;
        a8c a8cVar = (a8c) hashMap.get(valueOf);
        if (a8cVar == null) {
            Long valueOf2 = Long.valueOf(B0);
            a8c a8cVar2 = new a8c();
            a8cVar2.a = new HashSet();
            a8cVar2.b = new HashSet();
            a8cVar2.c = new HashSet();
            hashMap.put(valueOf2, a8cVar2);
            a8cVar = a8cVar2;
        }
        HashSet hashSet = a8cVar.c;
        HashSet hashSet2 = a8cVar.a;
        HashSet hashSet3 = a8cVar.b;
        byte b = 0;
        boolean z = x(s67Var) && ((str2 = s67Var.k.originalLanguage) == null || "und".equals(str2));
        boolean z2 = (!x(s67Var) || (str = s67Var.k.originalLanguage) == null || "und".equals(str) || v(s67Var.k.originalLanguage)) ? false : true;
        if (z) {
            hashSet3.add(Integer.valueOf(s67Var.e1()));
        } else {
            (z2 ? hashSet2 : hashSet).add(Integer.valueOf(s67Var.e1()));
        }
        if (!z) {
            this.e.put(Long.valueOf(B0), s67Var.k.originalLanguage);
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
                hm.d3(new l7c(this, B0, b), 450L);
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
                op7.f(this.currentAccount).k(op7.P1, l2, Boolean.FALSE);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20, types: [t7c] */
    /* JADX WARN: Type inference failed for: r0v21, types: [r7c] */
    public final void g(s67 s67Var, boolean z, final boolean z2) {
        TLRPC.Message message;
        final s67 s67Var2;
        y7c y7cVar;
        w7c w7cVar;
        y7c y7cVar2;
        s67 s67Var3;
        if (s67Var == null || (message = s67Var.k) == null) {
            return;
        }
        final long B0 = s67.B0(message);
        r7 = null;
        r7 = null;
        String str = null;
        if (z) {
            TLRPC.Message message2 = s67Var.k;
            if (message2.summarizedOpen && message2.summaryText == null && !A(s67.B0(message2))) {
                q7c q7cVar = new q7c((Object) this, (Object) s67Var, B0, (byte) 0);
                B0 = B0;
                F(s67Var, null, q7cVar);
            }
        }
        if (u(B0)) {
            if (!z2 && (s67Var3 = s67Var.C) != null) {
                g(s67Var3, z, true);
            }
            if (x(s67Var)) {
                if (!A(B0)) {
                    TLRPC.Message message3 = s67Var.k;
                    if (message3 != null) {
                        if (!TextUtils.isEmpty(message3.message)) {
                            str = s67Var.k.message;
                        } else if (s67Var.D == 36 && !TextUtils.isEmpty(s67Var.v)) {
                            str = s67Var.v.toString();
                        }
                    }
                    if (!x(s67Var) || s67Var.k == null || TextUtils.isEmpty(str)) {
                        return;
                    }
                    TLRPC.Message message4 = s67Var.k;
                    if (message4.originalLanguage != null) {
                        e(s67Var);
                        return;
                    }
                    long B02 = s67.B0(message4);
                    int hash = Objects.hash(Long.valueOf(s67.B0(s67Var.k)), Integer.valueOf(s67Var.e1()));
                    if (s(B02) || this.w.contains(Integer.valueOf(hash))) {
                        return;
                    }
                    this.w.add(Integer.valueOf(hash));
                    Utilities.d.c(new i7c(this, str, s67Var, B02, hash, (byte) 0));
                    return;
                }
                if (y(B0)) {
                    return;
                }
                String l = l(B0);
                if (!z2 && s67Var.D != 36) {
                    TLRPC.Message message5 = s67Var.k;
                    if ((((message5.voiceTranscriptionOpen && message5.voiceTranscriptionFinal) ? message5.translatedVoiceTranscription : message5.translatedText) == null && message5.translatedPoll == null) || (((y7cVar2 = message5.translatedPoll) != null && !y7c.b(s67Var, y7cVar2)) || !l.equals(s67Var.k.translatedToLanguage))) {
                        int e1 = s67Var.e1();
                        HashMap hashMap = (HashMap) this.f.get(Long.valueOf(B0));
                        s67 s67Var4 = hashMap != null ? (s67) hashMap.get(Integer.valueOf(e1)) : null;
                        if (s67Var4 != null) {
                            TLRPC.Message message6 = s67Var.k;
                            TLRPC.Message message7 = s67Var4.k;
                            message6.translatedToLanguage = message7.translatedToLanguage;
                            message6.translatedText = message7.translatedText;
                            message6.translatedPoll = message7.translatedPoll;
                            s67Var2 = s67Var4;
                            if (z || !A(B0)) {
                            }
                            int i = s67Var2.D;
                            TLRPC.Message message8 = s67Var2.k;
                            if (i != 36) {
                                if (message8.summarizedOpen) {
                                    if (message8.translatedSummaryText == null || !l.equals(message8.translatedSummaryLanguage)) {
                                        F(s67Var2, l, new s7c((Object) this, (Object) s67Var2, (Object) l, B0, (byte) 0));
                                        return;
                                    }
                                    return;
                                }
                                if (!(((message8.voiceTranscriptionOpen && message8.voiceTranscriptionFinal) ? message8.translatedVoiceTranscription : message8.translatedText) == null && message8.translatedPoll == null) && (((y7cVar = message8.translatedPoll) == null || y7c.b(s67Var2, y7cVar)) && l.equals(s67Var2.k.translatedToLanguage))) {
                                    if (z2) {
                                        B(s67Var2);
                                        return;
                                    }
                                    return;
                                } else {
                                    op7.f(this.currentAccount).k(op7.N1, s67Var2);
                                    if (!(s67.m1(s67Var2) instanceof TLRPC.TL_messageMediaPoll)) {
                                        G(s67Var2, l, new ofc() { // from class: t7c
                                            @Override // ofc
                                            public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
                                                Boolean bool = (Boolean) obj;
                                                Integer num = (Integer) obj2;
                                                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj3;
                                                String str2 = (String) obj4;
                                                s67 s67Var5 = s67Var2;
                                                if (s67Var5.e1() != num.intValue()) {
                                                    fd4.d("wtf, asked to translate " + s67Var5.e1() + " but got " + num + "!");
                                                }
                                                s67Var5.k.translatedToLanguage = str2;
                                                boolean booleanValue = bool.booleanValue();
                                                TLRPC.Message message9 = s67Var5.k;
                                                if (booleanValue) {
                                                    message9.translatedVoiceTranscription = tL_textWithEntities;
                                                } else {
                                                    message9.translatedText = tL_textWithEntities;
                                                }
                                                message9.translatedPoll = null;
                                                b8c b8cVar = b8c.this;
                                                if (z2) {
                                                    b8cVar.B(s67Var5);
                                                }
                                                nh7 messagesStorage = b8cVar.getMessagesStorage();
                                                TLRPC.Message message10 = s67Var5.k;
                                                long j = B0;
                                                messagesStorage.Z1(j, message10);
                                                op7.f(b8cVar.currentAccount).k(op7.M1, s67Var5);
                                                ArrayList arrayList = (ArrayList) b8cVar.n.S.f(j);
                                                if (arrayList != null) {
                                                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                                        s67 s67Var6 = (s67) arrayList.get(i2);
                                                        if (s67Var6 != null && s67Var6.e1() == s67Var5.e1()) {
                                                            s67Var6.k.translatedToLanguage = str2;
                                                            boolean booleanValue2 = bool.booleanValue();
                                                            TLRPC.Message message11 = s67Var6.k;
                                                            if (booleanValue2) {
                                                                message11.translatedVoiceTranscription = tL_textWithEntities;
                                                            } else {
                                                                message11.translatedText = tL_textWithEntities;
                                                            }
                                                            message11.translatedPoll = null;
                                                            if (s67Var6.f6(false)) {
                                                                op7.f(b8cVar.currentAccount).k(2, 0);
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
                                        E(s67Var2, l, new mfc(this) { // from class: r7c
                                            public final /* synthetic */ b8c b;

                                            {
                                                this.b = this;
                                            }

                                            @Override // mfc
                                            public final void a(Object obj, Object obj2, Object obj3) {
                                                byte b2 = b;
                                                long j = B0;
                                                boolean z3 = z2;
                                                s67 s67Var5 = s67Var2;
                                                b8c b8cVar = this.b;
                                                switch (b2) {
                                                    case 0:
                                                        Integer num = (Integer) obj;
                                                        TL_iv.RichMessage richMessage = (TL_iv.RichMessage) obj2;
                                                        String str2 = (String) obj3;
                                                        if (s67Var5.e1() != num.intValue()) {
                                                            fd4.d("wtf, asked to translate " + s67Var5.e1() + " rich message but got " + num + "!");
                                                        }
                                                        TLRPC.Message message9 = s67Var5.k;
                                                        message9.translatedToLanguage = str2;
                                                        message9.translatedText = null;
                                                        message9.translatedVoiceTranscription = null;
                                                        message9.translatedPoll = null;
                                                        message9.translatedRichMessage = richMessage;
                                                        if (z3) {
                                                            b8cVar.B(s67Var5);
                                                        }
                                                        b8cVar.getMessagesStorage().Z1(j, s67Var5.k);
                                                        op7.f(b8cVar.currentAccount).k(op7.M1, s67Var5);
                                                        ArrayList arrayList = (ArrayList) b8cVar.n.S.f(j);
                                                        if (arrayList != null) {
                                                            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                                                s67 s67Var6 = (s67) arrayList.get(i2);
                                                                if (s67Var6 != null && s67Var6.e1() == s67Var5.e1()) {
                                                                    TLRPC.Message message10 = s67Var6.k;
                                                                    message10.translatedToLanguage = str2;
                                                                    message10.translatedRichMessage = richMessage;
                                                                    if (s67Var6.f6(false)) {
                                                                        op7.f(b8cVar.currentAccount).k(2, 0);
                                                                        break;
                                                                    }
                                                                }
                                                            }
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        Integer num2 = (Integer) obj;
                                                        y7c y7cVar3 = (y7c) obj2;
                                                        String str3 = (String) obj3;
                                                        if (s67Var5.e1() != num2.intValue()) {
                                                            fd4.d("wtf, asked to translate " + s67Var5.e1() + " poll but got " + num2 + "!");
                                                        }
                                                        TLRPC.Message message11 = s67Var5.k;
                                                        message11.translatedToLanguage = str3;
                                                        message11.translatedText = null;
                                                        message11.translatedVoiceTranscription = null;
                                                        message11.translatedPoll = y7cVar3;
                                                        if (z3) {
                                                            b8cVar.B(s67Var5);
                                                        }
                                                        b8cVar.getMessagesStorage().Z1(j, s67Var5.k);
                                                        op7.f(b8cVar.currentAccount).k(op7.M1, s67Var5);
                                                        ArrayList arrayList2 = (ArrayList) b8cVar.n.S.f(j);
                                                        if (arrayList2 != null) {
                                                            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                                                s67 s67Var7 = (s67) arrayList2.get(i3);
                                                                if (s67Var7 != null && s67Var7.e1() == s67Var5.e1()) {
                                                                    TLRPC.Message message12 = s67Var7.k;
                                                                    message12.translatedToLanguage = str3;
                                                                    message12.translatedText = null;
                                                                    message12.translatedVoiceTranscription = null;
                                                                    message12.translatedPoll = y7cVar3;
                                                                    if (s67Var7.f6(false)) {
                                                                        op7.f(b8cVar.currentAccount).k(2, 0);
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
                                op7.f(this.currentAccount).k(op7.N1, s67Var2);
                                final byte b2 = 0;
                                mfc mfcVar = new mfc(this) { // from class: r7c
                                    public final /* synthetic */ b8c b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // mfc
                                    public final void a(Object obj, Object obj2, Object obj3) {
                                        byte b22 = b2;
                                        long j = B0;
                                        boolean z3 = z2;
                                        s67 s67Var5 = s67Var2;
                                        b8c b8cVar = this.b;
                                        switch (b22) {
                                            case 0:
                                                Integer num = (Integer) obj;
                                                TL_iv.RichMessage richMessage = (TL_iv.RichMessage) obj2;
                                                String str2 = (String) obj3;
                                                if (s67Var5.e1() != num.intValue()) {
                                                    fd4.d("wtf, asked to translate " + s67Var5.e1() + " rich message but got " + num + "!");
                                                }
                                                TLRPC.Message message9 = s67Var5.k;
                                                message9.translatedToLanguage = str2;
                                                message9.translatedText = null;
                                                message9.translatedVoiceTranscription = null;
                                                message9.translatedPoll = null;
                                                message9.translatedRichMessage = richMessage;
                                                if (z3) {
                                                    b8cVar.B(s67Var5);
                                                }
                                                b8cVar.getMessagesStorage().Z1(j, s67Var5.k);
                                                op7.f(b8cVar.currentAccount).k(op7.M1, s67Var5);
                                                ArrayList arrayList = (ArrayList) b8cVar.n.S.f(j);
                                                if (arrayList != null) {
                                                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                                        s67 s67Var6 = (s67) arrayList.get(i2);
                                                        if (s67Var6 != null && s67Var6.e1() == s67Var5.e1()) {
                                                            TLRPC.Message message10 = s67Var6.k;
                                                            message10.translatedToLanguage = str2;
                                                            message10.translatedRichMessage = richMessage;
                                                            if (s67Var6.f6(false)) {
                                                                op7.f(b8cVar.currentAccount).k(2, 0);
                                                                break;
                                                            }
                                                        }
                                                    }
                                                    break;
                                                }
                                                break;
                                            default:
                                                Integer num2 = (Integer) obj;
                                                y7c y7cVar3 = (y7c) obj2;
                                                String str3 = (String) obj3;
                                                if (s67Var5.e1() != num2.intValue()) {
                                                    fd4.d("wtf, asked to translate " + s67Var5.e1() + " poll but got " + num2 + "!");
                                                }
                                                TLRPC.Message message11 = s67Var5.k;
                                                message11.translatedToLanguage = str3;
                                                message11.translatedText = null;
                                                message11.translatedVoiceTranscription = null;
                                                message11.translatedPoll = y7cVar3;
                                                if (z3) {
                                                    b8cVar.B(s67Var5);
                                                }
                                                b8cVar.getMessagesStorage().Z1(j, s67Var5.k);
                                                op7.f(b8cVar.currentAccount).k(op7.M1, s67Var5);
                                                ArrayList arrayList2 = (ArrayList) b8cVar.n.S.f(j);
                                                if (arrayList2 != null) {
                                                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                                        s67 s67Var7 = (s67) arrayList2.get(i3);
                                                        if (s67Var7 != null && s67Var7.e1() == s67Var5.e1()) {
                                                            TLRPC.Message message12 = s67Var7.k;
                                                            message12.translatedToLanguage = str3;
                                                            message12.translatedText = null;
                                                            message12.translatedVoiceTranscription = null;
                                                            message12.translatedPoll = y7cVar3;
                                                            if (s67Var7.f6(false)) {
                                                                op7.f(b8cVar.currentAccount).k(2, 0);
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
                                if (s67Var2.k == null || s67Var2.e1() < 0) {
                                    return;
                                }
                                TLRPC.Message message9 = s67Var2.k;
                                if (message9.rich_message != null) {
                                    long B03 = s67.B0(message9);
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
                                            w7cVar = new w7c();
                                            arrayList.add(w7cVar);
                                        } else {
                                            w7cVar = (w7c) arrayList.get(arrayList.size() - 1);
                                        }
                                        if (w7cVar.b.contains(Integer.valueOf(s67Var2.e1()))) {
                                            return;
                                        }
                                        if (w7cVar.b.size() + 1 >= 20) {
                                            hm.r(w7cVar.a);
                                            hm.c3(w7cVar.a);
                                            w7cVar = new w7c();
                                            arrayList.add(w7cVar);
                                        }
                                        g8b g8bVar = w7cVar.a;
                                        if (g8bVar != null) {
                                            hm.r(g8bVar);
                                        }
                                        this.x.add(Integer.valueOf(s67Var2.e1()));
                                        w7cVar.b.add(Integer.valueOf(s67Var2.e1()));
                                        fd4.b("pending translation +" + s67Var2.e1() + " rich message");
                                        w7cVar.c.add(mfcVar);
                                        w7cVar.d = l;
                                        w7c w7cVar2 = w7cVar;
                                        g8b g8bVar2 = new g8b((Object) this, B03, (Object) w7cVar2, (byte) 9);
                                        w7cVar2.a = g8bVar2;
                                        hm.d3(g8bVar2, w7cVar2.e);
                                        w7cVar2.e /= 2;
                                        return;
                                    }
                                }
                                return;
                            }
                            return;
                        }
                    }
                }
                s67Var2 = s67Var;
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
                        x7c x7cVar = (x7c) obj;
                        hm.r(x7cVar.a);
                        if (x7cVar.h != -1) {
                            getConnectionsManager().cancelRequest(x7cVar.h, true);
                            ArrayList arrayList2 = x7cVar.b;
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
                        x7c x7cVar2 = (x7c) obj3;
                        hm.r(x7cVar2.a);
                        if (x7cVar2.h != -1) {
                            getConnectionsManager().cancelRequest(x7cVar2.h, true);
                            ArrayList arrayList4 = x7cVar2.b;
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
                        v7c v7cVar = (v7c) obj5;
                        hm.r(v7cVar.a);
                        if (v7cVar.h != -1) {
                            getConnectionsManager().cancelRequest(v7cVar.h, true);
                            ArrayList arrayList6 = v7cVar.b;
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
                        w7c w7cVar = (w7c) obj7;
                        hm.r(w7cVar.a);
                        if (w7cVar.f != -1) {
                            getConnectionsManager().cancelRequest(w7cVar.f, true);
                            ArrayList arrayList8 = w7cVar.b;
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
        ye7.t1(this.currentAccount).Y3.edit().remove("translating_dialog_languages2").remove("hidden_translation_at").apply();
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

    public final void j(s67 s67Var, fq2 fq2Var) {
        TLRPC.Message message = s67Var.k;
        if (message == null || TextUtils.isEmpty(message.message)) {
            return;
        }
        if (!TextUtils.isEmpty(s67Var.k.originalLanguage)) {
            fq2Var.a(s67Var.k.originalLanguage);
            return;
        }
        v21 v21Var = new v21(s67Var);
        HashSet hashSet = this.L;
        if (hashSet.contains(v21Var)) {
            return;
        }
        hashSet.add(v21Var);
        jue.b(s67Var.k.message, new h7c(this, s67Var, v21Var, fq2Var), new h7c(this, s67Var, v21Var, fq2Var), false);
    }

    public final void k(TL_stories.StoryItem storyItem) {
        String str;
        if (storyItem == null || storyItem.detectedLng != null || (str = storyItem.caption) == null || str.length() == 0) {
            return;
        }
        z7c z7cVar = new z7c();
        HashSet hashSet = this.J;
        if (hashSet.contains(z7cVar)) {
            return;
        }
        hashSet.add(z7cVar);
        jue.b(storyItem.caption, new p7c(this, storyItem, z7cVar), new p7c(this, storyItem, z7cVar), false);
    }

    public final String l(long j) {
        String str = (String) this.d.get(Long.valueOf(j));
        if (str == null && ((str = s6c.H0()) == null || str.equals((String) this.e.get(Long.valueOf(j))))) {
            str = i();
        }
        return "nb".equals(str) ? "no" : str;
    }

    public final void o(s67 s67Var) {
        TLRPC.Message message = s67Var.k;
        if (message != null) {
            long B0 = s67.B0(message);
            if (u(B0)) {
                TLRPC.Message message2 = s67Var.k;
                message2.translatedToLanguage = null;
                message2.translatedText = null;
                message2.translatedVoiceTranscription = null;
                message2.translatedPoll = null;
                message2.summaryText = null;
                message2.translatedSummaryText = null;
                message2.translatedSummaryLanguage = null;
                getMessagesStorage().Z1(B0, s67Var.k);
                hm.c3(new ag2((Object) this, (Object) s67Var, B0, (byte) 8));
            }
        }
    }

    public final boolean p(long j) {
        TLRPC.Chat N0;
        return s(j) && (N0 = getMessagesController().N0(Long.valueOf(-j))) != null && N0.autotranslation;
    }

    public final boolean q() {
        if (!getMessagesController().N2()) {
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
        if (!getMessagesController().O2()) {
            return false;
        }
        Boolean bool = this.s;
        if (bool == null) {
            bool = Boolean.valueOf(this.n.Y3.getBoolean("translate_button", ye7.f1().getBoolean("translate_button", false)));
            this.s = bool;
        }
        return bool.booleanValue();
    }

    public final boolean s(long j) {
        return this.b.contains(Long.valueOf(j)) && u(j) && !fh3.B(j) && getUserConfig().e() != j;
    }

    public final boolean t() {
        return q() && aec.h(this.currentAccount).p();
    }

    public final boolean u(long j) {
        if (!q()) {
            return false;
        }
        TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(-j));
        if (aec.h(this.currentAccount).p()) {
            return true;
        }
        return N0 != null && N0.autotranslation;
    }

    public final boolean v(String str) {
        if (getUserConfig().p()) {
            return yg9.c0().contains(str);
        }
        try {
            return TextUtils.equals(nd6.D0().B.f, str);
        } catch (Exception unused) {
            return false;
        }
    }

    public final boolean y(long j) {
        if (this.h.contains(Long.valueOf(j))) {
            return true;
        }
        TLRPC.ChatFull O0 = getMessagesController().O0(-j);
        if (O0 != null) {
            return O0.translations_disabled;
        }
        TLRPC.UserFull Z1 = getMessagesController().Z1(j);
        if (Z1 != null) {
            return Z1.translations_disabled;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x006f, code lost:
    
        if (A(s67.B0(r8.k)) != false) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean z(s67 s67Var) {
        TLRPC.Message message;
        boolean z = true;
        if (s67Var != null && (message = s67Var.k) != null && message.summarizedOpen) {
            return this.G.contains(Integer.valueOf(Objects.hash(Long.valueOf(s67.B0(message)), Integer.valueOf(s67Var.e1()), Integer.valueOf(A(s67.B0(s67Var.k)) ? 1 : 0))));
        }
        synchronized (this) {
            if (s67Var != null) {
                TLRPC.Message message2 = s67Var.k;
                if (message2 != null) {
                    if (((message2.voiceTranscriptionOpen && message2.voiceTranscriptionFinal) ? this.y : this.x).contains(Integer.valueOf(s67Var.e1()))) {
                    }
                }
            }
            z = false;
        }
        return z;
    }
}
