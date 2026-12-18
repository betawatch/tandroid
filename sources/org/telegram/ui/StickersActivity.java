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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class StickersActivity extends org.telegram.ui.ActionBar.e implements r18 {
    public qsc a;
    private int archivedRow;
    public zi2 b;
    public qoc c;
    public ArrayList d;
    private int dynamicPackOrder;
    public ArrayList e;
    public final ArrayList f;
    private int featuredRow;
    public g3b h;
    private int largeEmojiRow;
    public int n;
    public boolean r;
    public final byte s;
    private int suggestRow;
    public ArrayList w;
    public final HashSet x;
    public final qlb y;

    /* JADX WARN: Multi-variable type inference failed */
    public StickersActivity(int i, ArrayList arrayList) {
        super(null);
        this.f = new ArrayList();
        this.x = new HashSet();
        this.y = new qlb(this, (byte) 0);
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
            Object obj2 = ((zqc) obj).H;
            if (obj2 instanceof TLRPC.TL_messages_stickerSet) {
                arrayList2.add((TLRPC.TL_messages_stickerSet) obj2);
            }
        }
        this.d = arrayList2;
        this.r = true;
        Collections.sort(l47.d0(this.currentAccount).t0(this.s), new i11(this, (byte) 9));
        qlb qlbVar = this.y;
        cm.r(qlbVar);
        cm.g3(qlbVar, 1000L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(j6c.Di));
        hashSet.add(Integer.valueOf(j6c.Ei));
        hashSet.add(Integer.valueOf(j6c.t6));
        hashSet.add(Integer.valueOf(j6c.A6));
        hashSet.add(Integer.valueOf(j6c.C6));
        hashSet.add(Integer.valueOf(j6c.D6));
        hashSet.add(Integer.valueOf(j6c.v6));
        hashSet.add(Integer.valueOf(j6c.X6));
        hashSet.add(Integer.valueOf(j6c.c6));
        hashSet.add(Integer.valueOf(j6c.t8));
        hashSet.add(Integer.valueOf(j6c.s8));
        hashSet.add(Integer.valueOf(j6c.n8));
        hashSet.add(Integer.valueOf(j6c.u8));
        hashSet.add(Integer.valueOf(j6c.p8));
        hashSet.add(Integer.valueOf(j6c.m8));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        ArrayList arrayList;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new af0(false));
        byte b = this.s;
        if (b == 0) {
            this.simpleActionBar.setTitle(on6.M0(2131744381, null));
        } else if (b == 1) {
            this.simpleActionBar.setTitle(on6.M0(2131748361, null));
        } else if (b == 5) {
            this.simpleActionBar.setTitle(on6.M0(2131751155, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new h39(this, (byte) 18));
        f3b z = this.simpleActionBar.z();
        z.b(2, R.drawable.msg_share, null, null, cm.M(54.0f), null);
        z.b(0, R.drawable.msg_archive, null, null, cm.M(54.0f), null);
        this.h = z.b(1, R.drawable.msg_delete, null, null, cm.M(54.0f), null);
        if (b != 5 || (arrayList = this.w) == null) {
            this.d = new ArrayList(ep7.s1(this.currentAccount).w0(l47.d0(this.currentAccount).t0(b)));
        } else {
            this.d = arrayList;
        }
        this.e = n0();
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        final byte b2 = 0;
        qsc qscVar = new qsc(this, new rvc(this) { // from class: slb
            public final /* synthetic */ StickersActivity b;

            {
                this.b = this;
            }

            @Override // rvc
            public final void a(Object obj, Object obj2) {
                byte b3 = b2;
                StickersActivity stickersActivity = this.b;
                switch (b3) {
                    case 0:
                        stickersActivity.m0((ArrayList) obj, (ksc) obj2);
                        break;
                    default:
                        ((Integer) obj).getClass();
                        stickersActivity.A0((ArrayList) obj2);
                        break;
                }
            }
        }, new tlb(this), new tlb(this));
        this.a = qscVar;
        qscVar.y1();
        this.a.setFocusable(true);
        this.a.setSectionsDrawBackground(true);
        this.a.setTag(7);
        final byte b3 = 1;
        this.a.L1(new rvc(this) { // from class: slb
            public final /* synthetic */ StickersActivity b;

            {
                this.b = this;
            }

            @Override // rvc
            public final void a(Object obj, Object obj2) {
                byte b32 = b3;
                StickersActivity stickersActivity = this.b;
                switch (b32) {
                    case 0:
                        stickersActivity.m0((ArrayList) obj, (ksc) obj2);
                        break;
                    default:
                        ((Integer) obj).getClass();
                        stickersActivity.A0((ArrayList) obj2);
                        break;
                }
            }
        }, false);
        zi2 zi2Var = new zi2((byte) 6, this, null == true ? 1 : 0);
        this.b = zi2Var;
        zi2Var.i1(1);
        this.a.setLayoutManager(this.b);
        frameLayout.addView(this.a, zdf.c(-1.0f, -1));
        return this.fragmentView;
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = v18.z0;
        byte b = this.s;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == b) {
                this.f.clear();
            }
            this.a.k3.O(true);
        } else if (i == v18.B0 || i == v18.C0) {
            this.a.k3.O(true);
        } else if (i == v18.b1 && ((Integer) objArr[0]).intValue() == b) {
            this.a.k3.O(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final bn9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        int i = j6c.X5;
        arrayList.add(new o7c(this.a, 16, new Class[]{ilb.class, z4c.class, f3c.class}, (Paint) null, (Drawable[]) null, (n7c) null, i));
        arrayList.add(new o7c(this.a, 0, new Class[]{f3c.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, j6c.G6));
        arrayList.add(new o7c(this.a, 0, new Class[]{f3c.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, j6c.H6));
        arrayList.add(new o7c(this.a, TLObject.FLAG_13, new Class[]{ilb.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, i));
        arrayList.add(new o7c(this.a, TLObject.FLAG_14, new Class[]{ilb.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, j6c.e7));
        qoc qocVar = this.c;
        if (qocVar != null) {
            arrayList.addAll(qocVar.N());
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
                spannableStringBuilder.setSpan(new qj((Object) this, (byte) 3), indexOf, indexOf + 9, 18);
                return spannableStringBuilder;
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
        return str;
    }

    public final void k0() {
        HashSet hashSet = this.x;
        int size = hashSet.size();
        boolean K = this.simpleActionBar.K();
        int i = 0;
        if (size <= 0) {
            if (K) {
                this.simpleActionBar.J();
                this.a.G1(false);
                w0();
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
        this.simpleActionBar.X(size, K);
        if (K) {
            return;
        }
        this.simpleActionBar.e0();
        this.a.G1(true);
        if (hwa.Q || this.s == 5) {
            return;
        }
        hwa.Q = true;
        SharedPreferences.Editor edit = ep7.e1().edit();
        edit.putBoolean("stickersReorderingHintUsed", hwa.Q);
        edit.apply();
        w41.g(this, new tq9(getParentActivity(), on6.M0(2131744374, null)), 3250).j();
    }

    public final void l0() {
        this.x.clear();
        this.a.k3.O(true);
        k0();
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0288 A[LOOP:1: B:63:0x0286->B:64:0x0288, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x02d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m0(ArrayList arrayList, ksc kscVar) {
        ArrayList arrayList2;
        ArrayList arrayList3;
        final byte b;
        int i;
        boolean z;
        int size;
        int i2;
        int i3;
        l47 d0 = l47.d0(this.currentAccount);
        qsc qscVar = this.a;
        byte b2 = this.s;
        if (qscVar == null || (!qscVar.o3 && !this.r && this.n <= 0)) {
            if (b2 == 5) {
                ArrayList arrayList4 = new ArrayList(ep7.s1(this.currentAccount).w0(d0.t0(b2)));
                this.w = arrayList4;
                this.d = arrayList4;
            } else {
                this.d = new ArrayList(ep7.s1(this.currentAccount).w0(d0.t0(b2)));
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
        int i5 = d0.f0[b2];
        int size4 = d0.t0(5).size();
        final byte b3 = 2;
        if (b2 == 0) {
            this.featuredRow = arrayList.size();
            arrayList.add(zqc.C(1, R.drawable.msg2_trending, on6.M0(2131750792, null), size3 > 0 ? on6.E(size3, ',') : ""));
            if (i5 > 0) {
                this.archivedRow = arrayList.size();
                if (b2 == 0) {
                    arrayList.add(zqc.C(2, R.drawable.msg2_archived_stickers, on6.M0(2131754113, null), on6.E(i5, ',')));
                } else {
                    b2 = b2;
                    arrayList.add(zqc.f(on6.M0(b2 == 5 ? 2131754119 : 2131754118, null), on6.E(i5, ','), 2));
                    arrayList.size();
                    arrayList.add(zqc.C(3, R.drawable.msg2_smile_status, on6.M0(2131751155, null), size4 > 0 ? on6.E(size4, ',') : ""));
                }
            }
            b2 = b2;
            arrayList.size();
            arrayList.add(zqc.C(3, R.drawable.msg2_smile_status, on6.M0(2131751155, null), size4 > 0 ? on6.E(size4, ',') : ""));
        } else if (i5 > 0) {
            this.archivedRow = arrayList.size();
            if (b2 == 0) {
                arrayList.add(zqc.C(2, R.drawable.msg2_archived_stickers, on6.M0(2131754113, null), on6.E(i5, ',')));
            } else {
                arrayList.add(zqc.f(on6.M0(b2 == 5 ? 2131754119 : 2131754118, null), on6.E(i5, ','), 2));
            }
            if (b2 == 1) {
                arrayList.add(zqc.E(on6.M0(2131754114, null)));
            }
        }
        if (b2 == 0) {
            arrayList.size();
            String M0 = on6.M0(2131751309, null);
            zqc zqcVar = new zqc(43);
            zqcVar.d = 4;
            zqcVar.k = R.drawable.msg2_reactions2;
            zqcVar.m = M0;
            zqcVar.G = new nx9(this, (byte) 14);
            arrayList.add(zqcVar);
            arrayList.add(zqc.E(j0(on6.M0(b2 == 5 ? 2131751144 : 2131744390, null))));
            arrayList.add(zqc.v(on6.M0(2131744371, null)));
            this.suggestRow = arrayList.size();
            String M02 = on6.M0(2131743922, null);
            int i6 = hwa.D;
            String M03 = i6 != 0 ? i6 != 1 ? on6.M0(2131743919, null) : on6.M0(2131743920, null) : on6.M0(2131743921, null);
            zqc zqcVar2 = new zqc(43);
            zqcVar2.d = 5;
            zqcVar2.m = M02;
            zqcVar2.n = M03;
            arrayList.add(zqcVar2);
            this.largeEmojiRow = arrayList.size();
            zqc i7 = zqc.i(6, on6.M0(2131748716, null));
            i7.N(hwa.P0);
            arrayList.add(i7);
            this.dynamicPackOrder = arrayList.size();
            zqc i8 = zqc.i(7, on6.M0(2131751298, null));
            i8.N(hwa.W);
            arrayList.add(i8);
            arrayList.add(zqc.E(on6.M0(2131751297, null)));
        }
        if (b2 == 5) {
            zqc i9 = zqc.i(9, on6.M0(2131743936, null));
            i9.N(hwa.E);
            arrayList.add(i9);
            arrayList.add(zqc.E(on6.M0(2131743935, null)));
        }
        if (this.d.size() > 0) {
            kscVar.V();
            if (b2 != 5) {
                i3 = (!this.e.isEmpty() && b2 == 0) ? 2131752077 : 2131752078;
                kscVar.M();
                ArrayList arrayList5 = this.d;
                size = arrayList5.size();
                i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList5.get(i2);
                    i2++;
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                    int i10 = hlb.b;
                    zqc M = zqc.M(hlb.class);
                    M.H = tL_messages_stickerSet;
                    final byte b4 = 0;
                    M.E = new View.OnClickListener(this) { // from class: plb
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
                                    if (view != null && (view.getParent() instanceof ilb)) {
                                        ilb ilbVar = (ilb) view.getParent();
                                        final TLRPC.TL_messages_stickerSet stickersSet = ilbVar.getStickersSet();
                                        y56 K = y56.K(stickersActivity, ilbVar);
                                        final byte b6 = 0;
                                        K.b(R.drawable.msg_archive, on6.M0(2131744382, null), new Runnable() { // from class: rlb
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
                                                            d51.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            pj4.g(e, true);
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
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, on6.M0(2131744370, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            pj4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.p0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, false);
                                        final byte b7 = 1;
                                        K.l(R.drawable.msg_link, on6.M0(2131744387, null), new Runnable() { // from class: rlb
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
                                                            d51.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            pj4.g(e, true);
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
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, on6.M0(2131744370, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            pj4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.p0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        K.b(R.drawable.msg_reorder, on6.M0(2131744375, null), new gab(stickersActivity, ilbVar, (byte) 14), false);
                                        final byte b8 = 2;
                                        K.l(R.drawable.msg_share, on6.M0(2131744370, null), new Runnable() { // from class: rlb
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
                                                            d51.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            pj4.g(e, true);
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
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, on6.M0(2131744370, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            pj4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.p0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        final byte b9 = 3;
                                        K.m(R.drawable.msg_delete, new Runnable() { // from class: rlb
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
                                                            d51.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            pj4.g(e, true);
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
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, on6.M0(2131744370, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            pj4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.p0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, on6.M0(2131744379, null), !stickersSet.set.official, true);
                                        K.j0 = v18.T2;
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
                    M.F = new View.OnClickListener(this) { // from class: plb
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
                                    if (view != null && (view.getParent() instanceof ilb)) {
                                        ilb ilbVar = (ilb) view.getParent();
                                        final TLRPC.TL_messages_stickerSet stickersSet = ilbVar.getStickersSet();
                                        y56 K = y56.K(stickersActivity, ilbVar);
                                        final byte b6 = 0;
                                        K.b(R.drawable.msg_archive, on6.M0(2131744382, null), new Runnable() { // from class: rlb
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
                                                            d51.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            pj4.g(e, true);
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
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, on6.M0(2131744370, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            pj4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.p0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, false);
                                        final byte b7 = 1;
                                        K.l(R.drawable.msg_link, on6.M0(2131744387, null), new Runnable() { // from class: rlb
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
                                                            d51.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            pj4.g(e, true);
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
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, on6.M0(2131744370, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            pj4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.p0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        K.b(R.drawable.msg_reorder, on6.M0(2131744375, null), new gab(stickersActivity, ilbVar, (byte) 14), false);
                                        final byte b8 = 2;
                                        K.l(R.drawable.msg_share, on6.M0(2131744370, null), new Runnable() { // from class: rlb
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
                                                            d51.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            pj4.g(e, true);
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
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, on6.M0(2131744370, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            pj4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.p0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        final byte b9 = 3;
                                        K.m(R.drawable.msg_delete, new Runnable() { // from class: rlb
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
                                                            d51.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            pj4.g(e, true);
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
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, on6.M0(2131744370, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            pj4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.p0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, on6.M0(2131744379, null), !stickersSet.set.official, true);
                                        K.j0 = v18.T2;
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
                kscVar.L();
                kscVar.U();
                if (b2 != 1) {
                    arrayList.add(zqc.E(on6.M0(2131748355, null)));
                } else if (b2 != 5) {
                    arrayList.add(zqc.E(null));
                }
            }
            arrayList.add(zqc.v(on6.M0(i3, null)));
            kscVar.M();
            ArrayList arrayList52 = this.d;
            size = arrayList52.size();
            i2 = 0;
            while (i2 < size) {
            }
            kscVar.L();
            kscVar.U();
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
                    arrayList.add(zqc.E(null));
                }
                arrayList.add(zqc.v(on6.M0(2131750794, null)));
                ArrayList arrayList6 = this.e;
                int size5 = arrayList6.size();
                while (i < size5) {
                    Object obj2 = arrayList6.get(i);
                    i++;
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) obj2;
                    int i11 = nf4.b;
                    zqc M2 = zqc.M(nf4.class);
                    M2.H = stickerSetCovered;
                    M2.E = new View.OnClickListener(this) { // from class: plb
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
                                    if (view != null && (view.getParent() instanceof ilb)) {
                                        ilb ilbVar = (ilb) view.getParent();
                                        final TLRPC.TL_messages_stickerSet stickersSet = ilbVar.getStickersSet();
                                        y56 K = y56.K(stickersActivity, ilbVar);
                                        final byte b6 = 0;
                                        K.b(R.drawable.msg_archive, on6.M0(2131744382, null), new Runnable() { // from class: rlb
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
                                                            d51.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            pj4.g(e, true);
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
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, on6.M0(2131744370, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            pj4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.p0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, false);
                                        final byte b7 = 1;
                                        K.l(R.drawable.msg_link, on6.M0(2131744387, null), new Runnable() { // from class: rlb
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
                                                            d51.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            pj4.g(e, true);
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
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, on6.M0(2131744370, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            pj4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.p0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        K.b(R.drawable.msg_reorder, on6.M0(2131744375, null), new gab(stickersActivity, ilbVar, (byte) 14), false);
                                        final byte b8 = 2;
                                        K.l(R.drawable.msg_share, on6.M0(2131744370, null), new Runnable() { // from class: rlb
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
                                                            d51.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            pj4.g(e, true);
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
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, on6.M0(2131744370, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            pj4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.p0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        final byte b9 = 3;
                                        K.m(R.drawable.msg_delete, new Runnable() { // from class: rlb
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
                                                            d51.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            pj4.g(e, true);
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
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, on6.M0(2131744370, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            pj4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.p0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, on6.M0(2131744379, null), !stickersSet.set.official, true);
                                        K.j0 = v18.T2;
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
                    zqc c = zqc.c(8, R.drawable.msg2_trending, on6.M0(2131744936, null));
                    c.r = true;
                    arrayList.add(c);
                }
            }
            b5 = 5;
        }
        if (b2 == b5) {
            arrayList.add(zqc.E(j0(on6.M0(b2 == b5 ? 2131751144 : 2131744390, null))));
        }
    }

    public final ArrayList n0() {
        l47 d0 = l47.d0(this.currentAccount);
        ArrayList[] arrayListArr = d0.w0;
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

    public final String o0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        Locale locale = Locale.US;
        StringBuilder sb = new StringBuilder("https://");
        sb.append(ep7.s1(this.currentAccount).S2);
        sb.append("/");
        return String.format(locale, y40.k(sb, tL_messages_stickerSet.set.emojis ? "addemoji" : "addstickers", "/%s"), tL_messages_stickerSet.set.short_name);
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
        l47 d0 = l47.d0(this.currentAccount);
        byte b = this.s;
        d0.D(b);
        if (b == 0) {
            l47.d0(this.currentAccount).z();
            l47.d0(this.currentAccount).D(1);
            l47.d0(this.currentAccount).D(5);
        } else if (b == 6) {
            l47.d0(this.currentAccount).y();
            v18.f(this.currentAccount).b(this, v18.C0);
        }
        v18.f(this.currentAccount).b(this, v18.z0);
        v18.f(this.currentAccount).b(this, v18.b1);
        v18.f(this.currentAccount).b(this, v18.B0);
        v18.f(this.currentAccount).b(this, v18.k5);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.s == 6) {
            v18.f(this.currentAccount).n(this, v18.C0);
        }
        v18.f(this.currentAccount).n(this, v18.z0);
        v18.f(this.currentAccount).n(this, v18.b1);
        v18.f(this.currentAccount).n(this, v18.B0);
        v18.f(this.currentAccount).n(this, v18.k5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        qsc qscVar = this.a;
        if (qscVar != null) {
            qscVar.k3.O(true);
        }
    }

    public final /* synthetic */ void p0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        l47.d0(this.currentAccount).i2(getParentActivity(), tL_messages_stickerSet, 0, this, true, true);
    }

    public final /* synthetic */ void q0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        l47.d0(this.currentAccount).i2(getParentActivity(), tL_messages_stickerSet, !tL_messages_stickerSet.set.archived ? 1 : 2, this, true, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r0(int i, ArrayList arrayList) {
        final byte b;
        ArrayList[] arrayListArr;
        int i2;
        int i3;
        l0();
        final l47 d0 = l47.d0(this.currentAccount);
        int i4 = 1;
        int i5 = i == 1 ? 0 : 1;
        long[] jArr = d0.b0;
        ArrayList[] arrayListArr2 = d0.K;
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
                    d0.M.l(tL_messages_stickerSet.set.id);
                    d0.N.l(tL_messages_stickerSet.set.id);
                    d0.R.remove(tL_messages_stickerSet.set.short_name);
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
        long s = l47.s(arrayListArr3[b]);
        jArr[b] = s;
        d0.N1(b, d0.c0[b], s, arrayListArr3[b]);
        v18 notificationCenter = d0.getNotificationCenter();
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(b);
        objArr[z ? 1 : 0] = Boolean.TRUE;
        notificationCenter.k(v18.z0, objArr);
        TLRPC.TL_messages_toggleStickerSets tL_messages_toggleStickerSets = new TLRPC.TL_messages_toggleStickerSets();
        tL_messages_toggleStickerSets.stickersets = arrayList2;
        if (i8 == 0) {
            tL_messages_toggleStickerSets.uninstall = z;
        } else if (i8 == z) {
            tL_messages_toggleStickerSets.archive = z;
        }
        d0.getConnectionsManager().sendRequest(tL_messages_toggleStickerSets, new RequestDelegate() { // from class: k27
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                final l47 l47Var = l47.this;
                boolean z2 = i8;
                final StickersActivity stickersActivity = this;
                final byte b3 = b;
                final int i9 = z2 ? 1 : 0;
                cm.f3(new Runnable() { // from class: d37
                    @Override // java.lang.Runnable
                    public final void run() {
                        l47 l47Var2 = l47.this;
                        boolean z3 = i9;
                        byte b4 = b3;
                        if (!z3) {
                            l47Var2.c1(b4, false, true);
                            return;
                        }
                        TLObject tLObject2 = tLObject;
                        if (tLObject2 instanceof TLRPC.TL_messages_stickerSetInstallResultArchive) {
                            l47Var2.D1(stickersActivity, true, b4, (TLRPC.TL_messages_stickerSetInstallResultArchive) tLObject2);
                        }
                        l47Var2.d1(b4, false, false, true, null);
                    }
                });
            }
        });
    }

    public final void s0(zqc zqcVar, View view) {
        Object obj = zqcVar.H;
        if (obj instanceof TLRPC.TL_messages_stickerSet) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
            if (!this.x.isEmpty()) {
                y0((ilb) view);
                return;
            }
            ArrayList<TLRPC.Document> arrayList = tL_messages_stickerSet.documents;
            if (arrayList == null || arrayList.isEmpty()) {
                return;
            }
            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
            if (stickerSet == null || !stickerSet.emojis) {
                showDialog(new lmb(getParentActivity(), this, null, tL_messages_stickerSet, null, null));
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
            TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet.set;
            tL_inputStickerSetID.id = stickerSet2.id;
            tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
            arrayList2.add(tL_inputStickerSetID);
            showDialog(new h44(this, getParentActivity(), getResourceProvider(), arrayList2));
        }
        boolean z = obj instanceof TLRPC.StickerSetCovered;
        byte b = this.s;
        if (z) {
            TLRPC.TL_inputStickerSetID tL_inputStickerSetID2 = new TLRPC.TL_inputStickerSetID();
            TLRPC.StickerSet stickerSet3 = ((TLRPC.StickerSetCovered) obj).set;
            tL_inputStickerSetID2.id = stickerSet3.id;
            tL_inputStickerSetID2.access_hash = stickerSet3.access_hash;
            if (b != 5) {
                showDialog(new lmb(getParentActivity(), this, tL_inputStickerSetID2, null, null, null));
                return;
            }
            ArrayList arrayList3 = new ArrayList(1);
            arrayList3.add(tL_inputStickerSetID2);
            showDialog(new h44(this, getParentActivity(), getResourceProvider(), arrayList3));
            return;
        }
        switch (zqcVar.d) {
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
                    l47.d0(this.currentAccount).f1(true, true);
                    showDialog(new h44(this, getParentActivity(), getResourceProvider(), arrayList4));
                    break;
                } else {
                    qoc qocVar = new qoc(getParentActivity(), this, new epc(getParentActivity(), new ulb(this), new TLRPC.StickerSetCovered[10], new LongSparseArray(), new LongSparseArray(), null, null), null);
                    this.c = qocVar;
                    qocVar.show();
                    break;
                }
            case 2:
                presentFragment(new ht(b));
                break;
            case 3:
                presentFragment(new StickersActivity(5, null));
                break;
            case 4:
                presentFragment(new mk9());
                break;
            case 5:
                y56 K = y56.K(this, view);
                K.h(new gd(view, (byte) 7), on6.M0(2131743921, null), hwa.D == 0);
                K.h(new gd(view, (byte) 8), on6.M0(2131743920, null), hwa.D == 1);
                K.h(new gd(view, (byte) 9), on6.M0(2131743919, null), hwa.D == 2);
                K.c0();
                break;
            case 6:
                hwa.P0 = !hwa.P0;
                SharedPreferences.Editor edit = ep7.e1().edit();
                edit.putBoolean("allowBigEmoji", hwa.P0);
                edit.apply();
                ((f3c) view).setChecked(hwa.P0);
                break;
            case 7:
                hwa.N();
                ((f3c) view).setChecked(hwa.W);
                break;
            case 9:
                hwa.E = !hwa.E;
                SharedPreferences.Editor edit2 = ep7.e1().edit();
                edit2.putBoolean("suggestAnimatedEmoji", hwa.E);
                edit2.apply();
                ((f3c) view).setChecked(hwa.E);
                break;
        }
    }

    public final void t0(View view) {
        of4 of4Var = (of4) view.getParent();
        TLRPC.StickerSetCovered stickerSet = of4Var.getStickerSet();
        Long valueOf = Long.valueOf(stickerSet.set.id);
        ArrayList arrayList = this.f;
        if (arrayList.contains(valueOf)) {
            return;
        }
        arrayList.add(Long.valueOf(stickerSet.set.id));
        of4Var.f.a(true, true);
        boolean z = of4Var.w;
        int i = this.currentAccount;
        if (z) {
            l47.d0(i).i2(getParentActivity(), stickerSet, 0, this, false, false);
        } else {
            l47.d0(i).i2(getParentActivity(), stickerSet, 2, this, false, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6, types: [org.telegram.tgnet.TLRPC$StickerSetCovered] */
    /* JADX WARN: Type inference failed for: r12v9 */
    public final void u0(View view) {
        ilb ilbVar;
        TLRPC.TL_messages_stickerSet stickersSet;
        ?? r12;
        if (view == null || !(view.getParent() instanceof ViewGroup)) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (!(viewGroup.getParent() instanceof ilb) || (stickersSet = (ilbVar = (ilb) viewGroup.getParent()).getStickersSet()) == null || stickersSet.set == null) {
            return;
        }
        int i = 0;
        if (ilbVar.H != view) {
            if (ilbVar.I == view) {
                l47.d0(this.currentAccount).i2(getParentActivity(), stickersSet, 0, this, false, true);
                return;
            } else {
                if (ilbVar.J == view) {
                    showDialog(new m09((org.telegram.ui.ActionBar.e) this, 11, false));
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
        l47.d0(this.currentAccount).i2(getParentActivity(), r12 == 0 ? stickersSet : r12, 2, this, false, false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(int i) {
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
            tva B0 = tva.B0(this.fragmentView.getContext(), null, sb2, false, sb2);
            B0.m2 = new kf8(this, (byte) 28);
            B0.show();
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
                        alertDialog$Builder.a.V = on6.a0(null, null, 2131751453, on6.G(size3, "StickerSets", new Object[0]));
                        alertDialog$Builder.a.X = on6.a0(null, null, 2131751452, Integer.valueOf(size3));
                        M0 = on6.M0(2131751557, null);
                    } else {
                        alertDialog$Builder.a.V = on6.a0(null, null, 2131754127, on6.G(size3, "StickerSets", new Object[0]));
                        alertDialog$Builder.a.X = on6.a0(null, null, 2131754126, Integer.valueOf(size3));
                        M0 = on6.M0(2131754157, null);
                    }
                    alertDialog$Builder.j(M0, new xf(this, arrayList, i, (byte) 17));
                    alertDialog$Builder.g(on6.M0(2131752564, null), null);
                    ee eeVar = alertDialog$Builder.a;
                    showDialog(eeVar);
                    if (i != 1 || (textView = (TextView) eeVar.d(-1)) == null) {
                        return;
                    }
                    m7c.X(textView, j6c.k7, null);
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
                        l47.d0(this.currentAccount).i2(getParentActivity(), tL_messages_stickerSet3, !tL_messages_stickerSet3.set.archived ? 1 : 2, stickersActivity, true, true);
                    } else {
                        stickersActivity = this;
                        if (i == 1) {
                            l47.d0(stickersActivity.currentAccount).i2(stickersActivity.getParentActivity(), tL_messages_stickerSet3, 0, stickersActivity, true, true);
                        } else if (i == 2) {
                            try {
                                Intent intent = new Intent("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", stickersActivity.o0(tL_messages_stickerSet3));
                                stickersActivity.getParentActivity().startActivityForResult(Intent.createChooser(intent, on6.M0(2131744370, null)), 500);
                            } catch (Exception e) {
                                pj4.g(e, true);
                            }
                        } else if (i == 3) {
                            try {
                                ((ClipboardManager) org.telegram.messenger.a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity.o0(tL_messages_stickerSet3)));
                                d51.j(stickersActivity).j();
                            } catch (Exception e2) {
                                pj4.g(e2, true);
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
                            stickersActivity.a.k3.O(true);
                            stickersActivity.k0();
                        }
                    }
                }
                stickersActivity.l0();
            }
        }
    }

    public final void w0() {
        if (this.r) {
            this.r = false;
            l47 d0 = l47.d0(this.currentAccount);
            long[] jArr = d0.b0;
            ArrayList[] arrayListArr = d0.K;
            byte b = this.s;
            jArr[b] = l47.s(arrayListArr[b]);
            this.n++;
            TLRPC.TL_messages_reorderStickerSets tL_messages_reorderStickerSets = new TLRPC.TL_messages_reorderStickerSets();
            tL_messages_reorderStickerSets.masks = b == 1;
            tL_messages_reorderStickerSets.emojis = b == 5;
            int i = 0;
            while (i < this.d.size()) {
                i = mke.f(i, 1, ((TLRPC.TL_messages_stickerSet) this.d.get(i)).set.id, tL_messages_reorderStickerSets.order);
            }
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_reorderStickerSets, new u2a(this, (byte) 7));
            v18.f(this.currentAccount).k(v18.z0, Integer.valueOf(b), Boolean.TRUE);
            if (hwa.W) {
                hwa.N();
                d51.b0(this).I(R.raw.filter_reorder, on6.M0(2131751296, null), on6.M0(2131751295, null)).j();
                this.a.k3.O(true);
            }
        }
    }

    public final void x0(View view) {
        if (view instanceof z4c) {
            z4c z4cVar = (z4c) view;
            String S = l47.d0(this.currentAccount).S();
            if (S != null) {
                if (S.startsWith("animated_")) {
                    try {
                        rm m = rm.m(this.currentAccount, Long.parseLong(S.substring(9)), null, 2);
                        m.b(z4cVar.getValueBackupImageView());
                        z4cVar.getValueBackupImageView().setImageDrawable(m);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) l47.d0(this.currentAccount).r.get(S);
                if (tL_availableReaction != null) {
                    z4cVar.getValueBackupImageView().getImageReceiver().c0(qy5.b(tL_availableReaction.center_icon), "100_100_lastreactframe", av3.d(tL_availableReaction.static_icon.thumbs, j6c.U6, 1.0f, false), "webp", tL_availableReaction, 1);
                }
            }
        }
    }

    public final void y0(ilb ilbVar) {
        TLRPC.TL_messages_stickerSet stickersSet = ilbVar.getStickersSet();
        if (stickersSet == null) {
            return;
        }
        Long valueOf = Long.valueOf(stickersSet.set.id);
        HashSet hashSet = this.x;
        if (hashSet.contains(valueOf)) {
            hashSet.remove(Long.valueOf(stickersSet.set.id));
            ilbVar.b(false, true);
        } else {
            hashSet.add(Long.valueOf(stickersSet.set.id));
            ilbVar.b(true, true);
        }
        this.a.k3.O(true);
        k0();
    }
}
