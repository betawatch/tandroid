// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class oh5 extends e implements a38 {
    public q4b a;
    public cee b;
    public o71 c;
    public final int[] d;
    public final String[] e;
    public boolean f;
    public int h;
    public w1c n;
    public boolean r;
    public boolean s;
    public int w;

    public oh5() {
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
            this.e[i] = qo6.G(iArr2[i], "DaysSchedule", new Object[0]);
            i++;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(qo6.M0(2131752718, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new sk2(this, (byte) 23));
        this.a = this.simpleActionBar.D(1, qo6.M0(2131745508, null), null, null);
        h0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        o71 o71Var = new o71(this, new lb5(this, (byte) 7));
        this.c = o71Var;
        o71Var.n = true;
        w1c w1cVar = this.n;
        o71Var.j(w1cVar == null ? null : w1cVar.recipients);
        cee ceeVar = new cee(this, new j35((Object) this, (byte) 9), new nh5(this, (byte) 2), null);
        this.b = ceeVar;
        ceeVar.z1();
        this.b.setSectionsDrawBackground(true);
        cee ceeVar2 = this.b;
        ceeVar2.j3.r = false;
        frameLayout.addView(ceeVar2, tzg.c(-1.0f, -1));
        l0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wde wdeVar;
        if (i != e38.H1) {
            if (i == e38.G0) {
                l0();
            }
        } else {
            cee ceeVar = this.b;
            if (ceeVar != null && (wdeVar = ceeVar.j3) != null) {
                wdeVar.O(true);
            }
            h0(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final oo9 getListViewForSimpleGlass() {
        return this.b;
    }

    public final void h0(boolean z) {
        if (this.a == null) {
            return;
        }
        this.a.a(j0(), z);
    }

    public final void i0(ArrayList arrayList, wde wdeVar) {
        String M0 = qo6.M0(2131752718, null);
        String M02 = qo6.M0(2131752716, null);
        lce lceVar = new lce(2);
        lceVar.m = M0;
        lceVar.p = M02;
        lceVar.n = "RestrictedEmoji";
        lceVar.o = "👋";
        arrayList.add(lceVar);
        lce i = lce.i(1, qo6.M0(2131752712, null));
        i.N(this.r);
        arrayList.add(i);
        arrayList.add(lce.E(null));
        if (this.r) {
            oi9 d = pi9.f(this.currentAccount).d("hello");
            if (d != null) {
                lce lceVar2 = new lce(17);
                lceVar2.H = d;
                arrayList.add(lceVar2);
            } else {
                lce c = lce.c(2, R.drawable.msg2_chats_add, qo6.M0(2131752717, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(lce.E(null));
            arrayList.add(lce.v(qo6.M0(2131752631, null)));
            lce y = lce.y(3, qo6.M0(2131752724, null));
            y.N(this.s);
            arrayList.add(y);
            lce y2 = lce.y(4, qo6.M0(2131752719, null));
            y2.N(!this.s);
            arrayList.add(y2);
            arrayList.add(lce.E(null));
            this.c.a(arrayList, wdeVar, true);
            arrayList.add(lce.E(qo6.M0(2131752713, null)));
            arrayList.add(lce.v(qo6.M0(2131752715, null)));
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
            eq3 eq3Var = new eq3(this, (byte) 16);
            lce lceVar3 = new lce(14);
            lceVar3.q = this.e;
            lceVar3.A = i2;
            lceVar3.D = eq3Var;
            lceVar3.C = -1L;
            arrayList.add(lceVar3);
            arrayList.add(lce.E(qo6.M0(2131752714, null)));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final boolean j0() {
        o71 o71Var;
        if (this.f) {
            boolean z = this.r;
            w1c w1cVar = this.n;
            if (z != (w1cVar != null) || (z && w1cVar != null && (w1cVar.no_activity_days != this.w || w1cVar.recipients.exclude_selected != this.s || ((o71Var = this.c) != null && o71Var.g())))) {
                return true;
            }
        }
        return false;
    }

    public final void k0() {
        if (this.a.y.f) {
            return;
        }
        if (!j0()) {
            finishFragment();
            return;
        }
        oi9 d = pi9.f(this.currentAccount).d("hello");
        if (this.r) {
            if (d == null) {
                oz0.H.a();
                View K1 = this.b.K1(2);
                int i = -this.h;
                this.h = i;
                an.F3(i, K1, null);
                return;
            }
            if (!this.c.k(this.b)) {
                return;
            }
        }
        this.a.b(true);
        TLRPC.UserFull c2 = getMessagesController().c2(getUserConfig().e());
        vuc vucVar = new vuc();
        if (this.r) {
            v3c v3cVar = new v3c();
            vucVar.message = v3cVar;
            v3cVar.shortcut_id = d.a;
            v3cVar.recipients = this.c.e();
            vucVar.message.no_activity_days = this.w;
            if (c2 != null) {
                c2.flags2 |= 4;
                w1c w1cVar = new w1c();
                c2.business_greeting_message = w1cVar;
                w1cVar.shortcut_id = d.a;
                w1cVar.recipients = this.c.f();
                c2.business_greeting_message.no_activity_days = this.w;
            }
        } else if (c2 != null) {
            c2.flags2 &= -5;
            c2.business_greeting_message = null;
        }
        getConnectionsManager().sendRequest(vucVar, new sg(this, (byte) 29));
        getMessagesStorage().q2(c2, false);
    }

    public final void l0() {
        wde wdeVar;
        if (this.f) {
            return;
        }
        TLRPC.UserFull c2 = getMessagesController().c2(getUserConfig().e());
        if (c2 == null) {
            getMessagesController().t3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        w1c w1cVar = c2.business_greeting_message;
        this.n = w1cVar;
        this.r = w1cVar != null;
        this.w = w1cVar != null ? w1cVar.no_activity_days : 7;
        this.s = w1cVar != null ? w1cVar.recipients.exclude_selected : true;
        o71 o71Var = this.c;
        if (o71Var != null) {
            o71Var.j(w1cVar == null ? null : w1cVar.recipients);
        }
        cee ceeVar = this.b;
        if (ceeVar != null && (wdeVar = ceeVar.j3) != null) {
            wdeVar.O(true);
        }
        h0(true);
        this.f = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!j0()) {
            return super.onBackPressed(z);
        }
        byte b = 0;
        if (z) {
            if (!this.r) {
                k0();
                return false;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = qo6.M0(2131743284, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            dfVar.X = qo6.M0(2131752711, null);
            alertDialog$Builder.j(qo6.M0(2131754169, null), new nh5(this, b));
            alertDialog$Builder.g(qo6.M0(2131747145, null), new nh5(this, (byte) 1));
            showDialog(dfVar);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, e38.H1);
        getNotificationCenter().b(this, e38.G0);
        pi9.f(this.currentAccount).h();
        l0();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, e38.H1);
        getNotificationCenter().n(this, e38.G0);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
