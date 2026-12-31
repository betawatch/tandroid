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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ee3 extends LinearLayout implements tue {
    public int H;
    public final pve a;
    public l86 b;
    public final ue2 c;
    public final a79 d;
    public final rre e;
    public final rre f;
    public int h;
    public final byte n;
    public byte r;
    public Boolean s;
    public zue w;
    public boolean x;
    public rq9 y;

    /* JADX WARN: Multi-variable type inference failed */
    public ee3(Context context, e eVar, int i) {
        super(context);
        l86 l86Var;
        wue wueVar = null;
        this.b = null;
        this.h = -1;
        this.s = null;
        this.n = i;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        addView(frameLayout, g2i.c(-2.0f, -1));
        ue2 ue2Var = new ue2(eVar.getCurrentAccount(), 0L, null, (i == 0 || i == -1) ? 0 : 1);
        this.c = ue2Var;
        pve pveVar = new pve(getContext(), wueVar, (byte) 5);
        this.a = pveVar;
        pveVar.setAdapter(ue2Var);
        pveVar.setSelectorDrawableColor(0);
        pveVar.setClipChildren(false);
        pveVar.setClipToPadding(false);
        pveVar.setHasFixedSize(true);
        pveVar.setItemAnimator(null);
        pveVar.setNestedScrollingEnabled(false);
        b();
        pveVar.setFocusable(false);
        pveVar.setPadding(pm.M(12.0f), 0, pm.M(12.0f), 0);
        pveVar.setOnItemClickListener(new k0(this, eVar, (byte) 11));
        zm4 zm4Var = new zm4(getContext(), null);
        zm4Var.setViewType(14);
        zm4Var.setVisibility(0);
        if (i == 0 || i == -1) {
            frameLayout.addView(zm4Var, g2i.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
            frameLayout.addView(pveVar, g2i.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
        } else {
            frameLayout.addView(zm4Var, g2i.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
            frameLayout.addView(pveVar, g2i.d(-1, -2.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
        }
        pveVar.setEmptyView(zm4Var);
        pveVar.a2 = true;
        pveVar.b2 = false;
        if (i == 0) {
            a79 a79Var = new a79(R.raw.sun_outline, pm.M(28.0f), pm.M(28.0f), true, null);
            this.d = a79Var;
            a79Var.h = true;
            a79Var.d0 = true;
            a79Var.j();
            rre rreVar = new rre(context);
            this.e = rreVar;
            int i2 = ave.c6;
            rq9 d0 = ave.d0(ave.v0(null, i2, false), 2, -1);
            xve M = bwe.M(i2);
            rreVar.setBackground(d0);
            bwe.j(rreVar, d0, null, M, null);
            addView(rreVar, g2i.c(-2.0f, -1));
            rre rreVar2 = new rre(context);
            this.f = rreVar2;
            rreVar2.o(R.drawable.msg_colors, rf6.M0(2131745014, null), false);
            addView(rreVar2, g2i.c(-2.0f, -1));
            rreVar.setOnClickListener(new ce3(this, eVar, r9));
            a79Var.h = true;
            rreVar2.setOnClickListener(new d81(eVar, (byte) 29));
            if (ave.j1()) {
                rreVar.p(rf6.M0(2131744989, null), a79Var, true);
                rreVar.y += 2;
            } else {
                a79Var.I(a79Var.e[0] - 1);
                rreVar.p(rf6.M0(2131744990, null), a79Var, true);
                rreVar.y += 2;
            }
        }
        if (!cw6.e0(eVar.getCurrentAccount()).E0.isEmpty()) {
            ArrayList arrayList = new ArrayList(cw6.e0(eVar.getCurrentAccount()).E0);
            if (i == 0) {
                e14 e14Var = new e14(eVar.getCurrentAccount());
                e14Var.e = "🎨";
                e14Var.c = gwe.d("🎨");
                e14Var.d = jbi.a(e14Var.e);
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String string = sharedPreferences.getString("lastDayCustomTheme", null);
                int i3 = sharedPreferences.getInt("lastDayCustomThemeAccentId", -1);
                int i4 = 99;
                String str = "Blue";
                if (string == null || ave.Q0(string) == null) {
                    string = sharedPreferences.getString("lastDayTheme", "Blue");
                    zue Q0 = ave.Q0(string);
                    if (Q0 == null) {
                        i3 = 99;
                        string = "Blue";
                    } else {
                        i3 = Q0.c0;
                    }
                    sharedPreferences.edit().putString("lastDayCustomTheme", string).apply();
                } else if (i3 == -1) {
                    i3 = ave.Q0(string).j0;
                }
                if (i3 != -1) {
                    str = string;
                    i4 = i3;
                }
                String string2 = sharedPreferences.getString("lastDarkCustomTheme", null);
                int i5 = sharedPreferences.getInt("lastDarkCustomThemeAccentId", -1);
                String str2 = "Dark Blue";
                if (string2 == null || ave.Q0(string2) == null) {
                    string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    zue Q02 = ave.Q0(string2);
                    if (Q02 == null) {
                        i5 = 0;
                        string2 = "Dark Blue";
                    } else {
                        i5 = Q02.c0;
                    }
                    sharedPreferences.edit().putString("lastDarkCustomTheme", string2).apply();
                } else if (i5 == -1) {
                    i5 = ave.Q0(str).j0;
                }
                if (i5 == -1) {
                    i5 = 0;
                } else {
                    str2 = string2;
                }
                d14 d14Var = new d14();
                d14Var.a = ave.Q0(str);
                d14Var.e = i4;
                e14Var.f.add(d14Var);
                e14Var.f.add(null);
                d14 d14Var2 = new d14();
                d14Var2.a = ave.Q0(str2);
                d14Var2.e = i5;
                e14Var.f.add(d14Var2);
                e14Var.f.add(null);
                e14Var.n(eVar.getCurrentAccount());
                ve2 ve2Var = new ve2(e14Var);
                ve2Var.c = ave.j1() ? (byte) 0 : (byte) 2;
                arrayList.add(ve2Var);
            }
            ue2Var.d = arrayList;
            ue2Var.f();
        }
        a();
        c();
        updateColors();
        int i6 = this.h;
        if (i6 < 0 || (l86Var = this.b) == null) {
            return;
        }
        l86Var.g1(i6, pm.M(16.0f));
    }

    public final void a() {
        ArrayList arrayList;
        byte b;
        byte b2;
        this.w = ave.I;
        this.x = ave.j1();
        byte b3 = this.n;
        if (b3 == 0 || b3 == -1) {
            this.r = ave.j1() ? (byte) 0 : (byte) 2;
        } else if (ave.I.k().equals("Blue")) {
            this.r = (byte) 0;
        } else if (ave.I.k().equals("Day")) {
            this.r = (byte) 1;
        } else if (ave.I.k().equals("Night")) {
            this.r = (byte) 2;
        } else if (ave.I.k().equals("Dark Blue")) {
            this.r = (byte) 3;
        } else {
            if (ave.j1() && ((b2 = this.r) == 2 || b2 == 3)) {
                this.r = (byte) 0;
            }
            if (!ave.j1() && ((b = this.r) == 0 || b == 1)) {
                this.r = (byte) 2;
            }
        }
        ue2 ue2Var = this.c;
        if (ue2Var.d != null) {
            int i = 0;
            while (true) {
                int size = ue2Var.d.size();
                arrayList = ue2Var.d;
                if (i >= size) {
                    break;
                }
                ((ve2) arrayList.get(i)).c = this.r;
                i++;
            }
            ue2Var.m(0, arrayList.size());
        }
        c();
    }

    public final void b() {
        Point point = pm.q;
        boolean z = point.y > point.x;
        Boolean bool = this.s;
        if (bool == null || bool.booleanValue() != z) {
            pve pveVar = this.a;
            byte b = this.n;
            if (b != 0 && b != -1) {
                int i = z ? 3 : 9;
                l86 l86Var = this.b;
                if (l86Var instanceof va5) {
                    ((va5) l86Var).x1(i);
                } else {
                    pveVar.setHasFixedSize(false);
                    getContext();
                    va5 va5Var = new va5(i);
                    va5Var.O = new de3((byte) 0);
                    this.b = va5Var;
                    pveVar.setLayoutManager(va5Var);
                }
            } else if (this.b == null) {
                getContext();
                l86 l86Var2 = new l86(0, false);
                this.b = l86Var2;
                pveVar.setLayoutManager(l86Var2);
            }
            this.s = Boolean.valueOf(z);
        }
    }

    public final void c() {
        ue2 ue2Var = this.c;
        if (ue2Var.d == null) {
            return;
        }
        this.h = -1;
        int i = 0;
        while (true) {
            if (i >= ue2Var.d.size()) {
                break;
            }
            c1d c1dVar = ((d14) ((ve2) ue2Var.d.get(i)).a.f.get(this.r)).b;
            zue j = ((ve2) ue2Var.d.get(i)).a.j(this.r);
            if (c1dVar != null) {
                if (ave.I.a.equals(ave.p0(c1dVar.settings.get(((d14) ((ve2) ue2Var.d.get(i)).a.f.get(this.r)).d)))) {
                    LongSparseArray longSparseArray = ave.I.g0;
                    if (longSparseArray != null) {
                        yue yueVar = (yue) longSparseArray.get(c1dVar.id);
                        if (yueVar != null && yueVar.a == ave.I.c0) {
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
                    if (ave.I.a.equals(j.k())) {
                        if (((d14) ((ve2) ue2Var.d.get(i)).a.f.get(this.r)).e == ave.I.c0) {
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
            this.h = ue2Var.d.size() - 1;
        }
        int i2 = 0;
        while (i2 < ue2Var.d.size()) {
            ((ve2) ue2Var.d.get(i2)).d = i2 == this.h;
            i2++;
        }
        ue2Var.E(this.h);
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

    @Override // tue
    public final void updateColors() {
        zue zueVar;
        a79 a79Var;
        if (this.c != null && (zueVar = this.w) != null && (zueVar != ave.I || this.x != ave.j1())) {
            a();
            if (this.e != null && (a79Var = this.d) != null) {
                if (!a79Var.m0) {
                    this.d.I(ave.j1() ? 0 : this.d.e[0] - 1);
                }
                this.e.p(rf6.M0(ave.j1() ? 2131744989 : 2131744990, null), this.d, true);
                this.e.y += 2;
            }
        }
        byte b = this.n;
        if (b == 0 || b == -1) {
            a79 a79Var2 = this.d;
            if (a79Var2 != null) {
                a79Var2.setColorFilter(new PorterDuffColorFilter(ave.v0(null, ave.k6, false), PorterDuff.Mode.SRC_IN));
            }
            rre rreVar = this.e;
            if (rreVar != null) {
                ave.G1(rreVar.getBackground(), ave.v0(null, ave.c6, false), true);
                this.e.g(-1, ave.k6);
            }
            if (this.f != null) {
                int v0 = ave.v0(null, ave.X5, false);
                int v02 = ave.v0(null, ave.c6, false);
                rq9 rq9Var = this.y;
                if (qp8.B(rq9Var) && this.f.getBackground() == rq9Var && rq9Var.getNumberOfLayers() > 0 && (rq9Var.getDrawable(0) instanceof ColorDrawable)) {
                    ((ColorDrawable) rq9Var.getDrawable(0)).setColor(v0);
                    if (v02 != this.H) {
                        this.H = v02;
                        rq9Var.setColor(ColorStateList.valueOf(v02));
                    }
                } else {
                    rre rreVar2 = this.f;
                    rq9 e0 = ave.e0(v0, v02);
                    this.y = e0;
                    rreVar2.setBackground(e0);
                    this.H = v02;
                }
                rre rreVar3 = this.f;
                int i = ave.k6;
                rreVar3.g(i, i);
            }
        }
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }
}
