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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ht extends e implements kp7 {
    public int E;
    public int F;
    public int G;
    public int H;
    public final byte I;
    public boolean J;
    public final zj6 a;
    public gt b;
    public g44 c;
    public v66 d;
    public u99 e;
    public final HashSet f;
    public final ArrayList h;
    public boolean n;
    public boolean r;
    public boolean s;
    public bg2 w;
    public int x;
    public int y;

    /* JADX WARN: Multi-variable type inference failed */
    public ht(int i) {
        super(null);
        this.a = new zj6();
        this.f = new HashSet();
        this.h = new ArrayList();
        this.I = i;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(brb.Fi));
        hashSet.add(Integer.valueOf(brb.Ji));
        hashSet.add(Integer.valueOf(brb.Ii));
        hashSet.add(Integer.valueOf(brb.B6));
        hashSet.add(Integer.valueOf(brb.z6));
        hashSet.add(Integer.valueOf(brb.G6));
        hashSet.add(Integer.valueOf(brb.d7));
        hashSet.add(Integer.valueOf(brb.i6));
        hashSet.add(Integer.valueOf(brb.t8));
        hashSet.add(Integer.valueOf(brb.A8));
        hashSet.add(Integer.valueOf(brb.v8));
        hashSet.add(Integer.valueOf(brb.s8));
        hashSet.add(Integer.valueOf(brb.d6));
    }

    public final void b0() {
        if (this.J || this.r) {
            return;
        }
        byte b = 1;
        this.J = true;
        g44 g44Var = this.c;
        if (g44Var != null && !this.n) {
            g44Var.b();
        }
        gt gtVar = this.b;
        if (gtVar != null) {
            gtVar.f();
        }
        TLRPC.TL_messages_getArchivedStickers tL_messages_getArchivedStickers = new TLRPC.TL_messages_getArchivedStickers();
        ArrayList arrayList = this.h;
        tL_messages_getArchivedStickers.offset_id = arrayList.isEmpty() ? 0L : ((TLRPC.StickerSetCovered) b10.g(1, arrayList)).set.id;
        tL_messages_getArchivedStickers.limit = 15;
        byte b2 = this.I;
        tL_messages_getArchivedStickers.masks = b2 == 1;
        tL_messages_getArchivedStickers.emojis = b2 == 5;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_messages_getArchivedStickers, new zf(this, b)), this.classGuid);
    }

    public final void c0(TLRPC.TL_messages_archivedStickers tL_messages_archivedStickers) {
        if (this.s) {
            this.w = new bg2(this, tL_messages_archivedStickers, (byte) 25);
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
        g44 g44Var = this.c;
        if (g44Var != null) {
            g44Var.c();
        }
        d0();
        gt gtVar = this.b;
        if (gtVar != null) {
            gtVar.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        eoa eoaVar = this.simpleActionBar;
        byte b = 5;
        byte b2 = this.I;
        if (b2 == 0) {
            eoaVar.setTitle(nd6.M0(2131754089, null));
        } else if (b2 == 5) {
            eoaVar.setTitle(nd6.M0(2131754095, null));
        } else {
            eoaVar.setTitle(nd6.M0(2131754094, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 2));
        this.b = new gt(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        g44 g44Var = new g44(context, null);
        this.c = g44Var;
        if (b2 == 0) {
            g44Var.setText(nd6.M0(2131754086, null));
        } else {
            g44Var.setText(nd6.M0(2131754091, null));
        }
        boolean z = this.J;
        g44 g44Var2 = this.c;
        if (z) {
            g44Var2.b();
        } else {
            g44Var2.c();
        }
        u99 u99Var = new u99(context, null);
        this.e = u99Var;
        u99Var.setFocusable(true);
        this.e.setEmptyView(this.c);
        u99 u99Var2 = this.e;
        v66 v66Var = new v66(1, false);
        this.d = v66Var;
        u99Var2.setLayoutManager(v66Var);
        this.e.t1();
        this.e.setSectionsDrawBackground(true);
        frameLayout.addView(this.e, dve.c(-1.0f, -1));
        frameLayout.addView(this.c, dve.c(-1.0f, -1));
        this.e.setAdapter(this.b);
        this.e.setOnItemClickListener(new u(this, b));
        this.e.setOnScrollListener(new y(this, (byte) 3));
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

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        u99 u99Var;
        et etVar;
        TLRPC.StickerSetCovered stickersSet;
        ArrayList arrayList;
        if (i != op7.Y0) {
            if (i != op7.x0 || (u99Var = this.e) == null) {
                return;
            }
            int childCount = u99Var.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = this.e.getChildAt(i3);
                if ((childAt instanceof et) && (stickersSet = (etVar = (et) childAt).getStickersSet()) != null) {
                    boolean D0 = iu6.d0(this.currentAccount).D0(stickersSet.set.id, true);
                    if (D0) {
                        this.a.l(stickersSet.set.id);
                        jy8 jy8Var = etVar.f;
                        if (jy8Var != null) {
                            jy8Var.a(false, true);
                        }
                    }
                    etVar.a(D0, true, false);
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
        gt gtVar = this.b;
        if (gtVar != null) {
            gtVar.p(this.y, arrayList2.size());
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final u99 getListViewForSimpleGlass() {
        return this.e;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new csb(this.c, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.c7));
        g44 g44Var = this.c;
        int i = brb.h6;
        arrayList.add(new csb(g44Var, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i));
        arrayList.add(new csb(this.e, 0, new Class[]{tc6.class}, new String[]{"progressBar"}, (Drawable[]) null, (bsb) null, i));
        arrayList.add(new csb(this.e, 196608, new Class[]{et.class}, new String[]{"addButton"}, (Drawable[]) null, (bsb) null, brb.Hi));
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
        op7.f(this.currentAccount).b(this, op7.Y0);
        op7.f(this.currentAccount).b(this, op7.x0);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        op7.f(this.currentAccount).n(this, op7.Y0);
        op7.f(this.currentAccount).n(this, op7.x0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        gt gtVar = this.b;
        if (gtVar != null) {
            gtVar.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            g44 g44Var = this.c;
            if (g44Var != null) {
                g44Var.setProgressBarColor(brb.w0(null, brb.h6, false));
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        this.s = false;
        bg2 bg2Var = this.w;
        if (bg2Var != null) {
            bg2Var.run();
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
