// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class cf0 extends e implements uv7 {
    public int H;
    public int I;
    public int J;
    public pta a;
    public t4f b;
    public k61 c;
    public boolean d;
    public boolean e;
    public int f;
    public qrb h;
    public byte n;
    public boolean r;
    public boolean s;
    public boolean w;
    public byte x;
    public int y;

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(ki6.M0(2131752781, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new s8(this, (byte) 7));
        this.a = this.simpleActionBar.D(1, ki6.M0(2131745508, null), null, null);
        byte b = 0;
        h0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        k61 k61Var = new k61(this, new qz(this, (byte) 11));
        this.c = k61Var;
        k61Var.h = this.s;
        qrb qrbVar = this.h;
        k61Var.j(qrbVar == null ? null : qrbVar.recipients);
        t4f t4fVar = new t4f(this, new d(this, (byte) 14), new af0(this, b), null);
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
        String M0 = ki6.M0(2131752781, null);
        String M02 = ki6.M0(2131752778, null);
        d3f d3fVar = new d3f(2);
        d3fVar.m = M0;
        d3fVar.p = M02;
        d3fVar.n = "RestrictedEmoji";
        d3fVar.o = "💤";
        arrayList.add(d3fVar);
        d3f i = d3f.i(1, ki6.M0(2131752764, null));
        i.N(this.r);
        arrayList.add(i);
        arrayList.add(d3f.E(null));
        if (this.r) {
            p99 d = q99.f(this.currentAccount).d("away");
            if (d != null) {
                d3f d3fVar2 = new d3f(17);
                d3fVar2.H = d;
                arrayList.add(d3fVar2);
            } else {
                d3f c = d3f.c(2, R.drawable.msg2_chats_add, ki6.M0(2131752780, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(d3f.E(null));
            arrayList.add(d3f.v(ki6.M0(2131752773, null)));
            d3f y = d3f.y(3, ki6.M0(2131752772, null));
            y.N(this.x == 0);
            arrayList.add(y);
            if (this.d) {
                d3f y2 = d3f.y(4, ki6.M0(2131752765, null));
                y2.N(this.x == 1);
                arrayList.add(y2);
            }
            d3f y3 = d3f.y(5, ki6.M0(2131752771, null));
            y3.N(this.x == 2);
            arrayList.add(y3);
            if (this.x == 2) {
                arrayList.add(d3f.E(null));
                arrayList.add(d3f.v(ki6.M0(2131752773, null)));
                arrayList.add(d3f.f(ki6.M0(2131752767, null), ki6.Q(this.I), 8));
                arrayList.add(d3f.f(ki6.M0(2131752770, null), ki6.Q(this.J), 9));
            }
            arrayList.add(d3f.E(null));
            d3f i2 = d3f.i(10, ki6.M0(2131752775, null));
            i2.N(this.w);
            arrayList.add(i2);
            arrayList.add(d3f.E(ki6.M0(2131752774, null)));
            arrayList.add(d3f.v(ki6.M0(2131752631, null)));
            d3f y4 = d3f.y(6, ki6.M0(2131752724, null));
            y4.N(this.s);
            arrayList.add(y4);
            d3f y5 = d3f.y(7, ki6.M0(2131752719, null));
            y5.N(!this.s);
            arrayList.add(y5);
            arrayList.add(d3f.E(null));
            this.c.a(arrayList, o4fVar, true);
            arrayList.add(d3f.E(null));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final boolean j0() {
        k61 k61Var;
        if (this.e) {
            boolean z = this.r;
            qrb qrbVar = this.h;
            if (z == (qrbVar != null)) {
                if (z && qrbVar != null) {
                    if (qrbVar.recipients.exclude_selected == this.s && ((k61Var = this.c) == null || !k61Var.g())) {
                        byte b = this.n;
                        byte b2 = this.x;
                        if (b != b2 || this.h.offline_only != this.w || (b2 == 2 && (this.y != this.I || this.H != this.J))) {
                        }
                    }
                }
            }
            return true;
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
        p99 d = q99.f(this.currentAccount).d("away");
        byte b = 2;
        if (this.r) {
            if (d == null) {
                oy0.H.a();
                View K1 = this.b.K1(2);
                int i = -this.f;
                this.f = i;
                nm.F3(i, K1, null);
                t4f t4fVar = this.b;
                t4fVar.E0(t4fVar.J1(2));
                return;
            }
            if (!this.c.k(this.b)) {
                return;
            }
        }
        this.a.b(true);
        rzc c2 = getMessagesController().c2(getUserConfig().e());
        zmd zmdVar = new zmd();
        if (this.r) {
            TL_account.TL_inputBusinessAwayMessage tL_inputBusinessAwayMessage = new TL_account.TL_inputBusinessAwayMessage();
            zmdVar.message = tL_inputBusinessAwayMessage;
            tL_inputBusinessAwayMessage.offline_only = this.w;
            tL_inputBusinessAwayMessage.shortcut_id = d.a;
            tL_inputBusinessAwayMessage.recipients = this.c.e();
            byte b2 = this.x;
            if (b2 == 0) {
                zmdVar.message.schedule = new srb();
            } else if (b2 == 1) {
                zmdVar.message.schedule = new urb();
            } else if (b2 == 2) {
                trb trbVar = new trb();
                trbVar.start_date = this.I;
                trbVar.end_date = this.J;
                zmdVar.message.schedule = trbVar;
            }
            if (c2 != null) {
                c2.flags2 |= 8;
                qrb qrbVar = new qrb();
                c2.business_away_message = qrbVar;
                qrbVar.offline_only = this.w;
                qrbVar.shortcut_id = d.a;
                qrbVar.recipients = this.c.f();
                c2.business_away_message.schedule = zmdVar.message.schedule;
            }
        } else if (c2 != null) {
            c2.flags2 &= -9;
            c2.business_away_message = null;
        }
        getConnectionsManager().sendRequest(zmdVar, new fg(this, b));
        getMessagesStorage().q2(c2, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l0() {
        t4f t4fVar;
        o4f o4fVar;
        if (this.e) {
            return;
        }
        rzc c2 = getMessagesController().c2(getUserConfig().e());
        if (c2 == null) {
            getMessagesController().t3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        qrb qrbVar = c2.business_away_message;
        this.h = qrbVar;
        this.d = c2.business_work_hours != null;
        this.r = qrbVar != null;
        this.s = qrbVar != null ? qrbVar.recipients.exclude_selected : true;
        this.w = qrbVar != null ? qrbVar.offline_only : true;
        k61 k61Var = this.c;
        if (k61Var != null) {
            k61Var.j(qrbVar == null ? null : qrbVar.recipients);
        }
        qrb qrbVar2 = this.h;
        if (qrbVar2 != null) {
            rrb rrbVar = qrbVar2.schedule;
            if (rrbVar instanceof trb) {
                this.n = (byte) 2;
                this.x = (byte) 2;
                trb trbVar = (trb) rrbVar;
                int i = trbVar.start_date;
                this.y = i;
                this.I = i;
                int i2 = trbVar.end_date;
                this.H = i2;
                this.J = i2;
                t4fVar = this.b;
                if (t4fVar != null && (o4fVar = t4fVar.j3) != null) {
                    o4fVar.O(true);
                }
                h0(true);
                this.e = true;
            }
        }
        this.I = getConnectionsManager().getCurrentTime();
        this.J = getConnectionsManager().getCurrentTime() + 86400;
        qrb qrbVar3 = this.h;
        if (qrbVar3 != null) {
            rrb rrbVar2 = qrbVar3.schedule;
            if (rrbVar2 instanceof srb) {
                this.n = (byte) 0;
                this.x = (byte) 0;
            } else if (rrbVar2 instanceof urb) {
                this.n = (byte) 1;
                this.x = (byte) 1;
            }
            t4fVar = this.b;
            if (t4fVar != null) {
                o4fVar.O(true);
            }
            h0(true);
            this.e = true;
        }
        this.n = (byte) 0;
        this.x = (byte) 0;
        t4fVar = this.b;
        if (t4fVar != null) {
        }
        h0(true);
        this.e = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!j0()) {
            return super.onBackPressed(z);
        }
        if (z) {
            if (!this.r) {
                k0();
                return false;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = ki6.M0(2131743284, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = ki6.M0(2131752763, null);
            alertDialog$Builder.j(ki6.M0(2131754169, null), new af0(this, (byte) 1));
            alertDialog$Builder.g(ki6.M0(2131747145, null), new af0(this, (byte) 2));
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
