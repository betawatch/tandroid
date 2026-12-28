// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class kd5 extends e implements uv7 {
    public pta a;
    public t4f b;
    public k61 c;
    public final int[] d;
    public final String[] e;
    public boolean f;
    public int h;
    public xrb n;
    public boolean r;
    public boolean s;
    public int w;

    public kd5() {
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
            this.e[i] = ki6.G(iArr2[i], "DaysSchedule", new Object[0]);
            i++;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(ki6.M0(2131752718, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new fi2(this, (byte) 23));
        this.a = this.simpleActionBar.D(1, ki6.M0(2131745508, null), null, null);
        h0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        byte b = 9;
        k61 k61Var = new k61(this, new r45(this, (byte) 9));
        this.c = k61Var;
        k61Var.n = true;
        xrb xrbVar = this.n;
        k61Var.j(xrbVar == null ? null : xrbVar.recipients);
        t4f t4fVar = new t4f(this, new iz4(this, b), new jd5(this, (byte) 2), null);
        this.b = t4fVar;
        t4fVar.z1();
        this.b.setSectionsDrawBackground(true);
        t4f t4fVar2 = this.b;
        t4fVar2.j3.r = false;
        frameLayout.addView(t4fVar2, nqh.c(-1.0f, -1));
        l0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        o4f o4fVar;
        if (i != yv7.H1) {
            if (i == yv7.G0) {
                l0();
            }
        } else {
            t4f t4fVar = this.b;
            if (t4fVar != null && (o4fVar = t4fVar.j3) != null) {
                o4fVar.O(true);
            }
            h0(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final kf9 getListViewForSimpleGlass() {
        return this.b;
    }

    public final void h0(boolean z) {
        if (this.a == null) {
            return;
        }
        this.a.a(j0(), z);
    }

    public final void i0(ArrayList arrayList, o4f o4fVar) {
        String M0 = ki6.M0(2131752718, null);
        String M02 = ki6.M0(2131752716, null);
        d3f d3fVar = new d3f(2);
        d3fVar.m = M0;
        d3fVar.p = M02;
        d3fVar.n = "RestrictedEmoji";
        d3fVar.o = "👋";
        arrayList.add(d3fVar);
        d3f i = d3f.i(1, ki6.M0(2131752712, null));
        i.N(this.r);
        arrayList.add(i);
        arrayList.add(d3f.E(null));
        if (this.r) {
            p99 d = q99.f(this.currentAccount).d("hello");
            if (d != null) {
                d3f d3fVar2 = new d3f(17);
                d3fVar2.H = d;
                arrayList.add(d3fVar2);
            } else {
                d3f c = d3f.c(2, R.drawable.msg2_chats_add, ki6.M0(2131752717, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(d3f.E(null));
            arrayList.add(d3f.v(ki6.M0(2131752631, null)));
            d3f y = d3f.y(3, ki6.M0(2131752724, null));
            y.N(this.s);
            arrayList.add(y);
            d3f y2 = d3f.y(4, ki6.M0(2131752719, null));
            y2.N(!this.s);
            arrayList.add(y2);
            arrayList.add(d3f.E(null));
            this.c.a(arrayList, o4fVar, true);
            arrayList.add(d3f.E(ki6.M0(2131752713, null)));
            arrayList.add(d3f.v(ki6.M0(2131752715, null)));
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
            en3 en3Var = new en3(this, (byte) 16);
            d3f d3fVar3 = new d3f(14);
            d3fVar3.q = this.e;
            d3fVar3.A = i2;
            d3fVar3.D = en3Var;
            d3fVar3.C = -1L;
            arrayList.add(d3fVar3);
            arrayList.add(d3f.E(ki6.M0(2131752714, null)));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final boolean j0() {
        k61 k61Var;
        if (this.f) {
            boolean z = this.r;
            xrb xrbVar = this.n;
            if (z != (xrbVar != null) || (z && xrbVar != null && (xrbVar.no_activity_days != this.w || xrbVar.recipients.exclude_selected != this.s || ((k61Var = this.c) != null && k61Var.g())))) {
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
        p99 d = q99.f(this.currentAccount).d("hello");
        if (this.r) {
            if (d == null) {
                oy0.H.a();
                View K1 = this.b.K1(2);
                int i = -this.h;
                this.h = i;
                nm.F3(i, K1, null);
                return;
            }
            if (!this.c.k(this.b)) {
                return;
            }
        }
        this.a.b(true);
        rzc c2 = getMessagesController().c2(getUserConfig().e());
        and andVar = new and();
        if (this.r) {
            e2c e2cVar = new e2c();
            andVar.message = e2cVar;
            e2cVar.shortcut_id = d.a;
            e2cVar.recipients = this.c.e();
            andVar.message.no_activity_days = this.w;
            if (c2 != null) {
                c2.flags2 |= 4;
                xrb xrbVar = new xrb();
                c2.business_greeting_message = xrbVar;
                xrbVar.shortcut_id = d.a;
                xrbVar.recipients = this.c.f();
                c2.business_greeting_message.no_activity_days = this.w;
            }
        } else if (c2 != null) {
            c2.flags2 &= -5;
            c2.business_greeting_message = null;
        }
        getConnectionsManager().sendRequest(andVar, new fg(this, (byte) 28));
        getMessagesStorage().q2(c2, false);
    }

    public final void l0() {
        o4f o4fVar;
        if (this.f) {
            return;
        }
        rzc c2 = getMessagesController().c2(getUserConfig().e());
        if (c2 == null) {
            getMessagesController().t3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        xrb xrbVar = c2.business_greeting_message;
        this.n = xrbVar;
        this.r = xrbVar != null;
        this.w = xrbVar != null ? xrbVar.no_activity_days : 7;
        this.s = xrbVar != null ? xrbVar.recipients.exclude_selected : true;
        k61 k61Var = this.c;
        if (k61Var != null) {
            k61Var.j(xrbVar == null ? null : xrbVar.recipients);
        }
        t4f t4fVar = this.b;
        if (t4fVar != null && (o4fVar = t4fVar.j3) != null) {
            o4fVar.O(true);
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
            String M0 = ki6.M0(2131743284, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = ki6.M0(2131752711, null);
            alertDialog$Builder.j(ki6.M0(2131754169, null), new jd5(this, b));
            alertDialog$Builder.g(ki6.M0(2131747145, null), new jd5(this, (byte) 1));
            showDialog(zeVar);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, yv7.H1);
        getNotificationCenter().b(this, yv7.G0);
        q99.f(this.currentAccount).h();
        l0();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, yv7.H1);
        getNotificationCenter().n(this, yv7.G0);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
