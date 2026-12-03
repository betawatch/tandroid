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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public class StickersActivity extends org.telegram.ui.ActionBar.e implements as7 {
    public qfc a;
    private int archivedRow;
    public fh2 b;
    public nbc c;
    public ArrayList d;
    private int dynamicPackOrder;
    public ArrayList e;
    public final ArrayList f;
    private int featuredRow;
    public ira h;
    private int largeEmojiRow;
    public int n;
    public boolean r;
    public final byte s;
    private int suggestRow;
    public ArrayList w;
    public final HashSet x;
    public final s9b y;

    /* JADX WARN: Multi-variable type inference failed */
    public StickersActivity(int i, ArrayList arrayList) {
        super(null);
        this.f = new ArrayList();
        this.x = new HashSet();
        this.y = new s9b(this, (byte) 0);
        this.s = i;
        this.w = arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(wtb.Li));
        hashSet.add(Integer.valueOf(wtb.Mi));
        hashSet.add(Integer.valueOf(wtb.z6));
        hashSet.add(Integer.valueOf(wtb.G6));
        hashSet.add(Integer.valueOf(wtb.I6));
        hashSet.add(Integer.valueOf(wtb.J6));
        hashSet.add(Integer.valueOf(wtb.B6));
        hashSet.add(Integer.valueOf(wtb.d7));
        hashSet.add(Integer.valueOf(wtb.i6));
        hashSet.add(Integer.valueOf(wtb.z8));
        hashSet.add(Integer.valueOf(wtb.y8));
        hashSet.add(Integer.valueOf(wtb.t8));
        hashSet.add(Integer.valueOf(wtb.A8));
        hashSet.add(Integer.valueOf(wtb.v8));
        hashSet.add(Integer.valueOf(wtb.s8));
    }

    public final CharSequence c0(String str) {
        int indexOf = str.indexOf("@stickers");
        if (indexOf != -1) {
            try {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                spannableStringBuilder.setSpan(new dj((Object) this, (byte) 3), indexOf, indexOf + 9, 18);
                return spannableStringBuilder;
            } catch (Exception e) {
                ve4.g(e, true);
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
            this.simpleActionBar.setTitle(qf6.M0(2131744497, null));
        } else if (b == 1) {
            this.simpleActionBar.setTitle(qf6.M0(2131748422, null));
        } else if (b == 5) {
            this.simpleActionBar.setTitle(qf6.M0(2131751153, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new bt8(this, (byte) 17));
        hra z = this.simpleActionBar.z();
        z.b(2, R.drawable.msg_share, null, null, pl.M(54.0f), null);
        z.b(0, R.drawable.msg_archive, null, null, pl.M(54.0f), null);
        this.h = z.b(1, R.drawable.msg_delete, null, null, pl.M(54.0f), null);
        if (b != 5 || (arrayList = this.w) == null) {
            this.d = new ArrayList(ah7.s1(this.currentAccount).w0(iw6.d0(this.currentAccount).t0(b)));
        } else {
            this.d = arrayList;
        }
        this.e = g0();
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        final byte b2 = 0;
        qfc qfcVar = new qfc(this, new jic(this) { // from class: u9b
            public final /* synthetic */ StickersActivity b;

            {
                this.b = this;
            }

            @Override // jic
            public final void a(Object obj, Object obj2) {
                byte b3 = b2;
                StickersActivity stickersActivity = this.b;
                switch (b3) {
                    case 0:
                        stickersActivity.f0((ArrayList) obj, (lfc) obj2);
                        break;
                    default:
                        ((Integer) obj).getClass();
                        stickersActivity.s0((ArrayList) obj2);
                        break;
                }
            }
        }, new v9b(this), new v9b(this));
        this.a = qfcVar;
        qfcVar.y1();
        this.a.setFocusable(true);
        this.a.setSectionsDrawBackground(true);
        this.a.setTag(7);
        final byte b3 = 1;
        this.a.L1(new jic(this) { // from class: u9b
            public final /* synthetic */ StickersActivity b;

            {
                this.b = this;
            }

            @Override // jic
            public final void a(Object obj, Object obj2) {
                byte b32 = b3;
                StickersActivity stickersActivity = this.b;
                switch (b32) {
                    case 0:
                        stickersActivity.f0((ArrayList) obj, (lfc) obj2);
                        break;
                    default:
                        ((Integer) obj).getClass();
                        stickersActivity.s0((ArrayList) obj2);
                        break;
                }
            }
        }, false);
        fh2 fh2Var = new fh2((byte) 6, this, null == true ? 1 : 0);
        this.b = fh2Var;
        fh2Var.i1(1);
        this.a.setLayoutManager(this.b);
        frameLayout.addView(this.a, sye.c(-1.0f, -1));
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
                this.a.G1(false);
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
        this.a.G1(true);
        if (mka.P || this.s == 5) {
            return;
        }
        mka.P = true;
        SharedPreferences.Editor edit = ah7.e1().edit();
        edit.putBoolean("stickersReorderingHintUsed", mka.P);
        edit.apply();
        u31.g(this, new eg9(getParentActivity(), qf6.M0(2131744490, null)), 3250).j();
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = es7.x0;
        byte b = this.s;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == b) {
                this.f.clear();
            }
            this.a.g3.O(true);
        } else if (i == es7.z0 || i == es7.A0) {
            this.a.g3.O(true);
        } else if (i == es7.Z0 && ((Integer) objArr[0]).intValue() == b) {
            this.a.g3.O(true);
        }
    }

    public final void e0() {
        this.x.clear();
        this.a.g3.O(true);
        d0();
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0294 A[LOOP:1: B:62:0x0292->B:63:0x0294, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f0(ArrayList arrayList, lfc lfcVar) {
        ArrayList arrayList2;
        ArrayList arrayList3;
        final byte b;
        int i;
        boolean z;
        byte b2;
        int size;
        int i2;
        int i3;
        iw6 d0 = iw6.d0(this.currentAccount);
        qfc qfcVar = this.a;
        byte b3 = this.s;
        if (qfcVar == null || (!qfcVar.k3 && !this.r && this.n <= 0)) {
            if (b3 == 5) {
                ArrayList arrayList4 = new ArrayList(ah7.s1(this.currentAccount).w0(d0.t0(b3)));
                this.w = arrayList4;
                this.d = arrayList4;
            } else {
                this.d = new ArrayList(ah7.s1(this.currentAccount).w0(d0.t0(b3)));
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
            arrayList.add(cec.d(1, R.drawable.msg2_trending, qf6.M0(2131750790, null), size3 > 0 ? qf6.E(size3, ',') : ""));
            if (i5 > 0) {
                this.archivedRow = arrayList.size();
                if (b3 == 0) {
                    arrayList.add(cec.d(2, R.drawable.msg2_archived_stickers, qf6.M0(2131754113, null), qf6.E(i5, ',')));
                } else {
                    b3 = b3;
                    arrayList.add(cec.f(qf6.M0(b3 == 5 ? 2131754119 : 2131754118, null), qf6.E(i5, ','), 2));
                    arrayList.size();
                    String M0 = qf6.M0(2131751153, null);
                    String E = size4 > 0 ? qf6.E(size4, ',') : "";
                    cec cecVar = new cec(43);
                    cecVar.d = 3;
                    cecVar.k = R.drawable.msg2_smile_status;
                    cecVar.m = M0;
                    cecVar.n = E;
                    arrayList.add(cecVar);
                }
            }
            b3 = b3;
            arrayList.size();
            String M02 = qf6.M0(2131751153, null);
            if (size4 > 0) {
            }
            cec cecVar2 = new cec(43);
            cecVar2.d = 3;
            cecVar2.k = R.drawable.msg2_smile_status;
            cecVar2.m = M02;
            cecVar2.n = E;
            arrayList.add(cecVar2);
        } else if (i5 > 0) {
            this.archivedRow = arrayList.size();
            if (b3 == 0) {
                arrayList.add(cec.d(2, R.drawable.msg2_archived_stickers, qf6.M0(2131754113, null), qf6.E(i5, ',')));
            } else {
                arrayList.add(cec.f(qf6.M0(b3 == 5 ? 2131754119 : 2131754118, null), qf6.E(i5, ','), 2));
            }
            if (b3 == 1) {
                arrayList.add(cec.D(qf6.M0(2131754114, null)));
            }
        }
        if (b3 == 0) {
            arrayList.size();
            String M03 = qf6.M0(2131751307, null);
            cec cecVar3 = new cec(43);
            cecVar3.d = 4;
            cecVar3.k = R.drawable.msg2_reactions2;
            cecVar3.m = M03;
            cecVar3.G = new bn9(this, (byte) 13);
            arrayList.add(cecVar3);
            arrayList.add(cec.D(c0(qf6.M0(b3 == 5 ? 2131751142 : 2131744506, null))));
            arrayList.add(cec.v(qf6.M0(2131744487, null)));
            this.suggestRow = arrayList.size();
            String M04 = qf6.M0(2131744038, null);
            int i6 = mka.C;
            String M05 = i6 != 0 ? i6 != 1 ? qf6.M0(2131744035, null) : qf6.M0(2131744036, null) : qf6.M0(2131744037, null);
            cec cecVar4 = new cec(43);
            cecVar4.d = 5;
            cecVar4.m = M04;
            cecVar4.n = M05;
            arrayList.add(cecVar4);
            this.largeEmojiRow = arrayList.size();
            cec i7 = cec.i(6, qf6.M0(2131748777, null));
            i7.M(mka.O0);
            arrayList.add(i7);
            this.dynamicPackOrder = arrayList.size();
            cec i8 = cec.i(7, qf6.M0(2131751296, null));
            i8.M(mka.V);
            arrayList.add(i8);
            arrayList.add(cec.D(qf6.M0(2131751295, null)));
        }
        if (b3 == 5) {
            cec i9 = cec.i(9, qf6.M0(2131744052, null));
            i9.M(mka.D);
            arrayList.add(i9);
            arrayList.add(cec.D(qf6.M0(2131744051, null)));
        }
        if (this.d.size() > 0) {
            lfcVar.V();
            if (b3 != 5) {
                i3 = (!this.e.isEmpty() && b3 == 0) ? 2131752075 : 2131752076;
                lfcVar.M();
                ArrayList arrayList5 = this.d;
                size = arrayList5.size();
                i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList5.get(i2);
                    i2++;
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                    int i10 = j9b.b;
                    cec L = cec.L(j9b.class);
                    L.H = tL_messages_stickerSet;
                    final byte b5 = 0;
                    L.E = new View.OnClickListener(this) { // from class: r9b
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
                                    if (view != null && (view.getParent() instanceof k9b)) {
                                        k9b k9bVar = (k9b) view.getParent();
                                        final TLRPC.TL_messages_stickerSet stickersSet = k9bVar.getStickersSet();
                                        dy5 K = dy5.K(stickersActivity, k9bVar);
                                        final byte b7 = 0;
                                        K.b(R.drawable.msg_archive, qf6.M0(2131744498, null), new Runnable() { // from class: t9b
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
                                                            ve4.g(e, true);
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
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, qf6.M0(2131744486, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            ve4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.i0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, false);
                                        final byte b8 = 1;
                                        K.l(R.drawable.msg_link, qf6.M0(2131744503, null), new Runnable() { // from class: t9b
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
                                                            ve4.g(e, true);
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
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, qf6.M0(2131744486, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            ve4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.i0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        K.b(R.drawable.msg_reorder, qf6.M0(2131744491, null), new p2b(stickersActivity, k9bVar, (byte) 7), false);
                                        final byte b9 = 2;
                                        K.l(R.drawable.msg_share, qf6.M0(2131744486, null), new Runnable() { // from class: t9b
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
                                                            ve4.g(e, true);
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
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, qf6.M0(2131744486, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            ve4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.i0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        final byte b10 = 3;
                                        K.m(R.drawable.msg_delete, new Runnable() { // from class: t9b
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
                                                            ve4.g(e, true);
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
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, qf6.M0(2131744486, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            ve4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.i0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, qf6.M0(2131744495, null), !stickersSet.set.official, true);
                                        K.d0 = es7.T2;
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
                    L.F = new View.OnClickListener(this) { // from class: r9b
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
                                    if (view != null && (view.getParent() instanceof k9b)) {
                                        k9b k9bVar = (k9b) view.getParent();
                                        final TLRPC.TL_messages_stickerSet stickersSet = k9bVar.getStickersSet();
                                        dy5 K = dy5.K(stickersActivity, k9bVar);
                                        final byte b7 = 0;
                                        K.b(R.drawable.msg_archive, qf6.M0(2131744498, null), new Runnable() { // from class: t9b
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
                                                            ve4.g(e, true);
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
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, qf6.M0(2131744486, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            ve4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.i0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, false);
                                        final byte b8 = 1;
                                        K.l(R.drawable.msg_link, qf6.M0(2131744503, null), new Runnable() { // from class: t9b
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
                                                            ve4.g(e, true);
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
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, qf6.M0(2131744486, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            ve4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.i0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        K.b(R.drawable.msg_reorder, qf6.M0(2131744491, null), new p2b(stickersActivity, k9bVar, (byte) 7), false);
                                        final byte b9 = 2;
                                        K.l(R.drawable.msg_share, qf6.M0(2131744486, null), new Runnable() { // from class: t9b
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
                                                            ve4.g(e, true);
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
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, qf6.M0(2131744486, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            ve4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.i0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        final byte b10 = 3;
                                        K.m(R.drawable.msg_delete, new Runnable() { // from class: t9b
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
                                                            ve4.g(e, true);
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
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, qf6.M0(2131744486, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            ve4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.i0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, qf6.M0(2131744495, null), !stickersSet.set.official, true);
                                        K.d0 = es7.T2;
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
                lfcVar.L();
                lfcVar.U();
                if (b3 != 1) {
                    arrayList.add(cec.D(qf6.M0(2131748416, null)));
                } else if (b3 != 5) {
                    arrayList.add(cec.D(null));
                }
            }
            arrayList.add(cec.v(qf6.M0(i3, null)));
            lfcVar.M();
            ArrayList arrayList52 = this.d;
            size = arrayList52.size();
            i2 = 0;
            while (i2 < size) {
            }
            lfcVar.L();
            lfcVar.U();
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
                    arrayList.add(cec.D(null));
                }
                arrayList.add(cec.v(qf6.M0(2131750792, null)));
                ArrayList arrayList6 = this.e;
                int size5 = arrayList6.size();
                while (i < size5) {
                    Object obj2 = arrayList6.get(i);
                    i++;
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) obj2;
                    int i11 = db4.b;
                    cec L2 = cec.L(db4.class);
                    L2.H = stickerSetCovered;
                    L2.E = new View.OnClickListener(this) { // from class: r9b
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
                                    if (view != null && (view.getParent() instanceof k9b)) {
                                        k9b k9bVar = (k9b) view.getParent();
                                        final TLRPC.TL_messages_stickerSet stickersSet = k9bVar.getStickersSet();
                                        dy5 K = dy5.K(stickersActivity, k9bVar);
                                        final byte b7 = 0;
                                        K.b(R.drawable.msg_archive, qf6.M0(2131744498, null), new Runnable() { // from class: t9b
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
                                                            ve4.g(e, true);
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
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, qf6.M0(2131744486, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            ve4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.i0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, false);
                                        final byte b8 = 1;
                                        K.l(R.drawable.msg_link, qf6.M0(2131744503, null), new Runnable() { // from class: t9b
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
                                                            ve4.g(e, true);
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
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, qf6.M0(2131744486, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            ve4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.i0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        K.b(R.drawable.msg_reorder, qf6.M0(2131744491, null), new p2b(stickersActivity, k9bVar, (byte) 7), false);
                                        final byte b9 = 2;
                                        K.l(R.drawable.msg_share, qf6.M0(2131744486, null), new Runnable() { // from class: t9b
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
                                                            ve4.g(e, true);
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
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, qf6.M0(2131744486, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            ve4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.i0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        final byte b10 = 3;
                                        K.m(R.drawable.msg_delete, new Runnable() { // from class: t9b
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
                                                            ve4.g(e, true);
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
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, qf6.M0(2131744486, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            ve4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.i0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, qf6.M0(2131744495, null), !stickersSet.set.official, true);
                                        K.d0 = es7.T2;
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
                    b4 = 2;
                }
                if (z) {
                    cec c = cec.c(8, R.drawable.msg2_trending, qf6.M0(2131745050, null));
                    c.r = true;
                    arrayList.add(c);
                }
            }
            b2 = 5;
        } else {
            b2 = 5;
        }
        if (b3 == b2) {
            arrayList.add(cec.D(c0(qf6.M0(b3 == b2 ? 2131751142 : 2131744506, null))));
        }
    }

    public final ArrayList g0() {
        iw6 d0 = iw6.d0(this.currentAccount);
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
    public final mc9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        int i = wtb.d6;
        arrayList.add(new wub(this.a, 16, new Class[]{k9b.class, osb.class, uqb.class}, (Paint) null, (Drawable[]) null, (vub) null, i));
        arrayList.add(new wub(this.a, 0, new Class[]{uqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.M6));
        arrayList.add(new wub(this.a, 0, new Class[]{uqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.N6));
        arrayList.add(new wub(this.a, TLObject.FLAG_13, new Class[]{k9b.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, i));
        arrayList.add(new wub(this.a, TLObject.FLAG_14, new Class[]{k9b.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.k7));
        nbc nbcVar = this.c;
        if (nbcVar != null) {
            arrayList.addAll(nbcVar.P());
        }
        return arrayList;
    }

    public final String h0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        Locale locale = Locale.US;
        StringBuilder sb = new StringBuilder("https://");
        sb.append(ah7.s1(this.currentAccount).P2);
        sb.append("/");
        return String.format(locale, a10.k(sb, tL_messages_stickerSet.set.emojis ? "addemoji" : "addstickers", "/%s"), tL_messages_stickerSet.set.short_name);
    }

    public final /* synthetic */ void i0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        iw6.d0(this.currentAccount).i2(getParentActivity(), tL_messages_stickerSet, 0, this, true, true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final /* synthetic */ void j0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        iw6.d0(this.currentAccount).i2(getParentActivity(), tL_messages_stickerSet, !tL_messages_stickerSet.set.archived ? 1 : 2, this, true, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k0(int i, ArrayList arrayList) {
        final byte b;
        ArrayList[] arrayListArr;
        int i2;
        int i3;
        e0();
        final iw6 d0 = iw6.d0(this.currentAccount);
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
        long s = iw6.s(arrayListArr3[b]);
        jArr[b] = s;
        d0.N1(b, d0.Z[b], s, arrayListArr3[b]);
        es7 notificationCenter = d0.getNotificationCenter();
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(b);
        objArr[z ? 1 : 0] = Boolean.TRUE;
        notificationCenter.k(es7.x0, objArr);
        TLRPC.TL_messages_toggleStickerSets tL_messages_toggleStickerSets = new TLRPC.TL_messages_toggleStickerSets();
        tL_messages_toggleStickerSets.stickersets = arrayList2;
        if (i8 == 0) {
            tL_messages_toggleStickerSets.uninstall = z;
        } else if (i8 == z) {
            tL_messages_toggleStickerSets.archive = z;
        }
        d0.getConnectionsManager().sendRequest(tL_messages_toggleStickerSets, new RequestDelegate() { // from class: iu6
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                final iw6 iw6Var = iw6.this;
                boolean z2 = i8;
                final StickersActivity stickersActivity = this;
                final byte b3 = b;
                final int i9 = z2 ? 1 : 0;
                pl.e3(new Runnable() { // from class: bv6
                    @Override // java.lang.Runnable
                    public final void run() {
                        iw6 iw6Var2 = iw6.this;
                        boolean z3 = i9;
                        byte b4 = b3;
                        if (!z3) {
                            iw6Var2.c1(b4, false, true);
                            return;
                        }
                        TLObject tLObject2 = tLObject;
                        if (tLObject2 instanceof TLRPC.TL_messages_stickerSetInstallResultArchive) {
                            iw6Var2.D1(stickersActivity, true, b4, (TLRPC.TL_messages_stickerSetInstallResultArchive) tLObject2);
                        }
                        iw6Var2.d1(b4, false, false, true, null);
                    }
                });
            }
        });
    }

    public final void l0(cec cecVar, View view) {
        Object obj = cecVar.H;
        if (obj instanceof TLRPC.TL_messages_stickerSet) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
            if (!this.x.isEmpty()) {
                r0((k9b) view);
                return;
            }
            ArrayList<TLRPC.Document> arrayList = tL_messages_stickerSet.documents;
            if (arrayList == null || arrayList.isEmpty()) {
                return;
            }
            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
            if (stickerSet == null || !stickerSet.emojis) {
                showDialog(new nab(getParentActivity(), this, null, tL_messages_stickerSet, null, null));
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
                showDialog(new nab(getParentActivity(), this, tL_inputStickerSetID2, null, null, null));
                return;
            }
            ArrayList arrayList3 = new ArrayList(1);
            arrayList3.add(tL_inputStickerSetID2);
            showDialog(new p04(this, getParentActivity(), getResourceProvider(), arrayList3));
            return;
        }
        byte b2 = 10;
        switch (cecVar.d) {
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
                    iw6.d0(this.currentAccount).f1(true, true);
                    showDialog(new p04(this, getParentActivity(), getResourceProvider(), arrayList4));
                    break;
                } else {
                    nbc nbcVar = new nbc(getParentActivity(), this, new bcc(getParentActivity(), new w9b(this), new TLRPC.StickerSetCovered[10], new LongSparseArray(), new LongSparseArray(), null, null), null);
                    this.c = nbcVar;
                    nbcVar.show();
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
                presentFragment(new x99());
                break;
            case 5:
                dy5 K = dy5.K(this, view);
                K.h(new dd(view, (byte) 8), qf6.M0(2131744037, null), mka.C == 0);
                K.h(new dd(view, (byte) 9), qf6.M0(2131744036, null), mka.C == 1);
                K.h(new dd(view, b2), qf6.M0(2131744035, null), mka.C == 2);
                K.c0();
                break;
            case 6:
                mka.O0 = !mka.O0;
                SharedPreferences.Editor edit = ah7.e1().edit();
                edit.putBoolean("allowBigEmoji", mka.O0);
                edit.apply();
                ((uqb) view).setChecked(mka.O0);
                break;
            case 7:
                mka.N();
                ((uqb) view).setChecked(mka.V);
                break;
            case 9:
                mka.D = !mka.D;
                SharedPreferences.Editor edit2 = ah7.e1().edit();
                edit2.putBoolean("suggestAnimatedEmoji", mka.D);
                edit2.apply();
                ((uqb) view).setChecked(mka.D);
                break;
        }
    }

    public final void m0(View view) {
        eb4 eb4Var = (eb4) view.getParent();
        TLRPC.StickerSetCovered stickerSet = eb4Var.getStickerSet();
        Long valueOf = Long.valueOf(stickerSet.set.id);
        ArrayList arrayList = this.f;
        if (arrayList.contains(valueOf)) {
            return;
        }
        arrayList.add(Long.valueOf(stickerSet.set.id));
        eb4Var.f.a(true, true);
        boolean z = eb4Var.w;
        int i = this.currentAccount;
        if (z) {
            iw6.d0(i).i2(getParentActivity(), stickerSet, 0, this, false, false);
        } else {
            iw6.d0(i).i2(getParentActivity(), stickerSet, 2, this, false, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6, types: [org.telegram.tgnet.TLRPC$StickerSetCovered] */
    /* JADX WARN: Type inference failed for: r12v9 */
    public final void n0(View view) {
        k9b k9bVar;
        TLRPC.TL_messages_stickerSet stickersSet;
        ?? r12;
        if (view == null || !(view.getParent() instanceof ViewGroup)) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (!(viewGroup.getParent() instanceof k9b) || (stickersSet = (k9bVar = (k9b) viewGroup.getParent()).getStickersSet()) == null || stickersSet.set == null) {
            return;
        }
        int i = 0;
        if (k9bVar.E != view) {
            if (k9bVar.F == view) {
                iw6.d0(this.currentAccount).i2(getParentActivity(), stickersSet, 0, this, false, true);
                return;
            } else {
                if (k9bVar.G == view) {
                    showDialog(new dq8((org.telegram.ui.ActionBar.e) this, 11, false));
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
        iw6.d0(this.currentAccount).i2(getParentActivity(), r12 == 0 ? stickersSet : r12, 2, this, false, false);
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
            zja B0 = zja.B0(this.fragmentView.getContext(), null, sb2, false, sb2);
            B0.j2 = new yt8(this, (byte) 20);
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
                        alertDialog$Builder.a.S = qf6.a0(null, null, 2131751451, qf6.G(size3, "StickerSets", new Object[0]));
                        alertDialog$Builder.a.U = qf6.a0(null, null, 2131751450, Integer.valueOf(size3));
                        M0 = qf6.M0(2131751555, null);
                    } else {
                        alertDialog$Builder.a.S = qf6.a0(null, null, 2131754127, qf6.G(size3, "StickerSets", new Object[0]));
                        alertDialog$Builder.a.U = qf6.a0(null, null, 2131754126, Integer.valueOf(size3));
                        M0 = qf6.M0(2131754157, null);
                    }
                    alertDialog$Builder.j(M0, new kf(this, arrayList, i, (byte) 17));
                    alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                    qd qdVar = alertDialog$Builder.a;
                    showDialog(qdVar);
                    if (i != 1 || (textView = (TextView) qdVar.c(-1)) == null) {
                        return;
                    }
                    uub.X(textView, wtb.q7, null);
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
                        iw6.d0(this.currentAccount).i2(getParentActivity(), tL_messages_stickerSet3, !tL_messages_stickerSet3.set.archived ? 1 : 2, stickersActivity, true, true);
                    } else {
                        stickersActivity = this;
                        if (i == 1) {
                            iw6.d0(stickersActivity.currentAccount).i2(stickersActivity.getParentActivity(), tL_messages_stickerSet3, 0, stickersActivity, true, true);
                        } else if (i == 2) {
                            try {
                                Intent intent = new Intent("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", stickersActivity.h0(tL_messages_stickerSet3));
                                stickersActivity.getParentActivity().startActivityForResult(Intent.createChooser(intent, qf6.M0(2131744486, null)), 500);
                            } catch (Exception e) {
                                ve4.g(e, true);
                            }
                        } else if (i == 3) {
                            try {
                                ((ClipboardManager) org.telegram.messenger.a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity.h0(tL_messages_stickerSet3)));
                                c41.j(stickersActivity).j();
                            } catch (Exception e2) {
                                ve4.g(e2, true);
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
        iw6 d0 = iw6.d0(this.currentAccount);
        byte b = this.s;
        d0.D(b);
        if (b == 0) {
            iw6.d0(this.currentAccount).z();
            iw6.d0(this.currentAccount).D(1);
            iw6.d0(this.currentAccount).D(5);
        } else if (b == 6) {
            iw6.d0(this.currentAccount).y();
            es7.f(this.currentAccount).b(this, es7.A0);
        }
        es7.f(this.currentAccount).b(this, es7.x0);
        es7.f(this.currentAccount).b(this, es7.Z0);
        es7.f(this.currentAccount).b(this, es7.z0);
        es7.f(this.currentAccount).b(this, es7.i5);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.s == 6) {
            es7.f(this.currentAccount).n(this, es7.A0);
        }
        es7.f(this.currentAccount).n(this, es7.x0);
        es7.f(this.currentAccount).n(this, es7.Z0);
        es7.f(this.currentAccount).n(this, es7.z0);
        es7.f(this.currentAccount).n(this, es7.i5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        qfc qfcVar = this.a;
        if (qfcVar != null) {
            qfcVar.g3.O(true);
        }
    }

    public final void p0() {
        if (this.r) {
            this.r = false;
            iw6 d0 = iw6.d0(this.currentAccount);
            long[] jArr = d0.Y;
            ArrayList[] arrayListArr = d0.H;
            byte b = this.s;
            jArr[b] = iw6.s(arrayListArr[b]);
            this.n++;
            TLRPC.TL_messages_reorderStickerSets tL_messages_reorderStickerSets = new TLRPC.TL_messages_reorderStickerSets();
            tL_messages_reorderStickerSets.masks = b == 1;
            tL_messages_reorderStickerSets.emojis = b == 5;
            int i = 0;
            while (i < this.d.size()) {
                i = t5f.c(i, 1, ((TLRPC.TL_messages_stickerSet) this.d.get(i)).set.id, tL_messages_reorderStickerSets.order);
            }
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_reorderStickerSets, new iv9(this, (byte) 6));
            es7.f(this.currentAccount).k(es7.x0, Integer.valueOf(b), Boolean.TRUE);
            if (mka.V) {
                mka.N();
                c41.b0(this).I(R.raw.filter_reorder, qf6.M0(2131751294, null), qf6.M0(2131751293, null)).j();
                this.a.g3.O(true);
            }
        }
    }

    public final void q0(View view) {
        if (view instanceof osb) {
            osb osbVar = (osb) view;
            String S = iw6.d0(this.currentAccount).S();
            if (S != null) {
                if (S.startsWith("animated_")) {
                    try {
                        em m = em.m(this.currentAccount, Long.parseLong(S.substring(9)), null, 2);
                        m.b(osbVar.getValueBackupImageView());
                        osbVar.getValueBackupImageView().setImageDrawable(m);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) iw6.d0(this.currentAccount).r.get(S);
                if (tL_availableReaction != null) {
                    osbVar.getValueBackupImageView().getImageReceiver().d0(er5.b(tL_availableReaction.center_icon), "100_100_lastreactframe", nr3.d(tL_availableReaction.static_icon.thumbs, wtb.a7, 1.0f, false), "webp", tL_availableReaction, 1);
                }
            }
        }
    }

    public final void r0(k9b k9bVar) {
        TLRPC.TL_messages_stickerSet stickersSet = k9bVar.getStickersSet();
        if (stickersSet == null) {
            return;
        }
        Long valueOf = Long.valueOf(stickersSet.set.id);
        HashSet hashSet = this.x;
        if (hashSet.contains(valueOf)) {
            hashSet.remove(Long.valueOf(stickersSet.set.id));
            k9bVar.b(false, true);
        } else {
            hashSet.add(Long.valueOf(stickersSet.set.id));
            k9bVar.b(true, true);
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
            Object obj2 = ((cec) obj).H;
            if (obj2 instanceof TLRPC.TL_messages_stickerSet) {
                arrayList2.add((TLRPC.TL_messages_stickerSet) obj2);
            }
        }
        this.d = arrayList2;
        this.r = true;
        Collections.sort(iw6.d0(this.currentAccount).t0(this.s), new i01(this, (byte) 9));
        s9b s9bVar = this.y;
        pl.r(s9bVar);
        pl.f3(s9bVar, 1000L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
