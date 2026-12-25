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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class StickersActivity extends org.telegram.ui.ActionBar.e implements r28 {
    public ptc a;
    private int archivedRow;
    public bk2 b;
    public mpc c;
    public ArrayList d;
    private int dynamicPackOrder;
    public ArrayList e;
    public final ArrayList f;
    private int featuredRow;
    public c4b h;
    private int largeEmojiRow;
    public int n;
    public boolean r;
    public final byte s;
    private int suggestRow;
    public ArrayList w;
    public final HashSet x;
    public final pmb y;

    /* JADX WARN: Multi-variable type inference failed */
    public StickersActivity(int i, ArrayList arrayList) {
        super(null);
        this.f = new ArrayList();
        this.x = new HashSet();
        this.y = new pmb(this, (byte) 0);
        this.s = i;
        this.w = arrayList;
    }

    public final void A0(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Object obj2 = ((yrc) obj).H;
            if (obj2 instanceof TLRPC.TL_messages_stickerSet) {
                arrayList2.add((TLRPC.TL_messages_stickerSet) obj2);
            }
        }
        this.d = arrayList2;
        this.r = true;
        Collections.sort(i57.e0(this.currentAccount).u0(this.s), new g21(this, (byte) 10));
        pmb pmbVar = this.y;
        cn.r(pmbVar);
        cn.h3(pmbVar, 1000L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(d7c.Di));
        hashSet.add(Integer.valueOf(d7c.Ei));
        hashSet.add(Integer.valueOf(d7c.t6));
        hashSet.add(Integer.valueOf(d7c.A6));
        hashSet.add(Integer.valueOf(d7c.C6));
        hashSet.add(Integer.valueOf(d7c.D6));
        hashSet.add(Integer.valueOf(d7c.v6));
        hashSet.add(Integer.valueOf(d7c.X6));
        hashSet.add(Integer.valueOf(d7c.c6));
        hashSet.add(Integer.valueOf(d7c.t8));
        hashSet.add(Integer.valueOf(d7c.s8));
        hashSet.add(Integer.valueOf(d7c.n8));
        hashSet.add(Integer.valueOf(d7c.u8));
        hashSet.add(Integer.valueOf(d7c.p8));
        hashSet.add(Integer.valueOf(d7c.m8));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        ArrayList arrayList;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new ag0(false));
        byte b = this.s;
        if (b == 0) {
            this.simpleActionBar.setTitle(uo6.M0(2131744310, null));
        } else if (b == 1) {
            this.simpleActionBar.setTitle(uo6.M0(2131748318, null));
        } else if (b == 5) {
            this.simpleActionBar.setTitle(uo6.M0(2131751119, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new y39(this, (byte) 17));
        b4b C = this.simpleActionBar.C();
        C.b(2, R.drawable.msg_share, null, null, cn.M(54.0f), null);
        C.b(0, R.drawable.msg_archive, null, null, cn.M(54.0f), null);
        this.h = C.b(1, R.drawable.msg_delete, null, null, cn.M(54.0f), null);
        if (b != 5 || (arrayList = this.w) == null) {
            this.d = new ArrayList(cq7.w1(this.currentAccount).x0(i57.e0(this.currentAccount).u0(b)));
        } else {
            this.d = arrayList;
        }
        this.e = n0();
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        final byte b2 = 0;
        ptc ptcVar = new ptc(this, new vwc(this) { // from class: rmb
            public final /* synthetic */ StickersActivity b;

            {
                this.b = this;
            }

            @Override // vwc
            public final void a(Object obj, Object obj2) {
                byte b3 = b2;
                StickersActivity stickersActivity = this.b;
                switch (b3) {
                    case 0:
                        stickersActivity.m0((ArrayList) obj, (jtc) obj2);
                        break;
                    default:
                        ((Integer) obj).getClass();
                        stickersActivity.A0((ArrayList) obj2);
                        break;
                }
            }
        }, new smb(this), new smb(this));
        this.a = ptcVar;
        ptcVar.z1();
        this.a.setFocusable(true);
        this.a.setSectionsDrawBackground(true);
        this.a.setTag(7);
        final byte b3 = 1;
        this.a.N1(new vwc(this) { // from class: rmb
            public final /* synthetic */ StickersActivity b;

            {
                this.b = this;
            }

            @Override // vwc
            public final void a(Object obj, Object obj2) {
                byte b32 = b3;
                StickersActivity stickersActivity = this.b;
                switch (b32) {
                    case 0:
                        stickersActivity.m0((ArrayList) obj, (jtc) obj2);
                        break;
                    default:
                        ((Integer) obj).getClass();
                        stickersActivity.A0((ArrayList) obj2);
                        break;
                }
            }
        }, false);
        bk2 bk2Var = new bk2((byte) 6, this, null == true ? 1 : 0);
        this.b = bk2Var;
        bk2Var.i1(1);
        this.a.setLayoutManager(this.b);
        frameLayout.addView(this.a, eff.c(-1.0f, -1));
        return this.fragmentView;
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = v28.z0;
        byte b = this.s;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == b) {
                this.f.clear();
            }
            this.a.j3.O(true);
        } else if (i == v28.B0 || i == v28.C0) {
            this.a.j3.O(true);
        } else if (i == v28.b1 && ((Integer) objArr[0]).intValue() == b) {
            this.a.j3.O(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final un9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        int i = d7c.X5;
        arrayList.add(new h8c(this.a, 16, new Class[]{hmb.class, u5c.class, a4c.class}, (Paint) null, (Drawable[]) null, (g8c) null, i));
        arrayList.add(new h8c(this.a, 0, new Class[]{a4c.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, d7c.G6));
        arrayList.add(new h8c(this.a, 0, new Class[]{a4c.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, d7c.H6));
        arrayList.add(new h8c(this.a, TLObject.FLAG_13, new Class[]{hmb.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, i));
        arrayList.add(new h8c(this.a, TLObject.FLAG_14, new Class[]{hmb.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, d7c.e7));
        mpc mpcVar = this.c;
        if (mpcVar != null) {
            arrayList.addAll(mpcVar.O());
        }
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final CharSequence j0(String str) {
        int indexOf = str.indexOf("@stickers");
        if (indexOf != -1) {
            try {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                spannableStringBuilder.setSpan(new qk((Object) this, (byte) 3), indexOf, indexOf + 9, 18);
                return spannableStringBuilder;
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
        return str;
    }

    public final void k0() {
        HashSet hashSet = this.x;
        int size = hashSet.size();
        boolean N = this.simpleActionBar.N();
        int i = 0;
        if (size <= 0) {
            if (N) {
                this.simpleActionBar.M();
                this.a.I1(false);
                x0();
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
        this.simpleActionBar.Z(size, N);
        if (N) {
            return;
        }
        this.simpleActionBar.g0();
        this.a.I1(true);
        if (xwa.P || this.s == 5) {
            return;
        }
        xwa.P = true;
        SharedPreferences.Editor edit = cq7.g1().edit();
        edit.putBoolean("stickersReorderingHintUsed", xwa.P);
        edit.apply();
        u51.g(this, new lr9(getParentActivity(), uo6.M0(2131744303, null)), 3250).j();
    }

    public final void l0() {
        this.x.clear();
        this.a.j3.O(true);
        k0();
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0288 A[LOOP:1: B:63:0x0286->B:64:0x0288, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x02d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m0(ArrayList arrayList, jtc jtcVar) {
        ArrayList arrayList2;
        ArrayList arrayList3;
        final byte b;
        int i;
        boolean z;
        int size;
        int i2;
        int i3;
        i57 e0 = i57.e0(this.currentAccount);
        ptc ptcVar = this.a;
        byte b2 = this.s;
        if (ptcVar == null || (!ptcVar.n3 && !this.r && this.n <= 0)) {
            if (b2 == 5) {
                ArrayList arrayList4 = new ArrayList(cq7.w1(this.currentAccount).x0(e0.u0(b2)));
                this.w = arrayList4;
                this.d = arrayList4;
            } else {
                this.d = new ArrayList(cq7.w1(this.currentAccount).x0(e0.u0(b2)));
            }
        }
        this.e = new ArrayList(n0());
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
        int i5 = e0.f0[b2];
        int size4 = e0.u0(5).size();
        final byte b3 = 2;
        if (b2 == 0) {
            this.featuredRow = arrayList.size();
            arrayList.add(yrc.C(1, R.drawable.msg2_trending, uo6.M0(2131750756, null), size3 > 0 ? uo6.E(size3, ',') : ""));
            if (i5 > 0) {
                this.archivedRow = arrayList.size();
                if (b2 == 0) {
                    arrayList.add(yrc.C(2, R.drawable.msg2_archived_stickers, uo6.M0(2131754081, null), uo6.E(i5, ',')));
                } else {
                    b2 = b2;
                    arrayList.add(yrc.f(uo6.M0(b2 == 5 ? 2131754087 : 2131754086, null), uo6.E(i5, ','), 2));
                    arrayList.size();
                    arrayList.add(yrc.C(3, R.drawable.msg2_smile_status, uo6.M0(2131751119, null), size4 > 0 ? uo6.E(size4, ',') : ""));
                }
            }
            b2 = b2;
            arrayList.size();
            arrayList.add(yrc.C(3, R.drawable.msg2_smile_status, uo6.M0(2131751119, null), size4 > 0 ? uo6.E(size4, ',') : ""));
        } else if (i5 > 0) {
            this.archivedRow = arrayList.size();
            if (b2 == 0) {
                arrayList.add(yrc.C(2, R.drawable.msg2_archived_stickers, uo6.M0(2131754081, null), uo6.E(i5, ',')));
            } else {
                arrayList.add(yrc.f(uo6.M0(b2 == 5 ? 2131754087 : 2131754086, null), uo6.E(i5, ','), 2));
            }
            if (b2 == 1) {
                arrayList.add(yrc.E(uo6.M0(2131754082, null)));
            }
        }
        if (b2 == 0) {
            arrayList.size();
            String M0 = uo6.M0(2131751273, null);
            yrc yrcVar = new yrc(43);
            yrcVar.d = 4;
            yrcVar.k = R.drawable.msg2_reactions2;
            yrcVar.m = M0;
            yrcVar.G = new yw9(this, (byte) 17);
            arrayList.add(yrcVar);
            arrayList.add(yrc.E(j0(uo6.M0(b2 == 5 ? 2131751108 : 2131744319, null))));
            arrayList.add(yrc.v(uo6.M0(2131744300, null)));
            this.suggestRow = arrayList.size();
            String M02 = uo6.M0(2131743851, null);
            int i6 = xwa.C;
            String M03 = i6 != 0 ? i6 != 1 ? uo6.M0(2131743848, null) : uo6.M0(2131743849, null) : uo6.M0(2131743850, null);
            yrc yrcVar2 = new yrc(43);
            yrcVar2.d = 5;
            yrcVar2.m = M02;
            yrcVar2.n = M03;
            arrayList.add(yrcVar2);
            this.largeEmojiRow = arrayList.size();
            yrc i7 = yrc.i(6, uo6.M0(2131748673, null));
            i7.N(xwa.P0);
            arrayList.add(i7);
            this.dynamicPackOrder = arrayList.size();
            yrc i8 = yrc.i(7, uo6.M0(2131751262, null));
            i8.N(xwa.V);
            arrayList.add(i8);
            arrayList.add(yrc.E(uo6.M0(2131751261, null)));
        }
        if (b2 == 5) {
            yrc i9 = yrc.i(9, uo6.M0(2131743865, null));
            i9.N(xwa.D);
            arrayList.add(i9);
            arrayList.add(yrc.E(uo6.M0(2131743864, null)));
        }
        if (this.d.size() > 0) {
            jtcVar.V();
            if (b2 != 5) {
                i3 = (!this.e.isEmpty() && b2 == 0) ? 2131752041 : 2131752042;
                jtcVar.M();
                ArrayList arrayList5 = this.d;
                size = arrayList5.size();
                i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList5.get(i2);
                    i2++;
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                    int i10 = gmb.b;
                    yrc M = yrc.M(gmb.class);
                    M.H = tL_messages_stickerSet;
                    final byte b4 = 0;
                    M.E = new View.OnClickListener(this) { // from class: omb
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
                                    if (view != null && (view.getParent() instanceof hmb)) {
                                        hmb hmbVar = (hmb) view.getParent();
                                        final TLRPC.TL_messages_stickerSet stickersSet = hmbVar.getStickersSet();
                                        d76 K = d76.K(stickersActivity, hmbVar);
                                        final byte b6 = 0;
                                        K.b(R.drawable.msg_archive, uo6.M0(2131744311, null), new Runnable() { // from class: qmb
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b6) {
                                                    case 0:
                                                        stickersActivity.q0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.o0(tL_messages_stickerSet2)));
                                                            b61.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            rk4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.o0(tL_messages_stickerSet3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, uo6.M0(2131744299, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            rk4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.p0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, false);
                                        final byte b7 = 1;
                                        K.l(R.drawable.msg_link, uo6.M0(2131744316, null), new Runnable() { // from class: qmb
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b7) {
                                                    case 0:
                                                        stickersActivity.q0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.o0(tL_messages_stickerSet2)));
                                                            b61.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            rk4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.o0(tL_messages_stickerSet3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, uo6.M0(2131744299, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            rk4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.p0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        K.b(R.drawable.msg_reorder, uo6.M0(2131744304, null), new xab(stickersActivity, hmbVar, (byte) 19), false);
                                        final byte b8 = 2;
                                        K.l(R.drawable.msg_share, uo6.M0(2131744299, null), new Runnable() { // from class: qmb
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b8) {
                                                    case 0:
                                                        stickersActivity.q0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.o0(tL_messages_stickerSet2)));
                                                            b61.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            rk4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.o0(tL_messages_stickerSet3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, uo6.M0(2131744299, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            rk4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.p0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        final byte b9 = 3;
                                        K.m(R.drawable.msg_delete, new Runnable() { // from class: qmb
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b9) {
                                                    case 0:
                                                        stickersActivity.q0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.o0(tL_messages_stickerSet2)));
                                                            b61.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            rk4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.o0(tL_messages_stickerSet3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, uo6.M0(2131744299, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            rk4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.p0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, uo6.M0(2131744308, null), !stickersSet.set.official, true);
                                        K.j0 = v28.T2;
                                        K.c0();
                                        break;
                                    }
                                    break;
                                case 1:
                                    stickersActivity.v0(view);
                                    break;
                                default:
                                    stickersActivity.t0(view);
                                    break;
                            }
                        }
                    };
                    M.F = new View.OnClickListener(this) { // from class: omb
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
                                    if (view != null && (view.getParent() instanceof hmb)) {
                                        hmb hmbVar = (hmb) view.getParent();
                                        final TLRPC.TL_messages_stickerSet stickersSet = hmbVar.getStickersSet();
                                        d76 K = d76.K(stickersActivity, hmbVar);
                                        final byte b6 = 0;
                                        K.b(R.drawable.msg_archive, uo6.M0(2131744311, null), new Runnable() { // from class: qmb
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b6) {
                                                    case 0:
                                                        stickersActivity.q0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.o0(tL_messages_stickerSet2)));
                                                            b61.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            rk4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.o0(tL_messages_stickerSet3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, uo6.M0(2131744299, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            rk4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.p0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, false);
                                        final byte b7 = 1;
                                        K.l(R.drawable.msg_link, uo6.M0(2131744316, null), new Runnable() { // from class: qmb
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b7) {
                                                    case 0:
                                                        stickersActivity.q0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.o0(tL_messages_stickerSet2)));
                                                            b61.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            rk4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.o0(tL_messages_stickerSet3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, uo6.M0(2131744299, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            rk4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.p0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        K.b(R.drawable.msg_reorder, uo6.M0(2131744304, null), new xab(stickersActivity, hmbVar, (byte) 19), false);
                                        final byte b8 = 2;
                                        K.l(R.drawable.msg_share, uo6.M0(2131744299, null), new Runnable() { // from class: qmb
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b8) {
                                                    case 0:
                                                        stickersActivity.q0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.o0(tL_messages_stickerSet2)));
                                                            b61.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            rk4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.o0(tL_messages_stickerSet3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, uo6.M0(2131744299, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            rk4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.p0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        final byte b9 = 3;
                                        K.m(R.drawable.msg_delete, new Runnable() { // from class: qmb
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b9) {
                                                    case 0:
                                                        stickersActivity.q0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.o0(tL_messages_stickerSet2)));
                                                            b61.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            rk4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.o0(tL_messages_stickerSet3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, uo6.M0(2131744299, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            rk4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.p0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, uo6.M0(2131744308, null), !stickersSet.set.official, true);
                                        K.j0 = v28.T2;
                                        K.c0();
                                        break;
                                    }
                                    break;
                                case 1:
                                    stickersActivity.v0(view);
                                    break;
                                default:
                                    stickersActivity.t0(view);
                                    break;
                            }
                        }
                    };
                    M.N(this.x.contains(Long.valueOf(tL_messages_stickerSet.set.id)));
                    arrayList.add(M);
                }
                jtcVar.L();
                jtcVar.U();
                if (b2 != 1) {
                    arrayList.add(yrc.E(uo6.M0(2131748312, null)));
                } else if (b2 != 5) {
                    arrayList.add(yrc.E(null));
                }
            }
            arrayList.add(yrc.v(uo6.M0(i3, null)));
            jtcVar.M();
            ArrayList arrayList52 = this.d;
            size = arrayList52.size();
            i2 = 0;
            while (i2 < size) {
            }
            jtcVar.L();
            jtcVar.U();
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
                    arrayList.add(yrc.E(null));
                }
                arrayList.add(yrc.v(uo6.M0(2131750758, null)));
                ArrayList arrayList6 = this.e;
                int size5 = arrayList6.size();
                while (i < size5) {
                    Object obj2 = arrayList6.get(i);
                    i++;
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) obj2;
                    int i11 = pg4.b;
                    yrc M2 = yrc.M(pg4.class);
                    M2.H = stickerSetCovered;
                    M2.E = new View.OnClickListener(this) { // from class: omb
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
                                    if (view != null && (view.getParent() instanceof hmb)) {
                                        hmb hmbVar = (hmb) view.getParent();
                                        final TLRPC.TL_messages_stickerSet stickersSet = hmbVar.getStickersSet();
                                        d76 K = d76.K(stickersActivity, hmbVar);
                                        final byte b6 = 0;
                                        K.b(R.drawable.msg_archive, uo6.M0(2131744311, null), new Runnable() { // from class: qmb
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b6) {
                                                    case 0:
                                                        stickersActivity.q0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.o0(tL_messages_stickerSet2)));
                                                            b61.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            rk4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.o0(tL_messages_stickerSet3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, uo6.M0(2131744299, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            rk4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.p0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, false);
                                        final byte b7 = 1;
                                        K.l(R.drawable.msg_link, uo6.M0(2131744316, null), new Runnable() { // from class: qmb
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b7) {
                                                    case 0:
                                                        stickersActivity.q0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.o0(tL_messages_stickerSet2)));
                                                            b61.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            rk4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.o0(tL_messages_stickerSet3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, uo6.M0(2131744299, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            rk4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.p0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        K.b(R.drawable.msg_reorder, uo6.M0(2131744304, null), new xab(stickersActivity, hmbVar, (byte) 19), false);
                                        final byte b8 = 2;
                                        K.l(R.drawable.msg_share, uo6.M0(2131744299, null), new Runnable() { // from class: qmb
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b8) {
                                                    case 0:
                                                        stickersActivity.q0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.o0(tL_messages_stickerSet2)));
                                                            b61.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            rk4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.o0(tL_messages_stickerSet3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, uo6.M0(2131744299, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            rk4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.p0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        final byte b9 = 3;
                                        K.m(R.drawable.msg_delete, new Runnable() { // from class: qmb
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b9) {
                                                    case 0:
                                                        stickersActivity.q0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.o0(tL_messages_stickerSet2)));
                                                            b61.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            rk4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.o0(tL_messages_stickerSet3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, uo6.M0(2131744299, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            rk4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.p0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, uo6.M0(2131744308, null), !stickersSet.set.official, true);
                                        K.j0 = v28.T2;
                                        K.c0();
                                        break;
                                    }
                                    break;
                                case 1:
                                    stickersActivity.v0(view);
                                    break;
                                default:
                                    stickersActivity.t0(view);
                                    break;
                            }
                        }
                    };
                    M2.u = arrayList3.contains(Long.valueOf(stickerSetCovered.set.id));
                    arrayList.add(M2);
                }
                if (z) {
                    yrc c = yrc.c(8, R.drawable.msg2_trending, uo6.M0(2131744894, null));
                    c.r = true;
                    arrayList.add(c);
                }
            }
            b5 = 5;
        }
        if (b2 == b5) {
            arrayList.add(yrc.E(j0(uo6.M0(b2 == b5 ? 2131751108 : 2131744319, null))));
        }
    }

    public final ArrayList n0() {
        i57 e0 = i57.e0(this.currentAccount);
        ArrayList[] arrayListArr = e0.w0;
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

    public final String o0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        Locale locale = Locale.US;
        StringBuilder sb = new StringBuilder("https://");
        sb.append(cq7.w1(this.currentAccount).S2);
        sb.append("/");
        return String.format(locale, y50.k(sb, tL_messages_stickerSet.set.emojis ? "addemoji" : "addstickers", "/%s"), tL_messages_stickerSet.set.short_name);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (this.x.isEmpty()) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        l0();
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        i57 e0 = i57.e0(this.currentAccount);
        byte b = this.s;
        e0.E(b);
        if (b == 0) {
            i57.e0(this.currentAccount).A();
            i57.e0(this.currentAccount).E(1);
            i57.e0(this.currentAccount).E(5);
        } else if (b == 6) {
            i57.e0(this.currentAccount).z();
            v28.f(this.currentAccount).b(this, v28.C0);
        }
        v28.f(this.currentAccount).b(this, v28.z0);
        v28.f(this.currentAccount).b(this, v28.b1);
        v28.f(this.currentAccount).b(this, v28.B0);
        v28.f(this.currentAccount).b(this, v28.o5);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.s == 6) {
            v28.f(this.currentAccount).n(this, v28.C0);
        }
        v28.f(this.currentAccount).n(this, v28.z0);
        v28.f(this.currentAccount).n(this, v28.b1);
        v28.f(this.currentAccount).n(this, v28.B0);
        v28.f(this.currentAccount).n(this, v28.o5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        ptc ptcVar = this.a;
        if (ptcVar != null) {
            ptcVar.j3.O(true);
        }
    }

    public final /* synthetic */ void p0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        i57.e0(this.currentAccount).j2(getParentActivity(), tL_messages_stickerSet, 0, this, true, true);
    }

    public final /* synthetic */ void q0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        i57.e0(this.currentAccount).j2(getParentActivity(), tL_messages_stickerSet, !tL_messages_stickerSet.set.archived ? 1 : 2, this, true, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r0(int i, ArrayList arrayList) {
        final byte b;
        ArrayList[] arrayListArr;
        int i2;
        int i3;
        l0();
        final i57 e0 = i57.e0(this.currentAccount);
        int i4 = 1;
        int i5 = i == 1 ? 0 : 1;
        long[] jArr = e0.b0;
        ArrayList[] arrayListArr2 = e0.K;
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
                    e0.M.l(tL_messages_stickerSet.set.id);
                    e0.N.l(tL_messages_stickerSet.set.id);
                    e0.R.remove(tL_messages_stickerSet.set.short_name);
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
        long t = i57.t(arrayListArr3[b]);
        jArr[b] = t;
        e0.O1(b, e0.c0[b], t, arrayListArr3[b]);
        v28 notificationCenter = e0.getNotificationCenter();
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(b);
        objArr[z ? 1 : 0] = Boolean.TRUE;
        notificationCenter.k(v28.z0, objArr);
        TLMethod_messages_toggleStickerSets tLMethod_messages_toggleStickerSets = new TLMethod_messages_toggleStickerSets();
        tLMethod_messages_toggleStickerSets.stickersets = arrayList2;
        if (i8 == 0) {
            tLMethod_messages_toggleStickerSets.uninstall = z;
        } else if (i8 == z) {
            tLMethod_messages_toggleStickerSets.archive = z;
        }
        e0.getConnectionsManager().sendRequest(tLMethod_messages_toggleStickerSets, new RequestDelegate() { // from class: f37
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                final i57 i57Var = i57.this;
                boolean z2 = i8;
                final StickersActivity stickersActivity = this;
                final byte b3 = b;
                final int i9 = z2 ? 1 : 0;
                cn.g3(new Runnable() { // from class: y37
                    @Override // java.lang.Runnable
                    public final void run() {
                        i57 i57Var2 = i57.this;
                        boolean z3 = i9;
                        byte b4 = b3;
                        if (!z3) {
                            i57Var2.d1(b4, false, true);
                            return;
                        }
                        TLObject tLObject2 = tLObject;
                        if (tLObject2 instanceof TLRPC.TL_messages_stickerSetInstallResultArchive) {
                            i57Var2.E1(stickersActivity, true, b4, (TLRPC.TL_messages_stickerSetInstallResultArchive) tLObject2);
                        }
                        i57Var2.e1(b4, false, false, true, null);
                    }
                });
            }
        });
    }

    public final void s0(yrc yrcVar, View view) {
        Object obj = yrcVar.H;
        if (obj instanceof TLRPC.TL_messages_stickerSet) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
            if (!this.x.isEmpty()) {
                z0((hmb) view);
                return;
            }
            ArrayList<TLRPC.Document> arrayList = tL_messages_stickerSet.documents;
            if (arrayList == null || arrayList.isEmpty()) {
                return;
            }
            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
            if (stickerSet == null || !stickerSet.emojis) {
                showDialog(new jnb(getParentActivity(), this, null, tL_messages_stickerSet, null, null));
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
            TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet.set;
            tL_inputStickerSetID.id = stickerSet2.id;
            tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
            arrayList2.add(tL_inputStickerSetID);
            showDialog(new m54(this, getParentActivity(), getResourceProvider(), arrayList2));
        }
        boolean z = obj instanceof TLRPC.StickerSetCovered;
        byte b = this.s;
        if (z) {
            TLRPC.TL_inputStickerSetID tL_inputStickerSetID2 = new TLRPC.TL_inputStickerSetID();
            TLRPC.StickerSet stickerSet3 = ((TLRPC.StickerSetCovered) obj).set;
            tL_inputStickerSetID2.id = stickerSet3.id;
            tL_inputStickerSetID2.access_hash = stickerSet3.access_hash;
            if (b != 5) {
                showDialog(new jnb(getParentActivity(), this, tL_inputStickerSetID2, null, null, null));
                return;
            }
            ArrayList arrayList3 = new ArrayList(1);
            arrayList3.add(tL_inputStickerSetID2);
            showDialog(new m54(this, getParentActivity(), getResourceProvider(), arrayList3));
            return;
        }
        switch (yrcVar.d) {
            case 1:
            case 8:
                if (b == 5) {
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList n0 = n0();
                    if (n0 != null) {
                        for (int i = 0; i < n0.size(); i++) {
                            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) n0.get(i);
                            if (stickerSetCovered != null && stickerSetCovered.set != null) {
                                TLRPC.TL_inputStickerSetID tL_inputStickerSetID3 = new TLRPC.TL_inputStickerSetID();
                                TLRPC.StickerSet stickerSet4 = stickerSetCovered.set;
                                tL_inputStickerSetID3.id = stickerSet4.id;
                                tL_inputStickerSetID3.access_hash = stickerSet4.access_hash;
                                arrayList4.add(tL_inputStickerSetID3);
                            }
                        }
                    }
                    i57.e0(this.currentAccount).g1(true, true);
                    showDialog(new m54(this, getParentActivity(), getResourceProvider(), arrayList4));
                    break;
                } else {
                    mpc mpcVar = new mpc(getParentActivity(), this, new aqc(getParentActivity(), new tmb(this), new TLRPC.StickerSetCovered[10], new LongSparseArray(), new LongSparseArray(), null, null), null);
                    this.c = mpcVar;
                    mpcVar.show();
                    break;
                }
            case 2:
                presentFragment(new iu(b));
                break;
            case 3:
                presentFragment(new StickersActivity(5, null));
                break;
            case 4:
                presentFragment(new gl9());
                break;
            case 5:
                d76 K = d76.K(this, view);
                K.h(new he(view, (byte) 7), uo6.M0(2131743850, null), xwa.C == 0);
                K.h(new he(view, (byte) 8), uo6.M0(2131743849, null), xwa.C == 1);
                K.h(new he(view, (byte) 9), uo6.M0(2131743848, null), xwa.C == 2);
                K.c0();
                break;
            case 6:
                xwa.P0 = !xwa.P0;
                SharedPreferences.Editor edit = cq7.g1().edit();
                edit.putBoolean("allowBigEmoji", xwa.P0);
                edit.apply();
                ((a4c) view).setChecked(xwa.P0);
                break;
            case 7:
                xwa.P();
                ((a4c) view).setChecked(xwa.V);
                break;
            case 9:
                xwa.D = !xwa.D;
                SharedPreferences.Editor edit2 = cq7.g1().edit();
                edit2.putBoolean("suggestAnimatedEmoji", xwa.D);
                edit2.apply();
                ((a4c) view).setChecked(xwa.D);
                break;
        }
    }

    public final void t0(View view) {
        qg4 qg4Var = (qg4) view.getParent();
        TLRPC.StickerSetCovered stickerSet = qg4Var.getStickerSet();
        Long valueOf = Long.valueOf(stickerSet.set.id);
        ArrayList arrayList = this.f;
        if (arrayList.contains(valueOf)) {
            return;
        }
        arrayList.add(Long.valueOf(stickerSet.set.id));
        qg4Var.f.a(true, true);
        boolean z = qg4Var.w;
        int i = this.currentAccount;
        if (z) {
            i57.e0(i).j2(getParentActivity(), stickerSet, 0, this, false, false);
        } else {
            i57.e0(i).j2(getParentActivity(), stickerSet, 2, this, false, false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6, types: [org.telegram.tgnet.TLRPC$StickerSetCovered] */
    /* JADX WARN: Type inference failed for: r12v9 */
    public final void v0(View view) {
        hmb hmbVar;
        TLRPC.TL_messages_stickerSet stickersSet;
        ?? r12;
        if (view == null || !(view.getParent() instanceof ViewGroup)) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (!(viewGroup.getParent() instanceof hmb) || (stickersSet = (hmbVar = (hmb) viewGroup.getParent()).getStickersSet()) == null || stickersSet.set == null) {
            return;
        }
        int i = 0;
        if (hmbVar.H != view) {
            if (hmbVar.I == view) {
                i57.e0(this.currentAccount).j2(getParentActivity(), stickersSet, 0, this, false, true);
                return;
            } else {
                if (hmbVar.J == view) {
                    showDialog(new a19((org.telegram.ui.ActionBar.e) this, 11, false));
                    return;
                }
                return;
            }
        }
        ArrayList arrayList = getMediaDataController().w0[1];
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
        i57.e0(this.currentAccount).j2(getParentActivity(), r12 == 0 ? stickersSet : r12, 2, this, false, false);
    }

    public final void w0(int i) {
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
                    sb.append(o0(tL_messages_stickerSet));
                }
            }
            String sb2 = sb.toString();
            jwa C0 = jwa.C0(this.fragmentView.getContext(), null, sb2, false, sb2);
            C0.m2 = new ef9(this, (byte) 18);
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
                        alertDialog$Builder.a.V = uo6.a0(null, null, 2131751417, uo6.G(size3, "StickerSets", new Object[0]));
                        alertDialog$Builder.a.X = uo6.a0(null, null, 2131751416, Integer.valueOf(size3));
                        M0 = uo6.M0(2131751521, null);
                    } else {
                        alertDialog$Builder.a.V = uo6.a0(null, null, 2131754095, uo6.G(size3, "StickerSets", new Object[0]));
                        alertDialog$Builder.a.X = uo6.a0(null, null, 2131754094, Integer.valueOf(size3));
                        M0 = uo6.M0(2131754125, null);
                    }
                    alertDialog$Builder.j(M0, new xg(this, arrayList, i, (byte) 17));
                    alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                    ef efVar = alertDialog$Builder.a;
                    showDialog(efVar);
                    if (i != 1 || (textView = (TextView) efVar.d(-1)) == null) {
                        return;
                    }
                    f8c.X(textView, d7c.k7, null);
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
                        i57.e0(this.currentAccount).j2(getParentActivity(), tL_messages_stickerSet3, !tL_messages_stickerSet3.set.archived ? 1 : 2, stickersActivity, true, true);
                    } else {
                        stickersActivity = this;
                        if (i == 1) {
                            i57.e0(stickersActivity.currentAccount).j2(stickersActivity.getParentActivity(), tL_messages_stickerSet3, 0, stickersActivity, true, true);
                        } else if (i == 2) {
                            try {
                                Intent intent = new Intent("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", stickersActivity.o0(tL_messages_stickerSet3));
                                stickersActivity.getParentActivity().startActivityForResult(Intent.createChooser(intent, uo6.M0(2131744299, null)), 500);
                            } catch (Exception e) {
                                rk4.g(e, true);
                            }
                        } else if (i == 3) {
                            try {
                                ((ClipboardManager) org.telegram.messenger.a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity.o0(tL_messages_stickerSet3)));
                                b61.j(stickersActivity).j();
                            } catch (Exception e2) {
                                rk4.g(e2, true);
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
                            stickersActivity.a.j3.O(true);
                            stickersActivity.k0();
                        }
                    }
                }
                stickersActivity.l0();
            }
        }
    }

    public final void x0() {
        if (this.r) {
            this.r = false;
            i57 e0 = i57.e0(this.currentAccount);
            long[] jArr = e0.b0;
            ArrayList[] arrayListArr = e0.K;
            byte b = this.s;
            jArr[b] = i57.t(arrayListArr[b]);
            this.n++;
            TLMethod_messages_reorderStickerSets tLMethod_messages_reorderStickerSets = new TLMethod_messages_reorderStickerSets();
            tLMethod_messages_reorderStickerSets.masks = b == 1;
            byte b2 = 5;
            tLMethod_messages_reorderStickerSets.emojis = b == 5;
            int i = 0;
            while (i < this.d.size()) {
                i = u9e.f(i, 1, ((TLRPC.TL_messages_stickerSet) this.d.get(i)).set.id, tLMethod_messages_reorderStickerSets.order);
            }
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_messages_reorderStickerSets, new aja(this, b2));
            v28.f(this.currentAccount).k(v28.z0, Integer.valueOf(b), Boolean.TRUE);
            if (xwa.V) {
                xwa.P();
                b61.b0(this).I(R.raw.filter_reorder, uo6.M0(2131751260, null), uo6.M0(2131751259, null)).j();
                this.a.j3.O(true);
            }
        }
    }

    public final void y0(View view) {
        if (view instanceof u5c) {
            u5c u5cVar = (u5c) view;
            String T = i57.e0(this.currentAccount).T();
            if (T != null) {
                if (T.startsWith("animated_")) {
                    try {
                        rn m = rn.m(this.currentAccount, Long.parseLong(T.substring(9)), null, 2);
                        m.b(u5cVar.getValueBackupImageView());
                        u5cVar.getValueBackupImageView().setImageDrawable(m);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) i57.e0(this.currentAccount).r.get(T);
                if (tL_availableReaction != null) {
                    u5cVar.getValueBackupImageView().getImageReceiver().c0(tz5.b(tL_availableReaction.center_icon), "100_100_lastreactframe", fw3.d(tL_availableReaction.static_icon.thumbs, d7c.U6, 1.0f, false), "webp", tL_availableReaction, 1);
                }
            }
        }
    }

    public final void z0(hmb hmbVar) {
        TLRPC.TL_messages_stickerSet stickersSet = hmbVar.getStickersSet();
        if (stickersSet == null) {
            return;
        }
        Long valueOf = Long.valueOf(stickersSet.set.id);
        HashSet hashSet = this.x;
        if (hashSet.contains(valueOf)) {
            hashSet.remove(Long.valueOf(stickersSet.set.id));
            hmbVar.b(false, true);
        } else {
            hashSet.add(Long.valueOf(stickersSet.set.id));
            hmbVar.b(true, true);
        }
        this.a.j3.O(true);
        k0();
    }
}
