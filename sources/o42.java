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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class o42 extends p22 implements zxb, qv7, qb4 {
    public final on0 J;
    public final FrameLayout K;
    public final cv L;
    public final d42 M;
    public final HashMap N;
    public final ArrayList O;
    public boolean P;
    public final i42 Q;
    public final k42 R;
    public final c64 S;
    public final z22 T;
    public final t22 U;
    public f42 V;
    public boolean W;

    public o42(b32 b32Var, cyb cybVar, Context context) {
        super(b32Var, cybVar, context);
        this.J = new on0(0, this, f73.h, 380L, false);
        this.N = new HashMap();
        this.O = new ArrayList();
        this.P = false;
        this.R = new k42(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.K = frameLayout;
        t22 t22Var = new t22(this.d, cybVar, context);
        this.U = t22Var;
        byte b = 19;
        z22 z22Var = new z22(context, this.d, new ff1(t22Var, b));
        this.T = z22Var;
        t22Var.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
        String M0 = ki6.M0(2131745407, null);
        n7 n7Var = t22Var.r;
        n7Var.setHint(M0);
        n7Var.addTextChangedListener(new d7(this, (byte) 7));
        frameLayout.addView(z22Var, l3f.g());
        FrameLayout.LayoutParams d = l3f.d(-1, 48.0f, 51, 7.0f, 8.0f, 7.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d).topMargin += this.d.T.c;
        frameLayout.addView(t22Var, d);
        c64 c64Var = new c64(context, cybVar);
        this.S = c64Var;
        c64Var.c();
        c64Var.setText(ki6.M0(2131747869, null));
        addView(c64Var, l3f.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        cv cvVar = new cv(this, context, cybVar, (byte) 8);
        this.L = cvVar;
        setBlur3Capture(cvVar);
        this.r = true;
        this.n = true;
        cvVar.y1();
        cvVar.setClipToPadding(false);
        getContext();
        d42 d42Var = new d42(this, bm.M(9.0f), cvVar, (byte) 0);
        this.M = d42Var;
        cvVar.setLayoutManager(d42Var);
        d42Var.P = false;
        cvVar.setHorizontalScrollBarEnabled(false);
        cvVar.setVerticalScrollBarEnabled(false);
        cvVar.setClipToPadding(false);
        addView(cvVar, l3f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        i42 i42Var = new i42(this, context);
        this.Q = i42Var;
        cvVar.setAdapter(i42Var);
        izb.l(cvVar, 21, gyb.u5, cybVar);
        cvVar.setOnItemClickListener(new l0(this, cybVar, (byte) 9));
        cvVar.setOnScrollListener(new y(this, b));
        cvVar.setOnItemLongClickListener(new a42(this));
        FrameLayout.LayoutParams e = l3f.e(-1, 60, 51);
        ((ViewGroup.MarginLayoutParams) e).height += this.d.T.c;
        addView(frameLayout, e);
        uv7.f(this.d.N2).b(this, uv7.N);
        g0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCurrentTop() {
        cv cvVar = this.L;
        if (cvVar.getChildCount() == 0) {
            return -1000;
        }
        int i = 0;
        View childAt = cvVar.getChildAt(0);
        qf9 qf9Var = (qf9) cvVar.I(childAt);
        if (qf9Var == null) {
            return -1000;
        }
        int paddingTop = cvVar.getPaddingTop();
        if (qf9Var.b() == 0 && childAt.getTop() >= 0) {
            i = childAt.getTop();
        }
        return paddingTop - i;
    }

    @Override // p22
    public final void O(int i, int i2) {
        int i3;
        b32 b32Var = this.d;
        if (b32Var.y2.J() > bm.M(20.0f)) {
            i3 = bm.M(8.0f);
            b32Var.J = false;
        } else {
            i3 = b32Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1;
            b32Var.J = true;
        }
        this.L.x1(0, i3 + b32Var.T.c, 0, this.f);
    }

    @Override // p22
    public final void U(p22 p22Var) {
        this.M.g1(0, 0);
    }

    @Override // p22
    public final void W() {
        this.L.D0(0);
    }

    @Override // p22
    public final boolean X(final boolean z, final int i, int i2, final long j, final boolean z2) {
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
            arrayList.add(f0(hashMap.get((e42) obj)));
        }
        b32 b32Var = this.d;
        return dk.Y(b32Var.N2, b32Var.k0(), b32Var.f0() + arrayList.size(), new cnc() { // from class: b42
            @Override // cnc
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
    public final boolean a0() {
        return false;
    }

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(gyb.O7));
        hashSet.add(Integer.valueOf(gyb.N7));
        hashSet.add(Integer.valueOf(gyb.M7));
        hashSet.add(Integer.valueOf(gyb.L7));
        hashSet.add(Integer.valueOf(gyb.K7));
        hashSet.add(Integer.valueOf(gyb.J7));
        hashSet.add(Integer.valueOf(gyb.I7));
        hashSet.add(Integer.valueOf(gyb.D7));
        hashSet.add(Integer.valueOf(gyb.k5));
        hashSet.add(Integer.valueOf(gyb.X6));
        hashSet.add(Integer.valueOf(gyb.c6));
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        i42 i42Var;
        if (i != uv7.N || (i42Var = this.Q) == null) {
            return;
        }
        i42Var.f();
    }

    public final void e0(n42 n42Var, Object obj) {
        boolean z;
        HashMap hashMap = this.N;
        if (hashMap.isEmpty() && !this.W) {
            String a0 = ki6.a0("AttachContactsSlowMode", null, 2131753963, new Object[0]);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
            String M0 = ki6.M0(R.string.AppName, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = a0;
            o40.v(null, 2131747473, alertDialog$Builder, null);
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
        yi2 yi2Var = n42Var.d;
        if (yi2Var.getVisibility() != 0) {
            yi2Var.setVisibility(0);
        }
        yi2Var.a(z, true);
        this.d.m1(z ? 1 : 2);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00fd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final TLRPC.TL_userContact_old2 f0(Object obj) {
        String str;
        yx2 yx2Var;
        String str2;
        ArrayList arrayList;
        ArrayList<TLRPC.RestrictionReason> arrayList2;
        int lastIndexOf;
        if (obj instanceof yx2) {
            yx2Var = (yx2) obj;
            TLRPC.User user = yx2Var.m;
            if (user != null) {
                str = user.first_name;
                str2 = user.last_name;
            } else {
                str = yx2Var.i;
                str2 = yx2Var.j;
            }
        } else {
            TLRPC.User user2 = (TLRPC.User) obj;
            yx2 yx2Var2 = new yx2();
            str = user2.first_name;
            yx2Var2.i = str;
            String str3 = user2.last_name;
            yx2Var2.j = str3;
            yx2Var2.e.add(user2.phone);
            yx2Var2.m = user2;
            yx2Var = yx2Var2;
            str2 = str3;
        }
        String m = by2.m(0, str, str2);
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        String str4 = yx2Var.b;
        if (str4 != null) {
            arrayList = bm.f2(Uri.withAppendedPath(ContactsContract.Contacts.CONTENT_VCARD_URI, str4), this.d.N2, true, arrayList3, m);
        } else {
            am amVar = new am();
            amVar.c = 0;
            String str5 = "TEL;MOBILE:+" + yx2Var.m.phone;
            amVar.b = str5;
            amVar.a.add(str5);
            arrayList4.add(amVar);
            arrayList = null;
        }
        TLRPC.User user3 = yx2Var.m;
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
                StringBuilder sb = tL_userContact_old2.restriction_reason.isEmpty() ? new StringBuilder(tL_userContact_old2.restriction_reason.get(0).text) : new StringBuilder(String.format(Locale.US, "BEGIN:VCARD\nVERSION:3.0\nFN:%1$s\nEND:VCARD", by2.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name)));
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

    public final void g0() {
        this.S.setVisibility(this.L.getAdapter().b() == 2 ? 0 : 8);
        h0();
    }

    @Override // p22
    public int getCurrentItemTop() {
        cv cvVar = this.L;
        if (cvVar.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View childAt = cvVar.getChildAt(0);
        qf9 qf9Var = (qf9) cvVar.I(childAt);
        int top = (childAt.getTop() - this.d.T.c) - bm.M(8.0f);
        int i = (top <= 0 || qf9Var == null || qf9Var.b() != 0) ? 0 : top;
        on0 on0Var = this.J;
        if (top < 0 || qf9Var == null || qf9Var.b() != 0) {
            on0Var.a(true, true);
            top = i;
        } else {
            on0Var.a(false, true);
        }
        this.K.setTranslationY(top);
        return bm.M(12.0f) + top;
    }

    @Override // p22
    public int getFirstOffset() {
        return bm.M(4.0f) + getListTopPadding();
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
            arrayList.add(f0(hashMap.get((e42) obj)));
        }
        return arrayList;
    }

    @Override // p22
    public int getSelectedItemsCount() {
        return this.N.size();
    }

    @Override // p22
    public ArrayList<kzb> getThemeDescriptions() {
        ArrayList<kzb> arrayList = new ArrayList<>();
        arrayList.add(new kzb(this.S, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.W6));
        arrayList.add(new kzb(this.S, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.b6));
        int i = gyb.k5;
        arrayList.add(new kzb(this.L, 0, new Class[]{n42.class}, new String[]{"nameTextView"}, (Drawable[]) null, (jzb) null, i));
        return arrayList;
    }

    public final void h0() {
        View childAt;
        c64 c64Var = this.S;
        if (c64Var.getVisibility() != 0 || (childAt = this.L.getChildAt(0)) == null) {
            return;
        }
        c64Var.setTranslationY((childAt.getTop() + (c64Var.getMeasuredHeight() - getMeasuredHeight())) / 2);
    }

    @Override // p22
    public final void j(ArrayList arrayList) {
        arrayList.add(this.S);
        super.j(arrayList);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        h0();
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

    public void setupBlurredSearchField(tm0 tm0Var) {
        t22 t22Var = this.U;
        if (t22Var != null) {
            t22Var.setupBlurredBackground(tm0Var.c(t22Var, u4e.a(this.c), false));
        }
    }

    @Override // qb4
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        if (i == 0) {
            this.T.setFadeAlpha(f);
        }
    }

    @Override // zxb
    public final void updateColors() {
        try {
            t22 t22Var = this.U;
            if (t22Var != null) {
                t22Var.updateColors();
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // p22
    public final void x() {
        uv7.f(this.d.N2).n(this, uv7.N);
    }

    @Override // qb4
    public final void E(float f, int i) {
    }
}
