// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class sa5 extends e implements ss7 {
    public soa a;
    public pgf b;
    public z51 c;
    public final int[] d;
    public final String[] e;
    public boolean f;
    public int h;
    public mnb n;
    public boolean r;
    public boolean s;
    public int w;

    public sa5() {
        super(null);
        int[] iArr = {7, 14, 21, 28};
        this.d = iArr;
        this.h = -4;
        this.w = 7;
        this.e = new String[iArr.length];
        int i = 0;
        while (true) {
            int[] iArr2 = this.d;
            if (i >= iArr2.length) {
                return;
            }
            this.e[i] = rf6.G(iArr2[i], "DaysSchedule", new Object[0]);
            i++;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(rf6.M0(2131752718, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new tg2(this, (byte) 23));
        this.a = this.simpleActionBar.D(1, rf6.M0(2131745475, null), null, null);
        e0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        z51 z51Var = new z51(this, new u65(this, (byte) 6));
        this.c = z51Var;
        z51Var.n = true;
        mnb mnbVar = this.n;
        z51Var.j(mnbVar == null ? null : mnbVar.recipients);
        pgf pgfVar = new pgf(this, new tw4((Object) this, (byte) 9), new ra5(this, (byte) 2), null);
        this.b = pgfVar;
        pgfVar.z1();
        this.b.setSectionsDrawBackground(true);
        pgf pgfVar2 = this.b;
        pgfVar2.j3.r = false;
        frameLayout.addView(pgfVar2, g2i.c(-1.0f, -1));
        k0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        kgf kgfVar;
        if (i != ws7.H1) {
            if (i == ws7.G0) {
                k0();
            }
        } else {
            pgf pgfVar = this.b;
            if (pgfVar != null && (kgfVar = pgfVar.j3) != null) {
                kgfVar.O(true);
            }
            e0(true);
        }
    }

    public final void e0(boolean z) {
        if (this.a == null) {
            return;
        }
        this.a.a(i0(), z);
    }

    public final void f0(ArrayList arrayList, kgf kgfVar) {
        String M0 = rf6.M0(2131752718, null);
        String M02 = rf6.M0(2131752716, null);
        aff affVar = new aff(2);
        affVar.m = M0;
        affVar.p = M02;
        affVar.n = "RestrictedEmoji";
        affVar.o = "👋";
        arrayList.add(affVar);
        aff i = aff.i(1, rf6.M0(2131752712, null));
        i.N(this.r);
        arrayList.add(i);
        arrayList.add(aff.E(null));
        if (this.r) {
            b69 d = c69.f(this.currentAccount).d("hello");
            if (d != null) {
                aff affVar2 = new aff(17);
                affVar2.H = d;
                arrayList.add(affVar2);
            } else {
                aff c = aff.c(2, R.drawable.msg2_chats_add, rf6.M0(2131752717, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(aff.E(null));
            arrayList.add(aff.v(rf6.M0(2131752631, null)));
            aff y = aff.y(3, rf6.M0(2131752724, null));
            y.N(this.s);
            arrayList.add(y);
            aff y2 = aff.y(4, rf6.M0(2131752719, null));
            y2.N(!this.s);
            arrayList.add(y2);
            arrayList.add(aff.E(null));
            this.c.a(arrayList, kgfVar, true);
            arrayList.add(aff.E(rf6.M0(2131752713, null)));
            arrayList.add(aff.v(rf6.M0(2131752715, null)));
            int i2 = 0;
            while (true) {
                int[] iArr = this.d;
                if (i2 >= iArr.length) {
                    i2 = -1;
                    break;
                } else if (iArr[i2] == this.w) {
                    break;
                } else {
                    i2++;
                }
            }
            ol3 ol3Var = new ol3(this, (byte) 16);
            aff affVar3 = new aff(14);
            affVar3.q = this.e;
            affVar3.A = i2;
            affVar3.D = ol3Var;
            affVar3.C = -1L;
            arrayList.add(affVar3);
            arrayList.add(aff.E(rf6.M0(2131752714, null)));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final rb9 getListViewForSimpleGlass() {
        return this.b;
    }

    public final boolean i0() {
        z51 z51Var;
        if (this.f) {
            boolean z = this.r;
            mnb mnbVar = this.n;
            if (z != (mnbVar != null) || (z && mnbVar != null && (mnbVar.no_activity_days != this.w || mnbVar.recipients.exclude_selected != this.s || ((z51Var = this.c) != null && z51Var.g())))) {
                return true;
            }
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        if (this.a.y.f) {
            return;
        }
        if (!i0()) {
            finishFragment();
            return;
        }
        b69 d = c69.f(this.currentAccount).d("hello");
        if (this.r) {
            if (d == null) {
                dy0.H.a();
                View K1 = this.b.K1(2);
                int i = -this.h;
                this.h = i;
                pm.F3(i, K1, null);
                return;
            }
            if (!this.c.k(this.b)) {
                return;
            }
        }
        this.a.b(true);
        t8d c2 = getMessagesController().c2(getUserConfig().e());
        xyd xydVar = new xyd();
        if (this.r) {
            zzb zzbVar = new zzb();
            xydVar.message = zzbVar;
            zzbVar.shortcut_id = d.a;
            zzbVar.recipients = this.c.e();
            xydVar.message.no_activity_days = this.w;
            if (c2 != null) {
                c2.flags2 |= 4;
                mnb mnbVar = new mnb();
                c2.business_greeting_message = mnbVar;
                mnbVar.shortcut_id = d.a;
                mnbVar.recipients = this.c.f();
                c2.business_greeting_message.no_activity_days = this.w;
            }
        } else if (c2 != null) {
            c2.flags2 &= -5;
            c2.business_greeting_message = null;
        }
        getConnectionsManager().sendRequest(xydVar, new hg(this, (byte) 28));
        getMessagesStorage().r2(c2, false);
    }

    public final void k0() {
        kgf kgfVar;
        if (this.f) {
            return;
        }
        t8d c2 = getMessagesController().c2(getUserConfig().e());
        if (c2 == null) {
            getMessagesController().r3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        mnb mnbVar = c2.business_greeting_message;
        this.n = mnbVar;
        this.r = mnbVar != null;
        this.w = mnbVar != null ? mnbVar.no_activity_days : 7;
        this.s = mnbVar != null ? mnbVar.recipients.exclude_selected : true;
        z51 z51Var = this.c;
        if (z51Var != null) {
            z51Var.j(mnbVar == null ? null : mnbVar.recipients);
        }
        pgf pgfVar = this.b;
        if (pgfVar != null && (kgfVar = pgfVar.j3) != null) {
            kgfVar.O(true);
        }
        e0(true);
        this.f = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!i0()) {
            return super.onBackPressed(z);
        }
        byte b = 0;
        if (z) {
            if (!this.r) {
                j0();
                return false;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = rf6.M0(2131743248, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = rf6.M0(2131752711, null);
            alertDialog$Builder.j(rf6.M0(2131754169, null), new ra5(this, b));
            alertDialog$Builder.g(rf6.M0(2131747112, null), new ra5(this, (byte) 1));
            showDialog(bfVar);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, ws7.H1);
        getNotificationCenter().b(this, ws7.G0);
        c69.f(this.currentAccount).h();
        k0();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ws7.H1);
        getNotificationCenter().n(this, ws7.G0);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
