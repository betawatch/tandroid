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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class gt extends e implements qv7 {
    public int E;
    public int F;
    public int G;
    public int H;
    public final byte I;
    public boolean J;
    public final wo6 a;
    public ft b;
    public c64 c;
    public qb6 d;
    public gg9 e;
    public final HashSet f;
    public final ArrayList h;
    public boolean n;
    public boolean r;
    public boolean s;
    public ch2 w;
    public int x;
    public int y;

    /* JADX WARN: Multi-variable type inference failed */
    public gt(int i) {
        super(null);
        this.a = new wo6();
        this.f = new HashSet();
        this.h = new ArrayList();
        this.I = i;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(gyb.xi));
        hashSet.add(Integer.valueOf(gyb.Bi));
        hashSet.add(Integer.valueOf(gyb.Ai));
        hashSet.add(Integer.valueOf(gyb.v6));
        hashSet.add(Integer.valueOf(gyb.t6));
        hashSet.add(Integer.valueOf(gyb.A6));
        hashSet.add(Integer.valueOf(gyb.X6));
        hashSet.add(Integer.valueOf(gyb.c6));
        hashSet.add(Integer.valueOf(gyb.n8));
        hashSet.add(Integer.valueOf(gyb.u8));
        hashSet.add(Integer.valueOf(gyb.p8));
        hashSet.add(Integer.valueOf(gyb.m8));
        hashSet.add(Integer.valueOf(gyb.X5));
    }

    public final void c0() {
        if (this.J || this.r) {
            return;
        }
        byte b = 1;
        this.J = true;
        c64 c64Var = this.c;
        if (c64Var != null && !this.n) {
            c64Var.b();
        }
        ft ftVar = this.b;
        if (ftVar != null) {
            ftVar.f();
        }
        TLRPC.TL_messages_getArchivedStickers tL_messages_getArchivedStickers = new TLRPC.TL_messages_getArchivedStickers();
        ArrayList arrayList = this.h;
        tL_messages_getArchivedStickers.offset_id = arrayList.isEmpty() ? 0L : ((TLRPC.StickerSetCovered) o40.h(1, arrayList)).set.id;
        tL_messages_getArchivedStickers.limit = 15;
        byte b2 = this.I;
        tL_messages_getArchivedStickers.masks = b2 == 1;
        tL_messages_getArchivedStickers.emojis = b2 == 5;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_messages_getArchivedStickers, new tf(this, b)), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        eva evaVar = this.simpleActionBar;
        byte b = this.I;
        if (b == 0) {
            evaVar.setTitle(ki6.M0(2131754113, null));
        } else if (b == 5) {
            evaVar.setTitle(ki6.M0(2131754119, null));
        } else {
            evaVar.setTitle(ki6.M0(2131754118, null));
        }
        byte b2 = 2;
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, b2));
        this.b = new ft(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        c64 c64Var = new c64(context, null);
        this.c = c64Var;
        if (b == 0) {
            c64Var.setText(ki6.M0(2131754110, null));
        } else {
            c64Var.setText(ki6.M0(2131754115, null));
        }
        boolean z = this.J;
        c64 c64Var2 = this.c;
        if (z) {
            c64Var2.b();
        } else {
            c64Var2.c();
        }
        gg9 gg9Var = new gg9(context, null);
        this.e = gg9Var;
        gg9Var.setFocusable(true);
        this.e.setEmptyView(this.c);
        gg9 gg9Var2 = this.e;
        qb6 qb6Var = new qb6(1, false);
        this.d = qb6Var;
        gg9Var2.setLayoutManager(qb6Var);
        this.e.y1();
        this.e.setSectionsDrawBackground(true);
        frameLayout.addView(this.e, l3f.c(-1.0f, -1));
        frameLayout.addView(this.c, l3f.c(-1.0f, -1));
        this.e.setAdapter(this.b);
        this.e.setOnItemClickListener(new u(this, (byte) 4));
        this.e.setOnScrollListener(new y(this, b2));
        return this.fragmentView;
    }

    public final void d0(TLRPC.TL_messages_archivedStickers tL_messages_archivedStickers) {
        if (this.s) {
            this.w = new ch2(this, tL_messages_archivedStickers, (byte) 25);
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
        c64 c64Var = this.c;
        if (c64Var != null) {
            c64Var.c();
        }
        e0();
        ft ftVar = this.b;
        if (ftVar != null) {
            ftVar.f();
        }
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        gg9 gg9Var;
        dt dtVar;
        TLRPC.StickerSetCovered stickersSet;
        ArrayList arrayList;
        if (i != uv7.a1) {
            if (i != uv7.z0 || (gg9Var = this.e) == null) {
                return;
            }
            int childCount = gg9Var.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = this.e.getChildAt(i3);
                if ((childAt instanceof dt) && (stickersSet = (dtVar = (dt) childAt).getStickersSet()) != null) {
                    boolean D0 = sy6.d0(this.currentAccount).D0(stickersSet.set.id, true);
                    if (D0) {
                        this.a.l(stickersSet.set.id);
                        c59 c59Var = dtVar.f;
                        if (c59Var != null) {
                            c59Var.a(false, true);
                        }
                    }
                    dtVar.a(D0, true, false);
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
        e0();
        ft ftVar = this.b;
        if (ftVar != null) {
            ftVar.p(this.y, arrayList2.size());
        }
    }

    public final void e0() {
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
    public final gg9 getListViewForSimpleGlass() {
        return this.e;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new kzb(this.c, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.W6));
        c64 c64Var = this.c;
        int i = gyb.b6;
        arrayList.add(new kzb(c64Var, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i));
        arrayList.add(new kzb(this.e, 0, new Class[]{ph6.class}, new String[]{"progressBar"}, (Drawable[]) null, (jzb) null, i));
        arrayList.add(new kzb(this.e, 196608, new Class[]{dt.class}, new String[]{"addButton"}, (Drawable[]) null, (jzb) null, gyb.zi));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        c0();
        e0();
        uv7.f(this.currentAccount).b(this, uv7.a1);
        uv7.f(this.currentAccount).b(this, uv7.z0);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        uv7.f(this.currentAccount).n(this, uv7.a1);
        uv7.f(this.currentAccount).n(this, uv7.z0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        ft ftVar = this.b;
        if (ftVar != null) {
            ftVar.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            c64 c64Var = this.c;
            if (c64Var != null) {
                c64Var.setProgressBarColor(gyb.v0(null, gyb.b6, false));
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        this.s = false;
        ch2 ch2Var = this.w;
        if (ch2Var != null) {
            ch2Var.run();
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
