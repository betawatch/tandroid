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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ru9 extends e implements r28 {
    public static boolean s;
    public static HashSet w;
    public oc6 a;
    public un9 b;
    public oc6 c;
    public aa4 d;
    public int e;
    public ArrayList f;
    public ArrayList h;
    public HashSet n;
    public HashSet r;

    public ru9() {
        super(null);
        this.e = -1;
    }

    public static void g0(boolean z) {
        final byte b = 0;
        boolean z2 = cq7.g1().getBoolean("translate_button_restricted_languages_changed", false);
        final byte b2 = 2;
        if (cq7.g1().getInt("translate_button_restricted_languages_version", 0) != 2 || (z && !z2)) {
            zo0 zo0Var = new zo0((byte) 23);
            final HashSet hashSet = new HashSet();
            final byte b3 = 1;
            Utilities.u(0, new cxc() { // from class: qu9
                @Override // cxc
                public final void a(Object obj) {
                    byte b4 = b;
                    HashSet hashSet2 = hashSet;
                    Runnable runnable = (Runnable) obj;
                    switch (b4) {
                        case 0:
                            try {
                                String str = uo6.D0().B.f;
                                if (onc.G0(str, null, null) != null) {
                                    hashSet2.add(str);
                                }
                            } catch (Exception e) {
                                rk4.g(e, true);
                            }
                            runnable.run();
                            break;
                        case 1:
                            try {
                                String language = Resources.getSystem().getConfiguration().locale.getLanguage();
                                if (onc.G0(language, null, null) != null) {
                                    hashSet2.add(language);
                                }
                            } catch (Exception e2) {
                                rk4.g(e2, true);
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
                                            if (onc.G0(locale, null, null) != null) {
                                                hashSet2.add(locale);
                                            }
                                        }
                                    }
                                }
                            } catch (Exception e3) {
                                rk4.g(e3, true);
                            }
                            runnable.run();
                            break;
                    }
                }
            }, new cxc() { // from class: qu9
                @Override // cxc
                public final void a(Object obj) {
                    byte b4 = b3;
                    HashSet hashSet2 = hashSet;
                    Runnable runnable = (Runnable) obj;
                    switch (b4) {
                        case 0:
                            try {
                                String str = uo6.D0().B.f;
                                if (onc.G0(str, null, null) != null) {
                                    hashSet2.add(str);
                                }
                            } catch (Exception e) {
                                rk4.g(e, true);
                            }
                            runnable.run();
                            break;
                        case 1:
                            try {
                                String language = Resources.getSystem().getConfiguration().locale.getLanguage();
                                if (onc.G0(language, null, null) != null) {
                                    hashSet2.add(language);
                                }
                            } catch (Exception e2) {
                                rk4.g(e2, true);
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
                                            if (onc.G0(locale, null, null) != null) {
                                                hashSet2.add(locale);
                                            }
                                        }
                                    }
                                }
                            } catch (Exception e3) {
                                rk4.g(e3, true);
                            }
                            runnable.run();
                            break;
                    }
                }
            }, new cxc() { // from class: qu9
                @Override // cxc
                public final void a(Object obj) {
                    byte b4 = b2;
                    HashSet hashSet2 = hashSet;
                    Runnable runnable = (Runnable) obj;
                    switch (b4) {
                        case 0:
                            try {
                                String str = uo6.D0().B.f;
                                if (onc.G0(str, null, null) != null) {
                                    hashSet2.add(str);
                                }
                            } catch (Exception e) {
                                rk4.g(e, true);
                            }
                            runnable.run();
                            break;
                        case 1:
                            try {
                                String language = Resources.getSystem().getConfiguration().locale.getLanguage();
                                if (onc.G0(language, null, null) != null) {
                                    hashSet2.add(language);
                                }
                            } catch (Exception e2) {
                                rk4.g(e2, true);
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
                                            if (onc.G0(locale, null, null) != null) {
                                                hashSet2.add(locale);
                                            }
                                        }
                                    }
                                }
                            } catch (Exception e3) {
                                rk4.g(e3, true);
                            }
                            runnable.run();
                            break;
                    }
                }
            }, new ut9(zo0Var, hashSet, b3));
        }
    }

    public static void h0() {
        s = false;
        cq7.g1().edit().remove("translate_button_restricted_languages_changed").remove("translate_button_restricted_languages_version").remove("translate_button_restricted_languages").apply();
        g0(false);
    }

    public static HashSet j0() {
        if (!s) {
            Set<String> stringSet = cq7.g1().getStringSet("translate_button_restricted_languages", null);
            w = stringSet != null ? new HashSet(stringSet) : null;
            s = true;
        }
        HashSet hashSet = w;
        if (hashSet != null) {
            return hashSet;
        }
        String[] strArr = {uo6.D0().B.f};
        HashSet hashSet2 = new HashSet(cgf.a(1));
        Collections.addAll(hashSet2, strArr);
        w = hashSet2;
        return hashSet2;
    }

    public static void m0(HashSet hashSet, Boolean bool) {
        w = hashSet;
        s = true;
        SharedPreferences.Editor edit = cq7.g1().edit();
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
        hashSet.add(Integer.valueOf(d7c.u6));
        hashSet.add(Integer.valueOf(d7c.A6));
        hashSet.add(Integer.valueOf(d7c.X6));
        hashSet.add(Integer.valueOf(d7c.c6));
        hashSet.add(Integer.valueOf(d7c.n8));
        hashSet.add(Integer.valueOf(d7c.u8));
        hashSet.add(Integer.valueOf(d7c.p8));
        hashSet.add(Integer.valueOf(d7c.m8));
        hashSet.add(Integer.valueOf(d7c.X5));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(uo6.M0(2131751281, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new y39(this, (byte) 9));
        c4b a = this.simpleActionBar.F().a(0, R.drawable.outline_header_search);
        a.N();
        a.H0 = new j40(this, (byte) 21);
        a.setSearchFieldHint(uo6.M0(2131745398, null));
        this.a = new oc6(this, context, false, (byte) 1);
        this.c = new oc6(this, context, 1 == true ? 1 : 0, 1 == true ? 1 : 0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        aa4 aa4Var = new aa4(context, null);
        this.d = aa4Var;
        aa4Var.setText(uo6.M0(2131747736, null));
        this.d.c();
        this.d.setShowAtCenter(true);
        un9 un9Var = new un9(context, null);
        this.b = un9Var;
        un9Var.z1();
        this.b.setEmptyView(this.d);
        this.b.setSectionsDrawBackground(true);
        this.b.setLayoutManager(new bi6(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        frameLayout.addView(this.b, eff.c(-1.0f, -1));
        frameLayout.addView(this.d, eff.c(-1.0f, -1));
        this.b.setOnItemClickListener(new nf9(this, (byte) 4));
        this.b.setOnScrollListener(new wj7(this, (byte) 17));
        return this.fragmentView;
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != v28.H4 || this.a == null) {
            return;
        }
        i0();
        this.a.f();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final un9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new h8c(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.W6));
        arrayList.add(new h8c(this.b, 0, new Class[]{cc6.class}, new String[]{"checkImage"}, (Drawable[]) null, (g8c) null, d7c.vi));
        return arrayList;
    }

    public final void i0() {
        this.h = yoc.n();
        String str = uo6.D0().B.f;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(this.n);
        qoc qocVar = null;
        int i = 0;
        while (i < this.h.size()) {
            qoc qocVar2 = (qoc) this.h.get(i);
            if (TextUtils.equals(qocVar2.a, str)) {
                arrayList2.remove(qocVar2.a);
                this.h.remove(i);
                i--;
                qocVar = qocVar2;
            } else if (this.n.contains(qocVar2.a)) {
                arrayList.add(qocVar2);
                arrayList2.remove(qocVar2.a);
                this.h.remove(i);
                i--;
            }
            i++;
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            qoc qocVar3 = new qoc();
            String str2 = (String) arrayList2.get(i2);
            qocVar3.a = str2;
            String upperCase = str2.toUpperCase();
            qocVar3.b = upperCase;
            qocVar3.c = upperCase;
            qocVar3.d = qocVar3.a.toLowerCase();
            arrayList.add(qocVar3);
        }
        this.e = 0;
        this.h.addAll(0, arrayList);
        int size = arrayList.size() + this.e;
        this.e = size;
        if (qocVar != null) {
            this.h.add(0, qocVar);
            size = this.e + 1;
            this.e = size;
        }
        if (size <= 0) {
            this.e = -1;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void k0(int i, View view) {
        qoc qocVar;
        ArrayList arrayList;
        if (getParentActivity() == null || this.parentLayout == null || !(view instanceof b4c)) {
            return;
        }
        int i2 = 0;
        boolean z = this.b.getAdapter() == this.c;
        if (!z || (arrayList = this.f) == null) {
            int i3 = this.e;
            if (i3 >= 0 && i > i3) {
                i--;
            }
            qocVar = (i < 0 || i >= this.h.size()) ? null : (qoc) this.h.get(i);
        } else {
            qocVar = (qoc) arrayList.get(i);
        }
        if (qocVar == null || qocVar.a == null) {
            return;
        }
        ro6 ro6Var = uo6.D0().B;
        String str = qocVar.a;
        boolean contains = this.r.contains(str);
        HashSet hashSet = this.r;
        if (contains) {
            Collection.-EL.removeIf(hashSet, new lc6(str, (byte) 2));
        } else {
            hashSet.add(str);
        }
        if (this.r.size() == 1 && this.r.contains(ro6Var.f)) {
            m0(null, null);
        } else {
            m0(this.r, Boolean.TRUE);
        }
        if (z) {
            int i4 = 0;
            while (i2 < this.f.size()) {
                if (TextUtils.equals(str, ((qoc) this.f.get(i2)).a)) {
                    l0(i4);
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
                if (TextUtils.equals(str, ((qoc) this.h.get(i2)).a)) {
                    l0(i5);
                }
                i2++;
                i5++;
            }
        }
        cq7.w1(this.currentAccount).o4.g();
    }

    public final void l0(int i) {
        int b;
        zn9 adapter = this.b.getAdapter();
        for (int i2 = 0; i2 < this.b.getChildCount(); i2++) {
            vo9 W = this.b.W(this.b.getChildAt(i2));
            if (W != null && (b = W.b()) != -1 && b == i) {
                adapter.t(W, i);
                return;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        this.n = j0();
        this.r = j0();
        i0();
        uo6.D0().V0(this.currentAccount, true);
        v28.e().b(this, v28.H4);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        v28.e().n(this, v28.H4);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        oc6 oc6Var = this.a;
        if (oc6Var != null) {
            oc6Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
