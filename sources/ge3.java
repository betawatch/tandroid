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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ge3 extends LinearLayout implements vsb {
    public int E;
    public final stb a;
    public b86 b;
    public final pf2 c;
    public final r69 d;
    public final vpb e;
    public final vpb f;
    public int h;
    public final byte n;
    public byte r;
    public Boolean s;
    public btb w;
    public boolean x;
    public rf0 y;

    /* JADX WARN: Multi-variable type inference failed */
    public ge3(Context context, e eVar, int i) {
        super(context);
        b86 b86Var;
        ysb ysbVar = null;
        this.b = null;
        this.h = -1;
        this.s = null;
        this.n = i;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        addView(frameLayout, uxe.c(-2.0f, -1));
        pf2 pf2Var = new pf2(eVar.getCurrentAccount(), 0L, null, (i == 0 || i == -1) ? 0 : 1);
        this.c = pf2Var;
        stb stbVar = new stb(getContext(), ysbVar, (byte) 5);
        this.a = stbVar;
        stbVar.setAdapter(pf2Var);
        stbVar.setSelectorDrawableColor(0);
        stbVar.setClipChildren(false);
        stbVar.setClipToPadding(false);
        stbVar.setHasFixedSize(true);
        stbVar.setItemAnimator(null);
        stbVar.setNestedScrollingEnabled(false);
        b();
        stbVar.setFocusable(false);
        stbVar.setPadding(gl.M(12.0f), 0, gl.M(12.0f), 0);
        stbVar.setOnItemClickListener(new l0(this, eVar, (byte) 11));
        sm4 sm4Var = new sm4(getContext(), null);
        sm4Var.setViewType(14);
        sm4Var.setVisibility(0);
        if (i == 0 || i == -1) {
            frameLayout.addView(sm4Var, uxe.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
            frameLayout.addView(stbVar, uxe.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
        } else {
            frameLayout.addView(sm4Var, uxe.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
            frameLayout.addView(stbVar, uxe.d(-1, -2.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
        }
        stbVar.setEmptyView(sm4Var);
        stbVar.X1 = true;
        stbVar.Y1 = false;
        if (i == 0) {
            r69 r69Var = new r69(R.raw.sun_outline, gl.M(28.0f), gl.M(28.0f), true, null);
            this.d = r69Var;
            r69Var.h = true;
            r69Var.a0 = true;
            r69Var.j();
            vpb vpbVar = new vpb(context);
            this.e = vpbVar;
            int i2 = ctb.i6;
            rf0 f0 = ctb.f0(ctb.w0(null, i2, false), 2, -1);
            wtb M = aub.M(i2);
            vpbVar.setBackground(f0);
            aub.j(vpbVar, f0, null, M, null);
            addView(vpbVar, uxe.c(-2.0f, -1));
            vpb vpbVar2 = new vpb(context);
            this.f = vpbVar2;
            vpbVar2.o(R.drawable.msg_colors, ve6.M0(2131745211, null), false);
            addView(vpbVar2, uxe.c(-2.0f, -1));
            vpbVar.setOnClickListener(new ee3(this, eVar, r9));
            r69Var.h = true;
            vpbVar2.setOnClickListener(new f91(eVar, (byte) 27));
            if (ctb.i1()) {
                vpbVar.p(ve6.M0(2131745186, null), r69Var, true);
                vpbVar.x += 2;
            } else {
                r69Var.H(r69Var.e[0] - 1);
                vpbVar.p(ve6.M0(2131745187, null), r69Var, true);
                vpbVar.x += 2;
            }
        }
        if (!ov6.d0(eVar.getCurrentAccount()).B0.isEmpty()) {
            ArrayList arrayList = new ArrayList(ov6.d0(eVar.getCurrentAccount()).B0);
            if (i == 0) {
                n04 n04Var = new n04(eVar.getCurrentAccount());
                n04Var.e = "🎨";
                n04Var.c = fub.d("🎨");
                n04Var.d = TLRPC.ChatTheme.ofEmoticon(n04Var.e);
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String string = sharedPreferences.getString("lastDayCustomTheme", null);
                int i3 = sharedPreferences.getInt("lastDayCustomThemeAccentId", -1);
                int i4 = 99;
                String str = "Blue";
                if (string == null || ctb.O0(string) == null) {
                    string = sharedPreferences.getString("lastDayTheme", "Blue");
                    btb O0 = ctb.O0(string);
                    if (O0 == null) {
                        i3 = 99;
                        string = "Blue";
                    } else {
                        i3 = O0.Z;
                    }
                    sharedPreferences.edit().putString("lastDayCustomTheme", string).apply();
                } else if (i3 == -1) {
                    i3 = ctb.O0(string).g0;
                }
                if (i3 != -1) {
                    str = string;
                    i4 = i3;
                }
                String string2 = sharedPreferences.getString("lastDarkCustomTheme", null);
                int i5 = sharedPreferences.getInt("lastDarkCustomThemeAccentId", -1);
                String str2 = "Dark Blue";
                if (string2 == null || ctb.O0(string2) == null) {
                    string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    btb O02 = ctb.O0(string2);
                    if (O02 == null) {
                        i5 = 0;
                        string2 = "Dark Blue";
                    } else {
                        i5 = O02.Z;
                    }
                    sharedPreferences.edit().putString("lastDarkCustomTheme", string2).apply();
                } else if (i5 == -1) {
                    i5 = ctb.O0(str).g0;
                }
                if (i5 == -1) {
                    i5 = 0;
                } else {
                    str2 = string2;
                }
                m04 m04Var = new m04();
                m04Var.a = ctb.O0(str);
                m04Var.e = i4;
                n04Var.f.add(m04Var);
                n04Var.f.add(null);
                m04 m04Var2 = new m04();
                m04Var2.a = ctb.O0(str2);
                m04Var2.e = i5;
                n04Var.f.add(m04Var2);
                n04Var.f.add(null);
                n04Var.m(eVar.getCurrentAccount());
                qf2 qf2Var = new qf2(n04Var);
                qf2Var.c = ctb.i1() ? (byte) 0 : (byte) 2;
                arrayList.add(qf2Var);
            }
            pf2Var.d = arrayList;
            pf2Var.f();
        }
        a();
        c();
        updateColors();
        int i6 = this.h;
        if (i6 < 0 || (b86Var = this.b) == null) {
            return;
        }
        b86Var.g1(i6, gl.M(16.0f));
    }

    public final void a() {
        ArrayList arrayList;
        byte b;
        byte b2;
        this.w = ctb.I;
        this.x = ctb.i1();
        byte b3 = this.n;
        if (b3 == 0 || b3 == -1) {
            this.r = ctb.i1() ? (byte) 0 : (byte) 2;
        } else if (ctb.I.k().equals("Blue")) {
            this.r = (byte) 0;
        } else if (ctb.I.k().equals("Day")) {
            this.r = (byte) 1;
        } else if (ctb.I.k().equals("Night")) {
            this.r = (byte) 2;
        } else if (ctb.I.k().equals("Dark Blue")) {
            this.r = (byte) 3;
        } else {
            if (ctb.i1() && ((b2 = this.r) == 2 || b2 == 3)) {
                this.r = (byte) 0;
            }
            if (!ctb.i1() && ((b = this.r) == 0 || b == 1)) {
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
            stb stbVar = this.a;
            byte b = this.n;
            if (b != 0 && b != -1) {
                int i = z ? 3 : 9;
                b86 b86Var = this.b;
                if (b86Var instanceof s85) {
                    ((s85) b86Var).x1(i);
                } else {
                    stbVar.setHasFixedSize(false);
                    getContext();
                    s85 s85Var = new s85(i);
                    s85Var.O = new fe3((byte) 0);
                    this.b = s85Var;
                    stbVar.setLayoutManager(s85Var);
                }
            } else if (this.b == null) {
                getContext();
                b86 b86Var2 = new b86(0, false);
                this.b = b86Var2;
                stbVar.setLayoutManager(b86Var2);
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
            TLRPC.TL_theme tL_theme = ((m04) ((qf2) pf2Var.d.get(i)).a.f.get(this.r)).b;
            btb i2 = ((qf2) pf2Var.d.get(i)).a.i(this.r);
            if (tL_theme != null) {
                if (ctb.I.a.equals(ctb.q0(tL_theme.settings.get(((m04) ((qf2) pf2Var.d.get(i)).a.f.get(this.r)).d)))) {
                    LongSparseArray longSparseArray = ctb.I.d0;
                    if (longSparseArray != null) {
                        atb atbVar = (atb) longSparseArray.get(tL_theme.id);
                        if (atbVar != null && atbVar.a == ctb.I.Z) {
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
                    if (ctb.I.a.equals(i2.k())) {
                        if (((m04) ((qf2) pf2Var.d.get(i)).a.f.get(this.r)).e == ctb.I.Z) {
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

    @Override // vsb
    public final void updateColors() {
        btb btbVar;
        r69 r69Var;
        if (this.c != null && (btbVar = this.w) != null && (btbVar != ctb.I || this.x != ctb.i1())) {
            a();
            if (this.e != null && (r69Var = this.d) != null) {
                if (!r69Var.l0) {
                    this.d.H(ctb.i1() ? 0 : this.d.e[0] - 1);
                }
                this.e.p(ve6.M0(ctb.i1() ? 2131745186 : 2131745187, null), this.d, true);
                this.e.x += 2;
            }
        }
        byte b = this.n;
        if (b == 0 || b == -1) {
            r69 r69Var2 = this.d;
            if (r69Var2 != null) {
                r69Var2.setColorFilter(new PorterDuffColorFilter(ctb.w0(null, ctb.q6, false), PorterDuff.Mode.SRC_IN));
            }
            vpb vpbVar = this.e;
            if (vpbVar != null) {
                ctb.F1(vpbVar.getBackground(), ctb.w0(null, ctb.i6, false), true);
                this.e.g(-1, ctb.q6);
            }
            if (this.f != null) {
                int w0 = ctb.w0(null, ctb.d6, false);
                int w02 = ctb.w0(null, ctb.i6, false);
                rf0 rf0Var = this.y;
                if (yo8.A(rf0Var) && this.f.getBackground() == rf0Var && rf0Var.getNumberOfLayers() > 0 && (rf0Var.getDrawable(0) instanceof ColorDrawable)) {
                    ((ColorDrawable) rf0Var.getDrawable(0)).setColor(w0);
                    if (w02 != this.E) {
                        this.E = w02;
                        rf0Var.setColor(ColorStateList.valueOf(w02));
                    }
                } else {
                    vpb vpbVar2 = this.f;
                    rf0 g0 = ctb.g0(w0, w02);
                    this.y = g0;
                    vpbVar2.setBackground(g0);
                    this.E = w02;
                }
                vpb vpbVar3 = this.f;
                int i = ctb.q6;
                vpbVar3.g(i, i);
            }
        }
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
