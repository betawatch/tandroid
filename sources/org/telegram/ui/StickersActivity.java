package org.telegram.ui;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.util.LongSparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_reorderStickerSets;
import org.telegram.tlgen.TLMethod_messages_toggleStickerSets;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public class StickersActivity extends org.telegram.ui.ActionBar.e implements tw7 {
    public pmc a;
    private int archivedRow;
    public wh2 b;
    public pic c;
    public ArrayList d;
    private int dynamicPackOrder;
    public ArrayList e;
    public final ArrayList f;
    private int featuredRow;
    public kxa h;
    private int largeEmojiRow;
    public int n;
    public boolean r;
    public final byte s;
    private int suggestRow;
    public ArrayList w;
    public final HashSet x;
    public final tfb y;

    /* JADX WARN: Multi-variable type inference failed */
    public StickersActivity(int i, ArrayList arrayList) {
        super(null);
        this.f = new ArrayList();
        this.x = new HashSet();
        this.y = new tfb(this, (byte) 0);
        this.s = i;
        this.w = arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(p0c.Di));
        hashSet.add(Integer.valueOf(p0c.Ei));
        hashSet.add(Integer.valueOf(p0c.t6));
        hashSet.add(Integer.valueOf(p0c.A6));
        hashSet.add(Integer.valueOf(p0c.C6));
        hashSet.add(Integer.valueOf(p0c.D6));
        hashSet.add(Integer.valueOf(p0c.v6));
        hashSet.add(Integer.valueOf(p0c.X6));
        hashSet.add(Integer.valueOf(p0c.c6));
        hashSet.add(Integer.valueOf(p0c.t8));
        hashSet.add(Integer.valueOf(p0c.s8));
        hashSet.add(Integer.valueOf(p0c.n8));
        hashSet.add(Integer.valueOf(p0c.u8));
        hashSet.add(Integer.valueOf(p0c.p8));
        hashSet.add(Integer.valueOf(p0c.m8));
    }

    public final CharSequence c0(String str) {
        int indexOf = str.indexOf("@stickers");
        if (indexOf != -1) {
            try {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                spannableStringBuilder.setSpan(new pj((Object) this, (byte) 3), indexOf, indexOf + 9, 18);
                return spannableStringBuilder;
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        ArrayList arrayList;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new pe0(false));
        byte b = this.s;
        if (b == 0) {
            this.simpleActionBar.setTitle(wi6.M0(2131744338, null));
        } else if (b == 1) {
            this.simpleActionBar.setTitle(wi6.M0(2131748348, null));
        } else if (b == 5) {
            this.simpleActionBar.setTitle(wi6.M0(2131751152, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ey8(this, (byte) 18));
        jxa A = this.simpleActionBar.A();
        A.b(2, R.drawable.msg_share, null, null, bm.M(54.0f), null);
        A.b(0, R.drawable.msg_archive, null, null, bm.M(54.0f), null);
        this.h = A.b(1, R.drawable.msg_delete, null, null, bm.M(54.0f), null);
        if (b != 5 || (arrayList = this.w) == null) {
            this.d = new ArrayList(pk7.u1(this.currentAccount).w0(uz6.e0(this.currentAccount).u0(b)));
        } else {
            this.d = arrayList;
        }
        this.e = g0();
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        final byte b2 = 0;
        pmc pmcVar = new pmc(this, new vpc(this) { // from class: vfb
            public final /* synthetic */ StickersActivity b;

            {
                this.b = this;
            }

            @Override // vpc
            public final void a(Object obj, Object obj2) {
                byte b3 = b2;
                StickersActivity stickersActivity = this.b;
                switch (b3) {
                    case 0:
                        stickersActivity.f0((ArrayList) obj, (jmc) obj2);
                        break;
                    default:
                        ((Integer) obj).getClass();
                        stickersActivity.t0((ArrayList) obj2);
                        break;
                }
            }
        }, new wfb(this), new wfb(this));
        this.a = pmcVar;
        pmcVar.z1();
        this.a.setFocusable(true);
        this.a.setSectionsDrawBackground(true);
        this.a.setTag(7);
        final byte b3 = 1;
        this.a.M1(new vpc(this) { // from class: vfb
            public final /* synthetic */ StickersActivity b;

            {
                this.b = this;
            }

            @Override // vpc
            public final void a(Object obj, Object obj2) {
                byte b32 = b3;
                StickersActivity stickersActivity = this.b;
                switch (b32) {
                    case 0:
                        stickersActivity.f0((ArrayList) obj, (jmc) obj2);
                        break;
                    default:
                        ((Integer) obj).getClass();
                        stickersActivity.t0((ArrayList) obj2);
                        break;
                }
            }
        }, false);
        wh2 wh2Var = new wh2((byte) 6, this, null == true ? 1 : 0);
        this.b = wh2Var;
        wh2Var.i1(1);
        this.a.setLayoutManager(this.b);
        frameLayout.addView(this.a, o6f.c(-1.0f, -1));
        return this.fragmentView;
    }

    public final void d0() {
        HashSet hashSet = this.x;
        int size = hashSet.size();
        boolean L = this.simpleActionBar.L();
        int i = 0;
        if (size <= 0) {
            if (L) {
                this.simpleActionBar.K();
                this.a.H1(false);
                q0();
                return;
            }
            return;
        }
        if (hashSet.size() > 0) {
            ArrayList arrayList = this.d;
            int size2 = arrayList.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size2) {
                    break;
                }
                Object obj = arrayList.get(i2);
                i2++;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                if (hashSet.contains(Long.valueOf(tL_messages_stickerSet.set.id))) {
                    TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                    if (stickerSet.official && !stickerSet.emojis) {
                        i = 8;
                        break;
                    }
                }
            }
            if (this.h.getVisibility() != i) {
                this.h.setVisibility(i);
            }
        }
        this.simpleActionBar.X(size, L);
        if (L) {
            return;
        }
        this.simpleActionBar.e0();
        this.a.H1(true);
        if (hqa.P || this.s == 5) {
            return;
        }
        hqa.P = true;
        SharedPreferences.Editor edit = pk7.e1().edit();
        edit.putBoolean("stickersReorderingHintUsed", hqa.P);
        edit.apply();
        b41.g(this, new rl9(getParentActivity(), wi6.M0(2131744331, null)), 3250).j();
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = xw7.z0;
        byte b = this.s;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == b) {
                this.f.clear();
            }
            this.a.g3.O(true);
        } else if (i == xw7.B0 || i == xw7.C0) {
            this.a.g3.O(true);
        } else if (i == xw7.b1 && ((Integer) objArr[0]).intValue() == b) {
            this.a.g3.O(true);
        }
    }

    public final void e0() {
        this.x.clear();
        this.a.g3.O(true);
        d0();
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0288 A[LOOP:1: B:63:0x0286->B:64:0x0288, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x02d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f0(ArrayList arrayList, jmc jmcVar) {
        ArrayList arrayList2;
        ArrayList arrayList3;
        final byte b;
        int i;
        boolean z;
        int size;
        int i2;
        int i3;
        uz6 e0 = uz6.e0(this.currentAccount);
        pmc pmcVar = this.a;
        byte b2 = this.s;
        if (pmcVar == null || (!pmcVar.k3 && !this.r && this.n <= 0)) {
            if (b2 == 5) {
                ArrayList arrayList4 = new ArrayList(pk7.u1(this.currentAccount).w0(e0.u0(b2)));
                this.w = arrayList4;
                this.d = arrayList4;
            } else {
                this.d = new ArrayList(pk7.u1(this.currentAccount).w0(e0.u0(b2)));
            }
        }
        this.e = new ArrayList(g0());
        int i4 = 0;
        while (true) {
            int size2 = this.e.size();
            arrayList2 = this.e;
            arrayList3 = this.f;
            b = 1;
            if (i4 >= size2) {
                break;
            }
            if (arrayList3.contains(Long.valueOf(((TLRPC.StickerSetCovered) arrayList2.get(i4)).set.id))) {
                this.e.remove(i4);
                i4--;
            }
            i4++;
        }
        int size3 = arrayList2.size();
        int i5 = e0.c0[b2];
        int size4 = e0.u0(5).size();
        final byte b3 = 2;
        if (b2 == 0) {
            this.featuredRow = arrayList.size();
            arrayList.add(ykc.C(1, R.drawable.msg2_trending, wi6.M0(2131750789, null), size3 > 0 ? wi6.E(size3, ',') : ""));
            if (i5 > 0) {
                this.archivedRow = arrayList.size();
                if (b2 == 0) {
                    arrayList.add(ykc.C(2, R.drawable.msg2_archived_stickers, wi6.M0(2131754113, null), wi6.E(i5, ',')));
                } else {
                    b2 = b2;
                    arrayList.add(ykc.f(wi6.M0(b2 == 5 ? 2131754119 : 2131754118, null), wi6.E(i5, ','), 2));
                    arrayList.size();
                    arrayList.add(ykc.C(3, R.drawable.msg2_smile_status, wi6.M0(2131751152, null), size4 > 0 ? wi6.E(size4, ',') : ""));
                }
            }
            b2 = b2;
            arrayList.size();
            arrayList.add(ykc.C(3, R.drawable.msg2_smile_status, wi6.M0(2131751152, null), size4 > 0 ? wi6.E(size4, ',') : ""));
        } else if (i5 > 0) {
            this.archivedRow = arrayList.size();
            if (b2 == 0) {
                arrayList.add(ykc.C(2, R.drawable.msg2_archived_stickers, wi6.M0(2131754113, null), wi6.E(i5, ',')));
            } else {
                arrayList.add(ykc.f(wi6.M0(b2 == 5 ? 2131754119 : 2131754118, null), wi6.E(i5, ','), 2));
            }
            if (b2 == 1) {
                arrayList.add(ykc.E(wi6.M0(2131754114, null)));
            }
        }
        if (b2 == 0) {
            arrayList.size();
            String M0 = wi6.M0(2131751306, null);
            ykc ykcVar = new ykc(43);
            ykcVar.d = 4;
            ykcVar.k = R.drawable.msg2_reactions2;
            ykcVar.m = M0;
            ykcVar.G = new gr9(this, (byte) 18);
            arrayList.add(ykcVar);
            arrayList.add(ykc.E(c0(wi6.M0(b2 == 5 ? 2131751141 : 2131744347, null))));
            arrayList.add(ykc.v(wi6.M0(2131744328, null)));
            this.suggestRow = arrayList.size();
            String M02 = wi6.M0(2131743879, null);
            int i6 = hqa.C;
            String M03 = i6 != 0 ? i6 != 1 ? wi6.M0(2131743876, null) : wi6.M0(2131743877, null) : wi6.M0(2131743878, null);
            ykc ykcVar2 = new ykc(43);
            ykcVar2.d = 5;
            ykcVar2.m = M02;
            ykcVar2.n = M03;
            arrayList.add(ykcVar2);
            this.largeEmojiRow = arrayList.size();
            ykc i7 = ykc.i(6, wi6.M0(2131748703, null));
            i7.N(hqa.Q0);
            arrayList.add(i7);
            this.dynamicPackOrder = arrayList.size();
            ykc i8 = ykc.i(7, wi6.M0(2131751295, null));
            i8.N(hqa.V);
            arrayList.add(i8);
            arrayList.add(ykc.E(wi6.M0(2131751294, null)));
        }
        if (b2 == 5) {
            ykc i9 = ykc.i(9, wi6.M0(2131743893, null));
            i9.N(hqa.D);
            arrayList.add(i9);
            arrayList.add(ykc.E(wi6.M0(2131743892, null)));
        }
        if (this.d.size() > 0) {
            jmcVar.V();
            if (b2 != 5) {
                i3 = (!this.e.isEmpty() && b2 == 0) ? 2131752074 : 2131752075;
                jmcVar.M();
                ArrayList arrayList5 = this.d;
                size = arrayList5.size();
                i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList5.get(i2);
                    i2++;
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                    int i10 = kfb.b;
                    ykc M = ykc.M(kfb.class);
                    M.H = tL_messages_stickerSet;
                    final byte b4 = 0;
                    M.E = new View.OnClickListener(this) { // from class: sfb
                        public final /* synthetic */ StickersActivity b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b5 = b4;
                            final StickersActivity stickersActivity = this.b;
                            switch (b5) {
                                case 0:
                                    stickersActivity.getClass();
                                    if (view != null && (view.getParent() instanceof lfb)) {
                                        lfb lfbVar = (lfb) view.getParent();
                                        final TLRPC.TL_messages_stickerSet stickersSet = lfbVar.getStickersSet();
                                        g16 K = g16.K(stickersActivity, lfbVar);
                                        final byte b6 = 0;
                                        K.b(R.drawable.msg_archive, wi6.M0(2131744339, null), new Runnable() { // from class: ufb
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b6) {
                                                    case 0:
                                                        stickersActivity.j0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.h0(tL_messages_stickerSet2)));
                                                            j41.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            zf4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.h0(tL_messages_stickerSet3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, wi6.M0(2131744327, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            zf4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.i0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, false);
                                        final byte b7 = 1;
                                        K.l(R.drawable.msg_link, wi6.M0(2131744344, null), new Runnable() { // from class: ufb
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b7) {
                                                    case 0:
                                                        stickersActivity.j0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.h0(tL_messages_stickerSet2)));
                                                            j41.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            zf4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.h0(tL_messages_stickerSet3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, wi6.M0(2131744327, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            zf4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.i0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        K.b(R.drawable.msg_reorder, wi6.M0(2131744332, null), new c7b(stickersActivity, lfbVar, (byte) 9), false);
                                        final byte b8 = 2;
                                        K.l(R.drawable.msg_share, wi6.M0(2131744327, null), new Runnable() { // from class: ufb
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b8) {
                                                    case 0:
                                                        stickersActivity.j0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.h0(tL_messages_stickerSet2)));
                                                            j41.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            zf4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.h0(tL_messages_stickerSet3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, wi6.M0(2131744327, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            zf4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.i0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        final byte b9 = 3;
                                        K.m(R.drawable.msg_delete, new Runnable() { // from class: ufb
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b9) {
                                                    case 0:
                                                        stickersActivity.j0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.h0(tL_messages_stickerSet2)));
                                                            j41.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            zf4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.h0(tL_messages_stickerSet3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, wi6.M0(2131744327, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            zf4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.i0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, wi6.M0(2131744336, null), !stickersSet.set.official, true);
                                        K.j0 = xw7.T2;
                                        K.c0();
                                        break;
                                    }
                                    break;
                                case 1:
                                    stickersActivity.n0(view);
                                    break;
                                default:
                                    stickersActivity.m0(view);
                                    break;
                            }
                        }
                    };
                    M.F = new View.OnClickListener(this) { // from class: sfb
                        public final /* synthetic */ StickersActivity b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b5 = b;
                            final StickersActivity stickersActivity = this.b;
                            switch (b5) {
                                case 0:
                                    stickersActivity.getClass();
                                    if (view != null && (view.getParent() instanceof lfb)) {
                                        lfb lfbVar = (lfb) view.getParent();
                                        final TLRPC.TL_messages_stickerSet stickersSet = lfbVar.getStickersSet();
                                        g16 K = g16.K(stickersActivity, lfbVar);
                                        final byte b6 = 0;
                                        K.b(R.drawable.msg_archive, wi6.M0(2131744339, null), new Runnable() { // from class: ufb
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b6) {
                                                    case 0:
                                                        stickersActivity.j0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.h0(tL_messages_stickerSet2)));
                                                            j41.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            zf4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.h0(tL_messages_stickerSet3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, wi6.M0(2131744327, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            zf4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.i0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, false);
                                        final byte b7 = 1;
                                        K.l(R.drawable.msg_link, wi6.M0(2131744344, null), new Runnable() { // from class: ufb
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b7) {
                                                    case 0:
                                                        stickersActivity.j0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.h0(tL_messages_stickerSet2)));
                                                            j41.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            zf4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.h0(tL_messages_stickerSet3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, wi6.M0(2131744327, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            zf4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.i0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        K.b(R.drawable.msg_reorder, wi6.M0(2131744332, null), new c7b(stickersActivity, lfbVar, (byte) 9), false);
                                        final byte b8 = 2;
                                        K.l(R.drawable.msg_share, wi6.M0(2131744327, null), new Runnable() { // from class: ufb
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b8) {
                                                    case 0:
                                                        stickersActivity.j0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.h0(tL_messages_stickerSet2)));
                                                            j41.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            zf4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.h0(tL_messages_stickerSet3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, wi6.M0(2131744327, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            zf4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.i0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        final byte b9 = 3;
                                        K.m(R.drawable.msg_delete, new Runnable() { // from class: ufb
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b9) {
                                                    case 0:
                                                        stickersActivity.j0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.h0(tL_messages_stickerSet2)));
                                                            j41.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            zf4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.h0(tL_messages_stickerSet3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, wi6.M0(2131744327, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            zf4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.i0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, wi6.M0(2131744336, null), !stickersSet.set.official, true);
                                        K.j0 = xw7.T2;
                                        K.c0();
                                        break;
                                    }
                                    break;
                                case 1:
                                    stickersActivity.n0(view);
                                    break;
                                default:
                                    stickersActivity.m0(view);
                                    break;
                            }
                        }
                    };
                    M.N(this.x.contains(Long.valueOf(tL_messages_stickerSet.set.id)));
                    arrayList.add(M);
                }
                jmcVar.L();
                jmcVar.U();
                if (b2 != 1) {
                    arrayList.add(ykc.E(wi6.M0(2131748342, null)));
                } else if (b2 != 5) {
                    arrayList.add(ykc.E(null));
                }
            }
            arrayList.add(ykc.v(wi6.M0(i3, null)));
            jmcVar.M();
            ArrayList arrayList52 = this.d;
            size = arrayList52.size();
            i2 = 0;
            while (i2 < size) {
            }
            jmcVar.L();
            jmcVar.U();
            if (b2 != 1) {
            }
        }
        if (this.e.size() > 3) {
            i = 0;
            this.e = new ArrayList(this.e.subList(0, 3));
            z = true;
        } else {
            i = 0;
            z = false;
        }
        byte b5 = 5;
        if (b2 == 5) {
            if (!this.e.isEmpty()) {
                if (this.d.size() > 0) {
                    arrayList.add(ykc.E(null));
                }
                arrayList.add(ykc.v(wi6.M0(2131750791, null)));
                ArrayList arrayList6 = this.e;
                int size5 = arrayList6.size();
                while (i < size5) {
                    Object obj2 = arrayList6.get(i);
                    i++;
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) obj2;
                    int i11 = xb4.b;
                    ykc M2 = ykc.M(xb4.class);
                    M2.H = stickerSetCovered;
                    M2.E = new View.OnClickListener(this) { // from class: sfb
                        public final /* synthetic */ StickersActivity b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b52 = b3;
                            final StickersActivity stickersActivity = this.b;
                            switch (b52) {
                                case 0:
                                    stickersActivity.getClass();
                                    if (view != null && (view.getParent() instanceof lfb)) {
                                        lfb lfbVar = (lfb) view.getParent();
                                        final TLRPC.TL_messages_stickerSet stickersSet = lfbVar.getStickersSet();
                                        g16 K = g16.K(stickersActivity, lfbVar);
                                        final byte b6 = 0;
                                        K.b(R.drawable.msg_archive, wi6.M0(2131744339, null), new Runnable() { // from class: ufb
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b6) {
                                                    case 0:
                                                        stickersActivity.j0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.h0(tL_messages_stickerSet2)));
                                                            j41.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            zf4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.h0(tL_messages_stickerSet3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, wi6.M0(2131744327, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            zf4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.i0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, false);
                                        final byte b7 = 1;
                                        K.l(R.drawable.msg_link, wi6.M0(2131744344, null), new Runnable() { // from class: ufb
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b7) {
                                                    case 0:
                                                        stickersActivity.j0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.h0(tL_messages_stickerSet2)));
                                                            j41.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            zf4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.h0(tL_messages_stickerSet3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, wi6.M0(2131744327, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            zf4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.i0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        K.b(R.drawable.msg_reorder, wi6.M0(2131744332, null), new c7b(stickersActivity, lfbVar, (byte) 9), false);
                                        final byte b8 = 2;
                                        K.l(R.drawable.msg_share, wi6.M0(2131744327, null), new Runnable() { // from class: ufb
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b8) {
                                                    case 0:
                                                        stickersActivity.j0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.h0(tL_messages_stickerSet2)));
                                                            j41.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            zf4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.h0(tL_messages_stickerSet3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, wi6.M0(2131744327, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            zf4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.i0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        final byte b9 = 3;
                                        K.m(R.drawable.msg_delete, new Runnable() { // from class: ufb
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b9) {
                                                    case 0:
                                                        stickersActivity.j0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.h0(tL_messages_stickerSet2)));
                                                            j41.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            zf4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.h0(tL_messages_stickerSet3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, wi6.M0(2131744327, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            zf4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.i0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, wi6.M0(2131744336, null), !stickersSet.set.official, true);
                                        K.j0 = xw7.T2;
                                        K.c0();
                                        break;
                                    }
                                    break;
                                case 1:
                                    stickersActivity.n0(view);
                                    break;
                                default:
                                    stickersActivity.m0(view);
                                    break;
                            }
                        }
                    };
                    M2.u = arrayList3.contains(Long.valueOf(stickerSetCovered.set.id));
                    arrayList.add(M2);
                }
                if (z) {
                    ykc c = ykc.c(8, R.drawable.msg2_trending, wi6.M0(2131744922, null));
                    c.r = true;
                    arrayList.add(c);
                }
            }
            b5 = 5;
        }
        if (b2 == b5) {
            arrayList.add(ykc.E(c0(wi6.M0(b2 == b5 ? 2131751141 : 2131744347, null))));
        }
    }

    public final ArrayList g0() {
        uz6 e0 = uz6.e0(this.currentAccount);
        ArrayList[] arrayListArr = e0.t0;
        if (this.s != 5) {
            return arrayListArr[0];
        }
        ArrayList arrayList = new ArrayList(arrayListArr[1]);
        int i = 0;
        while (i < arrayList.size()) {
            if (arrayList.get(i) == null || e0.E0(((TLRPC.StickerSetCovered) arrayList.get(i)).set.id, false)) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final bi9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        int i = p0c.X5;
        arrayList.add(new t1c(this.a, 16, new Class[]{lfb.class, fzb.class, kxb.class}, (Paint) null, (Drawable[]) null, (s1c) null, i));
        arrayList.add(new t1c(this.a, 0, new Class[]{kxb.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, p0c.G6));
        arrayList.add(new t1c(this.a, 0, new Class[]{kxb.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, p0c.H6));
        arrayList.add(new t1c(this.a, TLObject.FLAG_13, new Class[]{lfb.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, i));
        arrayList.add(new t1c(this.a, TLObject.FLAG_14, new Class[]{lfb.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, p0c.e7));
        pic picVar = this.c;
        if (picVar != null) {
            arrayList.addAll(picVar.P());
        }
        return arrayList;
    }

    public final String h0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        Locale locale = Locale.US;
        StringBuilder sb = new StringBuilder("https://");
        sb.append(pk7.u1(this.currentAccount).P2);
        sb.append("/");
        return String.format(locale, o40.l(sb, tL_messages_stickerSet.set.emojis ? "addemoji" : "addstickers", "/%s"), tL_messages_stickerSet.set.short_name);
    }

    public final /* synthetic */ void i0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        uz6.e0(this.currentAccount).j2(getParentActivity(), tL_messages_stickerSet, 0, this, true, true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final /* synthetic */ void j0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        uz6.e0(this.currentAccount).j2(getParentActivity(), tL_messages_stickerSet, !tL_messages_stickerSet.set.archived ? 1 : 2, this, true, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k0(int i, ArrayList arrayList) {
        final byte b;
        ArrayList[] arrayListArr;
        int i2;
        int i3;
        e0();
        final uz6 e0 = uz6.e0(this.currentAccount);
        int i4 = 1;
        int i5 = i == 1 ? 0 : 1;
        long[] jArr = e0.Y;
        ArrayList[] arrayListArr2 = e0.H;
        int size = arrayList.size();
        ArrayList<TLRPC.InputStickerSet> arrayList2 = new ArrayList<>(size);
        int i6 = 0;
        while (true) {
            b = this.s;
            if (i6 >= size) {
                break;
            }
            TLRPC.StickerSet stickerSet = (TLRPC.StickerSet) arrayList.get(i6);
            TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
            tL_inputStickerSetID.access_hash = stickerSet.access_hash;
            tL_inputStickerSetID.id = stickerSet.id;
            arrayList2.add(tL_inputStickerSetID);
            if (i5 != 0) {
                stickerSet.archived = i5 == i4 ? i4 : 0;
            }
            int size2 = arrayListArr2[b].size();
            int i7 = 0;
            while (true) {
                if (i7 >= size2) {
                    arrayListArr = arrayListArr2;
                    i2 = i4;
                    i3 = i5;
                    break;
                }
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayListArr2[b].get(i7);
                i2 = i4;
                i3 = i5;
                byte b2 = b;
                arrayListArr = arrayListArr2;
                if (tL_messages_stickerSet.set.id == tL_inputStickerSetID.id) {
                    arrayListArr[b2].remove(i7);
                    e0.J.l(tL_messages_stickerSet.set.id);
                    e0.K.l(tL_messages_stickerSet.set.id);
                    e0.O.remove(tL_messages_stickerSet.set.short_name);
                    break;
                }
                i7++;
                i5 = i3;
                arrayListArr2 = arrayListArr;
                i4 = i2;
                b = b2;
            }
            i6++;
            i5 = i3;
            arrayListArr2 = arrayListArr;
            i4 = i2;
        }
        ArrayList[] arrayListArr3 = arrayListArr2;
        boolean z = i4;
        final int i8 = i5;
        long t = uz6.t(arrayListArr3[b]);
        jArr[b] = t;
        e0.O1(b, e0.Z[b], t, arrayListArr3[b]);
        xw7 notificationCenter = e0.getNotificationCenter();
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(b);
        objArr[z ? 1 : 0] = Boolean.TRUE;
        notificationCenter.k(xw7.z0, objArr);
        TLMethod_messages_toggleStickerSets tLMethod_messages_toggleStickerSets = new TLMethod_messages_toggleStickerSets();
        tLMethod_messages_toggleStickerSets.stickersets = arrayList2;
        if (i8 == 0) {
            tLMethod_messages_toggleStickerSets.uninstall = z;
        } else if (i8 == z) {
            tLMethod_messages_toggleStickerSets.archive = z;
        }
        e0.getConnectionsManager().sendRequest(tLMethod_messages_toggleStickerSets, new RequestDelegate() { // from class: rx6
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                final uz6 uz6Var = uz6.this;
                boolean z2 = i8;
                final StickersActivity stickersActivity = this;
                final byte b3 = b;
                final int i9 = z2 ? 1 : 0;
                bm.g3(new Runnable() { // from class: ky6
                    @Override // java.lang.Runnable
                    public final void run() {
                        uz6 uz6Var2 = uz6.this;
                        boolean z3 = i9;
                        byte b4 = b3;
                        if (!z3) {
                            uz6Var2.d1(b4, false, true);
                            return;
                        }
                        TLObject tLObject2 = tLObject;
                        if (tLObject2 instanceof TLRPC.TL_messages_stickerSetInstallResultArchive) {
                            uz6Var2.E1(stickersActivity, true, b4, (TLRPC.TL_messages_stickerSetInstallResultArchive) tLObject2);
                        }
                        uz6Var2.e1(b4, false, false, true, null);
                    }
                });
            }
        });
    }

    public final void l0(ykc ykcVar, View view) {
        Object obj = ykcVar.H;
        if (obj instanceof TLRPC.TL_messages_stickerSet) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
            if (!this.x.isEmpty()) {
                s0((lfb) view);
                return;
            }
            ArrayList<TLRPC.Document> arrayList = tL_messages_stickerSet.documents;
            if (arrayList == null || arrayList.isEmpty()) {
                return;
            }
            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
            if (stickerSet == null || !stickerSet.emojis) {
                showDialog(new ngb(getParentActivity(), this, null, tL_messages_stickerSet, null, null));
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
            TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet.set;
            tL_inputStickerSetID.id = stickerSet2.id;
            tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
            arrayList2.add(tL_inputStickerSetID);
            showDialog(new l14(this, getParentActivity(), getResourceProvider(), arrayList2));
        }
        boolean z = obj instanceof TLRPC.StickerSetCovered;
        byte b = this.s;
        if (z) {
            TLRPC.TL_inputStickerSetID tL_inputStickerSetID2 = new TLRPC.TL_inputStickerSetID();
            TLRPC.StickerSet stickerSet3 = ((TLRPC.StickerSetCovered) obj).set;
            tL_inputStickerSetID2.id = stickerSet3.id;
            tL_inputStickerSetID2.access_hash = stickerSet3.access_hash;
            if (b != 5) {
                showDialog(new ngb(getParentActivity(), this, tL_inputStickerSetID2, null, null, null));
                return;
            }
            ArrayList arrayList3 = new ArrayList(1);
            arrayList3.add(tL_inputStickerSetID2);
            showDialog(new l14(this, getParentActivity(), getResourceProvider(), arrayList3));
            return;
        }
        switch (ykcVar.d) {
            case 1:
            case 8:
                if (b == 5) {
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList g0 = g0();
                    if (g0 != null) {
                        for (int i = 0; i < g0.size(); i++) {
                            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) g0.get(i);
                            if (stickerSetCovered != null && stickerSetCovered.set != null) {
                                TLRPC.TL_inputStickerSetID tL_inputStickerSetID3 = new TLRPC.TL_inputStickerSetID();
                                TLRPC.StickerSet stickerSet4 = stickerSetCovered.set;
                                tL_inputStickerSetID3.id = stickerSet4.id;
                                tL_inputStickerSetID3.access_hash = stickerSet4.access_hash;
                                arrayList4.add(tL_inputStickerSetID3);
                            }
                        }
                    }
                    uz6.e0(this.currentAccount).g1(true, true);
                    showDialog(new l14(this, getParentActivity(), getResourceProvider(), arrayList4));
                    break;
                } else {
                    pic picVar = new pic(getParentActivity(), this, new djc(getParentActivity(), new xfb(this), new TLRPC.StickerSetCovered[10], new LongSparseArray(), new LongSparseArray(), null, null), null);
                    this.c = picVar;
                    picVar.show();
                    break;
                }
            case 2:
                presentFragment(new gt(b));
                break;
            case 3:
                presentFragment(new StickersActivity(5, null));
                break;
            case 4:
                presentFragment(new mf9());
                break;
            case 5:
                g16 K = g16.K(this, view);
                K.h(new gd(view, (byte) 7), wi6.M0(2131743878, null), hqa.C == 0);
                K.h(new gd(view, (byte) 8), wi6.M0(2131743877, null), hqa.C == 1);
                K.h(new gd(view, (byte) 9), wi6.M0(2131743876, null), hqa.C == 2);
                K.c0();
                break;
            case 6:
                hqa.Q0 = !hqa.Q0;
                SharedPreferences.Editor edit = pk7.e1().edit();
                edit.putBoolean("allowBigEmoji", hqa.Q0);
                edit.apply();
                ((kxb) view).setChecked(hqa.Q0);
                break;
            case 7:
                hqa.P();
                ((kxb) view).setChecked(hqa.V);
                break;
            case 9:
                hqa.D = !hqa.D;
                SharedPreferences.Editor edit2 = pk7.e1().edit();
                edit2.putBoolean("suggestAnimatedEmoji", hqa.D);
                edit2.apply();
                ((kxb) view).setChecked(hqa.D);
                break;
        }
    }

    public final void m0(View view) {
        yb4 yb4Var = (yb4) view.getParent();
        TLRPC.StickerSetCovered stickerSet = yb4Var.getStickerSet();
        Long valueOf = Long.valueOf(stickerSet.set.id);
        ArrayList arrayList = this.f;
        if (arrayList.contains(valueOf)) {
            return;
        }
        arrayList.add(Long.valueOf(stickerSet.set.id));
        yb4Var.f.a(true, true);
        boolean z = yb4Var.w;
        int i = this.currentAccount;
        if (z) {
            uz6.e0(i).j2(getParentActivity(), stickerSet, 0, this, false, false);
        } else {
            uz6.e0(i).j2(getParentActivity(), stickerSet, 2, this, false, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6, types: [org.telegram.tgnet.TLRPC$StickerSetCovered] */
    /* JADX WARN: Type inference failed for: r12v9 */
    public final void n0(View view) {
        lfb lfbVar;
        TLRPC.TL_messages_stickerSet stickersSet;
        ?? r12;
        if (view == null || !(view.getParent() instanceof ViewGroup)) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (!(viewGroup.getParent() instanceof lfb) || (stickersSet = (lfbVar = (lfb) viewGroup.getParent()).getStickersSet()) == null || stickersSet.set == null) {
            return;
        }
        int i = 0;
        if (lfbVar.E != view) {
            if (lfbVar.F == view) {
                uz6.e0(this.currentAccount).j2(getParentActivity(), stickersSet, 0, this, false, true);
                return;
            } else {
                if (lfbVar.G == view) {
                    showDialog(new lv8((org.telegram.ui.ActionBar.e) this, 11, false));
                    return;
                }
                return;
            }
        }
        ArrayList arrayList = getMediaDataController().t0[1];
        while (true) {
            if (i >= arrayList.size()) {
                r12 = 0;
                break;
            } else {
                if (stickersSet.set.id == ((TLRPC.StickerSetCovered) arrayList.get(i)).set.id) {
                    r12 = (TLRPC.StickerSetCovered) arrayList.get(i);
                    break;
                }
                i++;
            }
        }
        if (r12 != 0) {
            Long valueOf = Long.valueOf(r12.set.id);
            ArrayList arrayList2 = this.f;
            if (arrayList2.contains(valueOf)) {
                return;
            } else {
                arrayList2.add(Long.valueOf(r12.set.id));
            }
        }
        uz6.e0(this.currentAccount).j2(getParentActivity(), r12 == 0 ? stickersSet : r12, 2, this, false, false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (this.x.isEmpty()) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        e0();
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        uz6 e0 = uz6.e0(this.currentAccount);
        byte b = this.s;
        e0.E(b);
        if (b == 0) {
            uz6.e0(this.currentAccount).A();
            uz6.e0(this.currentAccount).E(1);
            uz6.e0(this.currentAccount).E(5);
        } else if (b == 6) {
            uz6.e0(this.currentAccount).z();
            xw7.f(this.currentAccount).b(this, xw7.C0);
        }
        xw7.f(this.currentAccount).b(this, xw7.z0);
        xw7.f(this.currentAccount).b(this, xw7.b1);
        xw7.f(this.currentAccount).b(this, xw7.B0);
        xw7.f(this.currentAccount).b(this, xw7.n5);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.s == 6) {
            xw7.f(this.currentAccount).n(this, xw7.C0);
        }
        xw7.f(this.currentAccount).n(this, xw7.z0);
        xw7.f(this.currentAccount).n(this, xw7.b1);
        xw7.f(this.currentAccount).n(this, xw7.B0);
        xw7.f(this.currentAccount).n(this, xw7.n5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        pmc pmcVar = this.a;
        if (pmcVar != null) {
            pmcVar.g3.O(true);
        }
    }

    public final void p0(int i) {
        StickersActivity stickersActivity;
        String M0;
        TextView textView;
        int i2 = 0;
        if (i == 2) {
            StringBuilder sb = new StringBuilder();
            int size = this.d.size();
            for (int i3 = 0; i3 < size; i3++) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d.get(i3);
                if (this.x.contains(Long.valueOf(tL_messages_stickerSet.set.id))) {
                    if (sb.length() != 0) {
                        sb.append("\n");
                    }
                    sb.append(h0(tL_messages_stickerSet));
                }
            }
            String sb2 = sb.toString();
            tpa C0 = tpa.C0(this.fragmentView.getContext(), null, sb2, false, sb2);
            C0.j2 = new wh8(this, (byte) 22);
            C0.show();
            return;
        }
        if (i == 0 || i == 1) {
            ArrayList arrayList = new ArrayList(this.x.size());
            int size2 = this.d.size();
            for (int i4 = 0; i4 < size2; i4++) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) this.d.get(i4);
                if (this.x.contains(Long.valueOf(tL_messages_stickerSet2.set.id))) {
                    arrayList.add(tL_messages_stickerSet2.set);
                }
            }
            int size3 = arrayList.size();
            if (size3 != 0) {
                if (size3 != 1) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    if (i == 1) {
                        alertDialog$Builder.a.S = wi6.a0(null, null, 2131751450, wi6.G(size3, "StickerSets", new Object[0]));
                        alertDialog$Builder.a.U = wi6.a0(null, null, 2131751449, Integer.valueOf(size3));
                        M0 = wi6.M0(2131751554, null);
                    } else {
                        alertDialog$Builder.a.S = wi6.a0(null, null, 2131754127, wi6.G(size3, "StickerSets", new Object[0]));
                        alertDialog$Builder.a.U = wi6.a0(null, null, 2131754126, Integer.valueOf(size3));
                        M0 = wi6.M0(2131754157, null);
                    }
                    alertDialog$Builder.j(M0, new wf(this, arrayList, i, (byte) 17));
                    alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                    de deVar = alertDialog$Builder.a;
                    showDialog(deVar);
                    if (i != 1 || (textView = (TextView) deVar.d(-1)) == null) {
                        return;
                    }
                    r1c.X(textView, p0c.k7, null);
                    return;
                }
                int size4 = this.d.size();
                while (true) {
                    if (i2 >= size4) {
                        stickersActivity = this;
                        break;
                    }
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) this.d.get(i2);
                    if (!this.x.contains(Long.valueOf(tL_messages_stickerSet3.set.id))) {
                        i2++;
                    } else if (i == 0) {
                        stickersActivity = this;
                        uz6.e0(this.currentAccount).j2(getParentActivity(), tL_messages_stickerSet3, !tL_messages_stickerSet3.set.archived ? 1 : 2, stickersActivity, true, true);
                    } else {
                        stickersActivity = this;
                        if (i == 1) {
                            uz6.e0(stickersActivity.currentAccount).j2(stickersActivity.getParentActivity(), tL_messages_stickerSet3, 0, stickersActivity, true, true);
                        } else if (i == 2) {
                            try {
                                Intent intent = new Intent("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", stickersActivity.h0(tL_messages_stickerSet3));
                                stickersActivity.getParentActivity().startActivityForResult(Intent.createChooser(intent, wi6.M0(2131744327, null)), 500);
                            } catch (Exception e) {
                                zf4.g(e, true);
                            }
                        } else if (i == 3) {
                            try {
                                ((ClipboardManager) org.telegram.messenger.a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity.h0(tL_messages_stickerSet3)));
                                j41.j(stickersActivity).j();
                            } catch (Exception e2) {
                                zf4.g(e2, true);
                            }
                        } else if (i == 4) {
                            HashSet hashSet = stickersActivity.x;
                            boolean contains = hashSet.contains(Long.valueOf(tL_messages_stickerSet3.set.id));
                            TLRPC.StickerSet stickerSet = tL_messages_stickerSet3.set;
                            if (contains) {
                                hashSet.remove(Long.valueOf(stickerSet.id));
                            } else {
                                hashSet.add(Long.valueOf(stickerSet.id));
                            }
                            stickersActivity.a.g3.O(true);
                            stickersActivity.d0();
                        }
                    }
                }
                stickersActivity.e0();
            }
        }
    }

    public final void q0() {
        if (this.r) {
            this.r = false;
            uz6 e0 = uz6.e0(this.currentAccount);
            long[] jArr = e0.Y;
            ArrayList[] arrayListArr = e0.H;
            byte b = this.s;
            jArr[b] = uz6.t(arrayListArr[b]);
            this.n++;
            TLMethod_messages_reorderStickerSets tLMethod_messages_reorderStickerSets = new TLMethod_messages_reorderStickerSets();
            tLMethod_messages_reorderStickerSets.masks = b == 1;
            byte b2 = 5;
            tLMethod_messages_reorderStickerSets.emojis = b == 5;
            int i = 0;
            while (i < this.d.size()) {
                i = pdf.c(i, 1, ((TLRPC.TL_messages_stickerSet) this.d.get(i)).set.id, tLMethod_messages_reorderStickerSets.order);
            }
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_messages_reorderStickerSets, new mca(this, b2));
            xw7.f(this.currentAccount).k(xw7.z0, Integer.valueOf(b), Boolean.TRUE);
            if (hqa.V) {
                hqa.P();
                j41.b0(this).I(R.raw.filter_reorder, wi6.M0(2131751293, null), wi6.M0(2131751292, null)).j();
                this.a.g3.O(true);
            }
        }
    }

    public final void r0(View view) {
        if (view instanceof fzb) {
            fzb fzbVar = (fzb) view;
            String T = uz6.e0(this.currentAccount).T();
            if (T != null) {
                if (T.startsWith("animated_")) {
                    try {
                        qm m = qm.m(this.currentAccount, Long.parseLong(T.substring(9)), null, 2);
                        m.b(fzbVar.getValueBackupImageView());
                        fzbVar.getValueBackupImageView().setImageDrawable(m);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) uz6.e0(this.currentAccount).r.get(T);
                if (tL_availableReaction != null) {
                    fzbVar.getValueBackupImageView().getImageReceiver().b0(gu5.b(tL_availableReaction.center_icon), "100_100_lastreactframe", os3.d(tL_availableReaction.static_icon.thumbs, p0c.U6, 1.0f, false), "webp", tL_availableReaction, 1);
                }
            }
        }
    }

    public final void s0(lfb lfbVar) {
        TLRPC.TL_messages_stickerSet stickersSet = lfbVar.getStickersSet();
        if (stickersSet == null) {
            return;
        }
        Long valueOf = Long.valueOf(stickersSet.set.id);
        HashSet hashSet = this.x;
        if (hashSet.contains(valueOf)) {
            hashSet.remove(Long.valueOf(stickersSet.set.id));
            lfbVar.b(false, true);
        } else {
            hashSet.add(Long.valueOf(stickersSet.set.id));
            lfbVar.b(true, true);
        }
        this.a.g3.O(true);
        d0();
    }

    public final void t0(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Object obj2 = ((ykc) obj).H;
            if (obj2 instanceof TLRPC.TL_messages_stickerSet) {
                arrayList2.add((TLRPC.TL_messages_stickerSet) obj2);
            }
        }
        this.d = arrayList2;
        this.r = true;
        Collections.sort(uz6.e0(this.currentAccount).u0(this.s), new p01(this, (byte) 9));
        tfb tfbVar = this.y;
        bm.r(tfbVar);
        bm.h3(tfbVar, 1000L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
