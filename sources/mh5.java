// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class mh5 extends e implements m28 {
    public r3b a;
    public qce b;
    public n71 c;
    public final int[] d;
    public final String[] e;
    public boolean f;
    public int h;
    public p0c n;
    public boolean r;
    public boolean s;
    public int w;

    public mh5() {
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
            this.e[i] = oo6.G(iArr2[i], "DaysSchedule", new Object[0]);
            i++;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(oo6.M0(2131752718, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new rk2(this, (byte) 23));
        this.a = this.simpleActionBar.D(1, oo6.M0(2131745508, null), null, null);
        h0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        n71 n71Var = new n71(this, new kb5(this, (byte) 7));
        this.c = n71Var;
        n71Var.n = true;
        p0c p0cVar = this.n;
        n71Var.j(p0cVar == null ? null : p0cVar.recipients);
        qce qceVar = new qce(this, new i35((Object) this, (byte) 9), new lh5(this, (byte) 2), null);
        this.b = qceVar;
        qceVar.z1();
        this.b.setSectionsDrawBackground(true);
        qce qceVar2 = this.b;
        qceVar2.j3.r = false;
        frameLayout.addView(qceVar2, hyg.c(-1.0f, -1));
        l0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        kce kceVar;
        if (i != q28.H1) {
            if (i == q28.G0) {
                l0();
            }
        } else {
            qce qceVar = this.b;
            if (qceVar != null && (kceVar = qceVar.j3) != null) {
                kceVar.O(true);
            }
            h0(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final pn9 getListViewForSimpleGlass() {
        return this.b;
    }

    public final void h0(boolean z) {
        if (this.a == null) {
            return;
        }
        this.a.a(j0(), z);
    }

    public final void i0(ArrayList arrayList, kce kceVar) {
        String M0 = oo6.M0(2131752718, null);
        String M02 = oo6.M0(2131752716, null);
        zae zaeVar = new zae(2);
        zaeVar.m = M0;
        zaeVar.p = M02;
        zaeVar.n = "RestrictedEmoji";
        zaeVar.o = "👋";
        arrayList.add(zaeVar);
        zae i = zae.i(1, oo6.M0(2131752712, null));
        i.N(this.r);
        arrayList.add(i);
        arrayList.add(zae.E(null));
        if (this.r) {
            ph9 d = qh9.f(this.currentAccount).d("hello");
            if (d != null) {
                zae zaeVar2 = new zae(17);
                zaeVar2.H = d;
                arrayList.add(zaeVar2);
            } else {
                zae c = zae.c(2, R.drawable.msg2_chats_add, oo6.M0(2131752717, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(zae.E(null));
            arrayList.add(zae.v(oo6.M0(2131752631, null)));
            zae y = zae.y(3, oo6.M0(2131752724, null));
            y.N(this.s);
            arrayList.add(y);
            zae y2 = zae.y(4, oo6.M0(2131752719, null));
            y2.N(!this.s);
            arrayList.add(y2);
            arrayList.add(zae.E(null));
            this.c.a(arrayList, kceVar, true);
            arrayList.add(zae.E(oo6.M0(2131752713, null)));
            arrayList.add(zae.v(oo6.M0(2131752715, null)));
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
            dq3 dq3Var = new dq3(this, (byte) 16);
            zae zaeVar3 = new zae(14);
            zaeVar3.q = this.e;
            zaeVar3.A = i2;
            zaeVar3.D = dq3Var;
            zaeVar3.C = -1L;
            arrayList.add(zaeVar3);
            arrayList.add(zae.E(oo6.M0(2131752714, null)));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final boolean j0() {
        n71 n71Var;
        if (this.f) {
            boolean z = this.r;
            p0c p0cVar = this.n;
            if (z != (p0cVar != null) || (z && p0cVar != null && (p0cVar.no_activity_days != this.w || p0cVar.recipients.exclude_selected != this.s || ((n71Var = this.c) != null && n71Var.g())))) {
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
        ph9 d = qh9.f(this.currentAccount).d("hello");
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
        ntc ntcVar = new ntc();
        if (this.r) {
            o2c o2cVar = new o2c();
            ntcVar.message = o2cVar;
            o2cVar.shortcut_id = d.a;
            o2cVar.recipients = this.c.e();
            ntcVar.message.no_activity_days = this.w;
            if (c2 != null) {
                c2.flags2 |= 4;
                p0c p0cVar = new p0c();
                c2.business_greeting_message = p0cVar;
                p0cVar.shortcut_id = d.a;
                p0cVar.recipients = this.c.f();
                c2.business_greeting_message.no_activity_days = this.w;
            }
        } else if (c2 != null) {
            c2.flags2 &= -5;
            c2.business_greeting_message = null;
        }
        getConnectionsManager().sendRequest(ntcVar, new sg(this, (byte) 29));
        getMessagesStorage().q2(c2, false);
    }

    public final void l0() {
        kce kceVar;
        if (this.f) {
            return;
        }
        TLRPC.UserFull c2 = getMessagesController().c2(getUserConfig().e());
        if (c2 == null) {
            getMessagesController().t3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        p0c p0cVar = c2.business_greeting_message;
        this.n = p0cVar;
        this.r = p0cVar != null;
        this.w = p0cVar != null ? p0cVar.no_activity_days : 7;
        this.s = p0cVar != null ? p0cVar.recipients.exclude_selected : true;
        n71 n71Var = this.c;
        if (n71Var != null) {
            n71Var.j(p0cVar == null ? null : p0cVar.recipients);
        }
        qce qceVar = this.b;
        if (qceVar != null && (kceVar = qceVar.j3) != null) {
            kceVar.O(true);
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
            String M0 = oo6.M0(2131743284, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            dfVar.X = oo6.M0(2131752711, null);
            alertDialog$Builder.j(oo6.M0(2131754169, null), new lh5(this, b));
            alertDialog$Builder.g(oo6.M0(2131747145, null), new lh5(this, (byte) 1));
            showDialog(dfVar);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, q28.H1);
        getNotificationCenter().b(this, q28.G0);
        qh9.f(this.currentAccount).h();
        l0();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, q28.H1);
        getNotificationCenter().n(this, q28.G0);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
