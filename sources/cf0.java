// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class cf0 extends e implements ax7 {
    public int H;
    public int I;
    public int J;
    public jva a;
    public l8f b;
    public l61 c;
    public boolean d;
    public boolean e;
    public int f;
    public ytb h;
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
        this.simpleActionBar.setTitle(fj6.M0(2131752781, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new s8(this, (byte) 7));
        this.a = this.simpleActionBar.D(1, fj6.M0(2131745475, null), null, null);
        byte b = 0;
        h0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        l61 l61Var = new l61(this, new qz(this, (byte) 11));
        this.c = l61Var;
        l61Var.h = this.s;
        ytb ytbVar = this.h;
        l61Var.j(ytbVar == null ? null : ytbVar.recipients);
        l8f l8fVar = new l8f(this, new d(this, (byte) 14), new af0(this, b), null);
        this.b = l8fVar;
        l8fVar.z1();
        this.b.setSectionsDrawBackground(true);
        l8f l8fVar2 = this.b;
        l8fVar2.j3.r = false;
        frameLayout.addView(l8fVar2, euh.c(-1.0f, -1));
        l0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        f8f f8fVar;
        if (i != ex7.H1) {
            if (i == ex7.G0) {
                l0();
            }
        } else {
            l8f l8fVar = this.b;
            if (l8fVar != null && (f8fVar = l8fVar.j3) != null) {
                f8fVar.O(true);
            }
            h0(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ch9 getListViewForSimpleGlass() {
        return this.b;
    }

    public final void h0(boolean z) {
        if (this.a == null) {
            return;
        }
        this.a.a(j0(), z);
    }

    public final void i0(ArrayList arrayList, f8f f8fVar) {
        String M0 = fj6.M0(2131752781, null);
        String M02 = fj6.M0(2131752778, null);
        v6f v6fVar = new v6f(2);
        v6fVar.m = M0;
        v6fVar.p = M02;
        v6fVar.n = "RestrictedEmoji";
        v6fVar.o = "💤";
        arrayList.add(v6fVar);
        v6f i = v6f.i(1, fj6.M0(2131752764, null));
        i.N(this.r);
        arrayList.add(i);
        arrayList.add(v6f.E(null));
        if (this.r) {
            ib9 d = jb9.f(this.currentAccount).d("away");
            if (d != null) {
                v6f v6fVar2 = new v6f(17);
                v6fVar2.H = d;
                arrayList.add(v6fVar2);
            } else {
                v6f c = v6f.c(2, R.drawable.msg2_chats_add, fj6.M0(2131752780, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(v6f.E(null));
            arrayList.add(v6f.v(fj6.M0(2131752773, null)));
            v6f y = v6f.y(3, fj6.M0(2131752772, null));
            y.N(this.x == 0);
            arrayList.add(y);
            if (this.d) {
                v6f y2 = v6f.y(4, fj6.M0(2131752765, null));
                y2.N(this.x == 1);
                arrayList.add(y2);
            }
            v6f y3 = v6f.y(5, fj6.M0(2131752771, null));
            y3.N(this.x == 2);
            arrayList.add(y3);
            if (this.x == 2) {
                arrayList.add(v6f.E(null));
                arrayList.add(v6f.v(fj6.M0(2131752773, null)));
                arrayList.add(v6f.f(fj6.M0(2131752767, null), fj6.Q(this.I), 8));
                arrayList.add(v6f.f(fj6.M0(2131752770, null), fj6.Q(this.J), 9));
            }
            arrayList.add(v6f.E(null));
            v6f i2 = v6f.i(10, fj6.M0(2131752775, null));
            i2.N(this.w);
            arrayList.add(i2);
            arrayList.add(v6f.E(fj6.M0(2131752774, null)));
            arrayList.add(v6f.v(fj6.M0(2131752631, null)));
            v6f y4 = v6f.y(6, fj6.M0(2131752724, null));
            y4.N(this.s);
            arrayList.add(y4);
            v6f y5 = v6f.y(7, fj6.M0(2131752719, null));
            y5.N(!this.s);
            arrayList.add(y5);
            arrayList.add(v6f.E(null));
            this.c.a(arrayList, f8fVar, true);
            arrayList.add(v6f.E(null));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final boolean j0() {
        l61 l61Var;
        if (this.e) {
            boolean z = this.r;
            ytb ytbVar = this.h;
            if (z == (ytbVar != null)) {
                if (z && ytbVar != null) {
                    if (ytbVar.recipients.exclude_selected == this.s && ((l61Var = this.c) == null || !l61Var.g())) {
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
        ib9 d = jb9.f(this.currentAccount).d("away");
        byte b = 2;
        if (this.r) {
            if (d == null) {
                oy0.H.a();
                View K1 = this.b.K1(2);
                int i = -this.f;
                this.f = i;
                nm.F3(i, K1, null);
                l8f l8fVar = this.b;
                l8fVar.E0(l8fVar.J1(2));
                return;
            }
            if (!this.c.k(this.b)) {
                return;
            }
        }
        this.a.b(true);
        l2d c2 = getMessagesController().c2(getUserConfig().e());
        upd updVar = new upd();
        if (this.r) {
            TL_account.TL_inputBusinessAwayMessage tL_inputBusinessAwayMessage = new TL_account.TL_inputBusinessAwayMessage();
            updVar.message = tL_inputBusinessAwayMessage;
            tL_inputBusinessAwayMessage.offline_only = this.w;
            tL_inputBusinessAwayMessage.shortcut_id = d.a;
            tL_inputBusinessAwayMessage.recipients = this.c.e();
            byte b2 = this.x;
            if (b2 == 0) {
                updVar.message.schedule = new aub();
            } else if (b2 == 1) {
                updVar.message.schedule = new cub();
            } else if (b2 == 2) {
                bub bubVar = new bub();
                bubVar.start_date = this.I;
                bubVar.end_date = this.J;
                updVar.message.schedule = bubVar;
            }
            if (c2 != null) {
                c2.flags2 |= 8;
                ytb ytbVar = new ytb();
                c2.business_away_message = ytbVar;
                ytbVar.offline_only = this.w;
                ytbVar.shortcut_id = d.a;
                ytbVar.recipients = this.c.f();
                c2.business_away_message.schedule = updVar.message.schedule;
            }
        } else if (c2 != null) {
            c2.flags2 &= -9;
            c2.business_away_message = null;
        }
        getConnectionsManager().sendRequest(updVar, new fg(this, b));
        getMessagesStorage().r2(c2, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l0() {
        l8f l8fVar;
        f8f f8fVar;
        if (this.e) {
            return;
        }
        l2d c2 = getMessagesController().c2(getUserConfig().e());
        if (c2 == null) {
            getMessagesController().r3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        ytb ytbVar = c2.business_away_message;
        this.h = ytbVar;
        this.d = c2.business_work_hours != null;
        this.r = ytbVar != null;
        this.s = ytbVar != null ? ytbVar.recipients.exclude_selected : true;
        this.w = ytbVar != null ? ytbVar.offline_only : true;
        l61 l61Var = this.c;
        if (l61Var != null) {
            l61Var.j(ytbVar == null ? null : ytbVar.recipients);
        }
        ytb ytbVar2 = this.h;
        if (ytbVar2 != null) {
            ztb ztbVar = ytbVar2.schedule;
            if (ztbVar instanceof bub) {
                this.n = (byte) 2;
                this.x = (byte) 2;
                bub bubVar = (bub) ztbVar;
                int i = bubVar.start_date;
                this.y = i;
                this.I = i;
                int i2 = bubVar.end_date;
                this.H = i2;
                this.J = i2;
                l8fVar = this.b;
                if (l8fVar != null && (f8fVar = l8fVar.j3) != null) {
                    f8fVar.O(true);
                }
                h0(true);
                this.e = true;
            }
        }
        this.I = getConnectionsManager().getCurrentTime();
        this.J = getConnectionsManager().getCurrentTime() + 86400;
        ytb ytbVar3 = this.h;
        if (ytbVar3 != null) {
            ztb ztbVar2 = ytbVar3.schedule;
            if (ztbVar2 instanceof aub) {
                this.n = (byte) 0;
                this.x = (byte) 0;
            } else if (ztbVar2 instanceof cub) {
                this.n = (byte) 1;
                this.x = (byte) 1;
            }
            l8fVar = this.b;
            if (l8fVar != null) {
                f8fVar.O(true);
            }
            h0(true);
            this.e = true;
        }
        this.n = (byte) 0;
        this.x = (byte) 0;
        l8fVar = this.b;
        if (l8fVar != null) {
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
            String M0 = fj6.M0(2131743250, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = fj6.M0(2131752763, null);
            alertDialog$Builder.j(fj6.M0(2131754169, null), new af0(this, (byte) 1));
            alertDialog$Builder.g(fj6.M0(2131747112, null), new af0(this, (byte) 2));
            showDialog(zeVar);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, ex7.H1);
        getNotificationCenter().b(this, ex7.G0);
        jb9.f(this.currentAccount).h();
        l0();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ex7.H1);
        getNotificationCenter().n(this, ex7.G0);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
