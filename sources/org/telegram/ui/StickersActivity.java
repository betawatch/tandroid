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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public class StickersActivity extends org.telegram.ui.ActionBar.e implements qv7 {
    public akc a;
    private int archivedRow;
    public wh2 b;
    public agc c;
    public ArrayList d;
    private int dynamicPackOrder;
    public ArrayList e;
    public final ArrayList f;
    private int featuredRow;
    public lva h;
    private int largeEmojiRow;
    public int n;
    public boolean r;
    public final byte s;
    private int suggestRow;
    public ArrayList w;
    public final HashSet x;
    public final ydb y;

    /* JADX WARN: Multi-variable type inference failed */
    public StickersActivity(int i, ArrayList arrayList) {
        super(null);
        this.f = new ArrayList();
        this.x = new HashSet();
        this.y = new ydb(this, (byte) 0);
        this.s = i;
        this.w = arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(gyb.Di));
        hashSet.add(Integer.valueOf(gyb.Ei));
        hashSet.add(Integer.valueOf(gyb.t6));
        hashSet.add(Integer.valueOf(gyb.A6));
        hashSet.add(Integer.valueOf(gyb.C6));
        hashSet.add(Integer.valueOf(gyb.D6));
        hashSet.add(Integer.valueOf(gyb.v6));
        hashSet.add(Integer.valueOf(gyb.X6));
        hashSet.add(Integer.valueOf(gyb.c6));
        hashSet.add(Integer.valueOf(gyb.t8));
        hashSet.add(Integer.valueOf(gyb.s8));
        hashSet.add(Integer.valueOf(gyb.n8));
        hashSet.add(Integer.valueOf(gyb.u8));
        hashSet.add(Integer.valueOf(gyb.p8));
        hashSet.add(Integer.valueOf(gyb.m8));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        ArrayList arrayList;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new pe0(false));
        byte b = this.s;
        if (b == 0) {
            this.simpleActionBar.setTitle(ki6.M0(2131744417, null));
        } else if (b == 1) {
            this.simpleActionBar.setTitle(ki6.M0(2131748397, null));
        } else if (b == 5) {
            this.simpleActionBar.setTitle(ki6.M0(2131751155, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new rw8(this, (byte) 17));
        kva A = this.simpleActionBar.A();
        A.b(2, R.drawable.msg_share, null, null, bm.M(54.0f), null);
        A.b(0, R.drawable.msg_archive, null, null, bm.M(54.0f), null);
        this.h = A.b(1, R.drawable.msg_delete, null, null, bm.M(54.0f), null);
        if (b != 5 || (arrayList = this.w) == null) {
            this.d = new ArrayList(oj7.s1(this.currentAccount).w0(sy6.d0(this.currentAccount).t0(b)));
        } else {
            this.d = arrayList;
        }
        this.e = h0();
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        final byte b2 = 0;
        akc akcVar = new akc(this, new vmc(this) { // from class: aeb
            public final /* synthetic */ StickersActivity b;

            {
                this.b = this;
            }

            @Override // vmc
            public final void a(Object obj, Object obj2) {
                byte b3 = b2;
                StickersActivity stickersActivity = this.b;
                switch (b3) {
                    case 0:
                        stickersActivity.g0((ArrayList) obj, (vjc) obj2);
                        break;
                    default:
                        ((Integer) obj).getClass();
                        stickersActivity.t0((ArrayList) obj2);
                        break;
                }
            }
        }, new beb(this), new beb(this));
        this.a = akcVar;
        akcVar.y1();
        this.a.setFocusable(true);
        this.a.setSectionsDrawBackground(true);
        this.a.setTag(7);
        final byte b3 = 1;
        this.a.L1(new vmc(this) { // from class: aeb
            public final /* synthetic */ StickersActivity b;

            {
                this.b = this;
            }

            @Override // vmc
            public final void a(Object obj, Object obj2) {
                byte b32 = b3;
                StickersActivity stickersActivity = this.b;
                switch (b32) {
                    case 0:
                        stickersActivity.g0((ArrayList) obj, (vjc) obj2);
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
        frameLayout.addView(this.a, l3f.c(-1.0f, -1));
        return this.fragmentView;
    }

    public final CharSequence d0(String str) {
        int indexOf = str.indexOf("@stickers");
        if (indexOf != -1) {
            try {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                spannableStringBuilder.setSpan(new pj((Object) this, (byte) 3), indexOf, indexOf + 9, 18);
                return spannableStringBuilder;
            } catch (Exception e) {
                cg4.g(e, true);
            }
        }
        return str;
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = uv7.z0;
        byte b = this.s;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == b) {
                this.f.clear();
            }
            this.a.h3.O(true);
        } else if (i == uv7.B0 || i == uv7.C0) {
            this.a.h3.O(true);
        } else if (i == uv7.b1 && ((Integer) objArr[0]).intValue() == b) {
            this.a.h3.O(true);
        }
    }

    public final void e0() {
        HashSet hashSet = this.x;
        int size = hashSet.size();
        boolean M = this.simpleActionBar.M();
        int i = 0;
        if (size <= 0) {
            if (M) {
                this.simpleActionBar.L();
                this.a.G1(false);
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
        this.simpleActionBar.Y(size, M);
        if (M) {
            return;
        }
        this.simpleActionBar.f0();
        this.a.G1(true);
        if (joa.Q || this.s == 5) {
            return;
        }
        joa.Q = true;
        SharedPreferences.Editor edit = oj7.e1().edit();
        edit.putBoolean("stickersReorderingHintUsed", joa.Q);
        edit.apply();
        e41.g(this, new wj9(getParentActivity(), ki6.M0(2131744410, null)), 3250).j();
    }

    public final void f0() {
        this.x.clear();
        this.a.h3.O(true);
        e0();
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0288 A[LOOP:1: B:63:0x0286->B:64:0x0288, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x02d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g0(ArrayList arrayList, vjc vjcVar) {
        ArrayList arrayList2;
        ArrayList arrayList3;
        final byte b;
        int i;
        boolean z;
        int size;
        int i2;
        int i3;
        sy6 d0 = sy6.d0(this.currentAccount);
        akc akcVar = this.a;
        byte b2 = this.s;
        if (akcVar == null || (!akcVar.l3 && !this.r && this.n <= 0)) {
            if (b2 == 5) {
                ArrayList arrayList4 = new ArrayList(oj7.s1(this.currentAccount).w0(d0.t0(b2)));
                this.w = arrayList4;
                this.d = arrayList4;
            } else {
                this.d = new ArrayList(oj7.s1(this.currentAccount).w0(d0.t0(b2)));
            }
        }
        this.e = new ArrayList(h0());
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
        int i5 = d0.c0[b2];
        int size4 = d0.t0(5).size();
        final byte b3 = 2;
        if (b2 == 0) {
            this.featuredRow = arrayList.size();
            arrayList.add(kic.C(1, R.drawable.msg2_trending, ki6.M0(2131750792, null), size3 > 0 ? ki6.E(size3, ',') : ""));
            if (i5 > 0) {
                this.archivedRow = arrayList.size();
                if (b2 == 0) {
                    arrayList.add(kic.C(2, R.drawable.msg2_archived_stickers, ki6.M0(2131754113, null), ki6.E(i5, ',')));
                } else {
                    b2 = b2;
                    arrayList.add(kic.f(ki6.M0(b2 == 5 ? 2131754119 : 2131754118, null), ki6.E(i5, ','), 2));
                    arrayList.size();
                    arrayList.add(kic.C(3, R.drawable.msg2_smile_status, ki6.M0(2131751155, null), size4 > 0 ? ki6.E(size4, ',') : ""));
                }
            }
            b2 = b2;
            arrayList.size();
            arrayList.add(kic.C(3, R.drawable.msg2_smile_status, ki6.M0(2131751155, null), size4 > 0 ? ki6.E(size4, ',') : ""));
        } else if (i5 > 0) {
            this.archivedRow = arrayList.size();
            if (b2 == 0) {
                arrayList.add(kic.C(2, R.drawable.msg2_archived_stickers, ki6.M0(2131754113, null), ki6.E(i5, ',')));
            } else {
                arrayList.add(kic.f(ki6.M0(b2 == 5 ? 2131754119 : 2131754118, null), ki6.E(i5, ','), 2));
            }
            if (b2 == 1) {
                arrayList.add(kic.E(ki6.M0(2131754114, null)));
            }
        }
        if (b2 == 0) {
            arrayList.size();
            String M0 = ki6.M0(2131751309, null);
            kic kicVar = new kic(43);
            kicVar.d = 4;
            kicVar.k = R.drawable.msg2_reactions2;
            kicVar.m = M0;
            kicVar.G = new kp9(this, (byte) 15);
            arrayList.add(kicVar);
            arrayList.add(kic.E(d0(ki6.M0(b2 == 5 ? 2131751144 : 2131744426, null))));
            arrayList.add(kic.v(ki6.M0(2131744407, null)));
            this.suggestRow = arrayList.size();
            String M02 = ki6.M0(2131743958, null);
            int i6 = joa.D;
            String M03 = i6 != 0 ? i6 != 1 ? ki6.M0(2131743955, null) : ki6.M0(2131743956, null) : ki6.M0(2131743957, null);
            kic kicVar2 = new kic(43);
            kicVar2.d = 5;
            kicVar2.m = M02;
            kicVar2.n = M03;
            arrayList.add(kicVar2);
            this.largeEmojiRow = arrayList.size();
            kic i7 = kic.i(6, ki6.M0(2131748752, null));
            i7.N(joa.P0);
            arrayList.add(i7);
            this.dynamicPackOrder = arrayList.size();
            kic i8 = kic.i(7, ki6.M0(2131751298, null));
            i8.N(joa.W);
            arrayList.add(i8);
            arrayList.add(kic.E(ki6.M0(2131751297, null)));
        }
        if (b2 == 5) {
            kic i9 = kic.i(9, ki6.M0(2131743972, null));
            i9.N(joa.E);
            arrayList.add(i9);
            arrayList.add(kic.E(ki6.M0(2131743971, null)));
        }
        if (this.d.size() > 0) {
            vjcVar.V();
            if (b2 != 5) {
                i3 = (!this.e.isEmpty() && b2 == 0) ? 2131752077 : 2131752078;
                vjcVar.M();
                ArrayList arrayList5 = this.d;
                size = arrayList5.size();
                i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList5.get(i2);
                    i2++;
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                    int i10 = pdb.b;
                    kic M = kic.M(pdb.class);
                    M.H = tL_messages_stickerSet;
                    final byte b4 = 0;
                    M.E = new View.OnClickListener(this) { // from class: xdb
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
                                    if (view != null && (view.getParent() instanceof qdb)) {
                                        qdb qdbVar = (qdb) view.getParent();
                                        final TLRPC.TL_messages_stickerSet stickersSet = qdbVar.getStickersSet();
                                        v06 K = v06.K(stickersActivity, qdbVar);
                                        final byte b6 = 0;
                                        K.b(R.drawable.msg_archive, ki6.M0(2131744418, null), new Runnable() { // from class: zdb
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b6) {
                                                    case 0:
                                                        stickersActivity.k0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.i0(tL_messages_stickerSet2)));
                                                            m41.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            cg4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.i0(tL_messages_stickerSet3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, ki6.M0(2131744406, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            cg4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.j0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, false);
                                        final byte b7 = 1;
                                        K.l(R.drawable.msg_link, ki6.M0(2131744423, null), new Runnable() { // from class: zdb
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b7) {
                                                    case 0:
                                                        stickersActivity.k0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.i0(tL_messages_stickerSet2)));
                                                            m41.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            cg4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.i0(tL_messages_stickerSet3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, ki6.M0(2131744406, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            cg4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.j0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        K.b(R.drawable.msg_reorder, ki6.M0(2131744411, null), new dra(stickersActivity, qdbVar, (byte) 29), false);
                                        final byte b8 = 2;
                                        K.l(R.drawable.msg_share, ki6.M0(2131744406, null), new Runnable() { // from class: zdb
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b8) {
                                                    case 0:
                                                        stickersActivity.k0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.i0(tL_messages_stickerSet2)));
                                                            m41.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            cg4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.i0(tL_messages_stickerSet3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, ki6.M0(2131744406, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            cg4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.j0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        final byte b9 = 3;
                                        K.m(R.drawable.msg_delete, new Runnable() { // from class: zdb
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b9) {
                                                    case 0:
                                                        stickersActivity.k0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.i0(tL_messages_stickerSet2)));
                                                            m41.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            cg4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.i0(tL_messages_stickerSet3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, ki6.M0(2131744406, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            cg4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.j0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, ki6.M0(2131744415, null), !stickersSet.set.official, true);
                                        K.j0 = uv7.T2;
                                        K.c0();
                                        break;
                                    }
                                    break;
                                case 1:
                                    stickersActivity.o0(view);
                                    break;
                                default:
                                    stickersActivity.n0(view);
                                    break;
                            }
                        }
                    };
                    M.F = new View.OnClickListener(this) { // from class: xdb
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
                                    if (view != null && (view.getParent() instanceof qdb)) {
                                        qdb qdbVar = (qdb) view.getParent();
                                        final TLRPC.TL_messages_stickerSet stickersSet = qdbVar.getStickersSet();
                                        v06 K = v06.K(stickersActivity, qdbVar);
                                        final byte b6 = 0;
                                        K.b(R.drawable.msg_archive, ki6.M0(2131744418, null), new Runnable() { // from class: zdb
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b6) {
                                                    case 0:
                                                        stickersActivity.k0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.i0(tL_messages_stickerSet2)));
                                                            m41.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            cg4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.i0(tL_messages_stickerSet3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, ki6.M0(2131744406, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            cg4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.j0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, false);
                                        final byte b7 = 1;
                                        K.l(R.drawable.msg_link, ki6.M0(2131744423, null), new Runnable() { // from class: zdb
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b7) {
                                                    case 0:
                                                        stickersActivity.k0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.i0(tL_messages_stickerSet2)));
                                                            m41.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            cg4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.i0(tL_messages_stickerSet3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, ki6.M0(2131744406, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            cg4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.j0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        K.b(R.drawable.msg_reorder, ki6.M0(2131744411, null), new dra(stickersActivity, qdbVar, (byte) 29), false);
                                        final byte b8 = 2;
                                        K.l(R.drawable.msg_share, ki6.M0(2131744406, null), new Runnable() { // from class: zdb
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b8) {
                                                    case 0:
                                                        stickersActivity.k0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.i0(tL_messages_stickerSet2)));
                                                            m41.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            cg4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.i0(tL_messages_stickerSet3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, ki6.M0(2131744406, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            cg4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.j0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        final byte b9 = 3;
                                        K.m(R.drawable.msg_delete, new Runnable() { // from class: zdb
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b9) {
                                                    case 0:
                                                        stickersActivity.k0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.i0(tL_messages_stickerSet2)));
                                                            m41.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            cg4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.i0(tL_messages_stickerSet3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, ki6.M0(2131744406, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            cg4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.j0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, ki6.M0(2131744415, null), !stickersSet.set.official, true);
                                        K.j0 = uv7.T2;
                                        K.c0();
                                        break;
                                    }
                                    break;
                                case 1:
                                    stickersActivity.o0(view);
                                    break;
                                default:
                                    stickersActivity.n0(view);
                                    break;
                            }
                        }
                    };
                    M.N(this.x.contains(Long.valueOf(tL_messages_stickerSet.set.id)));
                    arrayList.add(M);
                }
                vjcVar.L();
                vjcVar.U();
                if (b2 != 1) {
                    arrayList.add(kic.E(ki6.M0(2131748391, null)));
                } else if (b2 != 5) {
                    arrayList.add(kic.E(null));
                }
            }
            arrayList.add(kic.v(ki6.M0(i3, null)));
            vjcVar.M();
            ArrayList arrayList52 = this.d;
            size = arrayList52.size();
            i2 = 0;
            while (i2 < size) {
            }
            vjcVar.L();
            vjcVar.U();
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
                    arrayList.add(kic.E(null));
                }
                arrayList.add(kic.v(ki6.M0(2131750794, null)));
                ArrayList arrayList6 = this.e;
                int size5 = arrayList6.size();
                while (i < size5) {
                    Object obj2 = arrayList6.get(i);
                    i++;
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) obj2;
                    int i11 = ac4.b;
                    kic M2 = kic.M(ac4.class);
                    M2.H = stickerSetCovered;
                    M2.E = new View.OnClickListener(this) { // from class: xdb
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
                                    if (view != null && (view.getParent() instanceof qdb)) {
                                        qdb qdbVar = (qdb) view.getParent();
                                        final TLRPC.TL_messages_stickerSet stickersSet = qdbVar.getStickersSet();
                                        v06 K = v06.K(stickersActivity, qdbVar);
                                        final byte b6 = 0;
                                        K.b(R.drawable.msg_archive, ki6.M0(2131744418, null), new Runnable() { // from class: zdb
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b6) {
                                                    case 0:
                                                        stickersActivity.k0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.i0(tL_messages_stickerSet2)));
                                                            m41.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            cg4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.i0(tL_messages_stickerSet3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, ki6.M0(2131744406, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            cg4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.j0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, false);
                                        final byte b7 = 1;
                                        K.l(R.drawable.msg_link, ki6.M0(2131744423, null), new Runnable() { // from class: zdb
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b7) {
                                                    case 0:
                                                        stickersActivity.k0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.i0(tL_messages_stickerSet2)));
                                                            m41.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            cg4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.i0(tL_messages_stickerSet3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, ki6.M0(2131744406, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            cg4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.j0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        K.b(R.drawable.msg_reorder, ki6.M0(2131744411, null), new dra(stickersActivity, qdbVar, (byte) 29), false);
                                        final byte b8 = 2;
                                        K.l(R.drawable.msg_share, ki6.M0(2131744406, null), new Runnable() { // from class: zdb
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b8) {
                                                    case 0:
                                                        stickersActivity.k0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.i0(tL_messages_stickerSet2)));
                                                            m41.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            cg4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.i0(tL_messages_stickerSet3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, ki6.M0(2131744406, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            cg4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.j0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        final byte b9 = 3;
                                        K.m(R.drawable.msg_delete, new Runnable() { // from class: zdb
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b9) {
                                                    case 0:
                                                        stickersActivity.k0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.i0(tL_messages_stickerSet2)));
                                                            m41.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            cg4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.i0(tL_messages_stickerSet3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, ki6.M0(2131744406, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            cg4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.j0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, ki6.M0(2131744415, null), !stickersSet.set.official, true);
                                        K.j0 = uv7.T2;
                                        K.c0();
                                        break;
                                    }
                                    break;
                                case 1:
                                    stickersActivity.o0(view);
                                    break;
                                default:
                                    stickersActivity.n0(view);
                                    break;
                            }
                        }
                    };
                    M2.u = arrayList3.contains(Long.valueOf(stickerSetCovered.set.id));
                    arrayList.add(M2);
                }
                if (z) {
                    kic c = kic.c(8, R.drawable.msg2_trending, ki6.M0(2131744972, null));
                    c.r = true;
                    arrayList.add(c);
                }
            }
            b5 = 5;
        }
        if (b2 == b5) {
            arrayList.add(kic.E(d0(ki6.M0(b2 == b5 ? 2131751144 : 2131744426, null))));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final gg9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        int i = gyb.X5;
        arrayList.add(new kzb(this.a, 16, new Class[]{qdb.class, ywb.class, evb.class}, (Paint) null, (Drawable[]) null, (jzb) null, i));
        arrayList.add(new kzb(this.a, 0, new Class[]{evb.class}, new String[]{"checkBox"}, (Drawable[]) null, (jzb) null, gyb.G6));
        arrayList.add(new kzb(this.a, 0, new Class[]{evb.class}, new String[]{"checkBox"}, (Drawable[]) null, (jzb) null, gyb.H6));
        arrayList.add(new kzb(this.a, TLObject.FLAG_13, new Class[]{qdb.class}, new String[]{"checkBox"}, (Drawable[]) null, (jzb) null, i));
        arrayList.add(new kzb(this.a, TLObject.FLAG_14, new Class[]{qdb.class}, new String[]{"checkBox"}, (Drawable[]) null, (jzb) null, gyb.e7));
        agc agcVar = this.c;
        if (agcVar != null) {
            arrayList.addAll(agcVar.P());
        }
        return arrayList;
    }

    public final ArrayList h0() {
        sy6 d0 = sy6.d0(this.currentAccount);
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

    public final String i0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        Locale locale = Locale.US;
        StringBuilder sb = new StringBuilder("https://");
        sb.append(oj7.s1(this.currentAccount).P2);
        sb.append("/");
        return String.format(locale, o40.l(sb, tL_messages_stickerSet.set.emojis ? "addemoji" : "addstickers", "/%s"), tL_messages_stickerSet.set.short_name);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final /* synthetic */ void j0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        sy6.d0(this.currentAccount).i2(getParentActivity(), tL_messages_stickerSet, 0, this, true, true);
    }

    public final /* synthetic */ void k0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        sy6.d0(this.currentAccount).i2(getParentActivity(), tL_messages_stickerSet, !tL_messages_stickerSet.set.archived ? 1 : 2, this, true, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l0(int i, ArrayList arrayList) {
        final byte b;
        ArrayList[] arrayListArr;
        int i2;
        int i3;
        f0();
        final sy6 d0 = sy6.d0(this.currentAccount);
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
        long s = sy6.s(arrayListArr3[b]);
        jArr[b] = s;
        d0.N1(b, d0.Z[b], s, arrayListArr3[b]);
        uv7 notificationCenter = d0.getNotificationCenter();
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(b);
        objArr[z ? 1 : 0] = Boolean.TRUE;
        notificationCenter.k(uv7.z0, objArr);
        TLRPC.TL_messages_toggleStickerSets tL_messages_toggleStickerSets = new TLRPC.TL_messages_toggleStickerSets();
        tL_messages_toggleStickerSets.stickersets = arrayList2;
        if (i8 == 0) {
            tL_messages_toggleStickerSets.uninstall = z;
        } else if (i8 == z) {
            tL_messages_toggleStickerSets.archive = z;
        }
        d0.getConnectionsManager().sendRequest(tL_messages_toggleStickerSets, new RequestDelegate() { // from class: sw6
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                final sy6 sy6Var = sy6.this;
                boolean z2 = i8;
                final StickersActivity stickersActivity = this;
                final byte b3 = b;
                final int i9 = z2 ? 1 : 0;
                bm.f3(new Runnable() { // from class: lx6
                    @Override // java.lang.Runnable
                    public final void run() {
                        sy6 sy6Var2 = sy6.this;
                        boolean z3 = i9;
                        byte b4 = b3;
                        if (!z3) {
                            sy6Var2.c1(b4, false, true);
                            return;
                        }
                        TLObject tLObject2 = tLObject;
                        if (tLObject2 instanceof TLRPC.TL_messages_stickerSetInstallResultArchive) {
                            sy6Var2.D1(stickersActivity, true, b4, (TLRPC.TL_messages_stickerSetInstallResultArchive) tLObject2);
                        }
                        sy6Var2.d1(b4, false, false, true, null);
                    }
                });
            }
        });
    }

    public final void m0(kic kicVar, View view) {
        Object obj = kicVar.H;
        if (obj instanceof TLRPC.TL_messages_stickerSet) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
            if (!this.x.isEmpty()) {
                s0((qdb) view);
                return;
            }
            ArrayList<TLRPC.Document> arrayList = tL_messages_stickerSet.documents;
            if (arrayList == null || arrayList.isEmpty()) {
                return;
            }
            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
            if (stickerSet == null || !stickerSet.emojis) {
                showDialog(new seb(getParentActivity(), this, null, tL_messages_stickerSet, null, null));
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
            TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet.set;
            tL_inputStickerSetID.id = stickerSet2.id;
            tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
            arrayList2.add(tL_inputStickerSetID);
            showDialog(new m14(this, getParentActivity(), getResourceProvider(), arrayList2));
        }
        boolean z = obj instanceof TLRPC.StickerSetCovered;
        byte b = this.s;
        if (z) {
            TLRPC.TL_inputStickerSetID tL_inputStickerSetID2 = new TLRPC.TL_inputStickerSetID();
            TLRPC.StickerSet stickerSet3 = ((TLRPC.StickerSetCovered) obj).set;
            tL_inputStickerSetID2.id = stickerSet3.id;
            tL_inputStickerSetID2.access_hash = stickerSet3.access_hash;
            if (b != 5) {
                showDialog(new seb(getParentActivity(), this, tL_inputStickerSetID2, null, null, null));
                return;
            }
            ArrayList arrayList3 = new ArrayList(1);
            arrayList3.add(tL_inputStickerSetID2);
            showDialog(new m14(this, getParentActivity(), getResourceProvider(), arrayList3));
            return;
        }
        switch (kicVar.d) {
            case 1:
            case 8:
                if (b == 5) {
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList h0 = h0();
                    if (h0 != null) {
                        for (int i = 0; i < h0.size(); i++) {
                            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) h0.get(i);
                            if (stickerSetCovered != null && stickerSetCovered.set != null) {
                                TLRPC.TL_inputStickerSetID tL_inputStickerSetID3 = new TLRPC.TL_inputStickerSetID();
                                TLRPC.StickerSet stickerSet4 = stickerSetCovered.set;
                                tL_inputStickerSetID3.id = stickerSet4.id;
                                tL_inputStickerSetID3.access_hash = stickerSet4.access_hash;
                                arrayList4.add(tL_inputStickerSetID3);
                            }
                        }
                    }
                    sy6.d0(this.currentAccount).f1(true, true);
                    showDialog(new m14(this, getParentActivity(), getResourceProvider(), arrayList4));
                    break;
                } else {
                    agc agcVar = new agc(getParentActivity(), this, new ogc(getParentActivity(), new ceb(this), new TLRPC.StickerSetCovered[10], new LongSparseArray(), new LongSparseArray(), null, null), null);
                    this.c = agcVar;
                    agcVar.show();
                    break;
                }
            case 2:
                presentFragment(new gt(b));
                break;
            case 3:
                presentFragment(new StickersActivity(5, null));
                break;
            case 4:
                presentFragment(new rd9());
                break;
            case 5:
                v06 K = v06.K(this, view);
                K.h(new gd(view, (byte) 7), ki6.M0(2131743957, null), joa.D == 0);
                K.h(new gd(view, (byte) 8), ki6.M0(2131743956, null), joa.D == 1);
                K.h(new gd(view, (byte) 9), ki6.M0(2131743955, null), joa.D == 2);
                K.c0();
                break;
            case 6:
                joa.P0 = !joa.P0;
                SharedPreferences.Editor edit = oj7.e1().edit();
                edit.putBoolean("allowBigEmoji", joa.P0);
                edit.apply();
                ((evb) view).setChecked(joa.P0);
                break;
            case 7:
                joa.N();
                ((evb) view).setChecked(joa.W);
                break;
            case 9:
                joa.E = !joa.E;
                SharedPreferences.Editor edit2 = oj7.e1().edit();
                edit2.putBoolean("suggestAnimatedEmoji", joa.E);
                edit2.apply();
                ((evb) view).setChecked(joa.E);
                break;
        }
    }

    public final void n0(View view) {
        bc4 bc4Var = (bc4) view.getParent();
        TLRPC.StickerSetCovered stickerSet = bc4Var.getStickerSet();
        Long valueOf = Long.valueOf(stickerSet.set.id);
        ArrayList arrayList = this.f;
        if (arrayList.contains(valueOf)) {
            return;
        }
        arrayList.add(Long.valueOf(stickerSet.set.id));
        bc4Var.f.a(true, true);
        boolean z = bc4Var.w;
        int i = this.currentAccount;
        if (z) {
            sy6.d0(i).i2(getParentActivity(), stickerSet, 0, this, false, false);
        } else {
            sy6.d0(i).i2(getParentActivity(), stickerSet, 2, this, false, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6, types: [org.telegram.tgnet.TLRPC$StickerSetCovered] */
    /* JADX WARN: Type inference failed for: r12v9 */
    public final void o0(View view) {
        qdb qdbVar;
        TLRPC.TL_messages_stickerSet stickersSet;
        ?? r12;
        if (view == null || !(view.getParent() instanceof ViewGroup)) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (!(viewGroup.getParent() instanceof qdb) || (stickersSet = (qdbVar = (qdb) viewGroup.getParent()).getStickersSet()) == null || stickersSet.set == null) {
            return;
        }
        int i = 0;
        if (qdbVar.E != view) {
            if (qdbVar.F == view) {
                sy6.d0(this.currentAccount).i2(getParentActivity(), stickersSet, 0, this, false, true);
                return;
            } else {
                if (qdbVar.G == view) {
                    showDialog(new ut8((org.telegram.ui.ActionBar.e) this, 11, false));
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
        sy6.d0(this.currentAccount).i2(getParentActivity(), r12 == 0 ? stickersSet : r12, 2, this, false, false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (this.x.isEmpty()) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        f0();
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        sy6 d0 = sy6.d0(this.currentAccount);
        byte b = this.s;
        d0.D(b);
        if (b == 0) {
            sy6.d0(this.currentAccount).z();
            sy6.d0(this.currentAccount).D(1);
            sy6.d0(this.currentAccount).D(5);
        } else if (b == 6) {
            sy6.d0(this.currentAccount).y();
            uv7.f(this.currentAccount).b(this, uv7.C0);
        }
        uv7.f(this.currentAccount).b(this, uv7.z0);
        uv7.f(this.currentAccount).b(this, uv7.b1);
        uv7.f(this.currentAccount).b(this, uv7.B0);
        uv7.f(this.currentAccount).b(this, uv7.k5);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.s == 6) {
            uv7.f(this.currentAccount).n(this, uv7.C0);
        }
        uv7.f(this.currentAccount).n(this, uv7.z0);
        uv7.f(this.currentAccount).n(this, uv7.b1);
        uv7.f(this.currentAccount).n(this, uv7.B0);
        uv7.f(this.currentAccount).n(this, uv7.k5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        akc akcVar = this.a;
        if (akcVar != null) {
            akcVar.h3.O(true);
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
                    sb.append(i0(tL_messages_stickerSet));
                }
            }
            String sb2 = sb.toString();
            wna B0 = wna.B0(this.fragmentView.getContext(), null, sb2, false, sb2);
            B0.j2 = new nx8(this, (byte) 20);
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
                        alertDialog$Builder.a.S = ki6.a0(null, null, 2131751453, ki6.G(size3, "StickerSets", new Object[0]));
                        alertDialog$Builder.a.U = ki6.a0(null, null, 2131751452, Integer.valueOf(size3));
                        M0 = ki6.M0(2131751557, null);
                    } else {
                        alertDialog$Builder.a.S = ki6.a0(null, null, 2131754127, ki6.G(size3, "StickerSets", new Object[0]));
                        alertDialog$Builder.a.U = ki6.a0(null, null, 2131754126, Integer.valueOf(size3));
                        M0 = ki6.M0(2131754157, null);
                    }
                    alertDialog$Builder.j(M0, new wf(this, arrayList, i, (byte) 17));
                    alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                    de deVar = alertDialog$Builder.a;
                    showDialog(deVar);
                    if (i != 1 || (textView = (TextView) deVar.d(-1)) == null) {
                        return;
                    }
                    izb.X(textView, gyb.k7, null);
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
                        sy6.d0(this.currentAccount).i2(getParentActivity(), tL_messages_stickerSet3, !tL_messages_stickerSet3.set.archived ? 1 : 2, stickersActivity, true, true);
                    } else {
                        stickersActivity = this;
                        if (i == 1) {
                            sy6.d0(stickersActivity.currentAccount).i2(stickersActivity.getParentActivity(), tL_messages_stickerSet3, 0, stickersActivity, true, true);
                        } else if (i == 2) {
                            try {
                                Intent intent = new Intent("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", stickersActivity.i0(tL_messages_stickerSet3));
                                stickersActivity.getParentActivity().startActivityForResult(Intent.createChooser(intent, ki6.M0(2131744406, null)), 500);
                            } catch (Exception e) {
                                cg4.g(e, true);
                            }
                        } else if (i == 3) {
                            try {
                                ((ClipboardManager) org.telegram.messenger.a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity.i0(tL_messages_stickerSet3)));
                                m41.j(stickersActivity).j();
                            } catch (Exception e2) {
                                cg4.g(e2, true);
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
                            stickersActivity.a.h3.O(true);
                            stickersActivity.e0();
                        }
                    }
                }
                stickersActivity.f0();
            }
        }
    }

    public final void q0() {
        if (this.r) {
            this.r = false;
            sy6 d0 = sy6.d0(this.currentAccount);
            long[] jArr = d0.Y;
            ArrayList[] arrayListArr = d0.H;
            byte b = this.s;
            jArr[b] = sy6.s(arrayListArr[b]);
            this.n++;
            TLRPC.TL_messages_reorderStickerSets tL_messages_reorderStickerSets = new TLRPC.TL_messages_reorderStickerSets();
            tL_messages_reorderStickerSets.masks = b == 1;
            tL_messages_reorderStickerSets.emojis = b == 5;
            int i = 0;
            while (i < this.d.size()) {
                i = gaf.c(i, 1, ((TLRPC.TL_messages_stickerSet) this.d.get(i)).set.id, tL_messages_reorderStickerSets.order);
            }
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_reorderStickerSets, new xv9(this, (byte) 7));
            uv7.f(this.currentAccount).k(uv7.z0, Integer.valueOf(b), Boolean.TRUE);
            if (joa.W) {
                joa.N();
                m41.b0(this).I(R.raw.filter_reorder, ki6.M0(2131751296, null), ki6.M0(2131751295, null)).j();
                this.a.h3.O(true);
            }
        }
    }

    public final void r0(View view) {
        if (view instanceof ywb) {
            ywb ywbVar = (ywb) view;
            String S = sy6.d0(this.currentAccount).S();
            if (S != null) {
                if (S.startsWith("animated_")) {
                    try {
                        qm m = qm.m(this.currentAccount, Long.parseLong(S.substring(9)), null, 2);
                        m.b(ywbVar.getValueBackupImageView());
                        ywbVar.getValueBackupImageView().setImageDrawable(m);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) sy6.d0(this.currentAccount).r.get(S);
                if (tL_availableReaction != null) {
                    ywbVar.getValueBackupImageView().getImageReceiver().d0(vt5.b(tL_availableReaction.center_icon), "100_100_lastreactframe", ls3.d(tL_availableReaction.static_icon.thumbs, gyb.U6, 1.0f, false), "webp", tL_availableReaction, 1);
                }
            }
        }
    }

    public final void s0(qdb qdbVar) {
        TLRPC.TL_messages_stickerSet stickersSet = qdbVar.getStickersSet();
        if (stickersSet == null) {
            return;
        }
        Long valueOf = Long.valueOf(stickersSet.set.id);
        HashSet hashSet = this.x;
        if (hashSet.contains(valueOf)) {
            hashSet.remove(Long.valueOf(stickersSet.set.id));
            qdbVar.b(false, true);
        } else {
            hashSet.add(Long.valueOf(stickersSet.set.id));
            qdbVar.b(true, true);
        }
        this.a.h3.O(true);
        e0();
    }

    public final void t0(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Object obj2 = ((kic) obj).H;
            if (obj2 instanceof TLRPC.TL_messages_stickerSet) {
                arrayList2.add((TLRPC.TL_messages_stickerSet) obj2);
            }
        }
        this.d = arrayList2;
        this.r = true;
        Collections.sort(sy6.d0(this.currentAccount).t0(this.s), new s01(this, (byte) 9));
        ydb ydbVar = this.y;
        bm.r(ydbVar);
        bm.g3(ydbVar, 1000L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
