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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class StickersActivity extends org.telegram.ui.ActionBar.e implements f38 {
    public yuc a;
    private int archivedRow;
    public dk2 b;
    public vqc c;
    public ArrayList d;
    private int dynamicPackOrder;
    public ArrayList e;
    public final ArrayList f;
    private int featuredRow;
    public c5b h;
    private int largeEmojiRow;
    public int n;
    public boolean r;
    public final byte s;
    private int suggestRow;
    public ArrayList w;
    public final HashSet x;
    public final onb y;

    /* JADX WARN: Multi-variable type inference failed */
    public StickersActivity(int i, ArrayList arrayList) {
        super(null);
        this.f = new ArrayList();
        this.x = new HashSet();
        this.y = new onb(this, (byte) 0);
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
            Object obj2 = ((htc) obj).H;
            if (obj2 instanceof TLRPC.TL_messages_stickerSet) {
                arrayList2.add((TLRPC.TL_messages_stickerSet) obj2);
            }
        }
        this.d = arrayList2;
        this.r = true;
        Collections.sort(x57.e0(this.currentAccount).u0(this.s), new i21(this, (byte) 9));
        onb onbVar = this.y;
        cn.r(onbVar);
        cn.h3(onbVar, 1000L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(l8c.Di));
        hashSet.add(Integer.valueOf(l8c.Ei));
        hashSet.add(Integer.valueOf(l8c.t6));
        hashSet.add(Integer.valueOf(l8c.A6));
        hashSet.add(Integer.valueOf(l8c.C6));
        hashSet.add(Integer.valueOf(l8c.D6));
        hashSet.add(Integer.valueOf(l8c.v6));
        hashSet.add(Integer.valueOf(l8c.X6));
        hashSet.add(Integer.valueOf(l8c.c6));
        hashSet.add(Integer.valueOf(l8c.t8));
        hashSet.add(Integer.valueOf(l8c.s8));
        hashSet.add(Integer.valueOf(l8c.n8));
        hashSet.add(Integer.valueOf(l8c.u8));
        hashSet.add(Integer.valueOf(l8c.p8));
        hashSet.add(Integer.valueOf(l8c.m8));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        ArrayList arrayList;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new ag0(false));
        byte b = this.s;
        if (b == 0) {
            this.simpleActionBar.setTitle(xo6.M0(2131744307, null));
        } else if (b == 1) {
            this.simpleActionBar.setTitle(xo6.M0(2131748315, null));
        } else if (b == 5) {
            this.simpleActionBar.setTitle(xo6.M0(2131751119, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new v49(this, (byte) 18));
        b5b B = this.simpleActionBar.B();
        B.b(2, R.drawable.msg_share, null, null, cn.M(54.0f), null);
        B.b(0, R.drawable.msg_archive, null, null, cn.M(54.0f), null);
        this.h = B.b(1, R.drawable.msg_delete, null, null, cn.M(54.0f), null);
        if (b != 5 || (arrayList = this.w) == null) {
            this.d = new ArrayList(pq7.v1(this.currentAccount).w0(x57.e0(this.currentAccount).u0(b)));
        } else {
            this.d = arrayList;
        }
        this.e = n0();
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        final byte b2 = 0;
        yuc yucVar = new yuc(this, new dyc(this) { // from class: qnb
            public final /* synthetic */ StickersActivity b;

            {
                this.b = this;
            }

            @Override // dyc
            public final void a(Object obj, Object obj2) {
                byte b3 = b2;
                StickersActivity stickersActivity = this.b;
                switch (b3) {
                    case 0:
                        stickersActivity.m0((ArrayList) obj, (suc) obj2);
                        break;
                    default:
                        ((Integer) obj).getClass();
                        stickersActivity.A0((ArrayList) obj2);
                        break;
                }
            }
        }, new rnb(this), new rnb(this));
        this.a = yucVar;
        yucVar.z1();
        this.a.setFocusable(true);
        this.a.setSectionsDrawBackground(true);
        this.a.setTag(7);
        final byte b3 = 1;
        this.a.M1(new dyc(this) { // from class: qnb
            public final /* synthetic */ StickersActivity b;

            {
                this.b = this;
            }

            @Override // dyc
            public final void a(Object obj, Object obj2) {
                byte b32 = b3;
                StickersActivity stickersActivity = this.b;
                switch (b32) {
                    case 0:
                        stickersActivity.m0((ArrayList) obj, (suc) obj2);
                        break;
                    default:
                        ((Integer) obj).getClass();
                        stickersActivity.A0((ArrayList) obj2);
                        break;
                }
            }
        }, false);
        dk2 dk2Var = new dk2((byte) 6, this, null == true ? 1 : 0);
        this.b = dk2Var;
        dk2Var.i1(1);
        this.a.setLayoutManager(this.b);
        frameLayout.addView(this.a, mgf.c(-1.0f, -1));
        return this.fragmentView;
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = j38.z0;
        byte b = this.s;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == b) {
                this.f.clear();
            }
            this.a.j3.O(true);
        } else if (i == j38.B0 || i == j38.C0) {
            this.a.j3.O(true);
        } else if (i == j38.b1 && ((Integer) objArr[0]).intValue() == b) {
            this.a.j3.O(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final uo9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        int i = l8c.X5;
        arrayList.add(new p9c(this.a, 16, new Class[]{gnb.class, b7c.class, g5c.class}, (Paint) null, (Drawable[]) null, (o9c) null, i));
        arrayList.add(new p9c(this.a, 0, new Class[]{g5c.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, l8c.G6));
        arrayList.add(new p9c(this.a, 0, new Class[]{g5c.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, l8c.H6));
        arrayList.add(new p9c(this.a, TLObject.FLAG_13, new Class[]{gnb.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, i));
        arrayList.add(new p9c(this.a, TLObject.FLAG_14, new Class[]{gnb.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, l8c.e7));
        vqc vqcVar = this.c;
        if (vqcVar != null) {
            arrayList.addAll(vqcVar.O());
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
                tk4.g(e, true);
            }
        }
        return str;
    }

    public final void k0() {
        HashSet hashSet = this.x;
        int size = hashSet.size();
        boolean M = this.simpleActionBar.M();
        int i = 0;
        if (size <= 0) {
            if (M) {
                this.simpleActionBar.L();
                this.a.H1(false);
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
        this.simpleActionBar.Y(size, M);
        if (M) {
            return;
        }
        this.simpleActionBar.f0();
        this.a.H1(true);
        if (yxa.P || this.s == 5) {
            return;
        }
        yxa.P = true;
        SharedPreferences.Editor edit = pq7.f1().edit();
        edit.putBoolean("stickersReorderingHintUsed", yxa.P);
        edit.apply();
        w51.g(this, new ls9(getParentActivity(), xo6.M0(2131744300, null)), 3250).j();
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
    public final void m0(ArrayList arrayList, suc sucVar) {
        ArrayList arrayList2;
        ArrayList arrayList3;
        final byte b;
        int i;
        boolean z;
        int size;
        int i2;
        int i3;
        x57 e0 = x57.e0(this.currentAccount);
        yuc yucVar = this.a;
        byte b2 = this.s;
        if (yucVar == null || (!yucVar.n3 && !this.r && this.n <= 0)) {
            if (b2 == 5) {
                ArrayList arrayList4 = new ArrayList(pq7.v1(this.currentAccount).w0(e0.u0(b2)));
                this.w = arrayList4;
                this.d = arrayList4;
            } else {
                this.d = new ArrayList(pq7.v1(this.currentAccount).w0(e0.u0(b2)));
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
            arrayList.add(htc.C(1, R.drawable.msg2_trending, xo6.M0(2131750756, null), size3 > 0 ? xo6.E(size3, ',') : ""));
            if (i5 > 0) {
                this.archivedRow = arrayList.size();
                if (b2 == 0) {
                    arrayList.add(htc.C(2, R.drawable.msg2_archived_stickers, xo6.M0(2131754081, null), xo6.E(i5, ',')));
                } else {
                    b2 = b2;
                    arrayList.add(htc.f(xo6.M0(b2 == 5 ? 2131754087 : 2131754086, null), xo6.E(i5, ','), 2));
                    arrayList.size();
                    arrayList.add(htc.C(3, R.drawable.msg2_smile_status, xo6.M0(2131751119, null), size4 > 0 ? xo6.E(size4, ',') : ""));
                }
            }
            b2 = b2;
            arrayList.size();
            arrayList.add(htc.C(3, R.drawable.msg2_smile_status, xo6.M0(2131751119, null), size4 > 0 ? xo6.E(size4, ',') : ""));
        } else if (i5 > 0) {
            this.archivedRow = arrayList.size();
            if (b2 == 0) {
                arrayList.add(htc.C(2, R.drawable.msg2_archived_stickers, xo6.M0(2131754081, null), xo6.E(i5, ',')));
            } else {
                arrayList.add(htc.f(xo6.M0(b2 == 5 ? 2131754087 : 2131754086, null), xo6.E(i5, ','), 2));
            }
            if (b2 == 1) {
                arrayList.add(htc.E(xo6.M0(2131754082, null)));
            }
        }
        if (b2 == 0) {
            arrayList.size();
            String M0 = xo6.M0(2131751273, null);
            htc htcVar = new htc(43);
            htcVar.d = 4;
            htcVar.k = R.drawable.msg2_reactions2;
            htcVar.m = M0;
            htcVar.G = new fz9(this, (byte) 17);
            arrayList.add(htcVar);
            arrayList.add(htc.E(j0(xo6.M0(b2 == 5 ? 2131751108 : 2131744316, null))));
            arrayList.add(htc.v(xo6.M0(2131744297, null)));
            this.suggestRow = arrayList.size();
            String M02 = xo6.M0(2131743848, null);
            int i6 = yxa.C;
            String M03 = i6 != 0 ? i6 != 1 ? xo6.M0(2131743845, null) : xo6.M0(2131743846, null) : xo6.M0(2131743847, null);
            htc htcVar2 = new htc(43);
            htcVar2.d = 5;
            htcVar2.m = M02;
            htcVar2.n = M03;
            arrayList.add(htcVar2);
            this.largeEmojiRow = arrayList.size();
            htc i7 = htc.i(6, xo6.M0(2131748670, null));
            i7.N(yxa.P0);
            arrayList.add(i7);
            this.dynamicPackOrder = arrayList.size();
            htc i8 = htc.i(7, xo6.M0(2131751262, null));
            i8.N(yxa.V);
            arrayList.add(i8);
            arrayList.add(htc.E(xo6.M0(2131751261, null)));
        }
        if (b2 == 5) {
            htc i9 = htc.i(9, xo6.M0(2131743862, null));
            i9.N(yxa.D);
            arrayList.add(i9);
            arrayList.add(htc.E(xo6.M0(2131743861, null)));
        }
        if (this.d.size() > 0) {
            sucVar.V();
            if (b2 != 5) {
                i3 = (!this.e.isEmpty() && b2 == 0) ? 2131752041 : 2131752042;
                sucVar.M();
                ArrayList arrayList5 = this.d;
                size = arrayList5.size();
                i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList5.get(i2);
                    i2++;
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                    int i10 = fnb.b;
                    htc M = htc.M(fnb.class);
                    M.H = tL_messages_stickerSet;
                    final byte b4 = 0;
                    M.E = new View.OnClickListener(this) { // from class: nnb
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
                                    if (view != null && (view.getParent() instanceof gnb)) {
                                        gnb gnbVar = (gnb) view.getParent();
                                        final TLRPC.TL_messages_stickerSet stickersSet = gnbVar.getStickersSet();
                                        g76 K = g76.K(stickersActivity, gnbVar);
                                        final byte b6 = 0;
                                        K.b(R.drawable.msg_archive, xo6.M0(2131744308, null), new Runnable() { // from class: pnb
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
                                                            d61.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            tk4.g(e, true);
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
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, xo6.M0(2131744296, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            tk4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.p0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, false);
                                        final byte b7 = 1;
                                        K.l(R.drawable.msg_link, xo6.M0(2131744313, null), new Runnable() { // from class: pnb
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
                                                            d61.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            tk4.g(e, true);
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
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, xo6.M0(2131744296, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            tk4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.p0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        K.b(R.drawable.msg_reorder, xo6.M0(2131744301, null), new abb(stickersActivity, gnbVar, (byte) 23), false);
                                        final byte b8 = 2;
                                        K.l(R.drawable.msg_share, xo6.M0(2131744296, null), new Runnable() { // from class: pnb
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
                                                            d61.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            tk4.g(e, true);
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
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, xo6.M0(2131744296, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            tk4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.p0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        final byte b9 = 3;
                                        K.m(R.drawable.msg_delete, new Runnable() { // from class: pnb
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
                                                            d61.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            tk4.g(e, true);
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
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, xo6.M0(2131744296, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            tk4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.p0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, xo6.M0(2131744305, null), !stickersSet.set.official, true);
                                        K.j0 = j38.T2;
                                        K.c0();
                                        break;
                                    }
                                    break;
                                case 1:
                                    stickersActivity.u0(view);
                                    break;
                                default:
                                    stickersActivity.t0(view);
                                    break;
                            }
                        }
                    };
                    M.F = new View.OnClickListener(this) { // from class: nnb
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
                                    if (view != null && (view.getParent() instanceof gnb)) {
                                        gnb gnbVar = (gnb) view.getParent();
                                        final TLRPC.TL_messages_stickerSet stickersSet = gnbVar.getStickersSet();
                                        g76 K = g76.K(stickersActivity, gnbVar);
                                        final byte b6 = 0;
                                        K.b(R.drawable.msg_archive, xo6.M0(2131744308, null), new Runnable() { // from class: pnb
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
                                                            d61.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            tk4.g(e, true);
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
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, xo6.M0(2131744296, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            tk4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.p0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, false);
                                        final byte b7 = 1;
                                        K.l(R.drawable.msg_link, xo6.M0(2131744313, null), new Runnable() { // from class: pnb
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
                                                            d61.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            tk4.g(e, true);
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
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, xo6.M0(2131744296, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            tk4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.p0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        K.b(R.drawable.msg_reorder, xo6.M0(2131744301, null), new abb(stickersActivity, gnbVar, (byte) 23), false);
                                        final byte b8 = 2;
                                        K.l(R.drawable.msg_share, xo6.M0(2131744296, null), new Runnable() { // from class: pnb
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
                                                            d61.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            tk4.g(e, true);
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
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, xo6.M0(2131744296, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            tk4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.p0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        final byte b9 = 3;
                                        K.m(R.drawable.msg_delete, new Runnable() { // from class: pnb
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
                                                            d61.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            tk4.g(e, true);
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
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, xo6.M0(2131744296, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            tk4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.p0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, xo6.M0(2131744305, null), !stickersSet.set.official, true);
                                        K.j0 = j38.T2;
                                        K.c0();
                                        break;
                                    }
                                    break;
                                case 1:
                                    stickersActivity.u0(view);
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
                sucVar.L();
                sucVar.U();
                if (b2 != 1) {
                    arrayList.add(htc.E(xo6.M0(2131748309, null)));
                } else if (b2 != 5) {
                    arrayList.add(htc.E(null));
                }
            }
            arrayList.add(htc.v(xo6.M0(i3, null)));
            sucVar.M();
            ArrayList arrayList52 = this.d;
            size = arrayList52.size();
            i2 = 0;
            while (i2 < size) {
            }
            sucVar.L();
            sucVar.U();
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
                    arrayList.add(htc.E(null));
                }
                arrayList.add(htc.v(xo6.M0(2131750758, null)));
                ArrayList arrayList6 = this.e;
                int size5 = arrayList6.size();
                while (i < size5) {
                    Object obj2 = arrayList6.get(i);
                    i++;
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) obj2;
                    int i11 = rg4.b;
                    htc M2 = htc.M(rg4.class);
                    M2.H = stickerSetCovered;
                    M2.E = new View.OnClickListener(this) { // from class: nnb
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
                                    if (view != null && (view.getParent() instanceof gnb)) {
                                        gnb gnbVar = (gnb) view.getParent();
                                        final TLRPC.TL_messages_stickerSet stickersSet = gnbVar.getStickersSet();
                                        g76 K = g76.K(stickersActivity, gnbVar);
                                        final byte b6 = 0;
                                        K.b(R.drawable.msg_archive, xo6.M0(2131744308, null), new Runnable() { // from class: pnb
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
                                                            d61.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            tk4.g(e, true);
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
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, xo6.M0(2131744296, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            tk4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.p0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, false);
                                        final byte b7 = 1;
                                        K.l(R.drawable.msg_link, xo6.M0(2131744313, null), new Runnable() { // from class: pnb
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
                                                            d61.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            tk4.g(e, true);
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
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, xo6.M0(2131744296, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            tk4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.p0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        K.b(R.drawable.msg_reorder, xo6.M0(2131744301, null), new abb(stickersActivity, gnbVar, (byte) 23), false);
                                        final byte b8 = 2;
                                        K.l(R.drawable.msg_share, xo6.M0(2131744296, null), new Runnable() { // from class: pnb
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
                                                            d61.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            tk4.g(e, true);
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
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, xo6.M0(2131744296, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            tk4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.p0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        final byte b9 = 3;
                                        K.m(R.drawable.msg_delete, new Runnable() { // from class: pnb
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
                                                            d61.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            tk4.g(e, true);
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
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, xo6.M0(2131744296, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            tk4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.p0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, xo6.M0(2131744305, null), !stickersSet.set.official, true);
                                        K.j0 = j38.T2;
                                        K.c0();
                                        break;
                                    }
                                    break;
                                case 1:
                                    stickersActivity.u0(view);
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
                    htc c = htc.c(8, R.drawable.msg2_trending, xo6.M0(2131744891, null));
                    c.r = true;
                    arrayList.add(c);
                }
            }
            b5 = 5;
        }
        if (b2 == b5) {
            arrayList.add(htc.E(j0(xo6.M0(b2 == b5 ? 2131751108 : 2131744316, null))));
        }
    }

    public final ArrayList n0() {
        x57 e0 = x57.e0(this.currentAccount);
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
        sb.append(pq7.v1(this.currentAccount).S2);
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
        x57 e0 = x57.e0(this.currentAccount);
        byte b = this.s;
        e0.E(b);
        if (b == 0) {
            x57.e0(this.currentAccount).A();
            x57.e0(this.currentAccount).E(1);
            x57.e0(this.currentAccount).E(5);
        } else if (b == 6) {
            x57.e0(this.currentAccount).z();
            j38.f(this.currentAccount).b(this, j38.C0);
        }
        j38.f(this.currentAccount).b(this, j38.z0);
        j38.f(this.currentAccount).b(this, j38.b1);
        j38.f(this.currentAccount).b(this, j38.B0);
        j38.f(this.currentAccount).b(this, j38.o5);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.s == 6) {
            j38.f(this.currentAccount).n(this, j38.C0);
        }
        j38.f(this.currentAccount).n(this, j38.z0);
        j38.f(this.currentAccount).n(this, j38.b1);
        j38.f(this.currentAccount).n(this, j38.B0);
        j38.f(this.currentAccount).n(this, j38.o5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        yuc yucVar = this.a;
        if (yucVar != null) {
            yucVar.j3.O(true);
        }
    }

    public final /* synthetic */ void p0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        x57.e0(this.currentAccount).j2(getParentActivity(), tL_messages_stickerSet, 0, this, true, true);
    }

    public final /* synthetic */ void q0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        x57.e0(this.currentAccount).j2(getParentActivity(), tL_messages_stickerSet, !tL_messages_stickerSet.set.archived ? 1 : 2, this, true, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r0(int i, ArrayList arrayList) {
        final byte b;
        ArrayList[] arrayListArr;
        int i2;
        int i3;
        l0();
        final x57 e0 = x57.e0(this.currentAccount);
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
        long t = x57.t(arrayListArr3[b]);
        jArr[b] = t;
        e0.O1(b, e0.c0[b], t, arrayListArr3[b]);
        j38 notificationCenter = e0.getNotificationCenter();
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(b);
        objArr[z ? 1 : 0] = Boolean.TRUE;
        notificationCenter.k(j38.z0, objArr);
        TLMethod_messages_toggleStickerSets tLMethod_messages_toggleStickerSets = new TLMethod_messages_toggleStickerSets();
        tLMethod_messages_toggleStickerSets.stickersets = arrayList2;
        if (i8 == 0) {
            tLMethod_messages_toggleStickerSets.uninstall = z;
        } else if (i8 == z) {
            tLMethod_messages_toggleStickerSets.archive = z;
        }
        e0.getConnectionsManager().sendRequest(tLMethod_messages_toggleStickerSets, new RequestDelegate() { // from class: t37
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                final x57 x57Var = x57.this;
                boolean z2 = i8;
                final StickersActivity stickersActivity = this;
                final byte b3 = b;
                final int i9 = z2 ? 1 : 0;
                cn.g3(new Runnable() { // from class: m47
                    @Override // java.lang.Runnable
                    public final void run() {
                        x57 x57Var2 = x57.this;
                        boolean z3 = i9;
                        byte b4 = b3;
                        if (!z3) {
                            x57Var2.d1(b4, false, true);
                            return;
                        }
                        TLObject tLObject2 = tLObject;
                        if (tLObject2 instanceof TLRPC.TL_messages_stickerSetInstallResultArchive) {
                            x57Var2.E1(stickersActivity, true, b4, (TLRPC.TL_messages_stickerSetInstallResultArchive) tLObject2);
                        }
                        x57Var2.e1(b4, false, false, true, null);
                    }
                });
            }
        });
    }

    public final void s0(htc htcVar, View view) {
        Object obj = htcVar.H;
        if (obj instanceof TLRPC.TL_messages_stickerSet) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
            if (!this.x.isEmpty()) {
                z0((gnb) view);
                return;
            }
            ArrayList<TLRPC.Document> arrayList = tL_messages_stickerSet.documents;
            if (arrayList == null || arrayList.isEmpty()) {
                return;
            }
            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
            if (stickerSet == null || !stickerSet.emojis) {
                showDialog(new iob(getParentActivity(), this, null, tL_messages_stickerSet, null, null));
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
            TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet.set;
            tL_inputStickerSetID.id = stickerSet2.id;
            tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
            arrayList2.add(tL_inputStickerSetID);
            showDialog(new o54(this, getParentActivity(), getResourceProvider(), arrayList2));
        }
        boolean z = obj instanceof TLRPC.StickerSetCovered;
        byte b = this.s;
        if (z) {
            TLRPC.TL_inputStickerSetID tL_inputStickerSetID2 = new TLRPC.TL_inputStickerSetID();
            TLRPC.StickerSet stickerSet3 = ((TLRPC.StickerSetCovered) obj).set;
            tL_inputStickerSetID2.id = stickerSet3.id;
            tL_inputStickerSetID2.access_hash = stickerSet3.access_hash;
            if (b != 5) {
                showDialog(new iob(getParentActivity(), this, tL_inputStickerSetID2, null, null, null));
                return;
            }
            ArrayList arrayList3 = new ArrayList(1);
            arrayList3.add(tL_inputStickerSetID2);
            showDialog(new o54(this, getParentActivity(), getResourceProvider(), arrayList3));
            return;
        }
        switch (htcVar.d) {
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
                    x57.e0(this.currentAccount).g1(true, true);
                    showDialog(new o54(this, getParentActivity(), getResourceProvider(), arrayList4));
                    break;
                } else {
                    vqc vqcVar = new vqc(getParentActivity(), this, new jrc(getParentActivity(), new snb(this), new TLRPC.StickerSetCovered[10], new LongSparseArray(), new LongSparseArray(), null, null), null);
                    this.c = vqcVar;
                    vqcVar.show();
                    break;
                }
            case 2:
                presentFragment(new iu(b));
                break;
            case 3:
                presentFragment(new StickersActivity(5, null));
                break;
            case 4:
                presentFragment(new gm9());
                break;
            case 5:
                g76 K = g76.K(this, view);
                K.h(new he(view, (byte) 7), xo6.M0(2131743847, null), yxa.C == 0);
                K.h(new he(view, (byte) 8), xo6.M0(2131743846, null), yxa.C == 1);
                K.h(new he(view, (byte) 9), xo6.M0(2131743845, null), yxa.C == 2);
                K.c0();
                break;
            case 6:
                yxa.P0 = !yxa.P0;
                SharedPreferences.Editor edit = pq7.f1().edit();
                edit.putBoolean("allowBigEmoji", yxa.P0);
                edit.apply();
                ((g5c) view).setChecked(yxa.P0);
                break;
            case 7:
                yxa.P();
                ((g5c) view).setChecked(yxa.V);
                break;
            case 9:
                yxa.D = !yxa.D;
                SharedPreferences.Editor edit2 = pq7.f1().edit();
                edit2.putBoolean("suggestAnimatedEmoji", yxa.D);
                edit2.apply();
                ((g5c) view).setChecked(yxa.D);
                break;
        }
    }

    public final void t0(View view) {
        sg4 sg4Var = (sg4) view.getParent();
        TLRPC.StickerSetCovered stickerSet = sg4Var.getStickerSet();
        Long valueOf = Long.valueOf(stickerSet.set.id);
        ArrayList arrayList = this.f;
        if (arrayList.contains(valueOf)) {
            return;
        }
        arrayList.add(Long.valueOf(stickerSet.set.id));
        sg4Var.f.a(true, true);
        boolean z = sg4Var.w;
        int i = this.currentAccount;
        if (z) {
            x57.e0(i).j2(getParentActivity(), stickerSet, 0, this, false, false);
        } else {
            x57.e0(i).j2(getParentActivity(), stickerSet, 2, this, false, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6, types: [org.telegram.tgnet.TLRPC$StickerSetCovered] */
    /* JADX WARN: Type inference failed for: r12v9 */
    public final void u0(View view) {
        gnb gnbVar;
        TLRPC.TL_messages_stickerSet stickersSet;
        ?? r12;
        if (view == null || !(view.getParent() instanceof ViewGroup)) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (!(viewGroup.getParent() instanceof gnb) || (stickersSet = (gnbVar = (gnb) viewGroup.getParent()).getStickersSet()) == null || stickersSet.set == null) {
            return;
        }
        int i = 0;
        if (gnbVar.H != view) {
            if (gnbVar.I == view) {
                x57.e0(this.currentAccount).j2(getParentActivity(), stickersSet, 0, this, false, true);
                return;
            } else {
                if (gnbVar.J == view) {
                    showDialog(new z19((org.telegram.ui.ActionBar.e) this, 11, false));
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
        x57.e0(this.currentAccount).j2(getParentActivity(), r12 == 0 ? stickersSet : r12, 2, this, false, false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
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
            jxa C0 = jxa.C0(this.fragmentView.getContext(), null, sb2, false, sb2);
            C0.m2 = new eg9(this, (byte) 18);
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
                        alertDialog$Builder.a.V = xo6.a0(null, null, 2131751417, xo6.G(size3, "StickerSets", new Object[0]));
                        alertDialog$Builder.a.X = xo6.a0(null, null, 2131751416, Integer.valueOf(size3));
                        M0 = xo6.M0(2131751521, null);
                    } else {
                        alertDialog$Builder.a.V = xo6.a0(null, null, 2131754095, xo6.G(size3, "StickerSets", new Object[0]));
                        alertDialog$Builder.a.X = xo6.a0(null, null, 2131754094, Integer.valueOf(size3));
                        M0 = xo6.M0(2131754125, null);
                    }
                    alertDialog$Builder.j(M0, new xg(this, arrayList, i, (byte) 17));
                    alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                    ef efVar = alertDialog$Builder.a;
                    showDialog(efVar);
                    if (i != 1 || (textView = (TextView) efVar.d(-1)) == null) {
                        return;
                    }
                    n9c.X(textView, l8c.k7, null);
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
                        x57.e0(this.currentAccount).j2(getParentActivity(), tL_messages_stickerSet3, !tL_messages_stickerSet3.set.archived ? 1 : 2, stickersActivity, true, true);
                    } else {
                        stickersActivity = this;
                        if (i == 1) {
                            x57.e0(stickersActivity.currentAccount).j2(stickersActivity.getParentActivity(), tL_messages_stickerSet3, 0, stickersActivity, true, true);
                        } else if (i == 2) {
                            try {
                                Intent intent = new Intent("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", stickersActivity.o0(tL_messages_stickerSet3));
                                stickersActivity.getParentActivity().startActivityForResult(Intent.createChooser(intent, xo6.M0(2131744296, null)), 500);
                            } catch (Exception e) {
                                tk4.g(e, true);
                            }
                        } else if (i == 3) {
                            try {
                                ((ClipboardManager) org.telegram.messenger.a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity.o0(tL_messages_stickerSet3)));
                                d61.j(stickersActivity).j();
                            } catch (Exception e2) {
                                tk4.g(e2, true);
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
            x57 e0 = x57.e0(this.currentAccount);
            long[] jArr = e0.b0;
            ArrayList[] arrayListArr = e0.K;
            byte b = this.s;
            jArr[b] = x57.t(arrayListArr[b]);
            this.n++;
            TLMethod_messages_reorderStickerSets tLMethod_messages_reorderStickerSets = new TLMethod_messages_reorderStickerSets();
            tLMethod_messages_reorderStickerSets.masks = b == 1;
            byte b2 = 5;
            tLMethod_messages_reorderStickerSets.emojis = b == 5;
            int i = 0;
            while (i < this.d.size()) {
                i = ide.f(i, 1, ((TLRPC.TL_messages_stickerSet) this.d.get(i)).set.id, tLMethod_messages_reorderStickerSets.order);
            }
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_messages_reorderStickerSets, new aka(this, b2));
            j38.f(this.currentAccount).k(j38.z0, Integer.valueOf(b), Boolean.TRUE);
            if (yxa.V) {
                yxa.P();
                d61.b0(this).I(R.raw.filter_reorder, xo6.M0(2131751260, null), xo6.M0(2131751259, null)).j();
                this.a.j3.O(true);
            }
        }
    }

    public final void y0(View view) {
        if (view instanceof b7c) {
            b7c b7cVar = (b7c) view;
            String T = x57.e0(this.currentAccount).T();
            if (T != null) {
                if (T.startsWith("animated_")) {
                    try {
                        rn m = rn.m(this.currentAccount, Long.parseLong(T.substring(9)), null, 2);
                        m.b(b7cVar.getValueBackupImageView());
                        b7cVar.getValueBackupImageView().setImageDrawable(m);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) x57.e0(this.currentAccount).r.get(T);
                if (tL_availableReaction != null) {
                    b7cVar.getValueBackupImageView().getImageReceiver().c0(xz5.b(tL_availableReaction.center_icon), "100_100_lastreactframe", hw3.d(tL_availableReaction.static_icon.thumbs, l8c.U6, 1.0f, false), "webp", tL_availableReaction, 1);
                }
            }
        }
    }

    public final void z0(gnb gnbVar) {
        TLRPC.TL_messages_stickerSet stickersSet = gnbVar.getStickersSet();
        if (stickersSet == null) {
            return;
        }
        Long valueOf = Long.valueOf(stickersSet.set.id);
        HashSet hashSet = this.x;
        if (hashSet.contains(valueOf)) {
            hashSet.remove(Long.valueOf(stickersSet.set.id));
            gnbVar.b(false, true);
        } else {
            hashSet.add(Long.valueOf(stickersSet.set.id));
            gnbVar.b(true, true);
        }
        this.a.j3.O(true);
        k0();
    }
}
