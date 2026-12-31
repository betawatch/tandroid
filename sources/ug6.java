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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ug6 extends e implements ss7 {
    public boolean H;
    public int I;
    public boolean J;
    public pgf a;
    public soa b;
    public boolean c;
    public FrameLayout d;
    public h42 e;
    public FrameLayout f;
    public i91 h;
    public qj2 n;
    public jd0 r;
    public boolean s;
    public onb w;
    public lyb x;
    public String y;

    public ug6() {
        super(null);
        this.I = -4;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(rf6.M0(2131752641, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new uv5(this, (byte) 4));
        this.b = this.simpleActionBar.D(1, rf6.M0(2131745475, null), null, null);
        byte b = 0;
        e0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        h42 h42Var = new h42(this, getParentActivity());
        this.e = h42Var;
        h42Var.setTextSize(1, 17.0f);
        bwe.D(this.e, ave.B6, null);
        h42 h42Var2 = this.e;
        int i = ave.A6;
        bwe.X(h42Var2, i, null);
        this.e.setBackgroundDrawable(null);
        this.e.setMaxLines(5);
        this.e.setSingleLine(false);
        this.e.setPadding(0, 0, pm.M(42.0f), 0);
        this.e.setGravity((rf6.a0 ? 5 : 3) | 48);
        this.e.setInputType(180225);
        this.e.setHint(rf6.M0(2131752640, null));
        bwe.v(this.e, i, null);
        this.e.setCursorSize(pm.M(19.0f));
        this.e.setCursorWidth(1.5f);
        byte b2 = 7;
        this.e.addTextChangedListener(new ez4(this, b2));
        this.e.setFilters(new InputFilter[]{new mg6((byte) 0)});
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.d = frameLayout2;
        frameLayout2.addView(this.e, g2i.d(-1, -1.0f, 48, 21.0f, 15.0f, 21.0f, 15.0f));
        FrameLayout frameLayout3 = this.d;
        int i2 = ave.X5;
        bwe.h(i2, getResourceProvider(), frameLayout3);
        h42 h42Var3 = this.e;
        if (h42Var3 != null) {
            this.c = true;
            h42Var3.setText(this.y);
            h42 h42Var4 = this.e;
            h42Var4.setSelection(h42Var4.getText().length());
            this.c = false;
        }
        this.r = new jd0(b2, context, this);
        ijb c = lr3.c(0.2f, ave.Ac);
        wue resourceProvider = getResourceProvider();
        c.l = i;
        c.n = resourceProvider;
        c.s = true;
        c.j = this.r.getImageReceiver();
        qj2 qj2Var = new qj2(c);
        this.n = qj2Var;
        qj2Var.setCallback(this.r);
        bwe.h(i2, getResourceProvider(), this.r);
        this.h = new i91(this, context);
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.f = frameLayout4;
        frameLayout4.addView(this.r, g2i.c(-1.0f, -1));
        this.f.addView(this.h, g2i.d(-2, -2.0f, 17, 0.0f, -31.0f, 0.0f, 0.0f));
        k0();
        pgf pgfVar = new pgf(this, new tw4((Object) this, (byte) 15), new dg6(this, b), null);
        this.a = pgfVar;
        pgfVar.z1();
        this.a.setSectionsDrawBackground(true);
        pgf pgfVar2 = this.a;
        pgfVar2.j3.r = false;
        frameLayout.addView(pgfVar2, g2i.c(-1.0f, -1));
        j0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.G0) {
            j0();
        }
    }

    public final void e0(boolean z) {
        if (this.b != null) {
            this.b.a(f0(), z);
            pgf pgfVar = this.a;
            if (pgfVar == null || pgfVar.j3 == null) {
                return;
            }
            if (this.J != ((this.w == null || (this.x == null && TextUtils.isEmpty(this.y))) ? false : true)) {
                this.a.j3.O(true);
            }
        }
    }

    public final boolean f0() {
        lyb lybVar;
        if (((this.x == null && TextUtils.isEmpty(this.y)) ? false : true) != (this.w != null)) {
            return true;
        }
        boolean z = (this.x == null && TextUtils.isEmpty(this.y)) ? false : true;
        onb onbVar = this.w;
        if (z != ((onbVar == null || (onbVar.geo_point instanceof oyb)) ? false : true)) {
            return true;
        }
        if (!TextUtils.equals(this.y, onbVar != null ? onbVar.address : "")) {
            return true;
        }
        lyb lybVar2 = this.x;
        boolean z2 = lybVar2 != null;
        onb onbVar2 = this.w;
        if (z2 != ((onbVar2 == null || onbVar2.geo_point == null) ? false : true)) {
            return true;
        }
        return lybVar2 != null && (onbVar2 == null || (lybVar = onbVar2.geo_point) == null || !((lybVar instanceof oyb) || (lybVar2.lat == lybVar.lat && lybVar2._long == lybVar._long)));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final rb9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void i0() {
        if (this.b.y.f) {
            return;
        }
        byte b = 0;
        boolean z = this.x == null && TextUtils.isEmpty(this.y);
        if (!z) {
            if (!f0()) {
                finishFragment();
                return;
            }
            String str = this.y;
            String trim = str == null ? "" : str.trim();
            if (TextUtils.isEmpty(trim) || trim.length() > 96) {
                dy0.H.a();
                h42 h42Var = this.e;
                int i = -this.I;
                this.I = i;
                pm.F3(i, h42Var, null);
                return;
            }
        }
        this.b.b(true);
        t8d c2 = getMessagesController().c2(getUserConfig().e());
        zyd zydVar = new zyd();
        if (!z) {
            if (this.x != null) {
                b2c b2cVar = new b2c((byte) 0);
                zydVar.geo_point = b2cVar;
                lyb lybVar = this.x;
                b2cVar.lat = lybVar.lat;
                b2cVar._long = lybVar._long;
            }
            zydVar.address = this.y;
            if (c2 != null) {
                c2.flags2 |= 2;
                onb onbVar = new onb();
                c2.business_location = onbVar;
                onbVar.address = this.y;
                if (this.x != null) {
                    onbVar.flags |= 1;
                    onbVar.geo_point = new nyb();
                    lyb lybVar2 = c2.business_location.geo_point;
                    lyb lybVar3 = this.x;
                    lybVar2.lat = lybVar3.lat;
                    lybVar2._long = lybVar3._long;
                }
            }
        } else if (c2 != null) {
            c2.flags2 &= -3;
            c2.business_location = null;
        }
        getConnectionsManager().sendRequest(zydVar, new kg6(this, b));
        getMessagesStorage().r2(c2, false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return !f0();
    }

    public final void j0() {
        String str;
        kgf kgfVar;
        if (this.s) {
            return;
        }
        t8d c2 = getMessagesController().c2(getUserConfig().e());
        if (c2 == null) {
            getMessagesController().r3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        onb onbVar = c2.business_location;
        this.w = onbVar;
        if (onbVar != null) {
            this.x = onbVar.geo_point;
            str = onbVar.address;
            this.y = str;
        } else {
            this.x = null;
            str = "";
            this.y = "";
        }
        h42 h42Var = this.e;
        if (h42Var != null) {
            this.c = true;
            h42Var.setText(str);
            h42 h42Var2 = this.e;
            h42Var2.setSelection(h42Var2.getText().length());
            this.c = false;
        }
        k0();
        pgf pgfVar = this.a;
        if (pgfVar != null && (kgfVar = pgfVar.j3) != null) {
            kgfVar.O(true);
        }
        this.s = true;
    }

    public final void k0() {
        jd0 jd0Var;
        i91 i91Var = this.h;
        if (i91Var == null || (jd0Var = this.r) == null) {
            return;
        }
        if (this.x == null) {
            jd0Var.setImageBitmap(null);
            return;
        }
        i91Var.setAlpha(0.0f);
        this.h.setTranslationY(-pm.M(12.0f));
        int measuredWidth = this.r.getMeasuredWidth() <= 0 ? pm.q.x : this.r.getMeasuredWidth();
        float f = pm.p;
        int i = (int) (measuredWidth / f);
        int min = Math.min(2, (int) Math.ceil(f));
        jd0 jd0Var2 = this.r;
        lyb lybVar = this.x;
        jd0Var2.q(tq5.p(o6g.a(lybVar.lat, lybVar._long, 0L, min * i, min * 240, 15, min)), vp1.o(i, "_240"), this.n, null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        byte b = 1;
        boolean z2 = this.x == null && TextUtils.isEmpty(this.y);
        if (!f0() || z2) {
            return super.onBackPressed(z);
        }
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = rf6.M0(2131743248, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = rf6.M0(2131752633, null);
            alertDialog$Builder.j(rf6.M0(2131754169, null), new dg6(this, b));
            alertDialog$Builder.g(rf6.M0(2131747112, null), new dg6(this, (byte) 2));
            showDialog(bfVar);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, ws7.G0);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ws7.G0);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
