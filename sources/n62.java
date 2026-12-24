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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class n62 extends o42 implements e8c, f38, hg4 {
    public final fp0 M;
    public final FrameLayout N;
    public final ew O;
    public final c62 P;
    public final HashMap Q;
    public final ArrayList R;
    public boolean S;
    public final h62 T;
    public final j62 U;
    public final ca4 V;
    public final y42 W;
    public final s42 a0;
    public e62 b0;
    public boolean c0;

    public n62(a52 a52Var, h8c h8cVar, Context context) {
        super(a52Var, h8cVar, context);
        this.M = new fp0(0, this, m93.h, 380L, false);
        this.Q = new HashMap();
        this.R = new ArrayList();
        this.S = false;
        this.U = new j62(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.N = frameLayout;
        s42 s42Var = new s42(this.d, h8cVar, context);
        this.a0 = s42Var;
        y42 y42Var = new y42(context, this.d, new af1((Object) s42Var, (byte) 21));
        this.W = y42Var;
        s42Var.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
        String M0 = xo6.M0(2131745326, null);
        n7 n7Var = s42Var.r;
        n7Var.setHint(M0);
        byte b = 8;
        n7Var.addTextChangedListener(new d7(this, b));
        frameLayout.addView(y42Var, mgf.g());
        FrameLayout.LayoutParams d = mgf.d(-1, 48.0f, 51, 7.0f, 8.0f, 7.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d).topMargin += this.d.W.c;
        frameLayout.addView(s42Var, d);
        ca4 ca4Var = new ca4(context, h8cVar);
        this.V = ca4Var;
        ca4Var.c();
        ca4Var.setText(xo6.M0(2131747789, null));
        addView(ca4Var, mgf.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        ew ewVar = new ew(this, context, h8cVar, b);
        this.O = ewVar;
        setBlur3Capture(ewVar);
        this.r = true;
        this.n = true;
        ewVar.z1();
        ewVar.setClipToPadding(false);
        getContext();
        c62 c62Var = new c62(this, cn.M(9.0f), ewVar, (byte) 0);
        this.P = c62Var;
        ewVar.setLayoutManager(c62Var);
        c62Var.P = false;
        ewVar.setHorizontalScrollBarEnabled(false);
        ewVar.setVerticalScrollBarEnabled(false);
        ewVar.setClipToPadding(false);
        addView(ewVar, mgf.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        h62 h62Var = new h62(this, context);
        this.T = h62Var;
        ewVar.setAdapter(h62Var);
        n9c.l(ewVar, 21, l8c.u5, h8cVar);
        ewVar.setOnItemClickListener(new k0(this, h8cVar, (byte) 9));
        ewVar.setOnScrollListener(new x(this, (byte) 20));
        ewVar.setOnItemLongClickListener(new z52(this));
        FrameLayout.LayoutParams e = mgf.e(-1, 60, 51);
        ((ViewGroup.MarginLayoutParams) e).height += this.d.W.c;
        addView(frameLayout, e);
        j38.f(this.d.Q2).b(this, j38.N);
        f0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCurrentTop() {
        ew ewVar = this.O;
        if (ewVar.getChildCount() == 0) {
            return -1000;
        }
        int i = 0;
        View childAt = ewVar.getChildAt(0);
        eo9 eo9Var = (eo9) ewVar.J(childAt);
        if (eo9Var == null) {
            return -1000;
        }
        int paddingTop = ewVar.getPaddingTop();
        if (eo9Var.b() == 0 && childAt.getTop() >= 0) {
            i = childAt.getTop();
        }
        return paddingTop - i;
    }

    @Override // o42
    public final void M(int i, int i2) {
        int i3;
        a52 a52Var = this.d;
        if (a52Var.B2.J() > cn.M(20.0f)) {
            i3 = cn.M(8.0f);
            a52Var.M = false;
        } else {
            i3 = a52Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1;
            a52Var.M = true;
        }
        this.O.y1(0, i3 + a52Var.W.c, 0, this.f);
    }

    @Override // o42
    public final void T(o42 o42Var) {
        this.P.g1(0, 0);
    }

    @Override // o42
    public final void V() {
        this.O.E0(0);
    }

    @Override // o42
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
            arrayList.add(e0(hashMap.get((d62) obj)));
        }
        a52 a52Var = this.d;
        return el.Y(a52Var.Q2, a52Var.j0(), a52Var.e0() + arrayList.size(), new kyc() { // from class: a62
            @Override // kyc
            public final void a(Object obj2) {
                n62 n62Var = n62.this;
                e62 e62Var = n62Var.b0;
                a52 a52Var2 = n62Var.d;
                String obj3 = a52Var2.i0().getText().toString();
                ((Long) obj2).getClass();
                e62Var.a(arrayList, obj3, z, i, j, z2);
                a52Var2.dismiss();
            }
        }, 0L);
    }

    @Override // o42
    public final boolean Z() {
        return false;
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.O7));
        hashSet.add(Integer.valueOf(l8c.N7));
        hashSet.add(Integer.valueOf(l8c.M7));
        hashSet.add(Integer.valueOf(l8c.L7));
        hashSet.add(Integer.valueOf(l8c.K7));
        hashSet.add(Integer.valueOf(l8c.J7));
        hashSet.add(Integer.valueOf(l8c.I7));
        hashSet.add(Integer.valueOf(l8c.D7));
        hashSet.add(Integer.valueOf(l8c.k5));
        hashSet.add(Integer.valueOf(l8c.X6));
        hashSet.add(Integer.valueOf(l8c.c6));
    }

    public final void d0(m62 m62Var, Object obj) {
        boolean z;
        HashMap hashMap = this.Q;
        if (hashMap.isEmpty() && !this.c0) {
            String a0 = xo6.a0("AttachContactsSlowMode", null, 2131753931, new Object[0]);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
            String M0 = xo6.M0(R.string.AppName, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = a0;
            y50.v(null, 2131747393, alertDialog$Builder, null);
            return;
        }
        d62 a = d62.a(obj);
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
        fl2 fl2Var = m62Var.d;
        if (fl2Var.getVisibility() != 0) {
            fl2Var.setVisibility(0);
        }
        fl2Var.a(z, true);
        this.d.m1(z ? 1 : 2);
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        h62 h62Var;
        if (i != j38.N || (h62Var = this.T) == null) {
            return;
        }
        h62Var.f();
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
        g03 g03Var;
        String str2;
        ArrayList arrayList;
        ArrayList<TLRPC.RestrictionReason> arrayList2;
        int lastIndexOf;
        if (obj instanceof g03) {
            g03Var = (g03) obj;
            TLRPC.User user = g03Var.m;
            if (user != null) {
                str = user.first_name;
                str2 = user.last_name;
            } else {
                str = g03Var.i;
                str2 = g03Var.j;
            }
        } else {
            TLRPC.User user2 = (TLRPC.User) obj;
            g03 g03Var2 = new g03();
            str = user2.first_name;
            g03Var2.i = str;
            String str3 = user2.last_name;
            g03Var2.j = str3;
            g03Var2.e.add(user2.phone);
            g03Var2.m = user2;
            g03Var = g03Var2;
            str2 = str3;
        }
        String m = j03.m(0, str, str2);
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        String str4 = g03Var.b;
        if (str4 != null) {
            arrayList = cn.g2(Uri.withAppendedPath(ContactsContract.Contacts.CONTENT_VCARD_URI, str4), this.d.Q2, true, arrayList3, m);
        } else {
            bn bnVar = new bn();
            bnVar.c = 0;
            String str5 = "TEL;MOBILE:+" + g03Var.m.phone;
            bnVar.b = str5;
            bnVar.a.add(str5);
            arrayList4.add(bnVar);
            arrayList = null;
        }
        TLRPC.User user3 = g03Var.m;
        if (arrayList != null) {
            for (int i = 0; i < arrayList3.size(); i++) {
                bn bnVar2 = (bn) arrayList3.get(i);
                if (bnVar2.c == 0) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= arrayList4.size()) {
                            arrayList4.add(bnVar2);
                            break;
                        }
                        if (((bn) arrayList4.get(i2)).c(false).equals(bnVar2.c(false))) {
                            bnVar2.d = false;
                            break;
                        }
                        i2++;
                    }
                } else {
                    arrayList5.add(bnVar2);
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
                StringBuilder sb = tL_userContact_old2.restriction_reason.isEmpty() ? new StringBuilder(tL_userContact_old2.restriction_reason.get(0).text) : new StringBuilder(String.format(Locale.US, "BEGIN:VCARD\nVERSION:3.0\nFN:%1$s\nEND:VCARD", j03.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name)));
                lastIndexOf = sb.lastIndexOf("END:VCARD");
                if (lastIndexOf >= 0) {
                    tL_userContact_old2.phone = null;
                    for (int size = arrayList4.size() - 1; size >= 0; size--) {
                        bn bnVar3 = (bn) arrayList4.get(size);
                        boolean z = bnVar3.d;
                        ArrayList arrayList6 = bnVar3.a;
                        if (z) {
                            if (tL_userContact_old2.phone == null) {
                                tL_userContact_old2.phone = bnVar3.c(false);
                            }
                            for (int i3 = 0; i3 < arrayList6.size(); i3++) {
                                sb.insert(lastIndexOf, ((String) arrayList6.get(i3)) + "\n");
                            }
                        }
                    }
                    for (int size2 = arrayList5.size() - 1; size2 >= 0; size2--) {
                        bn bnVar4 = (bn) arrayList5.get(size2);
                        boolean z2 = bnVar4.d;
                        ArrayList arrayList7 = bnVar4.a;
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
        ca4 ca4Var = this.V;
        if (ca4Var.getVisibility() != 0 || (childAt = this.O.getChildAt(0)) == null) {
            return;
        }
        ca4Var.setTranslationY((childAt.getTop() + (ca4Var.getMeasuredHeight() - getMeasuredHeight())) / 2);
    }

    @Override // o42
    public int getCurrentItemTop() {
        ew ewVar = this.O;
        if (ewVar.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View childAt = ewVar.getChildAt(0);
        eo9 eo9Var = (eo9) ewVar.J(childAt);
        int top = (childAt.getTop() - this.d.W.c) - cn.M(8.0f);
        int i = (top <= 0 || eo9Var == null || eo9Var.b() != 0) ? 0 : top;
        fp0 fp0Var = this.M;
        if (top < 0 || eo9Var == null || eo9Var.b() != 0) {
            fp0Var.a(true, true);
            top = i;
        } else {
            fp0Var.a(false, true);
        }
        this.N.setTranslationY(top);
        return cn.M(12.0f) + top;
    }

    @Override // o42
    public int getFirstOffset() {
        return cn.M(4.0f) + getListTopPadding();
    }

    @Override // o42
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
            arrayList.add(e0(hashMap.get((d62) obj)));
        }
        return arrayList;
    }

    @Override // o42
    public int getSelectedItemsCount() {
        return this.Q.size();
    }

    @Override // o42
    public ArrayList<p9c> getThemeDescriptions() {
        ArrayList<p9c> arrayList = new ArrayList<>();
        arrayList.add(new p9c(this.V, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.W6));
        arrayList.add(new p9c(this.V, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.b6));
        int i = l8c.k5;
        arrayList.add(new p9c(this.O, 0, new Class[]{m62.class}, new String[]{"nameTextView"}, (Drawable[]) null, (o9c) null, i));
        return arrayList;
    }

    @Override // o42
    public final void j(ArrayList arrayList) {
        arrayList.add(this.V);
        super.j(arrayList);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        g0();
    }

    @Override // o42
    public final boolean s() {
        return this.a0.h();
    }

    public void setDelegate(e62 e62Var) {
        this.b0 = e62Var;
    }

    public void setMultipleSelectionAllowed(boolean z) {
        this.c0 = z;
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    public void setupBlurredSearchField(ko0 ko0Var) {
        s42 s42Var = this.a0;
        if (s42Var != null) {
            s42Var.setupBlurredBackground(ko0Var.c(s42Var, fie.a(this.c), false));
        }
    }

    @Override // e8c
    public final void updateColors() {
        try {
            s42 s42Var = this.a0;
            if (s42Var != null) {
                s42Var.updateColors();
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // hg4
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        if (i == 0) {
            this.W.setFadeAlpha(f);
        }
    }

    @Override // o42
    public final void x() {
        j38.f(this.d.Q2).n(this, j38.N);
    }

    @Override // hg4
    public final void v0(float f, int i) {
    }
}
