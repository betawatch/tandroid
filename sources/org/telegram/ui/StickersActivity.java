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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class StickersActivity extends org.telegram.ui.ActionBar.e implements ss7 {
    public pgf a;
    private int archivedRow;
    public wf2 b;
    public vcf c;
    public ArrayList d;
    private int dynamicPackOrder;
    public ArrayList e;
    public final ArrayList f;
    private int featuredRow;
    public woa h;
    private int largeEmojiRow;
    public int n;
    public boolean r;
    public final byte s;
    private int suggestRow;
    public ArrayList w;
    public final HashSet x;
    public final r6b y;

    /* JADX WARN: Multi-variable type inference failed */
    public StickersActivity(int i, ArrayList arrayList) {
        super(null);
        this.f = new ArrayList();
        this.x = new HashSet();
        this.y = new r6b(this, (byte) 0);
        this.s = i;
        this.w = arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.Di));
        hashSet.add(Integer.valueOf(ave.Ei));
        hashSet.add(Integer.valueOf(ave.t6));
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.C6));
        hashSet.add(Integer.valueOf(ave.D6));
        hashSet.add(Integer.valueOf(ave.v6));
        hashSet.add(Integer.valueOf(ave.X6));
        hashSet.add(Integer.valueOf(ave.c6));
        hashSet.add(Integer.valueOf(ave.t8));
        hashSet.add(Integer.valueOf(ave.s8));
        hashSet.add(Integer.valueOf(ave.n8));
        hashSet.add(Integer.valueOf(ave.u8));
        hashSet.add(Integer.valueOf(ave.p8));
        hashSet.add(Integer.valueOf(ave.m8));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        ArrayList arrayList;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new ze0(false));
        byte b = this.s;
        if (b == 0) {
            this.simpleActionBar.setTitle(rf6.M0(2131744275, null));
        } else if (b == 1) {
            this.simpleActionBar.setTitle(rf6.M0(2131748285, null));
        } else if (b == 5) {
            this.simpleActionBar.setTitle(rf6.M0(2131751119, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new po8(this, (byte) 23));
        voa B = this.simpleActionBar.B();
        B.b(2, R.drawable.msg_share, null, null, pm.M(54.0f), null);
        B.b(0, R.drawable.msg_archive, null, null, pm.M(54.0f), null);
        this.h = B.b(1, R.drawable.msg_delete, null, null, pm.M(54.0f), null);
        if (b != 5 || (arrayList = this.w) == null) {
            this.d = new ArrayList(gg7.w1(this.currentAccount).y0(cw6.e0(this.currentAccount).u0(b)));
        } else {
            this.d = arrayList;
        }
        this.e = n0();
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        final byte b2 = 0;
        pgf pgfVar = new pgf(this, new rjf(this) { // from class: t6b
            public final /* synthetic */ StickersActivity b;

            {
                this.b = this;
            }

            @Override // rjf
            public final void a(Object obj, Object obj2) {
                byte b3 = b2;
                StickersActivity stickersActivity = this.b;
                switch (b3) {
                    case 0:
                        stickersActivity.m0((ArrayList) obj, (kgf) obj2);
                        break;
                    default:
                        ((Integer) obj).getClass();
                        stickersActivity.z0((ArrayList) obj2);
                        break;
                }
            }
        }, new u6b(this), new u6b(this));
        this.a = pgfVar;
        pgfVar.z1();
        this.a.setFocusable(true);
        this.a.setSectionsDrawBackground(true);
        this.a.setTag(7);
        final byte b3 = 1;
        this.a.N1(new rjf(this) { // from class: t6b
            public final /* synthetic */ StickersActivity b;

            {
                this.b = this;
            }

            @Override // rjf
            public final void a(Object obj, Object obj2) {
                byte b32 = b3;
                StickersActivity stickersActivity = this.b;
                switch (b32) {
                    case 0:
                        stickersActivity.m0((ArrayList) obj, (kgf) obj2);
                        break;
                    default:
                        ((Integer) obj).getClass();
                        stickersActivity.z0((ArrayList) obj2);
                        break;
                }
            }
        }, false);
        wf2 wf2Var = new wf2(this, (byte) 6, null == true ? 1 : 0);
        this.b = wf2Var;
        wf2Var.i1(1);
        this.a.setLayoutManager(this.b);
        frameLayout.addView(this.a, g2i.c(-1.0f, -1));
        return this.fragmentView;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ws7.z0;
        byte b = this.s;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == b) {
                this.f.clear();
            }
            this.a.j3.O(true);
        } else if (i == ws7.B0 || i == ws7.C0) {
            this.a.j3.O(true);
        } else if (i == ws7.b1 && ((Integer) objArr[0]).intValue() == b) {
            this.a.j3.O(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final rb9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        int i = ave.X5;
        arrayList.add(new dwe(this.a, 16, new Class[]{j6b.class, pte.class, vre.class}, (Paint) null, (Drawable[]) null, (cwe) null, i));
        arrayList.add(new dwe(this.a, 0, new Class[]{vre.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, ave.G6));
        arrayList.add(new dwe(this.a, 0, new Class[]{vre.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, ave.H6));
        arrayList.add(new dwe(this.a, TLObject.FLAG_13, new Class[]{j6b.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, i));
        arrayList.add(new dwe(this.a, TLObject.FLAG_14, new Class[]{j6b.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, ave.e7));
        vcf vcfVar = this.c;
        if (vcfVar != null) {
            arrayList.addAll(vcfVar.N());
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
                spannableStringBuilder.setSpan(new lj((Object) this, (byte) 5), indexOf, indexOf + 9, 18);
                return spannableStringBuilder;
            } catch (Exception e) {
                qe4.g(e, true);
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
                this.a.I1(false);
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
                dpd dpdVar = (dpd) obj;
                if (hashSet.contains(Long.valueOf(dpdVar.set.id))) {
                    rzc rzcVar = dpdVar.set;
                    if (rzcVar.official && !rzcVar.emojis) {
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
        this.simpleActionBar.g0();
        this.a.I1(true);
        if (oia.P || this.s == 5) {
            return;
        }
        oia.P = true;
        SharedPreferences.Editor edit = gg7.g1().edit();
        edit.putBoolean("stickersReorderingHintUsed", oia.P);
        edit.apply();
        c41.g(this, new if9(getParentActivity(), rf6.M0(2131744268, null)), 3250).j();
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
    public final void m0(ArrayList arrayList, kgf kgfVar) {
        ArrayList arrayList2;
        ArrayList arrayList3;
        final byte b;
        int i;
        boolean z;
        int size;
        int i2;
        int i3;
        cw6 e0 = cw6.e0(this.currentAccount);
        pgf pgfVar = this.a;
        byte b2 = this.s;
        if (pgfVar == null || (!pgfVar.n3 && !this.r && this.n <= 0)) {
            if (b2 == 5) {
                ArrayList arrayList4 = new ArrayList(gg7.w1(this.currentAccount).y0(e0.u0(b2)));
                this.w = arrayList4;
                this.d = arrayList4;
            } else {
                this.d = new ArrayList(gg7.w1(this.currentAccount).y0(e0.u0(b2)));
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
            if (arrayList3.contains(Long.valueOf(((szc) arrayList2.get(i4)).set.id))) {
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
            arrayList.add(aff.C(1, R.drawable.msg2_trending, rf6.M0(2131750756, null), size3 > 0 ? rf6.E(size3, ',') : ""));
            if (i5 > 0) {
                this.archivedRow = arrayList.size();
                if (b2 == 0) {
                    arrayList.add(aff.C(2, R.drawable.msg2_archived_stickers, rf6.M0(2131754081, null), rf6.E(i5, ',')));
                } else {
                    b2 = b2;
                    arrayList.add(aff.f(rf6.M0(b2 == 5 ? 2131754087 : 2131754086, null), rf6.E(i5, ','), 2));
                    arrayList.size();
                    arrayList.add(aff.C(3, R.drawable.msg2_smile_status, rf6.M0(2131751119, null), size4 > 0 ? rf6.E(size4, ',') : ""));
                }
            }
            b2 = b2;
            arrayList.size();
            arrayList.add(aff.C(3, R.drawable.msg2_smile_status, rf6.M0(2131751119, null), size4 > 0 ? rf6.E(size4, ',') : ""));
        } else if (i5 > 0) {
            this.archivedRow = arrayList.size();
            if (b2 == 0) {
                arrayList.add(aff.C(2, R.drawable.msg2_archived_stickers, rf6.M0(2131754081, null), rf6.E(i5, ',')));
            } else {
                arrayList.add(aff.f(rf6.M0(b2 == 5 ? 2131754087 : 2131754086, null), rf6.E(i5, ','), 2));
            }
            if (b2 == 1) {
                arrayList.add(aff.E(rf6.M0(2131754082, null)));
            }
        }
        if (b2 == 0) {
            arrayList.size();
            String M0 = rf6.M0(2131751273, null);
            aff affVar = new aff(43);
            affVar.d = 4;
            affVar.k = R.drawable.msg2_reactions2;
            affVar.m = M0;
            affVar.G = new pk9(this, (byte) 17);
            arrayList.add(affVar);
            arrayList.add(aff.E(j0(rf6.M0(b2 == 5 ? 2131751108 : 2131744284, null))));
            arrayList.add(aff.v(rf6.M0(2131744265, null)));
            this.suggestRow = arrayList.size();
            String M02 = rf6.M0(2131743815, null);
            int i6 = oia.C;
            String M03 = i6 != 0 ? i6 != 1 ? rf6.M0(2131743812, null) : rf6.M0(2131743813, null) : rf6.M0(2131743814, null);
            aff affVar2 = new aff(43);
            affVar2.d = 5;
            affVar2.m = M02;
            affVar2.n = M03;
            arrayList.add(affVar2);
            this.largeEmojiRow = arrayList.size();
            aff i7 = aff.i(6, rf6.M0(2131748670, null));
            i7.N(oia.P0);
            arrayList.add(i7);
            this.dynamicPackOrder = arrayList.size();
            aff i8 = aff.i(7, rf6.M0(2131751262, null));
            i8.N(oia.V);
            arrayList.add(i8);
            arrayList.add(aff.E(rf6.M0(2131751261, null)));
        }
        if (b2 == 5) {
            aff i9 = aff.i(9, rf6.M0(2131743829, null));
            i9.N(oia.D);
            arrayList.add(i9);
            arrayList.add(aff.E(rf6.M0(2131743828, null)));
        }
        if (this.d.size() > 0) {
            kgfVar.V();
            if (b2 != 5) {
                i3 = (!this.e.isEmpty() && b2 == 0) ? 2131752041 : 2131752042;
                kgfVar.M();
                ArrayList arrayList5 = this.d;
                size = arrayList5.size();
                i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList5.get(i2);
                    i2++;
                    dpd dpdVar = (dpd) obj;
                    int i10 = i6b.b;
                    aff M = aff.M(i6b.class);
                    M.H = dpdVar;
                    final byte b4 = 0;
                    M.E = new View.OnClickListener(this) { // from class: q6b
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
                                    if (view != null && (view.getParent() instanceof j6b)) {
                                        j6b j6bVar = (j6b) view.getParent();
                                        final dpd stickersSet = j6bVar.getStickersSet();
                                        wx5 K = wx5.K(stickersActivity, j6bVar);
                                        final byte b6 = 0;
                                        K.b(R.drawable.msg_archive, rf6.M0(2131744276, null), new Runnable() { // from class: s6b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b6) {
                                                    case 0:
                                                        stickersActivity.q0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        dpd dpdVar2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.o0(dpdVar2)));
                                                            j41.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            qe4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        dpd dpdVar3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.o0(dpdVar3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, rf6.M0(2131744264, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            qe4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.p0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, false);
                                        final byte b7 = 1;
                                        K.l(R.drawable.msg_link, rf6.M0(2131744281, null), new Runnable() { // from class: s6b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b7) {
                                                    case 0:
                                                        stickersActivity.q0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        dpd dpdVar2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.o0(dpdVar2)));
                                                            j41.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            qe4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        dpd dpdVar3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.o0(dpdVar3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, rf6.M0(2131744264, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            qe4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.p0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        K.b(R.drawable.msg_reorder, rf6.M0(2131744269, null), new jua(stickersActivity, j6bVar, (byte) 23), false);
                                        final byte b8 = 2;
                                        K.l(R.drawable.msg_share, rf6.M0(2131744264, null), new Runnable() { // from class: s6b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b8) {
                                                    case 0:
                                                        stickersActivity.q0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        dpd dpdVar2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.o0(dpdVar2)));
                                                            j41.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            qe4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        dpd dpdVar3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.o0(dpdVar3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, rf6.M0(2131744264, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            qe4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.p0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        final byte b9 = 3;
                                        K.m(R.drawable.msg_delete, new Runnable() { // from class: s6b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b9) {
                                                    case 0:
                                                        stickersActivity.q0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        dpd dpdVar2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.o0(dpdVar2)));
                                                            j41.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            qe4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        dpd dpdVar3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.o0(dpdVar3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, rf6.M0(2131744264, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            qe4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.p0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, rf6.M0(2131744273, null), !stickersSet.set.official, true);
                                        K.j0 = ws7.T2;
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
                    M.F = new View.OnClickListener(this) { // from class: q6b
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
                                    if (view != null && (view.getParent() instanceof j6b)) {
                                        j6b j6bVar = (j6b) view.getParent();
                                        final dpd stickersSet = j6bVar.getStickersSet();
                                        wx5 K = wx5.K(stickersActivity, j6bVar);
                                        final byte b6 = 0;
                                        K.b(R.drawable.msg_archive, rf6.M0(2131744276, null), new Runnable() { // from class: s6b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b6) {
                                                    case 0:
                                                        stickersActivity.q0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        dpd dpdVar2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.o0(dpdVar2)));
                                                            j41.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            qe4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        dpd dpdVar3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.o0(dpdVar3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, rf6.M0(2131744264, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            qe4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.p0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, false);
                                        final byte b7 = 1;
                                        K.l(R.drawable.msg_link, rf6.M0(2131744281, null), new Runnable() { // from class: s6b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b7) {
                                                    case 0:
                                                        stickersActivity.q0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        dpd dpdVar2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.o0(dpdVar2)));
                                                            j41.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            qe4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        dpd dpdVar3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.o0(dpdVar3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, rf6.M0(2131744264, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            qe4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.p0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        K.b(R.drawable.msg_reorder, rf6.M0(2131744269, null), new jua(stickersActivity, j6bVar, (byte) 23), false);
                                        final byte b8 = 2;
                                        K.l(R.drawable.msg_share, rf6.M0(2131744264, null), new Runnable() { // from class: s6b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b8) {
                                                    case 0:
                                                        stickersActivity.q0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        dpd dpdVar2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.o0(dpdVar2)));
                                                            j41.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            qe4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        dpd dpdVar3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.o0(dpdVar3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, rf6.M0(2131744264, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            qe4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.p0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        final byte b9 = 3;
                                        K.m(R.drawable.msg_delete, new Runnable() { // from class: s6b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b9) {
                                                    case 0:
                                                        stickersActivity.q0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        dpd dpdVar2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.o0(dpdVar2)));
                                                            j41.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            qe4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        dpd dpdVar3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.o0(dpdVar3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, rf6.M0(2131744264, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            qe4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.p0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, rf6.M0(2131744273, null), !stickersSet.set.official, true);
                                        K.j0 = ws7.T2;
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
                    M.N(this.x.contains(Long.valueOf(dpdVar.set.id)));
                    arrayList.add(M);
                }
                kgfVar.L();
                kgfVar.U();
                if (b2 != 1) {
                    arrayList.add(aff.E(rf6.M0(2131748279, null)));
                } else if (b2 != 5) {
                    arrayList.add(aff.E(null));
                }
            }
            arrayList.add(aff.v(rf6.M0(i3, null)));
            kgfVar.M();
            ArrayList arrayList52 = this.d;
            size = arrayList52.size();
            i2 = 0;
            while (i2 < size) {
            }
            kgfVar.L();
            kgfVar.U();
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
                    arrayList.add(aff.E(null));
                }
                arrayList.add(aff.v(rf6.M0(2131750758, null)));
                ArrayList arrayList6 = this.e;
                int size5 = arrayList6.size();
                while (i < size5) {
                    Object obj2 = arrayList6.get(i);
                    i++;
                    szc szcVar = (szc) obj2;
                    int i11 = ta4.b;
                    aff M2 = aff.M(ta4.class);
                    M2.H = szcVar;
                    M2.E = new View.OnClickListener(this) { // from class: q6b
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
                                    if (view != null && (view.getParent() instanceof j6b)) {
                                        j6b j6bVar = (j6b) view.getParent();
                                        final dpd stickersSet = j6bVar.getStickersSet();
                                        wx5 K = wx5.K(stickersActivity, j6bVar);
                                        final byte b6 = 0;
                                        K.b(R.drawable.msg_archive, rf6.M0(2131744276, null), new Runnable() { // from class: s6b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b6) {
                                                    case 0:
                                                        stickersActivity.q0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        dpd dpdVar2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.o0(dpdVar2)));
                                                            j41.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            qe4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        dpd dpdVar3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.o0(dpdVar3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, rf6.M0(2131744264, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            qe4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.p0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, false);
                                        final byte b7 = 1;
                                        K.l(R.drawable.msg_link, rf6.M0(2131744281, null), new Runnable() { // from class: s6b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b7) {
                                                    case 0:
                                                        stickersActivity.q0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        dpd dpdVar2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.o0(dpdVar2)));
                                                            j41.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            qe4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        dpd dpdVar3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.o0(dpdVar3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, rf6.M0(2131744264, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            qe4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.p0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        K.b(R.drawable.msg_reorder, rf6.M0(2131744269, null), new jua(stickersActivity, j6bVar, (byte) 23), false);
                                        final byte b8 = 2;
                                        K.l(R.drawable.msg_share, rf6.M0(2131744264, null), new Runnable() { // from class: s6b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b8) {
                                                    case 0:
                                                        stickersActivity.q0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        dpd dpdVar2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.o0(dpdVar2)));
                                                            j41.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            qe4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        dpd dpdVar3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.o0(dpdVar3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, rf6.M0(2131744264, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            qe4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.p0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        final byte b9 = 3;
                                        K.m(R.drawable.msg_delete, new Runnable() { // from class: s6b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b9) {
                                                    case 0:
                                                        stickersActivity.q0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        dpd dpdVar2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.o0(dpdVar2)));
                                                            j41.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            qe4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        dpd dpdVar3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.o0(dpdVar3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, rf6.M0(2131744264, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            qe4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.p0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, rf6.M0(2131744273, null), !stickersSet.set.official, true);
                                        K.j0 = ws7.T2;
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
                    M2.u = arrayList3.contains(Long.valueOf(szcVar.set.id));
                    arrayList.add(M2);
                }
                if (z) {
                    aff c = aff.c(8, R.drawable.msg2_trending, rf6.M0(2131744861, null));
                    c.r = true;
                    arrayList.add(c);
                }
            }
            b5 = 5;
        }
        if (b2 == b5) {
            arrayList.add(aff.E(j0(rf6.M0(b2 == b5 ? 2131751108 : 2131744284, null))));
        }
    }

    public final ArrayList n0() {
        cw6 e0 = cw6.e0(this.currentAccount);
        ArrayList[] arrayListArr = e0.w0;
        if (this.s != 5) {
            return arrayListArr[0];
        }
        ArrayList arrayList = new ArrayList(arrayListArr[1]);
        int i = 0;
        while (i < arrayList.size()) {
            if (arrayList.get(i) == null || e0.E0(((szc) arrayList.get(i)).set.id, false)) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        return arrayList;
    }

    public final String o0(dpd dpdVar) {
        Locale locale = Locale.US;
        StringBuilder sb = new StringBuilder("https://");
        sb.append(gg7.w1(this.currentAccount).S2);
        sb.append("/");
        return String.format(locale, c50.k(sb, dpdVar.set.emojis ? "addemoji" : "addstickers", "/%s"), dpdVar.set.short_name);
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
        cw6 e0 = cw6.e0(this.currentAccount);
        byte b = this.s;
        e0.E(b);
        if (b == 0) {
            cw6.e0(this.currentAccount).A();
            cw6.e0(this.currentAccount).E(1);
            cw6.e0(this.currentAccount).E(5);
        } else if (b == 6) {
            cw6.e0(this.currentAccount).z();
            ws7.f(this.currentAccount).b(this, ws7.C0);
        }
        ws7.f(this.currentAccount).b(this, ws7.z0);
        ws7.f(this.currentAccount).b(this, ws7.b1);
        ws7.f(this.currentAccount).b(this, ws7.B0);
        ws7.f(this.currentAccount).b(this, ws7.o5);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.s == 6) {
            ws7.f(this.currentAccount).n(this, ws7.C0);
        }
        ws7.f(this.currentAccount).n(this, ws7.z0);
        ws7.f(this.currentAccount).n(this, ws7.b1);
        ws7.f(this.currentAccount).n(this, ws7.B0);
        ws7.f(this.currentAccount).n(this, ws7.o5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        pgf pgfVar = this.a;
        if (pgfVar != null) {
            pgfVar.j3.O(true);
        }
    }

    public final /* synthetic */ void p0(dpd dpdVar) {
        cw6.e0(this.currentAccount).j2(getParentActivity(), dpdVar, 0, this, true, true);
    }

    public final /* synthetic */ void q0(dpd dpdVar) {
        cw6.e0(this.currentAccount).j2(getParentActivity(), dpdVar, !dpdVar.set.archived ? 1 : 2, this, true, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r0(int i, ArrayList arrayList) {
        final byte b;
        ArrayList[] arrayListArr;
        int i2;
        int i3;
        l0();
        final cw6 e0 = cw6.e0(this.currentAccount);
        int i4 = 1;
        int i5 = i == 1 ? 0 : 1;
        long[] jArr = e0.b0;
        ArrayList[] arrayListArr2 = e0.K;
        int size = arrayList.size();
        ArrayList<q6c> arrayList2 = new ArrayList<>(size);
        int i6 = 0;
        while (true) {
            b = this.s;
            if (i6 >= size) {
                break;
            }
            rzc rzcVar = (rzc) arrayList.get(i6);
            a7c a7cVar = new a7c();
            a7cVar.access_hash = rzcVar.access_hash;
            a7cVar.id = rzcVar.id;
            arrayList2.add(a7cVar);
            if (i5 != 0) {
                rzcVar.archived = i5 == i4 ? i4 : 0;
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
                dpd dpdVar = (dpd) arrayListArr2[b].get(i7);
                i2 = i4;
                i3 = i5;
                byte b2 = b;
                arrayListArr = arrayListArr2;
                if (dpdVar.set.id == a7cVar.id) {
                    arrayListArr[b2].remove(i7);
                    e0.M.l(dpdVar.set.id);
                    e0.N.l(dpdVar.set.id);
                    e0.R.remove(dpdVar.set.short_name);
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
        long t = cw6.t(arrayListArr3[b]);
        jArr[b] = t;
        e0.O1(b, e0.c0[b], t, arrayListArr3[b]);
        ws7 notificationCenter = e0.getNotificationCenter();
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(b);
        objArr[z ? 1 : 0] = Boolean.TRUE;
        notificationCenter.k(ws7.z0, objArr);
        vfe vfeVar = new vfe();
        vfeVar.stickersets = new ArrayList<>();
        vfeVar.stickersets = arrayList2;
        if (i8 == 0) {
            vfeVar.uninstall = z;
        } else if (i8 == z) {
            vfeVar.archive = z;
        }
        e0.getConnectionsManager().sendRequest(vfeVar, new RequestDelegate() { // from class: bu6
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, jxb jxbVar) {
                final cw6 cw6Var = cw6.this;
                boolean z2 = i8;
                final StickersActivity stickersActivity = this;
                final byte b3 = b;
                final int i9 = z2 ? 1 : 0;
                pm.h3(new Runnable() { // from class: tu6
                    @Override // java.lang.Runnable
                    public final void run() {
                        cw6 cw6Var2 = cw6.this;
                        boolean z3 = i9;
                        byte b4 = b3;
                        if (!z3) {
                            cw6Var2.d1(b4, false, true);
                            return;
                        }
                        TLObject tLObject2 = tLObject;
                        if (tLObject2 instanceof fpd) {
                            cw6Var2.E1(stickersActivity, true, b4, (fpd) tLObject2);
                        }
                        cw6Var2.e1(b4, false, false, true, null);
                    }
                });
            }
        });
    }

    public final void s0(aff affVar, View view) {
        Object obj = affVar.H;
        if (obj instanceof dpd) {
            dpd dpdVar = (dpd) obj;
            if (!this.x.isEmpty()) {
                y0((j6b) view);
                return;
            }
            ArrayList<TLRPC.Document> arrayList = dpdVar.documents;
            if (arrayList == null || arrayList.isEmpty()) {
                return;
            }
            rzc rzcVar = dpdVar.set;
            if (rzcVar == null || !rzcVar.emojis) {
                showDialog(new l7b(getParentActivity(), this, null, dpdVar, null, null));
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            a7c a7cVar = new a7c();
            rzc rzcVar2 = dpdVar.set;
            a7cVar.id = rzcVar2.id;
            a7cVar.access_hash = rzcVar2.access_hash;
            arrayList2.add(a7cVar);
            showDialog(new l04(this, getParentActivity(), getResourceProvider(), arrayList2));
        }
        boolean z = obj instanceof szc;
        byte b = this.s;
        if (z) {
            a7c a7cVar2 = new a7c();
            rzc rzcVar3 = ((szc) obj).set;
            a7cVar2.id = rzcVar3.id;
            a7cVar2.access_hash = rzcVar3.access_hash;
            if (b != 5) {
                showDialog(new l7b(getParentActivity(), this, a7cVar2, null, null, null));
                return;
            }
            ArrayList arrayList3 = new ArrayList(1);
            arrayList3.add(a7cVar2);
            showDialog(new l04(this, getParentActivity(), getResourceProvider(), arrayList3));
            return;
        }
        switch (affVar.d) {
            case 1:
            case 8:
                if (b == 5) {
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList n0 = n0();
                    if (n0 != null) {
                        for (int i = 0; i < n0.size(); i++) {
                            szc szcVar = (szc) n0.get(i);
                            if (szcVar != null && szcVar.set != null) {
                                a7c a7cVar3 = new a7c();
                                rzc rzcVar4 = szcVar.set;
                                a7cVar3.id = rzcVar4.id;
                                a7cVar3.access_hash = rzcVar4.access_hash;
                                arrayList4.add(a7cVar3);
                            }
                        }
                    }
                    cw6.e0(this.currentAccount).g1(true, true);
                    showDialog(new l04(this, getParentActivity(), getResourceProvider(), arrayList4));
                    break;
                } else {
                    vcf vcfVar = new vcf(getParentActivity(), this, new edf(getParentActivity(), new v6b(this), new szc[10], new LongSparseArray(), new LongSparseArray(), null, null), null);
                    this.c = vcfVar;
                    vcfVar.show();
                    break;
                }
            case 2:
                presentFragment(new tt(b));
                break;
            case 3:
                presentFragment(new StickersActivity(5, null));
                break;
            case 4:
                presentFragment(new g99());
                break;
            case 5:
                wx5 K = wx5.K(this, view);
                K.h(new fe(view, (byte) 7), rf6.M0(2131743814, null), oia.C == 0);
                K.h(new fe(view, (byte) 8), rf6.M0(2131743813, null), oia.C == 1);
                K.h(new fe(view, (byte) 9), rf6.M0(2131743812, null), oia.C == 2);
                K.c0();
                break;
            case 6:
                oia.P0 = !oia.P0;
                SharedPreferences.Editor edit = gg7.g1().edit();
                edit.putBoolean("allowBigEmoji", oia.P0);
                edit.apply();
                ((vre) view).setChecked(oia.P0);
                break;
            case 7:
                oia.P();
                ((vre) view).setChecked(oia.V);
                break;
            case 9:
                oia.D = !oia.D;
                SharedPreferences.Editor edit2 = gg7.g1().edit();
                edit2.putBoolean("suggestAnimatedEmoji", oia.D);
                edit2.apply();
                ((vre) view).setChecked(oia.D);
                break;
        }
    }

    public final void t0(View view) {
        ua4 ua4Var = (ua4) view.getParent();
        szc stickerSet = ua4Var.getStickerSet();
        Long valueOf = Long.valueOf(stickerSet.set.id);
        ArrayList arrayList = this.f;
        if (arrayList.contains(valueOf)) {
            return;
        }
        arrayList.add(Long.valueOf(stickerSet.set.id));
        ua4Var.f.a(true, true);
        boolean z = ua4Var.w;
        int i = this.currentAccount;
        if (z) {
            cw6.e0(i).j2(getParentActivity(), stickerSet, 0, this, false, false);
        } else {
            cw6.e0(i).j2(getParentActivity(), stickerSet, 2, this, false, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6, types: [szc] */
    /* JADX WARN: Type inference failed for: r12v9 */
    public final void u0(View view) {
        j6b j6bVar;
        dpd stickersSet;
        ?? r12;
        if (view == null || !(view.getParent() instanceof ViewGroup)) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (!(viewGroup.getParent() instanceof j6b) || (stickersSet = (j6bVar = (j6b) viewGroup.getParent()).getStickersSet()) == null || stickersSet.set == null) {
            return;
        }
        int i = 0;
        if (j6bVar.H != view) {
            if (j6bVar.I == view) {
                cw6.e0(this.currentAccount).j2(getParentActivity(), stickersSet, 0, this, false, true);
                return;
            } else {
                if (j6bVar.J == view) {
                    showDialog(new gq8((org.telegram.ui.ActionBar.e) this, 11, false));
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
                if (stickersSet.set.id == ((szc) arrayList.get(i)).set.id) {
                    r12 = (szc) arrayList.get(i);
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
        cw6.e0(this.currentAccount).j2(getParentActivity(), r12 == 0 ? stickersSet : r12, 2, this, false, false);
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
                dpd dpdVar = (dpd) this.d.get(i3);
                if (this.x.contains(Long.valueOf(dpdVar.set.id))) {
                    if (sb.length() != 0) {
                        sb.append("\n");
                    }
                    sb.append(o0(dpdVar));
                }
            }
            String sb2 = sb.toString();
            bia B0 = bia.B0(this.fragmentView.getContext(), null, sb2, false, sb2);
            B0.m2 = new w6b(this, (byte) 0);
            B0.show();
            return;
        }
        if (i == 0 || i == 1) {
            ArrayList arrayList = new ArrayList(this.x.size());
            int size2 = this.d.size();
            for (int i4 = 0; i4 < size2; i4++) {
                dpd dpdVar2 = (dpd) this.d.get(i4);
                if (this.x.contains(Long.valueOf(dpdVar2.set.id))) {
                    arrayList.add(dpdVar2.set);
                }
            }
            int size3 = arrayList.size();
            if (size3 != 0) {
                if (size3 != 1) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    if (i == 1) {
                        alertDialog$Builder.a.V = rf6.a0(null, null, 2131751417, rf6.G(size3, "StickerSets", new Object[0]));
                        alertDialog$Builder.a.X = rf6.a0(null, null, 2131751416, Integer.valueOf(size3));
                        M0 = rf6.M0(2131751521, null);
                    } else {
                        alertDialog$Builder.a.V = rf6.a0(null, null, 2131754095, rf6.G(size3, "StickerSets", new Object[0]));
                        alertDialog$Builder.a.X = rf6.a0(null, null, 2131754094, Integer.valueOf(size3));
                        M0 = rf6.M0(2131754125, null);
                    }
                    alertDialog$Builder.j(M0, new ug(this, arrayList, i, (byte) 17));
                    alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                    bf bfVar = alertDialog$Builder.a;
                    showDialog(bfVar);
                    if (i != 1 || (textView = (TextView) bfVar.d(-1)) == null) {
                        return;
                    }
                    bwe.X(textView, ave.k7, null);
                    return;
                }
                int size4 = this.d.size();
                while (true) {
                    if (i2 >= size4) {
                        stickersActivity = this;
                        break;
                    }
                    dpd dpdVar3 = (dpd) this.d.get(i2);
                    if (!this.x.contains(Long.valueOf(dpdVar3.set.id))) {
                        i2++;
                    } else if (i == 0) {
                        stickersActivity = this;
                        cw6.e0(this.currentAccount).j2(getParentActivity(), dpdVar3, !dpdVar3.set.archived ? 1 : 2, stickersActivity, true, true);
                    } else {
                        stickersActivity = this;
                        if (i == 1) {
                            cw6.e0(stickersActivity.currentAccount).j2(stickersActivity.getParentActivity(), dpdVar3, 0, stickersActivity, true, true);
                        } else if (i == 2) {
                            try {
                                Intent intent = new Intent("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", stickersActivity.o0(dpdVar3));
                                stickersActivity.getParentActivity().startActivityForResult(Intent.createChooser(intent, rf6.M0(2131744264, null)), 500);
                            } catch (Exception e) {
                                qe4.g(e, true);
                            }
                        } else if (i == 3) {
                            try {
                                ((ClipboardManager) org.telegram.messenger.a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity.o0(dpdVar3)));
                                j41.j(stickersActivity).j();
                            } catch (Exception e2) {
                                qe4.g(e2, true);
                            }
                        } else if (i == 4) {
                            HashSet hashSet = stickersActivity.x;
                            boolean contains = hashSet.contains(Long.valueOf(dpdVar3.set.id));
                            rzc rzcVar = dpdVar3.set;
                            if (contains) {
                                hashSet.remove(Long.valueOf(rzcVar.id));
                            } else {
                                hashSet.add(Long.valueOf(rzcVar.id));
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

    public final void w0() {
        if (this.r) {
            this.r = false;
            cw6 e0 = cw6.e0(this.currentAccount);
            long[] jArr = e0.b0;
            ArrayList[] arrayListArr = e0.K;
            byte b = this.s;
            jArr[b] = cw6.t(arrayListArr[b]);
            this.n++;
            pde pdeVar = new pde();
            pdeVar.masks = b == 1;
            pdeVar.emojis = b == 5;
            int i = 0;
            while (i < this.d.size()) {
                i = emg.f(i, 1, ((dpd) this.d.get(i)).set.id, pdeVar.order);
            }
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(pdeVar, new oka(this, (byte) 4));
            ws7.f(this.currentAccount).k(ws7.z0, Integer.valueOf(b), Boolean.TRUE);
            if (oia.V) {
                oia.P();
                j41.b0(this).I(R.raw.filter_reorder, rf6.M0(2131751260, null), rf6.M0(2131751259, null)).j();
                this.a.j3.O(true);
            }
        }
    }

    public final void x0(View view) {
        if (view instanceof pte) {
            pte pteVar = (pte) view;
            String T = cw6.e0(this.currentAccount).T();
            if (T != null) {
                if (T.startsWith("animated_")) {
                    try {
                        en m = en.m(this.currentAccount, Long.parseLong(T.substring(9)), null, 2);
                        m.b(pteVar.getValueBackupImageView());
                        pteVar.getValueBackupImageView().setImageDrawable(m);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                blb blbVar = (blb) cw6.e0(this.currentAccount).r.get(T);
                if (blbVar != null) {
                    pteVar.getValueBackupImageView().getImageReceiver().b0(tq5.c(blbVar.center_icon), "100_100_lastreactframe", lr3.d(blbVar.static_icon.thumbs, ave.U6, 1.0f, false), "webp", blbVar, 1);
                }
            }
        }
    }

    public final void y0(j6b j6bVar) {
        dpd stickersSet = j6bVar.getStickersSet();
        if (stickersSet == null) {
            return;
        }
        Long valueOf = Long.valueOf(stickersSet.set.id);
        HashSet hashSet = this.x;
        if (hashSet.contains(valueOf)) {
            hashSet.remove(Long.valueOf(stickersSet.set.id));
            j6bVar.b(false, true);
        } else {
            hashSet.add(Long.valueOf(stickersSet.set.id));
            j6bVar.b(true, true);
        }
        this.a.j3.O(true);
        k0();
    }

    public final void z0(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Object obj2 = ((aff) obj).H;
            if (obj2 instanceof dpd) {
                arrayList2.add((dpd) obj2);
            }
        }
        this.d = arrayList2;
        this.r = true;
        Collections.sort(cw6.e0(this.currentAccount).u0(this.s), new q01(this, (byte) 10));
        r6b r6bVar = this.y;
        pm.r(r6bVar);
        pm.i3(r6bVar, 1000L);
    }
}
