// default package

import android.content.Context;
import android.text.InputFilter;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class pe6 extends e implements fq7 {
    public boolean H;
    public int I;
    public boolean J;
    public ogf a;
    public vja b;
    public boolean c;
    public FrameLayout d;
    public u32 e;
    public FrameLayout f;
    public c91 h;
    public ui2 n;
    public id0 r;
    public boolean s;
    public fib w;
    public dwb x;
    public String y;

    public pe6() {
        super(null);
        this.I = -4;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(md6.M0(2131752641, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new kn5(this, (byte) 5));
        this.b = this.simpleActionBar.D(1, md6.M0(2131745475, null), null, null);
        byte b = 0;
        e0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        u32 u32Var = new u32(this, getParentActivity());
        this.e = u32Var;
        u32Var.setTextSize(1, 17.0f);
        fwe.D(this.e, eve.B6, null);
        u32 u32Var2 = this.e;
        int i = eve.A6;
        fwe.X(u32Var2, i, null);
        this.e.setBackgroundDrawable(null);
        this.e.setMaxLines(5);
        this.e.setSingleLine(false);
        this.e.setPadding(0, 0, pm.M(42.0f), 0);
        this.e.setGravity((md6.a0 ? (byte) 5 : (byte) 3) | 48);
        this.e.setInputType(180225);
        this.e.setHint(md6.M0(2131752640, null));
        fwe.v(this.e, i, null);
        this.e.setCursorSize(pm.M(19.0f));
        this.e.setCursorWidth(1.5f);
        this.e.addTextChangedListener(new jx4(this, (byte) 7));
        this.e.setFilters(new InputFilter[]{new he6((byte) 0)});
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.d = frameLayout2;
        frameLayout2.addView(this.e, f2i.d(-1, -1.0f, 48, 21.0f, 15.0f, 21.0f, 15.0f));
        FrameLayout frameLayout3 = this.d;
        int i2 = eve.X5;
        fwe.h(i2, getResourceProvider(), frameLayout3);
        u32 u32Var3 = this.e;
        if (u32Var3 != null) {
            this.c = true;
            u32Var3.setText(this.y);
            u32 u32Var4 = this.e;
            u32Var4.setSelection(u32Var4.getText().length());
            this.c = false;
        }
        this.r = new id0((byte) 6, context, this);
        aeb c = iuh.c(0.2f, eve.Ac);
        ave resourceProvider = getResourceProvider();
        c.l = i;
        c.n = resourceProvider;
        c.s = true;
        c.j = this.r.getImageReceiver();
        ui2 ui2Var = new ui2(c);
        this.n = ui2Var;
        ui2Var.setCallback(this.r);
        fwe.h(i2, getResourceProvider(), this.r);
        this.h = new c91(this, context);
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.f = frameLayout4;
        frameLayout4.addView(this.r, f2i.c(-1.0f, -1));
        this.f.addView(this.h, f2i.d(-2, -2.0f, 17, 0.0f, -31.0f, 0.0f, 0.0f));
        j0();
        ogf ogfVar = new ogf(this, new zu4((Object) this, (byte) 15), new yd6(this, b), null);
        this.a = ogfVar;
        ogfVar.z1();
        this.a.setSectionsDrawBackground(true);
        ogf ogfVar2 = this.a;
        ogfVar2.j3.r = false;
        frameLayout.addView(ogfVar2, f2i.c(-1.0f, -1));
        i0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.G0) {
            i0();
        }
    }

    public final void e0(boolean z) {
        if (this.b != null) {
            this.b.a(g0(), z);
            ogf ogfVar = this.a;
            if (ogfVar == null || ogfVar.j3 == null) {
                return;
            }
            if (this.J != ((this.w == null || (this.x == null && TextUtils.isEmpty(this.y))) ? false : true)) {
                this.a.j3.O(true);
            }
        }
    }

    public final boolean g0() {
        dwb dwbVar;
        if (((this.x == null && TextUtils.isEmpty(this.y)) ? false : true) != (this.w != null)) {
            return true;
        }
        boolean z = (this.x == null && TextUtils.isEmpty(this.y)) ? false : true;
        fib fibVar = this.w;
        if (z != ((fibVar == null || (fibVar.geo_point instanceof gwb)) ? false : true)) {
            return true;
        }
        if (!TextUtils.equals(this.y, fibVar != null ? fibVar.address : "")) {
            return true;
        }
        dwb dwbVar2 = this.x;
        boolean z2 = dwbVar2 != null;
        fib fibVar2 = this.w;
        if (z2 != ((fibVar2 == null || fibVar2.geo_point == null) ? false : true)) {
            return true;
        }
        return dwbVar2 != null && (fibVar2 == null || (dwbVar = fibVar2.geo_point) == null || !((dwbVar instanceof gwb) || (dwbVar2.lat == dwbVar.lat && dwbVar2._long == dwbVar._long)));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a89 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0() {
        if (this.b.y.f) {
            return;
        }
        byte b = 0;
        boolean z = this.x == null && TextUtils.isEmpty(this.y);
        if (!z) {
            if (!g0()) {
                finishFragment();
                return;
            }
            String str = this.y;
            String trim = str == null ? "" : str.trim();
            if (TextUtils.isEmpty(trim) || trim.length() > 96) {
                yx0.H.a();
                u32 u32Var = this.e;
                int i = -this.I;
                this.I = i;
                pm.F3(i, u32Var, null);
                return;
            }
        }
        this.b.b(true);
        x8d c2 = getMessagesController().c2(getUserConfig().e());
        ezd ezdVar = new ezd();
        if (!z) {
            if (this.x != null) {
                h0c h0cVar = new h0c();
                ezdVar.geo_point = h0cVar;
                dwb dwbVar = this.x;
                h0cVar.lat = dwbVar.lat;
                h0cVar._long = dwbVar._long;
            }
            ezdVar.address = this.y;
            if (c2 != null) {
                c2.flags2 |= 2;
                fib fibVar = new fib();
                c2.business_location = fibVar;
                fibVar.address = this.y;
                if (this.x != null) {
                    fibVar.geo_point = new fwb();
                    dwb dwbVar2 = c2.business_location.geo_point;
                    dwb dwbVar3 = this.x;
                    dwbVar2.lat = dwbVar3.lat;
                    dwbVar2._long = dwbVar3._long;
                }
            }
        } else if (c2 != null) {
            c2.flags2 &= -3;
            c2.business_location = null;
        }
        getConnectionsManager().sendRequest(ezdVar, new fe6(this, b));
        getMessagesStorage().r2(c2, false);
    }

    public final void i0() {
        String str;
        jgf jgfVar;
        if (this.s) {
            return;
        }
        x8d c2 = getMessagesController().c2(getUserConfig().e());
        if (c2 == null) {
            getMessagesController().r3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        fib fibVar = c2.business_location;
        this.w = fibVar;
        if (fibVar != null) {
            this.x = fibVar.geo_point;
            str = fibVar.address;
            this.y = str;
        } else {
            this.x = null;
            str = "";
            this.y = "";
        }
        u32 u32Var = this.e;
        if (u32Var != null) {
            this.c = true;
            u32Var.setText(str);
            u32 u32Var2 = this.e;
            u32Var2.setSelection(u32Var2.getText().length());
            this.c = false;
        }
        j0();
        ogf ogfVar = this.a;
        if (ogfVar != null && (jgfVar = ogfVar.j3) != null) {
            jgfVar.O(true);
        }
        this.s = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return !g0();
    }

    public final void j0() {
        id0 id0Var;
        c91 c91Var = this.h;
        if (c91Var == null || (id0Var = this.r) == null) {
            return;
        }
        if (this.x == null) {
            id0Var.setImageBitmap(null);
            return;
        }
        c91Var.setAlpha(0.0f);
        this.h.setTranslationY(-pm.M(12.0f));
        int measuredWidth = this.r.getMeasuredWidth() <= 0 ? pm.q.x : this.r.getMeasuredWidth();
        float f = pm.p;
        int i = (int) (measuredWidth / f);
        int min = Math.min(2, (int) Math.ceil(f));
        id0 id0Var2 = this.r;
        dwb dwbVar = this.x;
        id0Var2.q(vo5.p(k6g.a(dwbVar.lat, dwbVar._long, 0L, min * i, min * 240, 15, min)), op1.o(i, "_240"), this.n, null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        byte b = 1;
        boolean z2 = this.x == null && TextUtils.isEmpty(this.y);
        if (!g0() || z2) {
            return super.onBackPressed(z);
        }
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = md6.M0(2131743186, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = md6.M0(2131752633, null);
            alertDialog$Builder.j(md6.M0(2131754169, null), new yd6(this, b));
            alertDialog$Builder.g(md6.M0(2131747112, null), new yd6(this, (byte) 2));
            showDialog(bfVar);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, jq7.G0);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, jq7.G0);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
