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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class j42 extends k22 implements ptb, as7, ta4 {
    public final cn0 J;
    public final FrameLayout K;
    public final ru L;
    public final y32 M;
    public final HashMap N;
    public final ArrayList O;
    public boolean P;
    public final d42 Q;
    public final f42 R;
    public final e54 S;
    public final u22 T;
    public final o22 U;
    public a42 V;
    public boolean W;

    public j42(w22 w22Var, stb stbVar, Context context) {
        super(w22Var, stbVar, context);
        this.J = new cn0(0, this, j63.h, 380L, false);
        this.N = new HashMap();
        this.O = new ArrayList();
        this.P = false;
        this.R = new f42(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.K = frameLayout;
        o22 o22Var = new o22(this.d, stbVar, context);
        this.U = o22Var;
        u22 u22Var = new u22(context, this.d, new re1((Object) o22Var, (byte) 20));
        this.T = u22Var;
        o22Var.setPadding(ol.M(4.0f), ol.M(4.0f), ol.M(4.0f), ol.M(4.0f));
        String M0 = pf6.M0(2131745482, null);
        l7 l7Var = o22Var.r;
        l7Var.setHint(M0);
        byte b = 8;
        l7Var.addTextChangedListener(new b7(this, b));
        frameLayout.addView(u22Var, tye.g());
        FrameLayout.LayoutParams d = tye.d(-1, 48.0f, 51, 7.0f, 8.0f, 7.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d).topMargin += this.d.T.c;
        frameLayout.addView(o22Var, d);
        e54 e54Var = new e54(context, stbVar);
        this.S = e54Var;
        e54Var.c();
        e54Var.setText(pf6.M0(2131747941, null));
        addView(e54Var, tye.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        ru ruVar = new ru(this, context, stbVar, b);
        this.L = ruVar;
        setBlur3Capture(ruVar);
        this.r = true;
        this.n = true;
        ruVar.y1();
        ruVar.setClipToPadding(false);
        getContext();
        y32 y32Var = new y32(this, ol.M(9.0f), ruVar, (byte) 0);
        this.M = y32Var;
        ruVar.setLayoutManager(y32Var);
        y32Var.P = false;
        ruVar.setHorizontalScrollBarEnabled(false);
        ruVar.setVerticalScrollBarEnabled(false);
        ruVar.setClipToPadding(false);
        addView(ruVar, tye.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        d42 d42Var = new d42(this, context);
        this.Q = d42Var;
        ruVar.setAdapter(d42Var);
        vub.l(ruVar, 21, xtb.A5, stbVar);
        ruVar.setOnItemClickListener(new l0(this, stbVar, (byte) 9));
        ruVar.setOnScrollListener(new y(this, (byte) 19));
        ruVar.setOnItemLongClickListener(new v32(this));
        FrameLayout.LayoutParams e = tye.e(-1, 60, 51);
        ((ViewGroup.MarginLayoutParams) e).height += this.d.T.c;
        addView(frameLayout, e);
        es7.f(this.d.N2).b(this, es7.N);
        f0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCurrentTop() {
        ru ruVar = this.L;
        if (ruVar.getChildCount() == 0) {
            return -1000;
        }
        int i = 0;
        View childAt = ruVar.getChildAt(0);
        wb9 wb9Var = (wb9) ruVar.H(childAt);
        if (wb9Var == null) {
            return -1000;
        }
        int paddingTop = ruVar.getPaddingTop();
        if (wb9Var.b() == 0 && childAt.getTop() >= 0) {
            i = childAt.getTop();
        }
        return paddingTop - i;
    }

    @Override // ta4
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        if (i == 0) {
            this.T.setFadeAlpha(f);
        }
    }

    @Override // k22
    public final void N(int i, int i2) {
        int i3;
        w22 w22Var = this.d;
        if (w22Var.y2.R() > ol.M(20.0f)) {
            i3 = ol.M(8.0f);
            w22Var.J = false;
        } else {
            i3 = w22Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1;
            w22Var.J = true;
        }
        this.L.x1(0, i3 + w22Var.T.c, 0, this.f);
    }

    @Override // k22
    public final void T(k22 k22Var) {
        this.M.g1(0, 0);
    }

    @Override // k22
    public final void V() {
        this.L.C0(0);
    }

    @Override // k22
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
            arrayList.add(e0(hashMap.get((z32) obj)));
        }
        w22 w22Var = this.d;
        return qj.Y(w22Var.N2, w22Var.k0(), w22Var.f0() + arrayList.size(), new qic() { // from class: w32
            @Override // qic
            public final void a(Object obj2) {
                j42 j42Var = j42.this;
                a42 a42Var = j42Var.V;
                w22 w22Var2 = j42Var.d;
                String obj3 = w22Var2.j0().getText().toString();
                ((Long) obj2).getClass();
                a42Var.a(arrayList, obj3, z, i, j, z2);
                w22Var2.dismiss();
            }
        }, 0L);
    }

    @Override // k22
    public final boolean Z() {
        return false;
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xtb.U7));
        hashSet.add(Integer.valueOf(xtb.T7));
        hashSet.add(Integer.valueOf(xtb.S7));
        hashSet.add(Integer.valueOf(xtb.R7));
        hashSet.add(Integer.valueOf(xtb.Q7));
        hashSet.add(Integer.valueOf(xtb.P7));
        hashSet.add(Integer.valueOf(xtb.O7));
        hashSet.add(Integer.valueOf(xtb.J7));
        hashSet.add(Integer.valueOf(xtb.q5));
        hashSet.add(Integer.valueOf(xtb.d7));
        hashSet.add(Integer.valueOf(xtb.i6));
    }

    public final void d0(i42 i42Var, Object obj) {
        boolean z;
        HashMap hashMap = this.N;
        if (hashMap.isEmpty() && !this.W) {
            String a0 = pf6.a0("AttachContactsSlowMode", null, 2131753963, new Object[0]);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
            String M0 = pf6.M0(R.string.AppName, null);
            pd pdVar = alertDialog$Builder.a;
            pdVar.S = M0;
            pdVar.U = a0;
            z00.u(null, 2131747545, alertDialog$Builder, null);
            return;
        }
        z32 a = z32.a(obj);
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
        di2 di2Var = i42Var.d;
        if (di2Var.getVisibility() != 0) {
            di2Var.setVisibility(0);
        }
        di2Var.a(z, true);
        this.d.m1(z ? 1 : 2);
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        d42 d42Var;
        if (i != es7.N || (d42Var = this.Q) == null) {
            return;
        }
        d42Var.f();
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
        fx2 fx2Var;
        String str2;
        ArrayList arrayList;
        ArrayList<TLRPC.RestrictionReason> arrayList2;
        int lastIndexOf;
        if (obj instanceof fx2) {
            fx2Var = (fx2) obj;
            TLRPC.User user = fx2Var.m;
            if (user != null) {
                str = user.first_name;
                str2 = user.last_name;
            } else {
                str = fx2Var.i;
                str2 = fx2Var.j;
            }
        } else {
            TLRPC.User user2 = (TLRPC.User) obj;
            fx2 fx2Var2 = new fx2();
            str = user2.first_name;
            fx2Var2.i = str;
            String str3 = user2.last_name;
            fx2Var2.j = str3;
            fx2Var2.e.add(user2.phone);
            fx2Var2.m = user2;
            fx2Var = fx2Var2;
            str2 = str3;
        }
        String m = ix2.m(0, str, str2);
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        String str4 = fx2Var.b;
        if (str4 != null) {
            arrayList = ol.d2(Uri.withAppendedPath(ContactsContract.Contacts.CONTENT_VCARD_URI, str4), this.d.N2, true, arrayList3, m);
        } else {
            nl nlVar = new nl();
            nlVar.c = 0;
            String str5 = "TEL;MOBILE:+" + fx2Var.m.phone;
            nlVar.b = str5;
            nlVar.a.add(str5);
            arrayList4.add(nlVar);
            arrayList = null;
        }
        TLRPC.User user3 = fx2Var.m;
        if (arrayList != null) {
            for (int i = 0; i < arrayList3.size(); i++) {
                nl nlVar2 = (nl) arrayList3.get(i);
                if (nlVar2.c == 0) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= arrayList4.size()) {
                            arrayList4.add(nlVar2);
                            break;
                        }
                        if (((nl) arrayList4.get(i2)).c(false).equals(nlVar2.c(false))) {
                            nlVar2.d = false;
                            break;
                        }
                        i2++;
                    }
                } else {
                    arrayList5.add(nlVar2);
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
                StringBuilder sb = tL_userContact_old2.restriction_reason.isEmpty() ? new StringBuilder(tL_userContact_old2.restriction_reason.get(0).text) : new StringBuilder(String.format(Locale.US, "BEGIN:VCARD\nVERSION:3.0\nFN:%1$s\nEND:VCARD", ix2.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name)));
                lastIndexOf = sb.lastIndexOf("END:VCARD");
                if (lastIndexOf >= 0) {
                    tL_userContact_old2.phone = null;
                    for (int size = arrayList4.size() - 1; size >= 0; size--) {
                        nl nlVar3 = (nl) arrayList4.get(size);
                        boolean z = nlVar3.d;
                        ArrayList arrayList6 = nlVar3.a;
                        if (z) {
                            if (tL_userContact_old2.phone == null) {
                                tL_userContact_old2.phone = nlVar3.c(false);
                            }
                            for (int i3 = 0; i3 < arrayList6.size(); i3++) {
                                sb.insert(lastIndexOf, ((String) arrayList6.get(i3)) + "\n");
                            }
                        }
                    }
                    for (int size2 = arrayList5.size() - 1; size2 >= 0; size2--) {
                        nl nlVar4 = (nl) arrayList5.get(size2);
                        boolean z2 = nlVar4.d;
                        ArrayList arrayList7 = nlVar4.a;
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
        e54 e54Var = this.S;
        if (e54Var.getVisibility() != 0 || (childAt = this.L.getChildAt(0)) == null) {
            return;
        }
        e54Var.setTranslationY((childAt.getTop() + (e54Var.getMeasuredHeight() - getMeasuredHeight())) / 2);
    }

    @Override // k22
    public int getCurrentItemTop() {
        ru ruVar = this.L;
        if (ruVar.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View childAt = ruVar.getChildAt(0);
        wb9 wb9Var = (wb9) ruVar.H(childAt);
        int top = (childAt.getTop() - this.d.T.c) - ol.M(8.0f);
        int i = (top <= 0 || wb9Var == null || wb9Var.b() != 0) ? 0 : top;
        cn0 cn0Var = this.J;
        if (top < 0 || wb9Var == null || wb9Var.b() != 0) {
            cn0Var.a(true, true);
            top = i;
        } else {
            cn0Var.a(false, true);
        }
        this.K.setTranslationY(top);
        return ol.M(12.0f) + top;
    }

    @Override // k22
    public int getFirstOffset() {
        return ol.M(4.0f) + getListTopPadding();
    }

    @Override // k22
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
            arrayList.add(e0(hashMap.get((z32) obj)));
        }
        return arrayList;
    }

    @Override // k22
    public int getSelectedItemsCount() {
        return this.N.size();
    }

    @Override // k22
    public ArrayList<xub> getThemeDescriptions() {
        ArrayList<xub> arrayList = new ArrayList<>();
        arrayList.add(new xub(this.S, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.c7));
        arrayList.add(new xub(this.S, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.h6));
        int i = xtb.q5;
        arrayList.add(new xub(this.L, 0, new Class[]{i42.class}, new String[]{"nameTextView"}, (Drawable[]) null, (wub) null, i));
        return arrayList;
    }

    @Override // k22
    public final void j(ArrayList arrayList) {
        arrayList.add(this.S);
        super.j(arrayList);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        g0();
    }

    @Override // k22
    public final boolean r() {
        return this.U.h();
    }

    public void setDelegate(a42 a42Var) {
        this.V = a42Var;
    }

    public void setMultipleSelectionAllowed(boolean z) {
        this.W = z;
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    public void setupBlurredSearchField(im0 im0Var) {
        o22 o22Var = this.U;
        if (o22Var != null) {
            o22Var.setupBlurredBackground(im0Var.c(o22Var, i0e.a(this.c), false));
        }
    }

    @Override // ptb
    public final void updateColors() {
        try {
            o22 o22Var = this.U;
            if (o22Var != null) {
                o22Var.updateColors();
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // k22
    public final void v() {
        es7.f(this.d.N2).n(this, es7.N);
    }

    @Override // ta4
    public final void G(float f, int i) {
    }
}
