// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class dp5 extends e implements m28 {
    public cp5 a;
    public pn9 b;
    public v94 c;
    public long d;
    public boolean e;
    public TLRPC.TL_chatInviteExported f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(fqd.A6));
        hashSet.add(Integer.valueOf(fqd.v6));
        hashSet.add(Integer.valueOf(fqd.V6));
        hashSet.add(Integer.valueOf(fqd.X6));
        hashSet.add(Integer.valueOf(fqd.c6));
        hashSet.add(Integer.valueOf(fqd.n8));
        hashSet.add(Integer.valueOf(fqd.u8));
        hashSet.add(Integer.valueOf(fqd.p8));
        hashSet.add(Integer.valueOf(fqd.m8));
        hashSet.add(Integer.valueOf(fqd.X5));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(oo6.M0(2131748791, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new rk2(this, (byte) 26));
        this.a = new cp5(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        v94 v94Var = new v94(context, null);
        this.c = v94Var;
        v94Var.b();
        pn9 pn9Var = new pn9(context, null);
        this.b = pn9Var;
        pn9Var.z1();
        this.b.setSectionsDrawBackground(true);
        this.b.setLayoutManager(new vh6(1, false));
        this.b.setEmptyView(this.c);
        this.b.setVerticalScrollBarEnabled(false);
        frameLayout.addView(this.b, hyg.e(-1, -1, 51));
        frameLayout.addView(this.c, hyg.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new to4(this, (byte) 5));
        return this.fragmentView;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        long j = this.d;
        if (i == q28.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            int intValue = ((Integer) objArr[1]).intValue();
            if (chatFull.id == j && intValue == this.classGuid) {
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) getMessagesController().r.f(j);
                this.f = tL_chatInviteExported;
                if (tL_chatInviteExported == null) {
                    h0(false);
                    return;
                }
                this.e = false;
                cp5 cp5Var = this.a;
                if (cp5Var != null) {
                    cp5Var.f();
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final pn9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jrd(this.c, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.b6));
        return arrayList;
    }

    public final void h0(boolean z) {
        this.e = true;
        u3d u3dVar = new u3d();
        u3dVar.peer = getMessagesController().n1(-this.d);
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(u3dVar, new ob1((byte) 5, this, z)), this.classGuid);
        cp5 cp5Var = this.a;
        if (cp5Var != null) {
            cp5Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        q28.f(this.currentAccount).b(this, q28.V);
        getMessagesController().j3(this.classGuid, this.d, true);
        this.e = true;
        this.h = true;
        this.n = 2;
        this.r = 3;
        this.s = 4;
        this.x = 6;
        this.w = 5;
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        q28.f(this.currentAccount).n(this, q28.V);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        cp5 cp5Var = this.a;
        if (cp5Var != null) {
            cp5Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            v94 v94Var = this.c;
            if (v94Var != null) {
                v94Var.setProgressBarColor(fqd.v0(null, fqd.b6, false));
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
