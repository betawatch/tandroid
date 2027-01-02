// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.util.LongSparseArray;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ad3 extends LinearLayout implements xue {
    public int H;
    public final tve a;
    public h66 b;
    public final zd2 c;
    public final n39 d;
    public final wre e;
    public final wre f;
    public int h;
    public final byte n;
    public byte r;
    public Boolean s;
    public dve w;
    public boolean x;
    public km9 y;

    /* JADX WARN: Multi-variable type inference failed */
    public ad3(Context context, e eVar, int i) {
        super(context);
        h66 h66Var;
        ave aveVar = null;
        this.b = null;
        this.h = -1;
        this.s = null;
        this.n = i;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        addView(frameLayout, f2i.c(-2.0f, -1));
        zd2 zd2Var = new zd2(eVar.getCurrentAccount(), 0L, null, (i == 0 || i == -1) ? 0 : 1);
        this.c = zd2Var;
        tve tveVar = new tve(getContext(), aveVar, (byte) 5);
        this.a = tveVar;
        tveVar.setAdapter(zd2Var);
        tveVar.setSelectorDrawableColor(0);
        tveVar.setClipChildren(false);
        tveVar.setClipToPadding(false);
        tveVar.setHasFixedSize(true);
        tveVar.setItemAnimator(null);
        tveVar.setNestedScrollingEnabled(false);
        b();
        tveVar.setFocusable(false);
        tveVar.setPadding(pm.M(12.0f), 0, pm.M(12.0f), 0);
        tveVar.setOnItemClickListener(new k0(this, eVar, (byte) 11));
        fl4 fl4Var = new fl4(getContext(), null);
        fl4Var.setViewType(14);
        fl4Var.setVisibility(0);
        if (i == 0 || i == -1) {
            frameLayout.addView(fl4Var, f2i.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
            frameLayout.addView(tveVar, f2i.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
        } else {
            frameLayout.addView(fl4Var, f2i.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
            frameLayout.addView(tveVar, f2i.d(-1, -2.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
        }
        tveVar.setEmptyView(fl4Var);
        tveVar.a2 = true;
        tveVar.b2 = false;
        if (i == 0) {
            n39 n39Var = new n39(R.raw.sun_outline, pm.M(28.0f), pm.M(28.0f), true, null);
            this.d = n39Var;
            n39Var.h = true;
            n39Var.d0 = true;
            n39Var.j();
            wre wreVar = new wre(context);
            this.e = wreVar;
            int i2 = eve.c6;
            km9 d0 = eve.d0(eve.v0(null, i2, false), 2, -1);
            bwe M = fwe.M(i2);
            wreVar.setBackground(d0);
            fwe.j(wreVar, d0, null, M, null);
            addView(wreVar, f2i.c(-2.0f, -1));
            wre wreVar2 = new wre(context);
            this.f = wreVar2;
            wreVar2.o(R.drawable.msg_colors, md6.M0(2131745014, null), false);
            addView(wreVar2, f2i.c(-2.0f, -1));
            wreVar.setOnClickListener(new yc3(this, eVar, r9));
            n39Var.h = true;
            wreVar2.setOnClickListener(new x71(eVar, (byte) 29));
            if (eve.j1()) {
                wreVar.p(md6.M0(2131744989, null), n39Var, true);
                wreVar.y += 2;
            } else {
                n39Var.I(n39Var.e[0] - 1);
                wreVar.p(md6.M0(2131744990, null), n39Var, true);
                wreVar.y += 2;
            }
        }
        if (!ut6.e0(eVar.getCurrentAccount()).E0.isEmpty()) {
            ArrayList arrayList = new ArrayList(ut6.e0(eVar.getCurrentAccount()).E0);
            if (i == 0) {
                oz3 oz3Var = new oz3(eVar.getCurrentAccount());
                oz3Var.e = "🎨";
                oz3Var.c = kwe.d("🎨");
                oz3Var.d = eci.a(oz3Var.e);
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String string = sharedPreferences.getString("lastDayCustomTheme", null);
                int i3 = sharedPreferences.getInt("lastDayCustomThemeAccentId", -1);
                int i4 = 99;
                String str = "Blue";
                if (string == null || eve.Q0(string) == null) {
                    string = sharedPreferences.getString("lastDayTheme", "Blue");
                    dve Q0 = eve.Q0(string);
                    if (Q0 == null) {
                        i3 = 99;
                        string = "Blue";
                    } else {
                        i3 = Q0.c0;
                    }
                    sharedPreferences.edit().putString("lastDayCustomTheme", string).apply();
                } else if (i3 == -1) {
                    i3 = eve.Q0(string).j0;
                }
                if (i3 != -1) {
                    str = string;
                    i4 = i3;
                }
                String string2 = sharedPreferences.getString("lastDarkCustomTheme", null);
                int i5 = sharedPreferences.getInt("lastDarkCustomThemeAccentId", -1);
                String str2 = "Dark Blue";
                if (string2 == null || eve.Q0(string2) == null) {
                    string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    dve Q02 = eve.Q0(string2);
                    if (Q02 == null) {
                        i5 = 0;
                        string2 = "Dark Blue";
                    } else {
                        i5 = Q02.c0;
                    }
                    sharedPreferences.edit().putString("lastDarkCustomTheme", string2).apply();
                } else if (i5 == -1) {
                    i5 = eve.Q0(str).j0;
                }
                if (i5 == -1) {
                    i5 = 0;
                } else {
                    str2 = string2;
                }
                nz3 nz3Var = new nz3();
                nz3Var.a = eve.Q0(str);
                nz3Var.e = i4;
                oz3Var.f.add(nz3Var);
                oz3Var.f.add(null);
                nz3 nz3Var2 = new nz3();
                nz3Var2.a = eve.Q0(str2);
                nz3Var2.e = i5;
                oz3Var.f.add(nz3Var2);
                oz3Var.f.add(null);
                oz3Var.n(eVar.getCurrentAccount());
                ae2 ae2Var = new ae2(oz3Var);
                ae2Var.c = eve.j1() ? (byte) 0 : (byte) 2;
                arrayList.add(ae2Var);
            }
            zd2Var.d = arrayList;
            zd2Var.f();
        }
        a();
        c();
        updateColors();
        int i6 = this.h;
        if (i6 < 0 || (h66Var = this.b) == null) {
            return;
        }
        h66Var.g1(i6, pm.M(16.0f));
    }

    public final void a() {
        ArrayList arrayList;
        byte b;
        byte b2;
        this.w = eve.I;
        this.x = eve.j1();
        byte b3 = this.n;
        if (b3 == 0 || b3 == -1) {
            this.r = eve.j1() ? (byte) 0 : (byte) 2;
        } else if (eve.I.k().equals("Blue")) {
            this.r = (byte) 0;
        } else if (eve.I.k().equals("Day")) {
            this.r = (byte) 1;
        } else if (eve.I.k().equals("Night")) {
            this.r = (byte) 2;
        } else if (eve.I.k().equals("Dark Blue")) {
            this.r = (byte) 3;
        } else {
            if (eve.j1() && ((b2 = this.r) == 2 || b2 == 3)) {
                this.r = (byte) 0;
            }
            if (!eve.j1() && ((b = this.r) == 0 || b == 1)) {
                this.r = (byte) 2;
            }
        }
        zd2 zd2Var = this.c;
        if (zd2Var.d != null) {
            int i = 0;
            while (true) {
                int size = zd2Var.d.size();
                arrayList = zd2Var.d;
                if (i >= size) {
                    break;
                }
                ((ae2) arrayList.get(i)).c = this.r;
                i++;
            }
            zd2Var.m(0, arrayList.size());
        }
        c();
    }

    public final void b() {
        Point point = pm.q;
        boolean z = point.y > point.x;
        Boolean bool = this.s;
        if (bool == null || bool.booleanValue() != z) {
            tve tveVar = this.a;
            byte b = this.n;
            if (b != 0 && b != -1) {
                int i = z ? 3 : 9;
                h66 h66Var = this.b;
                if (h66Var instanceof z85) {
                    ((z85) h66Var).x1(i);
                } else {
                    tveVar.setHasFixedSize(false);
                    getContext();
                    z85 z85Var = new z85(i);
                    z85Var.O = new zc3((byte) 0);
                    this.b = z85Var;
                    tveVar.setLayoutManager(z85Var);
                }
            } else if (this.b == null) {
                getContext();
                h66 h66Var2 = new h66(0, false);
                this.b = h66Var2;
                tveVar.setLayoutManager(h66Var2);
            }
            this.s = Boolean.valueOf(z);
        }
    }

    public final void c() {
        zd2 zd2Var = this.c;
        if (zd2Var.d == null) {
            return;
        }
        this.h = -1;
        int i = 0;
        while (true) {
            if (i >= zd2Var.d.size()) {
                break;
            }
            i1d i1dVar = ((nz3) ((ae2) zd2Var.d.get(i)).a.f.get(this.r)).b;
            dve j = ((ae2) zd2Var.d.get(i)).a.j(this.r);
            if (i1dVar != null) {
                if (eve.I.a.equals(eve.p0(i1dVar.settings.get(((nz3) ((ae2) zd2Var.d.get(i)).a.f.get(this.r)).d)))) {
                    LongSparseArray longSparseArray = eve.I.g0;
                    if (longSparseArray != null) {
                        cve cveVar = (cve) longSparseArray.get(i1dVar.id);
                        if (cveVar != null && cveVar.a == eve.I.c0) {
                            this.h = i;
                            break;
                        }
                    } else {
                        this.h = i;
                        break;
                    }
                } else {
                    continue;
                }
                i++;
            } else {
                if (j != null) {
                    if (eve.I.a.equals(j.k())) {
                        if (((nz3) ((ae2) zd2Var.d.get(i)).a.f.get(this.r)).e == eve.I.c0) {
                            this.h = i;
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    continue;
                }
                i++;
            }
        }
        if (this.h == -1 && this.n != 3) {
            this.h = zd2Var.d.size() - 1;
        }
        int i2 = 0;
        while (i2 < zd2Var.d.size()) {
            ((ae2) zd2Var.d.get(i2)).d = i2 == this.h;
            i2++;
        }
        zd2Var.E(this.h);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        b();
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        super.setBackgroundColor(i);
        updateColors();
    }

    @Override // xue
    public final void updateColors() {
        dve dveVar;
        n39 n39Var;
        if (this.c != null && (dveVar = this.w) != null && (dveVar != eve.I || this.x != eve.j1())) {
            a();
            if (this.e != null && (n39Var = this.d) != null) {
                if (!n39Var.m0) {
                    this.d.I(eve.j1() ? 0 : this.d.e[0] - 1);
                }
                this.e.p(md6.M0(eve.j1() ? 2131744989 : 2131744990, null), this.d, true);
                this.e.y += 2;
            }
        }
        byte b = this.n;
        if (b == 0 || b == -1) {
            n39 n39Var2 = this.d;
            if (n39Var2 != null) {
                n39Var2.setColorFilter(new PorterDuffColorFilter(eve.v0(null, eve.k6, false), PorterDuff.Mode.SRC_IN));
            }
            wre wreVar = this.e;
            if (wreVar != null) {
                eve.G1(wreVar.getBackground(), eve.v0(null, eve.c6, false), true);
                this.e.g(-1, eve.k6);
            }
            if (this.f != null) {
                int v0 = eve.v0(null, eve.X5, false);
                int v02 = eve.v0(null, eve.c6, false);
                km9 km9Var = this.y;
                if (qm8.B(km9Var) && this.f.getBackground() == km9Var && km9Var.getNumberOfLayers() > 0 && (km9Var.getDrawable(0) instanceof ColorDrawable)) {
                    ((ColorDrawable) km9Var.getDrawable(0)).setColor(v0);
                    if (v02 != this.H) {
                        this.H = v02;
                        km9Var.setColor(ColorStateList.valueOf(v02));
                    }
                } else {
                    wre wreVar2 = this.f;
                    km9 e0 = eve.e0(v0, v02);
                    this.y = e0;
                    wreVar2.setBackground(e0);
                    this.H = v02;
                }
                wre wreVar3 = this.f;
                int i = eve.k6;
                wreVar3.g(i, i);
            }
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
