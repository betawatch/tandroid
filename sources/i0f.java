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
import j$.util.DesugarCollections;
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
import java.util.Set;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class i0f extends ph0 {
    public static final List S = Arrays.asList("en", "ar", "zh", "fr", "de", "it", "ja", "ko", "pt", "ru", "es", "uk");
    public static final List T = Arrays.asList("af", "sq", "am", "ar", "hy", "az", "eu", "be", "bn", "bs", "bg", "ca", "ceb", "zh-cn", "zh", "zh-tw", "co", "hr", "cs", "da", "nl", "en", "eo", "et", "fi", "fr", "fy", "gl", "ka", "de", "el", "gu", "ht", "ha", "haw", "he", "hi", "hmn", "hu", "is", "ig", "id", "ga", "it", "ja", "jv", "kn", "kk", "km", "rw", "ko", "ku", "ky", "lo", "la", "lv", "lt", "lb", "mk", "mg", "ms", "ml", "mt", "mi", "mr", "mn", "my", "ne", "no", "ny", "or", "ps", "fa", "pl", "pt", "pt-br", "pa", "ro", "ru", "sm", "gd", "sr", "st", "sn", "sd", "si", "sk", "sl", "so", "es", "su", "sw", "sv", "tl", "tg", "ta", "tt", "te", "th", "tr", "tk", "uk", "ur", "ug", "uz", "vi", "cy", "xh", "yi", "yo", "zu");
    public static LinkedHashSet U = null;
    public final HashSet H;
    public final HashSet I;
    public final HashMap J;
    public final HashMap K;
    public final HashSet L;
    public final HashMap M;
    public final HashMap N;
    public final HashSet O;
    public final HashSet P;
    public final HashSet Q;
    public final HashSet R;
    public final LongSparseArray a;
    public final HashSet b;
    public final HashMap c;
    public final HashMap d;
    public final HashMap e;
    public final HashMap f;
    public final HashSet h;
    public final gj7 n;
    public Boolean r;
    public Boolean s;
    public final tw4 w;
    public final Set x;
    public final ArrayList y;

    public i0f(gj7 gj7Var) {
        super(gj7Var.currentAccount);
        this.a = new LongSparseArray();
        this.b = new HashSet();
        this.c = new HashMap();
        this.d = new HashMap();
        this.e = new HashMap();
        this.f = new HashMap();
        this.h = new HashSet();
        this.w = new tw4(16, 0.75f, true, (byte) 4);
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
        this.P = new HashSet();
        this.Q = new HashSet();
        this.R = new HashSet();
        this.n = gj7Var;
        nm.i3(new dwe(this, (byte) 5), 150L);
    }

    public static String F(String str) {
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
        String str = ki6.D0().B.f;
        return str != null ? str.split("_")[0] : str;
    }

    public static ArrayList n() {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            List list = T;
            if (i >= list.size()) {
                break;
            }
            a0f a0fVar = new a0f();
            String str = (String) list.get(i);
            a0fVar.a = str;
            if ("no".equals(str)) {
                a0fVar.a = "nb";
            }
            a0fVar.b = yye.B0(yye.G0(a0fVar.a, null, null));
            a0fVar.c = yye.B0(yye.O0(a0fVar.a, true));
            if (a0fVar.b != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(a0fVar.b);
                sb.append(" ");
                String str2 = a0fVar.c;
                if (str2 == null) {
                    str2 = "";
                }
                sb.append(str2);
                a0fVar.d = sb.toString().toLowerCase();
                arrayList.add(a0fVar);
            }
            i++;
        }
        if (Build.VERSION.SDK_INT < 24) {
            Collections.sort(arrayList, Comparator$-CC.comparing(new v10((byte) 16)));
            return arrayList;
        }
        final Collator collator = Collator.getInstance(Locale.getDefault());
        Collections.sort(arrayList, new Comparator() { // from class: pze
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int compare;
                compare = collator.compare(((a0f) obj).b, ((a0f) obj2).b);
                return compare;
            }
        });
        return arrayList;
    }

    public static ArrayList o(String str) {
        ArrayList arrayList = new ArrayList();
        LinkedHashSet linkedHashSet = U;
        if (linkedHashSet == null) {
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            try {
                linkedHashSet2.add(ki6.D0().B.f);
            } catch (Exception e) {
                tg4.g(e, true);
            }
            try {
                linkedHashSet2.add(Resources.getSystem().getConfiguration().locale.getLanguage());
            } catch (Exception e2) {
                tg4.g(e2, true);
            }
            try {
                linkedHashSet2.addAll(gm9.k0());
            } catch (Exception e3) {
                tg4.g(e3, true);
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
                            if (yye.G0(locale, null, null) != null) {
                                linkedHashSet2.add(locale);
                            }
                        }
                    }
                }
            } catch (Exception e4) {
                tg4.g(e4, true);
            }
            U = linkedHashSet2;
            linkedHashSet = linkedHashSet2;
        }
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            String str2 = (String) it2.next();
            if (!TextUtils.equals(str2, str) && (!"no".equals(str) || !"nb".equals(str2))) {
                if (!"nb".equals(str) || !"no".equals(str2)) {
                    a0f a0fVar = new a0f();
                    a0fVar.a = str2;
                    if ("no".equals(str2)) {
                        a0fVar.a = "nb";
                    }
                    a0fVar.b = yye.B0(yye.G0(a0fVar.a, null, null));
                    a0fVar.c = yye.B0(yye.O0(a0fVar.a, true));
                    if (a0fVar.b != null) {
                        a0fVar.d = (a0fVar.b + " " + a0fVar.c).toLowerCase();
                        arrayList.add(a0fVar);
                    }
                }
            }
        }
        return arrayList;
    }

    public static boolean y(xa7 xa7Var) {
        TLRPC.Message message;
        if (xa7Var == null || (message = xa7Var.k) == null || message.summary_from_language == null || xa7Var.b4() || xa7Var.G0 || xa7Var.D4()) {
            return false;
        }
        int i = xa7Var.D;
        return (i == 0 || i == 3 || i == 1 || i == 9 || i == 14 || i == 17) && !TextUtils.isEmpty(xa7Var.k.message) && xa7Var.k.message.length() > 100;
    }

    public static boolean z(xa7 xa7Var) {
        if (xa7Var == null || xa7Var.k == null || xa7Var.b4() || xa7Var.G0 || xa7Var.D4() || (xa7.r1(xa7Var) instanceof TLRPC.TL_messageMediaWidget)) {
            return false;
        }
        int i = xa7Var.D;
        if (i != 0 && i != 3 && i != 1 && i != 2 && i != 5 && i != 9 && i != 14 && i != 17 && i != 36) {
            return false;
        }
        if (TextUtils.isEmpty(xa7Var.k.message) && !(xa7.r1(xa7Var) instanceof TLRPC.TL_messageMediaPoll)) {
            TLRPC.Message message = xa7Var.k;
            if (message.rich_message == null && (!message.voiceTranscriptionOpen || TextUtils.isEmpty(message.voiceTranscription) || !xa7Var.k.voiceTranscriptionFinal)) {
                return false;
            }
        }
        return true;
    }

    public final boolean A(long j) {
        if (this.h.contains(Long.valueOf(j))) {
            return true;
        }
        vub P0 = getMessagesController().P0(-j);
        if (P0 != null) {
            return P0.translations_disabled;
        }
        rzc c2 = getMessagesController().c2(j);
        if (c2 != null) {
            return c2.translations_disabled;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x006f, code lost:
    
        if (C(xa7.E0(r8.k)) != false) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean B(xa7 xa7Var) {
        TLRPC.Message message;
        boolean z = true;
        if (xa7Var != null && (message = xa7Var.k) != null && message.summarizedOpen) {
            return this.L.contains(Integer.valueOf(Objects.hash(Long.valueOf(xa7.E0(message)), Integer.valueOf(xa7Var.j1()), Integer.valueOf(C(xa7.E0(xa7Var.k)) ? 1 : 0))));
        }
        synchronized (this) {
            if (xa7Var != null) {
                TLRPC.Message message2 = xa7Var.k;
                if (message2 != null) {
                    if (((message2.voiceTranscriptionOpen && message2.voiceTranscriptionFinal) ? this.I : this.H).contains(Integer.valueOf(xa7Var.j1()))) {
                    }
                }
            }
            z = false;
        }
        return z;
    }

    public final boolean C(long j) {
        if (w(j)) {
            return ((Boolean) this.a.get(j, Boolean.valueOf(r(j)))).booleanValue();
        }
        return false;
    }

    public final void D(xa7 xa7Var) {
        if (xa7Var == null) {
            return;
        }
        Long valueOf = Long.valueOf(xa7.E0(xa7Var.k));
        HashMap hashMap = this.f;
        HashMap hashMap2 = (HashMap) hashMap.get(valueOf);
        if (hashMap2 == null) {
            Long valueOf2 = Long.valueOf(xa7.E0(xa7Var.k));
            HashMap hashMap3 = new HashMap();
            hashMap.put(valueOf2, hashMap3);
            hashMap2 = hashMap3;
        }
        hashMap2.put(Integer.valueOf(xa7Var.j1()), xa7Var);
    }

    public final void G(xa7 xa7Var, String str, xze xzeVar) {
        i0f i0fVar;
        Throwable th;
        c0f c0fVar;
        if (xa7Var == null || xa7Var.j1() < 0) {
            return;
        }
        long E0 = xa7.E0(xa7Var.k);
        synchronized (this) {
            try {
                try {
                    ArrayList arrayList = (ArrayList) this.M.get(Long.valueOf(E0));
                    if (arrayList == null) {
                        try {
                            HashMap hashMap = this.M;
                            Long valueOf = Long.valueOf(E0);
                            ArrayList arrayList2 = new ArrayList();
                            hashMap.put(valueOf, arrayList2);
                            arrayList = arrayList2;
                        } catch (Throwable th2) {
                            th = th2;
                            i0fVar = this;
                            throw th;
                        }
                    }
                    if (arrayList.isEmpty()) {
                        c0fVar = new c0f();
                        arrayList.add(c0fVar);
                    } else {
                        c0fVar = (c0f) arrayList.get(arrayList.size() - 1);
                    }
                    if (c0fVar.b.contains(Integer.valueOf(xa7Var.j1()))) {
                        return;
                    }
                    TLRPC.MessageMedia r1 = xa7.r1(xa7Var);
                    if (r1 instanceof TLRPC.TL_messageMediaPoll) {
                        f0f a = f0f.a((TLRPC.TL_messageMediaPoll) r1);
                        f0f f0fVar = xa7Var.k.translatedPoll;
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
                            if (c0fVar.g + length >= 25000 || c0fVar.b.size() + 1 >= 20) {
                                nm.r(c0fVar.a);
                                nm.h3(c0fVar.a);
                                c0fVar = new c0f();
                                arrayList.add(c0fVar);
                            }
                            eoa eoaVar = c0fVar.a;
                            if (eoaVar != null) {
                                nm.r(eoaVar);
                            }
                            this.H.add(Integer.valueOf(xa7Var.j1()));
                            c0fVar.b.add(Integer.valueOf(xa7Var.j1()));
                            tg4.b("pending translation +" + xa7Var.j1() + " poll message");
                            c0fVar.c.add(new Pair(a, f0fVar));
                            c0fVar.d.add(xzeVar);
                            c0fVar.e = str;
                            c0fVar.g = c0fVar.g + length;
                            c0f c0fVar2 = c0fVar;
                            eoa eoaVar2 = new eoa((Object) this, E0, (Object) c0fVar2, (byte) 15);
                            c0fVar2.a = eoaVar2;
                            nm.i3(eoaVar2, c0fVar2.f);
                            c0fVar2.f /= 2;
                        } catch (Throwable th3) {
                            i0fVar = this;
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
                i0fVar = this;
                th = th;
                throw th;
            }
        }
    }

    public final void H(xa7 xa7Var, String str, d8f d8fVar) {
        byte b = 0;
        int hash = Objects.hash(Long.valueOf(xa7.E0(xa7Var.k)), Integer.valueOf(xa7Var.j1()), Integer.valueOf(str != null ? 1 : 0));
        Integer valueOf = Integer.valueOf(hash);
        HashSet hashSet = this.L;
        if (hashSet.contains(valueOf)) {
            return;
        }
        hashSet.add(Integer.valueOf(hash));
        q3e q3eVar = new q3e();
        q3eVar.peer = gj7.w1(this.currentAccount).n1(xa7.E0(xa7Var.k));
        q3eVar.id = xa7Var.j1();
        if (str != null) {
            q3eVar.to_lang = F(str);
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequestTyped(q3eVar, new lc(b), new wo1((Object) this, hash, (Object) d8fVar, (byte) 4));
    }

    public final void I(xa7 xa7Var, String str, zze zzeVar) {
        HashMap hashMap;
        HashSet hashSet;
        e0f e0fVar;
        String str2;
        if (xa7Var == null || xa7Var.k == null || xa7Var.j1() < 0) {
            return;
        }
        TLRPC.Message message = xa7Var.k;
        int i = 0;
        boolean z = message.voiceTranscription != null && message.voiceTranscriptionFinal && message.voiceTranscriptionOpen;
        long E0 = xa7.E0(message);
        if (z) {
            hashMap = this.K;
            hashSet = this.I;
        } else {
            hashMap = this.J;
            hashSet = this.H;
        }
        HashMap hashMap2 = hashMap;
        HashSet hashSet2 = hashSet;
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        TLRPC.Message message2 = xa7Var.k;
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
                e0fVar = new e0f();
                arrayList.add(e0fVar);
            } else {
                e0fVar = (e0f) arrayList.get(arrayList.size() - 1);
            }
            if (e0fVar.b.contains(Integer.valueOf(xa7Var.j1()))) {
                return;
            }
            TLRPC.Message message3 = xa7Var.k;
            if (z) {
                String str4 = message3.voiceTranscription;
                if (str4 != null) {
                    i = str4.length();
                }
            } else if (message3 == null || (str2 = message3.message) == null) {
                CharSequence charSequence = xa7Var.z;
                if (charSequence != null) {
                    i = charSequence.length();
                } else {
                    CharSequence charSequence2 = xa7Var.v;
                    if (charSequence2 != null) {
                        i = charSequence2.length();
                    }
                }
            } else {
                i = str2.length();
            }
            if (e0fVar.g + i >= 25000 || e0fVar.b.size() + 1 >= 20) {
                nm.r(e0fVar.a);
                nm.h3(e0fVar.a);
                e0fVar = new e0f();
                arrayList.add(e0fVar);
            }
            e0f e0fVar2 = e0fVar;
            mu0 mu0Var = e0fVar2.a;
            if (mu0Var != null) {
                nm.r(mu0Var);
            }
            hashSet2.add(Integer.valueOf(xa7Var.j1()));
            e0fVar2.b.add(Integer.valueOf(xa7Var.j1()));
            tg4.b("pending translation +" + xa7Var.j1() + " message");
            e0fVar2.c.add(tL_textWithEntities);
            e0fVar2.d.add(zzeVar);
            e0fVar2.e = str;
            e0fVar2.g += i;
            mu0 mu0Var2 = new mu0((Object) this, (Object) hashMap2, E0, (Object) e0fVar2, z, (Object) hashSet2, (byte) 11);
            e0fVar2.a = mu0Var2;
            nm.i3(mu0Var2, e0fVar2.f);
            e0fVar2.f /= 2;
        }
    }

    public final void J() {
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
                tg4.g(e, true);
            }
        }
        gj7.w1(this.currentAccount).d4.edit().putString("translating_dialog_languages2", sb.toString()).putStringSet("hidden_translation_at", hashSet).apply();
    }

    public final void K(long j, String str) {
        i0f i0fVar;
        long j2;
        String str2;
        Boolean bool;
        if (TextUtils.equals(m(j), str)) {
            return;
        }
        if (C(j)) {
            i0fVar = this;
            j2 = j;
            str2 = str;
            nm.i3(new ng2((Object) i0fVar, j2, (Object) str2, (byte) 9), 150L);
        } else {
            i0fVar = this;
            j2 = j;
            str2 = str;
            synchronized (i0fVar) {
                i0fVar.d.put(Long.valueOf(j2), str2);
            }
        }
        i0fVar.c(j2);
        synchronized (i0fVar) {
            LongSparseArray longSparseArray = i0fVar.a;
            bool = Boolean.FALSE;
            longSparseArray.put(j2, bool);
        }
        yv7.f(i0fVar.currentAccount).k(yv7.R1, Long.valueOf(j2), bool);
        yye.L0(str2);
    }

    public final void L(long j, boolean z, boolean z2) {
        w3e w3eVar = new w3e();
        w3eVar.peer = getMessagesController().n1(j);
        w3eVar.disabled = z;
        getConnectionsManager().sendRequest(w3eVar, null);
        vub P0 = getMessagesController().P0(-j);
        if (P0 != null) {
            P0.translations_disabled = z;
            getMessagesStorage().T1(P0, true);
        }
        rzc c2 = getMessagesController().c2(j);
        if (c2 != null) {
            c2.translations_disabled = z;
            getMessagesStorage().q2(c2, true);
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
        J();
        if (z2) {
            return;
        }
        yv7.f(this.currentAccount).k(yv7.R1, Long.valueOf(j), Boolean.valueOf(C(j)));
    }

    public final boolean M(long j, boolean z) {
        boolean C = C(j);
        int i = yv7.R1;
        boolean z2 = true;
        LongSparseArray longSparseArray = this.a;
        if (z) {
            if (!C) {
                Boolean bool = Boolean.TRUE;
                longSparseArray.put(j, bool);
                yv7.f(this.currentAccount).k(i, Long.valueOf(j), bool);
            }
            z2 = false;
        } else {
            if (C) {
                Boolean bool2 = Boolean.FALSE;
                longSparseArray.put(j, bool2);
                yv7.f(this.currentAccount).k(i, Long.valueOf(j), bool2);
                c(j);
            }
            z2 = false;
        }
        J();
        return z2;
    }

    public final void N(xa7 xa7Var, xi8 xi8Var) {
        if (xa7Var == null || xa7Var.k == null) {
            return;
        }
        o31 o31Var = new o31(xa7Var);
        String D0 = yye.D0();
        TLRPC.Message message = xa7Var.k;
        if (message.translatedText != null && TextUtils.equals(message.translatedToLanguage, D0)) {
            xi8Var.run();
            return;
        }
        HashSet hashSet = this.R;
        if (hashSet.contains(o31Var)) {
            xi8Var.run();
            return;
        }
        hashSet.add(o31Var);
        c4e c4eVar = new c4e();
        c4eVar.flags |= 2;
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        TLRPC.Message message2 = xa7Var.k;
        tL_textWithEntities.text = message2.message;
        ArrayList<TLRPC.MessageEntity> arrayList = message2.entities;
        tL_textWithEntities.entities = arrayList;
        if (arrayList == null) {
            tL_textWithEntities.entities = new ArrayList<>();
        }
        c4eVar.text.add(tL_textWithEntities);
        c4eVar.to_lang = F(D0);
        getConnectionsManager().sendRequest(c4eVar, new fe7(this, xa7Var, D0, o31Var, xi8Var, System.currentTimeMillis(), tL_textWithEntities));
    }

    public final void O(long j) {
        boolean z;
        if (w(j) && u(j)) {
            boolean contains = this.h.contains(Long.valueOf(j));
            vub P0 = getMessagesController().P0(-j);
            if (P0 != null) {
                z = P0.translations_disabled;
            } else {
                rzc c2 = getMessagesController().c2(j);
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
                J();
                yv7.f(this.currentAccount).k(yv7.R1, Long.valueOf(j), Boolean.valueOf(C(j)));
            }
        }
    }

    public final boolean a(TLRPC.Message message) {
        if (message != null && message.id > 0) {
            synchronized (this.w) {
                if (this.w.isEmpty()) {
                    return false;
                }
                b0f b0fVar = (b0f) this.w.get(xa7.E0(message) + "_" + message.id);
                StringBuilder sb = new StringBuilder("apply ");
                sb.append(xa7.E0(message));
                sb.append("_");
                sb.append(message.id);
                sb.append(" found=");
                sb.append(b0fVar != null);
                sb.append(" edit=");
                sb.append(message.edit_date);
                sb.append("/");
                sb.append(b0fVar == null ? 0 : b0fVar.a);
                sb.append(" has=");
                sb.append(message.translatedText != null);
                sb.append(" tlang=");
                sb.append(message.translatedToLanguage);
                sb.append(" chatTo=");
                sb.append(m(xa7.E0(message)));
                sb.append(" translating=");
                sb.append(C(xa7.E0(message)));
                Log.d("NEWSTR", sb.toString());
                if (b0fVar != null && b0fVar.a == message.edit_date && ((message.translatedText == null || !b0fVar.c.equals(message.translatedToLanguage)) && b0fVar.c.equals(m(xa7.E0(message))))) {
                    message.translatedText = b0fVar.d;
                    message.translatedToLanguage = b0fVar.c;
                    message.translatedPoll = null;
                    if (message.originalLanguage == null) {
                        message.originalLanguage = b0fVar.b;
                    }
                    getMessagesStorage().d2(xa7.E0(message), message);
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        if (android.text.TextUtils.equals(r0.translatedToLanguage, yye.D0()) != false) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(xa7 xa7Var, String str) {
        String str2;
        TLRPC.Message message = xa7Var.k;
        if (message != null && (str2 = message.originalLanguage) != null) {
            str = str2;
        }
        if (message == null || TextUtils.isEmpty(message.message)) {
            return false;
        }
        if (str == null) {
            TLRPC.Message message2 = xa7Var.k;
            if (message2.translatedText != null) {
            }
        }
        if (str == null || x(xa7Var.k.originalLanguage)) {
            return false;
        }
        return !xa7Var.M2;
    }

    public final void c(long j) {
        synchronized (this) {
            ArrayList arrayList = (ArrayList) this.J.get(Long.valueOf(j));
            if (arrayList != null) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    e0f e0fVar = (e0f) obj;
                    nm.r(e0fVar.a);
                    if (e0fVar.h != -1) {
                        getConnectionsManager().cancelRequest(e0fVar.h, true);
                        ArrayList arrayList2 = e0fVar.b;
                        int size2 = arrayList2.size();
                        int i2 = 0;
                        while (i2 < size2) {
                            Object obj2 = arrayList2.get(i2);
                            i2++;
                            this.H.remove((Integer) obj2);
                        }
                    }
                }
                this.J.remove(Long.valueOf(j));
            }
            ArrayList arrayList3 = (ArrayList) this.K.get(Long.valueOf(j));
            if (arrayList3 != null) {
                int size3 = arrayList3.size();
                int i3 = 0;
                while (i3 < size3) {
                    Object obj3 = arrayList3.get(i3);
                    i3++;
                    e0f e0fVar2 = (e0f) obj3;
                    nm.r(e0fVar2.a);
                    if (e0fVar2.h != -1) {
                        getConnectionsManager().cancelRequest(e0fVar2.h, true);
                        ArrayList arrayList4 = e0fVar2.b;
                        int size4 = arrayList4.size();
                        int i4 = 0;
                        while (i4 < size4) {
                            Object obj4 = arrayList4.get(i4);
                            i4++;
                            this.I.remove((Integer) obj4);
                        }
                    }
                }
                this.K.remove(Long.valueOf(j));
            }
            ArrayList arrayList5 = (ArrayList) this.M.get(Long.valueOf(j));
            if (arrayList5 != null) {
                int size5 = arrayList5.size();
                int i5 = 0;
                while (i5 < size5) {
                    Object obj5 = arrayList5.get(i5);
                    i5++;
                    c0f c0fVar = (c0f) obj5;
                    nm.r(c0fVar.a);
                    if (c0fVar.h != -1) {
                        getConnectionsManager().cancelRequest(c0fVar.h, true);
                        ArrayList arrayList6 = c0fVar.b;
                        int size6 = arrayList6.size();
                        int i6 = 0;
                        while (i6 < size6) {
                            Object obj6 = arrayList6.get(i6);
                            i6++;
                            this.H.remove((Integer) obj6);
                        }
                    }
                }
                this.M.remove(Long.valueOf(j));
            }
            ArrayList arrayList7 = (ArrayList) this.N.get(Long.valueOf(j));
            if (arrayList7 != null) {
                int size7 = arrayList7.size();
                int i7 = 0;
                while (i7 < size7) {
                    Object obj7 = arrayList7.get(i7);
                    i7++;
                    d0f d0fVar = (d0f) obj7;
                    nm.r(d0fVar.a);
                    if (d0fVar.f != -1) {
                        getConnectionsManager().cancelRequest(d0fVar.f, true);
                        ArrayList arrayList8 = d0fVar.b;
                        int size8 = arrayList8.size();
                        int i8 = 0;
                        while (i8 < size8) {
                            Object obj8 = arrayList8.get(i8);
                            i8++;
                            this.H.remove((Integer) obj8);
                        }
                    }
                }
                this.N.remove(Long.valueOf(j));
            }
        }
    }

    public final void d(long j) {
        if (w(j)) {
            e(j);
        }
    }

    public final void e(long j) {
        if (((Boolean) this.a.get(j, Boolean.valueOf(r(j)))).booleanValue()) {
            getMessagesStorage().a.b(new rze(this, j, (byte) 1));
        }
    }

    public final void f(xa7 xa7Var) {
        TLRPC.Message message;
        String str;
        String str2;
        if (xa7Var == null || (message = xa7Var.k) == null) {
            return;
        }
        long E0 = xa7.E0(message);
        Long valueOf = Long.valueOf(E0);
        HashMap hashMap = this.c;
        h0f h0fVar = (h0f) hashMap.get(valueOf);
        if (h0fVar == null) {
            Long valueOf2 = Long.valueOf(E0);
            h0f h0fVar2 = new h0f();
            h0fVar2.a = new HashSet();
            h0fVar2.b = new HashSet();
            h0fVar2.c = new HashSet();
            hashMap.put(valueOf2, h0fVar2);
            h0fVar = h0fVar2;
        }
        HashSet hashSet = h0fVar.c;
        HashSet hashSet2 = h0fVar.a;
        HashSet hashSet3 = h0fVar.b;
        byte b = 0;
        boolean z = z(xa7Var) && ((str2 = xa7Var.k.originalLanguage) == null || "und".equals(str2));
        boolean z2 = (!z(xa7Var) || (str = xa7Var.k.originalLanguage) == null || "und".equals(str) || x(xa7Var.k.originalLanguage)) ? false : true;
        if (z) {
            hashSet3.add(Integer.valueOf(xa7Var.j1()));
        } else {
            (z2 ? hashSet2 : hashSet).add(Integer.valueOf(xa7Var.j1()));
        }
        if (!z) {
            this.e.put(Long.valueOf(E0), xa7Var.k.originalLanguage);
        }
        int size = hashSet2.size();
        int size2 = hashSet3.size();
        int size3 = size + size2 + hashSet.size();
        boolean r = r(E0);
        if (size3 >= (r ? 2 : 6)) {
            if (r) {
                if (size < 2.0f) {
                    return;
                }
            } else if (size / (size + r4) < 0.6f) {
                return;
            }
            if (size2 / size3 < (r ? 0.8f : 0.65f)) {
                this.b.add(Long.valueOf(E0));
                hashMap.remove(Long.valueOf(E0));
                nm.i3(new rze(this, E0, b), 450L);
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
                if (str != null && x(str)) {
                    c(longValue);
                    this.a.remove(longValue);
                    arrayList.add(l);
                }
            }
            this.b.clear();
            J();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                Long l2 = (Long) obj;
                l2.getClass();
                yv7.f(this.currentAccount).k(yv7.R1, l2, Boolean.FALSE);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v24, types: [zze] */
    /* JADX WARN: Type inference failed for: r0v25, types: [xze] */
    public final void h(xa7 xa7Var, boolean z, final boolean z2) {
        TLRPC.Message message;
        final xa7 xa7Var2;
        f0f f0fVar;
        d0f d0fVar;
        f0f f0fVar2;
        xa7 xa7Var3;
        if (xa7Var == null || (message = xa7Var.k) == null) {
            return;
        }
        final long E0 = xa7.E0(message);
        r7 = null;
        r7 = null;
        String str = null;
        if (z) {
            TLRPC.Message message2 = xa7Var.k;
            if (message2.summarizedOpen && message2.summaryText == null && !C(xa7.E0(message2))) {
                wze wzeVar = new wze((Object) this, (Object) xa7Var, E0, (byte) 0);
                E0 = E0;
                H(xa7Var, null, wzeVar);
            }
        }
        if (w(E0)) {
            if (!z2 && (xa7Var3 = xa7Var.C) != null) {
                h(xa7Var3, z, true);
            }
            if (z(xa7Var)) {
                if (!C(E0)) {
                    TLRPC.Message message3 = xa7Var.k;
                    if (message3 != null) {
                        if (!TextUtils.isEmpty(message3.message)) {
                            str = xa7Var.k.message;
                        } else if (xa7Var.D == 36 && !TextUtils.isEmpty(xa7Var.v)) {
                            str = xa7Var.v.toString();
                        }
                    }
                    if (!z(xa7Var) || xa7Var.k == null || TextUtils.isEmpty(str)) {
                        return;
                    }
                    TLRPC.Message message4 = xa7Var.k;
                    if (message4.originalLanguage != null) {
                        f(xa7Var);
                        return;
                    }
                    long E02 = xa7.E0(message4);
                    int hash = Objects.hash(Long.valueOf(xa7.E0(xa7Var.k)), Integer.valueOf(xa7Var.j1()));
                    if (u(E02) || this.y.contains(Integer.valueOf(hash))) {
                        return;
                    }
                    this.y.add(Integer.valueOf(hash));
                    Utilities.d.b(new oze(this, str, xa7Var, E02, hash, (byte) 0));
                    return;
                }
                if (A(E0)) {
                    return;
                }
                String m = m(E0);
                if (!z2 && xa7Var.D != 36) {
                    TLRPC.Message message5 = xa7Var.k;
                    if ((((message5.voiceTranscriptionOpen && message5.voiceTranscriptionFinal) ? message5.translatedVoiceTranscription : message5.translatedText) == null && message5.translatedPoll == null) || (((f0fVar2 = message5.translatedPoll) != null && !f0f.b(xa7Var, f0fVar2)) || !m.equals(xa7Var.k.translatedToLanguage))) {
                        int j1 = xa7Var.j1();
                        HashMap hashMap = (HashMap) this.f.get(Long.valueOf(E0));
                        xa7 xa7Var4 = hashMap != null ? (xa7) hashMap.get(Integer.valueOf(j1)) : null;
                        if (xa7Var4 != null) {
                            TLRPC.Message message6 = xa7Var.k;
                            TLRPC.Message message7 = xa7Var4.k;
                            message6.translatedToLanguage = message7.translatedToLanguage;
                            message6.translatedText = message7.translatedText;
                            message6.translatedPoll = message7.translatedPoll;
                            xa7Var2 = xa7Var4;
                            if (z || !C(E0)) {
                            }
                            int i = xa7Var2.D;
                            TLRPC.Message message8 = xa7Var2.k;
                            if (i != 36) {
                                if (message8.summarizedOpen) {
                                    if (message8.translatedSummaryText == null || !m.equals(message8.translatedSummaryLanguage)) {
                                        H(xa7Var2, m, new yze((Object) this, (Object) xa7Var2, (Object) m, E0, (byte) 0));
                                        return;
                                    }
                                    return;
                                }
                                if (!(((message8.voiceTranscriptionOpen && message8.voiceTranscriptionFinal) ? message8.translatedVoiceTranscription : message8.translatedText) == null && message8.translatedPoll == null) && (((f0fVar = message8.translatedPoll) == null || f0f.b(xa7Var2, f0fVar)) && m.equals(xa7Var2.k.translatedToLanguage))) {
                                    if (z2) {
                                        D(xa7Var2);
                                        return;
                                    }
                                    return;
                                }
                                yv7.f(this.currentAccount).k(yv7.P1, xa7Var2);
                                if (xa7.r1(xa7Var2) instanceof TLRPC.TL_messageMediaPoll) {
                                    final byte b = 1;
                                    G(xa7Var2, m, new y7f(this) { // from class: xze
                                        public final /* synthetic */ i0f b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // y7f
                                        public final void a(Object obj, Object obj2, Object obj3) {
                                            byte b2 = b;
                                            long j = E0;
                                            boolean z3 = z2;
                                            xa7 xa7Var5 = xa7Var2;
                                            i0f i0fVar = this.b;
                                            switch (b2) {
                                                case 0:
                                                    Integer num = (Integer) obj;
                                                    ylc ylcVar = (ylc) obj2;
                                                    String str2 = (String) obj3;
                                                    if (xa7Var5.j1() != num.intValue()) {
                                                        tg4.d("wtf, asked to translate " + xa7Var5.j1() + " rich message but got " + num + "!");
                                                    }
                                                    TLRPC.Message message9 = xa7Var5.k;
                                                    message9.translatedToLanguage = str2;
                                                    message9.translatedText = null;
                                                    message9.translatedVoiceTranscription = null;
                                                    message9.translatedPoll = null;
                                                    message9.translatedRichMessage = ylcVar;
                                                    if (z3) {
                                                        i0fVar.D(xa7Var5);
                                                    }
                                                    i0fVar.getMessagesStorage().d2(j, xa7Var5.k);
                                                    yv7.f(i0fVar.currentAccount).k(yv7.O1, xa7Var5);
                                                    ArrayList arrayList = (ArrayList) i0fVar.n.X.f(j);
                                                    if (arrayList != null) {
                                                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                                            xa7 xa7Var6 = (xa7) arrayList.get(i2);
                                                            if (xa7Var6 != null && xa7Var6.j1() == xa7Var5.j1()) {
                                                                TLRPC.Message message10 = xa7Var6.k;
                                                                message10.translatedToLanguage = str2;
                                                                message10.translatedRichMessage = ylcVar;
                                                                if (xa7Var6.v6(false)) {
                                                                    yv7.f(i0fVar.currentAccount).k(2, 0);
                                                                    break;
                                                                }
                                                            }
                                                        }
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    Integer num2 = (Integer) obj;
                                                    f0f f0fVar3 = (f0f) obj2;
                                                    String str3 = (String) obj3;
                                                    if (xa7Var5.j1() != num2.intValue()) {
                                                        tg4.d("wtf, asked to translate " + xa7Var5.j1() + " poll but got " + num2 + "!");
                                                    }
                                                    TLRPC.Message message11 = xa7Var5.k;
                                                    message11.translatedToLanguage = str3;
                                                    message11.translatedText = null;
                                                    message11.translatedVoiceTranscription = null;
                                                    message11.translatedPoll = f0fVar3;
                                                    if (z3) {
                                                        i0fVar.D(xa7Var5);
                                                    }
                                                    i0fVar.getMessagesStorage().d2(j, xa7Var5.k);
                                                    yv7.f(i0fVar.currentAccount).k(yv7.O1, xa7Var5);
                                                    ArrayList arrayList2 = (ArrayList) i0fVar.n.X.f(j);
                                                    if (arrayList2 != null) {
                                                        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                                            xa7 xa7Var7 = (xa7) arrayList2.get(i3);
                                                            if (xa7Var7 != null && xa7Var7.j1() == xa7Var5.j1()) {
                                                                TLRPC.Message message12 = xa7Var7.k;
                                                                message12.translatedToLanguage = str3;
                                                                message12.translatedText = null;
                                                                message12.translatedVoiceTranscription = null;
                                                                message12.translatedPoll = f0fVar3;
                                                                if (xa7Var7.v6(false)) {
                                                                    yv7.f(i0fVar.currentAccount).k(2, 0);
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
                                TLRPC.Message message9 = xa7Var2.k;
                                if ((message9.voiceTranscriptionOpen && message9.voiceTranscriptionFinal) || !a(message9)) {
                                    I(xa7Var2, m, new a8f() { // from class: zze
                                        @Override // a8f
                                        public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
                                            Boolean bool = (Boolean) obj;
                                            Integer num = (Integer) obj2;
                                            TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj3;
                                            String str2 = (String) obj4;
                                            xa7 xa7Var5 = xa7Var2;
                                            if (xa7Var5.j1() != num.intValue()) {
                                                tg4.d("wtf, asked to translate " + xa7Var5.j1() + " but got " + num + "!");
                                            }
                                            xa7Var5.k.translatedToLanguage = str2;
                                            boolean booleanValue = bool.booleanValue();
                                            TLRPC.Message message10 = xa7Var5.k;
                                            if (booleanValue) {
                                                message10.translatedVoiceTranscription = tL_textWithEntities;
                                            } else {
                                                message10.translatedText = tL_textWithEntities;
                                            }
                                            message10.translatedPoll = null;
                                            i0f i0fVar = i0f.this;
                                            if (z2) {
                                                i0fVar.D(xa7Var5);
                                            }
                                            xl7 messagesStorage = i0fVar.getMessagesStorage();
                                            TLRPC.Message message11 = xa7Var5.k;
                                            long j = E0;
                                            messagesStorage.d2(j, message11);
                                            yv7.f(i0fVar.currentAccount).k(yv7.O1, xa7Var5);
                                            ArrayList arrayList = (ArrayList) i0fVar.n.X.f(j);
                                            if (arrayList != null) {
                                                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                                    xa7 xa7Var6 = (xa7) arrayList.get(i2);
                                                    if (xa7Var6 != null && xa7Var6.j1() == xa7Var5.j1()) {
                                                        xa7Var6.k.translatedToLanguage = str2;
                                                        boolean booleanValue2 = bool.booleanValue();
                                                        TLRPC.Message message12 = xa7Var6.k;
                                                        if (booleanValue2) {
                                                            message12.translatedVoiceTranscription = tL_textWithEntities;
                                                        } else {
                                                            message12.translatedText = tL_textWithEntities;
                                                        }
                                                        message12.translatedPoll = null;
                                                        if (xa7Var6.v6(false)) {
                                                            yv7.f(i0fVar.currentAccount).k(2, 0);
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
                                    D(xa7Var2);
                                }
                                yv7.f(this.currentAccount).k(yv7.O1, xa7Var2);
                                return;
                            }
                            if (message8.translatedRichMessage == null || !m.equals(message8.translatedToLanguage)) {
                                yv7.f(this.currentAccount).k(yv7.P1, xa7Var2);
                                final byte b2 = 0;
                                y7f y7fVar = new y7f(this) { // from class: xze
                                    public final /* synthetic */ i0f b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // y7f
                                    public final void a(Object obj, Object obj2, Object obj3) {
                                        byte b22 = b2;
                                        long j = E0;
                                        boolean z3 = z2;
                                        xa7 xa7Var5 = xa7Var2;
                                        i0f i0fVar = this.b;
                                        switch (b22) {
                                            case 0:
                                                Integer num = (Integer) obj;
                                                ylc ylcVar = (ylc) obj2;
                                                String str2 = (String) obj3;
                                                if (xa7Var5.j1() != num.intValue()) {
                                                    tg4.d("wtf, asked to translate " + xa7Var5.j1() + " rich message but got " + num + "!");
                                                }
                                                TLRPC.Message message92 = xa7Var5.k;
                                                message92.translatedToLanguage = str2;
                                                message92.translatedText = null;
                                                message92.translatedVoiceTranscription = null;
                                                message92.translatedPoll = null;
                                                message92.translatedRichMessage = ylcVar;
                                                if (z3) {
                                                    i0fVar.D(xa7Var5);
                                                }
                                                i0fVar.getMessagesStorage().d2(j, xa7Var5.k);
                                                yv7.f(i0fVar.currentAccount).k(yv7.O1, xa7Var5);
                                                ArrayList arrayList = (ArrayList) i0fVar.n.X.f(j);
                                                if (arrayList != null) {
                                                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                                        xa7 xa7Var6 = (xa7) arrayList.get(i2);
                                                        if (xa7Var6 != null && xa7Var6.j1() == xa7Var5.j1()) {
                                                            TLRPC.Message message10 = xa7Var6.k;
                                                            message10.translatedToLanguage = str2;
                                                            message10.translatedRichMessage = ylcVar;
                                                            if (xa7Var6.v6(false)) {
                                                                yv7.f(i0fVar.currentAccount).k(2, 0);
                                                                break;
                                                            }
                                                        }
                                                    }
                                                    break;
                                                }
                                                break;
                                            default:
                                                Integer num2 = (Integer) obj;
                                                f0f f0fVar3 = (f0f) obj2;
                                                String str3 = (String) obj3;
                                                if (xa7Var5.j1() != num2.intValue()) {
                                                    tg4.d("wtf, asked to translate " + xa7Var5.j1() + " poll but got " + num2 + "!");
                                                }
                                                TLRPC.Message message11 = xa7Var5.k;
                                                message11.translatedToLanguage = str3;
                                                message11.translatedText = null;
                                                message11.translatedVoiceTranscription = null;
                                                message11.translatedPoll = f0fVar3;
                                                if (z3) {
                                                    i0fVar.D(xa7Var5);
                                                }
                                                i0fVar.getMessagesStorage().d2(j, xa7Var5.k);
                                                yv7.f(i0fVar.currentAccount).k(yv7.O1, xa7Var5);
                                                ArrayList arrayList2 = (ArrayList) i0fVar.n.X.f(j);
                                                if (arrayList2 != null) {
                                                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                                        xa7 xa7Var7 = (xa7) arrayList2.get(i3);
                                                        if (xa7Var7 != null && xa7Var7.j1() == xa7Var5.j1()) {
                                                            TLRPC.Message message12 = xa7Var7.k;
                                                            message12.translatedToLanguage = str3;
                                                            message12.translatedText = null;
                                                            message12.translatedVoiceTranscription = null;
                                                            message12.translatedPoll = f0fVar3;
                                                            if (xa7Var7.v6(false)) {
                                                                yv7.f(i0fVar.currentAccount).k(2, 0);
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
                                if (xa7Var2.k == null || xa7Var2.j1() < 0) {
                                    return;
                                }
                                TLRPC.Message message10 = xa7Var2.k;
                                if (message10.rich_message != null) {
                                    long E03 = xa7.E0(message10);
                                    synchronized (this) {
                                        ArrayList arrayList = (ArrayList) this.N.get(Long.valueOf(E03));
                                        if (arrayList == null) {
                                            HashMap hashMap2 = this.N;
                                            Long valueOf = Long.valueOf(E03);
                                            ArrayList arrayList2 = new ArrayList();
                                            hashMap2.put(valueOf, arrayList2);
                                            arrayList = arrayList2;
                                        }
                                        if (arrayList.isEmpty()) {
                                            d0fVar = new d0f();
                                            arrayList.add(d0fVar);
                                        } else {
                                            d0fVar = (d0f) arrayList.get(arrayList.size() - 1);
                                        }
                                        if (d0fVar.b.contains(Integer.valueOf(xa7Var2.j1()))) {
                                            return;
                                        }
                                        if (d0fVar.b.size() + 1 >= 20) {
                                            nm.r(d0fVar.a);
                                            nm.h3(d0fVar.a);
                                            d0fVar = new d0f();
                                            arrayList.add(d0fVar);
                                        }
                                        eoa eoaVar = d0fVar.a;
                                        if (eoaVar != null) {
                                            nm.r(eoaVar);
                                        }
                                        this.H.add(Integer.valueOf(xa7Var2.j1()));
                                        d0fVar.b.add(Integer.valueOf(xa7Var2.j1()));
                                        tg4.b("pending translation +" + xa7Var2.j1() + " rich message");
                                        d0fVar.c.add(y7fVar);
                                        d0fVar.d = m;
                                        d0f d0fVar2 = d0fVar;
                                        eoa eoaVar2 = new eoa((Object) this, E03, (Object) d0fVar2, (byte) 14);
                                        d0fVar2.a = eoaVar2;
                                        nm.i3(eoaVar2, d0fVar2.e);
                                        d0fVar2.e /= 2;
                                        return;
                                    }
                                }
                                return;
                            }
                            return;
                        }
                    }
                }
                xa7Var2 = xa7Var;
                if (z) {
                }
            }
        }
    }

    public final void i() {
        synchronized (this) {
            for (ArrayList arrayList : this.J.values()) {
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        e0f e0fVar = (e0f) obj;
                        nm.r(e0fVar.a);
                        if (e0fVar.h != -1) {
                            getConnectionsManager().cancelRequest(e0fVar.h, true);
                            ArrayList arrayList2 = e0fVar.b;
                            int size2 = arrayList2.size();
                            int i2 = 0;
                            while (i2 < size2) {
                                Object obj2 = arrayList2.get(i2);
                                i2++;
                                this.H.remove((Integer) obj2);
                            }
                        }
                    }
                }
            }
            for (ArrayList arrayList3 : this.K.values()) {
                if (arrayList3 != null) {
                    int size3 = arrayList3.size();
                    int i3 = 0;
                    while (i3 < size3) {
                        Object obj3 = arrayList3.get(i3);
                        i3++;
                        e0f e0fVar2 = (e0f) obj3;
                        nm.r(e0fVar2.a);
                        if (e0fVar2.h != -1) {
                            getConnectionsManager().cancelRequest(e0fVar2.h, true);
                            ArrayList arrayList4 = e0fVar2.b;
                            int size4 = arrayList4.size();
                            int i4 = 0;
                            while (i4 < size4) {
                                Object obj4 = arrayList4.get(i4);
                                i4++;
                                this.I.remove((Integer) obj4);
                            }
                        }
                    }
                }
            }
            for (ArrayList arrayList5 : this.M.values()) {
                if (arrayList5 != null) {
                    int size5 = arrayList5.size();
                    int i5 = 0;
                    while (i5 < size5) {
                        Object obj5 = arrayList5.get(i5);
                        i5++;
                        c0f c0fVar = (c0f) obj5;
                        nm.r(c0fVar.a);
                        if (c0fVar.h != -1) {
                            getConnectionsManager().cancelRequest(c0fVar.h, true);
                            ArrayList arrayList6 = c0fVar.b;
                            int size6 = arrayList6.size();
                            int i6 = 0;
                            while (i6 < size6) {
                                Object obj6 = arrayList6.get(i6);
                                i6++;
                                this.H.remove((Integer) obj6);
                            }
                        }
                    }
                }
            }
            for (ArrayList arrayList7 : this.N.values()) {
                if (arrayList7 != null) {
                    int size7 = arrayList7.size();
                    int i7 = 0;
                    while (i7 < size7) {
                        Object obj7 = arrayList7.get(i7);
                        i7++;
                        d0f d0fVar = (d0f) obj7;
                        nm.r(d0fVar.a);
                        if (d0fVar.f != -1) {
                            getConnectionsManager().cancelRequest(d0fVar.f, true);
                            ArrayList arrayList8 = d0fVar.b;
                            int size8 = arrayList8.size();
                            int i8 = 0;
                            while (i8 < size8) {
                                Object obj8 = arrayList8.get(i8);
                                i8++;
                                this.H.remove((Integer) obj8);
                            }
                        }
                    }
                }
            }
        }
        gj7.w1(this.currentAccount).d4.edit().remove("translating_dialog_languages2").remove("hidden_translation_at").apply();
        this.a.clear();
        this.b.clear();
        this.c.clear();
        this.d.clear();
        this.e.clear();
        this.f.clear();
        this.h.clear();
        this.x.clear();
        this.H.clear();
        this.I.clear();
    }

    public final void k(xa7 xa7Var, vq2 vq2Var) {
        TLRPC.Message message = xa7Var.k;
        if (message == null || TextUtils.isEmpty(message.message)) {
            return;
        }
        if (!TextUtils.isEmpty(xa7Var.k.originalLanguage)) {
            vq2Var.a(xa7Var.k.originalLanguage);
            return;
        }
        o31 o31Var = new o31(xa7Var);
        HashSet hashSet = this.Q;
        if (hashSet.contains(o31Var)) {
            return;
        }
        hashSet.add(o31Var);
        eqh.b(xa7Var.k.message, new nze(this, xa7Var, o31Var, vq2Var), new nze(this, xa7Var, o31Var, vq2Var), false);
    }

    public final void l(TL_stories.StoryItem storyItem) {
        String str;
        if (storyItem == null || storyItem.detectedLng != null || (str = storyItem.caption) == null || str.length() == 0) {
            return;
        }
        g0f g0fVar = new g0f();
        HashSet hashSet = this.O;
        if (hashSet.contains(g0fVar)) {
            return;
        }
        hashSet.add(g0fVar);
        eqh.b(storyItem.caption, new vze(this, storyItem, g0fVar), new vze(this, storyItem, g0fVar), false);
    }

    public final String m(long j) {
        String str = (String) this.d.get(Long.valueOf(j));
        if (str == null && ((str = yye.D0()) == null || str.equals((String) this.e.get(Long.valueOf(j))))) {
            str = j();
        }
        return "nb".equals(str) ? "no" : str;
    }

    public final boolean p(long j) {
        tub O0;
        if (getUserConfig().p() || ((O0 = getMessagesController().O0(Long.valueOf(-j))) != null && O0.autotranslation)) {
            return true;
        }
        if (!this.x.contains(Long.valueOf(j))) {
            return false;
        }
        gj7 messagesController = getMessagesController();
        return messagesController.getUserConfig().p() || messagesController.r4.v0.f;
    }

    public final void q(xa7 xa7Var) {
        TLRPC.Message message = xa7Var.k;
        if (message != null) {
            long E0 = xa7.E0(message);
            if (w(E0)) {
                TLRPC.Message message2 = xa7Var.k;
                message2.translatedToLanguage = null;
                message2.translatedText = null;
                message2.translatedVoiceTranscription = null;
                message2.translatedPoll = null;
                message2.summaryText = null;
                message2.translatedSummaryText = null;
                message2.translatedSummaryLanguage = null;
                getMessagesStorage().d2(E0, xa7Var.k);
                nm.h3(new ng2((Object) this, (Object) xa7Var, E0, (byte) 8));
            }
        }
    }

    public final boolean r(long j) {
        tub O0;
        return u(j) && (O0 = getMessagesController().O0(Long.valueOf(-j))) != null && O0.autotranslation;
    }

    public final boolean s() {
        if (!getMessagesController().Q2()) {
            return false;
        }
        Boolean bool = this.r;
        if (bool == null) {
            bool = Boolean.valueOf(this.n.d4.getBoolean("translate_chat_button", true));
            this.r = bool;
        }
        return bool.booleanValue();
    }

    public final boolean t() {
        if (!getMessagesController().R2()) {
            return false;
        }
        Boolean bool = this.s;
        if (bool == null) {
            bool = Boolean.valueOf(this.n.d4.getBoolean("translate_button", gj7.g1().getBoolean("translate_button", false)));
            this.s = bool;
        }
        return bool.booleanValue();
    }

    public final boolean u(long j) {
        return this.b.contains(Long.valueOf(j)) && w(j) && !fj3.B(j) && getUserConfig().e() != j;
    }

    public final boolean v() {
        return s() && b6f.h(this.currentAccount).p();
    }

    public final boolean w(long j) {
        if (s()) {
            return p(j);
        }
        return false;
    }

    public final boolean x(String str) {
        if (getUserConfig().p()) {
            return gm9.k0().contains(str);
        }
        try {
            return TextUtils.equals(ki6.D0().B.f, str);
        } catch (Exception unused) {
            return false;
        }
    }
}
