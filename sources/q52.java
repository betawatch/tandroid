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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class q52 extends r32 implements c6c, r18, df4 {
    public final fo0 M;
    public final FrameLayout N;
    public final ev O;
    public final f52 P;
    public final HashMap Q;
    public final ArrayList R;
    public boolean S;
    public final k52 T;
    public final m52 U;
    public final v84 V;
    public final b42 W;
    public final v32 a0;
    public h52 b0;
    public boolean c0;

    public q52(d42 d42Var, f6c f6cVar, Context context) {
        super(d42Var, f6cVar, context);
        this.M = new fo0(0, this, i83.h, 380L, false);
        this.Q = new HashMap();
        this.R = new ArrayList();
        this.S = false;
        this.U = new m52(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.N = frameLayout;
        v32 v32Var = new v32(this.d, f6cVar, context);
        this.a0 = v32Var;
        byte b = 19;
        b42 b42Var = new b42(context, this.d, new wf1(v32Var, b));
        this.W = b42Var;
        v32Var.setPadding(cm.M(4.0f), cm.M(4.0f), cm.M(4.0f), cm.M(4.0f));
        String M0 = on6.M0(2131745371, null);
        n7 n7Var = v32Var.r;
        n7Var.setHint(M0);
        n7Var.addTextChangedListener(new d7(this, (byte) 7));
        frameLayout.addView(b42Var, zdf.g());
        FrameLayout.LayoutParams d = zdf.d(-1, 48.0f, 51, 7.0f, 8.0f, 7.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d).topMargin += this.d.W.c;
        frameLayout.addView(v32Var, d);
        v84 v84Var = new v84(context, f6cVar);
        this.V = v84Var;
        v84Var.c();
        v84Var.setText(on6.M0(2131747833, null));
        addView(v84Var, zdf.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        ev evVar = new ev(this, context, f6cVar, (byte) 8);
        this.O = evVar;
        setBlur3Capture(evVar);
        this.r = true;
        this.n = true;
        evVar.y1();
        evVar.setClipToPadding(false);
        getContext();
        f52 f52Var = new f52(this, cm.M(9.0f), evVar, (byte) 0);
        this.P = f52Var;
        evVar.setLayoutManager(f52Var);
        f52Var.P = false;
        evVar.setHorizontalScrollBarEnabled(false);
        evVar.setVerticalScrollBarEnabled(false);
        evVar.setClipToPadding(false);
        addView(evVar, zdf.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        k52 k52Var = new k52(this, context);
        this.T = k52Var;
        evVar.setAdapter(k52Var);
        m7c.l(evVar, 21, j6c.u5, f6cVar);
        evVar.setOnItemClickListener(new k0(this, f6cVar, (byte) 9));
        evVar.setOnScrollListener(new x(this, b));
        evVar.setOnItemLongClickListener(new c52(this));
        FrameLayout.LayoutParams e = zdf.e(-1, 60, 51);
        ((ViewGroup.MarginLayoutParams) e).height += this.d.W.c;
        addView(frameLayout, e);
        v18.f(this.d.Q2).b(this, v18.N);
        f0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCurrentTop() {
        ev evVar = this.O;
        if (evVar.getChildCount() == 0) {
            return -1000;
        }
        int i = 0;
        View childAt = evVar.getChildAt(0);
        lm9 lm9Var = (lm9) evVar.J(childAt);
        if (lm9Var == null) {
            return -1000;
        }
        int paddingTop = evVar.getPaddingTop();
        if (lm9Var.b() == 0 && childAt.getTop() >= 0) {
            i = childAt.getTop();
        }
        return paddingTop - i;
    }

    @Override // df4
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        if (i == 0) {
            this.W.setFadeAlpha(f);
        }
    }

    @Override // r32
    public final void M(int i, int i2) {
        int i3;
        d42 d42Var = this.d;
        if (d42Var.B2.J() > cm.M(20.0f)) {
            i3 = cm.M(8.0f);
            d42Var.M = false;
        } else {
            i3 = d42Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1;
            d42Var.M = true;
        }
        this.O.x1(0, i3 + d42Var.W.c, 0, this.f);
    }

    @Override // r32
    public final void T(r32 r32Var) {
        this.P.g1(0, 0);
    }

    @Override // r32
    public final void V() {
        this.O.E0(0);
    }

    @Override // r32
    public final boolean W(final boolean z, final int i, int i2, final long j, final boolean z2) {
        HashMap hashMap = this.Q;
        int i3 = 0;
        if ((hashMap.size() == 0 && this.b0 == null) || this.S) {
            return false;
        }
        this.S = true;
        final ArrayList arrayList = new ArrayList(hashMap.size());
        ArrayList arrayList2 = this.R;
        int size = arrayList2.size();
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            arrayList.add(e0(hashMap.get((g52) obj)));
        }
        d42 d42Var = this.d;
        return ek.Y(d42Var.Q2, d42Var.j0(), d42Var.e0() + arrayList.size(), new yvc() { // from class: d52
            @Override // yvc
            public final void a(Object obj2) {
                q52 q52Var = q52.this;
                h52 h52Var = q52Var.b0;
                d42 d42Var2 = q52Var.d;
                String obj3 = d42Var2.i0().getText().toString();
                ((Long) obj2).getClass();
                h52Var.a(arrayList, obj3, z, i, j, z2);
                d42Var2.dismiss();
            }
        }, 0L);
    }

    @Override // r32
    public final boolean Z() {
        return false;
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.O7));
        hashSet.add(Integer.valueOf(j6c.N7));
        hashSet.add(Integer.valueOf(j6c.M7));
        hashSet.add(Integer.valueOf(j6c.L7));
        hashSet.add(Integer.valueOf(j6c.K7));
        hashSet.add(Integer.valueOf(j6c.J7));
        hashSet.add(Integer.valueOf(j6c.I7));
        hashSet.add(Integer.valueOf(j6c.D7));
        hashSet.add(Integer.valueOf(j6c.k5));
        hashSet.add(Integer.valueOf(j6c.X6));
        hashSet.add(Integer.valueOf(j6c.c6));
    }

    public final void d0(p52 p52Var, Object obj) {
        boolean z;
        HashMap hashMap = this.Q;
        if (hashMap.isEmpty() && !this.c0) {
            String a0 = on6.a0("AttachContactsSlowMode", null, 2131753963, new Object[0]);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
            String M0 = on6.M0(R.string.AppName, null);
            ee eeVar = alertDialog$Builder.a;
            eeVar.V = M0;
            eeVar.X = a0;
            y40.v(null, 2131747437, alertDialog$Builder, null);
            return;
        }
        g52 a = g52.a(obj);
        boolean containsKey = hashMap.containsKey(a);
        ArrayList arrayList = this.R;
        if (containsKey) {
            hashMap.remove(a);
            arrayList.remove(a);
            z = false;
        } else {
            hashMap.put(a, obj);
            arrayList.add(a);
            z = true;
        }
        ck2 ck2Var = p52Var.d;
        if (ck2Var.getVisibility() != 0) {
            ck2Var.setVisibility(0);
        }
        ck2Var.a(z, true);
        this.d.m1(z ? 1 : 2);
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        k52 k52Var;
        if (i != v18.N || (k52Var = this.T) == null) {
            return;
        }
        k52Var.f();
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
        dz2 dz2Var;
        String str2;
        ArrayList arrayList;
        ArrayList<TLRPC.RestrictionReason> arrayList2;
        int lastIndexOf;
        if (obj instanceof dz2) {
            dz2Var = (dz2) obj;
            TLRPC.User user = dz2Var.m;
            if (user != null) {
                str = user.first_name;
                str2 = user.last_name;
            } else {
                str = dz2Var.i;
                str2 = dz2Var.j;
            }
        } else {
            TLRPC.User user2 = (TLRPC.User) obj;
            dz2 dz2Var2 = new dz2();
            str = user2.first_name;
            dz2Var2.i = str;
            String str3 = user2.last_name;
            dz2Var2.j = str3;
            dz2Var2.e.add(user2.phone);
            dz2Var2.m = user2;
            dz2Var = dz2Var2;
            str2 = str3;
        }
        String m = gz2.m(0, str, str2);
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        String str4 = dz2Var.b;
        if (str4 != null) {
            arrayList = cm.f2(Uri.withAppendedPath(ContactsContract.Contacts.CONTENT_VCARD_URI, str4), this.d.Q2, true, arrayList3, m);
        } else {
            bm bmVar = new bm();
            bmVar.c = 0;
            String str5 = "TEL;MOBILE:+" + dz2Var.m.phone;
            bmVar.b = str5;
            bmVar.a.add(str5);
            arrayList4.add(bmVar);
            arrayList = null;
        }
        TLRPC.User user3 = dz2Var.m;
        if (arrayList != null) {
            for (int i = 0; i < arrayList3.size(); i++) {
                bm bmVar2 = (bm) arrayList3.get(i);
                if (bmVar2.c == 0) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= arrayList4.size()) {
                            arrayList4.add(bmVar2);
                            break;
                        }
                        if (((bm) arrayList4.get(i2)).c(false).equals(bmVar2.c(false))) {
                            bmVar2.d = false;
                            break;
                        }
                        i2++;
                    }
                } else {
                    arrayList5.add(bmVar2);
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
                StringBuilder sb = tL_userContact_old2.restriction_reason.isEmpty() ? new StringBuilder(tL_userContact_old2.restriction_reason.get(0).text) : new StringBuilder(String.format(Locale.US, "BEGIN:VCARD\nVERSION:3.0\nFN:%1$s\nEND:VCARD", gz2.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name)));
                lastIndexOf = sb.lastIndexOf("END:VCARD");
                if (lastIndexOf >= 0) {
                    tL_userContact_old2.phone = null;
                    for (int size = arrayList4.size() - 1; size >= 0; size--) {
                        bm bmVar3 = (bm) arrayList4.get(size);
                        boolean z = bmVar3.d;
                        ArrayList arrayList6 = bmVar3.a;
                        if (z) {
                            if (tL_userContact_old2.phone == null) {
                                tL_userContact_old2.phone = bmVar3.c(false);
                            }
                            for (int i3 = 0; i3 < arrayList6.size(); i3++) {
                                sb.insert(lastIndexOf, ((String) arrayList6.get(i3)) + "\n");
                            }
                        }
                    }
                    for (int size2 = arrayList5.size() - 1; size2 >= 0; size2--) {
                        bm bmVar4 = (bm) arrayList5.get(size2);
                        boolean z2 = bmVar4.d;
                        ArrayList arrayList7 = bmVar4.a;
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
        this.V.setVisibility(this.O.getAdapter().b() == 2 ? 0 : 8);
        g0();
    }

    public final void g0() {
        View childAt;
        v84 v84Var = this.V;
        if (v84Var.getVisibility() != 0 || (childAt = this.O.getChildAt(0)) == null) {
            return;
        }
        v84Var.setTranslationY((childAt.getTop() + (v84Var.getMeasuredHeight() - getMeasuredHeight())) / 2);
    }

    @Override // r32
    public int getCurrentItemTop() {
        ev evVar = this.O;
        if (evVar.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View childAt = evVar.getChildAt(0);
        lm9 lm9Var = (lm9) evVar.J(childAt);
        int top = (childAt.getTop() - this.d.W.c) - cm.M(8.0f);
        int i = (top <= 0 || lm9Var == null || lm9Var.b() != 0) ? 0 : top;
        fo0 fo0Var = this.M;
        if (top < 0 || lm9Var == null || lm9Var.b() != 0) {
            fo0Var.a(true, true);
            top = i;
        } else {
            fo0Var.a(false, true);
        }
        this.N.setTranslationY(top);
        return cm.M(12.0f) + top;
    }

    @Override // r32
    public int getFirstOffset() {
        return cm.M(4.0f) + getListTopPadding();
    }

    @Override // r32
    public int getListTopPadding() {
        return this.O.getPaddingTop();
    }

    public ArrayList<TLRPC.User> getSelected() {
        HashMap hashMap = this.Q;
        ArrayList<TLRPC.User> arrayList = new ArrayList<>(hashMap.size());
        ArrayList arrayList2 = this.R;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(e0(hashMap.get((g52) obj)));
        }
        return arrayList;
    }

    @Override // r32
    public int getSelectedItemsCount() {
        return this.Q.size();
    }

    @Override // r32
    public ArrayList<o7c> getThemeDescriptions() {
        ArrayList<o7c> arrayList = new ArrayList<>();
        arrayList.add(new o7c(this.V, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.W6));
        arrayList.add(new o7c(this.V, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.b6));
        int i = j6c.k5;
        arrayList.add(new o7c(this.O, 0, new Class[]{p52.class}, new String[]{"nameTextView"}, (Drawable[]) null, (n7c) null, i));
        return arrayList;
    }

    @Override // r32
    public final void j(ArrayList arrayList) {
        arrayList.add(this.V);
        super.j(arrayList);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        g0();
    }

    @Override // r32
    public final boolean s() {
        return this.a0.h();
    }

    public void setDelegate(h52 h52Var) {
        this.b0 = h52Var;
    }

    public void setMultipleSelectionAllowed(boolean z) {
        this.c0 = z;
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    public void setupBlurredSearchField(jn0 jn0Var) {
        v32 v32Var = this.a0;
        if (v32Var != null) {
            v32Var.setupBlurredBackground(jn0Var.c(v32Var, pfe.a(this.c), false));
        }
    }

    @Override // c6c
    public final void updateColors() {
        try {
            v32 v32Var = this.a0;
            if (v32Var != null) {
                v32Var.updateColors();
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // r32
    public final void w() {
        v18.f(this.d.Q2).n(this, v18.N);
    }

    @Override // df4
    public final void z0(float f, int i) {
    }
}
