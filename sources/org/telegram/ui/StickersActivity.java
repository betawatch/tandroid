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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class StickersActivity extends org.telegram.ui.ActionBar.e implements hq7 {
    public odc a;
    private int archivedRow;
    public yf2 b;
    public m9c c;
    public ArrayList d;
    private int dynamicPackOrder;
    public ArrayList e;
    public final ArrayList f;
    private int featuredRow;
    public kpa h;
    private int largeEmojiRow;
    public int n;
    public boolean r;
    public final byte s;
    private int suggestRow;
    public ArrayList w;
    public final HashSet x;
    public final t7b y;

    /* JADX WARN: Multi-variable type inference failed */
    public StickersActivity(int i, ArrayList arrayList) {
        super(null);
        this.f = new ArrayList();
        this.x = new HashSet();
        this.y = new t7b(this, (byte) 0);
        this.s = i;
        this.w = arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xrb.Li));
        hashSet.add(Integer.valueOf(xrb.Mi));
        hashSet.add(Integer.valueOf(xrb.z6));
        hashSet.add(Integer.valueOf(xrb.G6));
        hashSet.add(Integer.valueOf(xrb.I6));
        hashSet.add(Integer.valueOf(xrb.J6));
        hashSet.add(Integer.valueOf(xrb.B6));
        hashSet.add(Integer.valueOf(xrb.d7));
        hashSet.add(Integer.valueOf(xrb.i6));
        hashSet.add(Integer.valueOf(xrb.z8));
        hashSet.add(Integer.valueOf(xrb.y8));
        hashSet.add(Integer.valueOf(xrb.t8));
        hashSet.add(Integer.valueOf(xrb.A8));
        hashSet.add(Integer.valueOf(xrb.v8));
        hashSet.add(Integer.valueOf(xrb.s8));
    }

    public final CharSequence b0(String str) {
        int indexOf = str.indexOf("@stickers");
        if (indexOf != -1) {
            try {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                spannableStringBuilder.setSpan(new vi((Object) this, (byte) 3), indexOf, indexOf + 9, 18);
                return spannableStringBuilder;
            } catch (Exception e) {
                ed4.g(e, true);
            }
        }
        return str;
    }

    public final void c0() {
        HashSet hashSet = this.x;
        int size = hashSet.size();
        boolean y = this.simpleActionBar.y();
        int i = 0;
        if (size <= 0) {
            if (y) {
                this.simpleActionBar.x();
                this.a.C1(false);
                o0();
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
        this.simpleActionBar.H(size, y);
        if (y) {
            return;
        }
        this.simpleActionBar.L();
        this.a.C1(true);
        if (qia.Q || this.s == 5) {
            return;
        }
        qia.Q = true;
        SharedPreferences.Editor edit = ef7.e1().edit();
        edit.putBoolean("stickersReorderingHintUsed", qia.Q);
        edit.apply();
        w21.g(this, new je9(getParentActivity(), xd6.M0(2131744499, null)), 3250).j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        ArrayList arrayList;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new gd0(false));
        byte b = this.s;
        if (b == 0) {
            this.simpleActionBar.setTitle(xd6.M0(2131744506, null));
        } else if (b == 1) {
            this.simpleActionBar.setTitle(xd6.M0(2131748425, null));
        } else if (b == 5) {
            this.simpleActionBar.setTitle(xd6.M0(2131751153, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new fr8(this, (byte) 18));
        jpa r = this.simpleActionBar.r();
        r.b(2, R.drawable.msg_share, null, null, hl.M(54.0f), null);
        r.b(0, R.drawable.msg_archive, null, null, hl.M(54.0f), null);
        this.h = r.b(1, R.drawable.msg_delete, null, null, hl.M(54.0f), null);
        if (b != 5 || (arrayList = this.w) == null) {
            this.d = new ArrayList(ef7.s1(this.currentAccount).w0(qu6.d0(this.currentAccount).t0(b)));
        } else {
            this.d = arrayList;
        }
        this.e = f0();
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        final byte b2 = 0;
        odc odcVar = new odc(this, new ggc(this) { // from class: v7b
            public final /* synthetic */ StickersActivity b;

            {
                this.b = this;
            }

            @Override // ggc
            public final void a(Object obj, Object obj2) {
                byte b3 = b2;
                StickersActivity stickersActivity = this.b;
                switch (b3) {
                    case 0:
                        stickersActivity.e0((ArrayList) obj, (jdc) obj2);
                        break;
                    default:
                        ((Integer) obj).getClass();
                        stickersActivity.r0((ArrayList) obj2);
                        break;
                }
            }
        }, new w7b(this), new w7b(this));
        this.a = odcVar;
        odcVar.u1();
        this.a.setFocusable(true);
        this.a.setSectionsDrawBackground(true);
        this.a.setTag(7);
        final byte b3 = 1;
        this.a.H1(new ggc(this) { // from class: v7b
            public final /* synthetic */ StickersActivity b;

            {
                this.b = this;
            }

            @Override // ggc
            public final void a(Object obj, Object obj2) {
                byte b32 = b3;
                StickersActivity stickersActivity = this.b;
                switch (b32) {
                    case 0:
                        stickersActivity.e0((ArrayList) obj, (jdc) obj2);
                        break;
                    default:
                        ((Integer) obj).getClass();
                        stickersActivity.r0((ArrayList) obj2);
                        break;
                }
            }
        }, false);
        yf2 yf2Var = new yf2((byte) 6, this, null == true ? 1 : 0);
        this.b = yf2Var;
        yf2Var.i1(1);
        this.a.setLayoutManager(this.b);
        frameLayout.addView(this.a, rwe.c(-1.0f, -1));
        return this.fragmentView;
    }

    public final void d0() {
        this.x.clear();
        this.a.g3.O(true);
        c0();
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = lq7.x0;
        byte b = this.s;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == b) {
                this.f.clear();
            }
            this.a.g3.O(true);
        } else if (i == lq7.z0 || i == lq7.A0) {
            this.a.g3.O(true);
        } else if (i == lq7.Z0 && ((Integer) objArr[0]).intValue() == b) {
            this.a.g3.O(true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x028c A[LOOP:1: B:62:0x028a->B:63:0x028c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e0(ArrayList arrayList, jdc jdcVar) {
        ArrayList arrayList2;
        ArrayList arrayList3;
        final byte b;
        int i;
        boolean z;
        byte b2;
        int size;
        int i2;
        int i3;
        qu6 d0 = qu6.d0(this.currentAccount);
        odc odcVar = this.a;
        byte b3 = this.s;
        if (odcVar == null || (!odcVar.k3 && !this.r && this.n <= 0)) {
            if (b3 == 5) {
                ArrayList arrayList4 = new ArrayList(ef7.s1(this.currentAccount).w0(d0.t0(b3)));
                this.w = arrayList4;
                this.d = arrayList4;
            } else {
                this.d = new ArrayList(ef7.s1(this.currentAccount).w0(d0.t0(b3)));
            }
        }
        this.e = new ArrayList(f0());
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
        int i5 = d0.c0[b3];
        int size4 = d0.t0(5).size();
        final byte b4 = 2;
        if (b3 == 0) {
            this.featuredRow = arrayList.size();
            arrayList.add(acc.d(1, R.drawable.msg2_trending, xd6.M0(2131750790, null), size3 > 0 ? xd6.E(size3, ',') : ""));
            if (i5 > 0) {
                this.archivedRow = arrayList.size();
                if (b3 == 0) {
                    arrayList.add(acc.d(2, R.drawable.msg2_archived_stickers, xd6.M0(2131754113, null), xd6.E(i5, ',')));
                } else {
                    b3 = b3;
                    arrayList.add(acc.f(xd6.M0(b3 == 5 ? 2131754119 : 2131754118, null), xd6.E(i5, ','), 2));
                    arrayList.size();
                    String M0 = xd6.M0(2131751153, null);
                    String E = size4 > 0 ? xd6.E(size4, ',') : "";
                    acc accVar = new acc(43);
                    accVar.d = 3;
                    accVar.k = R.drawable.msg2_smile_status;
                    accVar.m = M0;
                    accVar.n = E;
                    arrayList.add(accVar);
                }
            }
            b3 = b3;
            arrayList.size();
            String M02 = xd6.M0(2131751153, null);
            if (size4 > 0) {
            }
            acc accVar2 = new acc(43);
            accVar2.d = 3;
            accVar2.k = R.drawable.msg2_smile_status;
            accVar2.m = M02;
            accVar2.n = E;
            arrayList.add(accVar2);
        } else if (i5 > 0) {
            this.archivedRow = arrayList.size();
            if (b3 == 0) {
                arrayList.add(acc.d(2, R.drawable.msg2_archived_stickers, xd6.M0(2131754113, null), xd6.E(i5, ',')));
            } else {
                arrayList.add(acc.f(xd6.M0(b3 == 5 ? 2131754119 : 2131754118, null), xd6.E(i5, ','), 2));
            }
            if (b3 == 1) {
                arrayList.add(acc.C(xd6.M0(2131754114, null)));
            }
        }
        if (b3 == 0) {
            arrayList.size();
            String M03 = xd6.M0(2131751307, null);
            acc accVar3 = new acc(43);
            accVar3.d = 4;
            accVar3.k = R.drawable.msg2_reactions2;
            accVar3.m = M03;
            accVar3.G = new hl9(this, (byte) 13);
            arrayList.add(accVar3);
            arrayList.add(acc.C(b0(xd6.M0(b3 == 5 ? 2131751142 : 2131744515, null))));
            arrayList.add(acc.u(xd6.M0(2131744496, null)));
            this.suggestRow = arrayList.size();
            String M04 = xd6.M0(2131744047, null);
            int i6 = qia.D;
            String M05 = i6 != 0 ? i6 != 1 ? xd6.M0(2131744044, null) : xd6.M0(2131744045, null) : xd6.M0(2131744046, null);
            acc accVar4 = new acc(43);
            accVar4.d = 5;
            accVar4.m = M04;
            accVar4.n = M05;
            arrayList.add(accVar4);
            this.largeEmojiRow = arrayList.size();
            acc i7 = acc.i(6, xd6.M0(2131748780, null));
            i7.L(qia.P0);
            arrayList.add(i7);
            this.dynamicPackOrder = arrayList.size();
            acc i8 = acc.i(7, xd6.M0(2131751296, null));
            i8.L(qia.W);
            arrayList.add(i8);
            arrayList.add(acc.C(xd6.M0(2131751295, null)));
        }
        if (b3 == 5) {
            acc i9 = acc.i(9, xd6.M0(2131744061, null));
            i9.L(qia.E);
            arrayList.add(i9);
            arrayList.add(acc.C(xd6.M0(2131744060, null)));
        }
        if (this.d.size() > 0) {
            jdcVar.V();
            if (b3 != 5) {
                i3 = (!this.e.isEmpty() && b3 == 0) ? 2131752075 : 2131752076;
                jdcVar.M();
                ArrayList arrayList5 = this.d;
                size = arrayList5.size();
                i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList5.get(i2);
                    i2++;
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                    int i10 = k7b.b;
                    acc K = acc.K(k7b.class);
                    K.H = tL_messages_stickerSet;
                    final byte b5 = 0;
                    K.E = new View.OnClickListener(this) { // from class: s7b
                        public final /* synthetic */ StickersActivity b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b6 = b5;
                            final StickersActivity stickersActivity = this.b;
                            switch (b6) {
                                case 0:
                                    stickersActivity.getClass();
                                    if (view != null && (view.getParent() instanceof l7b)) {
                                        l7b l7bVar = (l7b) view.getParent();
                                        final TLRPC.TL_messages_stickerSet stickersSet = l7bVar.getStickersSet();
                                        jw5 K2 = jw5.K(stickersActivity, l7bVar);
                                        final byte b7 = 0;
                                        K2.b(R.drawable.msg_archive, xd6.M0(2131744507, null), new Runnable() { // from class: u7b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b7) {
                                                    case 0:
                                                        stickersActivity.i0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.g0(tL_messages_stickerSet2)));
                                                            e31.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            ed4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.g0(tL_messages_stickerSet3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, xd6.M0(2131744495, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            ed4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.h0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, false);
                                        final byte b8 = 1;
                                        K2.l(R.drawable.msg_link, xd6.M0(2131744512, null), new Runnable() { // from class: u7b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b8) {
                                                    case 0:
                                                        stickersActivity.i0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.g0(tL_messages_stickerSet2)));
                                                            e31.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            ed4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.g0(tL_messages_stickerSet3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, xd6.M0(2131744495, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            ed4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.h0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        K2.b(R.drawable.msg_reorder, xd6.M0(2131744500, null), new u0b(stickersActivity, l7bVar, (byte) 6), false);
                                        final byte b9 = 2;
                                        K2.l(R.drawable.msg_share, xd6.M0(2131744495, null), new Runnable() { // from class: u7b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b9) {
                                                    case 0:
                                                        stickersActivity.i0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.g0(tL_messages_stickerSet2)));
                                                            e31.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            ed4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.g0(tL_messages_stickerSet3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, xd6.M0(2131744495, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            ed4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.h0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        final byte b10 = 3;
                                        K2.m(R.drawable.msg_delete, new Runnable() { // from class: u7b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b10) {
                                                    case 0:
                                                        stickersActivity.i0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.g0(tL_messages_stickerSet2)));
                                                            e31.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            ed4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.g0(tL_messages_stickerSet3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, xd6.M0(2131744495, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            ed4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.h0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, xd6.M0(2131744504, null), !stickersSet.set.official, true);
                                        K2.d0 = lq7.T2;
                                        K2.c0();
                                        break;
                                    }
                                    break;
                                case 1:
                                    stickersActivity.m0(view);
                                    break;
                                default:
                                    stickersActivity.l0(view);
                                    break;
                            }
                        }
                    };
                    K.F = new View.OnClickListener(this) { // from class: s7b
                        public final /* synthetic */ StickersActivity b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b6 = b;
                            final StickersActivity stickersActivity = this.b;
                            switch (b6) {
                                case 0:
                                    stickersActivity.getClass();
                                    if (view != null && (view.getParent() instanceof l7b)) {
                                        l7b l7bVar = (l7b) view.getParent();
                                        final TLRPC.TL_messages_stickerSet stickersSet = l7bVar.getStickersSet();
                                        jw5 K2 = jw5.K(stickersActivity, l7bVar);
                                        final byte b7 = 0;
                                        K2.b(R.drawable.msg_archive, xd6.M0(2131744507, null), new Runnable() { // from class: u7b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b7) {
                                                    case 0:
                                                        stickersActivity.i0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.g0(tL_messages_stickerSet2)));
                                                            e31.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            ed4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.g0(tL_messages_stickerSet3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, xd6.M0(2131744495, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            ed4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.h0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, false);
                                        final byte b8 = 1;
                                        K2.l(R.drawable.msg_link, xd6.M0(2131744512, null), new Runnable() { // from class: u7b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b8) {
                                                    case 0:
                                                        stickersActivity.i0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.g0(tL_messages_stickerSet2)));
                                                            e31.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            ed4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.g0(tL_messages_stickerSet3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, xd6.M0(2131744495, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            ed4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.h0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        K2.b(R.drawable.msg_reorder, xd6.M0(2131744500, null), new u0b(stickersActivity, l7bVar, (byte) 6), false);
                                        final byte b9 = 2;
                                        K2.l(R.drawable.msg_share, xd6.M0(2131744495, null), new Runnable() { // from class: u7b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b9) {
                                                    case 0:
                                                        stickersActivity.i0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.g0(tL_messages_stickerSet2)));
                                                            e31.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            ed4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.g0(tL_messages_stickerSet3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, xd6.M0(2131744495, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            ed4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.h0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        final byte b10 = 3;
                                        K2.m(R.drawable.msg_delete, new Runnable() { // from class: u7b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b10) {
                                                    case 0:
                                                        stickersActivity.i0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.g0(tL_messages_stickerSet2)));
                                                            e31.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            ed4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.g0(tL_messages_stickerSet3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, xd6.M0(2131744495, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            ed4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.h0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, xd6.M0(2131744504, null), !stickersSet.set.official, true);
                                        K2.d0 = lq7.T2;
                                        K2.c0();
                                        break;
                                    }
                                    break;
                                case 1:
                                    stickersActivity.m0(view);
                                    break;
                                default:
                                    stickersActivity.l0(view);
                                    break;
                            }
                        }
                    };
                    K.L(this.x.contains(Long.valueOf(tL_messages_stickerSet.set.id)));
                    arrayList.add(K);
                    arrayList5 = arrayList5;
                }
                jdcVar.L();
                jdcVar.U();
                if (b3 != 1) {
                    arrayList.add(acc.C(xd6.M0(2131748419, null)));
                } else if (b3 != 5) {
                    arrayList.add(acc.C(null));
                }
            }
            dp1.o(i3, null, arrayList);
            jdcVar.M();
            ArrayList arrayList52 = this.d;
            size = arrayList52.size();
            i2 = 0;
            while (i2 < size) {
            }
            jdcVar.L();
            jdcVar.U();
            if (b3 != 1) {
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
        if (b3 == 5) {
            if (!this.e.isEmpty()) {
                if (this.d.size() > 0) {
                    arrayList.add(acc.C(null));
                }
                dp1.o(2131750792, null, arrayList);
                ArrayList arrayList6 = this.e;
                int size5 = arrayList6.size();
                while (i < size5) {
                    Object obj2 = arrayList6.get(i);
                    i++;
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) obj2;
                    int i11 = n94.b;
                    acc K2 = acc.K(n94.class);
                    K2.H = stickerSetCovered;
                    K2.E = new View.OnClickListener(this) { // from class: s7b
                        public final /* synthetic */ StickersActivity b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b6 = b4;
                            final StickersActivity stickersActivity = this.b;
                            switch (b6) {
                                case 0:
                                    stickersActivity.getClass();
                                    if (view != null && (view.getParent() instanceof l7b)) {
                                        l7b l7bVar = (l7b) view.getParent();
                                        final TLRPC.TL_messages_stickerSet stickersSet = l7bVar.getStickersSet();
                                        jw5 K22 = jw5.K(stickersActivity, l7bVar);
                                        final byte b7 = 0;
                                        K22.b(R.drawable.msg_archive, xd6.M0(2131744507, null), new Runnable() { // from class: u7b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b7) {
                                                    case 0:
                                                        stickersActivity.i0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.g0(tL_messages_stickerSet2)));
                                                            e31.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            ed4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.g0(tL_messages_stickerSet3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, xd6.M0(2131744495, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            ed4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.h0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, false);
                                        final byte b8 = 1;
                                        K22.l(R.drawable.msg_link, xd6.M0(2131744512, null), new Runnable() { // from class: u7b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b8) {
                                                    case 0:
                                                        stickersActivity.i0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.g0(tL_messages_stickerSet2)));
                                                            e31.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            ed4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.g0(tL_messages_stickerSet3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, xd6.M0(2131744495, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            ed4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.h0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        K22.b(R.drawable.msg_reorder, xd6.M0(2131744500, null), new u0b(stickersActivity, l7bVar, (byte) 6), false);
                                        final byte b9 = 2;
                                        K22.l(R.drawable.msg_share, xd6.M0(2131744495, null), new Runnable() { // from class: u7b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b9) {
                                                    case 0:
                                                        stickersActivity.i0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.g0(tL_messages_stickerSet2)));
                                                            e31.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            ed4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.g0(tL_messages_stickerSet3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, xd6.M0(2131744495, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            ed4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.h0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        final byte b10 = 3;
                                        K22.m(R.drawable.msg_delete, new Runnable() { // from class: u7b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b10) {
                                                    case 0:
                                                        stickersActivity.i0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.g0(tL_messages_stickerSet2)));
                                                            e31.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            ed4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.g0(tL_messages_stickerSet3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, xd6.M0(2131744495, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            ed4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.h0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, xd6.M0(2131744504, null), !stickersSet.set.official, true);
                                        K22.d0 = lq7.T2;
                                        K22.c0();
                                        break;
                                    }
                                    break;
                                case 1:
                                    stickersActivity.m0(view);
                                    break;
                                default:
                                    stickersActivity.l0(view);
                                    break;
                            }
                        }
                    };
                    K2.u = arrayList3.contains(Long.valueOf(stickerSetCovered.set.id));
                    arrayList.add(K2);
                    b4 = 2;
                }
                if (z) {
                    acc c = acc.c(8, R.drawable.msg2_trending, xd6.M0(2131745058, null));
                    c.r = true;
                    arrayList.add(c);
                }
            }
            b2 = 5;
        } else {
            b2 = 5;
        }
        if (b3 == b2) {
            arrayList.add(acc.C(b0(xd6.M0(b3 == b2 ? 2131751142 : 2131744515, null))));
        }
    }

    public final ArrayList f0() {
        qu6 d0 = qu6.d0(this.currentAccount);
        ArrayList[] arrayListArr = d0.t0;
        if (this.s != 5) {
            return arrayListArr[0];
        }
        ArrayList arrayList = new ArrayList(arrayListArr[1]);
        int i = 0;
        while (i < arrayList.size()) {
            if (arrayList.get(i) == null || d0.D0(((TLRPC.StickerSetCovered) arrayList.get(i)).set.id, false)) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        return arrayList;
    }

    public final String g0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        Locale locale = Locale.US;
        StringBuilder sb = new StringBuilder("https://");
        sb.append(ef7.s1(this.currentAccount).N2);
        sb.append("/");
        return String.format(locale, b00.k(sb, tL_messages_stickerSet.set.emojis ? "addemoji" : "addstickers", "/%s"), tL_messages_stickerSet.set.short_name);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ra9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        int i = xrb.d6;
        arrayList.add(new xsb(this.a, 16, new Class[]{l7b.class, oqb.class, tob.class}, (Paint) null, (Drawable[]) null, (wsb) null, i));
        arrayList.add(new xsb(this.a, 0, new Class[]{tob.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, xrb.M6));
        arrayList.add(new xsb(this.a, 0, new Class[]{tob.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, xrb.N6));
        arrayList.add(new xsb(this.a, TLObject.FLAG_13, new Class[]{l7b.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, i));
        arrayList.add(new xsb(this.a, TLObject.FLAG_14, new Class[]{l7b.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, xrb.k7));
        m9c m9cVar = this.c;
        if (m9cVar != null) {
            arrayList.addAll(m9cVar.S());
        }
        return arrayList;
    }

    public final /* synthetic */ void h0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        qu6.d0(this.currentAccount).i2(getParentActivity(), tL_messages_stickerSet, 0, this, true, true);
    }

    public final /* synthetic */ void i0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        qu6.d0(this.currentAccount).i2(getParentActivity(), tL_messages_stickerSet, !tL_messages_stickerSet.set.archived ? 1 : 2, this, true, true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j0(int i, ArrayList arrayList) {
        final byte b;
        ArrayList[] arrayListArr;
        int i2;
        int i3;
        d0();
        final qu6 d0 = qu6.d0(this.currentAccount);
        int i4 = 1;
        int i5 = i == 1 ? 0 : 1;
        long[] jArr = d0.Y;
        ArrayList[] arrayListArr2 = d0.H;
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
                    d0.J.l(tL_messages_stickerSet.set.id);
                    d0.K.l(tL_messages_stickerSet.set.id);
                    d0.O.remove(tL_messages_stickerSet.set.short_name);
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
        long s = qu6.s(arrayListArr3[b]);
        jArr[b] = s;
        d0.N1(b, d0.Z[b], s, arrayListArr3[b]);
        lq7 notificationCenter = d0.getNotificationCenter();
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(b);
        objArr[z ? 1 : 0] = Boolean.TRUE;
        notificationCenter.k(lq7.x0, objArr);
        TLRPC.TL_messages_toggleStickerSets tL_messages_toggleStickerSets = new TLRPC.TL_messages_toggleStickerSets();
        tL_messages_toggleStickerSets.stickersets = arrayList2;
        if (i8 == 0) {
            tL_messages_toggleStickerSets.uninstall = z;
        } else if (i8 == z) {
            tL_messages_toggleStickerSets.archive = z;
        }
        d0.getConnectionsManager().sendRequest(tL_messages_toggleStickerSets, new RequestDelegate() { // from class: qs6
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                final qu6 qu6Var = qu6.this;
                boolean z2 = i8;
                final StickersActivity stickersActivity = this;
                final byte b3 = b;
                final int i9 = z2 ? 1 : 0;
                hl.d3(new Runnable() { // from class: jt6
                    @Override // java.lang.Runnable
                    public final void run() {
                        qu6 qu6Var2 = qu6.this;
                        boolean z3 = i9;
                        byte b4 = b3;
                        if (!z3) {
                            qu6Var2.c1(b4, false, true);
                            return;
                        }
                        TLObject tLObject2 = tLObject;
                        if (tLObject2 instanceof TLRPC.TL_messages_stickerSetInstallResultArchive) {
                            qu6Var2.D1(stickersActivity, true, b4, (TLRPC.TL_messages_stickerSetInstallResultArchive) tLObject2);
                        }
                        qu6Var2.d1(b4, false, false, true, null);
                    }
                });
            }
        });
    }

    public final void k0(acc accVar, View view) {
        Object obj = accVar.H;
        if (obj instanceof TLRPC.TL_messages_stickerSet) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
            if (!this.x.isEmpty()) {
                q0((l7b) view);
                return;
            }
            ArrayList<TLRPC.Document> arrayList = tL_messages_stickerSet.documents;
            if (arrayList == null || arrayList.isEmpty()) {
                return;
            }
            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
            if (stickerSet == null || !stickerSet.emojis) {
                showDialog(new p8b(getParentActivity(), this, null, tL_messages_stickerSet, null, null));
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
            TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet.set;
            tL_inputStickerSetID.id = stickerSet2.id;
            tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
            arrayList2.add(tL_inputStickerSetID);
            showDialog(new xy3(this, getParentActivity(), getResourceProvider(), arrayList2));
        }
        boolean z = obj instanceof TLRPC.StickerSetCovered;
        byte b = this.s;
        if (z) {
            TLRPC.TL_inputStickerSetID tL_inputStickerSetID2 = new TLRPC.TL_inputStickerSetID();
            TLRPC.StickerSet stickerSet3 = ((TLRPC.StickerSetCovered) obj).set;
            tL_inputStickerSetID2.id = stickerSet3.id;
            tL_inputStickerSetID2.access_hash = stickerSet3.access_hash;
            if (b != 5) {
                showDialog(new p8b(getParentActivity(), this, tL_inputStickerSetID2, null, null, null));
                return;
            }
            ArrayList arrayList3 = new ArrayList(1);
            arrayList3.add(tL_inputStickerSetID2);
            showDialog(new xy3(this, getParentActivity(), getResourceProvider(), arrayList3));
            return;
        }
        byte b2 = 10;
        switch (accVar.d) {
            case 1:
            case 8:
                if (b == 5) {
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList f0 = f0();
                    if (f0 != null) {
                        for (int i = 0; i < f0.size(); i++) {
                            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) f0.get(i);
                            if (stickerSetCovered != null && stickerSetCovered.set != null) {
                                TLRPC.TL_inputStickerSetID tL_inputStickerSetID3 = new TLRPC.TL_inputStickerSetID();
                                TLRPC.StickerSet stickerSet4 = stickerSetCovered.set;
                                tL_inputStickerSetID3.id = stickerSet4.id;
                                tL_inputStickerSetID3.access_hash = stickerSet4.access_hash;
                                arrayList4.add(tL_inputStickerSetID3);
                            }
                        }
                    }
                    qu6.d0(this.currentAccount).f1(true, true);
                    showDialog(new xy3(this, getParentActivity(), getResourceProvider(), arrayList4));
                    break;
                } else {
                    m9c m9cVar = new m9c(getParentActivity(), this, new aac(getParentActivity(), new x7b(this), new TLRPC.StickerSetCovered[10], new LongSparseArray(), new LongSparseArray(), null, null), null);
                    this.c = m9cVar;
                    m9cVar.show();
                    break;
                }
                break;
            case 2:
                presentFragment(new hs(b));
                break;
            case 3:
                presentFragment(new StickersActivity(5, null));
                break;
            case 4:
                presentFragment(new b89());
                break;
            case 5:
                jw5 K = jw5.K(this, view);
                K.h(new vc(view, (byte) 8), xd6.M0(2131744046, null), qia.D == 0);
                K.h(new vc(view, (byte) 9), xd6.M0(2131744045, null), qia.D == 1);
                K.h(new vc(view, b2), xd6.M0(2131744044, null), qia.D == 2);
                K.c0();
                break;
            case 6:
                qia.P0 = !qia.P0;
                SharedPreferences.Editor edit = ef7.e1().edit();
                edit.putBoolean("allowBigEmoji", qia.P0);
                edit.apply();
                ((tob) view).setChecked(qia.P0);
                break;
            case 7:
                qia.N();
                ((tob) view).setChecked(qia.W);
                break;
            case 9:
                qia.E = !qia.E;
                SharedPreferences.Editor edit2 = ef7.e1().edit();
                edit2.putBoolean("suggestAnimatedEmoji", qia.E);
                edit2.apply();
                ((tob) view).setChecked(qia.E);
                break;
        }
    }

    public final void l0(View view) {
        o94 o94Var = (o94) view.getParent();
        TLRPC.StickerSetCovered stickerSet = o94Var.getStickerSet();
        Long valueOf = Long.valueOf(stickerSet.set.id);
        ArrayList arrayList = this.f;
        if (arrayList.contains(valueOf)) {
            return;
        }
        arrayList.add(Long.valueOf(stickerSet.set.id));
        o94Var.f.a(true, true);
        boolean z = o94Var.w;
        int i = this.currentAccount;
        if (z) {
            qu6.d0(i).i2(getParentActivity(), stickerSet, 0, this, false, false);
        } else {
            qu6.d0(i).i2(getParentActivity(), stickerSet, 2, this, false, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6, types: [org.telegram.tgnet.TLRPC$StickerSetCovered] */
    /* JADX WARN: Type inference failed for: r12v9 */
    public final void m0(View view) {
        l7b l7bVar;
        TLRPC.TL_messages_stickerSet stickersSet;
        ?? r12;
        if (view == null || !(view.getParent() instanceof ViewGroup)) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (!(viewGroup.getParent() instanceof l7b) || (stickersSet = (l7bVar = (l7b) viewGroup.getParent()).getStickersSet()) == null || stickersSet.set == null) {
            return;
        }
        int i = 0;
        if (l7bVar.E != view) {
            if (l7bVar.F == view) {
                qu6.d0(this.currentAccount).i2(getParentActivity(), stickersSet, 0, this, false, true);
                return;
            } else {
                if (l7bVar.G == view) {
                    showDialog(new io8((org.telegram.ui.ActionBar.e) this, 11, false));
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
        qu6.d0(this.currentAccount).i2(getParentActivity(), r12 == 0 ? stickersSet : r12, 2, this, false, false);
    }

    public final void n0(int i) {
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
                    sb.append(g0(tL_messages_stickerSet));
                }
            }
            String sb2 = sb.toString();
            dia H0 = dia.H0(this.fragmentView.getContext(), null, sb2, false, sb2);
            H0.n2 = new es8(this, (byte) 20);
            H0.show();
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
                        alertDialog$Builder.a.S = xd6.a0(null, null, 2131751451, xd6.G(size3, "StickerSets", new Object[0]));
                        alertDialog$Builder.a.U = xd6.a0(null, null, 2131751450, Integer.valueOf(size3));
                        M0 = xd6.M0(2131751555, null);
                    } else {
                        alertDialog$Builder.a.S = xd6.a0(null, null, 2131754127, xd6.G(size3, "StickerSets", new Object[0]));
                        alertDialog$Builder.a.U = xd6.a0(null, null, 2131754126, Integer.valueOf(size3));
                        M0 = xd6.M0(2131754157, null);
                    }
                    alertDialog$Builder.j(M0, new bf(this, arrayList, i, (byte) 17));
                    alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                    id idVar = alertDialog$Builder.a;
                    showDialog(idVar);
                    if (i != 1 || (textView = (TextView) idVar.c(-1)) == null) {
                        return;
                    }
                    vsb.X(textView, xrb.q7, null);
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
                        qu6.d0(this.currentAccount).i2(getParentActivity(), tL_messages_stickerSet3, !tL_messages_stickerSet3.set.archived ? 1 : 2, stickersActivity, true, true);
                    } else {
                        stickersActivity = this;
                        if (i == 1) {
                            qu6.d0(stickersActivity.currentAccount).i2(stickersActivity.getParentActivity(), tL_messages_stickerSet3, 0, stickersActivity, true, true);
                        } else if (i == 2) {
                            try {
                                Intent intent = new Intent("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", stickersActivity.g0(tL_messages_stickerSet3));
                                stickersActivity.getParentActivity().startActivityForResult(Intent.createChooser(intent, xd6.M0(2131744495, null)), 500);
                            } catch (Exception e) {
                                ed4.g(e, true);
                            }
                        } else if (i == 3) {
                            try {
                                ((ClipboardManager) org.telegram.messenger.a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity.g0(tL_messages_stickerSet3)));
                                e31.j(stickersActivity).j();
                            } catch (Exception e2) {
                                ed4.g(e2, true);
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
                            stickersActivity.c0();
                        }
                    }
                }
                stickersActivity.d0();
            }
        }
    }

    public final void o0() {
        if (this.r) {
            this.r = false;
            qu6 d0 = qu6.d0(this.currentAccount);
            long[] jArr = d0.Y;
            ArrayList[] arrayListArr = d0.H;
            byte b = this.s;
            jArr[b] = qu6.s(arrayListArr[b]);
            this.n++;
            TLRPC.TL_messages_reorderStickerSets tL_messages_reorderStickerSets = new TLRPC.TL_messages_reorderStickerSets();
            tL_messages_reorderStickerSets.masks = b == 1;
            tL_messages_reorderStickerSets.emojis = b == 5;
            int i = 0;
            while (i < this.d.size()) {
                i = rse.c(i, 1, ((TLRPC.TL_messages_stickerSet) this.d.get(i)).set.id, tL_messages_reorderStickerSets.order);
            }
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_reorderStickerSets, new pt9(this, (byte) 6));
            lq7.f(this.currentAccount).k(lq7.x0, Integer.valueOf(b), Boolean.TRUE);
            if (qia.W) {
                qia.N();
                e31.b0(this).I(R.raw.filter_reorder, xd6.M0(2131751294, null), xd6.M0(2131751293, null)).j();
                this.a.g3.O(true);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (this.x.isEmpty()) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        d0();
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        qu6 d0 = qu6.d0(this.currentAccount);
        byte b = this.s;
        d0.D(b);
        if (b == 0) {
            qu6.d0(this.currentAccount).z();
            qu6.d0(this.currentAccount).D(1);
            qu6.d0(this.currentAccount).D(5);
        } else if (b == 6) {
            qu6.d0(this.currentAccount).y();
            lq7.f(this.currentAccount).b(this, lq7.A0);
        }
        lq7.f(this.currentAccount).b(this, lq7.x0);
        lq7.f(this.currentAccount).b(this, lq7.Z0);
        lq7.f(this.currentAccount).b(this, lq7.z0);
        lq7.f(this.currentAccount).b(this, lq7.i5);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.s == 6) {
            lq7.f(this.currentAccount).n(this, lq7.A0);
        }
        lq7.f(this.currentAccount).n(this, lq7.x0);
        lq7.f(this.currentAccount).n(this, lq7.Z0);
        lq7.f(this.currentAccount).n(this, lq7.z0);
        lq7.f(this.currentAccount).n(this, lq7.i5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        odc odcVar = this.a;
        if (odcVar != null) {
            odcVar.g3.O(true);
        }
    }

    public final void p0(View view) {
        if (view instanceof oqb) {
            oqb oqbVar = (oqb) view;
            String S = qu6.d0(this.currentAccount).S();
            if (S != null) {
                if (S.startsWith("animated_")) {
                    try {
                        wl m = wl.m(this.currentAccount, Long.parseLong(S.substring(9)), null, 2);
                        m.b(oqbVar.getValueBackupImageView());
                        oqbVar.getValueBackupImageView().setImageDrawable(m);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) qu6.d0(this.currentAccount).r.get(S);
                if (tL_availableReaction != null) {
                    oqbVar.getValueBackupImageView().getImageReceiver().d0(mp5.b(tL_availableReaction.center_icon), "100_100_lastreactframe", yp3.d(tL_availableReaction.static_icon.thumbs, xrb.a7, 1.0f, false), "webp", tL_availableReaction, 1);
                }
            }
        }
    }

    public final void q0(l7b l7bVar) {
        TLRPC.TL_messages_stickerSet stickersSet = l7bVar.getStickersSet();
        if (stickersSet == null) {
            return;
        }
        Long valueOf = Long.valueOf(stickersSet.set.id);
        HashSet hashSet = this.x;
        if (hashSet.contains(valueOf)) {
            hashSet.remove(Long.valueOf(stickersSet.set.id));
            l7bVar.b(false, true);
        } else {
            hashSet.add(Long.valueOf(stickersSet.set.id));
            l7bVar.b(true, true);
        }
        this.a.g3.O(true);
        c0();
    }

    public final void r0(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Object obj2 = ((acc) obj).H;
            if (obj2 instanceof TLRPC.TL_messages_stickerSet) {
                arrayList2.add((TLRPC.TL_messages_stickerSet) obj2);
            }
        }
        this.d = arrayList2;
        this.r = true;
        Collections.sort(qu6.d0(this.currentAccount).t0(this.s), new kz0(this, (byte) 8));
        t7b t7bVar = this.y;
        hl.r(t7bVar);
        hl.e3(t7bVar, 1000L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
