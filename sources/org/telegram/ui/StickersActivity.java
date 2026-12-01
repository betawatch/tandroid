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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public class StickersActivity extends org.telegram.ui.ActionBar.e implements jr7 {
    public tec a;
    private int archivedRow;
    public rg2 b;
    public rac c;
    public ArrayList d;
    private int dynamicPackOrder;
    public ArrayList e;
    public final ArrayList f;
    private int featuredRow;
    public rqa h;
    private int largeEmojiRow;
    public int n;
    public boolean r;
    public final byte s;
    private int suggestRow;
    public ArrayList w;
    public final HashSet x;
    public final y8b y;

    /* JADX WARN: Multi-variable type inference failed */
    public StickersActivity(int i, ArrayList arrayList) {
        super(null);
        this.f = new ArrayList();
        this.x = new HashSet();
        this.y = new y8b(this, (byte) 0);
        this.s = i;
        this.w = arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ctb.Li));
        hashSet.add(Integer.valueOf(ctb.Mi));
        hashSet.add(Integer.valueOf(ctb.z6));
        hashSet.add(Integer.valueOf(ctb.G6));
        hashSet.add(Integer.valueOf(ctb.I6));
        hashSet.add(Integer.valueOf(ctb.J6));
        hashSet.add(Integer.valueOf(ctb.B6));
        hashSet.add(Integer.valueOf(ctb.d7));
        hashSet.add(Integer.valueOf(ctb.i6));
        hashSet.add(Integer.valueOf(ctb.z8));
        hashSet.add(Integer.valueOf(ctb.y8));
        hashSet.add(Integer.valueOf(ctb.t8));
        hashSet.add(Integer.valueOf(ctb.A8));
        hashSet.add(Integer.valueOf(ctb.v8));
        hashSet.add(Integer.valueOf(ctb.s8));
    }

    public final CharSequence b0(String str) {
        int indexOf = str.indexOf("@stickers");
        if (indexOf != -1) {
            try {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                spannableStringBuilder.setSpan(new ui((Object) this, (byte) 3), indexOf, indexOf + 9, 18);
                return spannableStringBuilder;
            } catch (Exception e) {
                ae4.g(e, true);
            }
        }
        return str;
    }

    public final void c0() {
        HashSet hashSet = this.x;
        int size = hashSet.size();
        boolean N = this.simpleActionBar.N();
        int i = 0;
        if (size <= 0) {
            if (N) {
                this.simpleActionBar.M();
                this.a.F1(false);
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
        this.simpleActionBar.Z(size, N);
        if (N) {
            return;
        }
        this.simpleActionBar.g0();
        this.a.F1(true);
        if (vja.Q || this.s == 5) {
            return;
        }
        vja.Q = true;
        SharedPreferences.Editor edit = fg7.e1().edit();
        edit.putBoolean("stickersReorderingHintUsed", vja.Q);
        edit.apply();
        h31.g(this, new nf9(getParentActivity(), ve6.M0(2131744499, null)), 3250).j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        ArrayList arrayList;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new qd0(false));
        byte b = this.s;
        if (b == 0) {
            this.simpleActionBar.setTitle(ve6.M0(2131744506, null));
        } else if (b == 1) {
            this.simpleActionBar.setTitle(ve6.M0(2131748425, null));
        } else if (b == 5) {
            this.simpleActionBar.setTitle(ve6.M0(2131751153, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ls8(this, (byte) 17));
        qqa A = this.simpleActionBar.A();
        A.b(2, R.drawable.msg_share, null, null, gl.M(54.0f), null);
        A.b(0, R.drawable.msg_archive, null, null, gl.M(54.0f), null);
        this.h = A.b(1, R.drawable.msg_delete, null, null, gl.M(54.0f), null);
        if (b != 5 || (arrayList = this.w) == null) {
            this.d = new ArrayList(fg7.s1(this.currentAccount).w0(ov6.d0(this.currentAccount).t0(b)));
        } else {
            this.d = arrayList;
        }
        this.e = f0();
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        final byte b2 = 0;
        tec tecVar = new tec(this, new lhc(this) { // from class: a9b
            public final /* synthetic */ StickersActivity b;

            {
                this.b = this;
            }

            @Override // lhc
            public final void a(Object obj, Object obj2) {
                byte b3 = b2;
                StickersActivity stickersActivity = this.b;
                switch (b3) {
                    case 0:
                        stickersActivity.e0((ArrayList) obj, (oec) obj2);
                        break;
                    default:
                        ((Integer) obj).getClass();
                        stickersActivity.r0((ArrayList) obj2);
                        break;
                }
            }
        }, new b9b(this), new b9b(this));
        this.a = tecVar;
        tecVar.x1();
        this.a.setFocusable(true);
        this.a.setSectionsDrawBackground(true);
        this.a.setTag(7);
        final byte b3 = 1;
        this.a.K1(new lhc(this) { // from class: a9b
            public final /* synthetic */ StickersActivity b;

            {
                this.b = this;
            }

            @Override // lhc
            public final void a(Object obj, Object obj2) {
                byte b32 = b3;
                StickersActivity stickersActivity = this.b;
                switch (b32) {
                    case 0:
                        stickersActivity.e0((ArrayList) obj, (oec) obj2);
                        break;
                    default:
                        ((Integer) obj).getClass();
                        stickersActivity.r0((ArrayList) obj2);
                        break;
                }
            }
        }, false);
        rg2 rg2Var = new rg2((byte) 6, this, null == true ? 1 : 0);
        this.b = rg2Var;
        rg2Var.i1(1);
        this.a.setLayoutManager(this.b);
        frameLayout.addView(this.a, uxe.c(-1.0f, -1));
        return this.fragmentView;
    }

    public final void d0() {
        this.x.clear();
        this.a.g3.O(true);
        c0();
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = nr7.x0;
        byte b = this.s;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == b) {
                this.f.clear();
            }
            this.a.g3.O(true);
        } else if (i == nr7.z0 || i == nr7.A0) {
            this.a.g3.O(true);
        } else if (i == nr7.Z0 && ((Integer) objArr[0]).intValue() == b) {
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
    public final void e0(ArrayList arrayList, oec oecVar) {
        ArrayList arrayList2;
        ArrayList arrayList3;
        final byte b;
        int i;
        boolean z;
        byte b2;
        int size;
        int i2;
        int i3;
        ov6 d0 = ov6.d0(this.currentAccount);
        tec tecVar = this.a;
        byte b3 = this.s;
        if (tecVar == null || (!tecVar.k3 && !this.r && this.n <= 0)) {
            if (b3 == 5) {
                ArrayList arrayList4 = new ArrayList(fg7.s1(this.currentAccount).w0(d0.t0(b3)));
                this.w = arrayList4;
                this.d = arrayList4;
            } else {
                this.d = new ArrayList(fg7.s1(this.currentAccount).w0(d0.t0(b3)));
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
            arrayList.add(fdc.d(1, R.drawable.msg2_trending, ve6.M0(2131750790, null), size3 > 0 ? ve6.E(size3, ',') : ""));
            if (i5 > 0) {
                this.archivedRow = arrayList.size();
                if (b3 == 0) {
                    arrayList.add(fdc.d(2, R.drawable.msg2_archived_stickers, ve6.M0(2131754113, null), ve6.E(i5, ',')));
                } else {
                    b3 = b3;
                    arrayList.add(fdc.f(ve6.M0(b3 == 5 ? 2131754119 : 2131754118, null), ve6.E(i5, ','), 2));
                    arrayList.size();
                    String M0 = ve6.M0(2131751153, null);
                    String E = size4 > 0 ? ve6.E(size4, ',') : "";
                    fdc fdcVar = new fdc(43);
                    fdcVar.d = 3;
                    fdcVar.k = R.drawable.msg2_smile_status;
                    fdcVar.m = M0;
                    fdcVar.n = E;
                    arrayList.add(fdcVar);
                }
            }
            b3 = b3;
            arrayList.size();
            String M02 = ve6.M0(2131751153, null);
            if (size4 > 0) {
            }
            fdc fdcVar2 = new fdc(43);
            fdcVar2.d = 3;
            fdcVar2.k = R.drawable.msg2_smile_status;
            fdcVar2.m = M02;
            fdcVar2.n = E;
            arrayList.add(fdcVar2);
        } else if (i5 > 0) {
            this.archivedRow = arrayList.size();
            if (b3 == 0) {
                arrayList.add(fdc.d(2, R.drawable.msg2_archived_stickers, ve6.M0(2131754113, null), ve6.E(i5, ',')));
            } else {
                arrayList.add(fdc.f(ve6.M0(b3 == 5 ? 2131754119 : 2131754118, null), ve6.E(i5, ','), 2));
            }
            if (b3 == 1) {
                arrayList.add(fdc.D(ve6.M0(2131754114, null)));
            }
        }
        if (b3 == 0) {
            arrayList.size();
            String M03 = ve6.M0(2131751307, null);
            fdc fdcVar3 = new fdc(43);
            fdcVar3.d = 4;
            fdcVar3.k = R.drawable.msg2_reactions2;
            fdcVar3.m = M03;
            fdcVar3.G = new km9(this, (byte) 13);
            arrayList.add(fdcVar3);
            arrayList.add(fdc.D(b0(ve6.M0(b3 == 5 ? 2131751142 : 2131744515, null))));
            arrayList.add(fdc.v(ve6.M0(2131744496, null)));
            this.suggestRow = arrayList.size();
            String M04 = ve6.M0(2131744047, null);
            int i6 = vja.D;
            String M05 = i6 != 0 ? i6 != 1 ? ve6.M0(2131744044, null) : ve6.M0(2131744045, null) : ve6.M0(2131744046, null);
            fdc fdcVar4 = new fdc(43);
            fdcVar4.d = 5;
            fdcVar4.m = M04;
            fdcVar4.n = M05;
            arrayList.add(fdcVar4);
            this.largeEmojiRow = arrayList.size();
            fdc i7 = fdc.i(6, ve6.M0(2131748780, null));
            i7.M(vja.P0);
            arrayList.add(i7);
            this.dynamicPackOrder = arrayList.size();
            fdc i8 = fdc.i(7, ve6.M0(2131751296, null));
            i8.M(vja.W);
            arrayList.add(i8);
            arrayList.add(fdc.D(ve6.M0(2131751295, null)));
        }
        if (b3 == 5) {
            fdc i9 = fdc.i(9, ve6.M0(2131744061, null));
            i9.M(vja.E);
            arrayList.add(i9);
            arrayList.add(fdc.D(ve6.M0(2131744060, null)));
        }
        if (this.d.size() > 0) {
            oecVar.V();
            if (b3 != 5) {
                i3 = (!this.e.isEmpty() && b3 == 0) ? 2131752075 : 2131752076;
                oecVar.M();
                ArrayList arrayList5 = this.d;
                size = arrayList5.size();
                i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList5.get(i2);
                    i2++;
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                    int i10 = p8b.b;
                    fdc L = fdc.L(p8b.class);
                    L.H = tL_messages_stickerSet;
                    final byte b5 = 0;
                    L.E = new View.OnClickListener(this) { // from class: x8b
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
                                    if (view != null && (view.getParent() instanceof q8b)) {
                                        q8b q8bVar = (q8b) view.getParent();
                                        final TLRPC.TL_messages_stickerSet stickersSet = q8bVar.getStickersSet();
                                        ix5 K = ix5.K(stickersActivity, q8bVar);
                                        final byte b7 = 0;
                                        K.b(R.drawable.msg_archive, ve6.M0(2131744507, null), new Runnable() { // from class: z8b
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
                                                            p31.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            ae4.g(e, true);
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
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, ve6.M0(2131744495, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            ae4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.h0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, false);
                                        final byte b8 = 1;
                                        K.l(R.drawable.msg_link, ve6.M0(2131744512, null), new Runnable() { // from class: z8b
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
                                                            p31.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            ae4.g(e, true);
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
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, ve6.M0(2131744495, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            ae4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.h0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        K.b(R.drawable.msg_reorder, ve6.M0(2131744500, null), new y1b(stickersActivity, q8bVar, (byte) 6), false);
                                        final byte b9 = 2;
                                        K.l(R.drawable.msg_share, ve6.M0(2131744495, null), new Runnable() { // from class: z8b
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
                                                            p31.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            ae4.g(e, true);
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
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, ve6.M0(2131744495, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            ae4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.h0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        final byte b10 = 3;
                                        K.m(R.drawable.msg_delete, new Runnable() { // from class: z8b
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
                                                            p31.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            ae4.g(e, true);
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
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, ve6.M0(2131744495, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            ae4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.h0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, ve6.M0(2131744504, null), !stickersSet.set.official, true);
                                        K.d0 = nr7.T2;
                                        K.c0();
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
                    L.F = new View.OnClickListener(this) { // from class: x8b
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
                                    if (view != null && (view.getParent() instanceof q8b)) {
                                        q8b q8bVar = (q8b) view.getParent();
                                        final TLRPC.TL_messages_stickerSet stickersSet = q8bVar.getStickersSet();
                                        ix5 K = ix5.K(stickersActivity, q8bVar);
                                        final byte b7 = 0;
                                        K.b(R.drawable.msg_archive, ve6.M0(2131744507, null), new Runnable() { // from class: z8b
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
                                                            p31.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            ae4.g(e, true);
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
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, ve6.M0(2131744495, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            ae4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.h0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, false);
                                        final byte b8 = 1;
                                        K.l(R.drawable.msg_link, ve6.M0(2131744512, null), new Runnable() { // from class: z8b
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
                                                            p31.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            ae4.g(e, true);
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
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, ve6.M0(2131744495, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            ae4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.h0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        K.b(R.drawable.msg_reorder, ve6.M0(2131744500, null), new y1b(stickersActivity, q8bVar, (byte) 6), false);
                                        final byte b9 = 2;
                                        K.l(R.drawable.msg_share, ve6.M0(2131744495, null), new Runnable() { // from class: z8b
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
                                                            p31.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            ae4.g(e, true);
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
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, ve6.M0(2131744495, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            ae4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.h0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        final byte b10 = 3;
                                        K.m(R.drawable.msg_delete, new Runnable() { // from class: z8b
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
                                                            p31.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            ae4.g(e, true);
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
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, ve6.M0(2131744495, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            ae4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.h0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, ve6.M0(2131744504, null), !stickersSet.set.official, true);
                                        K.d0 = nr7.T2;
                                        K.c0();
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
                    L.M(this.x.contains(Long.valueOf(tL_messages_stickerSet.set.id)));
                    arrayList.add(L);
                    arrayList5 = arrayList5;
                }
                oecVar.L();
                oecVar.U();
                if (b3 != 1) {
                    arrayList.add(fdc.D(ve6.M0(2131748419, null)));
                } else if (b3 != 5) {
                    arrayList.add(fdc.D(null));
                }
            }
            pp1.o(i3, null, arrayList);
            oecVar.M();
            ArrayList arrayList52 = this.d;
            size = arrayList52.size();
            i2 = 0;
            while (i2 < size) {
            }
            oecVar.L();
            oecVar.U();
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
                    arrayList.add(fdc.D(null));
                }
                pp1.o(2131750792, null, arrayList);
                ArrayList arrayList6 = this.e;
                int size5 = arrayList6.size();
                while (i < size5) {
                    Object obj2 = arrayList6.get(i);
                    i++;
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) obj2;
                    int i11 = ja4.b;
                    fdc L2 = fdc.L(ja4.class);
                    L2.H = stickerSetCovered;
                    L2.E = new View.OnClickListener(this) { // from class: x8b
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
                                    if (view != null && (view.getParent() instanceof q8b)) {
                                        q8b q8bVar = (q8b) view.getParent();
                                        final TLRPC.TL_messages_stickerSet stickersSet = q8bVar.getStickersSet();
                                        ix5 K = ix5.K(stickersActivity, q8bVar);
                                        final byte b7 = 0;
                                        K.b(R.drawable.msg_archive, ve6.M0(2131744507, null), new Runnable() { // from class: z8b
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
                                                            p31.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            ae4.g(e, true);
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
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, ve6.M0(2131744495, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            ae4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.h0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, false);
                                        final byte b8 = 1;
                                        K.l(R.drawable.msg_link, ve6.M0(2131744512, null), new Runnable() { // from class: z8b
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
                                                            p31.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            ae4.g(e, true);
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
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, ve6.M0(2131744495, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            ae4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.h0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        K.b(R.drawable.msg_reorder, ve6.M0(2131744500, null), new y1b(stickersActivity, q8bVar, (byte) 6), false);
                                        final byte b9 = 2;
                                        K.l(R.drawable.msg_share, ve6.M0(2131744495, null), new Runnable() { // from class: z8b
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
                                                            p31.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            ae4.g(e, true);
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
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, ve6.M0(2131744495, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            ae4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.h0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        final byte b10 = 3;
                                        K.m(R.drawable.msg_delete, new Runnable() { // from class: z8b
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
                                                            p31.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            ae4.g(e, true);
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
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, ve6.M0(2131744495, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            ae4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.h0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, ve6.M0(2131744504, null), !stickersSet.set.official, true);
                                        K.d0 = nr7.T2;
                                        K.c0();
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
                    L2.u = arrayList3.contains(Long.valueOf(stickerSetCovered.set.id));
                    arrayList.add(L2);
                    b4 = 2;
                }
                if (z) {
                    fdc c = fdc.c(8, R.drawable.msg2_trending, ve6.M0(2131745058, null));
                    c.r = true;
                    arrayList.add(c);
                }
            }
            b2 = 5;
        } else {
            b2 = 5;
        }
        if (b3 == b2) {
            arrayList.add(fdc.D(b0(ve6.M0(b3 == b2 ? 2131751142 : 2131744515, null))));
        }
    }

    public final ArrayList f0() {
        ov6 d0 = ov6.d0(this.currentAccount);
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
        sb.append(fg7.s1(this.currentAccount).N2);
        sb.append("/");
        return String.format(locale, m00.k(sb, tL_messages_stickerSet.set.emojis ? "addemoji" : "addstickers", "/%s"), tL_messages_stickerSet.set.short_name);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final tb9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        int i = ctb.d6;
        arrayList.add(new cub(this.a, 16, new Class[]{q8b.class, trb.class, zpb.class}, (Paint) null, (Drawable[]) null, (bub) null, i));
        arrayList.add(new cub(this.a, 0, new Class[]{zpb.class}, new String[]{"checkBox"}, (Drawable[]) null, (bub) null, ctb.M6));
        arrayList.add(new cub(this.a, 0, new Class[]{zpb.class}, new String[]{"checkBox"}, (Drawable[]) null, (bub) null, ctb.N6));
        arrayList.add(new cub(this.a, TLObject.FLAG_13, new Class[]{q8b.class}, new String[]{"checkBox"}, (Drawable[]) null, (bub) null, i));
        arrayList.add(new cub(this.a, TLObject.FLAG_14, new Class[]{q8b.class}, new String[]{"checkBox"}, (Drawable[]) null, (bub) null, ctb.k7));
        rac racVar = this.c;
        if (racVar != null) {
            arrayList.addAll(racVar.P());
        }
        return arrayList;
    }

    public final /* synthetic */ void h0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        ov6.d0(this.currentAccount).i2(getParentActivity(), tL_messages_stickerSet, 0, this, true, true);
    }

    public final /* synthetic */ void i0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        ov6.d0(this.currentAccount).i2(getParentActivity(), tL_messages_stickerSet, !tL_messages_stickerSet.set.archived ? 1 : 2, this, true, true);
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
        final ov6 d0 = ov6.d0(this.currentAccount);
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
        long s = ov6.s(arrayListArr3[b]);
        jArr[b] = s;
        d0.N1(b, d0.Z[b], s, arrayListArr3[b]);
        nr7 notificationCenter = d0.getNotificationCenter();
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(b);
        objArr[z ? 1 : 0] = Boolean.TRUE;
        notificationCenter.k(nr7.x0, objArr);
        TLRPC.TL_messages_toggleStickerSets tL_messages_toggleStickerSets = new TLRPC.TL_messages_toggleStickerSets();
        tL_messages_toggleStickerSets.stickersets = arrayList2;
        if (i8 == 0) {
            tL_messages_toggleStickerSets.uninstall = z;
        } else if (i8 == z) {
            tL_messages_toggleStickerSets.archive = z;
        }
        d0.getConnectionsManager().sendRequest(tL_messages_toggleStickerSets, new RequestDelegate() { // from class: ot6
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                final ov6 ov6Var = ov6.this;
                boolean z2 = i8;
                final StickersActivity stickersActivity = this;
                final byte b3 = b;
                final int i9 = z2 ? 1 : 0;
                gl.d3(new Runnable() { // from class: hu6
                    @Override // java.lang.Runnable
                    public final void run() {
                        ov6 ov6Var2 = ov6.this;
                        boolean z3 = i9;
                        byte b4 = b3;
                        if (!z3) {
                            ov6Var2.c1(b4, false, true);
                            return;
                        }
                        TLObject tLObject2 = tLObject;
                        if (tLObject2 instanceof TLRPC.TL_messages_stickerSetInstallResultArchive) {
                            ov6Var2.D1(stickersActivity, true, b4, (TLRPC.TL_messages_stickerSetInstallResultArchive) tLObject2);
                        }
                        ov6Var2.d1(b4, false, false, true, null);
                    }
                });
            }
        });
    }

    public final void k0(fdc fdcVar, View view) {
        Object obj = fdcVar.H;
        if (obj instanceof TLRPC.TL_messages_stickerSet) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
            if (!this.x.isEmpty()) {
                q0((q8b) view);
                return;
            }
            ArrayList<TLRPC.Document> arrayList = tL_messages_stickerSet.documents;
            if (arrayList == null || arrayList.isEmpty()) {
                return;
            }
            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
            if (stickerSet == null || !stickerSet.emojis) {
                showDialog(new t9b(getParentActivity(), this, null, tL_messages_stickerSet, null, null));
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
            TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet.set;
            tL_inputStickerSetID.id = stickerSet2.id;
            tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
            arrayList2.add(tL_inputStickerSetID);
            showDialog(new uz3(this, getParentActivity(), getResourceProvider(), arrayList2));
        }
        boolean z = obj instanceof TLRPC.StickerSetCovered;
        byte b = this.s;
        if (z) {
            TLRPC.TL_inputStickerSetID tL_inputStickerSetID2 = new TLRPC.TL_inputStickerSetID();
            TLRPC.StickerSet stickerSet3 = ((TLRPC.StickerSetCovered) obj).set;
            tL_inputStickerSetID2.id = stickerSet3.id;
            tL_inputStickerSetID2.access_hash = stickerSet3.access_hash;
            if (b != 5) {
                showDialog(new t9b(getParentActivity(), this, tL_inputStickerSetID2, null, null, null));
                return;
            }
            ArrayList arrayList3 = new ArrayList(1);
            arrayList3.add(tL_inputStickerSetID2);
            showDialog(new uz3(this, getParentActivity(), getResourceProvider(), arrayList3));
            return;
        }
        byte b2 = 10;
        switch (fdcVar.d) {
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
                    ov6.d0(this.currentAccount).f1(true, true);
                    showDialog(new uz3(this, getParentActivity(), getResourceProvider(), arrayList4));
                    break;
                } else {
                    rac racVar = new rac(getParentActivity(), this, new fbc(getParentActivity(), new c9b(this), new TLRPC.StickerSetCovered[10], new LongSparseArray(), new LongSparseArray(), null, null), null);
                    this.c = racVar;
                    racVar.show();
                    break;
                }
                break;
            case 2:
                presentFragment(new gs(b));
                break;
            case 3:
                presentFragment(new StickersActivity(5, null));
                break;
            case 4:
                presentFragment(new d99());
                break;
            case 5:
                ix5 K = ix5.K(this, view);
                K.h(new uc(view, (byte) 8), ve6.M0(2131744046, null), vja.D == 0);
                K.h(new uc(view, (byte) 9), ve6.M0(2131744045, null), vja.D == 1);
                K.h(new uc(view, b2), ve6.M0(2131744044, null), vja.D == 2);
                K.c0();
                break;
            case 6:
                vja.P0 = !vja.P0;
                SharedPreferences.Editor edit = fg7.e1().edit();
                edit.putBoolean("allowBigEmoji", vja.P0);
                edit.apply();
                ((zpb) view).setChecked(vja.P0);
                break;
            case 7:
                vja.N();
                ((zpb) view).setChecked(vja.W);
                break;
            case 9:
                vja.E = !vja.E;
                SharedPreferences.Editor edit2 = fg7.e1().edit();
                edit2.putBoolean("suggestAnimatedEmoji", vja.E);
                edit2.apply();
                ((zpb) view).setChecked(vja.E);
                break;
        }
    }

    public final void l0(View view) {
        ka4 ka4Var = (ka4) view.getParent();
        TLRPC.StickerSetCovered stickerSet = ka4Var.getStickerSet();
        Long valueOf = Long.valueOf(stickerSet.set.id);
        ArrayList arrayList = this.f;
        if (arrayList.contains(valueOf)) {
            return;
        }
        arrayList.add(Long.valueOf(stickerSet.set.id));
        ka4Var.f.a(true, true);
        boolean z = ka4Var.w;
        int i = this.currentAccount;
        if (z) {
            ov6.d0(i).i2(getParentActivity(), stickerSet, 0, this, false, false);
        } else {
            ov6.d0(i).i2(getParentActivity(), stickerSet, 2, this, false, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6, types: [org.telegram.tgnet.TLRPC$StickerSetCovered] */
    /* JADX WARN: Type inference failed for: r12v9 */
    public final void m0(View view) {
        q8b q8bVar;
        TLRPC.TL_messages_stickerSet stickersSet;
        ?? r12;
        if (view == null || !(view.getParent() instanceof ViewGroup)) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (!(viewGroup.getParent() instanceof q8b) || (stickersSet = (q8bVar = (q8b) viewGroup.getParent()).getStickersSet()) == null || stickersSet.set == null) {
            return;
        }
        int i = 0;
        if (q8bVar.E != view) {
            if (q8bVar.F == view) {
                ov6.d0(this.currentAccount).i2(getParentActivity(), stickersSet, 0, this, false, true);
                return;
            } else {
                if (q8bVar.G == view) {
                    showDialog(new np8((org.telegram.ui.ActionBar.e) this, 11, false));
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
        ov6.d0(this.currentAccount).i2(getParentActivity(), r12 == 0 ? stickersSet : r12, 2, this, false, false);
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
            ija B0 = ija.B0(this.fragmentView.getContext(), null, sb2, false, sb2);
            B0.j2 = new ic9(this, (byte) 15);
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
                        alertDialog$Builder.a.S = ve6.a0(null, null, 2131751451, ve6.G(size3, "StickerSets", new Object[0]));
                        alertDialog$Builder.a.U = ve6.a0(null, null, 2131751450, Integer.valueOf(size3));
                        M0 = ve6.M0(2131751555, null);
                    } else {
                        alertDialog$Builder.a.S = ve6.a0(null, null, 2131754127, ve6.G(size3, "StickerSets", new Object[0]));
                        alertDialog$Builder.a.U = ve6.a0(null, null, 2131754126, Integer.valueOf(size3));
                        M0 = ve6.M0(2131754157, null);
                    }
                    alertDialog$Builder.j(M0, new af(this, arrayList, i, (byte) 17));
                    alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                    hd hdVar = alertDialog$Builder.a;
                    showDialog(hdVar);
                    if (i != 1 || (textView = (TextView) hdVar.c(-1)) == null) {
                        return;
                    }
                    aub.X(textView, ctb.q7, null);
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
                        ov6.d0(this.currentAccount).i2(getParentActivity(), tL_messages_stickerSet3, !tL_messages_stickerSet3.set.archived ? 1 : 2, stickersActivity, true, true);
                    } else {
                        stickersActivity = this;
                        if (i == 1) {
                            ov6.d0(stickersActivity.currentAccount).i2(stickersActivity.getParentActivity(), tL_messages_stickerSet3, 0, stickersActivity, true, true);
                        } else if (i == 2) {
                            try {
                                Intent intent = new Intent("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", stickersActivity.g0(tL_messages_stickerSet3));
                                stickersActivity.getParentActivity().startActivityForResult(Intent.createChooser(intent, ve6.M0(2131744495, null)), 500);
                            } catch (Exception e) {
                                ae4.g(e, true);
                            }
                        } else if (i == 3) {
                            try {
                                ((ClipboardManager) org.telegram.messenger.a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity.g0(tL_messages_stickerSet3)));
                                p31.j(stickersActivity).j();
                            } catch (Exception e2) {
                                ae4.g(e2, true);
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
            ov6 d0 = ov6.d0(this.currentAccount);
            long[] jArr = d0.Y;
            ArrayList[] arrayListArr = d0.H;
            byte b = this.s;
            jArr[b] = ov6.s(arrayListArr[b]);
            this.n++;
            TLRPC.TL_messages_reorderStickerSets tL_messages_reorderStickerSets = new TLRPC.TL_messages_reorderStickerSets();
            tL_messages_reorderStickerSets.masks = b == 1;
            tL_messages_reorderStickerSets.emojis = b == 5;
            int i = 0;
            while (i < this.d.size()) {
                i = tte.c(i, 1, ((TLRPC.TL_messages_stickerSet) this.d.get(i)).set.id, tL_messages_reorderStickerSets.order);
            }
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_reorderStickerSets, new ru9(this, (byte) 6));
            nr7.f(this.currentAccount).k(nr7.x0, Integer.valueOf(b), Boolean.TRUE);
            if (vja.W) {
                vja.N();
                p31.b0(this).I(R.raw.filter_reorder, ve6.M0(2131751294, null), ve6.M0(2131751293, null)).j();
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
        ov6 d0 = ov6.d0(this.currentAccount);
        byte b = this.s;
        d0.D(b);
        if (b == 0) {
            ov6.d0(this.currentAccount).z();
            ov6.d0(this.currentAccount).D(1);
            ov6.d0(this.currentAccount).D(5);
        } else if (b == 6) {
            ov6.d0(this.currentAccount).y();
            nr7.f(this.currentAccount).b(this, nr7.A0);
        }
        nr7.f(this.currentAccount).b(this, nr7.x0);
        nr7.f(this.currentAccount).b(this, nr7.Z0);
        nr7.f(this.currentAccount).b(this, nr7.z0);
        nr7.f(this.currentAccount).b(this, nr7.i5);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.s == 6) {
            nr7.f(this.currentAccount).n(this, nr7.A0);
        }
        nr7.f(this.currentAccount).n(this, nr7.x0);
        nr7.f(this.currentAccount).n(this, nr7.Z0);
        nr7.f(this.currentAccount).n(this, nr7.z0);
        nr7.f(this.currentAccount).n(this, nr7.i5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        tec tecVar = this.a;
        if (tecVar != null) {
            tecVar.g3.O(true);
        }
    }

    public final void p0(View view) {
        if (view instanceof trb) {
            trb trbVar = (trb) view;
            String S = ov6.d0(this.currentAccount).S();
            if (S != null) {
                if (S.startsWith("animated_")) {
                    try {
                        vl m = vl.m(this.currentAccount, Long.parseLong(S.substring(9)), null, 2);
                        m.b(trbVar.getValueBackupImageView());
                        trbVar.getValueBackupImageView().setImageDrawable(m);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) ov6.d0(this.currentAccount).r.get(S);
                if (tL_availableReaction != null) {
                    trbVar.getValueBackupImageView().getImageReceiver().d0(jq5.b(tL_availableReaction.center_icon), "100_100_lastreactframe", sq3.d(tL_availableReaction.static_icon.thumbs, ctb.a7, 1.0f, false), "webp", tL_availableReaction, 1);
                }
            }
        }
    }

    public final void q0(q8b q8bVar) {
        TLRPC.TL_messages_stickerSet stickersSet = q8bVar.getStickersSet();
        if (stickersSet == null) {
            return;
        }
        Long valueOf = Long.valueOf(stickersSet.set.id);
        HashSet hashSet = this.x;
        if (hashSet.contains(valueOf)) {
            hashSet.remove(Long.valueOf(stickersSet.set.id));
            q8bVar.b(false, true);
        } else {
            hashSet.add(Long.valueOf(stickersSet.set.id));
            q8bVar.b(true, true);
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
            Object obj2 = ((fdc) obj).H;
            if (obj2 instanceof TLRPC.TL_messages_stickerSet) {
                arrayList2.add((TLRPC.TL_messages_stickerSet) obj2);
            }
        }
        this.d = arrayList2;
        this.r = true;
        Collections.sort(ov6.d0(this.currentAccount).t0(this.s), new vz0(this, (byte) 8));
        y8b y8bVar = this.y;
        gl.r(y8bVar);
        gl.e3(y8bVar, 1000L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
