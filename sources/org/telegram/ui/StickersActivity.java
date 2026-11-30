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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public class StickersActivity extends org.telegram.ui.ActionBar.e implements ap7 {
    public hcc a;
    private int archivedRow;
    public xf2 b;
    public f8c c;
    public ArrayList d;
    private int dynamicPackOrder;
    public ArrayList e;
    public final ArrayList f;
    private int featuredRow;
    public doa h;
    private int largeEmojiRow;
    public int n;
    public boolean r;
    public final byte s;
    private int suggestRow;
    public ArrayList w;
    public final HashSet x;
    public final n6b y;

    /* JADX WARN: Multi-variable type inference failed */
    public StickersActivity(int i, ArrayList arrayList) {
        super(null);
        this.f = new ArrayList();
        this.x = new HashSet();
        this.y = new n6b(this, (byte) 0);
        this.s = i;
        this.w = arrayList;
    }

    public final CharSequence a0(String str) {
        int indexOf = str.indexOf("@stickers");
        if (indexOf != -1) {
            try {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                spannableStringBuilder.setSpan(new ui((Object) this, (byte) 3), indexOf, indexOf + 9, 18);
                return spannableStringBuilder;
            } catch (Exception e) {
                yc4.g(e, true);
            }
        }
        return str;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(pqb.Li));
        hashSet.add(Integer.valueOf(pqb.Mi));
        hashSet.add(Integer.valueOf(pqb.z6));
        hashSet.add(Integer.valueOf(pqb.G6));
        hashSet.add(Integer.valueOf(pqb.I6));
        hashSet.add(Integer.valueOf(pqb.J6));
        hashSet.add(Integer.valueOf(pqb.B6));
        hashSet.add(Integer.valueOf(pqb.d7));
        hashSet.add(Integer.valueOf(pqb.i6));
        hashSet.add(Integer.valueOf(pqb.z8));
        hashSet.add(Integer.valueOf(pqb.y8));
        hashSet.add(Integer.valueOf(pqb.t8));
        hashSet.add(Integer.valueOf(pqb.A8));
        hashSet.add(Integer.valueOf(pqb.v8));
        hashSet.add(Integer.valueOf(pqb.s8));
    }

    public final void b0() {
        HashSet hashSet = this.x;
        int size = hashSet.size();
        boolean z = this.simpleActionBar.z();
        int i = 0;
        if (size <= 0) {
            if (z) {
                this.simpleActionBar.y();
                this.a.C1(false);
                n0();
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
        this.simpleActionBar.H(size, z);
        if (z) {
            return;
        }
        this.simpleActionBar.L();
        this.a.C1(true);
        if (kha.Q || this.s == 5) {
            return;
        }
        kha.Q = true;
        SharedPreferences.Editor edit = ce7.e1().edit();
        edit.putBoolean("stickersReorderingHintUsed", kha.Q);
        edit.apply();
        w21.g(this, new cd9(getParentActivity(), sc6.M0(2131744499, null)), 3250).j();
    }

    public final void c0() {
        this.x.clear();
        this.a.g3.O(true);
        b0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        ArrayList arrayList;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new gd0(false));
        byte b = this.s;
        if (b == 0) {
            this.simpleActionBar.setTitle(sc6.M0(2131744506, null));
        } else if (b == 1) {
            this.simpleActionBar.setTitle(sc6.M0(2131748425, null));
        } else if (b == 5) {
            this.simpleActionBar.setTitle(sc6.M0(2131751153, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new xp8(this, (byte) 18));
        coa r = this.simpleActionBar.r();
        r.b(2, R.drawable.msg_share, null, null, gl.M(54.0f), null);
        r.b(0, R.drawable.msg_archive, null, null, gl.M(54.0f), null);
        this.h = r.b(1, R.drawable.msg_delete, null, null, gl.M(54.0f), null);
        if (b != 5 || (arrayList = this.w) == null) {
            this.d = new ArrayList(ce7.s1(this.currentAccount).w0(ot6.d0(this.currentAccount).t0(b)));
        } else {
            this.d = arrayList;
        }
        this.e = e0();
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        final byte b2 = 0;
        hcc hccVar = new hcc(this, new zec(this) { // from class: p6b
            public final /* synthetic */ StickersActivity b;

            {
                this.b = this;
            }

            @Override // zec
            public final void a(Object obj, Object obj2) {
                byte b3 = b2;
                StickersActivity stickersActivity = this.b;
                switch (b3) {
                    case 0:
                        stickersActivity.d0((ArrayList) obj, (ccc) obj2);
                        break;
                    default:
                        ((Integer) obj).getClass();
                        stickersActivity.q0((ArrayList) obj2);
                        break;
                }
            }
        }, new q6b(this), new q6b(this));
        this.a = hccVar;
        hccVar.u1();
        this.a.setFocusable(true);
        this.a.setSectionsDrawBackground(true);
        this.a.setTag(7);
        final byte b3 = 1;
        this.a.H1(new zec(this) { // from class: p6b
            public final /* synthetic */ StickersActivity b;

            {
                this.b = this;
            }

            @Override // zec
            public final void a(Object obj, Object obj2) {
                byte b32 = b3;
                StickersActivity stickersActivity = this.b;
                switch (b32) {
                    case 0:
                        stickersActivity.d0((ArrayList) obj, (ccc) obj2);
                        break;
                    default:
                        ((Integer) obj).getClass();
                        stickersActivity.q0((ArrayList) obj2);
                        break;
                }
            }
        }, false);
        xf2 xf2Var = new xf2((byte) 6, this, null == true ? 1 : 0);
        this.b = xf2Var;
        xf2Var.i1(1);
        this.a.setLayoutManager(this.b);
        frameLayout.addView(this.a, que.c(-1.0f, -1));
        return this.fragmentView;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x028c A[LOOP:1: B:62:0x028a->B:63:0x028c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d0(ArrayList arrayList, ccc cccVar) {
        ArrayList arrayList2;
        ArrayList arrayList3;
        final byte b;
        int i;
        boolean z;
        byte b2;
        int size;
        int i2;
        int i3;
        ot6 d0 = ot6.d0(this.currentAccount);
        hcc hccVar = this.a;
        byte b3 = this.s;
        if (hccVar == null || (!hccVar.k3 && !this.r && this.n <= 0)) {
            if (b3 == 5) {
                ArrayList arrayList4 = new ArrayList(ce7.s1(this.currentAccount).w0(d0.t0(b3)));
                this.w = arrayList4;
                this.d = arrayList4;
            } else {
                this.d = new ArrayList(ce7.s1(this.currentAccount).w0(d0.t0(b3)));
            }
        }
        this.e = new ArrayList(e0());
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
            arrayList.add(tac.d(1, R.drawable.msg2_trending, sc6.M0(2131750790, null), size3 > 0 ? sc6.E(size3, ',') : ""));
            if (i5 > 0) {
                this.archivedRow = arrayList.size();
                if (b3 == 0) {
                    arrayList.add(tac.d(2, R.drawable.msg2_archived_stickers, sc6.M0(2131754113, null), sc6.E(i5, ',')));
                } else {
                    b3 = b3;
                    arrayList.add(tac.f(sc6.M0(b3 == 5 ? 2131754119 : 2131754118, null), sc6.E(i5, ','), 2));
                    arrayList.size();
                    String M0 = sc6.M0(2131751153, null);
                    String E = size4 > 0 ? sc6.E(size4, ',') : "";
                    tac tacVar = new tac(43);
                    tacVar.d = 3;
                    tacVar.k = R.drawable.msg2_smile_status;
                    tacVar.m = M0;
                    tacVar.n = E;
                    arrayList.add(tacVar);
                }
            }
            b3 = b3;
            arrayList.size();
            String M02 = sc6.M0(2131751153, null);
            if (size4 > 0) {
            }
            tac tacVar2 = new tac(43);
            tacVar2.d = 3;
            tacVar2.k = R.drawable.msg2_smile_status;
            tacVar2.m = M02;
            tacVar2.n = E;
            arrayList.add(tacVar2);
        } else if (i5 > 0) {
            this.archivedRow = arrayList.size();
            if (b3 == 0) {
                arrayList.add(tac.d(2, R.drawable.msg2_archived_stickers, sc6.M0(2131754113, null), sc6.E(i5, ',')));
            } else {
                arrayList.add(tac.f(sc6.M0(b3 == 5 ? 2131754119 : 2131754118, null), sc6.E(i5, ','), 2));
            }
            if (b3 == 1) {
                arrayList.add(tac.C(sc6.M0(2131754114, null)));
            }
        }
        if (b3 == 0) {
            arrayList.size();
            String M03 = sc6.M0(2131751307, null);
            tac tacVar3 = new tac(43);
            tacVar3.d = 4;
            tacVar3.k = R.drawable.msg2_reactions2;
            tacVar3.m = M03;
            tacVar3.G = new ak9(this, (byte) 13);
            arrayList.add(tacVar3);
            arrayList.add(tac.C(a0(sc6.M0(b3 == 5 ? 2131751142 : 2131744515, null))));
            arrayList.add(tac.u(sc6.M0(2131744496, null)));
            this.suggestRow = arrayList.size();
            String M04 = sc6.M0(2131744047, null);
            int i6 = kha.D;
            String M05 = i6 != 0 ? i6 != 1 ? sc6.M0(2131744044, null) : sc6.M0(2131744045, null) : sc6.M0(2131744046, null);
            tac tacVar4 = new tac(43);
            tacVar4.d = 5;
            tacVar4.m = M04;
            tacVar4.n = M05;
            arrayList.add(tacVar4);
            this.largeEmojiRow = arrayList.size();
            tac i7 = tac.i(6, sc6.M0(2131748780, null));
            i7.L(kha.P0);
            arrayList.add(i7);
            this.dynamicPackOrder = arrayList.size();
            tac i8 = tac.i(7, sc6.M0(2131751296, null));
            i8.L(kha.W);
            arrayList.add(i8);
            arrayList.add(tac.C(sc6.M0(2131751295, null)));
        }
        if (b3 == 5) {
            tac i9 = tac.i(9, sc6.M0(2131744061, null));
            i9.L(kha.E);
            arrayList.add(i9);
            arrayList.add(tac.C(sc6.M0(2131744060, null)));
        }
        if (this.d.size() > 0) {
            cccVar.V();
            if (b3 != 5) {
                i3 = (!this.e.isEmpty() && b3 == 0) ? 2131752075 : 2131752076;
                cccVar.M();
                ArrayList arrayList5 = this.d;
                size = arrayList5.size();
                i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList5.get(i2);
                    i2++;
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                    int i10 = e6b.b;
                    tac K = tac.K(e6b.class);
                    K.H = tL_messages_stickerSet;
                    final byte b5 = 0;
                    K.E = new View.OnClickListener(this) { // from class: m6b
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
                                    if (view != null && (view.getParent() instanceof f6b)) {
                                        f6b f6bVar = (f6b) view.getParent();
                                        final TLRPC.TL_messages_stickerSet stickersSet = f6bVar.getStickersSet();
                                        gv5 K2 = gv5.K(stickersActivity, f6bVar);
                                        final byte b7 = 0;
                                        K2.b(R.drawable.msg_archive, sc6.M0(2131744507, null), new Runnable() { // from class: o6b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b7) {
                                                    case 0:
                                                        stickersActivity.h0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.f0(tL_messages_stickerSet2)));
                                                            e31.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            yc4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.f0(tL_messages_stickerSet3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, sc6.M0(2131744495, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            yc4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.g0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, false);
                                        final byte b8 = 1;
                                        K2.l(R.drawable.msg_link, sc6.M0(2131744512, null), new Runnable() { // from class: o6b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b8) {
                                                    case 0:
                                                        stickersActivity.h0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.f0(tL_messages_stickerSet2)));
                                                            e31.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            yc4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.f0(tL_messages_stickerSet3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, sc6.M0(2131744495, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            yc4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.g0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        K2.b(R.drawable.msg_reorder, sc6.M0(2131744500, null), new h0b(stickersActivity, f6bVar, (byte) 5), false);
                                        final byte b9 = 2;
                                        K2.l(R.drawable.msg_share, sc6.M0(2131744495, null), new Runnable() { // from class: o6b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b9) {
                                                    case 0:
                                                        stickersActivity.h0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.f0(tL_messages_stickerSet2)));
                                                            e31.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            yc4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.f0(tL_messages_stickerSet3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, sc6.M0(2131744495, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            yc4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.g0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        final byte b10 = 3;
                                        K2.m(R.drawable.msg_delete, new Runnable() { // from class: o6b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b10) {
                                                    case 0:
                                                        stickersActivity.h0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.f0(tL_messages_stickerSet2)));
                                                            e31.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            yc4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.f0(tL_messages_stickerSet3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, sc6.M0(2131744495, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            yc4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.g0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, sc6.M0(2131744504, null), !stickersSet.set.official, true);
                                        K2.d0 = ep7.T2;
                                        K2.c0();
                                        break;
                                    }
                                    break;
                                case 1:
                                    stickersActivity.l0(view);
                                    break;
                                default:
                                    stickersActivity.k0(view);
                                    break;
                            }
                        }
                    };
                    K.F = new View.OnClickListener(this) { // from class: m6b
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
                                    if (view != null && (view.getParent() instanceof f6b)) {
                                        f6b f6bVar = (f6b) view.getParent();
                                        final TLRPC.TL_messages_stickerSet stickersSet = f6bVar.getStickersSet();
                                        gv5 K2 = gv5.K(stickersActivity, f6bVar);
                                        final byte b7 = 0;
                                        K2.b(R.drawable.msg_archive, sc6.M0(2131744507, null), new Runnable() { // from class: o6b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b7) {
                                                    case 0:
                                                        stickersActivity.h0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.f0(tL_messages_stickerSet2)));
                                                            e31.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            yc4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.f0(tL_messages_stickerSet3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, sc6.M0(2131744495, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            yc4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.g0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, false);
                                        final byte b8 = 1;
                                        K2.l(R.drawable.msg_link, sc6.M0(2131744512, null), new Runnable() { // from class: o6b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b8) {
                                                    case 0:
                                                        stickersActivity.h0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.f0(tL_messages_stickerSet2)));
                                                            e31.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            yc4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.f0(tL_messages_stickerSet3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, sc6.M0(2131744495, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            yc4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.g0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        K2.b(R.drawable.msg_reorder, sc6.M0(2131744500, null), new h0b(stickersActivity, f6bVar, (byte) 5), false);
                                        final byte b9 = 2;
                                        K2.l(R.drawable.msg_share, sc6.M0(2131744495, null), new Runnable() { // from class: o6b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b9) {
                                                    case 0:
                                                        stickersActivity.h0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.f0(tL_messages_stickerSet2)));
                                                            e31.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            yc4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.f0(tL_messages_stickerSet3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, sc6.M0(2131744495, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            yc4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.g0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        final byte b10 = 3;
                                        K2.m(R.drawable.msg_delete, new Runnable() { // from class: o6b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b10) {
                                                    case 0:
                                                        stickersActivity.h0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.f0(tL_messages_stickerSet2)));
                                                            e31.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            yc4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.f0(tL_messages_stickerSet3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, sc6.M0(2131744495, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            yc4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.g0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, sc6.M0(2131744504, null), !stickersSet.set.official, true);
                                        K2.d0 = ep7.T2;
                                        K2.c0();
                                        break;
                                    }
                                    break;
                                case 1:
                                    stickersActivity.l0(view);
                                    break;
                                default:
                                    stickersActivity.k0(view);
                                    break;
                            }
                        }
                    };
                    K.L(this.x.contains(Long.valueOf(tL_messages_stickerSet.set.id)));
                    arrayList.add(K);
                    arrayList5 = arrayList5;
                }
                cccVar.L();
                cccVar.U();
                if (b3 != 1) {
                    arrayList.add(tac.C(sc6.M0(2131748419, null)));
                } else if (b3 != 5) {
                    arrayList.add(tac.C(null));
                }
            }
            dp1.o(i3, null, arrayList);
            cccVar.M();
            ArrayList arrayList52 = this.d;
            size = arrayList52.size();
            i2 = 0;
            while (i2 < size) {
            }
            cccVar.L();
            cccVar.U();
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
                    arrayList.add(tac.C(null));
                }
                dp1.o(2131750792, null, arrayList);
                ArrayList arrayList6 = this.e;
                int size5 = arrayList6.size();
                while (i < size5) {
                    Object obj2 = arrayList6.get(i);
                    i++;
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) obj2;
                    int i11 = l94.b;
                    tac K2 = tac.K(l94.class);
                    K2.H = stickerSetCovered;
                    K2.E = new View.OnClickListener(this) { // from class: m6b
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
                                    if (view != null && (view.getParent() instanceof f6b)) {
                                        f6b f6bVar = (f6b) view.getParent();
                                        final TLRPC.TL_messages_stickerSet stickersSet = f6bVar.getStickersSet();
                                        gv5 K22 = gv5.K(stickersActivity, f6bVar);
                                        final byte b7 = 0;
                                        K22.b(R.drawable.msg_archive, sc6.M0(2131744507, null), new Runnable() { // from class: o6b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b7) {
                                                    case 0:
                                                        stickersActivity.h0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.f0(tL_messages_stickerSet2)));
                                                            e31.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            yc4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.f0(tL_messages_stickerSet3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, sc6.M0(2131744495, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            yc4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.g0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, false);
                                        final byte b8 = 1;
                                        K22.l(R.drawable.msg_link, sc6.M0(2131744512, null), new Runnable() { // from class: o6b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b8) {
                                                    case 0:
                                                        stickersActivity.h0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.f0(tL_messages_stickerSet2)));
                                                            e31.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            yc4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.f0(tL_messages_stickerSet3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, sc6.M0(2131744495, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            yc4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.g0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        K22.b(R.drawable.msg_reorder, sc6.M0(2131744500, null), new h0b(stickersActivity, f6bVar, (byte) 5), false);
                                        final byte b9 = 2;
                                        K22.l(R.drawable.msg_share, sc6.M0(2131744495, null), new Runnable() { // from class: o6b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b9) {
                                                    case 0:
                                                        stickersActivity.h0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.f0(tL_messages_stickerSet2)));
                                                            e31.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            yc4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.f0(tL_messages_stickerSet3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, sc6.M0(2131744495, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            yc4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.g0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        final byte b10 = 3;
                                        K22.m(R.drawable.msg_delete, new Runnable() { // from class: o6b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b10) {
                                                    case 0:
                                                        stickersActivity.h0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.f0(tL_messages_stickerSet2)));
                                                            e31.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            yc4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.f0(tL_messages_stickerSet3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, sc6.M0(2131744495, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            yc4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.g0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, sc6.M0(2131744504, null), !stickersSet.set.official, true);
                                        K22.d0 = ep7.T2;
                                        K22.c0();
                                        break;
                                    }
                                    break;
                                case 1:
                                    stickersActivity.l0(view);
                                    break;
                                default:
                                    stickersActivity.k0(view);
                                    break;
                            }
                        }
                    };
                    K2.u = arrayList3.contains(Long.valueOf(stickerSetCovered.set.id));
                    arrayList.add(K2);
                    b4 = 2;
                }
                if (z) {
                    tac c = tac.c(8, R.drawable.msg2_trending, sc6.M0(2131745058, null));
                    c.r = true;
                    arrayList.add(c);
                }
            }
            b2 = 5;
        } else {
            b2 = 5;
        }
        if (b3 == b2) {
            arrayList.add(tac.C(a0(sc6.M0(b3 == b2 ? 2131751142 : 2131744515, null))));
        }
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ep7.x0;
        byte b = this.s;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == b) {
                this.f.clear();
            }
            this.a.g3.O(true);
        } else if (i == ep7.z0 || i == ep7.A0) {
            this.a.g3.O(true);
        } else if (i == ep7.Z0 && ((Integer) objArr[0]).intValue() == b) {
            this.a.g3.O(true);
        }
    }

    public final ArrayList e0() {
        ot6 d0 = ot6.d0(this.currentAccount);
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

    public final String f0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        Locale locale = Locale.US;
        StringBuilder sb = new StringBuilder("https://");
        sb.append(ce7.s1(this.currentAccount).N2);
        sb.append("/");
        return String.format(locale, b00.k(sb, tL_messages_stickerSet.set.emojis ? "addemoji" : "addstickers", "/%s"), tL_messages_stickerSet.set.short_name);
    }

    public final /* synthetic */ void g0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        ot6.d0(this.currentAccount).i2(getParentActivity(), tL_messages_stickerSet, 0, this, true, true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final l99 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        int i = pqb.d6;
        arrayList.add(new prb(this.a, 16, new Class[]{f6b.class, gpb.class, lnb.class}, (Paint) null, (Drawable[]) null, (orb) null, i));
        arrayList.add(new prb(this.a, 0, new Class[]{lnb.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, pqb.M6));
        arrayList.add(new prb(this.a, 0, new Class[]{lnb.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, pqb.N6));
        arrayList.add(new prb(this.a, TLObject.FLAG_13, new Class[]{f6b.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, i));
        arrayList.add(new prb(this.a, TLObject.FLAG_14, new Class[]{f6b.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, pqb.k7));
        f8c f8cVar = this.c;
        if (f8cVar != null) {
            arrayList.addAll(f8cVar.S());
        }
        return arrayList;
    }

    public final /* synthetic */ void h0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        ot6.d0(this.currentAccount).i2(getParentActivity(), tL_messages_stickerSet, !tL_messages_stickerSet.set.archived ? 1 : 2, this, true, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void i0(int i, ArrayList arrayList) {
        final byte b;
        ArrayList[] arrayListArr;
        int i2;
        int i3;
        c0();
        final ot6 d0 = ot6.d0(this.currentAccount);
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
        long s = ot6.s(arrayListArr3[b]);
        jArr[b] = s;
        d0.N1(b, d0.Z[b], s, arrayListArr3[b]);
        ep7 notificationCenter = d0.getNotificationCenter();
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(b);
        objArr[z ? 1 : 0] = Boolean.TRUE;
        notificationCenter.k(ep7.x0, objArr);
        TLRPC.TL_messages_toggleStickerSets tL_messages_toggleStickerSets = new TLRPC.TL_messages_toggleStickerSets();
        tL_messages_toggleStickerSets.stickersets = arrayList2;
        if (i8 == 0) {
            tL_messages_toggleStickerSets.uninstall = z;
        } else if (i8 == z) {
            tL_messages_toggleStickerSets.archive = z;
        }
        d0.getConnectionsManager().sendRequest(tL_messages_toggleStickerSets, new RequestDelegate() { // from class: nr6
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                final ot6 ot6Var = ot6.this;
                boolean z2 = i8;
                final StickersActivity stickersActivity = this;
                final byte b3 = b;
                final int i9 = z2 ? 1 : 0;
                gl.d3(new Runnable() { // from class: hs6
                    @Override // java.lang.Runnable
                    public final void run() {
                        ot6 ot6Var2 = ot6.this;
                        boolean z3 = i9;
                        byte b4 = b3;
                        if (!z3) {
                            ot6Var2.c1(b4, false, true);
                            return;
                        }
                        TLObject tLObject2 = tLObject;
                        if (tLObject2 instanceof TLRPC.TL_messages_stickerSetInstallResultArchive) {
                            ot6Var2.D1(stickersActivity, true, b4, (TLRPC.TL_messages_stickerSetInstallResultArchive) tLObject2);
                        }
                        ot6Var2.d1(b4, false, false, true, null);
                    }
                });
            }
        });
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(tac tacVar, View view) {
        Object obj = tacVar.H;
        if (obj instanceof TLRPC.TL_messages_stickerSet) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
            if (!this.x.isEmpty()) {
                p0((f6b) view);
                return;
            }
            ArrayList<TLRPC.Document> arrayList = tL_messages_stickerSet.documents;
            if (arrayList == null || arrayList.isEmpty()) {
                return;
            }
            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
            if (stickerSet == null || !stickerSet.emojis) {
                showDialog(new i7b(getParentActivity(), this, null, tL_messages_stickerSet, null, null));
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
            TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet.set;
            tL_inputStickerSetID.id = stickerSet2.id;
            tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
            arrayList2.add(tL_inputStickerSetID);
            showDialog(new uy3(this, getParentActivity(), getResourceProvider(), arrayList2));
        }
        boolean z = obj instanceof TLRPC.StickerSetCovered;
        byte b = this.s;
        if (z) {
            TLRPC.TL_inputStickerSetID tL_inputStickerSetID2 = new TLRPC.TL_inputStickerSetID();
            TLRPC.StickerSet stickerSet3 = ((TLRPC.StickerSetCovered) obj).set;
            tL_inputStickerSetID2.id = stickerSet3.id;
            tL_inputStickerSetID2.access_hash = stickerSet3.access_hash;
            if (b != 5) {
                showDialog(new i7b(getParentActivity(), this, tL_inputStickerSetID2, null, null, null));
                return;
            }
            ArrayList arrayList3 = new ArrayList(1);
            arrayList3.add(tL_inputStickerSetID2);
            showDialog(new uy3(this, getParentActivity(), getResourceProvider(), arrayList3));
            return;
        }
        byte b2 = 10;
        switch (tacVar.d) {
            case 1:
            case 8:
                if (b == 5) {
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList e0 = e0();
                    if (e0 != null) {
                        for (int i = 0; i < e0.size(); i++) {
                            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) e0.get(i);
                            if (stickerSetCovered != null && stickerSetCovered.set != null) {
                                TLRPC.TL_inputStickerSetID tL_inputStickerSetID3 = new TLRPC.TL_inputStickerSetID();
                                TLRPC.StickerSet stickerSet4 = stickerSetCovered.set;
                                tL_inputStickerSetID3.id = stickerSet4.id;
                                tL_inputStickerSetID3.access_hash = stickerSet4.access_hash;
                                arrayList4.add(tL_inputStickerSetID3);
                            }
                        }
                    }
                    ot6.d0(this.currentAccount).f1(true, true);
                    showDialog(new uy3(this, getParentActivity(), getResourceProvider(), arrayList4));
                    break;
                } else {
                    f8c f8cVar = new f8c(getParentActivity(), this, new t8c(getParentActivity(), new r6b(this), new TLRPC.StickerSetCovered[10], new LongSparseArray(), new LongSparseArray(), null, null), null);
                    this.c = f8cVar;
                    f8cVar.show();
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
                presentFragment(new v69());
                break;
            case 5:
                gv5 K = gv5.K(this, view);
                K.h(new uc(view, (byte) 8), sc6.M0(2131744046, null), kha.D == 0);
                K.h(new uc(view, (byte) 9), sc6.M0(2131744045, null), kha.D == 1);
                K.h(new uc(view, b2), sc6.M0(2131744044, null), kha.D == 2);
                K.c0();
                break;
            case 6:
                kha.P0 = !kha.P0;
                SharedPreferences.Editor edit = ce7.e1().edit();
                edit.putBoolean("allowBigEmoji", kha.P0);
                edit.apply();
                ((lnb) view).setChecked(kha.P0);
                break;
            case 7:
                kha.N();
                ((lnb) view).setChecked(kha.W);
                break;
            case 9:
                kha.E = !kha.E;
                SharedPreferences.Editor edit2 = ce7.e1().edit();
                edit2.putBoolean("suggestAnimatedEmoji", kha.E);
                edit2.apply();
                ((lnb) view).setChecked(kha.E);
                break;
        }
    }

    public final void k0(View view) {
        m94 m94Var = (m94) view.getParent();
        TLRPC.StickerSetCovered stickerSet = m94Var.getStickerSet();
        Long valueOf = Long.valueOf(stickerSet.set.id);
        ArrayList arrayList = this.f;
        if (arrayList.contains(valueOf)) {
            return;
        }
        arrayList.add(Long.valueOf(stickerSet.set.id));
        m94Var.f.a(true, true);
        boolean z = m94Var.w;
        int i = this.currentAccount;
        if (z) {
            ot6.d0(i).i2(getParentActivity(), stickerSet, 0, this, false, false);
        } else {
            ot6.d0(i).i2(getParentActivity(), stickerSet, 2, this, false, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6, types: [org.telegram.tgnet.TLRPC$StickerSetCovered] */
    /* JADX WARN: Type inference failed for: r12v9 */
    public final void l0(View view) {
        f6b f6bVar;
        TLRPC.TL_messages_stickerSet stickersSet;
        ?? r12;
        if (view == null || !(view.getParent() instanceof ViewGroup)) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (!(viewGroup.getParent() instanceof f6b) || (stickersSet = (f6bVar = (f6b) viewGroup.getParent()).getStickersSet()) == null || stickersSet.set == null) {
            return;
        }
        int i = 0;
        if (f6bVar.E != view) {
            if (f6bVar.F == view) {
                ot6.d0(this.currentAccount).i2(getParentActivity(), stickersSet, 0, this, false, true);
                return;
            } else {
                if (f6bVar.G == view) {
                    showDialog(new an8((org.telegram.ui.ActionBar.e) this, 11, false));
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
        ot6.d0(this.currentAccount).i2(getParentActivity(), r12 == 0 ? stickersSet : r12, 2, this, false, false);
    }

    public final void m0(int i) {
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
                    sb.append(f0(tL_messages_stickerSet));
                }
            }
            String sb2 = sb.toString();
            xga H0 = xga.H0(this.fragmentView.getContext(), null, sb2, false, sb2);
            H0.n2 = new gh9(this, (byte) 13);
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
                        alertDialog$Builder.a.S = sc6.a0(null, null, 2131751451, sc6.G(size3, "StickerSets", new Object[0]));
                        alertDialog$Builder.a.U = sc6.a0(null, null, 2131751450, Integer.valueOf(size3));
                        M0 = sc6.M0(2131751555, null);
                    } else {
                        alertDialog$Builder.a.S = sc6.a0(null, null, 2131754127, sc6.G(size3, "StickerSets", new Object[0]));
                        alertDialog$Builder.a.U = sc6.a0(null, null, 2131754126, Integer.valueOf(size3));
                        M0 = sc6.M0(2131754157, null);
                    }
                    alertDialog$Builder.j(M0, new af(this, arrayList, i, (byte) 17));
                    alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                    hd hdVar = alertDialog$Builder.a;
                    showDialog(hdVar);
                    if (i != 1 || (textView = (TextView) hdVar.c(-1)) == null) {
                        return;
                    }
                    nrb.X(textView, pqb.q7, null);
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
                        ot6.d0(this.currentAccount).i2(getParentActivity(), tL_messages_stickerSet3, !tL_messages_stickerSet3.set.archived ? 1 : 2, stickersActivity, true, true);
                    } else {
                        stickersActivity = this;
                        if (i == 1) {
                            ot6.d0(stickersActivity.currentAccount).i2(stickersActivity.getParentActivity(), tL_messages_stickerSet3, 0, stickersActivity, true, true);
                        } else if (i == 2) {
                            try {
                                Intent intent = new Intent("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", stickersActivity.f0(tL_messages_stickerSet3));
                                stickersActivity.getParentActivity().startActivityForResult(Intent.createChooser(intent, sc6.M0(2131744495, null)), 500);
                            } catch (Exception e) {
                                yc4.g(e, true);
                            }
                        } else if (i == 3) {
                            try {
                                ((ClipboardManager) org.telegram.messenger.a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity.f0(tL_messages_stickerSet3)));
                                e31.j(stickersActivity).j();
                            } catch (Exception e2) {
                                yc4.g(e2, true);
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
                            stickersActivity.b0();
                        }
                    }
                }
                stickersActivity.c0();
            }
        }
    }

    public final void n0() {
        if (this.r) {
            this.r = false;
            ot6 d0 = ot6.d0(this.currentAccount);
            long[] jArr = d0.Y;
            ArrayList[] arrayListArr = d0.H;
            byte b = this.s;
            jArr[b] = ot6.s(arrayListArr[b]);
            this.n++;
            TLRPC.TL_messages_reorderStickerSets tL_messages_reorderStickerSets = new TLRPC.TL_messages_reorderStickerSets();
            tL_messages_reorderStickerSets.masks = b == 1;
            tL_messages_reorderStickerSets.emojis = b == 5;
            int i = 0;
            while (i < this.d.size()) {
                i = a2f.c(i, 1, ((TLRPC.TL_messages_stickerSet) this.d.get(i)).set.id, tL_messages_reorderStickerSets.order);
            }
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_reorderStickerSets, new is9(this, (byte) 6));
            ep7.f(this.currentAccount).k(ep7.x0, Integer.valueOf(b), Boolean.TRUE);
            if (kha.W) {
                kha.N();
                e31.b0(this).I(R.raw.filter_reorder, sc6.M0(2131751294, null), sc6.M0(2131751293, null)).j();
                this.a.g3.O(true);
            }
        }
    }

    public final void o0(View view) {
        if (view instanceof gpb) {
            gpb gpbVar = (gpb) view;
            String S = ot6.d0(this.currentAccount).S();
            if (S != null) {
                if (S.startsWith("animated_")) {
                    try {
                        vl m = vl.m(this.currentAccount, Long.parseLong(S.substring(9)), null, 2);
                        m.b(gpbVar.getValueBackupImageView());
                        gpbVar.getValueBackupImageView().setImageDrawable(m);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) ot6.d0(this.currentAccount).r.get(S);
                if (tL_availableReaction != null) {
                    gpbVar.getValueBackupImageView().getImageReceiver().d0(io5.b(tL_availableReaction.center_icon), "100_100_lastreactframe", vp3.d(tL_availableReaction.static_icon.thumbs, pqb.a7, 1.0f, false), "webp", tL_availableReaction, 1);
                }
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
        c0();
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        ot6 d0 = ot6.d0(this.currentAccount);
        byte b = this.s;
        d0.D(b);
        if (b == 0) {
            ot6.d0(this.currentAccount).z();
            ot6.d0(this.currentAccount).D(1);
            ot6.d0(this.currentAccount).D(5);
        } else if (b == 6) {
            ot6.d0(this.currentAccount).y();
            ep7.f(this.currentAccount).b(this, ep7.A0);
        }
        ep7.f(this.currentAccount).b(this, ep7.x0);
        ep7.f(this.currentAccount).b(this, ep7.Z0);
        ep7.f(this.currentAccount).b(this, ep7.z0);
        ep7.f(this.currentAccount).b(this, ep7.i5);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.s == 6) {
            ep7.f(this.currentAccount).n(this, ep7.A0);
        }
        ep7.f(this.currentAccount).n(this, ep7.x0);
        ep7.f(this.currentAccount).n(this, ep7.Z0);
        ep7.f(this.currentAccount).n(this, ep7.z0);
        ep7.f(this.currentAccount).n(this, ep7.i5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        hcc hccVar = this.a;
        if (hccVar != null) {
            hccVar.g3.O(true);
        }
    }

    public final void p0(f6b f6bVar) {
        TLRPC.TL_messages_stickerSet stickersSet = f6bVar.getStickersSet();
        if (stickersSet == null) {
            return;
        }
        Long valueOf = Long.valueOf(stickersSet.set.id);
        HashSet hashSet = this.x;
        if (hashSet.contains(valueOf)) {
            hashSet.remove(Long.valueOf(stickersSet.set.id));
            f6bVar.b(false, true);
        } else {
            hashSet.add(Long.valueOf(stickersSet.set.id));
            f6bVar.b(true, true);
        }
        this.a.g3.O(true);
        b0();
    }

    public final void q0(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Object obj2 = ((tac) obj).H;
            if (obj2 instanceof TLRPC.TL_messages_stickerSet) {
                arrayList2.add((TLRPC.TL_messages_stickerSet) obj2);
            }
        }
        this.d = arrayList2;
        this.r = true;
        Collections.sort(ot6.d0(this.currentAccount).t0(this.s), new kz0(this, (byte) 7));
        n6b n6bVar = this.y;
        gl.r(n6bVar);
        gl.e3(n6bVar, 1000L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
