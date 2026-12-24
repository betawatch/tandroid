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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class i42 extends i22 implements h0c, tw7, nb4 {
    public final mn0 J;
    public final FrameLayout K;
    public final cv L;
    public final x32 M;
    public final HashMap N;
    public final ArrayList O;
    public boolean P;
    public final c42 Q;
    public final e42 R;
    public final a64 S;
    public final s22 T;
    public final m22 U;
    public z32 V;
    public boolean W;

    public i42(u22 u22Var, k0c k0cVar, Context context) {
        super(u22Var, k0cVar, context);
        this.J = new mn0(0, this, a73.h, 380L, false);
        this.N = new HashMap();
        this.O = new ArrayList();
        this.P = false;
        this.R = new e42(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.K = frameLayout;
        m22 m22Var = new m22(this.d, k0cVar, context);
        this.U = m22Var;
        byte b = 19;
        s22 s22Var = new s22(context, this.d, new bf1(m22Var, b));
        this.T = s22Var;
        m22Var.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
        String M0 = wi6.M0(2131745357, null);
        n7 n7Var = m22Var.r;
        n7Var.setHint(M0);
        n7Var.addTextChangedListener(new d7(this, (byte) 7));
        frameLayout.addView(s22Var, o6f.g());
        FrameLayout.LayoutParams d = o6f.d(-1, 48.0f, 51, 7.0f, 8.0f, 7.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d).topMargin += this.d.T.c;
        frameLayout.addView(m22Var, d);
        a64 a64Var = new a64(context, k0cVar);
        this.S = a64Var;
        a64Var.c();
        a64Var.setText(wi6.M0(2131747820, null));
        addView(a64Var, o6f.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        cv cvVar = new cv(this, context, k0cVar, (byte) 8);
        this.L = cvVar;
        setBlur3Capture(cvVar);
        this.r = true;
        this.n = true;
        cvVar.z1();
        cvVar.setClipToPadding(false);
        getContext();
        x32 x32Var = new x32(this, bm.M(9.0f), cvVar, (byte) 0);
        this.M = x32Var;
        cvVar.setLayoutManager(x32Var);
        x32Var.P = false;
        cvVar.setHorizontalScrollBarEnabled(false);
        cvVar.setVerticalScrollBarEnabled(false);
        cvVar.setClipToPadding(false);
        addView(cvVar, o6f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        c42 c42Var = new c42(this, context);
        this.Q = c42Var;
        cvVar.setAdapter(c42Var);
        r1c.l(cvVar, 21, p0c.u5, k0cVar);
        cvVar.setOnItemClickListener(new l0(this, k0cVar, (byte) 9));
        cvVar.setOnScrollListener(new y(this, b));
        cvVar.setOnItemLongClickListener(new u32(this));
        FrameLayout.LayoutParams e = o6f.e(-1, 60, 51);
        ((ViewGroup.MarginLayoutParams) e).height += this.d.T.c;
        addView(frameLayout, e);
        xw7.f(this.d.N2).b(this, xw7.N);
        f0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCurrentTop() {
        cv cvVar = this.L;
        if (cvVar.getChildCount() == 0) {
            return -1000;
        }
        int i = 0;
        View childAt = cvVar.getChildAt(0);
        lh9 lh9Var = (lh9) cvVar.J(childAt);
        if (lh9Var == null) {
            return -1000;
        }
        int paddingTop = cvVar.getPaddingTop();
        if (lh9Var.b() == 0 && childAt.getTop() >= 0) {
            i = childAt.getTop();
        }
        return paddingTop - i;
    }

    @Override // i22
    public final void N(int i, int i2) {
        int i3;
        u22 u22Var = this.d;
        if (u22Var.y2.J() > bm.M(20.0f)) {
            i3 = bm.M(8.0f);
            u22Var.J = false;
        } else {
            i3 = u22Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1;
            u22Var.J = true;
        }
        this.L.y1(0, i3 + u22Var.T.c, 0, this.f);
    }

    @Override // i22
    public final void T(i22 i22Var) {
        this.M.g1(0, 0);
    }

    @Override // i22
    public final void V() {
        this.L.E0(0);
    }

    @Override // i22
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
            arrayList.add(e0(hashMap.get((y32) obj)));
        }
        u22 u22Var = this.d;
        return dk.Y(u22Var.N2, u22Var.j0(), u22Var.e0() + arrayList.size(), new cqc() { // from class: v32
            @Override // cqc
            public final void a(Object obj2) {
                i42 i42Var = i42.this;
                z32 z32Var = i42Var.V;
                u22 u22Var2 = i42Var.d;
                String obj3 = u22Var2.i0().getText().toString();
                ((Long) obj2).getClass();
                z32Var.a(arrayList, obj3, z, i, j, z2);
                u22Var2.dismiss();
            }
        }, 0L);
    }

    @Override // i22
    public final boolean Z() {
        return false;
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.O7));
        hashSet.add(Integer.valueOf(p0c.N7));
        hashSet.add(Integer.valueOf(p0c.M7));
        hashSet.add(Integer.valueOf(p0c.L7));
        hashSet.add(Integer.valueOf(p0c.K7));
        hashSet.add(Integer.valueOf(p0c.J7));
        hashSet.add(Integer.valueOf(p0c.I7));
        hashSet.add(Integer.valueOf(p0c.D7));
        hashSet.add(Integer.valueOf(p0c.k5));
        hashSet.add(Integer.valueOf(p0c.X6));
        hashSet.add(Integer.valueOf(p0c.c6));
    }

    public final void d0(h42 h42Var, Object obj) {
        boolean z;
        HashMap hashMap = this.N;
        if (hashMap.isEmpty() && !this.W) {
            String a0 = wi6.a0("AttachContactsSlowMode", null, 2131753963, new Object[0]);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
            String M0 = wi6.M0(R.string.AppName, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = a0;
            o40.v(null, 2131747424, alertDialog$Builder, null);
            return;
        }
        y32 a = y32.a(obj);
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
        yi2 yi2Var = h42Var.d;
        if (yi2Var.getVisibility() != 0) {
            yi2Var.setVisibility(0);
        }
        yi2Var.a(z, true);
        this.d.m1(z ? 1 : 2);
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        c42 c42Var;
        if (i != xw7.N || (c42Var = this.Q) == null) {
            return;
        }
        c42Var.f();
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
        vx2 vx2Var;
        String str2;
        ArrayList arrayList;
        ArrayList<TLRPC.RestrictionReason> arrayList2;
        int lastIndexOf;
        if (obj instanceof vx2) {
            vx2Var = (vx2) obj;
            TLRPC.User user = vx2Var.m;
            if (user != null) {
                str = user.first_name;
                str2 = user.last_name;
            } else {
                str = vx2Var.i;
                str2 = vx2Var.j;
            }
        } else {
            TLRPC.User user2 = (TLRPC.User) obj;
            vx2 vx2Var2 = new vx2();
            str = user2.first_name;
            vx2Var2.i = str;
            String str3 = user2.last_name;
            vx2Var2.j = str3;
            vx2Var2.e.add(user2.phone);
            vx2Var2.m = user2;
            vx2Var = vx2Var2;
            str2 = str3;
        }
        String m = yx2.m(0, str, str2);
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        String str4 = vx2Var.b;
        if (str4 != null) {
            arrayList = bm.g2(Uri.withAppendedPath(ContactsContract.Contacts.CONTENT_VCARD_URI, str4), this.d.N2, true, arrayList3, m);
        } else {
            am amVar = new am();
            amVar.c = 0;
            String str5 = "TEL;MOBILE:+" + vx2Var.m.phone;
            amVar.b = str5;
            amVar.a.add(str5);
            arrayList4.add(amVar);
            arrayList = null;
        }
        TLRPC.User user3 = vx2Var.m;
        if (arrayList != null) {
            for (int i = 0; i < arrayList3.size(); i++) {
                am amVar2 = (am) arrayList3.get(i);
                if (amVar2.c == 0) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= arrayList4.size()) {
                            arrayList4.add(amVar2);
                            break;
                        }
                        if (((am) arrayList4.get(i2)).c(false).equals(amVar2.c(false))) {
                            amVar2.d = false;
                            break;
                        }
                        i2++;
                    }
                } else {
                    arrayList5.add(amVar2);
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
                StringBuilder sb = tL_userContact_old2.restriction_reason.isEmpty() ? new StringBuilder(tL_userContact_old2.restriction_reason.get(0).text) : new StringBuilder(String.format(Locale.US, "BEGIN:VCARD\nVERSION:3.0\nFN:%1$s\nEND:VCARD", yx2.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name)));
                lastIndexOf = sb.lastIndexOf("END:VCARD");
                if (lastIndexOf >= 0) {
                    tL_userContact_old2.phone = null;
                    for (int size = arrayList4.size() - 1; size >= 0; size--) {
                        am amVar3 = (am) arrayList4.get(size);
                        boolean z = amVar3.d;
                        ArrayList arrayList6 = amVar3.a;
                        if (z) {
                            if (tL_userContact_old2.phone == null) {
                                tL_userContact_old2.phone = amVar3.c(false);
                            }
                            for (int i3 = 0; i3 < arrayList6.size(); i3++) {
                                sb.insert(lastIndexOf, ((String) arrayList6.get(i3)) + "\n");
                            }
                        }
                    }
                    for (int size2 = arrayList5.size() - 1; size2 >= 0; size2--) {
                        am amVar4 = (am) arrayList5.get(size2);
                        boolean z2 = amVar4.d;
                        ArrayList arrayList7 = amVar4.a;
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
        a64 a64Var = this.S;
        if (a64Var.getVisibility() != 0 || (childAt = this.L.getChildAt(0)) == null) {
            return;
        }
        a64Var.setTranslationY((childAt.getTop() + (a64Var.getMeasuredHeight() - getMeasuredHeight())) / 2);
    }

    @Override // i22
    public int getCurrentItemTop() {
        cv cvVar = this.L;
        if (cvVar.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View childAt = cvVar.getChildAt(0);
        lh9 lh9Var = (lh9) cvVar.J(childAt);
        int top = (childAt.getTop() - this.d.T.c) - bm.M(8.0f);
        int i = (top <= 0 || lh9Var == null || lh9Var.b() != 0) ? 0 : top;
        mn0 mn0Var = this.J;
        if (top < 0 || lh9Var == null || lh9Var.b() != 0) {
            mn0Var.a(true, true);
            top = i;
        } else {
            mn0Var.a(false, true);
        }
        this.K.setTranslationY(top);
        return bm.M(12.0f) + top;
    }

    @Override // i22
    public int getFirstOffset() {
        return bm.M(4.0f) + getListTopPadding();
    }

    @Override // i22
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
            arrayList.add(e0(hashMap.get((y32) obj)));
        }
        return arrayList;
    }

    @Override // i22
    public int getSelectedItemsCount() {
        return this.N.size();
    }

    @Override // i22
    public ArrayList<t1c> getThemeDescriptions() {
        ArrayList<t1c> arrayList = new ArrayList<>();
        arrayList.add(new t1c(this.S, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.W6));
        arrayList.add(new t1c(this.S, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.b6));
        int i = p0c.k5;
        arrayList.add(new t1c(this.L, 0, new Class[]{h42.class}, new String[]{"nameTextView"}, (Drawable[]) null, (s1c) null, i));
        return arrayList;
    }

    @Override // i22
    public final void j(ArrayList arrayList) {
        arrayList.add(this.S);
        super.j(arrayList);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        g0();
    }

    @Override // i22
    public final boolean s() {
        return this.U.h();
    }

    public void setDelegate(z32 z32Var) {
        this.V = z32Var;
    }

    public void setMultipleSelectionAllowed(boolean z) {
        this.W = z;
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    public void setupBlurredSearchField(sm0 sm0Var) {
        m22 m22Var = this.U;
        if (m22Var != null) {
            m22Var.setupBlurredBackground(sm0Var.c(m22Var, v7e.a(this.c), false));
        }
    }

    @Override // h0c
    public final void updateColors() {
        try {
            m22 m22Var = this.U;
            if (m22Var != null) {
                m22Var.updateColors();
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // i22
    public final void w() {
        xw7.f(this.d.N2).n(this, xw7.N);
    }

    @Override // nb4
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        if (i == 0) {
            this.T.setFadeAlpha(f);
        }
    }

    @Override // nb4
    public final void o0(float f, int i) {
    }
}
