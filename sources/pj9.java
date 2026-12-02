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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class pj9 extends e implements as7 {
    public static boolean s;
    public static HashSet w;
    public k36 a;
    public mc9 b;
    public k36 c;
    public e54 d;
    public int e;
    public ArrayList f;
    public ArrayList h;
    public HashSet n;
    public HashSet r;

    public pj9() {
        super(null);
        this.e = -1;
    }

    public static void Z(boolean z) {
        final byte b = 0;
        boolean z2 = zg7.e1().getBoolean("translate_button_restricted_languages_changed", false);
        final byte b2 = 2;
        if (zg7.e1().getInt("translate_button_restricted_languages_version", 0) != 2 || (z && !z2)) {
            ym0 ym0Var = new ym0((byte) 24);
            final HashSet hashSet = new HashSet();
            final byte b3 = 1;
            Utilities.u(0, new qic() { // from class: oj9
                @Override // qic
                public final void a(Object obj) {
                    byte b4 = b;
                    HashSet hashSet2 = hashSet;
                    Runnable runnable = (Runnable) obj;
                    switch (b4) {
                        case 0:
                            try {
                                String str = pf6.D0().B.f;
                                if (p9c.E0(str, null, null) != null) {
                                    hashSet2.add(str);
                                }
                            } catch (Exception e) {
                                ve4.g(e, true);
                            }
                            runnable.run();
                            break;
                        case 1:
                            try {
                                String language = Resources.getSystem().getConfiguration().locale.getLanguage();
                                if (p9c.E0(language, null, null) != null) {
                                    hashSet2.add(language);
                                }
                            } catch (Exception e2) {
                                ve4.g(e2, true);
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
                                            if (p9c.E0(locale, null, null) != null) {
                                                hashSet2.add(locale);
                                            }
                                        }
                                    }
                                }
                            } catch (Exception e3) {
                                ve4.g(e3, true);
                            }
                            runnable.run();
                            break;
                    }
                }
            }, new qic() { // from class: oj9
                @Override // qic
                public final void a(Object obj) {
                    byte b4 = b3;
                    HashSet hashSet2 = hashSet;
                    Runnable runnable = (Runnable) obj;
                    switch (b4) {
                        case 0:
                            try {
                                String str = pf6.D0().B.f;
                                if (p9c.E0(str, null, null) != null) {
                                    hashSet2.add(str);
                                }
                            } catch (Exception e) {
                                ve4.g(e, true);
                            }
                            runnable.run();
                            break;
                        case 1:
                            try {
                                String language = Resources.getSystem().getConfiguration().locale.getLanguage();
                                if (p9c.E0(language, null, null) != null) {
                                    hashSet2.add(language);
                                }
                            } catch (Exception e2) {
                                ve4.g(e2, true);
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
                                            if (p9c.E0(locale, null, null) != null) {
                                                hashSet2.add(locale);
                                            }
                                        }
                                    }
                                }
                            } catch (Exception e3) {
                                ve4.g(e3, true);
                            }
                            runnable.run();
                            break;
                    }
                }
            }, new qic() { // from class: oj9
                @Override // qic
                public final void a(Object obj) {
                    byte b4 = b2;
                    HashSet hashSet2 = hashSet;
                    Runnable runnable = (Runnable) obj;
                    switch (b4) {
                        case 0:
                            try {
                                String str = pf6.D0().B.f;
                                if (p9c.E0(str, null, null) != null) {
                                    hashSet2.add(str);
                                }
                            } catch (Exception e) {
                                ve4.g(e, true);
                            }
                            runnable.run();
                            break;
                        case 1:
                            try {
                                String language = Resources.getSystem().getConfiguration().locale.getLanguage();
                                if (p9c.E0(language, null, null) != null) {
                                    hashSet2.add(language);
                                }
                            } catch (Exception e2) {
                                ve4.g(e2, true);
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
                                            if (p9c.E0(locale, null, null) != null) {
                                                hashSet2.add(locale);
                                            }
                                        }
                                    }
                                }
                            } catch (Exception e3) {
                                ve4.g(e3, true);
                            }
                            runnable.run();
                            break;
                    }
                }
            }, new u65(ym0Var, hashSet, (byte) 26));
        }
    }

    public static void a0() {
        s = false;
        zg7.e1().edit().remove("translate_button_restricted_languages_changed").remove("translate_button_restricted_languages_version").remove("translate_button_restricted_languages").apply();
        Z(false);
    }

    public static HashSet c0() {
        if (!s) {
            Set<String> stringSet = zg7.e1().getStringSet("translate_button_restricted_languages", null);
            w = stringSet != null ? new HashSet(stringSet) : null;
            s = true;
        }
        HashSet hashSet = w;
        if (hashSet != null) {
            return hashSet;
        }
        String[] strArr = {pf6.D0().B.f};
        HashSet hashSet2 = new HashSet(uze.a(1));
        Collections.addAll(hashSet2, strArr);
        w = hashSet2;
        return hashSet2;
    }

    public static void f0(HashSet hashSet, Boolean bool) {
        w = hashSet;
        s = true;
        SharedPreferences.Editor edit = zg7.e1().edit();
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
        hashSet.add(Integer.valueOf(xtb.A6));
        hashSet.add(Integer.valueOf(xtb.G6));
        hashSet.add(Integer.valueOf(xtb.d7));
        hashSet.add(Integer.valueOf(xtb.i6));
        hashSet.add(Integer.valueOf(xtb.t8));
        hashSet.add(Integer.valueOf(xtb.A8));
        hashSet.add(Integer.valueOf(xtb.v8));
        hashSet.add(Integer.valueOf(xtb.s8));
        hashSet.add(Integer.valueOf(xtb.d6));
    }

    public final void b0() {
        this.h = zac.m();
        String str = pf6.D0().B.f;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(this.n);
        sac sacVar = null;
        int i = 0;
        while (i < this.h.size()) {
            sac sacVar2 = (sac) this.h.get(i);
            if (TextUtils.equals(sacVar2.a, str)) {
                arrayList2.remove(sacVar2.a);
                this.h.remove(i);
                i--;
                sacVar = sacVar2;
            } else if (this.n.contains(sacVar2.a)) {
                arrayList.add(sacVar2);
                arrayList2.remove(sacVar2.a);
                this.h.remove(i);
                i--;
            }
            i++;
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            sac sacVar3 = new sac();
            String str2 = (String) arrayList2.get(i2);
            sacVar3.a = str2;
            String upperCase = str2.toUpperCase();
            sacVar3.b = upperCase;
            sacVar3.c = upperCase;
            sacVar3.d = sacVar3.a.toLowerCase();
            arrayList.add(sacVar3);
        }
        this.e = 0;
        this.h.addAll(0, arrayList);
        int size = arrayList.size() + this.e;
        this.e = size;
        if (sacVar != null) {
            this.h.add(0, sacVar);
            size = this.e + 1;
            this.e = size;
        }
        if (size <= 0) {
            this.e = -1;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(pf6.M0(2131751315, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new bt8(this, (byte) 9));
        ira a = this.simpleActionBar.E().a(0, R.drawable.outline_header_search);
        a.N();
        a.E0 = new o20(this, (byte) 21);
        a.setSearchFieldHint(pf6.M0(2131745551, null));
        this.a = new k36(this, context, false, (byte) 1);
        this.c = new k36(this, context, 1 == true ? 1 : 0, 1 == true ? 1 : 0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        e54 e54Var = new e54(context, null);
        this.d = e54Var;
        e54Var.setText(pf6.M0(2131747885, null));
        this.d.c();
        this.d.setShowAtCenter(true);
        mc9 mc9Var = new mc9(context, null);
        this.b = mc9Var;
        mc9Var.y1();
        this.b.setEmptyView(this.d);
        this.b.setSectionsDrawBackground(true);
        this.b.setLayoutManager(new v86(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        frameLayout.addView(this.b, tye.c(-1.0f, -1));
        frameLayout.addView(this.d, tye.c(-1.0f, -1));
        this.b.setOnItemClickListener(new d99(this, (byte) 2));
        this.b.setOnScrollListener(new mu7(this, (byte) 14));
        return this.fragmentView;
    }

    public final void d0(int i, View view) {
        sac sacVar;
        ArrayList arrayList;
        if (getParentActivity() == null || this.parentLayout == null || !(view instanceof vqb)) {
            return;
        }
        int i2 = 0;
        boolean z = this.b.getAdapter() == this.c;
        if (!z || (arrayList = this.f) == null) {
            int i3 = this.e;
            if (i3 >= 0 && i > i3) {
                i--;
            }
            sacVar = (i < 0 || i >= this.h.size()) ? null : (sac) this.h.get(i);
        } else {
            sacVar = (sac) arrayList.get(i);
        }
        if (sacVar == null || sacVar.a == null) {
            return;
        }
        mf6 mf6Var = pf6.D0().B;
        String str = sacVar.a;
        boolean contains = this.r.contains(str);
        HashSet hashSet = this.r;
        if (contains) {
            Collection.-EL.removeIf(hashSet, new i36(str, (byte) 2));
        } else {
            hashSet.add(str);
        }
        if (this.r.size() == 1 && this.r.contains(mf6Var.f)) {
            f0(null, null);
        } else {
            f0(this.r, Boolean.TRUE);
        }
        if (z) {
            int i4 = 0;
            while (i2 < this.f.size()) {
                if (TextUtils.equals(str, ((sac) this.f.get(i2)).a)) {
                    e0(i4);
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
                if (TextUtils.equals(str, ((sac) this.h.get(i2)).a)) {
                    e0(i5);
                }
                i2++;
                i5++;
            }
        }
        zg7.s1(this.currentAccount).j4.f();
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != es7.B4 || this.a == null) {
            return;
        }
        b0();
        this.a.f();
    }

    public final void e0(int i) {
        int b;
        sc9 adapter = this.b.getAdapter();
        for (int i2 = 0; i2 < this.b.getChildCount(); i2++) {
            pd9 U = this.b.U(this.b.getChildAt(i2));
            if (U != null && (b = U.b()) != -1 && b == i) {
                adapter.t(U, i);
                return;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final mc9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new xub(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.c7));
        arrayList.add(new xub(this.b, 0, new Class[]{z26.class}, new String[]{"checkImage"}, (Drawable[]) null, (wub) null, xtb.Di));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        this.n = c0();
        this.r = c0();
        b0();
        pf6.D0().V0(this.currentAccount, true);
        es7.e().b(this, es7.B4);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        es7.e().n(this, es7.B4);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        k36 k36Var = this.a;
        if (k36Var != null) {
            k36Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
