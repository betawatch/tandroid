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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class us extends e implements nt7 {
    public int E;
    public int F;
    public int G;
    public int H;
    public final byte I;
    public boolean J;
    public final lm6 a;
    public ts b;
    public f54 c;
    public g96 d;
    public td9 e;
    public final HashSet f;
    public final ArrayList h;
    public boolean n;
    public boolean r;
    public boolean s;
    public lg2 w;
    public int x;
    public int y;

    /* JADX WARN: Multi-variable type inference failed */
    public us(int i) {
        super(null);
        this.a = new lm6();
        this.f = new HashSet();
        this.h = new ArrayList();
        this.I = i;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(lvb.Fi));
        hashSet.add(Integer.valueOf(lvb.Ji));
        hashSet.add(Integer.valueOf(lvb.Ii));
        hashSet.add(Integer.valueOf(lvb.B6));
        hashSet.add(Integer.valueOf(lvb.z6));
        hashSet.add(Integer.valueOf(lvb.G6));
        hashSet.add(Integer.valueOf(lvb.d7));
        hashSet.add(Integer.valueOf(lvb.i6));
        hashSet.add(Integer.valueOf(lvb.t8));
        hashSet.add(Integer.valueOf(lvb.A8));
        hashSet.add(Integer.valueOf(lvb.v8));
        hashSet.add(Integer.valueOf(lvb.s8));
        hashSet.add(Integer.valueOf(lvb.d6));
    }

    public final void b0() {
        if (this.J || this.r) {
            return;
        }
        byte b = 1;
        this.J = true;
        f54 f54Var = this.c;
        if (f54Var != null && !this.n) {
            f54Var.b();
        }
        ts tsVar = this.b;
        if (tsVar != null) {
            tsVar.f();
        }
        TLRPC.TL_messages_getArchivedStickers tL_messages_getArchivedStickers = new TLRPC.TL_messages_getArchivedStickers();
        ArrayList arrayList = this.h;
        tL_messages_getArchivedStickers.offset_id = arrayList.isEmpty() ? 0L : ((TLRPC.StickerSetCovered) a10.g(1, arrayList)).set.id;
        tL_messages_getArchivedStickers.limit = 15;
        byte b2 = this.I;
        tL_messages_getArchivedStickers.masks = b2 == 1;
        tL_messages_getArchivedStickers.emojis = b2 == 5;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_messages_getArchivedStickers, new gf(this, b)), this.classGuid);
    }

    public final void c0(TLRPC.TL_messages_archivedStickers tL_messages_archivedStickers) {
        if (this.s) {
            this.w = new lg2(this, tL_messages_archivedStickers, (byte) 24);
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
        f54 f54Var = this.c;
        if (f54Var != null) {
            f54Var.c();
        }
        d0();
        ts tsVar = this.b;
        if (tsVar != null) {
            tsVar.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        nsa nsaVar = this.simpleActionBar;
        byte b = this.I;
        if (b == 0) {
            nsaVar.setTitle(ag6.M0(2131754113, null));
        } else if (b == 5) {
            nsaVar.setTitle(ag6.M0(2131754119, null));
        } else {
            nsaVar.setTitle(ag6.M0(2131754118, null));
        }
        byte b2 = 2;
        this.simpleActionBar.setActionBarMenuOnItemClick(new s8(this, b2));
        this.b = new ts(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        f54 f54Var = new f54(context, null);
        this.c = f54Var;
        if (b == 0) {
            f54Var.setText(ag6.M0(2131754110, null));
        } else {
            f54Var.setText(ag6.M0(2131754115, null));
        }
        boolean z = this.J;
        f54 f54Var2 = this.c;
        if (z) {
            f54Var2.b();
        } else {
            f54Var2.c();
        }
        td9 td9Var = new td9(context, null);
        this.e = td9Var;
        td9Var.setFocusable(true);
        this.e.setEmptyView(this.c);
        td9 td9Var2 = this.e;
        g96 g96Var = new g96(1, false);
        this.d = g96Var;
        td9Var2.setLayoutManager(g96Var);
        this.e.x1();
        this.e.setSectionsDrawBackground(true);
        frameLayout.addView(this.e, j0f.c(-1.0f, -1));
        frameLayout.addView(this.c, j0f.c(-1.0f, -1));
        this.e.setAdapter(this.b);
        this.e.setOnItemClickListener(new u(this, (byte) 4));
        this.e.setOnScrollListener(new y(this, b2));
        return this.fragmentView;
    }

    public final void d0() {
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

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        td9 td9Var;
        rs rsVar;
        TLRPC.StickerSetCovered stickersSet;
        ArrayList arrayList;
        if (i != rt7.a1) {
            if (i != rt7.z0 || (td9Var = this.e) == null) {
                return;
            }
            int childCount = td9Var.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = this.e.getChildAt(i3);
                if ((childAt instanceof rs) && (stickersSet = (rsVar = (rs) childAt).getStickersSet()) != null) {
                    boolean D0 = sw6.d0(this.currentAccount).D0(stickersSet.set.id, true);
                    if (D0) {
                        this.a.l(stickersSet.set.id);
                        l29 l29Var = rsVar.f;
                        if (l29Var != null) {
                            l29Var.a(false, true);
                        }
                    }
                    rsVar.a(D0, true, false);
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
        d0();
        ts tsVar = this.b;
        if (tsVar != null) {
            tsVar.p(this.y, arrayList2.size());
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final td9 getListViewForSimpleGlass() {
        return this.e;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new lwb(this.c, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.c7));
        f54 f54Var = this.c;
        int i = lvb.h6;
        arrayList.add(new lwb(f54Var, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i));
        arrayList.add(new lwb(this.e, 0, new Class[]{ff6.class}, new String[]{"progressBar"}, (Drawable[]) null, (kwb) null, i));
        arrayList.add(new lwb(this.e, 196608, new Class[]{rs.class}, new String[]{"addButton"}, (Drawable[]) null, (kwb) null, lvb.Hi));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        b0();
        d0();
        rt7.f(this.currentAccount).b(this, rt7.a1);
        rt7.f(this.currentAccount).b(this, rt7.z0);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        rt7.f(this.currentAccount).n(this, rt7.a1);
        rt7.f(this.currentAccount).n(this, rt7.z0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        ts tsVar = this.b;
        if (tsVar != null) {
            tsVar.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            f54 f54Var = this.c;
            if (f54Var != null) {
                f54Var.setProgressBarColor(lvb.w0(null, lvb.h6, false));
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        this.s = false;
        lg2 lg2Var = this.w;
        if (lg2Var != null) {
            lg2Var.run();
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
