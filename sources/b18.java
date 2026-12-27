// default package

import android.os.Build;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import android.view.inputmethod.InputMethodSubtype;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_feed;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class b18 {
    public static final b18[] j = new b18[4];
    public static final String[] k = {"ai", "psychology", "politics", "crypto", "biotech", "games", "sport", "health", "inspiration"};
    public boolean c;
    public boolean d;
    public String e;
    public HashSet f;
    public TL_feed.TL_interestCategories h;
    public boolean i;
    public boolean a = true;
    public final HashSet b = new HashSet();
    public final ArrayList g = new ArrayList();

    public static void a(int i, b2c b2cVar) {
        if (b2cVar != null) {
            if (Looper.myLooper() != Looper.getMainLooper()) {
                an.h3(new jr7(i, b2cVar, (byte) 3));
                return;
            }
            if (b2cVar.exclude_archive && !wp7.w1(i).d4.getBoolean("news_src_archive_answered", false)) {
                wp7.w1(i).d4.edit().putBoolean("news_src_archive_answered", true).apply();
            }
            if (!b2cVar.filter_ids.isEmpty() && !wp7.w1(i).d4.getBoolean("news_src_folders_answered", false)) {
                wp7.w1(i).d4.edit().putBoolean("news_src_folders_answered", true).apply();
            }
            if (!TextUtils.isEmpty(b2cVar.for_you_translate_to_lang) && !wp7.w1(i).d4.getBoolean("news_tr_answered", false)) {
                wp7.w1(i).d4.edit().putBoolean("news_tr_answered", true).apply();
            }
            b18 e = e(i);
            boolean z = !b2cVar.exclude_archive;
            HashSet hashSet = new HashSet(b2cVar.filter_ids);
            String str = b2cVar.for_you_translate_to_lang;
            boolean isEmpty = TextUtils.isEmpty(str);
            boolean z2 = !isEmpty;
            HashSet hashSet2 = b2cVar.for_you_do_not_translate_langs == null ? null : new HashSet(b2cVar.for_you_do_not_translate_langs);
            boolean z3 = e.a;
            HashSet hashSet3 = e.b;
            if (z == z3 && hashSet.equals(hashSet3) && b2cVar.open_added == e.c && z2 == e.d && (isEmpty || str.equals(e.e))) {
                HashSet hashSet4 = e.f;
                if (hashSet2 == null) {
                    if (hashSet4 == null) {
                        return;
                    }
                } else if (hashSet2.equals(hashSet4)) {
                    return;
                }
            }
            e.a = z;
            hashSet3.clear();
            hashSet3.addAll(hashSet);
            e.c = b2cVar.open_added;
            e.d = z2;
            if (!isEmpty) {
                e.e = str;
            }
            e.f = hashSet2;
            e.q(i);
            q28.f(i).k(q28.R, new Object[0]);
        }
    }

    public static int b(int i) {
        wp7 w1 = wp7.w1(i);
        ArrayList Y0 = w1.Y0(1);
        int size = Y0.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = Y0.get(i3);
            i3++;
            TLRPC.Dialog dialog = (TLRPC.Dialog) obj;
            if (dialog != null) {
                long j2 = dialog.id;
                if (j2 < 0) {
                    TLRPC.Chat O0 = w1.O0(Long.valueOf(-j2));
                    if (xg2.V(O0) && !xg2.r0(O0)) {
                        i2++;
                    }
                }
            }
        }
        return i2;
    }

    public static HashSet c(int i) {
        HashSet hashSet = new HashSet();
        try {
            InputMethodManager inputMethodManager = (InputMethodManager) a.b.getSystemService("input_method");
            Iterator<InputMethodInfo> it = inputMethodManager.getEnabledInputMethodList().iterator();
            while (it.hasNext()) {
                for (InputMethodSubtype inputMethodSubtype : inputMethodManager.getEnabledInputMethodSubtypeList(it.next(), true)) {
                    if ("keyboard".equals(inputMethodSubtype.getMode())) {
                        String i2 = q18.i((Build.VERSION.SDK_INT < 24 || TextUtils.isEmpty(inputMethodSubtype.getLanguageTag())) ? inputMethodSubtype.getLocale() : inputMethodSubtype.getLanguageTag());
                        if (!i2.isEmpty() && o6e.G0(i2, null, null) != null) {
                            hashSet.add(i2);
                        }
                    }
                }
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
        if (hashSet.isEmpty()) {
            String language = Locale.getDefault().getLanguage();
            hashSet.add(TextUtils.isEmpty(language) ? "en" : language.toLowerCase());
        }
        hashSet.remove(q18.l(i));
        return hashSet;
    }

    public static ArrayList d(int i) {
        wp7 w1 = wp7.w1(i);
        k5 a = k5.a(i);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(w1.y);
        ArrayList V0 = w1.V0();
        int size = V0.size();
        int i2 = 0;
        while (i2 < size) {
            int i3 = i2 + 1;
            cp7 cp7Var = (cp7) V0.get(i2);
            if (i(cp7Var)) {
                int size2 = arrayList2.size();
                int i4 = 0;
                while (true) {
                    if (i4 < size2) {
                        int i5 = i4 + 1;
                        TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList2.get(i4);
                        if (dialog != null) {
                            long j2 = dialog.id;
                            if (j2 < 0 && xg2.V(w1.O0(Long.valueOf(-j2))) && cp7Var.b(a, dialog.id, dialog, true)) {
                                arrayList.add(cp7Var);
                                break;
                            }
                        }
                        i4 = i5;
                    }
                }
            }
            i2 = i3;
        }
        return arrayList;
    }

    public static b18 e(int i) {
        b18[] b18VarArr = j;
        if (b18VarArr[i] == null) {
            b18 b18Var = new b18();
            b18VarArr[i] = b18Var;
            String string = wp7.w1(i).d4.getString("news_settings_cache", null);
            if (string != null) {
                try {
                    SerializedData serializedData = new SerializedData(Base64.decode(string, 0));
                    b18Var.a = serializedData.readBool(false);
                    int readInt32 = serializedData.readInt32(false);
                    for (int i2 = 0; i2 < readInt32; i2++) {
                        b18Var.b.add(Integer.valueOf(serializedData.readInt32(false)));
                    }
                    b18Var.c = serializedData.readBool(false);
                    b18Var.d = serializedData.readBool(false);
                    String readString = serializedData.readString(false);
                    b18Var.e = readString.isEmpty() ? null : readString;
                    if (serializedData.readBool(false)) {
                        b18Var.f = new HashSet();
                        int readInt322 = serializedData.readInt32(false);
                        for (int i3 = 0; i3 < readInt322; i3++) {
                            b18Var.f.add(serializedData.readString(false));
                        }
                    }
                    serializedData.cleanup();
                } catch (Exception e) {
                    lk4.g(e, true);
                }
            }
        }
        return b18VarArr[i];
    }

    public static TL_feed.TL_interestCategories f(int i) {
        b18 e = e(i);
        if (!e.i) {
            e.i = true;
            String string = wp7.w1(i).d4.getString("news_interests_cache", null);
            if (string != null) {
                try {
                    SerializedData serializedData = new SerializedData(Base64.decode(string, 0));
                    TL_feed.InterestCategories TLdeserialize = TL_feed.InterestCategories.TLdeserialize(serializedData, serializedData.readInt32(false), false);
                    if (TLdeserialize instanceof TL_feed.TL_interestCategories) {
                        e.h = (TL_feed.TL_interestCategories) TLdeserialize;
                    }
                    serializedData.cleanup();
                } catch (Exception e2) {
                    lk4.g(e2, true);
                }
            }
        }
        return e.h;
    }

    public static HashSet g(int i) {
        HashSet hashSet = e(i).f;
        if (hashSet == null) {
            return null;
        }
        return new HashSet(hashSet);
    }

    public static boolean h(int i, long j2) {
        TLRPC.Dialog dialog;
        wp7 w1 = wp7.w1(i);
        TLRPC.Chat O0 = w1.O0(Long.valueOf(-j2));
        if (O0 != null && !O0.in_news && (dialog = (TLRPC.Dialog) w1.W.f(j2)) != null) {
            if (dialog.folder_id != 1 || e(i).a) {
                HashSet hashSet = e(i).b;
                if (!hashSet.isEmpty()) {
                    k5 a = k5.a(i);
                    ArrayList V0 = w1.V0();
                    int size = V0.size();
                    int i2 = 0;
                    while (i2 < size) {
                        int i3 = i2 + 1;
                        cp7 cp7Var = (cp7) V0.get(i2);
                        if (cp7Var != null && hashSet.contains(Integer.valueOf(cp7Var.a))) {
                            long j3 = j2;
                            if (!cp7Var.b(a, j3, dialog, true)) {
                                j2 = j3;
                            }
                        }
                        i2 = i3;
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static boolean i(cp7 cp7Var) {
        if (cp7Var == null || cp7Var.d() || cp7Var.p) {
            return false;
        }
        return (cp7Var.g & (wp7.B5 | 96)) == 0;
    }

    public static ArrayList j(List list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(list);
        for (int i = 0; i < 9; i++) {
            String str = k[i];
            int i2 = 0;
            while (true) {
                if (i2 >= arrayList2.size()) {
                    break;
                }
                TL_feed.InterestCategory interestCategory = (TL_feed.InterestCategory) arrayList2.get(i2);
                String str2 = interestCategory.title;
                if (str2 != null && str2.trim().equalsIgnoreCase(str)) {
                    arrayList.add(interestCategory);
                    arrayList2.remove(i2);
                    break;
                }
                i2++;
            }
        }
        arrayList.addAll(arrayList2);
        return arrayList;
    }

    public static void k(int i, ege egeVar) {
        b18 e = e(i);
        a1d a1dVar = new a1d();
        if (e.d) {
            a1dVar.translate_to_lang = q18.l(i);
        }
        a1dVar.do_not_translate_langs = e.f == null ? new ArrayList<>() : new ArrayList<>(e.f);
        ConnectionsManager.getInstance(i).sendRequest(a1dVar, new z08(i, egeVar, (byte) 1));
    }

    public static void l(int i, ege egeVar) {
        b18 e = e(i);
        s0d s0dVar = new s0d();
        s0dVar.filter_id = 0;
        s0dVar.limit = 1;
        TL_feed.FeedSourcesSettings feedSourcesSettings = new TL_feed.FeedSourcesSettings();
        s0dVar.settings = feedSourcesSettings;
        feedSourcesSettings.exclude_archive = !e.a;
        feedSourcesSettings.filter_ids = new ArrayList<>(e.b);
        ConnectionsManager.getInstance(i).sendRequest(s0dVar, new z08(i, egeVar, (byte) 0));
    }

    public static void m(int i, long j2, ege egeVar, boolean z) {
        TLRPC.Chat R;
        if (z) {
            ArrayList arrayList = e(i).g;
            arrayList.remove(Long.valueOf(j2));
            arrayList.add(0, Long.valueOf(j2));
        } else {
            e(i).g.remove(Long.valueOf(j2));
        }
        wp7 w1 = wp7.w1(i);
        if (w1.O0(Long.valueOf(j2)) == null && (R = ms7.b0(i).R(j2)) != null) {
            w1.h4(R, true);
        }
        TLRPC.InputChannel j1 = w1.j1(j2);
        if (j1 instanceof TLRPC.TL_inputChannelEmpty) {
            egeVar.a(null);
            return;
        }
        z0d z0dVar = new z0d();
        z0dVar.channel = j1;
        z0dVar.hidden = z;
        ConnectionsManager.getInstance(i).sendRequest(z0dVar, new de6(i, j2, egeVar, z));
    }

    public static void n(int i, HashSet hashSet, HashSet hashSet2) {
        if (!wp7.w1(i).d4.getBoolean("news_src_folders_answered", false)) {
            wp7.w1(i).d4.edit().putBoolean("news_src_folders_answered", true).apply();
        }
        HashSet hashSet3 = new HashSet(hashSet2);
        if (hashSet3.containsAll(hashSet)) {
            hashSet3.clear();
        }
        b18 e = e(i);
        e.b.clear();
        e.b.addAll(hashSet3);
        e.q(i);
    }

    public static void o(int i, HashSet hashSet) {
        b18 e = e(i);
        e.f = new HashSet(hashSet);
        e.q(i);
    }

    public static b2c p(lic licVar) {
        if (licVar instanceof mic) {
            return ((mic) licVar).settings;
        }
        if (licVar instanceof nic) {
            return ((nic) licVar).settings;
        }
        return null;
    }

    public final void q(int i) {
        SerializedData serializedData = new SerializedData();
        serializedData.writeBool(this.a);
        HashSet hashSet = this.b;
        serializedData.writeInt32(hashSet.size());
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            serializedData.writeInt32(((Integer) it.next()).intValue());
        }
        serializedData.writeBool(this.c);
        serializedData.writeBool(this.d);
        String str = this.e;
        if (str == null) {
            str = "";
        }
        serializedData.writeString(str);
        serializedData.writeBool(this.f != null);
        HashSet hashSet2 = this.f;
        if (hashSet2 != null) {
            serializedData.writeInt32(hashSet2.size());
            Iterator it2 = this.f.iterator();
            while (it2.hasNext()) {
                serializedData.writeString((String) it2.next());
            }
        }
        wp7.w1(i).d4.edit().putString("news_settings_cache", Base64.encodeToString(serializedData.toByteArray(), 2)).apply();
        serializedData.cleanup();
    }

    public final void r(int i) {
        SerializedData serializedData = new SerializedData();
        this.h.serializeToStream(serializedData);
        wp7.w1(i).d4.edit().putString("news_interests_cache", Base64.encodeToString(serializedData.toByteArray(), 2)).apply();
        serializedData.cleanup();
    }
}
