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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class StickersActivity extends org.telegram.ui.ActionBar.e implements ax7 {
    public l8f a;
    private int archivedRow;
    public jh2 b;
    public o4f c;
    public ArrayList d;
    private int dynamicPackOrder;
    public ArrayList e;
    public final ArrayList f;
    private int featuredRow;
    public nva h;
    private int largeEmojiRow;
    public int n;
    public boolean r;
    public final byte s;
    private int suggestRow;
    public ArrayList w;
    public final HashSet x;
    public final sdb y;

    /* JADX WARN: Multi-variable type inference failed */
    public StickersActivity(int i, ArrayList arrayList) {
        super(null);
        this.f = new ArrayList();
        this.x = new HashSet();
        this.y = new sdb(this, (byte) 0);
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
            Object obj2 = ((v6f) obj).H;
            if (obj2 instanceof TLRPC.TL_messages_stickerSet) {
                arrayList2.add((TLRPC.TL_messages_stickerSet) obj2);
            }
        }
        this.d = arrayList2;
        this.r = true;
        Collections.sort(zz6.e0(this.currentAccount).u0(this.s), new b11(this, (byte) 10));
        sdb sdbVar = this.y;
        nm.r(sdbVar);
        nm.i3(sdbVar, 1000L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.Di));
        hashSet.add(Integer.valueOf(yle.Ei));
        hashSet.add(Integer.valueOf(yle.t6));
        hashSet.add(Integer.valueOf(yle.A6));
        hashSet.add(Integer.valueOf(yle.C6));
        hashSet.add(Integer.valueOf(yle.D6));
        hashSet.add(Integer.valueOf(yle.v6));
        hashSet.add(Integer.valueOf(yle.X6));
        hashSet.add(Integer.valueOf(yle.c6));
        hashSet.add(Integer.valueOf(yle.t8));
        hashSet.add(Integer.valueOf(yle.s8));
        hashSet.add(Integer.valueOf(yle.n8));
        hashSet.add(Integer.valueOf(yle.u8));
        hashSet.add(Integer.valueOf(yle.p8));
        hashSet.add(Integer.valueOf(yle.m8));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        ArrayList arrayList;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new ff0(false));
        byte b = this.s;
        if (b == 0) {
            this.simpleActionBar.setTitle(fj6.M0(2131744277, null));
        } else if (b == 1) {
            this.simpleActionBar.setTitle(fj6.M0(2131748285, null));
        } else if (b == 5) {
            this.simpleActionBar.setTitle(fj6.M0(2131751119, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new sv8(this, (byte) 21));
        mva B = this.simpleActionBar.B();
        B.b(2, R.drawable.msg_share, null, null, nm.M(54.0f), null);
        B.b(0, R.drawable.msg_archive, null, null, nm.M(54.0f), null);
        this.h = B.b(1, R.drawable.msg_delete, null, null, nm.M(54.0f), null);
        if (b != 5 || (arrayList = this.w) == null) {
            this.d = new ArrayList(mk7.w1(this.currentAccount).x0(zz6.e0(this.currentAccount).u0(b)));
        } else {
            this.d = arrayList;
        }
        this.e = o0();
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        final byte b2 = 0;
        l8f l8fVar = new l8f(this, new nbf(this) { // from class: udb
            public final /* synthetic */ StickersActivity b;

            {
                this.b = this;
            }

            @Override // nbf
            public final void a(Object obj, Object obj2) {
                byte b3 = b2;
                StickersActivity stickersActivity = this.b;
                switch (b3) {
                    case 0:
                        stickersActivity.n0((ArrayList) obj, (f8f) obj2);
                        break;
                    default:
                        ((Integer) obj).getClass();
                        stickersActivity.A0((ArrayList) obj2);
                        break;
                }
            }
        }, new vdb(this), new vdb(this));
        this.a = l8fVar;
        l8fVar.z1();
        this.a.setFocusable(true);
        this.a.setSectionsDrawBackground(true);
        this.a.setTag(7);
        final byte b3 = 1;
        this.a.N1(new nbf(this) { // from class: udb
            public final /* synthetic */ StickersActivity b;

            {
                this.b = this;
            }

            @Override // nbf
            public final void a(Object obj, Object obj2) {
                byte b32 = b3;
                StickersActivity stickersActivity = this.b;
                switch (b32) {
                    case 0:
                        stickersActivity.n0((ArrayList) obj, (f8f) obj2);
                        break;
                    default:
                        ((Integer) obj).getClass();
                        stickersActivity.A0((ArrayList) obj2);
                        break;
                }
            }
        }, false);
        jh2 jh2Var = new jh2(this, (byte) 6, null == true ? 1 : 0);
        this.b = jh2Var;
        jh2Var.i1(1);
        this.a.setLayoutManager(this.b);
        frameLayout.addView(this.a, euh.c(-1.0f, -1));
        return this.fragmentView;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ex7.z0;
        byte b = this.s;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == b) {
                this.f.clear();
            }
            this.a.j3.O(true);
        } else if (i == ex7.B0 || i == ex7.C0) {
            this.a.j3.O(true);
        } else if (i == ex7.b1 && ((Integer) objArr[0]).intValue() == b) {
            this.a.j3.O(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ch9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        int i = yle.X5;
        arrayList.add(new cne(this.a, 16, new Class[]{kdb.class, nke.class, tie.class}, (Paint) null, (Drawable[]) null, (bne) null, i));
        arrayList.add(new cne(this.a, 0, new Class[]{tie.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, yle.G6));
        arrayList.add(new cne(this.a, 0, new Class[]{tie.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, yle.H6));
        arrayList.add(new cne(this.a, TLObject.FLAG_13, new Class[]{kdb.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, i));
        arrayList.add(new cne(this.a, TLObject.FLAG_14, new Class[]{kdb.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, yle.e7));
        o4f o4fVar = this.c;
        if (o4fVar != null) {
            arrayList.addAll(o4fVar.O());
        }
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final CharSequence k0(String str) {
        int indexOf = str.indexOf("@stickers");
        if (indexOf != -1) {
            try {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                spannableStringBuilder.setSpan(new jj((Object) this, (byte) 4), indexOf, indexOf + 9, 18);
                return spannableStringBuilder;
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
        return str;
    }

    public final void l0() {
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
        this.simpleActionBar.a0(size, N);
        if (N) {
            return;
        }
        this.simpleActionBar.h0();
        this.a.I1(true);
        if (apa.P || this.s == 5) {
            return;
        }
        apa.P = true;
        SharedPreferences.Editor edit = mk7.g1().edit();
        edit.putBoolean("stickersReorderingHintUsed", apa.P);
        edit.apply();
        o41.g(this, new sk9(getParentActivity(), fj6.M0(2131744270, null)), 3250).j();
    }

    public final void m0() {
        this.x.clear();
        this.a.j3.O(true);
        l0();
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0288 A[LOOP:1: B:63:0x0286->B:64:0x0288, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x02d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n0(ArrayList arrayList, f8f f8fVar) {
        ArrayList arrayList2;
        ArrayList arrayList3;
        final byte b;
        int i;
        boolean z;
        int size;
        int i2;
        int i3;
        zz6 e0 = zz6.e0(this.currentAccount);
        l8f l8fVar = this.a;
        byte b2 = this.s;
        if (l8fVar == null || (!l8fVar.n3 && !this.r && this.n <= 0)) {
            if (b2 == 5) {
                ArrayList arrayList4 = new ArrayList(mk7.w1(this.currentAccount).x0(e0.u0(b2)));
                this.w = arrayList4;
                this.d = arrayList4;
            } else {
                this.d = new ArrayList(mk7.w1(this.currentAccount).x0(e0.u0(b2)));
            }
        }
        this.e = new ArrayList(o0());
        int i4 = 0;
        while (true) {
            int size2 = this.e.size();
            arrayList2 = this.e;
            arrayList3 = this.f;
            b = 1;
            if (i4 >= size2) {
                break;
            }
            if (arrayList3.contains(Long.valueOf(((juc) arrayList2.get(i4)).set.id))) {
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
            arrayList.add(v6f.C(1, R.drawable.msg2_trending, fj6.M0(2131750756, null), size3 > 0 ? fj6.E(size3, ',') : ""));
            if (i5 > 0) {
                this.archivedRow = arrayList.size();
                if (b2 == 0) {
                    arrayList.add(v6f.C(2, R.drawable.msg2_archived_stickers, fj6.M0(2131754081, null), fj6.E(i5, ',')));
                } else {
                    b2 = b2;
                    arrayList.add(v6f.f(fj6.M0(b2 == 5 ? 2131754087 : 2131754086, null), fj6.E(i5, ','), 2));
                    arrayList.size();
                    arrayList.add(v6f.C(3, R.drawable.msg2_smile_status, fj6.M0(2131751119, null), size4 > 0 ? fj6.E(size4, ',') : ""));
                }
            }
            b2 = b2;
            arrayList.size();
            arrayList.add(v6f.C(3, R.drawable.msg2_smile_status, fj6.M0(2131751119, null), size4 > 0 ? fj6.E(size4, ',') : ""));
        } else if (i5 > 0) {
            this.archivedRow = arrayList.size();
            if (b2 == 0) {
                arrayList.add(v6f.C(2, R.drawable.msg2_archived_stickers, fj6.M0(2131754081, null), fj6.E(i5, ',')));
            } else {
                arrayList.add(v6f.f(fj6.M0(b2 == 5 ? 2131754087 : 2131754086, null), fj6.E(i5, ','), 2));
            }
            if (b2 == 1) {
                arrayList.add(v6f.E(fj6.M0(2131754082, null)));
            }
        }
        if (b2 == 0) {
            arrayList.size();
            String M0 = fj6.M0(2131751273, null);
            v6f v6fVar = new v6f(43);
            v6fVar.d = 4;
            v6fVar.k = R.drawable.msg2_reactions2;
            v6fVar.m = M0;
            v6fVar.G = new fq9(this, (byte) 17);
            arrayList.add(v6fVar);
            arrayList.add(v6f.E(k0(fj6.M0(b2 == 5 ? 2131751108 : 2131744286, null))));
            arrayList.add(v6f.v(fj6.M0(2131744267, null)));
            this.suggestRow = arrayList.size();
            String M02 = fj6.M0(2131743817, null);
            int i6 = apa.C;
            String M03 = i6 != 0 ? i6 != 1 ? fj6.M0(2131743814, null) : fj6.M0(2131743815, null) : fj6.M0(2131743816, null);
            v6f v6fVar2 = new v6f(43);
            v6fVar2.d = 5;
            v6fVar2.m = M02;
            v6fVar2.n = M03;
            arrayList.add(v6fVar2);
            this.largeEmojiRow = arrayList.size();
            v6f i7 = v6f.i(6, fj6.M0(2131748670, null));
            i7.N(apa.P0);
            arrayList.add(i7);
            this.dynamicPackOrder = arrayList.size();
            v6f i8 = v6f.i(7, fj6.M0(2131751262, null));
            i8.N(apa.V);
            arrayList.add(i8);
            arrayList.add(v6f.E(fj6.M0(2131751261, null)));
        }
        if (b2 == 5) {
            v6f i9 = v6f.i(9, fj6.M0(2131743831, null));
            i9.N(apa.D);
            arrayList.add(i9);
            arrayList.add(v6f.E(fj6.M0(2131743830, null)));
        }
        if (this.d.size() > 0) {
            f8fVar.V();
            if (b2 != 5) {
                i3 = (!this.e.isEmpty() && b2 == 0) ? 2131752041 : 2131752042;
                f8fVar.M();
                ArrayList arrayList5 = this.d;
                size = arrayList5.size();
                i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList5.get(i2);
                    i2++;
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                    int i10 = jdb.b;
                    v6f M = v6f.M(jdb.class);
                    M.H = tL_messages_stickerSet;
                    final byte b4 = 0;
                    M.E = new View.OnClickListener(this) { // from class: rdb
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
                                    if (view != null && (view.getParent() instanceof kdb)) {
                                        kdb kdbVar = (kdb) view.getParent();
                                        final TLRPC.TL_messages_stickerSet stickersSet = kdbVar.getStickersSet();
                                        h16 K = h16.K(stickersActivity, kdbVar);
                                        final byte b6 = 0;
                                        K.b(R.drawable.msg_archive, fj6.M0(2131744278, null), new Runnable() { // from class: tdb
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b6) {
                                                    case 0:
                                                        stickersActivity.r0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.p0(tL_messages_stickerSet2)));
                                                            v41.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            ug4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.p0(tL_messages_stickerSet3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, fj6.M0(2131744266, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            ug4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.q0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, false);
                                        final byte b7 = 1;
                                        K.l(R.drawable.msg_link, fj6.M0(2131744283, null), new Runnable() { // from class: tdb
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b7) {
                                                    case 0:
                                                        stickersActivity.r0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.p0(tL_messages_stickerSet2)));
                                                            v41.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            ug4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.p0(tL_messages_stickerSet3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, fj6.M0(2131744266, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            ug4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.q0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        K.b(R.drawable.msg_reorder, fj6.M0(2131744271, null), new o1b(stickersActivity, kdbVar, (byte) 23), false);
                                        final byte b8 = 2;
                                        K.l(R.drawable.msg_share, fj6.M0(2131744266, null), new Runnable() { // from class: tdb
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b8) {
                                                    case 0:
                                                        stickersActivity.r0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.p0(tL_messages_stickerSet2)));
                                                            v41.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            ug4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.p0(tL_messages_stickerSet3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, fj6.M0(2131744266, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            ug4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.q0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        final byte b9 = 3;
                                        K.m(R.drawable.msg_delete, new Runnable() { // from class: tdb
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b9) {
                                                    case 0:
                                                        stickersActivity.r0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.p0(tL_messages_stickerSet2)));
                                                            v41.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            ug4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.p0(tL_messages_stickerSet3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, fj6.M0(2131744266, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            ug4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.q0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, fj6.M0(2131744275, null), !stickersSet.set.official, true);
                                        K.j0 = ex7.T2;
                                        K.c0();
                                        break;
                                    }
                                    break;
                                case 1:
                                    stickersActivity.v0(view);
                                    break;
                                default:
                                    stickersActivity.u0(view);
                                    break;
                            }
                        }
                    };
                    M.F = new View.OnClickListener(this) { // from class: rdb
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
                                    if (view != null && (view.getParent() instanceof kdb)) {
                                        kdb kdbVar = (kdb) view.getParent();
                                        final TLRPC.TL_messages_stickerSet stickersSet = kdbVar.getStickersSet();
                                        h16 K = h16.K(stickersActivity, kdbVar);
                                        final byte b6 = 0;
                                        K.b(R.drawable.msg_archive, fj6.M0(2131744278, null), new Runnable() { // from class: tdb
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b6) {
                                                    case 0:
                                                        stickersActivity.r0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.p0(tL_messages_stickerSet2)));
                                                            v41.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            ug4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.p0(tL_messages_stickerSet3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, fj6.M0(2131744266, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            ug4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.q0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, false);
                                        final byte b7 = 1;
                                        K.l(R.drawable.msg_link, fj6.M0(2131744283, null), new Runnable() { // from class: tdb
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b7) {
                                                    case 0:
                                                        stickersActivity.r0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.p0(tL_messages_stickerSet2)));
                                                            v41.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            ug4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.p0(tL_messages_stickerSet3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, fj6.M0(2131744266, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            ug4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.q0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        K.b(R.drawable.msg_reorder, fj6.M0(2131744271, null), new o1b(stickersActivity, kdbVar, (byte) 23), false);
                                        final byte b8 = 2;
                                        K.l(R.drawable.msg_share, fj6.M0(2131744266, null), new Runnable() { // from class: tdb
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b8) {
                                                    case 0:
                                                        stickersActivity.r0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.p0(tL_messages_stickerSet2)));
                                                            v41.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            ug4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.p0(tL_messages_stickerSet3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, fj6.M0(2131744266, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            ug4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.q0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        final byte b9 = 3;
                                        K.m(R.drawable.msg_delete, new Runnable() { // from class: tdb
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b9) {
                                                    case 0:
                                                        stickersActivity.r0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.p0(tL_messages_stickerSet2)));
                                                            v41.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            ug4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.p0(tL_messages_stickerSet3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, fj6.M0(2131744266, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            ug4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.q0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, fj6.M0(2131744275, null), !stickersSet.set.official, true);
                                        K.j0 = ex7.T2;
                                        K.c0();
                                        break;
                                    }
                                    break;
                                case 1:
                                    stickersActivity.v0(view);
                                    break;
                                default:
                                    stickersActivity.u0(view);
                                    break;
                            }
                        }
                    };
                    M.N(this.x.contains(Long.valueOf(tL_messages_stickerSet.set.id)));
                    arrayList.add(M);
                }
                f8fVar.L();
                f8fVar.U();
                if (b2 != 1) {
                    arrayList.add(v6f.E(fj6.M0(2131748279, null)));
                } else if (b2 != 5) {
                    arrayList.add(v6f.E(null));
                }
            }
            arrayList.add(v6f.v(fj6.M0(i3, null)));
            f8fVar.M();
            ArrayList arrayList52 = this.d;
            size = arrayList52.size();
            i2 = 0;
            while (i2 < size) {
            }
            f8fVar.L();
            f8fVar.U();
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
                    arrayList.add(v6f.E(null));
                }
                arrayList.add(v6f.v(fj6.M0(2131750758, null)));
                ArrayList arrayList6 = this.e;
                int size5 = arrayList6.size();
                while (i < size5) {
                    Object obj2 = arrayList6.get(i);
                    i++;
                    juc jucVar = (juc) obj2;
                    int i11 = uc4.b;
                    v6f M2 = v6f.M(uc4.class);
                    M2.H = jucVar;
                    M2.E = new View.OnClickListener(this) { // from class: rdb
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
                                    if (view != null && (view.getParent() instanceof kdb)) {
                                        kdb kdbVar = (kdb) view.getParent();
                                        final TLRPC.TL_messages_stickerSet stickersSet = kdbVar.getStickersSet();
                                        h16 K = h16.K(stickersActivity, kdbVar);
                                        final byte b6 = 0;
                                        K.b(R.drawable.msg_archive, fj6.M0(2131744278, null), new Runnable() { // from class: tdb
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b6) {
                                                    case 0:
                                                        stickersActivity.r0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.p0(tL_messages_stickerSet2)));
                                                            v41.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            ug4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.p0(tL_messages_stickerSet3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, fj6.M0(2131744266, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            ug4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.q0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, false);
                                        final byte b7 = 1;
                                        K.l(R.drawable.msg_link, fj6.M0(2131744283, null), new Runnable() { // from class: tdb
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b7) {
                                                    case 0:
                                                        stickersActivity.r0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.p0(tL_messages_stickerSet2)));
                                                            v41.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            ug4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.p0(tL_messages_stickerSet3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, fj6.M0(2131744266, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            ug4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.q0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        K.b(R.drawable.msg_reorder, fj6.M0(2131744271, null), new o1b(stickersActivity, kdbVar, (byte) 23), false);
                                        final byte b8 = 2;
                                        K.l(R.drawable.msg_share, fj6.M0(2131744266, null), new Runnable() { // from class: tdb
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b8) {
                                                    case 0:
                                                        stickersActivity.r0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.p0(tL_messages_stickerSet2)));
                                                            v41.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            ug4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.p0(tL_messages_stickerSet3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, fj6.M0(2131744266, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            ug4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.q0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        final byte b9 = 3;
                                        K.m(R.drawable.msg_delete, new Runnable() { // from class: tdb
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b9) {
                                                    case 0:
                                                        stickersActivity.r0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.p0(tL_messages_stickerSet2)));
                                                            v41.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            ug4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.p0(tL_messages_stickerSet3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, fj6.M0(2131744266, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            ug4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.q0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, fj6.M0(2131744275, null), !stickersSet.set.official, true);
                                        K.j0 = ex7.T2;
                                        K.c0();
                                        break;
                                    }
                                    break;
                                case 1:
                                    stickersActivity.v0(view);
                                    break;
                                default:
                                    stickersActivity.u0(view);
                                    break;
                            }
                        }
                    };
                    M2.u = arrayList3.contains(Long.valueOf(jucVar.set.id));
                    arrayList.add(M2);
                }
                if (z) {
                    v6f c = v6f.c(8, R.drawable.msg2_trending, fj6.M0(2131744861, null));
                    c.r = true;
                    arrayList.add(c);
                }
            }
            b5 = 5;
        }
        if (b2 == b5) {
            arrayList.add(v6f.E(k0(fj6.M0(b2 == b5 ? 2131751108 : 2131744286, null))));
        }
    }

    public final ArrayList o0() {
        zz6 e0 = zz6.e0(this.currentAccount);
        ArrayList[] arrayListArr = e0.w0;
        if (this.s != 5) {
            return arrayListArr[0];
        }
        ArrayList arrayList = new ArrayList(arrayListArr[1]);
        int i = 0;
        while (i < arrayList.size()) {
            if (arrayList.get(i) == null || e0.E0(((juc) arrayList.get(i)).set.id, false)) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (this.x.isEmpty()) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        m0();
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        zz6 e0 = zz6.e0(this.currentAccount);
        byte b = this.s;
        e0.E(b);
        if (b == 0) {
            zz6.e0(this.currentAccount).A();
            zz6.e0(this.currentAccount).E(1);
            zz6.e0(this.currentAccount).E(5);
        } else if (b == 6) {
            zz6.e0(this.currentAccount).z();
            ex7.f(this.currentAccount).b(this, ex7.C0);
        }
        ex7.f(this.currentAccount).b(this, ex7.z0);
        ex7.f(this.currentAccount).b(this, ex7.b1);
        ex7.f(this.currentAccount).b(this, ex7.B0);
        ex7.f(this.currentAccount).b(this, ex7.o5);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.s == 6) {
            ex7.f(this.currentAccount).n(this, ex7.C0);
        }
        ex7.f(this.currentAccount).n(this, ex7.z0);
        ex7.f(this.currentAccount).n(this, ex7.b1);
        ex7.f(this.currentAccount).n(this, ex7.B0);
        ex7.f(this.currentAccount).n(this, ex7.o5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        l8f l8fVar = this.a;
        if (l8fVar != null) {
            l8fVar.j3.O(true);
        }
    }

    public final String p0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        Locale locale = Locale.US;
        StringBuilder sb = new StringBuilder("https://");
        sb.append(mk7.w1(this.currentAccount).S2);
        sb.append("/");
        return String.format(locale, h50.k(sb, tL_messages_stickerSet.set.emojis ? "addemoji" : "addstickers", "/%s"), tL_messages_stickerSet.set.short_name);
    }

    public final /* synthetic */ void q0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        zz6.e0(this.currentAccount).j2(getParentActivity(), tL_messages_stickerSet, 0, this, true, true);
    }

    public final /* synthetic */ void r0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        zz6.e0(this.currentAccount).j2(getParentActivity(), tL_messages_stickerSet, !tL_messages_stickerSet.set.archived ? 1 : 2, this, true, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void s0(int i, ArrayList arrayList) {
        final byte b;
        ArrayList[] arrayListArr;
        int i2;
        int i3;
        m0();
        final zz6 e0 = zz6.e0(this.currentAccount);
        int i4 = 1;
        int i5 = i == 1 ? 0 : 1;
        long[] jArr = e0.b0;
        ArrayList[] arrayListArr2 = e0.K;
        int size = arrayList.size();
        ArrayList<oac> arrayList2 = new ArrayList<>(size);
        int i6 = 0;
        while (true) {
            b = this.s;
            if (i6 >= size) {
                break;
            }
            TLRPC.StickerSet stickerSet = (TLRPC.StickerSet) arrayList.get(i6);
            wac wacVar = new wac();
            wacVar.access_hash = stickerSet.access_hash;
            wacVar.id = stickerSet.id;
            arrayList2.add(wacVar);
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
                if (tL_messages_stickerSet.set.id == wacVar.id) {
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
        long t = zz6.t(arrayListArr3[b]);
        jArr[b] = t;
        e0.O1(b, e0.c0[b], t, arrayListArr3[b]);
        ex7 notificationCenter = e0.getNotificationCenter();
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(b);
        objArr[z ? 1 : 0] = Boolean.TRUE;
        notificationCenter.k(ex7.z0, objArr);
        u6e u6eVar = new u6e();
        u6eVar.stickersets = new ArrayList<>();
        u6eVar.stickersets = arrayList2;
        if (i8 == 0) {
            u6eVar.uninstall = z;
        } else if (i8 == z) {
            u6eVar.archive = z;
        }
        e0.getConnectionsManager().sendRequest(u6eVar, new RequestDelegate() { // from class: wx6
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                final zz6 zz6Var = zz6.this;
                boolean z2 = i8;
                final StickersActivity stickersActivity = this;
                final byte b3 = b;
                final int i9 = z2 ? 1 : 0;
                nm.h3(new Runnable() { // from class: qy6
                    @Override // java.lang.Runnable
                    public final void run() {
                        zz6 zz6Var2 = zz6.this;
                        boolean z3 = i9;
                        byte b4 = b3;
                        if (!z3) {
                            zz6Var2.d1(b4, false, true);
                            return;
                        }
                        TLObject tLObject2 = tLObject;
                        if (tLObject2 instanceof vgd) {
                            zz6Var2.E1(stickersActivity, true, b4, (vgd) tLObject2);
                        }
                        zz6Var2.e1(b4, false, false, true, null);
                    }
                });
            }
        });
    }

    public final void t0(v6f v6fVar, View view) {
        Object obj = v6fVar.H;
        if (obj instanceof TLRPC.TL_messages_stickerSet) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
            if (!this.x.isEmpty()) {
                z0((kdb) view);
                return;
            }
            ArrayList<TLRPC.Document> arrayList = tL_messages_stickerSet.documents;
            if (arrayList == null || arrayList.isEmpty()) {
                return;
            }
            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
            if (stickerSet == null || !stickerSet.emojis) {
                showDialog(new meb(getParentActivity(), this, null, tL_messages_stickerSet, null, null));
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            wac wacVar = new wac();
            TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet.set;
            wacVar.id = stickerSet2.id;
            wacVar.access_hash = stickerSet2.access_hash;
            arrayList2.add(wacVar);
            showDialog(new f24(this, getParentActivity(), getResourceProvider(), arrayList2));
        }
        boolean z = obj instanceof juc;
        byte b = this.s;
        if (z) {
            wac wacVar2 = new wac();
            TLRPC.StickerSet stickerSet3 = ((juc) obj).set;
            wacVar2.id = stickerSet3.id;
            wacVar2.access_hash = stickerSet3.access_hash;
            if (b != 5) {
                showDialog(new meb(getParentActivity(), this, wacVar2, null, null, null));
                return;
            }
            ArrayList arrayList3 = new ArrayList(1);
            arrayList3.add(wacVar2);
            showDialog(new f24(this, getParentActivity(), getResourceProvider(), arrayList3));
            return;
        }
        switch (v6fVar.d) {
            case 1:
            case 8:
                if (b == 5) {
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList o0 = o0();
                    if (o0 != null) {
                        for (int i = 0; i < o0.size(); i++) {
                            juc jucVar = (juc) o0.get(i);
                            if (jucVar != null && jucVar.set != null) {
                                wac wacVar3 = new wac();
                                TLRPC.StickerSet stickerSet4 = jucVar.set;
                                wacVar3.id = stickerSet4.id;
                                wacVar3.access_hash = stickerSet4.access_hash;
                                arrayList4.add(wacVar3);
                            }
                        }
                    }
                    zz6.e0(this.currentAccount).g1(true, true);
                    showDialog(new f24(this, getParentActivity(), getResourceProvider(), arrayList4));
                    break;
                } else {
                    o4f o4fVar = new o4f(getParentActivity(), this, new y4f(getParentActivity(), new wdb(this), new juc[10], new LongSparseArray(), new LongSparseArray(), null, null), null);
                    this.c = o4fVar;
                    o4fVar.show();
                    break;
                }
            case 2:
                presentFragment(new st(b));
                break;
            case 3:
                presentFragment(new StickersActivity(5, null));
                break;
            case 4:
                presentFragment(new re9());
                break;
            case 5:
                h16 K = h16.K(this, view);
                K.h(new de(view, (byte) 7), fj6.M0(2131743816, null), apa.C == 0);
                K.h(new de(view, (byte) 8), fj6.M0(2131743815, null), apa.C == 1);
                K.h(new de(view, (byte) 9), fj6.M0(2131743814, null), apa.C == 2);
                K.c0();
                break;
            case 6:
                apa.P0 = !apa.P0;
                SharedPreferences.Editor edit = mk7.g1().edit();
                edit.putBoolean("allowBigEmoji", apa.P0);
                edit.apply();
                ((tie) view).setChecked(apa.P0);
                break;
            case 7:
                apa.P();
                ((tie) view).setChecked(apa.V);
                break;
            case 9:
                apa.D = !apa.D;
                SharedPreferences.Editor edit2 = mk7.g1().edit();
                edit2.putBoolean("suggestAnimatedEmoji", apa.D);
                edit2.apply();
                ((tie) view).setChecked(apa.D);
                break;
        }
    }

    public final void u0(View view) {
        vc4 vc4Var = (vc4) view.getParent();
        juc stickerSet = vc4Var.getStickerSet();
        Long valueOf = Long.valueOf(stickerSet.set.id);
        ArrayList arrayList = this.f;
        if (arrayList.contains(valueOf)) {
            return;
        }
        arrayList.add(Long.valueOf(stickerSet.set.id));
        vc4Var.f.a(true, true);
        boolean z = vc4Var.w;
        int i = this.currentAccount;
        if (z) {
            zz6.e0(i).j2(getParentActivity(), stickerSet, 0, this, false, false);
        } else {
            zz6.e0(i).j2(getParentActivity(), stickerSet, 2, this, false, false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6, types: [juc] */
    /* JADX WARN: Type inference failed for: r12v9 */
    public final void v0(View view) {
        kdb kdbVar;
        TLRPC.TL_messages_stickerSet stickersSet;
        ?? r12;
        if (view == null || !(view.getParent() instanceof ViewGroup)) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (!(viewGroup.getParent() instanceof kdb) || (stickersSet = (kdbVar = (kdb) viewGroup.getParent()).getStickersSet()) == null || stickersSet.set == null) {
            return;
        }
        int i = 0;
        if (kdbVar.H != view) {
            if (kdbVar.I == view) {
                zz6.e0(this.currentAccount).j2(getParentActivity(), stickersSet, 0, this, false, true);
                return;
            } else {
                if (kdbVar.J == view) {
                    showDialog(new dv8((org.telegram.ui.ActionBar.e) this, 11, false));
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
                if (stickersSet.set.id == ((juc) arrayList.get(i)).set.id) {
                    r12 = (juc) arrayList.get(i);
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
        zz6.e0(this.currentAccount).j2(getParentActivity(), r12 == 0 ? stickersSet : r12, 2, this, false, false);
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
                    sb.append(p0(tL_messages_stickerSet));
                }
            }
            String sb2 = sb.toString();
            noa C0 = noa.C0(this.fragmentView.getContext(), null, sb2, false, sb2);
            C0.m2 = new q8b(this, (byte) 1);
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
                        alertDialog$Builder.a.V = fj6.a0(null, null, 2131751417, fj6.G(size3, "StickerSets", new Object[0]));
                        alertDialog$Builder.a.X = fj6.a0(null, null, 2131751416, Integer.valueOf(size3));
                        M0 = fj6.M0(2131751521, null);
                    } else {
                        alertDialog$Builder.a.V = fj6.a0(null, null, 2131754095, fj6.G(size3, "StickerSets", new Object[0]));
                        alertDialog$Builder.a.X = fj6.a0(null, null, 2131754094, Integer.valueOf(size3));
                        M0 = fj6.M0(2131754125, null);
                    }
                    alertDialog$Builder.j(M0, new tg(this, arrayList, i, (byte) 17));
                    alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                    ze zeVar = alertDialog$Builder.a;
                    showDialog(zeVar);
                    if (i != 1 || (textView = (TextView) zeVar.d(-1)) == null) {
                        return;
                    }
                    ane.X(textView, yle.k7, null);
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
                        zz6.e0(this.currentAccount).j2(getParentActivity(), tL_messages_stickerSet3, !tL_messages_stickerSet3.set.archived ? 1 : 2, stickersActivity, true, true);
                    } else {
                        stickersActivity = this;
                        if (i == 1) {
                            zz6.e0(stickersActivity.currentAccount).j2(stickersActivity.getParentActivity(), tL_messages_stickerSet3, 0, stickersActivity, true, true);
                        } else if (i == 2) {
                            try {
                                Intent intent = new Intent("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", stickersActivity.p0(tL_messages_stickerSet3));
                                stickersActivity.getParentActivity().startActivityForResult(Intent.createChooser(intent, fj6.M0(2131744266, null)), 500);
                            } catch (Exception e) {
                                ug4.g(e, true);
                            }
                        } else if (i == 3) {
                            try {
                                ((ClipboardManager) org.telegram.messenger.a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity.p0(tL_messages_stickerSet3)));
                                v41.j(stickersActivity).j();
                            } catch (Exception e2) {
                                ug4.g(e2, true);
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
                            stickersActivity.l0();
                        }
                    }
                }
                stickersActivity.m0();
            }
        }
    }

    public final void x0() {
        if (this.r) {
            this.r = false;
            zz6 e0 = zz6.e0(this.currentAccount);
            long[] jArr = e0.b0;
            ArrayList[] arrayListArr = e0.K;
            byte b = this.s;
            jArr[b] = zz6.t(arrayListArr[b]);
            this.n++;
            o4e o4eVar = new o4e();
            o4eVar.masks = b == 1;
            o4eVar.emojis = b == 5;
            int i = 0;
            while (i < this.d.size()) {
                i = zkg.f(i, 1, ((TLRPC.TL_messages_stickerSet) this.d.get(i)).set.id, o4eVar.order);
            }
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(o4eVar, new dra(this, (byte) 4));
            ex7.f(this.currentAccount).k(ex7.z0, Integer.valueOf(b), Boolean.TRUE);
            if (apa.V) {
                apa.P();
                v41.b0(this).I(R.raw.filter_reorder, fj6.M0(2131751260, null), fj6.M0(2131751259, null)).j();
                this.a.j3.O(true);
            }
        }
    }

    public final void y0(View view) {
        if (view instanceof nke) {
            nke nkeVar = (nke) view;
            String T = zz6.e0(this.currentAccount).T();
            if (T != null) {
                if (T.startsWith("animated_")) {
                    try {
                        cn m = cn.m(this.currentAccount, Long.parseLong(T.substring(9)), null, 2);
                        m.b(nkeVar.getValueBackupImageView());
                        nkeVar.getValueBackupImageView().setImageDrawable(m);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                lsb lsbVar = (lsb) zz6.e0(this.currentAccount).r.get(T);
                if (lsbVar != null) {
                    nkeVar.getValueBackupImageView().getImageReceiver().b0(au5.b(lsbVar.center_icon), "100_100_lastreactframe", bt3.d(lsbVar.static_icon.thumbs, yle.U6, 1.0f, false), "webp", lsbVar, 1);
                }
            }
        }
    }

    public final void z0(kdb kdbVar) {
        TLRPC.TL_messages_stickerSet stickersSet = kdbVar.getStickersSet();
        if (stickersSet == null) {
            return;
        }
        Long valueOf = Long.valueOf(stickersSet.set.id);
        HashSet hashSet = this.x;
        if (hashSet.contains(valueOf)) {
            hashSet.remove(Long.valueOf(stickersSet.set.id));
            kdbVar.b(false, true);
        } else {
            hashSet.add(Long.valueOf(stickersSet.set.id));
            kdbVar.b(true, true);
        }
        this.a.j3.O(true);
        l0();
    }
}
