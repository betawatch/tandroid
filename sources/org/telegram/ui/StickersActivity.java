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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class StickersActivity extends org.telegram.ui.ActionBar.e implements fq7 {
    public ogf a;
    private int archivedRow;
    public bf2 b;
    public wcf c;
    public ArrayList d;
    private int dynamicPackOrder;
    public ArrayList e;
    public final ArrayList f;
    private int featuredRow;
    public zja h;
    private int largeEmojiRow;
    public int n;
    public boolean r;
    public final byte s;
    private int suggestRow;
    public ArrayList w;
    public final HashSet x;
    public final r1b y;

    /* JADX WARN: Multi-variable type inference failed */
    public StickersActivity(int i, ArrayList arrayList) {
        super(null);
        this.f = new ArrayList();
        this.x = new HashSet();
        this.y = new r1b(this, (byte) 0);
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
            Object obj2 = ((zef) obj).H;
            if (obj2 instanceof jpd) {
                arrayList2.add((jpd) obj2);
            }
        }
        this.d = arrayList2;
        this.r = true;
        Collections.sort(ut6.e0(this.currentAccount).u0(this.s), new l01(this, (byte) 10));
        r1b r1bVar = this.y;
        pm.r(r1bVar);
        pm.i3(r1bVar, 1000L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eve.Di));
        hashSet.add(Integer.valueOf(eve.Ei));
        hashSet.add(Integer.valueOf(eve.t6));
        hashSet.add(Integer.valueOf(eve.A6));
        hashSet.add(Integer.valueOf(eve.C6));
        hashSet.add(Integer.valueOf(eve.D6));
        hashSet.add(Integer.valueOf(eve.v6));
        hashSet.add(Integer.valueOf(eve.X6));
        hashSet.add(Integer.valueOf(eve.c6));
        hashSet.add(Integer.valueOf(eve.t8));
        hashSet.add(Integer.valueOf(eve.s8));
        hashSet.add(Integer.valueOf(eve.n8));
        hashSet.add(Integer.valueOf(eve.u8));
        hashSet.add(Integer.valueOf(eve.p8));
        hashSet.add(Integer.valueOf(eve.m8));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        ArrayList arrayList;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new ye0(false));
        byte b = this.s;
        if (b == 0) {
            this.simpleActionBar.setTitle(md6.M0(2131744240, null));
        } else if (b == 1) {
            this.simpleActionBar.setTitle(md6.M0(2131748285, null));
        } else if (b == 5) {
            this.simpleActionBar.setTitle(md6.M0(2131751119, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new yk8(this, (byte) 25));
        yja B = this.simpleActionBar.B();
        B.b(2, R.drawable.msg_share, null, null, pm.M(54.0f), null);
        B.b(0, R.drawable.msg_archive, null, null, pm.M(54.0f), null);
        this.h = B.b(1, R.drawable.msg_delete, null, null, pm.M(54.0f), null);
        if (b != 5 || (arrayList = this.w) == null) {
            this.d = new ArrayList(rd7.w1(this.currentAccount).y0(ut6.e0(this.currentAccount).u0(b)));
        } else {
            this.d = arrayList;
        }
        this.e = m0();
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        final byte b2 = 0;
        ogf ogfVar = new ogf(this, new qjf(this) { // from class: t1b
            public final /* synthetic */ StickersActivity b;

            {
                this.b = this;
            }

            @Override // qjf
            public final void a(Object obj, Object obj2) {
                byte b3 = b2;
                StickersActivity stickersActivity = this.b;
                switch (b3) {
                    case 0:
                        stickersActivity.l0((ArrayList) obj, (jgf) obj2);
                        break;
                    default:
                        ((Integer) obj).getClass();
                        stickersActivity.A0((ArrayList) obj2);
                        break;
                }
            }
        }, new u1b(this), new u1b(this));
        this.a = ogfVar;
        ogfVar.z1();
        this.a.setFocusable(true);
        this.a.setSectionsDrawBackground(true);
        this.a.setTag(7);
        final byte b3 = 1;
        this.a.N1(new qjf(this) { // from class: t1b
            public final /* synthetic */ StickersActivity b;

            {
                this.b = this;
            }

            @Override // qjf
            public final void a(Object obj, Object obj2) {
                byte b32 = b3;
                StickersActivity stickersActivity = this.b;
                switch (b32) {
                    case 0:
                        stickersActivity.l0((ArrayList) obj, (jgf) obj2);
                        break;
                    default:
                        ((Integer) obj).getClass();
                        stickersActivity.A0((ArrayList) obj2);
                        break;
                }
            }
        }, false);
        bf2 bf2Var = new bf2(this, (byte) 6, null == true ? 1 : 0);
        this.b = bf2Var;
        bf2Var.i1(1);
        this.a.setLayoutManager(this.b);
        frameLayout.addView(this.a, f2i.c(-1.0f, -1));
        return this.fragmentView;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = jq7.z0;
        byte b = this.s;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == b) {
                this.f.clear();
            }
            this.a.j3.O(true);
        } else if (i == jq7.B0 || i == jq7.C0) {
            this.a.j3.O(true);
        } else if (i == jq7.b1 && ((Integer) objArr[0]).intValue() == b) {
            this.a.j3.O(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a89 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        int i = eve.X5;
        arrayList.add(new hwe(this.a, 16, new Class[]{j1b.class, tte.class, ase.class}, (Paint) null, (Drawable[]) null, (gwe) null, i));
        arrayList.add(new hwe(this.a, 0, new Class[]{ase.class}, new String[]{"checkBox"}, (Drawable[]) null, (gwe) null, eve.G6));
        arrayList.add(new hwe(this.a, 0, new Class[]{ase.class}, new String[]{"checkBox"}, (Drawable[]) null, (gwe) null, eve.H6));
        arrayList.add(new hwe(this.a, TLObject.FLAG_13, new Class[]{j1b.class}, new String[]{"checkBox"}, (Drawable[]) null, (gwe) null, i));
        arrayList.add(new hwe(this.a, TLObject.FLAG_14, new Class[]{j1b.class}, new String[]{"checkBox"}, (Drawable[]) null, (gwe) null, eve.e7));
        wcf wcfVar = this.c;
        if (wcfVar != null) {
            arrayList.addAll(wcfVar.O());
        }
        return arrayList;
    }

    public final CharSequence i0(String str) {
        int indexOf = str.indexOf("@stickers");
        if (indexOf != -1) {
            try {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                spannableStringBuilder.setSpan(new lj((Object) this, (byte) 5), indexOf, indexOf + 9, 18);
                return spannableStringBuilder;
            } catch (Exception e) {
                xc4.g(e, true);
            }
        }
        return str;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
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
                jpd jpdVar = (jpd) obj;
                if (hashSet.contains(Long.valueOf(jpdVar.set.id))) {
                    uzc uzcVar = jpdVar.set;
                    if (uzcVar.official && !uzcVar.emojis) {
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
        this.simpleActionBar.h0();
        this.a.I1(true);
        if (yda.P || this.s == 5) {
            return;
        }
        yda.P = true;
        SharedPreferences.Editor edit = rd7.g1().edit();
        edit.putBoolean("stickersReorderingHintUsed", yda.P);
        edit.apply();
        w31.g(this, new pb9(getParentActivity(), md6.M0(2131744233, null)), 3250).j();
    }

    public final void k0() {
        this.x.clear();
        this.a.j3.O(true);
        j0();
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0288 A[LOOP:1: B:63:0x0286->B:64:0x0288, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x02d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l0(ArrayList arrayList, jgf jgfVar) {
        ArrayList arrayList2;
        ArrayList arrayList3;
        final byte b;
        int i;
        boolean z;
        int size;
        int i2;
        int i3;
        ut6 e0 = ut6.e0(this.currentAccount);
        ogf ogfVar = this.a;
        byte b2 = this.s;
        if (ogfVar == null || (!ogfVar.n3 && !this.r && this.n <= 0)) {
            if (b2 == 5) {
                ArrayList arrayList4 = new ArrayList(rd7.w1(this.currentAccount).y0(e0.u0(b2)));
                this.w = arrayList4;
                this.d = arrayList4;
            } else {
                this.d = new ArrayList(rd7.w1(this.currentAccount).y0(e0.u0(b2)));
            }
        }
        this.e = new ArrayList(m0());
        int i4 = 0;
        while (true) {
            int size2 = this.e.size();
            arrayList2 = this.e;
            arrayList3 = this.f;
            b = 1;
            if (i4 >= size2) {
                break;
            }
            if (arrayList3.contains(Long.valueOf(((vzc) arrayList2.get(i4)).set.id))) {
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
            arrayList.add(zef.C(1, R.drawable.msg2_trending, md6.M0(2131750756, null), size3 > 0 ? md6.E(size3, ',') : ""));
            if (i5 > 0) {
                this.archivedRow = arrayList.size();
                if (b2 == 0) {
                    arrayList.add(zef.C(2, R.drawable.msg2_archived_stickers, md6.M0(2131754081, null), md6.E(i5, ',')));
                } else {
                    b2 = b2;
                    arrayList.add(zef.f(md6.M0(b2 == 5 ? 2131754087 : 2131754086, null), md6.E(i5, ','), 2));
                    arrayList.size();
                    arrayList.add(zef.C(3, R.drawable.msg2_smile_status, md6.M0(2131751119, null), size4 > 0 ? md6.E(size4, ',') : ""));
                }
            }
            b2 = b2;
            arrayList.size();
            arrayList.add(zef.C(3, R.drawable.msg2_smile_status, md6.M0(2131751119, null), size4 > 0 ? md6.E(size4, ',') : ""));
        } else if (i5 > 0) {
            this.archivedRow = arrayList.size();
            if (b2 == 0) {
                arrayList.add(zef.C(2, R.drawable.msg2_archived_stickers, md6.M0(2131754081, null), md6.E(i5, ',')));
            } else {
                arrayList.add(zef.f(md6.M0(b2 == 5 ? 2131754087 : 2131754086, null), md6.E(i5, ','), 2));
            }
            if (b2 == 1) {
                arrayList.add(zef.E(md6.M0(2131754082, null)));
            }
        }
        if (b2 == 0) {
            arrayList.size();
            String M0 = md6.M0(2131751273, null);
            zef zefVar = new zef(43);
            zefVar.d = 4;
            zefVar.k = R.drawable.msg2_reactions2;
            zefVar.m = M0;
            zefVar.G = new tg9(this, (byte) 17);
            arrayList.add(zefVar);
            arrayList.add(zef.E(i0(md6.M0(b2 == 5 ? 2131751108 : 2131744249, null))));
            arrayList.add(zef.v(md6.M0(2131744230, null)));
            this.suggestRow = arrayList.size();
            String M02 = md6.M0(2131743753, null);
            int i6 = yda.C;
            String M03 = i6 != 0 ? i6 != 1 ? md6.M0(2131743750, null) : md6.M0(2131743751, null) : md6.M0(2131743752, null);
            zef zefVar2 = new zef(43);
            zefVar2.d = 5;
            zefVar2.m = M02;
            zefVar2.n = M03;
            arrayList.add(zefVar2);
            this.largeEmojiRow = arrayList.size();
            zef i7 = zef.i(6, md6.M0(2131748670, null));
            i7.N(yda.P0);
            arrayList.add(i7);
            this.dynamicPackOrder = arrayList.size();
            zef i8 = zef.i(7, md6.M0(2131751262, null));
            i8.N(yda.V);
            arrayList.add(i8);
            arrayList.add(zef.E(md6.M0(2131751261, null)));
        }
        if (b2 == 5) {
            zef i9 = zef.i(9, md6.M0(2131743767, null));
            i9.N(yda.D);
            arrayList.add(i9);
            arrayList.add(zef.E(md6.M0(2131743766, null)));
        }
        if (this.d.size() > 0) {
            jgfVar.V();
            if (b2 != 5) {
                i3 = (!this.e.isEmpty() && b2 == 0) ? 2131752041 : 2131752042;
                jgfVar.M();
                ArrayList arrayList5 = this.d;
                size = arrayList5.size();
                i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList5.get(i2);
                    i2++;
                    jpd jpdVar = (jpd) obj;
                    int i10 = i1b.b;
                    zef M = zef.M(i1b.class);
                    M.H = jpdVar;
                    final byte b4 = 0;
                    M.E = new View.OnClickListener(this) { // from class: q1b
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
                                    if (view != null && (view.getParent() instanceof j1b)) {
                                        j1b j1bVar = (j1b) view.getParent();
                                        final jpd stickersSet = j1bVar.getStickersSet();
                                        uv5 K = uv5.K(stickersActivity, j1bVar);
                                        final byte b6 = 0;
                                        K.b(R.drawable.msg_archive, md6.M0(2131744241, null), new Runnable() { // from class: s1b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b6) {
                                                    case 0:
                                                        stickersActivity.r0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        jpd jpdVar2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.n0(jpdVar2)));
                                                            d41.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            xc4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        jpd jpdVar3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.n0(jpdVar3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, md6.M0(2131744229, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            xc4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.p0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, false);
                                        final byte b7 = 1;
                                        K.l(R.drawable.msg_link, md6.M0(2131744246, null), new Runnable() { // from class: s1b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b7) {
                                                    case 0:
                                                        stickersActivity.r0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        jpd jpdVar2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.n0(jpdVar2)));
                                                            d41.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            xc4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        jpd jpdVar3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.n0(jpdVar3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, md6.M0(2131744229, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            xc4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.p0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        K.b(R.drawable.msg_reorder, md6.M0(2131744234, null), new npa(stickersActivity, j1bVar, (byte) 23), false);
                                        final byte b8 = 2;
                                        K.l(R.drawable.msg_share, md6.M0(2131744229, null), new Runnable() { // from class: s1b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b8) {
                                                    case 0:
                                                        stickersActivity.r0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        jpd jpdVar2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.n0(jpdVar2)));
                                                            d41.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            xc4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        jpd jpdVar3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.n0(jpdVar3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, md6.M0(2131744229, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            xc4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.p0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        final byte b9 = 3;
                                        K.m(R.drawable.msg_delete, new Runnable() { // from class: s1b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b9) {
                                                    case 0:
                                                        stickersActivity.r0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        jpd jpdVar2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.n0(jpdVar2)));
                                                            d41.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            xc4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        jpd jpdVar3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.n0(jpdVar3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, md6.M0(2131744229, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            xc4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.p0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, md6.M0(2131744238, null), !stickersSet.set.official, true);
                                        K.j0 = jq7.T2;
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
                    M.F = new View.OnClickListener(this) { // from class: q1b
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
                                    if (view != null && (view.getParent() instanceof j1b)) {
                                        j1b j1bVar = (j1b) view.getParent();
                                        final jpd stickersSet = j1bVar.getStickersSet();
                                        uv5 K = uv5.K(stickersActivity, j1bVar);
                                        final byte b6 = 0;
                                        K.b(R.drawable.msg_archive, md6.M0(2131744241, null), new Runnable() { // from class: s1b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b6) {
                                                    case 0:
                                                        stickersActivity.r0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        jpd jpdVar2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.n0(jpdVar2)));
                                                            d41.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            xc4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        jpd jpdVar3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.n0(jpdVar3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, md6.M0(2131744229, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            xc4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.p0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, false);
                                        final byte b7 = 1;
                                        K.l(R.drawable.msg_link, md6.M0(2131744246, null), new Runnable() { // from class: s1b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b7) {
                                                    case 0:
                                                        stickersActivity.r0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        jpd jpdVar2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.n0(jpdVar2)));
                                                            d41.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            xc4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        jpd jpdVar3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.n0(jpdVar3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, md6.M0(2131744229, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            xc4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.p0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        K.b(R.drawable.msg_reorder, md6.M0(2131744234, null), new npa(stickersActivity, j1bVar, (byte) 23), false);
                                        final byte b8 = 2;
                                        K.l(R.drawable.msg_share, md6.M0(2131744229, null), new Runnable() { // from class: s1b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b8) {
                                                    case 0:
                                                        stickersActivity.r0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        jpd jpdVar2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.n0(jpdVar2)));
                                                            d41.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            xc4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        jpd jpdVar3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.n0(jpdVar3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, md6.M0(2131744229, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            xc4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.p0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        final byte b9 = 3;
                                        K.m(R.drawable.msg_delete, new Runnable() { // from class: s1b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b9) {
                                                    case 0:
                                                        stickersActivity.r0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        jpd jpdVar2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.n0(jpdVar2)));
                                                            d41.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            xc4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        jpd jpdVar3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.n0(jpdVar3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, md6.M0(2131744229, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            xc4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.p0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, md6.M0(2131744238, null), !stickersSet.set.official, true);
                                        K.j0 = jq7.T2;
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
                    M.N(this.x.contains(Long.valueOf(jpdVar.set.id)));
                    arrayList.add(M);
                }
                jgfVar.L();
                jgfVar.U();
                if (b2 != 1) {
                    arrayList.add(zef.E(md6.M0(2131748279, null)));
                } else if (b2 != 5) {
                    arrayList.add(zef.E(null));
                }
            }
            arrayList.add(zef.v(md6.M0(i3, null)));
            jgfVar.M();
            ArrayList arrayList52 = this.d;
            size = arrayList52.size();
            i2 = 0;
            while (i2 < size) {
            }
            jgfVar.L();
            jgfVar.U();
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
                    arrayList.add(zef.E(null));
                }
                arrayList.add(zef.v(md6.M0(2131750758, null)));
                ArrayList arrayList6 = this.e;
                int size5 = arrayList6.size();
                while (i < size5) {
                    Object obj2 = arrayList6.get(i);
                    i++;
                    vzc vzcVar = (vzc) obj2;
                    int i11 = b94.b;
                    zef M2 = zef.M(b94.class);
                    M2.H = vzcVar;
                    M2.E = new View.OnClickListener(this) { // from class: q1b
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
                                    if (view != null && (view.getParent() instanceof j1b)) {
                                        j1b j1bVar = (j1b) view.getParent();
                                        final jpd stickersSet = j1bVar.getStickersSet();
                                        uv5 K = uv5.K(stickersActivity, j1bVar);
                                        final byte b6 = 0;
                                        K.b(R.drawable.msg_archive, md6.M0(2131744241, null), new Runnable() { // from class: s1b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b6) {
                                                    case 0:
                                                        stickersActivity.r0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        jpd jpdVar2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.n0(jpdVar2)));
                                                            d41.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            xc4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        jpd jpdVar3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.n0(jpdVar3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, md6.M0(2131744229, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            xc4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.p0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, false);
                                        final byte b7 = 1;
                                        K.l(R.drawable.msg_link, md6.M0(2131744246, null), new Runnable() { // from class: s1b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b7) {
                                                    case 0:
                                                        stickersActivity.r0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        jpd jpdVar2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.n0(jpdVar2)));
                                                            d41.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            xc4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        jpd jpdVar3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.n0(jpdVar3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, md6.M0(2131744229, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            xc4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.p0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        K.b(R.drawable.msg_reorder, md6.M0(2131744234, null), new npa(stickersActivity, j1bVar, (byte) 23), false);
                                        final byte b8 = 2;
                                        K.l(R.drawable.msg_share, md6.M0(2131744229, null), new Runnable() { // from class: s1b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b8) {
                                                    case 0:
                                                        stickersActivity.r0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        jpd jpdVar2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.n0(jpdVar2)));
                                                            d41.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            xc4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        jpd jpdVar3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.n0(jpdVar3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, md6.M0(2131744229, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            xc4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.p0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, !stickersSet.set.official);
                                        final byte b9 = 3;
                                        K.m(R.drawable.msg_delete, new Runnable() { // from class: s1b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                switch (b9) {
                                                    case 0:
                                                        stickersActivity.r0(stickersSet);
                                                        break;
                                                    case 1:
                                                        StickersActivity stickersActivity2 = stickersActivity;
                                                        jpd jpdVar2 = stickersSet;
                                                        stickersActivity2.getClass();
                                                        try {
                                                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity2.n0(jpdVar2)));
                                                            d41.j(stickersActivity2).j();
                                                            break;
                                                        } catch (Exception e) {
                                                            xc4.g(e, true);
                                                            return;
                                                        }
                                                    case 2:
                                                        StickersActivity stickersActivity3 = stickersActivity;
                                                        jpd jpdVar3 = stickersSet;
                                                        stickersActivity3.getClass();
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.SEND");
                                                            intent.setType("text/plain");
                                                            intent.putExtra("android.intent.extra.TEXT", stickersActivity3.n0(jpdVar3));
                                                            stickersActivity3.getParentActivity().startActivityForResult(Intent.createChooser(intent, md6.M0(2131744229, null)), 500);
                                                            break;
                                                        } catch (Exception e2) {
                                                            xc4.g(e2, true);
                                                            return;
                                                        }
                                                    default:
                                                        stickersActivity.p0(stickersSet);
                                                        break;
                                                }
                                            }
                                        }, md6.M0(2131744238, null), !stickersSet.set.official, true);
                                        K.j0 = jq7.T2;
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
                    M2.u = arrayList3.contains(Long.valueOf(vzcVar.set.id));
                    arrayList.add(M2);
                }
                if (z) {
                    zef c = zef.c(8, R.drawable.msg2_trending, md6.M0(2131744861, null));
                    c.r = true;
                    arrayList.add(c);
                }
            }
            b5 = 5;
        }
        if (b2 == b5) {
            arrayList.add(zef.E(i0(md6.M0(b2 == b5 ? 2131751108 : 2131744249, null))));
        }
    }

    public final ArrayList m0() {
        ut6 e0 = ut6.e0(this.currentAccount);
        ArrayList[] arrayListArr = e0.w0;
        if (this.s != 5) {
            return arrayListArr[0];
        }
        ArrayList arrayList = new ArrayList(arrayListArr[1]);
        int i = 0;
        while (i < arrayList.size()) {
            if (arrayList.get(i) == null || e0.E0(((vzc) arrayList.get(i)).set.id, false)) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        return arrayList;
    }

    public final String n0(jpd jpdVar) {
        Locale locale = Locale.US;
        StringBuilder sb = new StringBuilder("https://");
        sb.append(rd7.w1(this.currentAccount).S2);
        sb.append("/");
        return String.format(locale, b50.k(sb, jpdVar.set.emojis ? "addemoji" : "addstickers", "/%s"), jpdVar.set.short_name);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (this.x.isEmpty()) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        k0();
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        ut6 e0 = ut6.e0(this.currentAccount);
        byte b = this.s;
        e0.E(b);
        if (b == 0) {
            ut6.e0(this.currentAccount).A();
            ut6.e0(this.currentAccount).E(1);
            ut6.e0(this.currentAccount).E(5);
        } else if (b == 6) {
            ut6.e0(this.currentAccount).z();
            jq7.f(this.currentAccount).b(this, jq7.C0);
        }
        jq7.f(this.currentAccount).b(this, jq7.z0);
        jq7.f(this.currentAccount).b(this, jq7.b1);
        jq7.f(this.currentAccount).b(this, jq7.B0);
        jq7.f(this.currentAccount).b(this, jq7.o5);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.s == 6) {
            jq7.f(this.currentAccount).n(this, jq7.C0);
        }
        jq7.f(this.currentAccount).n(this, jq7.z0);
        jq7.f(this.currentAccount).n(this, jq7.b1);
        jq7.f(this.currentAccount).n(this, jq7.B0);
        jq7.f(this.currentAccount).n(this, jq7.o5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        ogf ogfVar = this.a;
        if (ogfVar != null) {
            ogfVar.j3.O(true);
        }
    }

    public final /* synthetic */ void p0(jpd jpdVar) {
        ut6.e0(this.currentAccount).j2(getParentActivity(), jpdVar, 0, this, true, true);
    }

    public final /* synthetic */ void r0(jpd jpdVar) {
        ut6.e0(this.currentAccount).j2(getParentActivity(), jpdVar, !jpdVar.set.archived ? 1 : 2, this, true, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void s0(int i, ArrayList arrayList) {
        final byte b;
        ArrayList[] arrayListArr;
        int i2;
        int i3;
        k0();
        final ut6 e0 = ut6.e0(this.currentAccount);
        int i4 = 1;
        int i5 = i == 1 ? 0 : 1;
        long[] jArr = e0.b0;
        ArrayList[] arrayListArr2 = e0.K;
        int size = arrayList.size();
        ArrayList<a5c> arrayList2 = new ArrayList<>(size);
        int i6 = 0;
        while (true) {
            b = this.s;
            if (i6 >= size) {
                break;
            }
            uzc uzcVar = (uzc) arrayList.get(i6);
            k5c k5cVar = new k5c();
            k5cVar.access_hash = uzcVar.access_hash;
            k5cVar.id = uzcVar.id;
            arrayList2.add(k5cVar);
            if (i5 != 0) {
                uzcVar.archived = i5 == i4 ? i4 : 0;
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
                jpd jpdVar = (jpd) arrayListArr2[b].get(i7);
                i2 = i4;
                i3 = i5;
                byte b2 = b;
                arrayListArr = arrayListArr2;
                if (jpdVar.set.id == k5cVar.id) {
                    arrayListArr[b2].remove(i7);
                    e0.M.l(jpdVar.set.id);
                    e0.N.l(jpdVar.set.id);
                    e0.R.remove(jpdVar.set.short_name);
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
        long t = ut6.t(arrayListArr3[b]);
        jArr[b] = t;
        e0.O1(b, e0.c0[b], t, arrayListArr3[b]);
        jq7 notificationCenter = e0.getNotificationCenter();
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(b);
        objArr[z ? 1 : 0] = Boolean.TRUE;
        notificationCenter.k(jq7.z0, objArr);
        dge dgeVar = new dge();
        dgeVar.stickersets = new ArrayList<>();
        dgeVar.stickersets = arrayList2;
        if (i8 == 0) {
            dgeVar.uninstall = z;
        } else if (i8 == z) {
            dgeVar.archive = z;
        }
        e0.getConnectionsManager().sendRequest(dgeVar, new RequestDelegate() { // from class: tr6
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, bvb bvbVar) {
                final ut6 ut6Var = ut6.this;
                boolean z2 = i8;
                final StickersActivity stickersActivity = this;
                final byte b3 = b;
                final int i9 = z2 ? 1 : 0;
                pm.h3(new Runnable() { // from class: ls6
                    @Override // java.lang.Runnable
                    public final void run() {
                        ut6 ut6Var2 = ut6.this;
                        boolean z3 = i9;
                        byte b4 = b3;
                        if (!z3) {
                            ut6Var2.d1(b4, false, true);
                            return;
                        }
                        TLObject tLObject2 = tLObject;
                        if (tLObject2 instanceof lpd) {
                            ut6Var2.E1(stickersActivity, true, b4, (lpd) tLObject2);
                        }
                        ut6Var2.e1(b4, false, false, true, null);
                    }
                });
            }
        });
    }

    public final void t0(zef zefVar, View view) {
        Object obj = zefVar.H;
        if (obj instanceof jpd) {
            jpd jpdVar = (jpd) obj;
            if (!this.x.isEmpty()) {
                z0((j1b) view);
                return;
            }
            ArrayList<dsb> arrayList = jpdVar.documents;
            if (arrayList == null || arrayList.isEmpty()) {
                return;
            }
            uzc uzcVar = jpdVar.set;
            if (uzcVar == null || !uzcVar.emojis) {
                showDialog(new i2b(getParentActivity(), this, null, jpdVar, null, null));
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            k5c k5cVar = new k5c();
            uzc uzcVar2 = jpdVar.set;
            k5cVar.id = uzcVar2.id;
            k5cVar.access_hash = uzcVar2.access_hash;
            arrayList2.add(k5cVar);
            showDialog(new wy3(this, getParentActivity(), getResourceProvider(), arrayList2));
        }
        boolean z = obj instanceof vzc;
        byte b = this.s;
        if (z) {
            k5c k5cVar2 = new k5c();
            uzc uzcVar3 = ((vzc) obj).set;
            k5cVar2.id = uzcVar3.id;
            k5cVar2.access_hash = uzcVar3.access_hash;
            if (b != 5) {
                showDialog(new i2b(getParentActivity(), this, k5cVar2, null, null, null));
                return;
            }
            ArrayList arrayList3 = new ArrayList(1);
            arrayList3.add(k5cVar2);
            showDialog(new wy3(this, getParentActivity(), getResourceProvider(), arrayList3));
            return;
        }
        switch (zefVar.d) {
            case 1:
            case 8:
                if (b == 5) {
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList m0 = m0();
                    if (m0 != null) {
                        for (int i = 0; i < m0.size(); i++) {
                            vzc vzcVar = (vzc) m0.get(i);
                            if (vzcVar != null && vzcVar.set != null) {
                                k5c k5cVar3 = new k5c();
                                uzc uzcVar4 = vzcVar.set;
                                k5cVar3.id = uzcVar4.id;
                                k5cVar3.access_hash = uzcVar4.access_hash;
                                arrayList4.add(k5cVar3);
                            }
                        }
                    }
                    ut6.e0(this.currentAccount).g1(true, true);
                    showDialog(new wy3(this, getParentActivity(), getResourceProvider(), arrayList4));
                    break;
                } else {
                    wcf wcfVar = new wcf(getParentActivity(), this, new ddf(getParentActivity(), new v1b(this), new vzc[10], new LongSparseArray(), new LongSparseArray(), null, null), null);
                    this.c = wcfVar;
                    wcfVar.show();
                    break;
                }
            case 2:
                presentFragment(new tt(b));
                break;
            case 3:
                presentFragment(new StickersActivity(5, null));
                break;
            case 4:
                presentFragment(new r59());
                break;
            case 5:
                uv5 K = uv5.K(this, view);
                K.h(new fe(view, (byte) 7), md6.M0(2131743752, null), yda.C == 0);
                K.h(new fe(view, (byte) 8), md6.M0(2131743751, null), yda.C == 1);
                K.h(new fe(view, (byte) 9), md6.M0(2131743750, null), yda.C == 2);
                K.c0();
                break;
            case 6:
                yda.P0 = !yda.P0;
                SharedPreferences.Editor edit = rd7.g1().edit();
                edit.putBoolean("allowBigEmoji", yda.P0);
                edit.apply();
                ((ase) view).setChecked(yda.P0);
                break;
            case 7:
                yda.P();
                ((ase) view).setChecked(yda.V);
                break;
            case 9:
                yda.D = !yda.D;
                SharedPreferences.Editor edit2 = rd7.g1().edit();
                edit2.putBoolean("suggestAnimatedEmoji", yda.D);
                edit2.apply();
                ((ase) view).setChecked(yda.D);
                break;
        }
    }

    public final void u0(View view) {
        c94 c94Var = (c94) view.getParent();
        vzc stickerSet = c94Var.getStickerSet();
        Long valueOf = Long.valueOf(stickerSet.set.id);
        ArrayList arrayList = this.f;
        if (arrayList.contains(valueOf)) {
            return;
        }
        arrayList.add(Long.valueOf(stickerSet.set.id));
        c94Var.f.a(true, true);
        boolean z = c94Var.w;
        int i = this.currentAccount;
        if (z) {
            ut6.e0(i).j2(getParentActivity(), stickerSet, 0, this, false, false);
        } else {
            ut6.e0(i).j2(getParentActivity(), stickerSet, 2, this, false, false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6, types: [vzc] */
    /* JADX WARN: Type inference failed for: r12v9 */
    public final void v0(View view) {
        j1b j1bVar;
        jpd stickersSet;
        ?? r12;
        if (view == null || !(view.getParent() instanceof ViewGroup)) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (!(viewGroup.getParent() instanceof j1b) || (stickersSet = (j1bVar = (j1b) viewGroup.getParent()).getStickersSet()) == null || stickersSet.set == null) {
            return;
        }
        int i = 0;
        if (j1bVar.H != view) {
            if (j1bVar.I == view) {
                ut6.e0(this.currentAccount).j2(getParentActivity(), stickersSet, 0, this, false, true);
                return;
            } else {
                if (j1bVar.J == view) {
                    showDialog(new gn8((org.telegram.ui.ActionBar.e) this, 11, false));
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
                if (stickersSet.set.id == ((vzc) arrayList.get(i)).set.id) {
                    r12 = (vzc) arrayList.get(i);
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
        ut6.e0(this.currentAccount).j2(getParentActivity(), r12 == 0 ? stickersSet : r12, 2, this, false, false);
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
                jpd jpdVar = (jpd) this.d.get(i3);
                if (this.x.contains(Long.valueOf(jpdVar.set.id))) {
                    if (sb.length() != 0) {
                        sb.append("\n");
                    }
                    sb.append(n0(jpdVar));
                }
            }
            String sb2 = sb.toString();
            lda C0 = lda.C0(this.fragmentView.getContext(), null, sb2, false, sb2);
            C0.m2 = new vm7(this, (byte) 29);
            C0.show();
            return;
        }
        if (i == 0 || i == 1) {
            ArrayList arrayList = new ArrayList(this.x.size());
            int size2 = this.d.size();
            for (int i4 = 0; i4 < size2; i4++) {
                jpd jpdVar2 = (jpd) this.d.get(i4);
                if (this.x.contains(Long.valueOf(jpdVar2.set.id))) {
                    arrayList.add(jpdVar2.set);
                }
            }
            int size3 = arrayList.size();
            if (size3 != 0) {
                if (size3 != 1) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    if (i == 1) {
                        alertDialog$Builder.a.V = md6.a0(null, null, 2131751417, md6.G(size3, "StickerSets", new Object[0]));
                        alertDialog$Builder.a.X = md6.a0(null, null, 2131751416, Integer.valueOf(size3));
                        M0 = md6.M0(2131751521, null);
                    } else {
                        alertDialog$Builder.a.V = md6.a0(null, null, 2131754095, md6.G(size3, "StickerSets", new Object[0]));
                        alertDialog$Builder.a.X = md6.a0(null, null, 2131754094, Integer.valueOf(size3));
                        M0 = md6.M0(2131754125, null);
                    }
                    alertDialog$Builder.j(M0, new xg(this, arrayList, i, (byte) 17));
                    alertDialog$Builder.g(md6.M0(2131752532, null), null);
                    bf bfVar = alertDialog$Builder.a;
                    showDialog(bfVar);
                    if (i != 1 || (textView = (TextView) bfVar.d(-1)) == null) {
                        return;
                    }
                    fwe.X(textView, eve.k7, null);
                    return;
                }
                int size4 = this.d.size();
                while (true) {
                    if (i2 >= size4) {
                        stickersActivity = this;
                        break;
                    }
                    jpd jpdVar3 = (jpd) this.d.get(i2);
                    if (!this.x.contains(Long.valueOf(jpdVar3.set.id))) {
                        i2++;
                    } else if (i == 0) {
                        stickersActivity = this;
                        ut6.e0(this.currentAccount).j2(getParentActivity(), jpdVar3, !jpdVar3.set.archived ? 1 : 2, stickersActivity, true, true);
                    } else {
                        stickersActivity = this;
                        if (i == 1) {
                            ut6.e0(stickersActivity.currentAccount).j2(stickersActivity.getParentActivity(), jpdVar3, 0, stickersActivity, true, true);
                        } else if (i == 2) {
                            try {
                                Intent intent = new Intent("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", stickersActivity.n0(jpdVar3));
                                stickersActivity.getParentActivity().startActivityForResult(Intent.createChooser(intent, md6.M0(2131744229, null)), 500);
                            } catch (Exception e) {
                                xc4.g(e, true);
                            }
                        } else if (i == 3) {
                            try {
                                ((ClipboardManager) org.telegram.messenger.a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity.n0(jpdVar3)));
                                d41.j(stickersActivity).j();
                            } catch (Exception e2) {
                                xc4.g(e2, true);
                            }
                        } else if (i == 4) {
                            HashSet hashSet = stickersActivity.x;
                            boolean contains = hashSet.contains(Long.valueOf(jpdVar3.set.id));
                            uzc uzcVar = jpdVar3.set;
                            if (contains) {
                                hashSet.remove(Long.valueOf(uzcVar.id));
                            } else {
                                hashSet.add(Long.valueOf(uzcVar.id));
                            }
                            stickersActivity.a.j3.O(true);
                            stickersActivity.j0();
                        }
                    }
                }
                stickersActivity.k0();
            }
        }
    }

    public final void x0() {
        if (this.r) {
            this.r = false;
            ut6 e0 = ut6.e0(this.currentAccount);
            long[] jArr = e0.b0;
            ArrayList[] arrayListArr = e0.K;
            byte b = this.s;
            jArr[b] = ut6.t(arrayListArr[b]);
            this.n++;
            vde vdeVar = new vde();
            vdeVar.masks = b == 1;
            vdeVar.emojis = b == 5;
            int i = 0;
            while (i < this.d.size()) {
                i = zlg.f(i, 1, ((jpd) this.d.get(i)).set.id, vdeVar.order);
            }
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(vdeVar, new xfa(this, (byte) 4));
            jq7.f(this.currentAccount).k(jq7.z0, Integer.valueOf(b), Boolean.TRUE);
            if (yda.V) {
                yda.P();
                d41.b0(this).I(R.raw.filter_reorder, md6.M0(2131751260, null), md6.M0(2131751259, null)).j();
                this.a.j3.O(true);
            }
        }
    }

    public final void y0(View view) {
        if (view instanceof tte) {
            tte tteVar = (tte) view;
            String T = ut6.e0(this.currentAccount).T();
            if (T != null) {
                if (T.startsWith("animated_")) {
                    try {
                        en m = en.m(this.currentAccount, Long.parseLong(T.substring(9)), null, 2);
                        m.b(tteVar.getValueBackupImageView());
                        tteVar.getValueBackupImageView().setImageDrawable(m);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                tfb tfbVar = (tfb) ut6.e0(this.currentAccount).r.get(T);
                if (tfbVar != null) {
                    tteVar.getValueBackupImageView().getImageReceiver().b0(vo5.b(tfbVar.center_icon), "100_100_lastreactframe", iuh.f(tfbVar.static_icon.thumbs, eve.U6, 1.0f, false), "webp", tfbVar, 1);
                }
            }
        }
    }

    public final void z0(j1b j1bVar) {
        jpd stickersSet = j1bVar.getStickersSet();
        if (stickersSet == null) {
            return;
        }
        Long valueOf = Long.valueOf(stickersSet.set.id);
        HashSet hashSet = this.x;
        if (hashSet.contains(valueOf)) {
            hashSet.remove(Long.valueOf(stickersSet.set.id));
            j1bVar.b(false, true);
        } else {
            hashSet.add(Long.valueOf(stickersSet.set.id));
            j1bVar.b(true, true);
        }
        this.a.j3.O(true);
        j0();
    }
}
