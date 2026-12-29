// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class md5 extends e implements ax7 {
    public jva a;
    public l8f b;
    public l61 c;
    public final int[] d;
    public final String[] e;
    public boolean f;
    public int h;
    public fub n;
    public boolean r;
    public boolean s;
    public int w;

    public md5() {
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
            this.e[i] = fj6.G(iArr2[i], "DaysSchedule", new Object[0]);
            i++;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(fj6.M0(2131752718, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new gi2(this, (byte) 23));
        this.a = this.simpleActionBar.D(1, fj6.M0(2131745475, null), null, null);
        h0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        byte b = 9;
        l61 l61Var = new l61(this, new s45(this, (byte) 9));
        this.c = l61Var;
        l61Var.n = true;
        fub fubVar = this.n;
        l61Var.j(fubVar == null ? null : fubVar.recipients);
        l8f l8fVar = new l8f(this, new jz4(this, b), new ld5(this, (byte) 2), null);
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
        String M0 = fj6.M0(2131752718, null);
        String M02 = fj6.M0(2131752716, null);
        v6f v6fVar = new v6f(2);
        v6fVar.m = M0;
        v6fVar.p = M02;
        v6fVar.n = "RestrictedEmoji";
        v6fVar.o = "👋";
        arrayList.add(v6fVar);
        v6f i = v6f.i(1, fj6.M0(2131752712, null));
        i.N(this.r);
        arrayList.add(i);
        arrayList.add(v6f.E(null));
        if (this.r) {
            ib9 d = jb9.f(this.currentAccount).d("hello");
            if (d != null) {
                v6f v6fVar2 = new v6f(17);
                v6fVar2.H = d;
                arrayList.add(v6fVar2);
            } else {
                v6f c = v6f.c(2, R.drawable.msg2_chats_add, fj6.M0(2131752717, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(v6f.E(null));
            arrayList.add(v6f.v(fj6.M0(2131752631, null)));
            v6f y = v6f.y(3, fj6.M0(2131752724, null));
            y.N(this.s);
            arrayList.add(y);
            v6f y2 = v6f.y(4, fj6.M0(2131752719, null));
            y2.N(!this.s);
            arrayList.add(y2);
            arrayList.add(v6f.E(null));
            this.c.a(arrayList, f8fVar, true);
            arrayList.add(v6f.E(fj6.M0(2131752713, null)));
            arrayList.add(v6f.v(fj6.M0(2131752715, null)));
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
            fn3 fn3Var = new fn3(this, (byte) 16);
            v6f v6fVar3 = new v6f(14);
            v6fVar3.q = this.e;
            v6fVar3.A = i2;
            v6fVar3.D = fn3Var;
            v6fVar3.C = -1L;
            arrayList.add(v6fVar3);
            arrayList.add(v6f.E(fj6.M0(2131752714, null)));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final boolean j0() {
        l61 l61Var;
        if (this.f) {
            boolean z = this.r;
            fub fubVar = this.n;
            if (z != (fubVar != null) || (z && fubVar != null && (fubVar.no_activity_days != this.w || fubVar.recipients.exclude_selected != this.s || ((l61Var = this.c) != null && l61Var.g())))) {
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
        ib9 d = jb9.f(this.currentAccount).d("hello");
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
        l2d c2 = getMessagesController().c2(getUserConfig().e());
        vpd vpdVar = new vpd();
        if (this.r) {
            v4c v4cVar = new v4c();
            vpdVar.message = v4cVar;
            v4cVar.shortcut_id = d.a;
            v4cVar.recipients = this.c.e();
            vpdVar.message.no_activity_days = this.w;
            if (c2 != null) {
                c2.flags2 |= 4;
                fub fubVar = new fub();
                c2.business_greeting_message = fubVar;
                fubVar.shortcut_id = d.a;
                fubVar.recipients = this.c.f();
                c2.business_greeting_message.no_activity_days = this.w;
            }
        } else if (c2 != null) {
            c2.flags2 &= -5;
            c2.business_greeting_message = null;
        }
        getConnectionsManager().sendRequest(vpdVar, new fg(this, (byte) 28));
        getMessagesStorage().r2(c2, false);
    }

    public final void l0() {
        f8f f8fVar;
        if (this.f) {
            return;
        }
        l2d c2 = getMessagesController().c2(getUserConfig().e());
        if (c2 == null) {
            getMessagesController().r3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        fub fubVar = c2.business_greeting_message;
        this.n = fubVar;
        this.r = fubVar != null;
        this.w = fubVar != null ? fubVar.no_activity_days : 7;
        this.s = fubVar != null ? fubVar.recipients.exclude_selected : true;
        l61 l61Var = this.c;
        if (l61Var != null) {
            l61Var.j(fubVar == null ? null : fubVar.recipients);
        }
        l8f l8fVar = this.b;
        if (l8fVar != null && (f8fVar = l8fVar.j3) != null) {
            f8fVar.O(true);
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
            String M0 = fj6.M0(2131743250, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = fj6.M0(2131752711, null);
            alertDialog$Builder.j(fj6.M0(2131754169, null), new ld5(this, b));
            alertDialog$Builder.g(fj6.M0(2131747112, null), new ld5(this, (byte) 1));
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
