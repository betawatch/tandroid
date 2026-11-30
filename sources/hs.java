// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class hs extends e implements ap7 {
    public int E;
    public int F;
    public int G;
    public int H;
    public final byte I;
    public boolean J;
    public final ej6 a;
    public gs b;
    public k34 c;
    public a66 d;
    public l99 e;
    public final HashSet f;
    public final ArrayList h;
    public boolean n;
    public boolean r;
    public boolean s;
    public ef2 w;
    public int x;
    public int y;

    /* JADX WARN: Multi-variable type inference failed */
    public hs(int i) {
        super(null);
        this.a = new ej6();
        this.f = new HashSet();
        this.h = new ArrayList();
        this.I = i;
    }

    public final void Z() {
        if (this.J || this.r) {
            return;
        }
        byte b = 1;
        this.J = true;
        k34 k34Var = this.c;
        if (k34Var != null && !this.n) {
            k34Var.b();
        }
        gs gsVar = this.b;
        if (gsVar != null) {
            gsVar.f();
        }
        TLRPC.TL_messages_getArchivedStickers tL_messages_getArchivedStickers = new TLRPC.TL_messages_getArchivedStickers();
        ArrayList arrayList = this.h;
        tL_messages_getArchivedStickers.offset_id = arrayList.isEmpty() ? 0L : ((TLRPC.StickerSetCovered) b00.g(1, arrayList)).set.id;
        tL_messages_getArchivedStickers.limit = 15;
        byte b2 = this.I;
        tL_messages_getArchivedStickers.masks = b2 == 1;
        tL_messages_getArchivedStickers.emojis = b2 == 5;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_messages_getArchivedStickers, new xe(this, b)), this.classGuid);
    }

    public final void a0(TLRPC.TL_messages_archivedStickers tL_messages_archivedStickers) {
        if (this.s) {
            this.w = new ef2(this, tL_messages_archivedStickers, (byte) 24);
            return;
        }
        ArrayList<TLRPC.StickerSetCovered> arrayList = tL_messages_archivedStickers.sets;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            TLRPC.StickerSetCovered stickerSetCovered = arrayList.get(i2);
            i2++;
            TLRPC.StickerSetCovered stickerSetCovered2 = stickerSetCovered;
            Long valueOf = Long.valueOf(stickerSetCovered2.set.id);
            HashSet hashSet = this.f;
            if (!hashSet.contains(valueOf)) {
                hashSet.add(Long.valueOf(stickerSetCovered2.set.id));
                this.h.add(stickerSetCovered2);
                i++;
            }
        }
        this.r = i <= 0;
        this.J = false;
        this.n = true;
        k34 k34Var = this.c;
        if (k34Var != null) {
            k34Var.c();
        }
        b0();
        gs gsVar = this.b;
        if (gsVar != null) {
            gsVar.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(pqb.Fi));
        hashSet.add(Integer.valueOf(pqb.Ji));
        hashSet.add(Integer.valueOf(pqb.Ii));
        hashSet.add(Integer.valueOf(pqb.B6));
        hashSet.add(Integer.valueOf(pqb.z6));
        hashSet.add(Integer.valueOf(pqb.G6));
        hashSet.add(Integer.valueOf(pqb.d7));
        hashSet.add(Integer.valueOf(pqb.i6));
        hashSet.add(Integer.valueOf(pqb.t8));
        hashSet.add(Integer.valueOf(pqb.A8));
        hashSet.add(Integer.valueOf(pqb.v8));
        hashSet.add(Integer.valueOf(pqb.s8));
        hashSet.add(Integer.valueOf(pqb.d6));
    }

    public final void b0() {
        int i;
        this.H = 0;
        ArrayList arrayList = this.h;
        if (arrayList.isEmpty()) {
            this.x = -1;
            this.y = -1;
            this.E = -1;
            this.F = -1;
            this.G = -1;
            return;
        }
        byte b = this.I;
        if (b == 0 || b == 5) {
            i = this.H;
            this.H = i + 1;
        } else {
            i = -1;
        }
        this.x = i;
        int i2 = this.H;
        this.y = i2;
        this.E = arrayList.size() + i2;
        int size = arrayList.size() + this.H;
        this.H = size;
        if (this.r) {
            this.H = size + 1;
            this.G = size;
            this.F = -1;
        } else {
            this.H = size + 1;
            this.F = size;
            this.G = -1;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        vna vnaVar = this.simpleActionBar;
        byte b = this.I;
        if (b == 0) {
            vnaVar.setTitle(sc6.M0(2131754113, null));
        } else if (b == 5) {
            vnaVar.setTitle(sc6.M0(2131754119, null));
        } else {
            vnaVar.setTitle(sc6.M0(2131754118, null));
        }
        byte b2 = 2;
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, b2));
        this.b = new gs(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        k34 k34Var = new k34(context, null);
        this.c = k34Var;
        if (b == 0) {
            k34Var.setText(sc6.M0(2131754110, null));
        } else {
            k34Var.setText(sc6.M0(2131754115, null));
        }
        boolean z = this.J;
        k34 k34Var2 = this.c;
        if (z) {
            k34Var2.b();
        } else {
            k34Var2.c();
        }
        l99 l99Var = new l99(context, null);
        this.e = l99Var;
        l99Var.setFocusable(true);
        this.e.setEmptyView(this.c);
        l99 l99Var2 = this.e;
        a66 a66Var = new a66(1, false);
        this.d = a66Var;
        l99Var2.setLayoutManager(a66Var);
        this.e.u1();
        this.e.setSectionsDrawBackground(true);
        frameLayout.addView(this.e, que.c(-1.0f, -1));
        frameLayout.addView(this.c, que.c(-1.0f, -1));
        this.e.setAdapter(this.b);
        this.e.setOnItemClickListener(new u(this, (byte) 4));
        this.e.setOnScrollListener(new y(this, b2));
        return this.fragmentView;
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        l99 l99Var;
        es esVar;
        TLRPC.StickerSetCovered stickersSet;
        ArrayList arrayList;
        if (i != ep7.Y0) {
            if (i != ep7.x0 || (l99Var = this.e) == null) {
                return;
            }
            int childCount = l99Var.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = this.e.getChildAt(i3);
                if ((childAt instanceof es) && (stickersSet = (esVar = (es) childAt).getStickersSet()) != null) {
                    boolean D0 = ot6.d0(this.currentAccount).D0(stickersSet.set.id, true);
                    if (D0) {
                        this.a.l(stickersSet.set.id);
                        ay8 ay8Var = esVar.f;
                        if (ay8Var != null) {
                            ay8Var.a(false, true);
                        }
                    }
                    esVar.a(D0, true, false);
                }
            }
            return;
        }
        ArrayList arrayList2 = new ArrayList((List) objArr[0]);
        int size = arrayList2.size() - 1;
        while (true) {
            arrayList = this.h;
            if (size < 0) {
                break;
            }
            int size2 = arrayList.size();
            int i4 = 0;
            while (true) {
                if (i4 >= size2) {
                    break;
                }
                if (((TLRPC.StickerSetCovered) arrayList.get(i4)).set.id == ((TLRPC.StickerSetCovered) arrayList2.get(size)).set.id) {
                    arrayList2.remove(size);
                    break;
                }
                i4++;
            }
            size--;
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        arrayList.addAll(0, arrayList2);
        b0();
        gs gsVar = this.b;
        if (gsVar != null) {
            gsVar.p(this.y, arrayList2.size());
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final l99 getListViewForSimpleGlass() {
        return this.e;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new prb(this.c, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.c7));
        k34 k34Var = this.c;
        int i = pqb.h6;
        arrayList.add(new prb(k34Var, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i));
        arrayList.add(new prb(this.e, 0, new Class[]{yb6.class}, new String[]{"progressBar"}, (Drawable[]) null, (orb) null, i));
        arrayList.add(new prb(this.e, 196608, new Class[]{es.class}, new String[]{"addButton"}, (Drawable[]) null, (orb) null, pqb.Hi));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        Z();
        b0();
        ep7.f(this.currentAccount).b(this, ep7.Y0);
        ep7.f(this.currentAccount).b(this, ep7.x0);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ep7.f(this.currentAccount).n(this, ep7.Y0);
        ep7.f(this.currentAccount).n(this, ep7.x0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        gs gsVar = this.b;
        if (gsVar != null) {
            gsVar.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            k34 k34Var = this.c;
            if (k34Var != null) {
                k34Var.setProgressBarColor(pqb.w0(null, pqb.h6, false));
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        this.s = false;
        ef2 ef2Var = this.w;
        if (ef2Var != null) {
            ef2Var.run();
            this.w = null;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        this.s = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
