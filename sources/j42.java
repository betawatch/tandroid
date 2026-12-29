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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class j42 extends k22 implements rle, ax7, lc4 {
    public final fo0 M;
    public final FrameLayout N;
    public final ov O;
    public final y32 P;
    public final HashMap Q;
    public final ArrayList R;
    public boolean S;
    public final d42 T;
    public final f42 U;
    public final h64 V;
    public final u22 W;
    public final o22 a0;
    public a42 b0;
    public boolean c0;

    public j42(w22 w22Var, ule uleVar, Context context) {
        super(w22Var, uleVar, context);
        this.M = new fo0(0, this, i63.h, 380L, false);
        this.Q = new HashMap();
        this.R = new ArrayList();
        this.S = false;
        this.U = new f42(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.N = frameLayout;
        o22 o22Var = new o22(this.d, uleVar, context);
        this.a0 = o22Var;
        u22 u22Var = new u22(context, this.d, new md1((Object) o22Var, (byte) 21));
        this.W = u22Var;
        o22Var.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
        String M0 = fj6.M0(2131745296, null);
        l7 l7Var = o22Var.r;
        l7Var.setHint(M0);
        l7Var.addTextChangedListener(new u(this, (byte) 10));
        frameLayout.addView(u22Var, euh.g());
        FrameLayout.LayoutParams d = euh.d(-1, 48.0f, 51, 7.0f, 8.0f, 7.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d).topMargin += this.d.W.c;
        frameLayout.addView(o22Var, d);
        h64 h64Var = new h64(context, uleVar);
        this.V = h64Var;
        h64Var.c();
        h64Var.setText(fj6.M0(2131747759, null));
        addView(h64Var, euh.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        ov ovVar = new ov(this, context, uleVar, (byte) 8);
        this.O = ovVar;
        setBlur3Capture(ovVar);
        this.r = true;
        this.n = true;
        ovVar.z1();
        ovVar.setClipToPadding(false);
        getContext();
        y32 y32Var = new y32(this, nm.M(9.0f), ovVar, (byte) 0);
        this.P = y32Var;
        ovVar.setLayoutManager(y32Var);
        y32Var.P = false;
        ovVar.setHorizontalScrollBarEnabled(false);
        ovVar.setVerticalScrollBarEnabled(false);
        ovVar.setClipToPadding(false);
        addView(ovVar, euh.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        d42 d42Var = new d42(this, context);
        this.T = d42Var;
        ovVar.setAdapter(d42Var);
        ane.l(ovVar, 21, yle.u5, uleVar);
        ovVar.setOnItemClickListener(new k0(this, uleVar, (byte) 9));
        ovVar.setOnScrollListener(new x(this, (byte) 20));
        ovVar.setOnItemLongClickListener(new v32(this));
        FrameLayout.LayoutParams e = euh.e(-1, 60, 51);
        ((ViewGroup.MarginLayoutParams) e).height += this.d.W.c;
        addView(frameLayout, e);
        ex7.f(this.d.Q2).b(this, ex7.N);
        g0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCurrentTop() {
        ov ovVar = this.O;
        if (ovVar.getChildCount() == 0) {
            return -1000;
        }
        int i = 0;
        View childAt = ovVar.getChildAt(0);
        mg9 mg9Var = (mg9) ovVar.J(childAt);
        if (mg9Var == null) {
            return -1000;
        }
        int paddingTop = ovVar.getPaddingTop();
        if (mg9Var.b() == 0 && childAt.getTop() >= 0) {
            i = childAt.getTop();
        }
        return paddingTop - i;
    }

    @Override // lc4
    public final void G(int i, float f, float f2, mc4 mc4Var) {
        if (i == 0) {
            this.W.setFadeAlpha(f);
        }
    }

    @Override // k22
    public final void M(int i, int i2) {
        int i3;
        w22 w22Var = this.d;
        if (w22Var.B2.J() > nm.M(20.0f)) {
            i3 = nm.M(8.0f);
            w22Var.M = false;
        } else {
            i3 = w22Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1;
            w22Var.M = true;
        }
        this.O.y1(0, i3 + w22Var.W.c, 0, this.f);
    }

    @Override // k22
    public final void T(k22 k22Var) {
        this.P.g1(0, 0);
    }

    @Override // k22
    public final void W() {
        this.O.E0(0);
    }

    @Override // k22
    public final boolean X(final boolean z, final int i, int i2, final long j, final boolean z2) {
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
            arrayList.add(f0(hashMap.get((z32) obj)));
        }
        w22 w22Var = this.d;
        return qk.Y(w22Var.Q2, w22Var.k0(), w22Var.f0() + arrayList.size(), new ubf() { // from class: w32
            @Override // ubf
            public final void a(Object obj2) {
                j42 j42Var = j42.this;
                a42 a42Var = j42Var.b0;
                w22 w22Var2 = j42Var.d;
                String obj3 = w22Var2.j0().getText().toString();
                ((Long) obj2).getClass();
                a42Var.p0(arrayList, obj3, z, i, j, z2);
                w22Var2.dismiss();
            }
        }, 0L);
    }

    @Override // k22
    public final boolean a0() {
        return false;
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.O7));
        hashSet.add(Integer.valueOf(yle.N7));
        hashSet.add(Integer.valueOf(yle.M7));
        hashSet.add(Integer.valueOf(yle.L7));
        hashSet.add(Integer.valueOf(yle.K7));
        hashSet.add(Integer.valueOf(yle.J7));
        hashSet.add(Integer.valueOf(yle.I7));
        hashSet.add(Integer.valueOf(yle.D7));
        hashSet.add(Integer.valueOf(yle.k5));
        hashSet.add(Integer.valueOf(yle.X6));
        hashSet.add(Integer.valueOf(yle.c6));
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        d42 d42Var;
        if (i != ex7.N || (d42Var = this.T) == null) {
            return;
        }
        d42Var.f();
    }

    public final void e0(i42 i42Var, Object obj) {
        boolean z;
        HashMap hashMap = this.Q;
        if (hashMap.isEmpty() && !this.c0) {
            String a0 = fj6.a0("AttachContactsSlowMode", null, 2131753931, new Object[0]);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
            String M0 = fj6.M0(R.string.AppName, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = a0;
            h50.v(null, 2131747363, alertDialog$Builder, null);
            return;
        }
        z32 a = z32.a(obj);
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
        ki2 ki2Var = i42Var.d;
        if (ki2Var.getVisibility() != 0) {
            ki2Var.setVisibility(0);
        }
        ki2Var.a(z, true);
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
        gx2 gx2Var;
        String str2;
        ArrayList arrayList;
        ArrayList<ooc> arrayList2;
        int lastIndexOf;
        if (obj instanceof gx2) {
            gx2Var = (gx2) obj;
            k2d k2dVar = gx2Var.m;
            if (k2dVar != null) {
                str = k2dVar.first_name;
                str2 = k2dVar.last_name;
            } else {
                str = gx2Var.i;
                str2 = gx2Var.j;
            }
        } else {
            k2d k2dVar2 = (k2d) obj;
            gx2 gx2Var2 = new gx2();
            str = k2dVar2.first_name;
            gx2Var2.i = str;
            String str3 = k2dVar2.last_name;
            gx2Var2.j = str3;
            gx2Var2.e.add(k2dVar2.phone);
            gx2Var2.m = k2dVar2;
            gx2Var = gx2Var2;
            str2 = str3;
        }
        String m = jx2.m(0, str, str2);
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        String str4 = gx2Var.b;
        if (str4 != null) {
            arrayList = nm.g2(Uri.withAppendedPath(ContactsContract.Contacts.CONTENT_VCARD_URI, str4), this.d.Q2, true, arrayList3, m);
        } else {
            mm mmVar = new mm();
            mmVar.c = 0;
            String str5 = "TEL;MOBILE:+" + gx2Var.m.phone;
            mmVar.b = str5;
            mmVar.a.add(str5);
            arrayList4.add(mmVar);
            arrayList = null;
        }
        k2d k2dVar3 = gx2Var.m;
        if (arrayList != null) {
            for (int i = 0; i < arrayList3.size(); i++) {
                mm mmVar2 = (mm) arrayList3.get(i);
                if (mmVar2.c == 0) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= arrayList4.size()) {
                            arrayList4.add(mmVar2);
                            break;
                        }
                        if (((mm) arrayList4.get(i2)).c(false).equals(mmVar2.c(false))) {
                            mmVar2.d = false;
                            break;
                        }
                        i2++;
                    }
                } else {
                    arrayList5.add(mmVar2);
                }
            }
            if (!arrayList.isEmpty()) {
                k2d k2dVar4 = (k2d) arrayList.get(0);
                arrayList2 = k2dVar4.restriction_reason;
                if (TextUtils.isEmpty(str)) {
                    str = k2dVar4.first_name;
                    str2 = k2dVar4.last_name;
                }
                TLRPC.TL_userContact_old2 tL_userContact_old2 = new TLRPC.TL_userContact_old2();
                if (k2dVar3 == null) {
                    tL_userContact_old2.id = k2dVar3.id;
                    tL_userContact_old2.access_hash = k2dVar3.access_hash;
                    tL_userContact_old2.photo = k2dVar3.photo;
                    tL_userContact_old2.status = k2dVar3.status;
                    tL_userContact_old2.first_name = k2dVar3.first_name;
                    tL_userContact_old2.last_name = k2dVar3.last_name;
                    tL_userContact_old2.phone = k2dVar3.phone;
                    if (arrayList2 != null) {
                        tL_userContact_old2.restriction_reason = arrayList2;
                    }
                } else {
                    tL_userContact_old2.first_name = str;
                    tL_userContact_old2.last_name = str2;
                }
                StringBuilder sb = tL_userContact_old2.restriction_reason.isEmpty() ? new StringBuilder(tL_userContact_old2.restriction_reason.get(0).text) : new StringBuilder(String.format(Locale.US, "BEGIN:VCARD\nVERSION:3.0\nFN:%1$s\nEND:VCARD", jx2.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name)));
                lastIndexOf = sb.lastIndexOf("END:VCARD");
                if (lastIndexOf >= 0) {
                    tL_userContact_old2.phone = null;
                    for (int size = arrayList4.size() - 1; size >= 0; size--) {
                        mm mmVar3 = (mm) arrayList4.get(size);
                        boolean z = mmVar3.d;
                        ArrayList arrayList6 = mmVar3.a;
                        if (z) {
                            if (tL_userContact_old2.phone == null) {
                                tL_userContact_old2.phone = mmVar3.c(false);
                            }
                            for (int i3 = 0; i3 < arrayList6.size(); i3++) {
                                sb.insert(lastIndexOf, ((String) arrayList6.get(i3)) + "\n");
                            }
                        }
                    }
                    for (int size2 = arrayList5.size() - 1; size2 >= 0; size2--) {
                        mm mmVar4 = (mm) arrayList5.get(size2);
                        boolean z2 = mmVar4.d;
                        ArrayList arrayList7 = mmVar4.a;
                        if (z2) {
                            for (int size3 = arrayList7.size() - 1; size3 >= 0; size3 += -1) {
                                sb.insert(lastIndexOf, ((String) arrayList7.get(size3)) + "\n");
                            }
                        }
                    }
                    tL_userContact_old2.restriction_reason.clear();
                    ooc oocVar = new ooc();
                    oocVar.text = sb.toString();
                    oocVar.reason = "";
                    oocVar.platform = "";
                    tL_userContact_old2.restriction_reason.add(oocVar);
                }
                return tL_userContact_old2;
            }
        }
        arrayList2 = null;
        TLRPC.TL_userContact_old2 tL_userContact_old22 = new TLRPC.TL_userContact_old2();
        if (k2dVar3 == null) {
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

    @Override // k22
    public int getCurrentItemTop() {
        ov ovVar = this.O;
        if (ovVar.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View childAt = ovVar.getChildAt(0);
        mg9 mg9Var = (mg9) ovVar.J(childAt);
        int top = (childAt.getTop() - this.d.W.c) - nm.M(8.0f);
        int i = (top <= 0 || mg9Var == null || mg9Var.b() != 0) ? 0 : top;
        fo0 fo0Var = this.M;
        if (top < 0 || mg9Var == null || mg9Var.b() != 0) {
            fo0Var.a(true, true);
            top = i;
        } else {
            fo0Var.a(false, true);
        }
        this.N.setTranslationY(top);
        return nm.M(12.0f) + top;
    }

    @Override // k22
    public int getFirstOffset() {
        return nm.M(4.0f) + getListTopPadding();
    }

    @Override // k22
    public int getListTopPadding() {
        return this.O.getPaddingTop();
    }

    public ArrayList<k2d> getSelected() {
        HashMap hashMap = this.Q;
        ArrayList<k2d> arrayList = new ArrayList<>(hashMap.size());
        ArrayList arrayList2 = this.R;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(f0(hashMap.get((z32) obj)));
        }
        return arrayList;
    }

    @Override // k22
    public int getSelectedItemsCount() {
        return this.Q.size();
    }

    @Override // k22
    public ArrayList<cne> getThemeDescriptions() {
        ArrayList<cne> arrayList = new ArrayList<>();
        arrayList.add(new cne(this.V, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.W6));
        arrayList.add(new cne(this.V, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.b6));
        int i = yle.k5;
        arrayList.add(new cne(this.O, 0, new Class[]{i42.class}, new String[]{"nameTextView"}, (Drawable[]) null, (bne) null, i));
        return arrayList;
    }

    public final void h0() {
        View childAt;
        h64 h64Var = this.V;
        if (h64Var.getVisibility() != 0 || (childAt = this.O.getChildAt(0)) == null) {
            return;
        }
        h64Var.setTranslationY((childAt.getTop() + (h64Var.getMeasuredHeight() - getMeasuredHeight())) / 2);
    }

    @Override // k22
    public final void j(ArrayList arrayList) {
        arrayList.add(this.V);
        super.j(arrayList);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        h0();
    }

    @Override // k22
    public final boolean s() {
        return this.a0.h();
    }

    public void setDelegate(a42 a42Var) {
        this.b0 = a42Var;
    }

    public void setMultipleSelectionAllowed(boolean z) {
        this.c0 = z;
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    public void setupBlurredSearchField(kn0 kn0Var) {
        o22 o22Var = this.a0;
        if (o22Var != null) {
            o22Var.setupBlurredBackground(kn0Var.c(o22Var, awg.a(this.c), false));
        }
    }

    @Override // rle
    public final void updateColors() {
        try {
            o22 o22Var = this.a0;
            if (o22Var != null) {
                o22Var.updateColors();
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // k22
    public final void w() {
        ex7.f(this.d.Q2).n(this, ex7.N);
    }

    @Override // lc4
    public final void V(float f, int i) {
    }
}
