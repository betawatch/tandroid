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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public class StickersActivity extends org.telegram.ui.ActionBar.e implements nt7 {
    public fhc a;
    private int archivedRow;
    public eh2 b;
    public cdc c;
    public ArrayList d;
    private int dynamicPackOrder;
    public ArrayList e;
    public final ArrayList f;
    private int featuredRow;
    public usa h;
    private int largeEmojiRow;
    public int n;
    public boolean r;
    public final byte s;
    private int suggestRow;
    public ArrayList w;
    public final HashSet x;
    public final fbb y;

    /* JADX WARN: Multi-variable type inference failed */
    public StickersActivity(int i, ArrayList arrayList) {
        super(null);
        this.f = new ArrayList();
        this.x = new HashSet();
        this.y = new fbb(this, (byte) 0);
        this.s = i;
        this.w = arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(lvb.Li));
        hashSet.add(Integer.valueOf(lvb.Mi));
        hashSet.add(Integer.valueOf(lvb.z6));
        hashSet.add(Integer.valueOf(lvb.G6));
        hashSet.add(Integer.valueOf(lvb.I6));
        hashSet.add(Integer.valueOf(lvb.J6));
        hashSet.add(Integer.valueOf(lvb.B6));
        hashSet.add(Integer.valueOf(lvb.d7));
        hashSet.add(Integer.valueOf(lvb.i6));
        hashSet.add(Integer.valueOf(lvb.z8));
        hashSet.add(Integer.valueOf(lvb.y8));
        hashSet.add(Integer.valueOf(lvb.t8));
        hashSet.add(Integer.valueOf(lvb.A8));
        hashSet.add(Integer.valueOf(lvb.v8));
        hashSet.add(Integer.valueOf(lvb.s8));
    }

    public final CharSequence c0(String str) {
        int indexOf = str.indexOf("@stickers");
        if (indexOf != -1) {
            try {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                spannableStringBuilder.setSpan(new dj((Object) this, (byte) 3), indexOf, indexOf + 9, 18);
                return spannableStringBuilder;
            } catch (Exception e) {
                ef4.g(e, true);
            }
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        ArrayList arrayList;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new ee0(false));
        byte b = this.s;
        if (b == 0) {
            this.simpleActionBar.setTitle(ag6.M0(2131744455, null));
        } else if (b == 1) {
            this.simpleActionBar.setTitle(ag6.M0(2131748422, null));
        } else if (b == 5) {
            this.simpleActionBar.setTitle(ag6.M0(2131751153, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ku8(this, (byte) 17));
        tsa z = this.simpleActionBar.z();
        z.b(2, R.drawable.msg_share, null, null, pl.M(54.0f), null);
        z.b(0, R.drawable.msg_archive, null, null, pl.M(54.0f), null);
        this.h = z.b(1, R.drawable.msg_delete, null, null, pl.M(54.0f), null);
        if (b != 5 || (arrayList = this.w) == null) {
            this.d = new ArrayList(kh7.s1(this.currentAccount).w0(sw6.d0(this.currentAccount).t0(b)));
        } else {
            this.d = arrayList;
        }
        this.e = g0();
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        final byte b2 = 0;
        fhc fhcVar = new fhc(this, new yjc(this) { // from class: hbb
            public final /* synthetic */ StickersActivity b;

            {
                this.b = this;
            }

            @Override // yjc
            public final void a(Object obj, Object obj2) {
                byte b3 = b2;
                StickersActivity stickersActivity = this.b;
                switch (b3) {
                    case 0:
                        stickersActivity.f0((ArrayList) obj, (ahc) obj2);
                        break;
                    default:
                        ((Integer) obj).getClass();
                        stickersActivity.s0((ArrayList) obj2);
                        break;
                }
            }
        }, new ibb(this), new ibb(this));
        this.a = fhcVar;
        fhcVar.x1();
        this.a.setFocusable(true);
        this.a.setSectionsDrawBackground(true);
        this.a.setTag(7);
        final byte b3 = 1;
        this.a.K1(new yjc(this) { // from class: hbb
            public final /* synthetic */ StickersActivity b;

            {
                this.b = this;
            }

            @Override // yjc
            public final void a(Object obj, Object obj2) {
                byte b32 = b3;
                StickersActivity stickersActivity = this.b;
                switch (b32) {
                    case 0:
                        stickersActivity.f0((ArrayList) obj, (ahc) obj2);
                        break;
                    default:
                        ((Integer) obj).getClass();
                        stickersActivity.s0((ArrayList) obj2);
                        break;
                }
            }
        }, false);
        eh2 eh2Var = new eh2((byte) 6, this, null == true ? 1 : 0);
        this.b = eh2Var;
        eh2Var.i1(1);
        this.a.setLayoutManager(this.b);
        frameLayout.addView(this.a, j0f.c(-1.0f, -1));
        return this.fragmentView;
    }

    public final void d0() {
        HashSet hashSet = this.x;
        int size = hashSet.size();
        boolean M = this.simpleActionBar.M();
        int i = 0;
        if (size <= 0) {
            if (M) {
                this.simpleActionBar.L();
                this.a.F1(false);
                p0();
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
        this.a.F1(true);
        if (tla.P || this.s == 5) {
            return;
        }
        tla.P = true;
        SharedPreferences.Editor edit = kh7.e1().edit();
        edit.putBoolean("stickersReorderingHintUsed", tla.P);
        edit.apply();
        u31.g(this, new jh9(getParentActivity(), ag6.M0(2131744448, null)), 3250).j();
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = rt7.z0;
        byte b = this.s;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == b) {
                this.f.clear();
            }
            this.a.g3.O(true);
        } else if (i == rt7.B0 || i == rt7.C0) {
            this.a.g3.O(true);
        } else if (i == rt7.b1 && ((Integer) objArr[0]).intValue() == b) {
            this.a.g3.O(true);
        }
    }

    public final void e0() {
        this.x.clear();
        this.a.g3.O(true);
        d0();
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x028c A[LOOP:1: B:62:0x028a->B:63:0x028c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f0(ArrayList arrayList, ahc ahcVar) {
        ArrayList arrayList2;
        ArrayList arrayList3;
        final byte b;
        int i;
        boolean z;
        byte b2;
        int size;
        int i2;
        int i3;
        sw6 d0 = sw6.d0(this.currentAccount);
        fhc fhcVar = this.a;
        byte b3 = this.s;
        if (fhcVar == null || (!fhcVar.k3 && !this.r && this.n <= 0)) {
            if (b3 == 5) {
                ArrayList arrayList4 = new ArrayList(kh7.s1(this.currentAccount).w0(d0.t0(b3)));
                this.w = arrayList4;
                this.d = arrayList4;
            } else {
                this.d = new ArrayList(kh7.s1(this.currentAccount).w0(d0.t0(b3)));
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
        int i5 = d0.c0[b3];
        int size4 = d0.t0(5).size();
        final byte b4 = 2;
        if (b3 == 0) {
            this.featuredRow = arrayList.size();
            arrayList.add(rfc.d(1, R.drawable.msg2_trending, ag6.M0(2131750790, null), size3 > 0 ? ag6.E(size3, ',') : ""));
            if (i5 > 0) {
                this.archivedRow = arrayList.size();
                if (b3 == 0) {
                    arrayList.add(rfc.d(2, R.drawable.msg2_archived_stickers, ag6.M0(2131754113, null), ag6.E(i5, ',')));
                } else {
                    b3 = b3;
                    arrayList.add(rfc.f(ag6.M0(b3 == 5 ? 2131754119 : 2131754118, null), ag6.E(i5, ','), 2));
                    arrayList.size();
                    String M0 = ag6.M0(2131751153, null);
                    String E = size4 > 0 ? ag6.E(size4, ',') : "";
                    rfc rfcVar = new rfc(43);
                    rfcVar.d = 3;
                    rfcVar.k = R.drawable.msg2_smile_status;
                    rfcVar.m = M0;
                    rfcVar.n = E;
                    arrayList.add(rfcVar);
                }
            }
            b3 = b3;
            arrayList.size();
            String M02 = ag6.M0(2131751153, null);
            if (size4 > 0) {
            }
            rfc rfcVar2 = new rfc(43);
            rfcVar2.d = 3;
            rfcVar2.k = R.drawable.msg2_smile_status;
            rfcVar2.m = M02;
            rfcVar2.n = E;
            arrayList.add(rfcVar2);
        } else if (i5 > 0) {
            this.archivedRow = arrayList.size();
            if (b3 == 0) {
                arrayList.add(rfc.d(2, R.drawable.msg2_archived_stickers, ag6.M0(2131754113, null), ag6.E(i5, ',')));
            } else {
                arrayList.add(rfc.f(ag6.M0(b3 == 5 ? 2131754119 : 2131754118, null), ag6.E(i5, ','), 2));
            }
            if (b3 == 1) {
                arrayList.add(rfc.D(ag6.M0(2131754114, null)));
            }
        }
        if (b3 == 0) {
            arrayList.size();
            String M03 = ag6.M0(2131751307, null);
            rfc rfcVar3 = new rfc(43);
            rfcVar3.d = 4;
            rfcVar3.k = R.drawable.msg2_reactions2;
            rfcVar3.m = M03;
            rfcVar3.G = new pw9(this, (byte) 12);
            arrayList.add(rfcVar3);
            arrayList.add(rfc.D(c0(ag6.M0(b3 == 5 ? 2131751142 : 2131744464, null))));
            arrayList.add(rfc.v(ag6.M0(2131744445, null)));
            this.suggestRow = arrayList.size();
            String M04 = ag6.M0(2131743996, null);
            int i6 = tla.C;
            String M05 = i6 != 0 ? i6 != 1 ? ag6.M0(2131743993, null) : ag6.M0(2131743994, null) : ag6.M0(2131743995, null);
            rfc rfcVar4 = new rfc(43);
            rfcVar4.d = 5;
            rfcVar4.m = M04;
            rfcVar4.n = M05;
            arrayList.add(rfcVar4);
            this.largeEmojiRow = arrayList.size();
            rfc i7 = rfc.i(6, ag6.M0(2131748777, null));
            i7.M(tla.O0);
            arrayList.add(i7);
            this.dynamicPackOrder = arrayList.size();
            rfc i8 = rfc.i(7, ag6.M0(2131751296, null));
            i8.M(tla.V);
            arrayList.add(i8);
            arrayList.add(rfc.D(ag6.M0(2131751295, null)));
        }
        if (b3 == 5) {
            rfc i9 = rfc.i(9, ag6.M0(2131744010, null));
            i9.M(tla.D);
            arrayList.add(i9);
            arrayList.add(rfc.D(ag6.M0(2131744009, null)));
        }
        if (this.d.size() > 0) {
            ahcVar.V();
            if (b3 != 5) {
                i3 = (!this.e.isEmpty() && b3 == 0) ? 2131752075 : 2131752076;
                ahcVar.M();
                ArrayList arrayList5 = this.d;
                size = arrayList5.size();
                i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList5.get(i2);
                    i2++;
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                    int i10 = wab.b;
                    rfc L = rfc.L(wab.class);
                    L.H = tL_messages_stickerSet;
                    final byte b5 = 0;
                    L.E = new View.OnClickListener(this) { // from class: ebb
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
                                    if (view != null && (view.getParent() instanceof xab)) {
                                        xab xabVar = (xab) view.getParent();
                                        final TLRPC.TL_messages_stickerSet stickersSet = xabVar.getStickersSet();
                                        ny5 K = ny5.K(stickersActivity, xabVar);
                                        final byte b7 = 0;
                                        K.b(R.drawable.msg_archive, ag6.M0(2131744456, null), new Runnable() { // from class: gbb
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
                                                            c41.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            ef4.g(e, true);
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
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, ag6.M0(2131744444, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            ef4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.i0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, false);
                                        final byte b8 = 1;
                                        K.l(R.drawable.msg_link, ag6.M0(2131744461, null), new Runnable() { // from class: gbb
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
                                                            c41.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            ef4.g(e, true);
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
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, ag6.M0(2131744444, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            ef4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.i0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        K.b(R.drawable.msg_reorder, ag6.M0(2131744449, null), new pza(stickersActivity, xabVar, (byte) 18), false);
                                        final byte b9 = 2;
                                        K.l(R.drawable.msg_share, ag6.M0(2131744444, null), new Runnable() { // from class: gbb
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
                                                            c41.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            ef4.g(e, true);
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
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, ag6.M0(2131744444, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            ef4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.i0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        final byte b10 = 3;
                                        K.m(R.drawable.msg_delete, new Runnable() { // from class: gbb
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b10) {
                                                    case 0:
                                                        stickersActivity.j0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.h0(tL_messages_stickerSet2)));
                                                            c41.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            ef4.g(e, true);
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
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, ag6.M0(2131744444, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            ef4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.i0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, ag6.M0(2131744453, null), !stickersSet.set.official, true);
                                        K.i0 = rt7.T2;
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
                    L.F = new View.OnClickListener(this) { // from class: ebb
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
                                    if (view != null && (view.getParent() instanceof xab)) {
                                        xab xabVar = (xab) view.getParent();
                                        final TLRPC.TL_messages_stickerSet stickersSet = xabVar.getStickersSet();
                                        ny5 K = ny5.K(stickersActivity, xabVar);
                                        final byte b7 = 0;
                                        K.b(R.drawable.msg_archive, ag6.M0(2131744456, null), new Runnable() { // from class: gbb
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
                                                            c41.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            ef4.g(e, true);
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
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, ag6.M0(2131744444, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            ef4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.i0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, false);
                                        final byte b8 = 1;
                                        K.l(R.drawable.msg_link, ag6.M0(2131744461, null), new Runnable() { // from class: gbb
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
                                                            c41.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            ef4.g(e, true);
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
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, ag6.M0(2131744444, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            ef4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.i0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        K.b(R.drawable.msg_reorder, ag6.M0(2131744449, null), new pza(stickersActivity, xabVar, (byte) 18), false);
                                        final byte b9 = 2;
                                        K.l(R.drawable.msg_share, ag6.M0(2131744444, null), new Runnable() { // from class: gbb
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
                                                            c41.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            ef4.g(e, true);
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
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, ag6.M0(2131744444, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            ef4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.i0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        final byte b10 = 3;
                                        K.m(R.drawable.msg_delete, new Runnable() { // from class: gbb
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b10) {
                                                    case 0:
                                                        stickersActivity.j0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.h0(tL_messages_stickerSet2)));
                                                            c41.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            ef4.g(e, true);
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
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, ag6.M0(2131744444, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            ef4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.i0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, ag6.M0(2131744453, null), !stickersSet.set.official, true);
                                        K.i0 = rt7.T2;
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
                    L.M(this.x.contains(Long.valueOf(tL_messages_stickerSet.set.id)));
                    arrayList.add(L);
                    arrayList5 = arrayList5;
                }
                ahcVar.L();
                ahcVar.U();
                if (b3 != 1) {
                    arrayList.add(rfc.D(ag6.M0(2131748416, null)));
                } else if (b3 != 5) {
                    arrayList.add(rfc.D(null));
                }
            }
            cq1.p(i3, null, arrayList);
            ahcVar.M();
            ArrayList arrayList52 = this.d;
            size = arrayList52.size();
            i2 = 0;
            while (i2 < size) {
            }
            ahcVar.L();
            ahcVar.U();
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
                    arrayList.add(rfc.D(null));
                }
                cq1.p(2131750792, null, arrayList);
                ArrayList arrayList6 = this.e;
                int size5 = arrayList6.size();
                while (i < size5) {
                    Object obj2 = arrayList6.get(i);
                    i++;
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) obj2;
                    int i11 = cb4.b;
                    rfc L2 = rfc.L(cb4.class);
                    L2.H = stickerSetCovered;
                    L2.E = new View.OnClickListener(this) { // from class: ebb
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
                                    if (view != null && (view.getParent() instanceof xab)) {
                                        xab xabVar = (xab) view.getParent();
                                        final TLRPC.TL_messages_stickerSet stickersSet = xabVar.getStickersSet();
                                        ny5 K = ny5.K(stickersActivity, xabVar);
                                        final byte b7 = 0;
                                        K.b(R.drawable.msg_archive, ag6.M0(2131744456, null), new Runnable() { // from class: gbb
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
                                                            c41.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            ef4.g(e, true);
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
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, ag6.M0(2131744444, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            ef4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.i0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, false);
                                        final byte b8 = 1;
                                        K.l(R.drawable.msg_link, ag6.M0(2131744461, null), new Runnable() { // from class: gbb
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
                                                            c41.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            ef4.g(e, true);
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
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, ag6.M0(2131744444, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            ef4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.i0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        K.b(R.drawable.msg_reorder, ag6.M0(2131744449, null), new pza(stickersActivity, xabVar, (byte) 18), false);
                                        final byte b9 = 2;
                                        K.l(R.drawable.msg_share, ag6.M0(2131744444, null), new Runnable() { // from class: gbb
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
                                                            c41.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            ef4.g(e, true);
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
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, ag6.M0(2131744444, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            ef4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.i0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        final byte b10 = 3;
                                        K.m(R.drawable.msg_delete, new Runnable() { // from class: gbb
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b10) {
                                                    case 0:
                                                        stickersActivity.j0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.h0(tL_messages_stickerSet2)));
                                                            c41.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            ef4.g(e, true);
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
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, ag6.M0(2131744444, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            ef4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.i0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, ag6.M0(2131744453, null), !stickersSet.set.official, true);
                                        K.i0 = rt7.T2;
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
                    L2.u = arrayList3.contains(Long.valueOf(stickerSetCovered.set.id));
                    arrayList.add(L2);
                }
                if (z) {
                    rfc c = rfc.c(8, R.drawable.msg2_trending, ag6.M0(2131745010, null));
                    c.r = true;
                    arrayList.add(c);
                }
            }
            b2 = 5;
        } else {
            b2 = 5;
        }
        if (b3 == b2) {
            arrayList.add(rfc.D(c0(ag6.M0(b3 == b2 ? 2131751142 : 2131744464, null))));
        }
    }

    public final ArrayList g0() {
        sw6 d0 = sw6.d0(this.currentAccount);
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

    @Override // org.telegram.ui.ActionBar.e
    public final td9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        int i = lvb.d6;
        arrayList.add(new lwb(this.a, 16, new Class[]{xab.class, bub.class, hsb.class}, (Paint) null, (Drawable[]) null, (kwb) null, i));
        arrayList.add(new lwb(this.a, 0, new Class[]{hsb.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, lvb.M6));
        arrayList.add(new lwb(this.a, 0, new Class[]{hsb.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, lvb.N6));
        arrayList.add(new lwb(this.a, TLObject.FLAG_13, new Class[]{xab.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, i));
        arrayList.add(new lwb(this.a, TLObject.FLAG_14, new Class[]{xab.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, lvb.k7));
        cdc cdcVar = this.c;
        if (cdcVar != null) {
            arrayList.addAll(cdcVar.P());
        }
        return arrayList;
    }

    public final String h0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        Locale locale = Locale.US;
        StringBuilder sb = new StringBuilder("https://");
        sb.append(kh7.s1(this.currentAccount).P2);
        sb.append("/");
        return String.format(locale, a10.k(sb, tL_messages_stickerSet.set.emojis ? "addemoji" : "addstickers", "/%s"), tL_messages_stickerSet.set.short_name);
    }

    public final /* synthetic */ void i0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        sw6.d0(this.currentAccount).i2(getParentActivity(), tL_messages_stickerSet, 0, this, true, true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final /* synthetic */ void j0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        sw6.d0(this.currentAccount).i2(getParentActivity(), tL_messages_stickerSet, !tL_messages_stickerSet.set.archived ? 1 : 2, this, true, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k0(int i, ArrayList arrayList) {
        final byte b;
        ArrayList[] arrayListArr;
        int i2;
        int i3;
        e0();
        final sw6 d0 = sw6.d0(this.currentAccount);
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
        long s = sw6.s(arrayListArr3[b]);
        jArr[b] = s;
        d0.N1(b, d0.Z[b], s, arrayListArr3[b]);
        rt7 notificationCenter = d0.getNotificationCenter();
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(b);
        objArr[z ? 1 : 0] = Boolean.TRUE;
        notificationCenter.k(rt7.z0, objArr);
        TLRPC.TL_messages_toggleStickerSets tL_messages_toggleStickerSets = new TLRPC.TL_messages_toggleStickerSets();
        tL_messages_toggleStickerSets.stickersets = arrayList2;
        if (i8 == 0) {
            tL_messages_toggleStickerSets.uninstall = z;
        } else if (i8 == z) {
            tL_messages_toggleStickerSets.archive = z;
        }
        d0.getConnectionsManager().sendRequest(tL_messages_toggleStickerSets, new RequestDelegate() { // from class: su6
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                final sw6 sw6Var = sw6.this;
                boolean z2 = i8;
                final StickersActivity stickersActivity = this;
                final byte b3 = b;
                final int i9 = z2 ? 1 : 0;
                pl.e3(new Runnable() { // from class: lv6
                    @Override // java.lang.Runnable
                    public final void run() {
                        sw6 sw6Var2 = sw6.this;
                        boolean z3 = i9;
                        byte b4 = b3;
                        if (!z3) {
                            sw6Var2.c1(b4, false, true);
                            return;
                        }
                        TLObject tLObject2 = tLObject;
                        if (tLObject2 instanceof TLRPC.TL_messages_stickerSetInstallResultArchive) {
                            sw6Var2.D1(stickersActivity, true, b4, (TLRPC.TL_messages_stickerSetInstallResultArchive) tLObject2);
                        }
                        sw6Var2.d1(b4, false, false, true, null);
                    }
                });
            }
        });
    }

    public final void l0(rfc rfcVar, View view) {
        Object obj = rfcVar.H;
        if (obj instanceof TLRPC.TL_messages_stickerSet) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
            if (!this.x.isEmpty()) {
                r0((xab) view);
                return;
            }
            ArrayList<TLRPC.Document> arrayList = tL_messages_stickerSet.documents;
            if (arrayList == null || arrayList.isEmpty()) {
                return;
            }
            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
            if (stickerSet == null || !stickerSet.emojis) {
                showDialog(new zbb(getParentActivity(), this, null, tL_messages_stickerSet, null, null));
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
            TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet.set;
            tL_inputStickerSetID.id = stickerSet2.id;
            tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
            arrayList2.add(tL_inputStickerSetID);
            showDialog(new p04(this, getParentActivity(), getResourceProvider(), arrayList2));
        }
        boolean z = obj instanceof TLRPC.StickerSetCovered;
        byte b = this.s;
        if (z) {
            TLRPC.TL_inputStickerSetID tL_inputStickerSetID2 = new TLRPC.TL_inputStickerSetID();
            TLRPC.StickerSet stickerSet3 = ((TLRPC.StickerSetCovered) obj).set;
            tL_inputStickerSetID2.id = stickerSet3.id;
            tL_inputStickerSetID2.access_hash = stickerSet3.access_hash;
            if (b != 5) {
                showDialog(new zbb(getParentActivity(), this, tL_inputStickerSetID2, null, null, null));
                return;
            }
            ArrayList arrayList3 = new ArrayList(1);
            arrayList3.add(tL_inputStickerSetID2);
            showDialog(new p04(this, getParentActivity(), getResourceProvider(), arrayList3));
            return;
        }
        byte b2 = 10;
        switch (rfcVar.d) {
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
                    sw6.d0(this.currentAccount).f1(true, true);
                    showDialog(new p04(this, getParentActivity(), getResourceProvider(), arrayList4));
                    break;
                } else {
                    cdc cdcVar = new cdc(getParentActivity(), this, new qdc(getParentActivity(), new jbb(this), new TLRPC.StickerSetCovered[10], new LongSparseArray(), new LongSparseArray(), null, null), null);
                    this.c = cdcVar;
                    cdcVar.show();
                    break;
                }
                break;
            case 2:
                presentFragment(new us(b));
                break;
            case 3:
                presentFragment(new StickersActivity(5, null));
                break;
            case 4:
                presentFragment(new eb9());
                break;
            case 5:
                ny5 K = ny5.K(this, view);
                K.h(new dd(view, (byte) 8), ag6.M0(2131743995, null), tla.C == 0);
                K.h(new dd(view, (byte) 9), ag6.M0(2131743994, null), tla.C == 1);
                K.h(new dd(view, b2), ag6.M0(2131743993, null), tla.C == 2);
                K.c0();
                break;
            case 6:
                tla.O0 = !tla.O0;
                SharedPreferences.Editor edit = kh7.e1().edit();
                edit.putBoolean("allowBigEmoji", tla.O0);
                edit.apply();
                ((hsb) view).setChecked(tla.O0);
                break;
            case 7:
                tla.N();
                ((hsb) view).setChecked(tla.V);
                break;
            case 9:
                tla.D = !tla.D;
                SharedPreferences.Editor edit2 = kh7.e1().edit();
                edit2.putBoolean("suggestAnimatedEmoji", tla.D);
                edit2.apply();
                ((hsb) view).setChecked(tla.D);
                break;
        }
    }

    public final void m0(View view) {
        db4 db4Var = (db4) view.getParent();
        TLRPC.StickerSetCovered stickerSet = db4Var.getStickerSet();
        Long valueOf = Long.valueOf(stickerSet.set.id);
        ArrayList arrayList = this.f;
        if (arrayList.contains(valueOf)) {
            return;
        }
        arrayList.add(Long.valueOf(stickerSet.set.id));
        db4Var.f.a(true, true);
        boolean z = db4Var.w;
        int i = this.currentAccount;
        if (z) {
            sw6.d0(i).i2(getParentActivity(), stickerSet, 0, this, false, false);
        } else {
            sw6.d0(i).i2(getParentActivity(), stickerSet, 2, this, false, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6, types: [org.telegram.tgnet.TLRPC$StickerSetCovered] */
    /* JADX WARN: Type inference failed for: r12v9 */
    public final void n0(View view) {
        xab xabVar;
        TLRPC.TL_messages_stickerSet stickersSet;
        ?? r12;
        if (view == null || !(view.getParent() instanceof ViewGroup)) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (!(viewGroup.getParent() instanceof xab) || (stickersSet = (xabVar = (xab) viewGroup.getParent()).getStickersSet()) == null || stickersSet.set == null) {
            return;
        }
        int i = 0;
        if (xabVar.E != view) {
            if (xabVar.F == view) {
                sw6.d0(this.currentAccount).i2(getParentActivity(), stickersSet, 0, this, false, true);
                return;
            } else {
                if (xabVar.G == view) {
                    showDialog(new mr8((org.telegram.ui.ActionBar.e) this, 11, false));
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
        sw6.d0(this.currentAccount).i2(getParentActivity(), r12 == 0 ? stickersSet : r12, 2, this, false, false);
    }

    public final void o0(int i) {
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
            fla B0 = fla.B0(this.fragmentView.getContext(), null, sb2, false, sb2);
            B0.j2 = new vp8(this, (byte) 21);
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
                        alertDialog$Builder.a.S = ag6.a0(null, null, 2131751451, ag6.G(size3, "StickerSets", new Object[0]));
                        alertDialog$Builder.a.U = ag6.a0(null, null, 2131751450, Integer.valueOf(size3));
                        M0 = ag6.M0(2131751555, null);
                    } else {
                        alertDialog$Builder.a.S = ag6.a0(null, null, 2131754127, ag6.G(size3, "StickerSets", new Object[0]));
                        alertDialog$Builder.a.U = ag6.a0(null, null, 2131754126, Integer.valueOf(size3));
                        M0 = ag6.M0(2131754157, null);
                    }
                    alertDialog$Builder.j(M0, new kf(this, arrayList, i, (byte) 17));
                    alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                    qd qdVar = alertDialog$Builder.a;
                    showDialog(qdVar);
                    if (i != 1 || (textView = (TextView) qdVar.c(-1)) == null) {
                        return;
                    }
                    jwb.X(textView, lvb.q7, null);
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
                        sw6.d0(this.currentAccount).i2(getParentActivity(), tL_messages_stickerSet3, !tL_messages_stickerSet3.set.archived ? 1 : 2, stickersActivity, true, true);
                    } else {
                        stickersActivity = this;
                        if (i == 1) {
                            sw6.d0(stickersActivity.currentAccount).i2(stickersActivity.getParentActivity(), tL_messages_stickerSet3, 0, stickersActivity, true, true);
                        } else if (i == 2) {
                            try {
                                Intent intent = new Intent("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", stickersActivity.h0(tL_messages_stickerSet3));
                                stickersActivity.getParentActivity().startActivityForResult(Intent.createChooser(intent, ag6.M0(2131744444, null)), 500);
                            } catch (Exception e) {
                                ef4.g(e, true);
                            }
                        } else if (i == 3) {
                            try {
                                ((ClipboardManager) org.telegram.messenger.a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity.h0(tL_messages_stickerSet3)));
                                c41.j(stickersActivity).j();
                            } catch (Exception e2) {
                                ef4.g(e2, true);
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
        sw6 d0 = sw6.d0(this.currentAccount);
        byte b = this.s;
        d0.D(b);
        if (b == 0) {
            sw6.d0(this.currentAccount).z();
            sw6.d0(this.currentAccount).D(1);
            sw6.d0(this.currentAccount).D(5);
        } else if (b == 6) {
            sw6.d0(this.currentAccount).y();
            rt7.f(this.currentAccount).b(this, rt7.C0);
        }
        rt7.f(this.currentAccount).b(this, rt7.z0);
        rt7.f(this.currentAccount).b(this, rt7.b1);
        rt7.f(this.currentAccount).b(this, rt7.B0);
        rt7.f(this.currentAccount).b(this, rt7.k5);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.s == 6) {
            rt7.f(this.currentAccount).n(this, rt7.C0);
        }
        rt7.f(this.currentAccount).n(this, rt7.z0);
        rt7.f(this.currentAccount).n(this, rt7.b1);
        rt7.f(this.currentAccount).n(this, rt7.B0);
        rt7.f(this.currentAccount).n(this, rt7.k5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        fhc fhcVar = this.a;
        if (fhcVar != null) {
            fhcVar.g3.O(true);
        }
    }

    public final void p0() {
        if (this.r) {
            this.r = false;
            sw6 d0 = sw6.d0(this.currentAccount);
            long[] jArr = d0.Y;
            ArrayList[] arrayListArr = d0.H;
            byte b = this.s;
            jArr[b] = sw6.s(arrayListArr[b]);
            this.n++;
            TLRPC.TL_messages_reorderStickerSets tL_messages_reorderStickerSets = new TLRPC.TL_messages_reorderStickerSets();
            tL_messages_reorderStickerSets.masks = b == 1;
            tL_messages_reorderStickerSets.emojis = b == 5;
            int i = 0;
            while (i < this.d.size()) {
                i = iwe.c(i, 1, ((TLRPC.TL_messages_stickerSet) this.d.get(i)).set.id, tL_messages_reorderStickerSets.order);
            }
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_reorderStickerSets, new lt9(this, (byte) 8));
            rt7.f(this.currentAccount).k(rt7.z0, Integer.valueOf(b), Boolean.TRUE);
            if (tla.V) {
                tla.N();
                c41.b0(this).I(R.raw.filter_reorder, ag6.M0(2131751294, null), ag6.M0(2131751293, null)).j();
                this.a.g3.O(true);
            }
        }
    }

    public final void q0(View view) {
        if (view instanceof bub) {
            bub bubVar = (bub) view;
            String S = sw6.d0(this.currentAccount).S();
            if (S != null) {
                if (S.startsWith("animated_")) {
                    try {
                        em m = em.m(this.currentAccount, Long.parseLong(S.substring(9)), null, 2);
                        m.b(bubVar.getValueBackupImageView());
                        bubVar.getValueBackupImageView().setImageDrawable(m);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) sw6.d0(this.currentAccount).r.get(S);
                if (tL_availableReaction != null) {
                    bubVar.getValueBackupImageView().getImageReceiver().d0(lr5.b(tL_availableReaction.center_icon), "100_100_lastreactframe", nr3.d(tL_availableReaction.static_icon.thumbs, lvb.a7, 1.0f, false), "webp", tL_availableReaction, 1);
                }
            }
        }
    }

    public final void r0(xab xabVar) {
        TLRPC.TL_messages_stickerSet stickersSet = xabVar.getStickersSet();
        if (stickersSet == null) {
            return;
        }
        Long valueOf = Long.valueOf(stickersSet.set.id);
        HashSet hashSet = this.x;
        if (hashSet.contains(valueOf)) {
            hashSet.remove(Long.valueOf(stickersSet.set.id));
            xabVar.b(false, true);
        } else {
            hashSet.add(Long.valueOf(stickersSet.set.id));
            xabVar.b(true, true);
        }
        this.a.g3.O(true);
        d0();
    }

    public final void s0(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Object obj2 = ((rfc) obj).H;
            if (obj2 instanceof TLRPC.TL_messages_stickerSet) {
                arrayList2.add((TLRPC.TL_messages_stickerSet) obj2);
            }
        }
        this.d = arrayList2;
        this.r = true;
        Collections.sort(sw6.d0(this.currentAccount).t0(this.s), new i01(this, (byte) 9));
        fbb fbbVar = this.y;
        pl.r(fbbVar);
        pl.f3(fbbVar, 1000L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
