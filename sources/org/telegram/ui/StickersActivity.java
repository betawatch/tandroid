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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class StickersActivity extends org.telegram.ui.ActionBar.e implements m28 {
    public qce a;
    private int archivedRow;
    public tj2 b;
    public n8e c;
    public ArrayList d;
    private int dynamicPackOrder;
    public ArrayList e;
    public final ArrayList f;
    private int featuredRow;
    public v3b h;
    private int largeEmojiRow;
    public int n;
    public boolean r;
    public final byte s;
    private int suggestRow;
    public ArrayList w;
    public final HashSet x;
    public final imb y;

    /* JADX WARN: Multi-variable type inference failed */
    public StickersActivity(int i, ArrayList arrayList) {
        super(null);
        this.f = new ArrayList();
        this.x = new HashSet();
        this.y = new imb(this, (byte) 0);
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
            Object obj2 = ((zae) obj).H;
            if (obj2 instanceof TLRPC.TL_messages_stickerSet) {
                arrayList2.add((TLRPC.TL_messages_stickerSet) obj2);
            }
        }
        this.d = arrayList2;
        this.r = true;
        Collections.sort(c57.e0(this.currentAccount).u0(this.s), new b21(this, (byte) 10));
        imb imbVar = this.y;
        an.r(imbVar);
        an.i3(imbVar, 1000L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(fqd.Di));
        hashSet.add(Integer.valueOf(fqd.Ei));
        hashSet.add(Integer.valueOf(fqd.t6));
        hashSet.add(Integer.valueOf(fqd.A6));
        hashSet.add(Integer.valueOf(fqd.C6));
        hashSet.add(Integer.valueOf(fqd.D6));
        hashSet.add(Integer.valueOf(fqd.v6));
        hashSet.add(Integer.valueOf(fqd.X6));
        hashSet.add(Integer.valueOf(fqd.c6));
        hashSet.add(Integer.valueOf(fqd.t8));
        hashSet.add(Integer.valueOf(fqd.s8));
        hashSet.add(Integer.valueOf(fqd.n8));
        hashSet.add(Integer.valueOf(fqd.u8));
        hashSet.add(Integer.valueOf(fqd.p8));
        hashSet.add(Integer.valueOf(fqd.m8));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        ArrayList arrayList;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new yf0(false));
        byte b = this.s;
        if (b == 0) {
            this.simpleActionBar.setTitle(oo6.M0(2131744310, null));
        } else if (b == 1) {
            this.simpleActionBar.setTitle(oo6.M0(2131748318, null));
        } else if (b == 5) {
            this.simpleActionBar.setTitle(oo6.M0(2131751119, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new t39(this, (byte) 17));
        u3b B = this.simpleActionBar.B();
        B.b(2, R.drawable.msg_share, null, null, an.M(54.0f), null);
        B.b(0, R.drawable.msg_archive, null, null, an.M(54.0f), null);
        this.h = B.b(1, R.drawable.msg_delete, null, null, an.M(54.0f), null);
        if (b != 5 || (arrayList = this.w) == null) {
            this.d = new ArrayList(wp7.w1(this.currentAccount).x0(c57.e0(this.currentAccount).u0(b)));
        } else {
            this.d = arrayList;
        }
        this.e = o0();
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        final byte b2 = 0;
        qce qceVar = new qce(this, new xfe(this) { // from class: kmb
            public final /* synthetic */ StickersActivity b;

            {
                this.b = this;
            }

            @Override // xfe
            public final void a(Object obj, Object obj2) {
                byte b3 = b2;
                StickersActivity stickersActivity = this.b;
                switch (b3) {
                    case 0:
                        stickersActivity.n0((ArrayList) obj, (kce) obj2);
                        break;
                    default:
                        ((Integer) obj).getClass();
                        stickersActivity.A0((ArrayList) obj2);
                        break;
                }
            }
        }, new lmb(this), new lmb(this));
        this.a = qceVar;
        qceVar.z1();
        this.a.setFocusable(true);
        this.a.setSectionsDrawBackground(true);
        this.a.setTag(7);
        final byte b3 = 1;
        this.a.N1(new xfe(this) { // from class: kmb
            public final /* synthetic */ StickersActivity b;

            {
                this.b = this;
            }

            @Override // xfe
            public final void a(Object obj, Object obj2) {
                byte b32 = b3;
                StickersActivity stickersActivity = this.b;
                switch (b32) {
                    case 0:
                        stickersActivity.n0((ArrayList) obj, (kce) obj2);
                        break;
                    default:
                        ((Integer) obj).getClass();
                        stickersActivity.A0((ArrayList) obj2);
                        break;
                }
            }
        }, false);
        tj2 tj2Var = new tj2((byte) 6, this, null == true ? 1 : 0);
        this.b = tj2Var;
        tj2Var.i1(1);
        this.a.setLayoutManager(this.b);
        frameLayout.addView(this.a, hyg.c(-1.0f, -1));
        return this.fragmentView;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = q28.z0;
        byte b = this.s;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == b) {
                this.f.clear();
            }
            this.a.j3.O(true);
        } else if (i == q28.B0 || i == q28.C0) {
            this.a.j3.O(true);
        } else if (i == q28.b1 && ((Integer) objArr[0]).intValue() == b) {
            this.a.j3.O(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final pn9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        int i = fqd.X5;
        arrayList.add(new jrd(this.a, 16, new Class[]{amb.class, wod.class, cnd.class}, (Paint) null, (Drawable[]) null, (ird) null, i));
        arrayList.add(new jrd(this.a, 0, new Class[]{cnd.class}, new String[]{"checkBox"}, (Drawable[]) null, (ird) null, fqd.G6));
        arrayList.add(new jrd(this.a, 0, new Class[]{cnd.class}, new String[]{"checkBox"}, (Drawable[]) null, (ird) null, fqd.H6));
        arrayList.add(new jrd(this.a, TLObject.FLAG_13, new Class[]{amb.class}, new String[]{"checkBox"}, (Drawable[]) null, (ird) null, i));
        arrayList.add(new jrd(this.a, TLObject.FLAG_14, new Class[]{amb.class}, new String[]{"checkBox"}, (Drawable[]) null, (ird) null, fqd.e7));
        n8e n8eVar = this.c;
        if (n8eVar != null) {
            arrayList.addAll(n8eVar.N());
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
                spannableStringBuilder.setSpan(new pk((Object) this, (byte) 3), indexOf, indexOf + 9, 18);
                return spannableStringBuilder;
            } catch (Exception e) {
                lk4.g(e, true);
            }
        }
        return str;
    }

    public final void l0() {
        HashSet hashSet = this.x;
        int size = hashSet.size();
        boolean M = this.simpleActionBar.M();
        int i = 0;
        if (size <= 0) {
            if (M) {
                this.simpleActionBar.L();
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
        this.simpleActionBar.Z(size, M);
        if (M) {
            return;
        }
        this.simpleActionBar.h0();
        this.a.I1(true);
        if (pwa.P || this.s == 5) {
            return;
        }
        pwa.P = true;
        SharedPreferences.Editor edit = wp7.g1().edit();
        edit.putBoolean("stickersReorderingHintUsed", pwa.P);
        edit.apply();
        p51.g(this, new gr9(getParentActivity(), oo6.M0(2131744303, null)), 3250).j();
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
    public final void n0(ArrayList arrayList, kce kceVar) {
        ArrayList arrayList2;
        ArrayList arrayList3;
        final byte b;
        int i;
        boolean z;
        int size;
        int i2;
        int i3;
        c57 e0 = c57.e0(this.currentAccount);
        qce qceVar = this.a;
        byte b2 = this.s;
        if (qceVar == null || (!qceVar.n3 && !this.r && this.n <= 0)) {
            if (b2 == 5) {
                ArrayList arrayList4 = new ArrayList(wp7.w1(this.currentAccount).x0(e0.u0(b2)));
                this.w = arrayList4;
                this.d = arrayList4;
            } else {
                this.d = new ArrayList(wp7.w1(this.currentAccount).x0(e0.u0(b2)));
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
            arrayList.add(zae.C(1, R.drawable.msg2_trending, oo6.M0(2131750756, null), size3 > 0 ? oo6.E(size3, ',') : ""));
            if (i5 > 0) {
                this.archivedRow = arrayList.size();
                if (b2 == 0) {
                    arrayList.add(zae.C(2, R.drawable.msg2_archived_stickers, oo6.M0(2131754081, null), oo6.E(i5, ',')));
                } else {
                    b2 = b2;
                    arrayList.add(zae.f(oo6.M0(b2 == 5 ? 2131754087 : 2131754086, null), oo6.E(i5, ','), 2));
                    arrayList.size();
                    arrayList.add(zae.C(3, R.drawable.msg2_smile_status, oo6.M0(2131751119, null), size4 > 0 ? oo6.E(size4, ',') : ""));
                }
            }
            b2 = b2;
            arrayList.size();
            arrayList.add(zae.C(3, R.drawable.msg2_smile_status, oo6.M0(2131751119, null), size4 > 0 ? oo6.E(size4, ',') : ""));
        } else if (i5 > 0) {
            this.archivedRow = arrayList.size();
            if (b2 == 0) {
                arrayList.add(zae.C(2, R.drawable.msg2_archived_stickers, oo6.M0(2131754081, null), oo6.E(i5, ',')));
            } else {
                arrayList.add(zae.f(oo6.M0(b2 == 5 ? 2131754087 : 2131754086, null), oo6.E(i5, ','), 2));
            }
            if (b2 == 1) {
                arrayList.add(zae.E(oo6.M0(2131754082, null)));
            }
        }
        if (b2 == 0) {
            arrayList.size();
            String M0 = oo6.M0(2131751273, null);
            zae zaeVar = new zae(43);
            zaeVar.d = 4;
            zaeVar.k = R.drawable.msg2_reactions2;
            zaeVar.m = M0;
            zaeVar.G = new sw9(this, (byte) 17);
            arrayList.add(zaeVar);
            arrayList.add(zae.E(k0(oo6.M0(b2 == 5 ? 2131751108 : 2131744319, null))));
            arrayList.add(zae.v(oo6.M0(2131744300, null)));
            this.suggestRow = arrayList.size();
            String M02 = oo6.M0(2131743851, null);
            int i6 = pwa.C;
            String M03 = i6 != 0 ? i6 != 1 ? oo6.M0(2131743848, null) : oo6.M0(2131743849, null) : oo6.M0(2131743850, null);
            zae zaeVar2 = new zae(43);
            zaeVar2.d = 5;
            zaeVar2.m = M02;
            zaeVar2.n = M03;
            arrayList.add(zaeVar2);
            this.largeEmojiRow = arrayList.size();
            zae i7 = zae.i(6, oo6.M0(2131748673, null));
            i7.N(pwa.P0);
            arrayList.add(i7);
            this.dynamicPackOrder = arrayList.size();
            zae i8 = zae.i(7, oo6.M0(2131751262, null));
            i8.N(pwa.V);
            arrayList.add(i8);
            arrayList.add(zae.E(oo6.M0(2131751261, null)));
        }
        if (b2 == 5) {
            zae i9 = zae.i(9, oo6.M0(2131743865, null));
            i9.N(pwa.D);
            arrayList.add(i9);
            arrayList.add(zae.E(oo6.M0(2131743864, null)));
        }
        if (this.d.size() > 0) {
            kceVar.V();
            if (b2 != 5) {
                i3 = (!this.e.isEmpty() && b2 == 0) ? 2131752041 : 2131752042;
                kceVar.M();
                ArrayList arrayList5 = this.d;
                size = arrayList5.size();
                i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList5.get(i2);
                    i2++;
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                    int i10 = zlb.b;
                    zae M = zae.M(zlb.class);
                    M.H = tL_messages_stickerSet;
                    final byte b4 = 0;
                    M.E = new View.OnClickListener(this) { // from class: hmb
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
                                    if (view != null && (view.getParent() instanceof amb)) {
                                        amb ambVar = (amb) view.getParent();
                                        final TLRPC.TL_messages_stickerSet stickersSet = ambVar.getStickersSet();
                                        w66 K = w66.K(stickersActivity, ambVar);
                                        final byte b6 = 0;
                                        K.b(R.drawable.msg_archive, oo6.M0(2131744311, null), new Runnable() { // from class: jmb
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
                                                            w51.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            lk4.g(e, true);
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
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, oo6.M0(2131744299, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            lk4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.q0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, false);
                                        final byte b7 = 1;
                                        K.l(R.drawable.msg_link, oo6.M0(2131744316, null), new Runnable() { // from class: jmb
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
                                                            w51.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            lk4.g(e, true);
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
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, oo6.M0(2131744299, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            lk4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.q0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        K.b(R.drawable.msg_reorder, oo6.M0(2131744304, null), new uab(stickersActivity, ambVar, (byte) 18), false);
                                        final byte b8 = 2;
                                        K.l(R.drawable.msg_share, oo6.M0(2131744299, null), new Runnable() { // from class: jmb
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
                                                            w51.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            lk4.g(e, true);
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
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, oo6.M0(2131744299, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            lk4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.q0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        final byte b9 = 3;
                                        K.m(R.drawable.msg_delete, new Runnable() { // from class: jmb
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
                                                            w51.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            lk4.g(e, true);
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
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, oo6.M0(2131744299, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            lk4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.q0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, oo6.M0(2131744308, null), !stickersSet.set.official, true);
                                        K.j0 = q28.T2;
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
                    M.F = new View.OnClickListener(this) { // from class: hmb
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
                                    if (view != null && (view.getParent() instanceof amb)) {
                                        amb ambVar = (amb) view.getParent();
                                        final TLRPC.TL_messages_stickerSet stickersSet = ambVar.getStickersSet();
                                        w66 K = w66.K(stickersActivity, ambVar);
                                        final byte b6 = 0;
                                        K.b(R.drawable.msg_archive, oo6.M0(2131744311, null), new Runnable() { // from class: jmb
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
                                                            w51.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            lk4.g(e, true);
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
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, oo6.M0(2131744299, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            lk4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.q0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, false);
                                        final byte b7 = 1;
                                        K.l(R.drawable.msg_link, oo6.M0(2131744316, null), new Runnable() { // from class: jmb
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
                                                            w51.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            lk4.g(e, true);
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
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, oo6.M0(2131744299, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            lk4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.q0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        K.b(R.drawable.msg_reorder, oo6.M0(2131744304, null), new uab(stickersActivity, ambVar, (byte) 18), false);
                                        final byte b8 = 2;
                                        K.l(R.drawable.msg_share, oo6.M0(2131744299, null), new Runnable() { // from class: jmb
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
                                                            w51.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            lk4.g(e, true);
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
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, oo6.M0(2131744299, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            lk4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.q0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        final byte b9 = 3;
                                        K.m(R.drawable.msg_delete, new Runnable() { // from class: jmb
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
                                                            w51.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            lk4.g(e, true);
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
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, oo6.M0(2131744299, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            lk4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.q0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, oo6.M0(2131744308, null), !stickersSet.set.official, true);
                                        K.j0 = q28.T2;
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
                kceVar.L();
                kceVar.U();
                if (b2 != 1) {
                    arrayList.add(zae.E(oo6.M0(2131748312, null)));
                } else if (b2 != 5) {
                    arrayList.add(zae.E(null));
                }
            }
            arrayList.add(zae.v(oo6.M0(i3, null)));
            kceVar.M();
            ArrayList arrayList52 = this.d;
            size = arrayList52.size();
            i2 = 0;
            while (i2 < size) {
            }
            kceVar.L();
            kceVar.U();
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
                    arrayList.add(zae.E(null));
                }
                arrayList.add(zae.v(oo6.M0(2131750758, null)));
                ArrayList arrayList6 = this.e;
                int size5 = arrayList6.size();
                while (i < size5) {
                    Object obj2 = arrayList6.get(i);
                    i++;
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) obj2;
                    int i11 = jg4.b;
                    zae M2 = zae.M(jg4.class);
                    M2.H = stickerSetCovered;
                    M2.E = new View.OnClickListener(this) { // from class: hmb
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
                                    if (view != null && (view.getParent() instanceof amb)) {
                                        amb ambVar = (amb) view.getParent();
                                        final TLRPC.TL_messages_stickerSet stickersSet = ambVar.getStickersSet();
                                        w66 K = w66.K(stickersActivity, ambVar);
                                        final byte b6 = 0;
                                        K.b(R.drawable.msg_archive, oo6.M0(2131744311, null), new Runnable() { // from class: jmb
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
                                                            w51.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            lk4.g(e, true);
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
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, oo6.M0(2131744299, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            lk4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.q0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, false);
                                        final byte b7 = 1;
                                        K.l(R.drawable.msg_link, oo6.M0(2131744316, null), new Runnable() { // from class: jmb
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
                                                            w51.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            lk4.g(e, true);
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
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, oo6.M0(2131744299, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            lk4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.q0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        K.b(R.drawable.msg_reorder, oo6.M0(2131744304, null), new uab(stickersActivity, ambVar, (byte) 18), false);
                                        final byte b8 = 2;
                                        K.l(R.drawable.msg_share, oo6.M0(2131744299, null), new Runnable() { // from class: jmb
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
                                                            w51.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            lk4.g(e, true);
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
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, oo6.M0(2131744299, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            lk4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.q0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        final byte b9 = 3;
                                        K.m(R.drawable.msg_delete, new Runnable() { // from class: jmb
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
                                                            w51.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            lk4.g(e, true);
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
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, oo6.M0(2131744299, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            lk4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.q0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, oo6.M0(2131744308, null), !stickersSet.set.official, true);
                                        K.j0 = q28.T2;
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
                    M2.u = arrayList3.contains(Long.valueOf(stickerSetCovered.set.id));
                    arrayList.add(M2);
                }
                if (z) {
                    zae c = zae.c(8, R.drawable.msg2_trending, oo6.M0(2131744894, null));
                    c.r = true;
                    arrayList.add(c);
                }
            }
            b5 = 5;
        }
        if (b2 == b5) {
            arrayList.add(zae.E(k0(oo6.M0(b2 == b5 ? 2131751108 : 2131744319, null))));
        }
    }

    public final ArrayList o0() {
        c57 e0 = c57.e0(this.currentAccount);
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
        c57 e0 = c57.e0(this.currentAccount);
        byte b = this.s;
        e0.E(b);
        if (b == 0) {
            c57.e0(this.currentAccount).A();
            c57.e0(this.currentAccount).E(1);
            c57.e0(this.currentAccount).E(5);
        } else if (b == 6) {
            c57.e0(this.currentAccount).z();
            q28.f(this.currentAccount).b(this, q28.C0);
        }
        q28.f(this.currentAccount).b(this, q28.z0);
        q28.f(this.currentAccount).b(this, q28.b1);
        q28.f(this.currentAccount).b(this, q28.B0);
        q28.f(this.currentAccount).b(this, q28.o5);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.s == 6) {
            q28.f(this.currentAccount).n(this, q28.C0);
        }
        q28.f(this.currentAccount).n(this, q28.z0);
        q28.f(this.currentAccount).n(this, q28.b1);
        q28.f(this.currentAccount).n(this, q28.B0);
        q28.f(this.currentAccount).n(this, q28.o5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        qce qceVar = this.a;
        if (qceVar != null) {
            qceVar.j3.O(true);
        }
    }

    public final String p0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        Locale locale = Locale.US;
        StringBuilder sb = new StringBuilder("https://");
        sb.append(wp7.w1(this.currentAccount).S2);
        sb.append("/");
        return String.format(locale, w50.k(sb, tL_messages_stickerSet.set.emojis ? "addemoji" : "addstickers", "/%s"), tL_messages_stickerSet.set.short_name);
    }

    public final /* synthetic */ void q0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        c57.e0(this.currentAccount).j2(getParentActivity(), tL_messages_stickerSet, 0, this, true, true);
    }

    public final /* synthetic */ void r0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        c57.e0(this.currentAccount).j2(getParentActivity(), tL_messages_stickerSet, !tL_messages_stickerSet.set.archived ? 1 : 2, this, true, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void s0(int i, ArrayList arrayList) {
        final byte b;
        ArrayList[] arrayListArr;
        int i2;
        int i3;
        m0();
        final c57 e0 = c57.e0(this.currentAccount);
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
        long t = c57.t(arrayListArr3[b]);
        jArr[b] = t;
        e0.O1(b, e0.c0[b], t, arrayListArr3[b]);
        q28 notificationCenter = e0.getNotificationCenter();
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(b);
        objArr[z ? 1 : 0] = Boolean.TRUE;
        notificationCenter.k(q28.z0, objArr);
        pad padVar = new pad();
        padVar.stickersets = new ArrayList<>();
        padVar.stickersets = arrayList2;
        if (i8 == 0) {
            padVar.uninstall = z;
        } else if (i8 == z) {
            padVar.archive = z;
        }
        e0.getConnectionsManager().sendRequest(padVar, new RequestDelegate() { // from class: y27
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                final c57 c57Var = c57.this;
                boolean z2 = i8;
                final StickersActivity stickersActivity = this;
                final byte b3 = b;
                final int i9 = z2 ? 1 : 0;
                an.h3(new Runnable() { // from class: r37
                    @Override // java.lang.Runnable
                    public final void run() {
                        c57 c57Var2 = c57.this;
                        boolean z3 = i9;
                        byte b4 = b3;
                        if (!z3) {
                            c57Var2.d1(b4, false, true);
                            return;
                        }
                        TLObject tLObject2 = tLObject;
                        if (tLObject2 instanceof fmc) {
                            c57Var2.E1(stickersActivity, true, b4, (fmc) tLObject2);
                        }
                        c57Var2.e1(b4, false, false, true, null);
                    }
                });
            }
        });
    }

    public final void t0(zae zaeVar, View view) {
        Object obj = zaeVar.H;
        if (obj instanceof TLRPC.TL_messages_stickerSet) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
            if (!this.x.isEmpty()) {
                z0((amb) view);
                return;
            }
            ArrayList<TLRPC.Document> arrayList = tL_messages_stickerSet.documents;
            if (arrayList == null || arrayList.isEmpty()) {
                return;
            }
            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
            if (stickerSet == null || !stickerSet.emojis) {
                showDialog(new cnb(getParentActivity(), this, null, tL_messages_stickerSet, null, null));
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
            TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet.set;
            tL_inputStickerSetID.id = stickerSet2.id;
            tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
            arrayList2.add(tL_inputStickerSetID);
            showDialog(new h54(this, getParentActivity(), getResourceProvider(), arrayList2));
        }
        boolean z = obj instanceof TLRPC.StickerSetCovered;
        byte b = this.s;
        if (z) {
            TLRPC.TL_inputStickerSetID tL_inputStickerSetID2 = new TLRPC.TL_inputStickerSetID();
            TLRPC.StickerSet stickerSet3 = ((TLRPC.StickerSetCovered) obj).set;
            tL_inputStickerSetID2.id = stickerSet3.id;
            tL_inputStickerSetID2.access_hash = stickerSet3.access_hash;
            if (b != 5) {
                showDialog(new cnb(getParentActivity(), this, tL_inputStickerSetID2, null, null, null));
                return;
            }
            ArrayList arrayList3 = new ArrayList(1);
            arrayList3.add(tL_inputStickerSetID2);
            showDialog(new h54(this, getParentActivity(), getResourceProvider(), arrayList3));
            return;
        }
        switch (zaeVar.d) {
            case 1:
            case 8:
                if (b == 5) {
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList o0 = o0();
                    if (o0 != null) {
                        for (int i = 0; i < o0.size(); i++) {
                            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) o0.get(i);
                            if (stickerSetCovered != null && stickerSetCovered.set != null) {
                                TLRPC.TL_inputStickerSetID tL_inputStickerSetID3 = new TLRPC.TL_inputStickerSetID();
                                TLRPC.StickerSet stickerSet4 = stickerSetCovered.set;
                                tL_inputStickerSetID3.id = stickerSet4.id;
                                tL_inputStickerSetID3.access_hash = stickerSet4.access_hash;
                                arrayList4.add(tL_inputStickerSetID3);
                            }
                        }
                    }
                    c57.e0(this.currentAccount).g1(true, true);
                    showDialog(new h54(this, getParentActivity(), getResourceProvider(), arrayList4));
                    break;
                } else {
                    n8e n8eVar = new n8e(getParentActivity(), this, new b9e(getParentActivity(), new mmb(this), new TLRPC.StickerSetCovered[10], new LongSparseArray(), new LongSparseArray(), null, null), null);
                    this.c = n8eVar;
                    n8eVar.show();
                    break;
                }
            case 2:
                presentFragment(new gu(b));
                break;
            case 3:
                presentFragment(new StickersActivity(5, null));
                break;
            case 4:
                presentFragment(new bl9());
                break;
            case 5:
                w66 K = w66.K(this, view);
                K.h(new he(view, (byte) 7), oo6.M0(2131743850, null), pwa.C == 0);
                K.h(new he(view, (byte) 8), oo6.M0(2131743849, null), pwa.C == 1);
                K.h(new he(view, (byte) 9), oo6.M0(2131743848, null), pwa.C == 2);
                K.c0();
                break;
            case 6:
                pwa.P0 = !pwa.P0;
                SharedPreferences.Editor edit = wp7.g1().edit();
                edit.putBoolean("allowBigEmoji", pwa.P0);
                edit.apply();
                ((cnd) view).setChecked(pwa.P0);
                break;
            case 7:
                pwa.P();
                ((cnd) view).setChecked(pwa.V);
                break;
            case 9:
                pwa.D = !pwa.D;
                SharedPreferences.Editor edit2 = wp7.g1().edit();
                edit2.putBoolean("suggestAnimatedEmoji", pwa.D);
                edit2.apply();
                ((cnd) view).setChecked(pwa.D);
                break;
        }
    }

    public final void u0(View view) {
        kg4 kg4Var = (kg4) view.getParent();
        TLRPC.StickerSetCovered stickerSet = kg4Var.getStickerSet();
        Long valueOf = Long.valueOf(stickerSet.set.id);
        ArrayList arrayList = this.f;
        if (arrayList.contains(valueOf)) {
            return;
        }
        arrayList.add(Long.valueOf(stickerSet.set.id));
        kg4Var.f.a(true, true);
        boolean z = kg4Var.w;
        int i = this.currentAccount;
        if (z) {
            c57.e0(i).j2(getParentActivity(), stickerSet, 0, this, false, false);
        } else {
            c57.e0(i).j2(getParentActivity(), stickerSet, 2, this, false, false);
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
        amb ambVar;
        TLRPC.TL_messages_stickerSet stickersSet;
        ?? r12;
        if (view == null || !(view.getParent() instanceof ViewGroup)) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (!(viewGroup.getParent() instanceof amb) || (stickersSet = (ambVar = (amb) viewGroup.getParent()).getStickersSet()) == null || stickersSet.set == null) {
            return;
        }
        int i = 0;
        if (ambVar.H != view) {
            if (ambVar.I == view) {
                c57.e0(this.currentAccount).j2(getParentActivity(), stickersSet, 0, this, false, true);
                return;
            } else {
                if (ambVar.J == view) {
                    showDialog(new w09((org.telegram.ui.ActionBar.e) this, 11, false));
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
        c57.e0(this.currentAccount).j2(getParentActivity(), r12 == 0 ? stickersSet : r12, 2, this, false, false);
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
            bwa C0 = bwa.C0(this.fragmentView.getContext(), null, sb2, false, sb2);
            C0.m2 = new h8a(this, (byte) 9);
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
                        alertDialog$Builder.a.V = oo6.a0(null, null, 2131751417, oo6.G(size3, "StickerSets", new Object[0]));
                        alertDialog$Builder.a.X = oo6.a0(null, null, 2131751416, Integer.valueOf(size3));
                        M0 = oo6.M0(2131751521, null);
                    } else {
                        alertDialog$Builder.a.V = oo6.a0(null, null, 2131754095, oo6.G(size3, "StickerSets", new Object[0]));
                        alertDialog$Builder.a.X = oo6.a0(null, null, 2131754094, Integer.valueOf(size3));
                        M0 = oo6.M0(2131754125, null);
                    }
                    alertDialog$Builder.j(M0, new wg(this, arrayList, i, (byte) 17));
                    alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                    df dfVar = alertDialog$Builder.a;
                    showDialog(dfVar);
                    if (i != 1 || (textView = (TextView) dfVar.d(-1)) == null) {
                        return;
                    }
                    hrd.X(textView, fqd.k7, null);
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
                        c57.e0(this.currentAccount).j2(getParentActivity(), tL_messages_stickerSet3, !tL_messages_stickerSet3.set.archived ? 1 : 2, stickersActivity, true, true);
                    } else {
                        stickersActivity = this;
                        if (i == 1) {
                            c57.e0(stickersActivity.currentAccount).j2(stickersActivity.getParentActivity(), tL_messages_stickerSet3, 0, stickersActivity, true, true);
                        } else if (i == 2) {
                            try {
                                Intent intent = new Intent("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", stickersActivity.p0(tL_messages_stickerSet3));
                                stickersActivity.getParentActivity().startActivityForResult(Intent.createChooser(intent, oo6.M0(2131744299, null)), 500);
                            } catch (Exception e) {
                                lk4.g(e, true);
                            }
                        } else if (i == 3) {
                            try {
                                ((ClipboardManager) org.telegram.messenger.a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity.p0(tL_messages_stickerSet3)));
                                w51.j(stickersActivity).j();
                            } catch (Exception e2) {
                                lk4.g(e2, true);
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
            c57 e0 = c57.e0(this.currentAccount);
            long[] jArr = e0.b0;
            ArrayList[] arrayListArr = e0.K;
            byte b = this.s;
            jArr[b] = c57.t(arrayListArr[b]);
            this.n++;
            j8d j8dVar = new j8d();
            j8dVar.masks = b == 1;
            byte b2 = 5;
            j8dVar.emojis = b == 5;
            int i = 0;
            while (i < this.d.size()) {
                i = vsf.f(i, 1, ((TLRPC.TL_messages_stickerSet) this.d.get(i)).set.id, j8dVar.order);
            }
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(j8dVar, new sia(this, b2));
            q28.f(this.currentAccount).k(q28.z0, Integer.valueOf(b), Boolean.TRUE);
            if (pwa.V) {
                pwa.P();
                w51.b0(this).I(R.raw.filter_reorder, oo6.M0(2131751260, null), oo6.M0(2131751259, null)).j();
                this.a.j3.O(true);
            }
        }
    }

    public final void y0(View view) {
        if (view instanceof wod) {
            wod wodVar = (wod) view;
            String T = c57.e0(this.currentAccount).T();
            if (T != null) {
                if (T.startsWith("animated_")) {
                    try {
                        pn m = pn.m(this.currentAccount, Long.parseLong(T.substring(9)), null, 2);
                        m.b(wodVar.getValueBackupImageView());
                        wodVar.getValueBackupImageView().setImageDrawable(m);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) c57.e0(this.currentAccount).r.get(T);
                if (tL_availableReaction != null) {
                    wodVar.getValueBackupImageView().getImageReceiver().c0(mz5.b(tL_availableReaction.center_icon), "100_100_lastreactframe", aw3.d(tL_availableReaction.static_icon.thumbs, fqd.U6, 1.0f, false), "webp", tL_availableReaction, 1);
                }
            }
        }
    }

    public final void z0(amb ambVar) {
        TLRPC.TL_messages_stickerSet stickersSet = ambVar.getStickersSet();
        if (stickersSet == null) {
            return;
        }
        Long valueOf = Long.valueOf(stickersSet.set.id);
        HashSet hashSet = this.x;
        if (hashSet.contains(valueOf)) {
            hashSet.remove(Long.valueOf(stickersSet.set.id));
            ambVar.b(false, true);
        } else {
            hashSet.add(Long.valueOf(stickersSet.set.id));
            ambVar.b(true, true);
        }
        this.a.j3.O(true);
        l0();
    }
}
