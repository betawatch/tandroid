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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class f32 extends g12 implements tue, ss7, ka4 {
    public final zn0 M;
    public final FrameLayout N;
    public final pv O;
    public final u22 P;
    public final HashMap Q;
    public final ArrayList R;
    public boolean S;
    public final z22 T;
    public final b32 U;
    public final j44 V;
    public final q12 W;
    public final k12 a0;
    public w22 b0;
    public boolean c0;

    public f32(s12 s12Var, wue wueVar, Context context) {
        super(s12Var, wueVar, context);
        this.M = new zn0(0, this, t43.h, 380L, false);
        this.Q = new HashMap();
        this.R = new ArrayList();
        this.S = false;
        this.U = new b32(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.N = frameLayout;
        k12 k12Var = new k12(this.d, wueVar, context);
        this.a0 = k12Var;
        q12 q12Var = new q12(context, this.d, new xc1((Object) k12Var, (byte) 21));
        this.W = q12Var;
        k12Var.setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(4.0f), pm.M(4.0f));
        String M0 = rf6.M0(2131745296, null);
        n7 n7Var = k12Var.r;
        n7Var.setHint(M0);
        n7Var.addTextChangedListener(new u(this, (byte) 11));
        frameLayout.addView(q12Var, g2i.g());
        FrameLayout.LayoutParams d = g2i.d(-1, 48.0f, 51, 7.0f, 8.0f, 7.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d).topMargin += this.d.W.c;
        frameLayout.addView(k12Var, d);
        j44 j44Var = new j44(context, wueVar);
        this.V = j44Var;
        j44Var.c();
        j44Var.setText(rf6.M0(2131747759, null));
        addView(j44Var, g2i.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        pv pvVar = new pv(this, context, wueVar, (byte) 8);
        this.O = pvVar;
        setBlur3Capture(pvVar);
        this.r = true;
        this.n = true;
        pvVar.z1();
        pvVar.setClipToPadding(false);
        getContext();
        u22 u22Var = new u22(this, pm.M(9.0f), pvVar, (byte) 0);
        this.P = u22Var;
        pvVar.setLayoutManager(u22Var);
        u22Var.P = false;
        pvVar.setHorizontalScrollBarEnabled(false);
        pvVar.setVerticalScrollBarEnabled(false);
        pvVar.setClipToPadding(false);
        addView(pvVar, g2i.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        z22 z22Var = new z22(this, context);
        this.T = z22Var;
        pvVar.setAdapter(z22Var);
        bwe.l(pvVar, 21, ave.u5, wueVar);
        pvVar.setOnItemClickListener(new k0(this, wueVar, (byte) 9));
        pvVar.setOnScrollListener(new x(this, (byte) 20));
        pvVar.setOnItemLongClickListener(new r22(this));
        FrameLayout.LayoutParams e = g2i.e(-1, 60, 51);
        ((ViewGroup.MarginLayoutParams) e).height += this.d.W.c;
        addView(frameLayout, e);
        ws7.f(this.d.Q2).b(this, ws7.N);
        f0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCurrentTop() {
        pv pvVar = this.O;
        if (pvVar.getChildCount() == 0) {
            return -1000;
        }
        int i = 0;
        View childAt = pvVar.getChildAt(0);
        bb9 bb9Var = (bb9) pvVar.J(childAt);
        if (bb9Var == null) {
            return -1000;
        }
        int paddingTop = pvVar.getPaddingTop();
        if (bb9Var.b() == 0 && childAt.getTop() >= 0) {
            i = childAt.getTop();
        }
        return paddingTop - i;
    }

    @Override // g12
    public final void L(int i, int i2) {
        int i3;
        s12 s12Var = this.d;
        if (s12Var.B2.J() > pm.M(20.0f)) {
            i3 = pm.M(8.0f);
            s12Var.M = false;
        } else {
            i3 = s12Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1;
            s12Var.M = true;
        }
        this.O.y1(0, i3 + s12Var.W.c, 0, this.f);
    }

    @Override // ka4
    public final void Q(int i, float f, float f2, la4 la4Var) {
        if (i == 0) {
            this.W.setFadeAlpha(f);
        }
    }

    @Override // g12
    public final void T(g12 g12Var) {
        this.P.g1(0, 0);
    }

    @Override // g12
    public final void V() {
        this.O.E0(0);
    }

    @Override // g12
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
            arrayList.add(e0(hashMap.get((v22) obj)));
        }
        s12 s12Var = this.d;
        return sk.Y(s12Var.Q2, s12Var.j0(), s12Var.e0() + arrayList.size(), new yjf() { // from class: s22
            @Override // yjf
            public final void a(Object obj2) {
                f32 f32Var = f32.this;
                w22 w22Var = f32Var.b0;
                s12 s12Var2 = f32Var.d;
                String obj3 = s12Var2.i0().getText().toString();
                ((Long) obj2).getClass();
                w22Var.a(arrayList, obj3, z, i, j, z2);
                s12Var2.dismiss();
            }
        }, 0L);
    }

    @Override // g12
    public final boolean Z() {
        return false;
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.O7));
        hashSet.add(Integer.valueOf(ave.N7));
        hashSet.add(Integer.valueOf(ave.M7));
        hashSet.add(Integer.valueOf(ave.L7));
        hashSet.add(Integer.valueOf(ave.K7));
        hashSet.add(Integer.valueOf(ave.J7));
        hashSet.add(Integer.valueOf(ave.I7));
        hashSet.add(Integer.valueOf(ave.D7));
        hashSet.add(Integer.valueOf(ave.k5));
        hashSet.add(Integer.valueOf(ave.X6));
        hashSet.add(Integer.valueOf(ave.c6));
    }

    public final void d0(e32 e32Var, Object obj) {
        boolean z;
        HashMap hashMap = this.Q;
        if (hashMap.isEmpty() && !this.c0) {
            String a0 = rf6.a0("AttachContactsSlowMode", null, 2131753931, new Object[0]);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
            String M0 = rf6.M0(R.string.AppName, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = a0;
            c50.v(null, 2131747363, alertDialog$Builder, null);
            return;
        }
        v22 a = v22.a(obj);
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
        xg2 xg2Var = e32Var.d;
        if (xg2Var.getVisibility() != 0) {
            xg2Var.setVisibility(0);
        }
        xg2Var.a(z, true);
        this.d.m1(z ? 1 : 2);
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        z22 z22Var;
        if (i != ws7.N || (z22Var = this.T) == null) {
            return;
        }
        z22Var.f();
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
        rv2 rv2Var;
        String str2;
        ArrayList arrayList;
        ArrayList<rrc> arrayList2;
        int lastIndexOf;
        if (obj instanceof rv2) {
            rv2Var = (rv2) obj;
            s8d s8dVar = rv2Var.m;
            if (s8dVar != null) {
                str = s8dVar.first_name;
                str2 = s8dVar.last_name;
            } else {
                str = rv2Var.i;
                str2 = rv2Var.j;
            }
        } else {
            s8d s8dVar2 = (s8d) obj;
            rv2 rv2Var2 = new rv2();
            str = s8dVar2.first_name;
            rv2Var2.i = str;
            String str3 = s8dVar2.last_name;
            rv2Var2.j = str3;
            rv2Var2.e.add(s8dVar2.phone);
            rv2Var2.m = s8dVar2;
            rv2Var = rv2Var2;
            str2 = str3;
        }
        String m = uv2.m(0, str, str2);
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        String str4 = rv2Var.b;
        if (str4 != null) {
            arrayList = pm.g2(Uri.withAppendedPath(ContactsContract.Contacts.CONTENT_VCARD_URI, str4), this.d.Q2, true, arrayList3, m);
        } else {
            om omVar = new om();
            omVar.c = 0;
            String str5 = "TEL;MOBILE:+" + rv2Var.m.phone;
            omVar.b = str5;
            omVar.a.add(str5);
            arrayList4.add(omVar);
            arrayList = null;
        }
        s8d s8dVar3 = rv2Var.m;
        if (arrayList != null) {
            for (int i = 0; i < arrayList3.size(); i++) {
                om omVar2 = (om) arrayList3.get(i);
                if (omVar2.c == 0) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= arrayList4.size()) {
                            arrayList4.add(omVar2);
                            break;
                        }
                        if (((om) arrayList4.get(i2)).c(false).equals(omVar2.c(false))) {
                            omVar2.d = false;
                            break;
                        }
                        i2++;
                    }
                } else {
                    arrayList5.add(omVar2);
                }
            }
            if (!arrayList.isEmpty()) {
                s8d s8dVar4 = (s8d) arrayList.get(0);
                arrayList2 = s8dVar4.restriction_reason;
                if (TextUtils.isEmpty(str)) {
                    str = s8dVar4.first_name;
                    str2 = s8dVar4.last_name;
                }
                TLRPC.TL_userContact_old2 tL_userContact_old2 = new TLRPC.TL_userContact_old2();
                if (s8dVar3 == null) {
                    tL_userContact_old2.id = s8dVar3.id;
                    tL_userContact_old2.access_hash = s8dVar3.access_hash;
                    tL_userContact_old2.photo = s8dVar3.photo;
                    tL_userContact_old2.status = s8dVar3.status;
                    tL_userContact_old2.first_name = s8dVar3.first_name;
                    tL_userContact_old2.last_name = s8dVar3.last_name;
                    tL_userContact_old2.phone = s8dVar3.phone;
                    if (arrayList2 != null) {
                        tL_userContact_old2.restriction_reason = arrayList2;
                    }
                } else {
                    tL_userContact_old2.first_name = str;
                    tL_userContact_old2.last_name = str2;
                }
                StringBuilder sb = tL_userContact_old2.restriction_reason.isEmpty() ? new StringBuilder(tL_userContact_old2.restriction_reason.get(0).text) : new StringBuilder(String.format(Locale.US, "BEGIN:VCARD\nVERSION:3.0\nFN:%1$s\nEND:VCARD", uv2.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name)));
                lastIndexOf = sb.lastIndexOf("END:VCARD");
                if (lastIndexOf >= 0) {
                    tL_userContact_old2.phone = null;
                    for (int size = arrayList4.size() - 1; size >= 0; size--) {
                        om omVar3 = (om) arrayList4.get(size);
                        boolean z = omVar3.d;
                        ArrayList arrayList6 = omVar3.a;
                        if (z) {
                            if (tL_userContact_old2.phone == null) {
                                tL_userContact_old2.phone = omVar3.c(false);
                            }
                            for (int i3 = 0; i3 < arrayList6.size(); i3++) {
                                sb.insert(lastIndexOf, ((String) arrayList6.get(i3)) + "\n");
                            }
                        }
                    }
                    for (int size2 = arrayList5.size() - 1; size2 >= 0; size2--) {
                        om omVar4 = (om) arrayList5.get(size2);
                        boolean z2 = omVar4.d;
                        ArrayList arrayList7 = omVar4.a;
                        if (z2) {
                            for (int size3 = arrayList7.size() - 1; size3 >= 0; size3 += -1) {
                                sb.insert(lastIndexOf, ((String) arrayList7.get(size3)) + "\n");
                            }
                        }
                    }
                    tL_userContact_old2.restriction_reason.clear();
                    rrc rrcVar = new rrc();
                    rrcVar.text = sb.toString();
                    rrcVar.reason = "";
                    rrcVar.platform = "";
                    tL_userContact_old2.restriction_reason.add(rrcVar);
                }
                return tL_userContact_old2;
            }
        }
        arrayList2 = null;
        TLRPC.TL_userContact_old2 tL_userContact_old22 = new TLRPC.TL_userContact_old2();
        if (s8dVar3 == null) {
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
        j44 j44Var = this.V;
        if (j44Var.getVisibility() != 0 || (childAt = this.O.getChildAt(0)) == null) {
            return;
        }
        j44Var.setTranslationY((childAt.getTop() + (j44Var.getMeasuredHeight() - getMeasuredHeight())) / 2);
    }

    @Override // g12
    public int getCurrentItemTop() {
        pv pvVar = this.O;
        if (pvVar.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View childAt = pvVar.getChildAt(0);
        bb9 bb9Var = (bb9) pvVar.J(childAt);
        int top = (childAt.getTop() - this.d.W.c) - pm.M(8.0f);
        int i = (top <= 0 || bb9Var == null || bb9Var.b() != 0) ? 0 : top;
        zn0 zn0Var = this.M;
        if (top < 0 || bb9Var == null || bb9Var.b() != 0) {
            zn0Var.a(true, true);
            top = i;
        } else {
            zn0Var.a(false, true);
        }
        this.N.setTranslationY(top);
        return pm.M(12.0f) + top;
    }

    @Override // g12
    public int getFirstOffset() {
        return pm.M(4.0f) + getListTopPadding();
    }

    @Override // g12
    public int getListTopPadding() {
        return this.O.getPaddingTop();
    }

    public ArrayList<s8d> getSelected() {
        HashMap hashMap = this.Q;
        ArrayList<s8d> arrayList = new ArrayList<>(hashMap.size());
        ArrayList arrayList2 = this.R;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(e0(hashMap.get((v22) obj)));
        }
        return arrayList;
    }

    @Override // g12
    public int getSelectedItemsCount() {
        return this.Q.size();
    }

    @Override // g12
    public ArrayList<dwe> getThemeDescriptions() {
        ArrayList<dwe> arrayList = new ArrayList<>();
        arrayList.add(new dwe(this.V, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.W6));
        arrayList.add(new dwe(this.V, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.b6));
        int i = ave.k5;
        arrayList.add(new dwe(this.O, 0, new Class[]{e32.class}, new String[]{"nameTextView"}, (Drawable[]) null, (cwe) null, i));
        return arrayList;
    }

    @Override // g12
    public final void j(ArrayList arrayList) {
        arrayList.add(this.V);
        super.j(arrayList);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        g0();
    }

    @Override // g12
    public final boolean s() {
        return this.a0.h();
    }

    public void setDelegate(w22 w22Var) {
        this.b0 = w22Var;
    }

    public void setMultipleSelectionAllowed(boolean z) {
        this.c0 = z;
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    public void setupBlurredSearchField(en0 en0Var) {
        k12 k12Var = this.a0;
        if (k12Var != null) {
            k12Var.setupBlurredBackground(en0Var.c(k12Var, u3h.a(this.c), false));
        }
    }

    @Override // tue
    public final void updateColors() {
        try {
            k12 k12Var = this.a0;
            if (k12Var != null) {
                k12Var.updateColors();
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // g12
    public final void w() {
        ws7.f(this.d.Q2).n(this, ws7.N);
    }

    @Override // ka4
    public final void G0(float f, int i) {
    }
}
