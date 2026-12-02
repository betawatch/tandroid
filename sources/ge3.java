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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class ge3 extends LinearLayout implements xsb {
    public int E;
    public final utb a;
    public a86 b;
    public final pf2 c;
    public final t69 d;
    public final xpb e;
    public final xpb f;
    public int h;
    public final byte n;
    public byte r;
    public Boolean s;
    public dtb w;
    public boolean x;
    public rf0 y;

    /* JADX WARN: Multi-variable type inference failed */
    public ge3(Context context, e eVar, int i) {
        super(context);
        a86 a86Var;
        atb atbVar = null;
        this.b = null;
        this.h = -1;
        this.s = null;
        this.n = i;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        addView(frameLayout, vxe.c(-2.0f, -1));
        pf2 pf2Var = new pf2(eVar.getCurrentAccount(), 0L, null, (i == 0 || i == -1) ? 0 : 1);
        this.c = pf2Var;
        utb utbVar = new utb(getContext(), atbVar, (byte) 5);
        this.a = utbVar;
        utbVar.setAdapter(pf2Var);
        utbVar.setSelectorDrawableColor(0);
        utbVar.setClipChildren(false);
        utbVar.setClipToPadding(false);
        utbVar.setHasFixedSize(true);
        utbVar.setItemAnimator(null);
        utbVar.setNestedScrollingEnabled(false);
        b();
        utbVar.setFocusable(false);
        utbVar.setPadding(gl.M(12.0f), 0, gl.M(12.0f), 0);
        utbVar.setOnItemClickListener(new l0(this, eVar, (byte) 11));
        rm4 rm4Var = new rm4(getContext(), null);
        rm4Var.setViewType(14);
        rm4Var.setVisibility(0);
        if (i == 0 || i == -1) {
            frameLayout.addView(rm4Var, vxe.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
            frameLayout.addView(utbVar, vxe.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
        } else {
            frameLayout.addView(rm4Var, vxe.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
            frameLayout.addView(utbVar, vxe.d(-1, -2.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
        }
        utbVar.setEmptyView(rm4Var);
        utbVar.X1 = true;
        utbVar.Y1 = false;
        if (i == 0) {
            t69 t69Var = new t69(R.raw.sun_outline, gl.M(28.0f), gl.M(28.0f), true, null);
            this.d = t69Var;
            t69Var.h = true;
            t69Var.a0 = true;
            t69Var.j();
            xpb xpbVar = new xpb(context);
            this.e = xpbVar;
            int i2 = etb.i6;
            rf0 f0 = etb.f0(etb.w0(null, i2, false), 2, -1);
            ytb M = cub.M(i2);
            xpbVar.setBackground(f0);
            cub.j(xpbVar, f0, null, M, null);
            addView(xpbVar, vxe.c(-2.0f, -1));
            xpb xpbVar2 = new xpb(context);
            this.f = xpbVar2;
            xpbVar2.o(R.drawable.msg_colors, ue6.M0(2131745206, null), false);
            addView(xpbVar2, vxe.c(-2.0f, -1));
            xpbVar.setOnClickListener(new ee3(this, eVar, r9));
            t69Var.h = true;
            xpbVar2.setOnClickListener(new f91(eVar, (byte) 27));
            if (etb.i1()) {
                xpbVar.p(ue6.M0(2131745181, null), t69Var, true);
                xpbVar.x += 2;
            } else {
                t69Var.H(t69Var.e[0] - 1);
                xpbVar.p(ue6.M0(2131745182, null), t69Var, true);
                xpbVar.x += 2;
            }
        }
        if (!nv6.d0(eVar.getCurrentAccount()).B0.isEmpty()) {
            ArrayList arrayList = new ArrayList(nv6.d0(eVar.getCurrentAccount()).B0);
            if (i == 0) {
                m04 m04Var = new m04(eVar.getCurrentAccount());
                m04Var.e = "🎨";
                m04Var.c = hub.d("🎨");
                m04Var.d = TLRPC.ChatTheme.ofEmoticon(m04Var.e);
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String string = sharedPreferences.getString("lastDayCustomTheme", null);
                int i3 = sharedPreferences.getInt("lastDayCustomThemeAccentId", -1);
                int i4 = 99;
                String str = "Blue";
                if (string == null || etb.O0(string) == null) {
                    string = sharedPreferences.getString("lastDayTheme", "Blue");
                    dtb O0 = etb.O0(string);
                    if (O0 == null) {
                        i3 = 99;
                        string = "Blue";
                    } else {
                        i3 = O0.Z;
                    }
                    sharedPreferences.edit().putString("lastDayCustomTheme", string).apply();
                } else if (i3 == -1) {
                    i3 = etb.O0(string).g0;
                }
                if (i3 != -1) {
                    str = string;
                    i4 = i3;
                }
                String string2 = sharedPreferences.getString("lastDarkCustomTheme", null);
                int i5 = sharedPreferences.getInt("lastDarkCustomThemeAccentId", -1);
                String str2 = "Dark Blue";
                if (string2 == null || etb.O0(string2) == null) {
                    string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    dtb O02 = etb.O0(string2);
                    if (O02 == null) {
                        i5 = 0;
                        string2 = "Dark Blue";
                    } else {
                        i5 = O02.Z;
                    }
                    sharedPreferences.edit().putString("lastDarkCustomTheme", string2).apply();
                } else if (i5 == -1) {
                    i5 = etb.O0(str).g0;
                }
                if (i5 == -1) {
                    i5 = 0;
                } else {
                    str2 = string2;
                }
                l04 l04Var = new l04();
                l04Var.a = etb.O0(str);
                l04Var.e = i4;
                m04Var.f.add(l04Var);
                m04Var.f.add(null);
                l04 l04Var2 = new l04();
                l04Var2.a = etb.O0(str2);
                l04Var2.e = i5;
                m04Var.f.add(l04Var2);
                m04Var.f.add(null);
                m04Var.m(eVar.getCurrentAccount());
                qf2 qf2Var = new qf2(m04Var);
                qf2Var.c = etb.i1() ? (byte) 0 : (byte) 2;
                arrayList.add(qf2Var);
            }
            pf2Var.d = arrayList;
            pf2Var.f();
        }
        a();
        c();
        updateColors();
        int i6 = this.h;
        if (i6 < 0 || (a86Var = this.b) == null) {
            return;
        }
        a86Var.g1(i6, gl.M(16.0f));
    }

    public final void a() {
        ArrayList arrayList;
        byte b;
        byte b2;
        this.w = etb.I;
        this.x = etb.i1();
        byte b3 = this.n;
        if (b3 == 0 || b3 == -1) {
            this.r = etb.i1() ? (byte) 0 : (byte) 2;
        } else if (etb.I.k().equals("Blue")) {
            this.r = (byte) 0;
        } else if (etb.I.k().equals("Day")) {
            this.r = (byte) 1;
        } else if (etb.I.k().equals("Night")) {
            this.r = (byte) 2;
        } else if (etb.I.k().equals("Dark Blue")) {
            this.r = (byte) 3;
        } else {
            if (etb.i1() && ((b2 = this.r) == 2 || b2 == 3)) {
                this.r = (byte) 0;
            }
            if (!etb.i1() && ((b = this.r) == 0 || b == 1)) {
                this.r = (byte) 2;
            }
        }
        pf2 pf2Var = this.c;
        if (pf2Var.d != null) {
            int i = 0;
            while (true) {
                int size = pf2Var.d.size();
                arrayList = pf2Var.d;
                if (i >= size) {
                    break;
                }
                ((qf2) arrayList.get(i)).c = this.r;
                i++;
            }
            pf2Var.l(0, arrayList.size());
        }
        c();
    }

    public final void b() {
        Point point = gl.q;
        boolean z = point.y > point.x;
        Boolean bool = this.s;
        if (bool == null || bool.booleanValue() != z) {
            utb utbVar = this.a;
            byte b = this.n;
            if (b != 0 && b != -1) {
                int i = z ? 3 : 9;
                a86 a86Var = this.b;
                if (a86Var instanceof r85) {
                    ((r85) a86Var).x1(i);
                } else {
                    utbVar.setHasFixedSize(false);
                    getContext();
                    r85 r85Var = new r85(i);
                    r85Var.O = new fe3((byte) 0);
                    this.b = r85Var;
                    utbVar.setLayoutManager(r85Var);
                }
            } else if (this.b == null) {
                getContext();
                a86 a86Var2 = new a86(0, false);
                this.b = a86Var2;
                utbVar.setLayoutManager(a86Var2);
            }
            this.s = Boolean.valueOf(z);
        }
    }

    public final void c() {
        pf2 pf2Var = this.c;
        if (pf2Var.d == null) {
            return;
        }
        this.h = -1;
        int i = 0;
        while (true) {
            if (i >= pf2Var.d.size()) {
                break;
            }
            TLRPC.TL_theme tL_theme = ((l04) ((qf2) pf2Var.d.get(i)).a.f.get(this.r)).b;
            dtb i2 = ((qf2) pf2Var.d.get(i)).a.i(this.r);
            if (tL_theme != null) {
                if (etb.I.a.equals(etb.q0(tL_theme.settings.get(((l04) ((qf2) pf2Var.d.get(i)).a.f.get(this.r)).d)))) {
                    LongSparseArray longSparseArray = etb.I.d0;
                    if (longSparseArray != null) {
                        ctb ctbVar = (ctb) longSparseArray.get(tL_theme.id);
                        if (ctbVar != null && ctbVar.a == etb.I.Z) {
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
                    if (etb.I.a.equals(i2.k())) {
                        if (((l04) ((qf2) pf2Var.d.get(i)).a.f.get(this.r)).e == etb.I.Z) {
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
            this.h = pf2Var.d.size() - 1;
        }
        int i3 = 0;
        while (i3 < pf2Var.d.size()) {
            ((qf2) pf2Var.d.get(i3)).d = i3 == this.h;
            i3++;
        }
        pf2Var.E(this.h);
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

    @Override // xsb
    public final void updateColors() {
        dtb dtbVar;
        t69 t69Var;
        if (this.c != null && (dtbVar = this.w) != null && (dtbVar != etb.I || this.x != etb.i1())) {
            a();
            if (this.e != null && (t69Var = this.d) != null) {
                if (!t69Var.l0) {
                    this.d.H(etb.i1() ? 0 : this.d.e[0] - 1);
                }
                this.e.p(ue6.M0(etb.i1() ? 2131745181 : 2131745182, null), this.d, true);
                this.e.x += 2;
            }
        }
        byte b = this.n;
        if (b == 0 || b == -1) {
            t69 t69Var2 = this.d;
            if (t69Var2 != null) {
                t69Var2.setColorFilter(new PorterDuffColorFilter(etb.w0(null, etb.q6, false), PorterDuff.Mode.SRC_IN));
            }
            xpb xpbVar = this.e;
            if (xpbVar != null) {
                etb.F1(xpbVar.getBackground(), etb.w0(null, etb.i6, false), true);
                this.e.g(-1, etb.q6);
            }
            if (this.f != null) {
                int w0 = etb.w0(null, etb.d6, false);
                int w02 = etb.w0(null, etb.i6, false);
                rf0 rf0Var = this.y;
                if (zo8.A(rf0Var) && this.f.getBackground() == rf0Var && rf0Var.getNumberOfLayers() > 0 && (rf0Var.getDrawable(0) instanceof ColorDrawable)) {
                    ((ColorDrawable) rf0Var.getDrawable(0)).setColor(w0);
                    if (w02 != this.E) {
                        this.E = w02;
                        rf0Var.setColor(ColorStateList.valueOf(w02));
                    }
                } else {
                    xpb xpbVar2 = this.f;
                    rf0 g0 = etb.g0(w0, w02);
                    this.y = g0;
                    xpbVar2.setBackground(g0);
                    this.E = w02;
                }
                xpb xpbVar3 = this.f;
                int i = etb.q6;
                xpbVar3.g(i, i);
            }
        }
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
