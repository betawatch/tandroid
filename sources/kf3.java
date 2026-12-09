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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class kf3 extends LinearLayout implements fwb {
    public int E;
    public final dxb a;
    public ra6 b;
    public final lg2 c;
    public final ia9 d;
    public final gtb e;
    public final gtb f;
    public int h;
    public final byte n;
    public byte r;
    public Boolean s;
    public mwb w;
    public boolean x;
    public pg0 y;

    /* JADX WARN: Multi-variable type inference failed */
    public kf3(Context context, e eVar, int i) {
        super(context);
        ra6 ra6Var;
        iwb iwbVar = null;
        this.b = null;
        this.h = -1;
        this.s = null;
        this.n = i;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        addView(frameLayout, k1f.c(-2.0f, -1));
        lg2 lg2Var = new lg2(eVar.getCurrentAccount(), 0L, null, (i == 0 || i == -1) ? 0 : 1);
        this.c = lg2Var;
        dxb dxbVar = new dxb(getContext(), iwbVar, (byte) 5);
        this.a = dxbVar;
        dxbVar.setAdapter(lg2Var);
        dxbVar.setSelectorDrawableColor(0);
        dxbVar.setClipChildren(false);
        dxbVar.setClipToPadding(false);
        dxbVar.setHasFixedSize(true);
        dxbVar.setItemAnimator(null);
        dxbVar.setNestedScrollingEnabled(false);
        b();
        dxbVar.setFocusable(false);
        dxbVar.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        dxbVar.setOnItemClickListener(new l0(this, eVar, (byte) 11));
        bo4 bo4Var = new bo4(getContext(), null);
        bo4Var.setViewType(14);
        bo4Var.setVisibility(0);
        if (i == 0 || i == -1) {
            frameLayout.addView(bo4Var, k1f.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
            frameLayout.addView(dxbVar, k1f.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
        } else {
            frameLayout.addView(bo4Var, k1f.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
            frameLayout.addView(dxbVar, k1f.d(-1, -2.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
        }
        dxbVar.setEmptyView(bo4Var);
        dxbVar.X1 = true;
        dxbVar.Y1 = false;
        if (i == 0) {
            ia9 ia9Var = new ia9(R.raw.sun_outline, bm.M(28.0f), bm.M(28.0f), true, null);
            this.d = ia9Var;
            ia9Var.h = true;
            ia9Var.a0 = true;
            ia9Var.j();
            gtb gtbVar = new gtb(context);
            this.e = gtbVar;
            int i2 = nwb.i6;
            pg0 f0 = nwb.f0(nwb.x0(null, i2, false), 2, -1);
            hxb M = lxb.M(i2);
            gtbVar.setBackground(f0);
            lxb.j(gtbVar, f0, null, M, null);
            addView(gtbVar, k1f.c(-2.0f, -1));
            gtb gtbVar2 = new gtb(context);
            this.f = gtbVar2;
            gtbVar2.o(R.drawable.msg_colors, kh6.M0(2131745155, null), false);
            addView(gtbVar2, k1f.c(-2.0f, -1));
            gtbVar.setOnClickListener(new if3(this, eVar, r9));
            ia9Var.h = true;
            gtbVar2.setOnClickListener(new u81(eVar, (byte) 28));
            if (nwb.k1()) {
                gtbVar.p(kh6.M0(2131745130, null), ia9Var, true);
                gtbVar.x += 2;
            } else {
                ia9Var.I(ia9Var.e[0] - 1);
                gtbVar.p(kh6.M0(2131745131, null), ia9Var, true);
                gtbVar.x += 2;
            }
        }
        if (!dy6.d0(eVar.getCurrentAccount()).B0.isEmpty()) {
            ArrayList arrayList = new ArrayList(dy6.d0(eVar.getCurrentAccount()).B0);
            if (i == 0) {
                r14 r14Var = new r14(eVar.getCurrentAccount());
                r14Var.e = "🎨";
                r14Var.c = qxb.d("🎨");
                r14Var.d = TLRPC.ChatTheme.ofEmoticon(r14Var.e);
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String string = sharedPreferences.getString("lastDayCustomTheme", null);
                int i3 = sharedPreferences.getInt("lastDayCustomThemeAccentId", -1);
                int i4 = 99;
                String str = "Blue";
                if (string == null || nwb.P0(string) == null) {
                    string = sharedPreferences.getString("lastDayTheme", "Blue");
                    mwb P0 = nwb.P0(string);
                    if (P0 == null) {
                        i3 = 99;
                        string = "Blue";
                    } else {
                        i3 = P0.Z;
                    }
                    sharedPreferences.edit().putString("lastDayCustomTheme", string).apply();
                } else if (i3 == -1) {
                    i3 = nwb.P0(string).g0;
                }
                if (i3 != -1) {
                    str = string;
                    i4 = i3;
                }
                String string2 = sharedPreferences.getString("lastDarkCustomTheme", null);
                int i5 = sharedPreferences.getInt("lastDarkCustomThemeAccentId", -1);
                String str2 = "Dark Blue";
                if (string2 == null || nwb.P0(string2) == null) {
                    string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    mwb P02 = nwb.P0(string2);
                    if (P02 == null) {
                        i5 = 0;
                        string2 = "Dark Blue";
                    } else {
                        i5 = P02.Z;
                    }
                    sharedPreferences.edit().putString("lastDarkCustomTheme", string2).apply();
                } else if (i5 == -1) {
                    i5 = nwb.P0(str).g0;
                }
                if (i5 == -1) {
                    i5 = 0;
                } else {
                    str2 = string2;
                }
                q14 q14Var = new q14();
                q14Var.a = nwb.P0(str);
                q14Var.e = i4;
                r14Var.f.add(q14Var);
                r14Var.f.add(null);
                q14 q14Var2 = new q14();
                q14Var2.a = nwb.P0(str2);
                q14Var2.e = i5;
                r14Var.f.add(q14Var2);
                r14Var.f.add(null);
                r14Var.m(eVar.getCurrentAccount());
                mg2 mg2Var = new mg2(r14Var);
                mg2Var.c = nwb.k1() ? (byte) 0 : (byte) 2;
                arrayList.add(mg2Var);
            }
            lg2Var.d = arrayList;
            lg2Var.f();
        }
        a();
        c();
        updateColors();
        int i6 = this.h;
        if (i6 < 0 || (ra6Var = this.b) == null) {
            return;
        }
        ra6Var.g1(i6, bm.M(16.0f));
    }

    public final void a() {
        ArrayList arrayList;
        byte b;
        byte b2;
        this.w = nwb.I;
        this.x = nwb.k1();
        byte b3 = this.n;
        if (b3 == 0 || b3 == -1) {
            this.r = nwb.k1() ? (byte) 0 : (byte) 2;
        } else if (nwb.I.k().equals("Blue")) {
            this.r = (byte) 0;
        } else if (nwb.I.k().equals("Day")) {
            this.r = (byte) 1;
        } else if (nwb.I.k().equals("Night")) {
            this.r = (byte) 2;
        } else if (nwb.I.k().equals("Dark Blue")) {
            this.r = (byte) 3;
        } else {
            if (nwb.k1() && ((b2 = this.r) == 2 || b2 == 3)) {
                this.r = (byte) 0;
            }
            if (!nwb.k1() && ((b = this.r) == 0 || b == 1)) {
                this.r = (byte) 2;
            }
        }
        lg2 lg2Var = this.c;
        if (lg2Var.d != null) {
            int i = 0;
            while (true) {
                int size = lg2Var.d.size();
                arrayList = lg2Var.d;
                if (i >= size) {
                    break;
                }
                ((mg2) arrayList.get(i)).c = this.r;
                i++;
            }
            lg2Var.m(0, arrayList.size());
        }
        c();
    }

    public final void b() {
        Point point = bm.q;
        boolean z = point.y > point.x;
        Boolean bool = this.s;
        if (bool == null || bool.booleanValue() != z) {
            dxb dxbVar = this.a;
            byte b = this.n;
            if (b != 0 && b != -1) {
                int i = z ? 3 : 9;
                ra6 ra6Var = this.b;
                if (ra6Var instanceof gb5) {
                    ((gb5) ra6Var).x1(i);
                } else {
                    dxbVar.setHasFixedSize(false);
                    getContext();
                    gb5 gb5Var = new gb5(i);
                    gb5Var.O = new jf3((byte) 0);
                    this.b = gb5Var;
                    dxbVar.setLayoutManager(gb5Var);
                }
            } else if (this.b == null) {
                getContext();
                ra6 ra6Var2 = new ra6(0, false);
                this.b = ra6Var2;
                dxbVar.setLayoutManager(ra6Var2);
            }
            this.s = Boolean.valueOf(z);
        }
    }

    public final void c() {
        lg2 lg2Var = this.c;
        if (lg2Var.d == null) {
            return;
        }
        this.h = -1;
        int i = 0;
        while (true) {
            if (i >= lg2Var.d.size()) {
                break;
            }
            TLRPC.TL_theme tL_theme = ((q14) ((mg2) lg2Var.d.get(i)).a.f.get(this.r)).b;
            mwb i2 = ((mg2) lg2Var.d.get(i)).a.i(this.r);
            if (tL_theme != null) {
                if (nwb.I.a.equals(nwb.q0(tL_theme.settings.get(((q14) ((mg2) lg2Var.d.get(i)).a.f.get(this.r)).d)))) {
                    LongSparseArray longSparseArray = nwb.I.d0;
                    if (longSparseArray != null) {
                        lwb lwbVar = (lwb) longSparseArray.get(tL_theme.id);
                        if (lwbVar != null && lwbVar.a == nwb.I.Z) {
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
                    if (nwb.I.a.equals(i2.k())) {
                        if (((q14) ((mg2) lg2Var.d.get(i)).a.f.get(this.r)).e == nwb.I.Z) {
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
            this.h = lg2Var.d.size() - 1;
        }
        int i3 = 0;
        while (i3 < lg2Var.d.size()) {
            ((mg2) lg2Var.d.get(i3)).d = i3 == this.h;
            i3++;
        }
        lg2Var.E(this.h);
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

    @Override // fwb
    public final void updateColors() {
        mwb mwbVar;
        ia9 ia9Var;
        if (this.c != null && (mwbVar = this.w) != null && (mwbVar != nwb.I || this.x != nwb.k1())) {
            a();
            if (this.e != null && (ia9Var = this.d) != null) {
                if (!ia9Var.l0) {
                    this.d.I(nwb.k1() ? 0 : this.d.e[0] - 1);
                }
                this.e.p(kh6.M0(nwb.k1() ? 2131745130 : 2131745131, null), this.d, true);
                this.e.x += 2;
            }
        }
        byte b = this.n;
        if (b == 0 || b == -1) {
            ia9 ia9Var2 = this.d;
            if (ia9Var2 != null) {
                ia9Var2.setColorFilter(new PorterDuffColorFilter(nwb.x0(null, nwb.q6, false), PorterDuff.Mode.SRC_IN));
            }
            gtb gtbVar = this.e;
            if (gtbVar != null) {
                nwb.H1(gtbVar.getBackground(), nwb.x0(null, nwb.i6, false), true);
                this.e.g(-1, nwb.q6);
            }
            if (this.f != null) {
                int x0 = nwb.x0(null, nwb.d6, false);
                int x02 = nwb.x0(null, nwb.i6, false);
                pg0 pg0Var = this.y;
                if (js8.A(pg0Var) && this.f.getBackground() == pg0Var && pg0Var.getNumberOfLayers() > 0 && (pg0Var.getDrawable(0) instanceof ColorDrawable)) {
                    ((ColorDrawable) pg0Var.getDrawable(0)).setColor(x0);
                    if (x02 != this.E) {
                        this.E = x02;
                        pg0Var.setColor(ColorStateList.valueOf(x02));
                    }
                } else {
                    gtb gtbVar2 = this.f;
                    pg0 g0 = nwb.g0(x0, x02);
                    this.y = g0;
                    gtbVar2.setBackground(g0);
                    this.E = x02;
                }
                gtb gtbVar3 = this.f;
                int i = nwb.q6;
                gtbVar3.g(i, i);
            }
        }
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
