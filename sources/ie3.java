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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ie3 extends LinearLayout implements tqb {
    public int E;
    public final srb a;
    public v66 b;
    public final sf2 c;
    public final q49 d;
    public final tnb e;
    public final tnb f;
    public int h;
    public final byte n;
    public byte r;
    public Boolean s;
    public arb w;
    public boolean x;
    public hg0 y;

    /* JADX WARN: Multi-variable type inference failed */
    public ie3(Context context, e eVar, int i) {
        super(context);
        v66 v66Var;
        wqb wqbVar = null;
        this.b = null;
        this.h = -1;
        this.s = null;
        this.n = i;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        addView(frameLayout, dve.c(-2.0f, -1));
        sf2 sf2Var = new sf2(eVar.getCurrentAccount(), 0L, null, (i == 0 || i == -1) ? 0 : 1);
        this.c = sf2Var;
        srb srbVar = new srb(getContext(), wqbVar, (byte) 5);
        this.a = srbVar;
        srbVar.setAdapter(sf2Var);
        srbVar.setSelectorDrawableColor(0);
        srbVar.setClipChildren(false);
        srbVar.setClipToPadding(false);
        srbVar.setHasFixedSize(true);
        srbVar.setItemAnimator(null);
        srbVar.setNestedScrollingEnabled(false);
        b();
        srbVar.setFocusable(false);
        srbVar.setPadding(hm.L(12.0f), 0, hm.L(12.0f), 0);
        srbVar.setOnItemClickListener(new l0(this, eVar, (byte) 11));
        xl4 xl4Var = new xl4(getContext(), null);
        xl4Var.setViewType(14);
        xl4Var.setVisibility(0);
        if (i == 0 || i == -1) {
            frameLayout.addView(xl4Var, dve.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
            frameLayout.addView(srbVar, dve.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
        } else {
            frameLayout.addView(xl4Var, dve.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
            frameLayout.addView(srbVar, dve.d(-1, -2.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
        }
        srbVar.setEmptyView(xl4Var);
        srbVar.X1 = true;
        srbVar.Y1 = false;
        if (i == 0) {
            q49 q49Var = new q49(R.raw.sun_outline, hm.L(28.0f), hm.L(28.0f), true, null);
            this.d = q49Var;
            q49Var.h = true;
            q49Var.a0 = true;
            q49Var.j();
            tnb tnbVar = new tnb(context);
            this.e = tnbVar;
            int i2 = brb.i6;
            hg0 f0 = brb.f0(brb.w0(null, i2, false), 2, -1);
            wrb M = asb.M(i2);
            tnbVar.setBackground(f0);
            asb.j(tnbVar, f0, null, M, null);
            addView(tnbVar, dve.c(-2.0f, -1));
            tnb tnbVar2 = new tnb(context);
            this.f = tnbVar2;
            tnbVar2.o(R.drawable.msg_colors, nd6.M0(2131745187, null), false);
            addView(tnbVar2, dve.c(-2.0f, -1));
            tnbVar.setOnClickListener(new ge3(this, eVar, r9));
            q49Var.h = true;
            tnbVar2.setOnClickListener(new l81(eVar, (byte) 28));
            if (brb.i1()) {
                tnbVar.p(nd6.M0(2131745162, null), q49Var, true);
                tnbVar.x += 2;
            } else {
                q49Var.H(q49Var.e[0] - 1);
                tnbVar.p(nd6.M0(2131745163, null), q49Var, true);
                tnbVar.x += 2;
            }
        }
        if (!iu6.d0(eVar.getCurrentAccount()).B0.isEmpty()) {
            ArrayList arrayList = new ArrayList(iu6.d0(eVar.getCurrentAccount()).B0);
            if (i == 0) {
                j04 j04Var = new j04(eVar.getCurrentAccount());
                j04Var.e = "🎨";
                j04Var.c = fsb.d("🎨");
                j04Var.d = TLRPC.ChatTheme.ofEmoticon(j04Var.e);
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String string = sharedPreferences.getString("lastDayCustomTheme", null);
                int i3 = sharedPreferences.getInt("lastDayCustomThemeAccentId", -1);
                int i4 = 99;
                String str = "Blue";
                if (string == null || brb.O0(string) == null) {
                    string = sharedPreferences.getString("lastDayTheme", "Blue");
                    arb O0 = brb.O0(string);
                    if (O0 == null) {
                        i3 = 99;
                        string = "Blue";
                    } else {
                        i3 = O0.Z;
                    }
                    sharedPreferences.edit().putString("lastDayCustomTheme", string).apply();
                } else if (i3 == -1) {
                    i3 = brb.O0(string).g0;
                }
                if (i3 != -1) {
                    str = string;
                    i4 = i3;
                }
                String string2 = sharedPreferences.getString("lastDarkCustomTheme", null);
                int i5 = sharedPreferences.getInt("lastDarkCustomThemeAccentId", -1);
                String str2 = "Dark Blue";
                if (string2 == null || brb.O0(string2) == null) {
                    string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    arb O02 = brb.O0(string2);
                    if (O02 == null) {
                        i5 = 0;
                        string2 = "Dark Blue";
                    } else {
                        i5 = O02.Z;
                    }
                    sharedPreferences.edit().putString("lastDarkCustomTheme", string2).apply();
                } else if (i5 == -1) {
                    i5 = brb.O0(str).g0;
                }
                if (i5 == -1) {
                    i5 = 0;
                } else {
                    str2 = string2;
                }
                i04 i04Var = new i04();
                i04Var.a = brb.O0(str);
                i04Var.e = i4;
                j04Var.f.add(i04Var);
                j04Var.f.add(null);
                i04 i04Var2 = new i04();
                i04Var2.a = brb.O0(str2);
                i04Var2.e = i5;
                j04Var.f.add(i04Var2);
                j04Var.f.add(null);
                j04Var.m(eVar.getCurrentAccount());
                tf2 tf2Var = new tf2(j04Var);
                tf2Var.c = brb.i1() ? (byte) 0 : (byte) 2;
                arrayList.add(tf2Var);
            }
            sf2Var.d = arrayList;
            sf2Var.f();
        }
        a();
        c();
        updateColors();
        int i6 = this.h;
        if (i6 < 0 || (v66Var = this.b) == null) {
            return;
        }
        v66Var.g1(i6, hm.L(16.0f));
    }

    public final void a() {
        ArrayList arrayList;
        byte b;
        byte b2;
        this.w = brb.I;
        this.x = brb.i1();
        byte b3 = this.n;
        if (b3 == 0 || b3 == -1) {
            this.r = brb.i1() ? (byte) 0 : (byte) 2;
        } else if (brb.I.k().equals("Blue")) {
            this.r = (byte) 0;
        } else if (brb.I.k().equals("Day")) {
            this.r = (byte) 1;
        } else if (brb.I.k().equals("Night")) {
            this.r = (byte) 2;
        } else if (brb.I.k().equals("Dark Blue")) {
            this.r = (byte) 3;
        } else {
            if (brb.i1() && ((b2 = this.r) == 2 || b2 == 3)) {
                this.r = (byte) 0;
            }
            if (!brb.i1() && ((b = this.r) == 0 || b == 1)) {
                this.r = (byte) 2;
            }
        }
        sf2 sf2Var = this.c;
        if (sf2Var.d != null) {
            int i = 0;
            while (true) {
                int size = sf2Var.d.size();
                arrayList = sf2Var.d;
                if (i >= size) {
                    break;
                }
                ((tf2) arrayList.get(i)).c = this.r;
                i++;
            }
            sf2Var.l(0, arrayList.size());
        }
        c();
    }

    public final void b() {
        Point point = hm.q;
        boolean z = point.y > point.x;
        Boolean bool = this.s;
        if (bool == null || bool.booleanValue() != z) {
            srb srbVar = this.a;
            byte b = this.n;
            if (b != 0 && b != -1) {
                int i = z ? 3 : 9;
                v66 v66Var = this.b;
                if (v66Var instanceof m75) {
                    ((m75) v66Var).x1(i);
                } else {
                    srbVar.setHasFixedSize(false);
                    getContext();
                    m75 m75Var = new m75(i);
                    m75Var.O = new he3((byte) 0);
                    this.b = m75Var;
                    srbVar.setLayoutManager(m75Var);
                }
            } else if (this.b == null) {
                getContext();
                v66 v66Var2 = new v66(0, false);
                this.b = v66Var2;
                srbVar.setLayoutManager(v66Var2);
            }
            this.s = Boolean.valueOf(z);
        }
    }

    public final void c() {
        sf2 sf2Var = this.c;
        if (sf2Var.d == null) {
            return;
        }
        this.h = -1;
        int i = 0;
        while (true) {
            if (i >= sf2Var.d.size()) {
                break;
            }
            TLRPC.TL_theme tL_theme = ((i04) ((tf2) sf2Var.d.get(i)).a.f.get(this.r)).b;
            arb i2 = ((tf2) sf2Var.d.get(i)).a.i(this.r);
            if (tL_theme != null) {
                if (brb.I.a.equals(brb.q0(tL_theme.settings.get(((i04) ((tf2) sf2Var.d.get(i)).a.f.get(this.r)).d)))) {
                    LongSparseArray longSparseArray = brb.I.d0;
                    if (longSparseArray != null) {
                        zqb zqbVar = (zqb) longSparseArray.get(tL_theme.id);
                        if (zqbVar != null && zqbVar.a == brb.I.Z) {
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
                if (i2 != null) {
                    if (brb.I.a.equals(i2.k())) {
                        if (((i04) ((tf2) sf2Var.d.get(i)).a.f.get(this.r)).e == brb.I.Z) {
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
            this.h = sf2Var.d.size() - 1;
        }
        int i3 = 0;
        while (i3 < sf2Var.d.size()) {
            ((tf2) sf2Var.d.get(i3)).d = i3 == this.h;
            i3++;
        }
        sf2Var.E(this.h);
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

    @Override // tqb
    public final void updateColors() {
        arb arbVar;
        q49 q49Var;
        if (this.c != null && (arbVar = this.w) != null && (arbVar != brb.I || this.x != brb.i1())) {
            a();
            if (this.e != null && (q49Var = this.d) != null) {
                if (!q49Var.l0) {
                    this.d.H(brb.i1() ? 0 : this.d.e[0] - 1);
                }
                this.e.p(nd6.M0(brb.i1() ? 2131745162 : 2131745163, null), this.d, true);
                this.e.x += 2;
            }
        }
        byte b = this.n;
        if (b == 0 || b == -1) {
            q49 q49Var2 = this.d;
            if (q49Var2 != null) {
                q49Var2.setColorFilter(new PorterDuffColorFilter(brb.w0(null, brb.q6, false), PorterDuff.Mode.SRC_IN));
            }
            tnb tnbVar = this.e;
            if (tnbVar != null) {
                brb.F1(tnbVar.getBackground(), brb.w0(null, brb.i6, false), true);
                this.e.g(-1, brb.q6);
            }
            if (this.f != null) {
                int w0 = brb.w0(null, brb.d6, false);
                int w02 = brb.w0(null, brb.i6, false);
                hg0 hg0Var = this.y;
                if (um8.A(hg0Var) && this.f.getBackground() == hg0Var && hg0Var.getNumberOfLayers() > 0 && (hg0Var.getDrawable(0) instanceof ColorDrawable)) {
                    ((ColorDrawable) hg0Var.getDrawable(0)).setColor(w0);
                    if (w02 != this.E) {
                        this.E = w02;
                        hg0Var.setColor(ColorStateList.valueOf(w02));
                    }
                } else {
                    tnb tnbVar2 = this.f;
                    hg0 g0 = brb.g0(w0, w02);
                    this.y = g0;
                    tnbVar2.setBackground(g0);
                    this.E = w02;
                }
                tnb tnbVar3 = this.f;
                int i = brb.q6;
                tnbVar3.g(i, i);
            }
        }
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
