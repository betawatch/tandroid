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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class s42 extends t22 implements fwb, zu7, ab4 {
    public final nn0 J;
    public final FrameLayout K;
    public final cv L;
    public final h42 M;
    public final HashMap N;
    public final ArrayList O;
    public boolean P;
    public final m42 Q;
    public final o42 R;
    public final n54 S;
    public final d32 T;
    public final x22 U;
    public j42 V;
    public boolean W;

    public s42(f32 f32Var, iwb iwbVar, Context context) {
        super(f32Var, iwbVar, context);
        this.J = new nn0(0, this, t63.h, 380L, false);
        this.N = new HashMap();
        this.O = new ArrayList();
        this.P = false;
        this.R = new o42(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.K = frameLayout;
        x22 x22Var = new x22(this.d, iwbVar, context);
        this.U = x22Var;
        d32 d32Var = new d32(context, this.d, new cf1((Object) x22Var, (byte) 20));
        this.T = d32Var;
        x22Var.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
        String M0 = kh6.M0(2131745431, null);
        n7 n7Var = x22Var.r;
        n7Var.setHint(M0);
        byte b = 8;
        n7Var.addTextChangedListener(new d7(this, b));
        frameLayout.addView(d32Var, k1f.g());
        FrameLayout.LayoutParams d = k1f.d(-1, 48.0f, 51, 7.0f, 8.0f, 7.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d).topMargin += this.d.T.c;
        frameLayout.addView(x22Var, d);
        n54 n54Var = new n54(context, iwbVar);
        this.S = n54Var;
        n54Var.c();
        n54Var.setText(kh6.M0(2131747893, null));
        addView(n54Var, k1f.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        cv cvVar = new cv(this, context, iwbVar, b);
        this.L = cvVar;
        setBlur3Capture(cvVar);
        this.r = true;
        this.n = true;
        cvVar.y1();
        cvVar.setClipToPadding(false);
        getContext();
        h42 h42Var = new h42(this, bm.M(9.0f), cvVar, (byte) 0);
        this.M = h42Var;
        cvVar.setLayoutManager(h42Var);
        h42Var.P = false;
        cvVar.setHorizontalScrollBarEnabled(false);
        cvVar.setVerticalScrollBarEnabled(false);
        cvVar.setClipToPadding(false);
        addView(cvVar, k1f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        m42 m42Var = new m42(this, context);
        this.Q = m42Var;
        cvVar.setAdapter(m42Var);
        lxb.l(cvVar, 21, nwb.A5, iwbVar);
        cvVar.setOnItemClickListener(new l0(this, iwbVar, (byte) 9));
        cvVar.setOnScrollListener(new y(this, (byte) 19));
        cvVar.setOnItemLongClickListener(new e42(this));
        FrameLayout.LayoutParams e = k1f.e(-1, 60, 51);
        ((ViewGroup.MarginLayoutParams) e).height += this.d.T.c;
        addView(frameLayout, e);
        dv7.f(this.d.N2).b(this, dv7.N);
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
        re9 re9Var = (re9) cvVar.H(childAt);
        if (re9Var == null) {
            return -1000;
        }
        int paddingTop = cvVar.getPaddingTop();
        if (re9Var.b() == 0 && childAt.getTop() >= 0) {
            i = childAt.getTop();
        }
        return paddingTop - i;
    }

    @Override // t22
    public final void N(int i, int i2) {
        int i3;
        f32 f32Var = this.d;
        if (f32Var.y2.J() > bm.M(20.0f)) {
            i3 = bm.M(8.0f);
            f32Var.J = false;
        } else {
            i3 = f32Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1;
            f32Var.J = true;
        }
        this.L.x1(0, i3 + f32Var.T.c, 0, this.f);
    }

    @Override // t22
    public final void T(t22 t22Var) {
        this.M.g1(0, 0);
    }

    @Override // t22
    public final void V() {
        this.L.C0(0);
    }

    @Override // t22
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
            arrayList.add(e0(hashMap.get((i42) obj)));
        }
        f32 f32Var = this.d;
        return dk.Y(f32Var.N2, f32Var.k0(), f32Var.f0() + arrayList.size(), new glc() { // from class: f42
            @Override // glc
            public final void a(Object obj2) {
                s42 s42Var = s42.this;
                j42 j42Var = s42Var.V;
                f32 f32Var2 = s42Var.d;
                String obj3 = f32Var2.j0().getText().toString();
                ((Long) obj2).getClass();
                j42Var.a(arrayList, obj3, z, i, j, z2);
                f32Var2.dismiss();
            }
        }, 0L);
    }

    @Override // t22
    public final boolean Z() {
        return false;
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.U7));
        hashSet.add(Integer.valueOf(nwb.T7));
        hashSet.add(Integer.valueOf(nwb.S7));
        hashSet.add(Integer.valueOf(nwb.R7));
        hashSet.add(Integer.valueOf(nwb.Q7));
        hashSet.add(Integer.valueOf(nwb.P7));
        hashSet.add(Integer.valueOf(nwb.O7));
        hashSet.add(Integer.valueOf(nwb.J7));
        hashSet.add(Integer.valueOf(nwb.q5));
        hashSet.add(Integer.valueOf(nwb.d7));
        hashSet.add(Integer.valueOf(nwb.i6));
    }

    public final void d0(r42 r42Var, Object obj) {
        boolean z;
        HashMap hashMap = this.N;
        if (hashMap.isEmpty() && !this.W) {
            String a0 = kh6.a0("AttachContactsSlowMode", null, 2131753963, new Object[0]);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
            String M0 = kh6.M0(R.string.AppName, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = a0;
            k10.u(null, 2131747497, alertDialog$Builder, null);
            return;
        }
        i42 a = i42.a(obj);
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
        mi2 mi2Var = r42Var.d;
        if (mi2Var.getVisibility() != 0) {
            mi2Var.setVisibility(0);
        }
        mi2Var.a(z, true);
        this.d.m1(z ? 1 : 2);
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        m42 m42Var;
        if (i != dv7.N || (m42Var = this.Q) == null) {
            return;
        }
        m42Var.f();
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
        px2 px2Var;
        String str2;
        ArrayList arrayList;
        ArrayList<TLRPC.RestrictionReason> arrayList2;
        int lastIndexOf;
        if (obj instanceof px2) {
            px2Var = (px2) obj;
            TLRPC.User user = px2Var.m;
            if (user != null) {
                str = user.first_name;
                str2 = user.last_name;
            } else {
                str = px2Var.i;
                str2 = px2Var.j;
            }
        } else {
            TLRPC.User user2 = (TLRPC.User) obj;
            px2 px2Var2 = new px2();
            str = user2.first_name;
            px2Var2.i = str;
            String str3 = user2.last_name;
            px2Var2.j = str3;
            px2Var2.e.add(user2.phone);
            px2Var2.m = user2;
            px2Var = px2Var2;
            str2 = str3;
        }
        String m = sx2.m(0, str, str2);
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        String str4 = px2Var.b;
        if (str4 != null) {
            arrayList = bm.f2(Uri.withAppendedPath(ContactsContract.Contacts.CONTENT_VCARD_URI, str4), this.d.N2, true, arrayList3, m);
        } else {
            am amVar = new am();
            amVar.c = 0;
            String str5 = "TEL;MOBILE:+" + px2Var.m.phone;
            amVar.b = str5;
            amVar.a.add(str5);
            arrayList4.add(amVar);
            arrayList = null;
        }
        TLRPC.User user3 = px2Var.m;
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
                StringBuilder sb = tL_userContact_old2.restriction_reason.isEmpty() ? new StringBuilder(tL_userContact_old2.restriction_reason.get(0).text) : new StringBuilder(String.format(Locale.US, "BEGIN:VCARD\nVERSION:3.0\nFN:%1$s\nEND:VCARD", sx2.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name)));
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
        n54 n54Var = this.S;
        if (n54Var.getVisibility() != 0 || (childAt = this.L.getChildAt(0)) == null) {
            return;
        }
        n54Var.setTranslationY((childAt.getTop() + (n54Var.getMeasuredHeight() - getMeasuredHeight())) / 2);
    }

    @Override // t22
    public int getCurrentItemTop() {
        cv cvVar = this.L;
        if (cvVar.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View childAt = cvVar.getChildAt(0);
        re9 re9Var = (re9) cvVar.H(childAt);
        int top = (childAt.getTop() - this.d.T.c) - bm.M(8.0f);
        int i = (top <= 0 || re9Var == null || re9Var.b() != 0) ? 0 : top;
        nn0 nn0Var = this.J;
        if (top < 0 || re9Var == null || re9Var.b() != 0) {
            nn0Var.a(true, true);
            top = i;
        } else {
            nn0Var.a(false, true);
        }
        this.K.setTranslationY(top);
        return bm.M(12.0f) + top;
    }

    @Override // t22
    public int getFirstOffset() {
        return bm.M(4.0f) + getListTopPadding();
    }

    @Override // t22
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
            arrayList.add(e0(hashMap.get((i42) obj)));
        }
        return arrayList;
    }

    @Override // t22
    public int getSelectedItemsCount() {
        return this.N.size();
    }

    @Override // t22
    public ArrayList<nxb> getThemeDescriptions() {
        ArrayList<nxb> arrayList = new ArrayList<>();
        arrayList.add(new nxb(this.S, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.c7));
        arrayList.add(new nxb(this.S, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.h6));
        int i = nwb.q5;
        arrayList.add(new nxb(this.L, 0, new Class[]{r42.class}, new String[]{"nameTextView"}, (Drawable[]) null, (mxb) null, i));
        return arrayList;
    }

    @Override // t22
    public final void j(ArrayList arrayList) {
        arrayList.add(this.S);
        super.j(arrayList);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        g0();
    }

    @Override // t22
    public final boolean r() {
        return this.U.h();
    }

    public void setDelegate(j42 j42Var) {
        this.V = j42Var;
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
        x22 x22Var = this.U;
        if (x22Var != null) {
            x22Var.setupBlurredBackground(sm0Var.c(x22Var, v2e.a(this.c), false));
        }
    }

    @Override // ab4
    public final void t(int i, float f, float f2, bb4 bb4Var) {
        if (i == 0) {
            this.T.setFadeAlpha(f);
        }
    }

    @Override // fwb
    public final void updateColors() {
        try {
            x22 x22Var = this.U;
            if (x22Var != null) {
                x22Var.updateColors();
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // t22
    public final void w() {
        dv7.f(this.d.N2).n(this, dv7.N);
    }

    @Override // ab4
    public final void D(float f, int i) {
    }
}
