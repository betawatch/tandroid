// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.provider.ContactsContract;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class o42 extends p22 implements kvb, ut7, wa4 {
    public final in0 J;
    public final FrameLayout K;
    public final xu L;
    public final d42 M;
    public final HashMap N;
    public final ArrayList O;
    public boolean P;
    public final i42 Q;
    public final k42 R;
    public final j54 S;
    public final z22 T;
    public final t22 U;
    public f42 V;
    public boolean W;

    public o42(b32 b32Var, nvb nvbVar, Context context) {
        super(b32Var, nvbVar, context);
        this.J = new in0(0, this, n63.h, 380L, false);
        this.N = new HashMap();
        this.O = new ArrayList();
        this.P = false;
        this.R = new k42(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.K = frameLayout;
        t22 t22Var = new t22(this.d, nvbVar, context);
        this.U = t22Var;
        byte b = 19;
        z22 z22Var = new z22(context, this.d, new gf1(t22Var, b));
        this.T = z22Var;
        t22Var.setPadding(ul.M(4.0f), ul.M(4.0f), ul.M(4.0f), ul.M(4.0f));
        String M0 = fg6.M0(2131745440, null);
        n7 n7Var = t22Var.r;
        n7Var.setHint(M0);
        byte b2 = 8;
        n7Var.addTextChangedListener(new d7(this, b2));
        frameLayout.addView(z22Var, n0f.g());
        FrameLayout.LayoutParams d = n0f.d(-1, 48.0f, 51, 7.0f, 8.0f, 7.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d).topMargin += this.d.T.c;
        frameLayout.addView(t22Var, d);
        j54 j54Var = new j54(context, nvbVar);
        this.S = j54Var;
        j54Var.c();
        j54Var.setText(fg6.M0(2131747902, null));
        addView(j54Var, n0f.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        xu xuVar = new xu(this, context, nvbVar, b2);
        this.L = xuVar;
        setBlur3Capture(xuVar);
        this.r = true;
        this.n = true;
        xuVar.y1();
        xuVar.setClipToPadding(false);
        getContext();
        d42 d42Var = new d42(this, ul.M(9.0f), xuVar, (byte) 0);
        this.M = d42Var;
        xuVar.setLayoutManager(d42Var);
        d42Var.P = false;
        xuVar.setHorizontalScrollBarEnabled(false);
        xuVar.setVerticalScrollBarEnabled(false);
        xuVar.setClipToPadding(false);
        addView(xuVar, n0f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        i42 i42Var = new i42(this, context);
        this.Q = i42Var;
        xuVar.setAdapter(i42Var);
        qwb.l(xuVar, 21, svb.A5, nvbVar);
        xuVar.setOnItemClickListener(new l0(this, nvbVar, (byte) 9));
        xuVar.setOnScrollListener(new y(this, b));
        xuVar.setOnItemLongClickListener(new a42(this));
        FrameLayout.LayoutParams e = n0f.e(-1, 60, 51);
        ((ViewGroup.MarginLayoutParams) e).height += this.d.T.c;
        addView(frameLayout, e);
        yt7.f(this.d.N2).b(this, yt7.N);
        f0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCurrentTop() {
        xu xuVar = this.L;
        if (xuVar.getChildCount() == 0) {
            return -1000;
        }
        int i = 0;
        View childAt = xuVar.getChildAt(0);
        md9 md9Var = (md9) xuVar.H(childAt);
        if (md9Var == null) {
            return -1000;
        }
        int paddingTop = xuVar.getPaddingTop();
        if (md9Var.b() == 0 && childAt.getTop() >= 0) {
            i = childAt.getTop();
        }
        return paddingTop - i;
    }

    @Override // p22
    public final void N(int i, int i2) {
        int i3;
        b32 b32Var = this.d;
        if (b32Var.y2.J() > ul.M(20.0f)) {
            i3 = ul.M(8.0f);
            b32Var.J = false;
        } else {
            i3 = b32Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1;
            b32Var.J = true;
        }
        this.L.x1(0, i3 + b32Var.T.c, 0, this.f);
    }

    @Override // p22
    public final void T(p22 p22Var) {
        this.M.g1(0, 0);
    }

    @Override // p22
    public final void V() {
        this.L.C0(0);
    }

    @Override // p22
    public final boolean W(final boolean z, final int i, int i2, final long j, final boolean z2) {
        HashMap hashMap = this.N;
        int i3 = 0;
        if ((hashMap.size() == 0 && this.V == null) || this.P) {
            return false;
        }
        this.P = true;
        final ArrayList arrayList = new ArrayList(hashMap.size());
        ArrayList arrayList2 = this.O;
        int size = arrayList2.size();
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            arrayList.add(e0(hashMap.get((e42) obj)));
        }
        b32 b32Var = this.d;
        return xj.Y(b32Var.N2, b32Var.k0(), b32Var.f0() + arrayList.size(), new mkc() { // from class: b42
            @Override // mkc
            public final void a(Object obj2) {
                o42 o42Var = o42.this;
                f42 f42Var = o42Var.V;
                b32 b32Var2 = o42Var.d;
                String obj3 = b32Var2.j0().getText().toString();
                ((Long) obj2).getClass();
                f42Var.a(arrayList, obj3, z, i, j, z2);
                b32Var2.dismiss();
            }
        }, 0L);
    }

    @Override // p22
    public final boolean Z() {
        return false;
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.U7));
        hashSet.add(Integer.valueOf(svb.T7));
        hashSet.add(Integer.valueOf(svb.S7));
        hashSet.add(Integer.valueOf(svb.R7));
        hashSet.add(Integer.valueOf(svb.Q7));
        hashSet.add(Integer.valueOf(svb.P7));
        hashSet.add(Integer.valueOf(svb.O7));
        hashSet.add(Integer.valueOf(svb.J7));
        hashSet.add(Integer.valueOf(svb.q5));
        hashSet.add(Integer.valueOf(svb.d7));
        hashSet.add(Integer.valueOf(svb.i6));
    }

    public final void d0(n42 n42Var, Object obj) {
        boolean z;
        HashMap hashMap = this.N;
        if (hashMap.isEmpty() && !this.W) {
            String a0 = fg6.a0("AttachContactsSlowMode", null, 2131753963, new Object[0]);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
            String M0 = fg6.M0(R.string.AppName, null);
            wd wdVar = alertDialog$Builder.a;
            wdVar.S = M0;
            wdVar.U = a0;
            f10.u(null, 2131747506, alertDialog$Builder, null);
            return;
        }
        e42 a = e42.a(obj);
        boolean containsKey = hashMap.containsKey(a);
        ArrayList arrayList = this.O;
        if (containsKey) {
            hashMap.remove(a);
            arrayList.remove(a);
            z = false;
        } else {
            hashMap.put(a, obj);
            arrayList.add(a);
            z = true;
        }
        ii2 ii2Var = n42Var.d;
        if (ii2Var.getVisibility() != 0) {
            ii2Var.setVisibility(0);
        }
        ii2Var.a(z, true);
        this.d.m1(z ? 1 : 2);
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        i42 i42Var;
        if (i != yt7.N || (i42Var = this.Q) == null) {
            return;
        }
        i42Var.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00fd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final TLRPC.TL_userContact_old2 e0(Object obj) {
        String str;
        kx2 kx2Var;
        String str2;
        ArrayList arrayList;
        ArrayList<TLRPC.RestrictionReason> arrayList2;
        int lastIndexOf;
        if (obj instanceof kx2) {
            kx2Var = (kx2) obj;
            TLRPC.User user = kx2Var.m;
            if (user != null) {
                str = user.first_name;
                str2 = user.last_name;
            } else {
                str = kx2Var.i;
                str2 = kx2Var.j;
            }
        } else {
            TLRPC.User user2 = (TLRPC.User) obj;
            kx2 kx2Var2 = new kx2();
            str = user2.first_name;
            kx2Var2.i = str;
            String str3 = user2.last_name;
            kx2Var2.j = str3;
            kx2Var2.e.add(user2.phone);
            kx2Var2.m = user2;
            kx2Var = kx2Var2;
            str2 = str3;
        }
        String m = nx2.m(0, str, str2);
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        String str4 = kx2Var.b;
        if (str4 != null) {
            arrayList = ul.e2(Uri.withAppendedPath(ContactsContract.Contacts.CONTENT_VCARD_URI, str4), this.d.N2, true, arrayList3, m);
        } else {
            tl tlVar = new tl();
            tlVar.c = 0;
            String str5 = "TEL;MOBILE:+" + kx2Var.m.phone;
            tlVar.b = str5;
            tlVar.a.add(str5);
            arrayList4.add(tlVar);
            arrayList = null;
        }
        TLRPC.User user3 = kx2Var.m;
        if (arrayList != null) {
            for (int i = 0; i < arrayList3.size(); i++) {
                tl tlVar2 = (tl) arrayList3.get(i);
                if (tlVar2.c == 0) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= arrayList4.size()) {
                            arrayList4.add(tlVar2);
                            break;
                        }
                        if (((tl) arrayList4.get(i2)).c(false).equals(tlVar2.c(false))) {
                            tlVar2.d = false;
                            break;
                        }
                        i2++;
                    }
                } else {
                    arrayList5.add(tlVar2);
                }
            }
            if (!arrayList.isEmpty()) {
                TLRPC.User user4 = (TLRPC.User) arrayList.get(0);
                arrayList2 = user4.restriction_reason;
                if (TextUtils.isEmpty(str)) {
                    str = user4.first_name;
                    str2 = user4.last_name;
                }
                TLRPC.TL_userContact_old2 tL_userContact_old2 = new TLRPC.TL_userContact_old2();
                if (user3 == null) {
                    tL_userContact_old2.id = user3.id;
                    tL_userContact_old2.access_hash = user3.access_hash;
                    tL_userContact_old2.photo = user3.photo;
                    tL_userContact_old2.status = user3.status;
                    tL_userContact_old2.first_name = user3.first_name;
                    tL_userContact_old2.last_name = user3.last_name;
                    tL_userContact_old2.phone = user3.phone;
                    if (arrayList2 != null) {
                        tL_userContact_old2.restriction_reason = arrayList2;
                    }
                } else {
                    tL_userContact_old2.first_name = str;
                    tL_userContact_old2.last_name = str2;
                }
                StringBuilder sb = tL_userContact_old2.restriction_reason.isEmpty() ? new StringBuilder(tL_userContact_old2.restriction_reason.get(0).text) : new StringBuilder(String.format(Locale.US, "BEGIN:VCARD\nVERSION:3.0\nFN:%1$s\nEND:VCARD", nx2.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name)));
                lastIndexOf = sb.lastIndexOf("END:VCARD");
                if (lastIndexOf >= 0) {
                    tL_userContact_old2.phone = null;
                    for (int size = arrayList4.size() - 1; size >= 0; size--) {
                        tl tlVar3 = (tl) arrayList4.get(size);
                        boolean z = tlVar3.d;
                        ArrayList arrayList6 = tlVar3.a;
                        if (z) {
                            if (tL_userContact_old2.phone == null) {
                                tL_userContact_old2.phone = tlVar3.c(false);
                            }
                            for (int i3 = 0; i3 < arrayList6.size(); i3++) {
                                sb.insert(lastIndexOf, ((String) arrayList6.get(i3)) + "\n");
                            }
                        }
                    }
                    for (int size2 = arrayList5.size() - 1; size2 >= 0; size2--) {
                        tl tlVar4 = (tl) arrayList5.get(size2);
                        boolean z2 = tlVar4.d;
                        ArrayList arrayList7 = tlVar4.a;
                        if (z2) {
                            for (int size3 = arrayList7.size() - 1; size3 >= 0; size3 += -1) {
                                sb.insert(lastIndexOf, ((String) arrayList7.get(size3)) + "\n");
                            }
                        }
                    }
                    tL_userContact_old2.restriction_reason.clear();
                    TLRPC.RestrictionReason restrictionReason = new TLRPC.RestrictionReason();
                    restrictionReason.text = sb.toString();
                    restrictionReason.reason = "";
                    restrictionReason.platform = "";
                    tL_userContact_old2.restriction_reason.add(restrictionReason);
                }
                return tL_userContact_old2;
            }
        }
        arrayList2 = null;
        TLRPC.TL_userContact_old2 tL_userContact_old22 = new TLRPC.TL_userContact_old2();
        if (user3 == null) {
        }
        if (tL_userContact_old22.restriction_reason.isEmpty()) {
        }
        lastIndexOf = sb.lastIndexOf("END:VCARD");
        if (lastIndexOf >= 0) {
        }
        return tL_userContact_old22;
    }

    public final void f0() {
        this.S.setVisibility(this.L.getAdapter().b() == 2 ? 0 : 8);
        g0();
    }

    public final void g0() {
        View childAt;
        j54 j54Var = this.S;
        if (j54Var.getVisibility() != 0 || (childAt = this.L.getChildAt(0)) == null) {
            return;
        }
        j54Var.setTranslationY((childAt.getTop() + (j54Var.getMeasuredHeight() - getMeasuredHeight())) / 2);
    }

    @Override // p22
    public int getCurrentItemTop() {
        xu xuVar = this.L;
        if (xuVar.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View childAt = xuVar.getChildAt(0);
        md9 md9Var = (md9) xuVar.H(childAt);
        int top = (childAt.getTop() - this.d.T.c) - ul.M(8.0f);
        int i = (top <= 0 || md9Var == null || md9Var.b() != 0) ? 0 : top;
        in0 in0Var = this.J;
        if (top < 0 || md9Var == null || md9Var.b() != 0) {
            in0Var.a(true, true);
            top = i;
        } else {
            in0Var.a(false, true);
        }
        this.K.setTranslationY(top);
        return ul.M(12.0f) + top;
    }

    @Override // p22
    public int getFirstOffset() {
        return ul.M(4.0f) + getListTopPadding();
    }

    @Override // p22
    public int getListTopPadding() {
        return this.L.getPaddingTop();
    }

    public ArrayList<TLRPC.User> getSelected() {
        HashMap hashMap = this.N;
        ArrayList<TLRPC.User> arrayList = new ArrayList<>(hashMap.size());
        ArrayList arrayList2 = this.O;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(e0(hashMap.get((e42) obj)));
        }
        return arrayList;
    }

    @Override // p22
    public int getSelectedItemsCount() {
        return this.N.size();
    }

    @Override // p22
    public ArrayList<swb> getThemeDescriptions() {
        ArrayList<swb> arrayList = new ArrayList<>();
        arrayList.add(new swb(this.S, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.c7));
        arrayList.add(new swb(this.S, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.h6));
        int i = svb.q5;
        arrayList.add(new swb(this.L, 0, new Class[]{n42.class}, new String[]{"nameTextView"}, (Drawable[]) null, (rwb) null, i));
        return arrayList;
    }

    @Override // p22
    public final void j(ArrayList arrayList) {
        arrayList.add(this.S);
        super.j(arrayList);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        g0();
    }

    @Override // wa4
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        if (i == 0) {
            this.T.setFadeAlpha(f);
        }
    }

    @Override // p22
    public final boolean s() {
        return this.U.h();
    }

    public void setDelegate(f42 f42Var) {
        this.V = f42Var;
    }

    public void setMultipleSelectionAllowed(boolean z) {
        this.W = z;
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    public void setupBlurredSearchField(nm0 nm0Var) {
        t22 t22Var = this.U;
        if (t22Var != null) {
            t22Var.setupBlurredBackground(nm0Var.c(t22Var, c2e.a(this.c), false));
        }
    }

    @Override // kvb
    public final void updateColors() {
        try {
            t22 t22Var = this.U;
            if (t22Var != null) {
                t22Var.updateColors();
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // p22
    public final void w() {
        yt7.f(this.d.N2).n(this, yt7.N);
    }

    @Override // wa4
    public final void J(float f, int i) {
    }
}
