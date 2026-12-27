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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class oi3 extends LinearLayout implements ypd {
    public int H;
    public final vqd a;
    public vh6 b;
    public final qi2 c;
    public final qi9 d;
    public final ymd e;
    public final ymd f;
    public int h;
    public final byte n;
    public byte r;
    public Boolean s;
    public eqd w;
    public boolean x;
    public f3a y;

    /* JADX WARN: Multi-variable type inference failed */
    public oi3(Context context, e eVar, int i) {
        super(context);
        vh6 vh6Var;
        bqd bqdVar = null;
        this.b = null;
        this.h = -1;
        this.s = null;
        this.n = i;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        addView(frameLayout, hyg.c(-2.0f, -1));
        qi2 qi2Var = new qi2(eVar.getCurrentAccount(), 0L, null, (i == 0 || i == -1) ? 0 : 1);
        this.c = qi2Var;
        vqd vqdVar = new vqd(getContext(), bqdVar, (byte) 5);
        this.a = vqdVar;
        vqdVar.setAdapter(qi2Var);
        vqdVar.setSelectorDrawableColor(0);
        vqdVar.setClipChildren(false);
        vqdVar.setClipToPadding(false);
        vqdVar.setHasFixedSize(true);
        vqdVar.setItemAnimator(null);
        vqdVar.setNestedScrollingEnabled(false);
        b();
        vqdVar.setFocusable(false);
        vqdVar.setPadding(an.M(12.0f), 0, an.M(12.0f), 0);
        vqdVar.setOnItemClickListener(new k0(this, eVar, (byte) 11));
        ht4 ht4Var = new ht4(getContext(), null);
        ht4Var.setViewType(14);
        ht4Var.setVisibility(0);
        if (i == 0 || i == -1) {
            frameLayout.addView(ht4Var, hyg.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
            frameLayout.addView(vqdVar, hyg.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
        } else {
            frameLayout.addView(ht4Var, hyg.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
            frameLayout.addView(vqdVar, hyg.d(-1, -2.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
        }
        vqdVar.setEmptyView(ht4Var);
        vqdVar.a2 = true;
        vqdVar.b2 = false;
        if (i == 0) {
            qi9 qi9Var = new qi9(R.raw.sun_outline, an.M(28.0f), an.M(28.0f), true, null);
            this.d = qi9Var;
            qi9Var.h = true;
            qi9Var.d0 = true;
            qi9Var.j();
            ymd ymdVar = new ymd(context);
            this.e = ymdVar;
            int i2 = fqd.c6;
            f3a d0 = fqd.d0(fqd.v0(null, i2, false), 2, -1);
            drd M = hrd.M(i2);
            ymdVar.setBackground(d0);
            hrd.j(ymdVar, d0, null, M, null);
            addView(ymdVar, hyg.c(-2.0f, -1));
            ymd ymdVar2 = new ymd(context);
            this.f = ymdVar2;
            ymdVar2.o(R.drawable.msg_colors, oo6.M0(2131745047, null), false);
            addView(ymdVar2, hyg.c(-2.0f, -1));
            ymdVar.setOnClickListener(new mi3(this, eVar, r9));
            qi9Var.h = true;
            ymdVar2.setOnClickListener(new s91(eVar, (byte) 29));
            if (fqd.j1()) {
                ymdVar.p(oo6.M0(2131745022, null), qi9Var, true);
                ymdVar.y += 2;
            } else {
                qi9Var.I(qi9Var.e[0] - 1);
                ymdVar.p(oo6.M0(2131745023, null), qi9Var, true);
                ymdVar.y += 2;
            }
        }
        if (!c57.e0(eVar.getCurrentAccount()).E0.isEmpty()) {
            ArrayList arrayList = new ArrayList(c57.e0(eVar.getCurrentAccount()).E0);
            if (i == 0) {
                a64 a64Var = new a64(eVar.getCurrentAccount());
                a64Var.e = "🎨";
                a64Var.c = mrd.d("🎨");
                a64Var.d = TLRPC.ChatTheme.ofEmoticon(a64Var.e);
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String string = sharedPreferences.getString("lastDayCustomTheme", null);
                int i3 = sharedPreferences.getInt("lastDayCustomThemeAccentId", -1);
                int i4 = 99;
                String str = "Blue";
                if (string == null || fqd.Q0(string) == null) {
                    string = sharedPreferences.getString("lastDayTheme", "Blue");
                    eqd Q0 = fqd.Q0(string);
                    if (Q0 == null) {
                        i3 = 99;
                        string = "Blue";
                    } else {
                        i3 = Q0.c0;
                    }
                    sharedPreferences.edit().putString("lastDayCustomTheme", string).apply();
                } else if (i3 == -1) {
                    i3 = fqd.Q0(string).j0;
                }
                if (i3 != -1) {
                    str = string;
                    i4 = i3;
                }
                String string2 = sharedPreferences.getString("lastDarkCustomTheme", null);
                int i5 = sharedPreferences.getInt("lastDarkCustomThemeAccentId", -1);
                String str2 = "Dark Blue";
                if (string2 == null || fqd.Q0(string2) == null) {
                    string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    eqd Q02 = fqd.Q0(string2);
                    if (Q02 == null) {
                        i5 = 0;
                        string2 = "Dark Blue";
                    } else {
                        i5 = Q02.c0;
                    }
                    sharedPreferences.edit().putString("lastDarkCustomTheme", string2).apply();
                } else if (i5 == -1) {
                    i5 = fqd.Q0(str).j0;
                }
                if (i5 == -1) {
                    i5 = 0;
                } else {
                    str2 = string2;
                }
                z54 z54Var = new z54();
                z54Var.a = fqd.Q0(str);
                z54Var.e = i4;
                a64Var.f.add(z54Var);
                a64Var.f.add(null);
                z54 z54Var2 = new z54();
                z54Var2.a = fqd.Q0(str2);
                z54Var2.e = i5;
                a64Var.f.add(z54Var2);
                a64Var.f.add(null);
                a64Var.n(eVar.getCurrentAccount());
                ri2 ri2Var = new ri2(a64Var);
                ri2Var.c = fqd.j1() ? (byte) 0 : (byte) 2;
                arrayList.add(ri2Var);
            }
            qi2Var.d = arrayList;
            qi2Var.f();
        }
        a();
        c();
        updateColors();
        int i6 = this.h;
        if (i6 < 0 || (vh6Var = this.b) == null) {
            return;
        }
        vh6Var.g1(i6, an.M(16.0f));
    }

    public final void a() {
        ArrayList arrayList;
        byte b;
        byte b2;
        this.w = fqd.I;
        this.x = fqd.j1();
        byte b3 = this.n;
        if (b3 == 0 || b3 == -1) {
            this.r = fqd.j1() ? (byte) 0 : (byte) 2;
        } else if (fqd.I.k().equals("Blue")) {
            this.r = (byte) 0;
        } else if (fqd.I.k().equals("Day")) {
            this.r = (byte) 1;
        } else if (fqd.I.k().equals("Night")) {
            this.r = (byte) 2;
        } else if (fqd.I.k().equals("Dark Blue")) {
            this.r = (byte) 3;
        } else {
            if (fqd.j1() && ((b2 = this.r) == 2 || b2 == 3)) {
                this.r = (byte) 0;
            }
            if (!fqd.j1() && ((b = this.r) == 0 || b == 1)) {
                this.r = (byte) 2;
            }
        }
        qi2 qi2Var = this.c;
        if (qi2Var.d != null) {
            int i = 0;
            while (true) {
                int size = qi2Var.d.size();
                arrayList = qi2Var.d;
                if (i >= size) {
                    break;
                }
                ((ri2) arrayList.get(i)).c = this.r;
                i++;
            }
            qi2Var.m(0, arrayList.size());
        }
        c();
    }

    public final void b() {
        Point point = an.q;
        boolean z = point.y > point.x;
        Boolean bool = this.s;
        if (bool == null || bool.booleanValue() != z) {
            vqd vqdVar = this.a;
            byte b = this.n;
            if (b != 0 && b != -1) {
                int i = z ? 3 : 9;
                vh6 vh6Var = this.b;
                if (vh6Var instanceof ph5) {
                    ((ph5) vh6Var).x1(i);
                } else {
                    vqdVar.setHasFixedSize(false);
                    getContext();
                    ph5 ph5Var = new ph5(i);
                    ph5Var.O = new ni3((byte) 0);
                    this.b = ph5Var;
                    vqdVar.setLayoutManager(ph5Var);
                }
            } else if (this.b == null) {
                getContext();
                vh6 vh6Var2 = new vh6(0, false);
                this.b = vh6Var2;
                vqdVar.setLayoutManager(vh6Var2);
            }
            this.s = Boolean.valueOf(z);
        }
    }

    public final void c() {
        qi2 qi2Var = this.c;
        if (qi2Var.d == null) {
            return;
        }
        this.h = -1;
        int i = 0;
        while (true) {
            if (i >= qi2Var.d.size()) {
                break;
            }
            TLRPC.TL_theme tL_theme = ((z54) ((ri2) qi2Var.d.get(i)).a.f.get(this.r)).b;
            eqd j = ((ri2) qi2Var.d.get(i)).a.j(this.r);
            if (tL_theme != null) {
                if (fqd.I.a.equals(fqd.p0(tL_theme.settings.get(((z54) ((ri2) qi2Var.d.get(i)).a.f.get(this.r)).d)))) {
                    LongSparseArray longSparseArray = fqd.I.g0;
                    if (longSparseArray != null) {
                        dqd dqdVar = (dqd) longSparseArray.get(tL_theme.id);
                        if (dqdVar != null && dqdVar.a == fqd.I.c0) {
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
                    if (fqd.I.a.equals(j.k())) {
                        if (((z54) ((ri2) qi2Var.d.get(i)).a.f.get(this.r)).e == fqd.I.c0) {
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
            this.h = qi2Var.d.size() - 1;
        }
        int i2 = 0;
        while (i2 < qi2Var.d.size()) {
            ((ri2) qi2Var.d.get(i2)).d = i2 == this.h;
            i2++;
        }
        qi2Var.E(this.h);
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

    @Override // ypd
    public final void updateColors() {
        eqd eqdVar;
        qi9 qi9Var;
        if (this.c != null && (eqdVar = this.w) != null && (eqdVar != fqd.I || this.x != fqd.j1())) {
            a();
            if (this.e != null && (qi9Var = this.d) != null) {
                if (!qi9Var.m0) {
                    this.d.I(fqd.j1() ? 0 : this.d.e[0] - 1);
                }
                this.e.p(oo6.M0(fqd.j1() ? 2131745022 : 2131745023, null), this.d, true);
                this.e.y += 2;
            }
        }
        byte b = this.n;
        if (b == 0 || b == -1) {
            qi9 qi9Var2 = this.d;
            if (qi9Var2 != null) {
                qi9Var2.setColorFilter(new PorterDuffColorFilter(fqd.v0(null, fqd.k6, false), PorterDuff.Mode.SRC_IN));
            }
            ymd ymdVar = this.e;
            if (ymdVar != null) {
                fqd.G1(ymdVar.getBackground(), fqd.v0(null, fqd.c6, false), true);
                this.e.g(-1, fqd.k6);
            }
            if (this.f != null) {
                int v0 = fqd.v0(null, fqd.X5, false);
                int v02 = fqd.v0(null, fqd.c6, false);
                f3a f3aVar = this.y;
                if (g09.B(f3aVar) && this.f.getBackground() == f3aVar && f3aVar.getNumberOfLayers() > 0 && (f3aVar.getDrawable(0) instanceof ColorDrawable)) {
                    ((ColorDrawable) f3aVar.getDrawable(0)).setColor(v0);
                    if (v02 != this.H) {
                        this.H = v02;
                        f3aVar.setColor(ColorStateList.valueOf(v02));
                    }
                } else {
                    ymd ymdVar2 = this.f;
                    f3a e0 = fqd.e0(v0, v02);
                    this.y = e0;
                    ymdVar2.setBackground(e0);
                    this.H = v02;
                }
                ymd ymdVar3 = this.f;
                int i = fqd.k6;
                ymdVar3.g(i, i);
            }
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
