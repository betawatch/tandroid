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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class s22 extends t02 implements xue, fq7, s84 {
    public final wn0 M;
    public final FrameLayout N;
    public final pv O;
    public final h22 P;
    public final HashMap Q;
    public final ArrayList R;
    public boolean S;
    public final m22 T;
    public final o22 U;
    public final q24 V;
    public final d12 W;
    public final x02 a0;
    public j22 b0;
    public boolean c0;

    public s22(f12 f12Var, ave aveVar, Context context) {
        super(f12Var, aveVar, context);
        this.M = new wn0(0, this, q33.h, 380L, false);
        this.Q = new HashMap();
        this.R = new ArrayList();
        this.S = false;
        this.U = new o22(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.N = frameLayout;
        x02 x02Var = new x02(this.d, aveVar, context);
        this.a0 = x02Var;
        d12 d12Var = new d12(context, this.d, new rc1((Object) x02Var, (byte) 21));
        this.W = d12Var;
        x02Var.setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(4.0f), pm.M(4.0f));
        String M0 = md6.M0(2131745296, null);
        n7 n7Var = x02Var.r;
        n7Var.setHint(M0);
        n7Var.addTextChangedListener(new u(this, (byte) 11));
        frameLayout.addView(d12Var, f2i.g());
        FrameLayout.LayoutParams d = f2i.d(-1, 48.0f, 51, 7.0f, 8.0f, 7.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d).topMargin += this.d.W.c;
        frameLayout.addView(x02Var, d);
        q24 q24Var = new q24(context, aveVar);
        this.V = q24Var;
        q24Var.c();
        q24Var.setText(md6.M0(2131747759, null));
        addView(q24Var, f2i.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        pv pvVar = new pv(this, context, aveVar, (byte) 8);
        this.O = pvVar;
        setBlur3Capture(pvVar);
        this.r = true;
        this.n = true;
        pvVar.z1();
        pvVar.setClipToPadding(false);
        getContext();
        h22 h22Var = new h22(this, pm.M(9.0f), pvVar, (byte) 0);
        this.P = h22Var;
        pvVar.setLayoutManager(h22Var);
        h22Var.P = false;
        pvVar.setHorizontalScrollBarEnabled(false);
        pvVar.setVerticalScrollBarEnabled(false);
        pvVar.setClipToPadding(false);
        addView(pvVar, f2i.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        m22 m22Var = new m22(this, context);
        this.T = m22Var;
        pvVar.setAdapter(m22Var);
        fwe.l(pvVar, 21, eve.u5, aveVar);
        pvVar.setOnItemClickListener(new k0(this, aveVar, (byte) 9));
        pvVar.setOnScrollListener(new x(this, (byte) 20));
        pvVar.setOnItemLongClickListener(new e22(this));
        FrameLayout.LayoutParams e = f2i.e(-1, 60, 51);
        ((ViewGroup.MarginLayoutParams) e).height += this.d.W.c;
        addView(frameLayout, e);
        jq7.f(this.d.Q2).b(this, jq7.N);
        g0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCurrentTop() {
        pv pvVar = this.O;
        if (pvVar.getChildCount() == 0) {
            return -1000;
        }
        int i = 0;
        View childAt = pvVar.getChildAt(0);
        k79 k79Var = (k79) pvVar.J(childAt);
        if (k79Var == null) {
            return -1000;
        }
        int paddingTop = pvVar.getPaddingTop();
        if (k79Var.b() == 0 && childAt.getTop() >= 0) {
            i = childAt.getTop();
        }
        return paddingTop - i;
    }

    @Override // s84
    public final void K(int i, float f, float f2, t84 t84Var) {
        if (i == 0) {
            this.W.setFadeAlpha(f);
        }
    }

    @Override // t02
    public final void M(int i, int i2) {
        int i3;
        f12 f12Var = this.d;
        if (f12Var.B2.J() > pm.M(20.0f)) {
            i3 = pm.M(8.0f);
            f12Var.M = false;
        } else {
            i3 = f12Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1;
            f12Var.M = true;
        }
        this.O.y1(0, i3 + f12Var.W.c, 0, this.f);
    }

    @Override // t02
    public final void T(t02 t02Var) {
        this.P.g1(0, 0);
    }

    @Override // t02
    public final void V() {
        this.O.E0(0);
    }

    @Override // t02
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
            arrayList.add(e0(hashMap.get((i22) obj)));
        }
        f12 f12Var = this.d;
        return sk.Y(f12Var.Q2, f12Var.k0(), f12Var.e0() + arrayList.size(), new xjf() { // from class: f22
            @Override // xjf
            public final void a(Object obj2) {
                s22 s22Var = s22.this;
                j22 j22Var = s22Var.b0;
                f12 f12Var2 = s22Var.d;
                String obj3 = f12Var2.j0().getText().toString();
                ((Long) obj2).getClass();
                j22Var.k(arrayList, obj3, z, i, j, z2);
                f12Var2.dismiss();
            }
        }, 0L);
    }

    @Override // t02
    public final boolean Z() {
        return false;
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.O7));
        hashSet.add(Integer.valueOf(eve.N7));
        hashSet.add(Integer.valueOf(eve.M7));
        hashSet.add(Integer.valueOf(eve.L7));
        hashSet.add(Integer.valueOf(eve.K7));
        hashSet.add(Integer.valueOf(eve.J7));
        hashSet.add(Integer.valueOf(eve.I7));
        hashSet.add(Integer.valueOf(eve.D7));
        hashSet.add(Integer.valueOf(eve.k5));
        hashSet.add(Integer.valueOf(eve.X6));
        hashSet.add(Integer.valueOf(eve.c6));
    }

    public final void d0(r22 r22Var, Object obj) {
        boolean z;
        HashMap hashMap = this.Q;
        if (hashMap.isEmpty() && !this.c0) {
            String a0 = md6.a0("AttachContactsSlowMode", null, 2131753931, new Object[0]);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
            String M0 = md6.M0(R.string.AppName, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = a0;
            b50.v(null, 2131747363, alertDialog$Builder, null);
            return;
        }
        i22 a = i22.a(obj);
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
        cg2 cg2Var = r22Var.d;
        if (cg2Var.getVisibility() != 0) {
            cg2Var.setVisibility(0);
        }
        cg2Var.a(z, true);
        this.d.m1(z ? 1 : 2);
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        m22 m22Var;
        if (i != jq7.N || (m22Var = this.T) == null) {
            return;
        }
        m22Var.f();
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
        tu2 tu2Var;
        String str2;
        ArrayList arrayList;
        ArrayList<nrc> arrayList2;
        int lastIndexOf;
        if (obj instanceof tu2) {
            tu2Var = (tu2) obj;
            w8d w8dVar = tu2Var.m;
            if (w8dVar != null) {
                str = w8dVar.first_name;
                str2 = w8dVar.last_name;
            } else {
                str = tu2Var.i;
                str2 = tu2Var.j;
            }
        } else {
            w8d w8dVar2 = (w8d) obj;
            tu2 tu2Var2 = new tu2();
            str = w8dVar2.first_name;
            tu2Var2.i = str;
            String str3 = w8dVar2.last_name;
            tu2Var2.j = str3;
            tu2Var2.e.add(w8dVar2.phone);
            tu2Var2.m = w8dVar2;
            tu2Var = tu2Var2;
            str2 = str3;
        }
        String m = wu2.m(0, str, str2);
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        String str4 = tu2Var.b;
        if (str4 != null) {
            arrayList = pm.g2(Uri.withAppendedPath(ContactsContract.Contacts.CONTENT_VCARD_URI, str4), this.d.Q2, true, arrayList3, m);
        } else {
            om omVar = new om();
            omVar.c = 0;
            String str5 = "TEL;MOBILE:+" + tu2Var.m.phone;
            omVar.b = str5;
            omVar.a.add(str5);
            arrayList4.add(omVar);
            arrayList = null;
        }
        w8d w8dVar3 = tu2Var.m;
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
                w8d w8dVar4 = (w8d) arrayList.get(0);
                arrayList2 = w8dVar4.restriction_reason;
                if (TextUtils.isEmpty(str)) {
                    str = w8dVar4.first_name;
                    str2 = w8dVar4.last_name;
                }
                TLRPC.TL_userContact_old2 tL_userContact_old2 = new TLRPC.TL_userContact_old2();
                if (w8dVar3 == null) {
                    tL_userContact_old2.id = w8dVar3.id;
                    tL_userContact_old2.access_hash = w8dVar3.access_hash;
                    tL_userContact_old2.photo = w8dVar3.photo;
                    tL_userContact_old2.status = w8dVar3.status;
                    tL_userContact_old2.first_name = w8dVar3.first_name;
                    tL_userContact_old2.last_name = w8dVar3.last_name;
                    tL_userContact_old2.phone = w8dVar3.phone;
                    if (arrayList2 != null) {
                        tL_userContact_old2.restriction_reason = arrayList2;
                    }
                } else {
                    tL_userContact_old2.first_name = str;
                    tL_userContact_old2.last_name = str2;
                }
                StringBuilder sb = tL_userContact_old2.restriction_reason.isEmpty() ? new StringBuilder(tL_userContact_old2.restriction_reason.get(0).text) : new StringBuilder(String.format(Locale.US, "BEGIN:VCARD\nVERSION:3.0\nFN:%1$s\nEND:VCARD", wu2.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name)));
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
                    nrc nrcVar = new nrc();
                    nrcVar.text = sb.toString();
                    nrcVar.reason = "";
                    nrcVar.platform = "";
                    tL_userContact_old2.restriction_reason.add(nrcVar);
                }
                return tL_userContact_old2;
            }
        }
        arrayList2 = null;
        TLRPC.TL_userContact_old2 tL_userContact_old22 = new TLRPC.TL_userContact_old2();
        if (w8dVar3 == null) {
        }
        if (tL_userContact_old22.restriction_reason.isEmpty()) {
        }
        lastIndexOf = sb.lastIndexOf("END:VCARD");
        if (lastIndexOf >= 0) {
        }
        return tL_userContact_old22;
    }

    public final void g0() {
        this.V.setVisibility(this.O.getAdapter().b() == 2 ? 0 : 8);
        h0();
    }

    @Override // t02
    public int getCurrentItemTop() {
        pv pvVar = this.O;
        if (pvVar.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View childAt = pvVar.getChildAt(0);
        k79 k79Var = (k79) pvVar.J(childAt);
        int top = (childAt.getTop() - this.d.W.c) - pm.M(8.0f);
        int i = (top <= 0 || k79Var == null || k79Var.b() != 0) ? 0 : top;
        wn0 wn0Var = this.M;
        if (top < 0 || k79Var == null || k79Var.b() != 0) {
            wn0Var.a(true, true);
            top = i;
        } else {
            wn0Var.a(false, true);
        }
        this.N.setTranslationY(top);
        return pm.M(12.0f) + top;
    }

    @Override // t02
    public int getFirstOffset() {
        return pm.M(4.0f) + getListTopPadding();
    }

    @Override // t02
    public int getListTopPadding() {
        return this.O.getPaddingTop();
    }

    public ArrayList<w8d> getSelected() {
        HashMap hashMap = this.Q;
        ArrayList<w8d> arrayList = new ArrayList<>(hashMap.size());
        ArrayList arrayList2 = this.R;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(e0(hashMap.get((i22) obj)));
        }
        return arrayList;
    }

    @Override // t02
    public int getSelectedItemsCount() {
        return this.Q.size();
    }

    @Override // t02
    public ArrayList<hwe> getThemeDescriptions() {
        ArrayList<hwe> arrayList = new ArrayList<>();
        arrayList.add(new hwe(this.V, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.W6));
        arrayList.add(new hwe(this.V, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.b6));
        int i = eve.k5;
        arrayList.add(new hwe(this.O, 0, new Class[]{r22.class}, new String[]{"nameTextView"}, (Drawable[]) null, (gwe) null, i));
        return arrayList;
    }

    public final void h0() {
        View childAt;
        q24 q24Var = this.V;
        if (q24Var.getVisibility() != 0 || (childAt = this.O.getChildAt(0)) == null) {
            return;
        }
        q24Var.setTranslationY((childAt.getTop() + (q24Var.getMeasuredHeight() - getMeasuredHeight())) / 2);
    }

    @Override // t02
    public final void j(ArrayList arrayList) {
        arrayList.add(this.V);
        super.j(arrayList);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        h0();
    }

    @Override // t02
    public final boolean s() {
        return this.a0.h();
    }

    public void setDelegate(j22 j22Var) {
        this.b0 = j22Var;
    }

    public void setMultipleSelectionAllowed(boolean z) {
        this.c0 = z;
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    public void setupBlurredSearchField(bn0 bn0Var) {
        x02 x02Var = this.a0;
        if (x02Var != null) {
            x02Var.setupBlurredBackground(bn0Var.c(x02Var, n3h.a(this.c), false));
        }
    }

    @Override // xue
    public final void updateColors() {
        try {
            x02 x02Var = this.a0;
            if (x02Var != null) {
                x02Var.updateColors();
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // t02
    public final void w() {
        jq7.f(this.d.Q2).n(this, jq7.N);
    }

    @Override // s84
    public final void f0(float f, int i) {
    }
}
