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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class jd3 extends LinearLayout implements hqb {
    public int E;
    public final frb a;
    public a66 b;
    public final ve2 c;
    public final j49 d;
    public final hnb e;
    public final hnb f;
    public int h;
    public final byte n;
    public byte r;
    public Boolean s;
    public oqb w;
    public boolean x;
    public hf0 y;

    /* JADX WARN: Multi-variable type inference failed */
    public jd3(Context context, e eVar, int i) {
        super(context);
        a66 a66Var;
        kqb kqbVar = null;
        this.b = null;
        this.h = -1;
        this.s = null;
        this.n = i;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        addView(frameLayout, que.c(-2.0f, -1));
        ve2 ve2Var = new ve2(eVar.getCurrentAccount(), 0L, null, (i == 0 || i == -1) ? 0 : 1);
        this.c = ve2Var;
        frb frbVar = new frb(getContext(), kqbVar, (byte) 5);
        this.a = frbVar;
        frbVar.setAdapter(ve2Var);
        frbVar.setSelectorDrawableColor(0);
        frbVar.setClipChildren(false);
        frbVar.setClipToPadding(false);
        frbVar.setHasFixedSize(true);
        frbVar.setItemAnimator(null);
        frbVar.setNestedScrollingEnabled(false);
        b();
        frbVar.setFocusable(false);
        frbVar.setPadding(gl.M(12.0f), 0, gl.M(12.0f), 0);
        frbVar.setOnItemClickListener(new l0(this, eVar, (byte) 11));
        pl4 pl4Var = new pl4(getContext(), null);
        pl4Var.setViewType(14);
        pl4Var.setVisibility(0);
        if (i == 0 || i == -1) {
            frameLayout.addView(pl4Var, que.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
            frameLayout.addView(frbVar, que.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
        } else {
            frameLayout.addView(pl4Var, que.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
            frameLayout.addView(frbVar, que.d(-1, -2.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
        }
        frbVar.setEmptyView(pl4Var);
        frbVar.X1 = true;
        frbVar.Y1 = false;
        if (i == 0) {
            j49 j49Var = new j49(R.raw.sun_outline, gl.M(28.0f), gl.M(28.0f), true, null);
            this.d = j49Var;
            j49Var.h = true;
            j49Var.a0 = true;
            j49Var.j();
            hnb hnbVar = new hnb(context);
            this.e = hnbVar;
            int i2 = pqb.i6;
            hf0 f0 = pqb.f0(pqb.w0(null, i2, false), 2, -1);
            jrb M = nrb.M(i2);
            hnbVar.setBackground(f0);
            nrb.j(hnbVar, f0, null, M, null);
            addView(hnbVar, que.c(-2.0f, -1));
            hnb hnbVar2 = new hnb(context);
            this.f = hnbVar2;
            hnbVar2.o(R.drawable.msg_colors, sc6.M0(2131745211, null), false);
            addView(hnbVar2, que.c(-2.0f, -1));
            hnbVar.setOnClickListener(new hd3(this, eVar, r9));
            j49Var.h = true;
            hnbVar2.setOnClickListener(new t81(eVar, (byte) 27));
            if (pqb.i1()) {
                hnbVar.p(sc6.M0(2131745186, null), j49Var, true);
                hnbVar.x += 2;
            } else {
                j49Var.H(j49Var.e[0] - 1);
                hnbVar.p(sc6.M0(2131745187, null), j49Var, true);
                hnbVar.x += 2;
            }
        }
        if (!ot6.d0(eVar.getCurrentAccount()).B0.isEmpty()) {
            ArrayList arrayList = new ArrayList(ot6.d0(eVar.getCurrentAccount()).B0);
            if (i == 0) {
                nz3 nz3Var = new nz3(eVar.getCurrentAccount());
                nz3Var.e = "🎨";
                nz3Var.c = srb.d("🎨");
                nz3Var.d = TLRPC.ChatTheme.ofEmoticon(nz3Var.e);
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String string = sharedPreferences.getString("lastDayCustomTheme", null);
                int i3 = sharedPreferences.getInt("lastDayCustomThemeAccentId", -1);
                int i4 = 99;
                String str = "Blue";
                if (string == null || pqb.O0(string) == null) {
                    string = sharedPreferences.getString("lastDayTheme", "Blue");
                    oqb O0 = pqb.O0(string);
                    if (O0 == null) {
                        i3 = 99;
                        string = "Blue";
                    } else {
                        i3 = O0.Z;
                    }
                    sharedPreferences.edit().putString("lastDayCustomTheme", string).apply();
                } else if (i3 == -1) {
                    i3 = pqb.O0(string).g0;
                }
                if (i3 != -1) {
                    str = string;
                    i4 = i3;
                }
                String string2 = sharedPreferences.getString("lastDarkCustomTheme", null);
                int i5 = sharedPreferences.getInt("lastDarkCustomThemeAccentId", -1);
                String str2 = "Dark Blue";
                if (string2 == null || pqb.O0(string2) == null) {
                    string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    oqb O02 = pqb.O0(string2);
                    if (O02 == null) {
                        i5 = 0;
                        string2 = "Dark Blue";
                    } else {
                        i5 = O02.Z;
                    }
                    sharedPreferences.edit().putString("lastDarkCustomTheme", string2).apply();
                } else if (i5 == -1) {
                    i5 = pqb.O0(str).g0;
                }
                if (i5 == -1) {
                    i5 = 0;
                } else {
                    str2 = string2;
                }
                mz3 mz3Var = new mz3();
                mz3Var.a = pqb.O0(str);
                mz3Var.e = i4;
                nz3Var.f.add(mz3Var);
                nz3Var.f.add(null);
                mz3 mz3Var2 = new mz3();
                mz3Var2.a = pqb.O0(str2);
                mz3Var2.e = i5;
                nz3Var.f.add(mz3Var2);
                nz3Var.f.add(null);
                nz3Var.m(eVar.getCurrentAccount());
                we2 we2Var = new we2(nz3Var);
                we2Var.c = pqb.i1() ? (byte) 0 : (byte) 2;
                arrayList.add(we2Var);
            }
            ve2Var.d = arrayList;
            ve2Var.f();
        }
        a();
        c();
        updateColors();
        int i6 = this.h;
        if (i6 < 0 || (a66Var = this.b) == null) {
            return;
        }
        a66Var.g1(i6, gl.M(16.0f));
    }

    public final void a() {
        ArrayList arrayList;
        byte b;
        byte b2;
        this.w = pqb.I;
        this.x = pqb.i1();
        byte b3 = this.n;
        if (b3 == 0 || b3 == -1) {
            this.r = pqb.i1() ? (byte) 0 : (byte) 2;
        } else if (pqb.I.k().equals("Blue")) {
            this.r = (byte) 0;
        } else if (pqb.I.k().equals("Day")) {
            this.r = (byte) 1;
        } else if (pqb.I.k().equals("Night")) {
            this.r = (byte) 2;
        } else if (pqb.I.k().equals("Dark Blue")) {
            this.r = (byte) 3;
        } else {
            if (pqb.i1() && ((b2 = this.r) == 2 || b2 == 3)) {
                this.r = (byte) 0;
            }
            if (!pqb.i1() && ((b = this.r) == 0 || b == 1)) {
                this.r = (byte) 2;
            }
        }
        ve2 ve2Var = this.c;
        if (ve2Var.d != null) {
            int i = 0;
            while (true) {
                int size = ve2Var.d.size();
                arrayList = ve2Var.d;
                if (i >= size) {
                    break;
                }
                ((we2) arrayList.get(i)).c = this.r;
                i++;
            }
            ve2Var.l(0, arrayList.size());
        }
        c();
    }

    public final void b() {
        Point point = gl.q;
        boolean z = point.y > point.x;
        Boolean bool = this.s;
        if (bool == null || bool.booleanValue() != z) {
            frb frbVar = this.a;
            byte b = this.n;
            if (b != 0 && b != -1) {
                int i = z ? 3 : 9;
                a66 a66Var = this.b;
                if (a66Var instanceof r65) {
                    ((r65) a66Var).x1(i);
                } else {
                    frbVar.setHasFixedSize(false);
                    getContext();
                    r65 r65Var = new r65(i);
                    r65Var.O = new id3((byte) 0);
                    this.b = r65Var;
                    frbVar.setLayoutManager(r65Var);
                }
            } else if (this.b == null) {
                getContext();
                a66 a66Var2 = new a66(0, false);
                this.b = a66Var2;
                frbVar.setLayoutManager(a66Var2);
            }
            this.s = Boolean.valueOf(z);
        }
    }

    public final void c() {
        ve2 ve2Var = this.c;
        if (ve2Var.d == null) {
            return;
        }
        this.h = -1;
        int i = 0;
        while (true) {
            if (i >= ve2Var.d.size()) {
                break;
            }
            TLRPC.TL_theme tL_theme = ((mz3) ((we2) ve2Var.d.get(i)).a.f.get(this.r)).b;
            oqb i2 = ((we2) ve2Var.d.get(i)).a.i(this.r);
            if (tL_theme != null) {
                if (pqb.I.a.equals(pqb.q0(tL_theme.settings.get(((mz3) ((we2) ve2Var.d.get(i)).a.f.get(this.r)).d)))) {
                    LongSparseArray longSparseArray = pqb.I.d0;
                    if (longSparseArray != null) {
                        nqb nqbVar = (nqb) longSparseArray.get(tL_theme.id);
                        if (nqbVar != null && nqbVar.a == pqb.I.Z) {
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
                    if (pqb.I.a.equals(i2.k())) {
                        if (((mz3) ((we2) ve2Var.d.get(i)).a.f.get(this.r)).e == pqb.I.Z) {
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
            this.h = ve2Var.d.size() - 1;
        }
        int i3 = 0;
        while (i3 < ve2Var.d.size()) {
            ((we2) ve2Var.d.get(i3)).d = i3 == this.h;
            i3++;
        }
        ve2Var.E(this.h);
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

    @Override // hqb
    public final void updateColors() {
        oqb oqbVar;
        j49 j49Var;
        if (this.c != null && (oqbVar = this.w) != null && (oqbVar != pqb.I || this.x != pqb.i1())) {
            a();
            if (this.e != null && (j49Var = this.d) != null) {
                if (!j49Var.l0) {
                    this.d.H(pqb.i1() ? 0 : this.d.e[0] - 1);
                }
                this.e.p(sc6.M0(pqb.i1() ? 2131745186 : 2131745187, null), this.d, true);
                this.e.x += 2;
            }
        }
        byte b = this.n;
        if (b == 0 || b == -1) {
            j49 j49Var2 = this.d;
            if (j49Var2 != null) {
                j49Var2.setColorFilter(new PorterDuffColorFilter(pqb.w0(null, pqb.q6, false), PorterDuff.Mode.SRC_IN));
            }
            hnb hnbVar = this.e;
            if (hnbVar != null) {
                pqb.F1(hnbVar.getBackground(), pqb.w0(null, pqb.i6, false), true);
                this.e.g(-1, pqb.q6);
            }
            if (this.f != null) {
                int w0 = pqb.w0(null, pqb.d6, false);
                int w02 = pqb.w0(null, pqb.i6, false);
                hf0 hf0Var = this.y;
                if (km8.A(hf0Var) && this.f.getBackground() == hf0Var && hf0Var.getNumberOfLayers() > 0 && (hf0Var.getDrawable(0) instanceof ColorDrawable)) {
                    ((ColorDrawable) hf0Var.getDrawable(0)).setColor(w0);
                    if (w02 != this.E) {
                        this.E = w02;
                        hf0Var.setColor(ColorStateList.valueOf(w02));
                    }
                } else {
                    hnb hnbVar2 = this.f;
                    hf0 g0 = pqb.g0(w0, w02);
                    this.y = g0;
                    hnbVar2.setBackground(g0);
                    this.E = w02;
                }
                hnb hnbVar3 = this.f;
                int i = pqb.q6;
                hnbVar3.g(i, i);
            }
        }
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
