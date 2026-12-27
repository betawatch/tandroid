// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import android.view.inputmethod.InputMethodSubtype;
import android.widget.FrameLayout;
import j$.util.Collection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class nu9 extends e implements m28 {
    public static boolean s;
    public static HashSet w;
    public hc6 a;
    public pn9 b;
    public hc6 c;
    public v94 d;
    public int e;
    public ArrayList f;
    public ArrayList h;
    public HashSet n;
    public HashSet r;

    public nu9() {
        super(null);
        this.e = -1;
    }

    public static void h0(boolean z) {
        final byte b = 0;
        boolean z2 = wp7.g1().getBoolean("translate_button_restricted_languages_changed", false);
        final byte b2 = 2;
        if (wp7.g1().getInt("translate_button_restricted_languages_version", 0) != 2 || (z && !z2)) {
            wo0 wo0Var = new wo0((byte) 23);
            final HashSet hashSet = new HashSet();
            final byte b3 = 1;
            Utilities.u(0, new ege() { // from class: mu9
                @Override // ege
                public final void a(Object obj) {
                    byte b4 = b;
                    HashSet hashSet2 = hashSet;
                    Runnable runnable = (Runnable) obj;
                    switch (b4) {
                        case 0:
                            try {
                                String str = oo6.D0().B.f;
                                if (o6e.G0(str, null, null) != null) {
                                    hashSet2.add(str);
                                }
                            } catch (Exception e) {
                                lk4.g(e, true);
                            }
                            runnable.run();
                            break;
                        case 1:
                            try {
                                String language = Resources.getSystem().getConfiguration().locale.getLanguage();
                                if (o6e.G0(language, null, null) != null) {
                                    hashSet2.add(language);
                                }
                            } catch (Exception e2) {
                                lk4.g(e2, true);
                            }
                            runnable.run();
                            break;
                        default:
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
                                            if (o6e.G0(locale, null, null) != null) {
                                                hashSet2.add(locale);
                                            }
                                        }
                                    }
                                }
                            } catch (Exception e3) {
                                lk4.g(e3, true);
                            }
                            runnable.run();
                            break;
                    }
                }
            }, new ege() { // from class: mu9
                @Override // ege
                public final void a(Object obj) {
                    byte b4 = b3;
                    HashSet hashSet2 = hashSet;
                    Runnable runnable = (Runnable) obj;
                    switch (b4) {
                        case 0:
                            try {
                                String str = oo6.D0().B.f;
                                if (o6e.G0(str, null, null) != null) {
                                    hashSet2.add(str);
                                }
                            } catch (Exception e) {
                                lk4.g(e, true);
                            }
                            runnable.run();
                            break;
                        case 1:
                            try {
                                String language = Resources.getSystem().getConfiguration().locale.getLanguage();
                                if (o6e.G0(language, null, null) != null) {
                                    hashSet2.add(language);
                                }
                            } catch (Exception e2) {
                                lk4.g(e2, true);
                            }
                            runnable.run();
                            break;
                        default:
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
                                            if (o6e.G0(locale, null, null) != null) {
                                                hashSet2.add(locale);
                                            }
                                        }
                                    }
                                }
                            } catch (Exception e3) {
                                lk4.g(e3, true);
                            }
                            runnable.run();
                            break;
                    }
                }
            }, new ege() { // from class: mu9
                @Override // ege
                public final void a(Object obj) {
                    byte b4 = b2;
                    HashSet hashSet2 = hashSet;
                    Runnable runnable = (Runnable) obj;
                    switch (b4) {
                        case 0:
                            try {
                                String str = oo6.D0().B.f;
                                if (o6e.G0(str, null, null) != null) {
                                    hashSet2.add(str);
                                }
                            } catch (Exception e) {
                                lk4.g(e, true);
                            }
                            runnable.run();
                            break;
                        case 1:
                            try {
                                String language = Resources.getSystem().getConfiguration().locale.getLanguage();
                                if (o6e.G0(language, null, null) != null) {
                                    hashSet2.add(language);
                                }
                            } catch (Exception e2) {
                                lk4.g(e2, true);
                            }
                            runnable.run();
                            break;
                        default:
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
                                            if (o6e.G0(locale, null, null) != null) {
                                                hashSet2.add(locale);
                                            }
                                        }
                                    }
                                }
                            } catch (Exception e3) {
                                lk4.g(e3, true);
                            }
                            runnable.run();
                            break;
                    }
                }
            }, new qt9(wo0Var, hashSet, b3));
        }
    }

    public static void i0() {
        s = false;
        wp7.g1().edit().remove("translate_button_restricted_languages_changed").remove("translate_button_restricted_languages_version").remove("translate_button_restricted_languages").apply();
        h0(false);
    }

    public static HashSet k0() {
        if (!s) {
            Set<String> stringSet = wp7.g1().getStringSet("translate_button_restricted_languages", null);
            w = stringSet != null ? new HashSet(stringSet) : null;
            s = true;
        }
        HashSet hashSet = w;
        if (hashSet != null) {
            return hashSet;
        }
        String[] strArr = {oo6.D0().B.f};
        HashSet hashSet2 = new HashSet(dzg.a(1));
        Collections.addAll(hashSet2, strArr);
        w = hashSet2;
        return hashSet2;
    }

    public static void n0(HashSet hashSet, Boolean bool) {
        w = hashSet;
        s = true;
        SharedPreferences.Editor edit = wp7.g1().edit();
        if (hashSet == null) {
            edit.remove("translate_button_restricted_languages");
        } else {
            edit.putStringSet("translate_button_restricted_languages", hashSet);
        }
        if (bool == null) {
            edit.remove("translate_button_restricted_languages_changed");
        } else if (bool.booleanValue()) {
            edit.putBoolean("translate_button_restricted_languages_changed", true);
        }
        edit.apply();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(fqd.u6));
        hashSet.add(Integer.valueOf(fqd.A6));
        hashSet.add(Integer.valueOf(fqd.X6));
        hashSet.add(Integer.valueOf(fqd.c6));
        hashSet.add(Integer.valueOf(fqd.n8));
        hashSet.add(Integer.valueOf(fqd.u8));
        hashSet.add(Integer.valueOf(fqd.p8));
        hashSet.add(Integer.valueOf(fqd.m8));
        hashSet.add(Integer.valueOf(fqd.X5));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(oo6.M0(2131751281, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new t39(this, (byte) 9));
        v3b a = this.simpleActionBar.E().a(0, R.drawable.outline_header_search);
        a.N();
        a.H0 = new h40(this, (byte) 21);
        a.setSearchFieldHint(oo6.M0(2131745398, null));
        this.a = new hc6(this, context, false, (byte) 1);
        this.c = new hc6(this, context, 1 == true ? 1 : 0, 1 == true ? 1 : 0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        v94 v94Var = new v94(context, null);
        this.d = v94Var;
        v94Var.setText(oo6.M0(2131747736, null));
        this.d.c();
        this.d.setShowAtCenter(true);
        pn9 pn9Var = new pn9(context, null);
        this.b = pn9Var;
        pn9Var.z1();
        this.b.setEmptyView(this.d);
        this.b.setSectionsDrawBackground(true);
        this.b.setLayoutManager(new vh6(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        frameLayout.addView(this.b, hyg.c(-1.0f, -1));
        frameLayout.addView(this.d, hyg.c(-1.0f, -1));
        this.b.setOnItemClickListener(new if9(this, (byte) 4));
        this.b.setOnScrollListener(new nj7(this, (byte) 17));
        return this.fragmentView;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != q28.H4 || this.a == null) {
            return;
        }
        j0();
        this.a.f();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final pn9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jrd(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.W6));
        arrayList.add(new jrd(this.b, 0, new Class[]{vb6.class}, new String[]{"checkImage"}, (Drawable[]) null, (ird) null, fqd.vi));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        this.h = z7e.n();
        String str = oo6.D0().B.f;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(this.n);
        r7e r7eVar = null;
        int i = 0;
        while (i < this.h.size()) {
            r7e r7eVar2 = (r7e) this.h.get(i);
            if (TextUtils.equals(r7eVar2.a, str)) {
                arrayList2.remove(r7eVar2.a);
                this.h.remove(i);
                i--;
                r7eVar = r7eVar2;
            } else if (this.n.contains(r7eVar2.a)) {
                arrayList.add(r7eVar2);
                arrayList2.remove(r7eVar2.a);
                this.h.remove(i);
                i--;
            }
            i++;
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            r7e r7eVar3 = new r7e();
            String str2 = (String) arrayList2.get(i2);
            r7eVar3.a = str2;
            String upperCase = str2.toUpperCase();
            r7eVar3.b = upperCase;
            r7eVar3.c = upperCase;
            r7eVar3.d = r7eVar3.a.toLowerCase();
            arrayList.add(r7eVar3);
        }
        this.e = 0;
        this.h.addAll(0, arrayList);
        int size = arrayList.size() + this.e;
        this.e = size;
        if (r7eVar != null) {
            this.h.add(0, r7eVar);
            size = this.e + 1;
            this.e = size;
        }
        if (size <= 0) {
            this.e = -1;
        }
    }

    public final void l0(int i, View view) {
        r7e r7eVar;
        ArrayList arrayList;
        if (getParentActivity() == null || this.parentLayout == null || !(view instanceof dnd)) {
            return;
        }
        int i2 = 0;
        boolean z = this.b.getAdapter() == this.c;
        if (!z || (arrayList = this.f) == null) {
            int i3 = this.e;
            if (i3 >= 0 && i > i3) {
                i--;
            }
            r7eVar = (i < 0 || i >= this.h.size()) ? null : (r7e) this.h.get(i);
        } else {
            r7eVar = (r7e) arrayList.get(i);
        }
        if (r7eVar == null || r7eVar.a == null) {
            return;
        }
        lo6 lo6Var = oo6.D0().B;
        String str = r7eVar.a;
        boolean contains = this.r.contains(str);
        HashSet hashSet = this.r;
        if (contains) {
            Collection.-EL.removeIf(hashSet, new ec6(str, (byte) 2));
        } else {
            hashSet.add(str);
        }
        if (this.r.size() == 1 && this.r.contains(lo6Var.f)) {
            n0(null, null);
        } else {
            n0(this.r, Boolean.TRUE);
        }
        if (z) {
            int i4 = 0;
            while (i2 < this.f.size()) {
                if (TextUtils.equals(str, ((r7e) this.f.get(i2)).a)) {
                    m0(i4);
                }
                i2++;
                i4++;
            }
        } else {
            int i5 = 0;
            while (i2 < this.h.size()) {
                if (i5 == this.e) {
                    i5++;
                }
                if (TextUtils.equals(str, ((r7e) this.h.get(i2)).a)) {
                    m0(i5);
                }
                i2++;
                i5++;
            }
        }
        wp7.w1(this.currentAccount).o4.g();
    }

    public final void m0(int i) {
        int b;
        un9 adapter = this.b.getAdapter();
        for (int i2 = 0; i2 < this.b.getChildCount(); i2++) {
            qo9 W = this.b.W(this.b.getChildAt(i2));
            if (W != null && (b = W.b()) != -1 && b == i) {
                adapter.t(W, i);
                return;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        this.n = k0();
        this.r = k0();
        j0();
        oo6.D0().V0(this.currentAccount, true);
        q28.e().b(this, q28.H4);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        q28.e().n(this, q28.H4);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        hc6 hc6Var = this.a;
        if (hc6Var != null) {
            hc6Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
