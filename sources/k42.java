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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class k42 extends l22 implements ptb, as7, ta4 {
    public final dn0 J;
    public final FrameLayout K;
    public final su L;
    public final z32 M;
    public final HashMap N;
    public final ArrayList O;
    public boolean P;
    public final e42 Q;
    public final g42 R;
    public final f54 S;
    public final v22 T;
    public final p22 U;
    public b42 V;
    public boolean W;

    public k42(x22 x22Var, stb stbVar, Context context) {
        super(x22Var, stbVar, context);
        this.J = new dn0(0, this, k63.h, 380L, false);
        this.N = new HashMap();
        this.O = new ArrayList();
        this.P = false;
        this.R = new g42(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.K = frameLayout;
        p22 p22Var = new p22(this.d, stbVar, context);
        this.U = p22Var;
        v22 v22Var = new v22(context, this.d, new se1((Object) p22Var, (byte) 20));
        this.T = v22Var;
        p22Var.setPadding(pl.M(4.0f), pl.M(4.0f), pl.M(4.0f), pl.M(4.0f));
        String M0 = qf6.M0(2131745480, null);
        l7 l7Var = p22Var.r;
        l7Var.setHint(M0);
        byte b = 8;
        l7Var.addTextChangedListener(new b7(this, b));
        frameLayout.addView(v22Var, sye.g());
        FrameLayout.LayoutParams d = sye.d(-1, 48.0f, 51, 7.0f, 8.0f, 7.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d).topMargin += this.d.T.c;
        frameLayout.addView(p22Var, d);
        f54 f54Var = new f54(context, stbVar);
        this.S = f54Var;
        f54Var.c();
        f54Var.setText(qf6.M0(2131747941, null));
        addView(f54Var, sye.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        su suVar = new su(this, context, stbVar, b);
        this.L = suVar;
        setBlur3Capture(suVar);
        this.r = true;
        this.n = true;
        suVar.y1();
        suVar.setClipToPadding(false);
        getContext();
        z32 z32Var = new z32(this, pl.M(9.0f), suVar, (byte) 0);
        this.M = z32Var;
        suVar.setLayoutManager(z32Var);
        z32Var.P = false;
        suVar.setHorizontalScrollBarEnabled(false);
        suVar.setVerticalScrollBarEnabled(false);
        suVar.setClipToPadding(false);
        addView(suVar, sye.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        e42 e42Var = new e42(this, context);
        this.Q = e42Var;
        suVar.setAdapter(e42Var);
        uub.l(suVar, 21, wtb.A5, stbVar);
        suVar.setOnItemClickListener(new l0(this, stbVar, (byte) 9));
        suVar.setOnScrollListener(new y(this, (byte) 19));
        suVar.setOnItemLongClickListener(new w32(this));
        FrameLayout.LayoutParams e = sye.e(-1, 60, 51);
        ((ViewGroup.MarginLayoutParams) e).height += this.d.T.c;
        addView(frameLayout, e);
        es7.f(this.d.N2).b(this, es7.N);
        f0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCurrentTop() {
        su suVar = this.L;
        if (suVar.getChildCount() == 0) {
            return -1000;
        }
        int i = 0;
        View childAt = suVar.getChildAt(0);
        wb9 wb9Var = (wb9) suVar.H(childAt);
        if (wb9Var == null) {
            return -1000;
        }
        int paddingTop = suVar.getPaddingTop();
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

    @Override // l22
    public final void N(int i, int i2) {
        int i3;
        x22 x22Var = this.d;
        if (x22Var.y2.R() > pl.M(20.0f)) {
            i3 = pl.M(8.0f);
            x22Var.J = false;
        } else {
            i3 = x22Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1;
            x22Var.J = true;
        }
        this.L.x1(0, i3 + x22Var.T.c, 0, this.f);
    }

    @Override // l22
    public final void T(l22 l22Var) {
        this.M.g1(0, 0);
    }

    @Override // l22
    public final void V() {
        this.L.C0(0);
    }

    @Override // l22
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
            arrayList.add(e0(hashMap.get((a42) obj)));
        }
        x22 x22Var = this.d;
        return rj.Y(x22Var.N2, x22Var.k0(), x22Var.f0() + arrayList.size(), new qic() { // from class: x32
            @Override // qic
            public final void a(Object obj2) {
                k42 k42Var = k42.this;
                b42 b42Var = k42Var.V;
                x22 x22Var2 = k42Var.d;
                String obj3 = x22Var2.j0().getText().toString();
                ((Long) obj2).getClass();
                b42Var.a(arrayList, obj3, z, i, j, z2);
                x22Var2.dismiss();
            }
        }, 0L);
    }

    @Override // l22
    public final boolean Z() {
        return false;
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.U7));
        hashSet.add(Integer.valueOf(wtb.T7));
        hashSet.add(Integer.valueOf(wtb.S7));
        hashSet.add(Integer.valueOf(wtb.R7));
        hashSet.add(Integer.valueOf(wtb.Q7));
        hashSet.add(Integer.valueOf(wtb.P7));
        hashSet.add(Integer.valueOf(wtb.O7));
        hashSet.add(Integer.valueOf(wtb.J7));
        hashSet.add(Integer.valueOf(wtb.q5));
        hashSet.add(Integer.valueOf(wtb.d7));
        hashSet.add(Integer.valueOf(wtb.i6));
    }

    public final void d0(j42 j42Var, Object obj) {
        boolean z;
        HashMap hashMap = this.N;
        if (hashMap.isEmpty() && !this.W) {
            String a0 = qf6.a0("AttachContactsSlowMode", null, 2131753963, new Object[0]);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
            String M0 = qf6.M0(R.string.AppName, null);
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = M0;
            qdVar.U = a0;
            a10.u(null, 2131747545, alertDialog$Builder, null);
            return;
        }
        a42 a = a42.a(obj);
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
        ei2 ei2Var = j42Var.d;
        if (ei2Var.getVisibility() != 0) {
            ei2Var.setVisibility(0);
        }
        ei2Var.a(z, true);
        this.d.m1(z ? 1 : 2);
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        e42 e42Var;
        if (i != es7.N || (e42Var = this.Q) == null) {
            return;
        }
        e42Var.f();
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
        gx2 gx2Var;
        String str2;
        ArrayList arrayList;
        ArrayList<TLRPC.RestrictionReason> arrayList2;
        int lastIndexOf;
        if (obj instanceof gx2) {
            gx2Var = (gx2) obj;
            TLRPC.User user = gx2Var.m;
            if (user != null) {
                str = user.first_name;
                str2 = user.last_name;
            } else {
                str = gx2Var.i;
                str2 = gx2Var.j;
            }
        } else {
            TLRPC.User user2 = (TLRPC.User) obj;
            gx2 gx2Var2 = new gx2();
            str = user2.first_name;
            gx2Var2.i = str;
            String str3 = user2.last_name;
            gx2Var2.j = str3;
            gx2Var2.e.add(user2.phone);
            gx2Var2.m = user2;
            gx2Var = gx2Var2;
            str2 = str3;
        }
        String m = jx2.m(0, str, str2);
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        String str4 = gx2Var.b;
        if (str4 != null) {
            arrayList = pl.e2(Uri.withAppendedPath(ContactsContract.Contacts.CONTENT_VCARD_URI, str4), this.d.N2, true, arrayList3, m);
        } else {
            ol olVar = new ol();
            olVar.c = 0;
            String str5 = "TEL;MOBILE:+" + gx2Var.m.phone;
            olVar.b = str5;
            olVar.a.add(str5);
            arrayList4.add(olVar);
            arrayList = null;
        }
        TLRPC.User user3 = gx2Var.m;
        if (arrayList != null) {
            for (int i = 0; i < arrayList3.size(); i++) {
                ol olVar2 = (ol) arrayList3.get(i);
                if (olVar2.c == 0) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= arrayList4.size()) {
                            arrayList4.add(olVar2);
                            break;
                        }
                        if (((ol) arrayList4.get(i2)).c(false).equals(olVar2.c(false))) {
                            olVar2.d = false;
                            break;
                        }
                        i2++;
                    }
                } else {
                    arrayList5.add(olVar2);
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
                StringBuilder sb = tL_userContact_old2.restriction_reason.isEmpty() ? new StringBuilder(tL_userContact_old2.restriction_reason.get(0).text) : new StringBuilder(String.format(Locale.US, "BEGIN:VCARD\nVERSION:3.0\nFN:%1$s\nEND:VCARD", jx2.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name)));
                lastIndexOf = sb.lastIndexOf("END:VCARD");
                if (lastIndexOf >= 0) {
                    tL_userContact_old2.phone = null;
                    for (int size = arrayList4.size() - 1; size >= 0; size--) {
                        ol olVar3 = (ol) arrayList4.get(size);
                        boolean z = olVar3.d;
                        ArrayList arrayList6 = olVar3.a;
                        if (z) {
                            if (tL_userContact_old2.phone == null) {
                                tL_userContact_old2.phone = olVar3.c(false);
                            }
                            for (int i3 = 0; i3 < arrayList6.size(); i3++) {
                                sb.insert(lastIndexOf, ((String) arrayList6.get(i3)) + "\n");
                            }
                        }
                    }
                    for (int size2 = arrayList5.size() - 1; size2 >= 0; size2--) {
                        ol olVar4 = (ol) arrayList5.get(size2);
                        boolean z2 = olVar4.d;
                        ArrayList arrayList7 = olVar4.a;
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
        f54 f54Var = this.S;
        if (f54Var.getVisibility() != 0 || (childAt = this.L.getChildAt(0)) == null) {
            return;
        }
        f54Var.setTranslationY((childAt.getTop() + (f54Var.getMeasuredHeight() - getMeasuredHeight())) / 2);
    }

    @Override // l22
    public int getCurrentItemTop() {
        su suVar = this.L;
        if (suVar.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View childAt = suVar.getChildAt(0);
        wb9 wb9Var = (wb9) suVar.H(childAt);
        int top = (childAt.getTop() - this.d.T.c) - pl.M(8.0f);
        int i = (top <= 0 || wb9Var == null || wb9Var.b() != 0) ? 0 : top;
        dn0 dn0Var = this.J;
        if (top < 0 || wb9Var == null || wb9Var.b() != 0) {
            dn0Var.a(true, true);
            top = i;
        } else {
            dn0Var.a(false, true);
        }
        this.K.setTranslationY(top);
        return pl.M(12.0f) + top;
    }

    @Override // l22
    public int getFirstOffset() {
        return pl.M(4.0f) + getListTopPadding();
    }

    @Override // l22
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
            arrayList.add(e0(hashMap.get((a42) obj)));
        }
        return arrayList;
    }

    @Override // l22
    public int getSelectedItemsCount() {
        return this.N.size();
    }

    @Override // l22
    public ArrayList<wub> getThemeDescriptions() {
        ArrayList<wub> arrayList = new ArrayList<>();
        arrayList.add(new wub(this.S, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.c7));
        arrayList.add(new wub(this.S, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.h6));
        int i = wtb.q5;
        arrayList.add(new wub(this.L, 0, new Class[]{j42.class}, new String[]{"nameTextView"}, (Drawable[]) null, (vub) null, i));
        return arrayList;
    }

    @Override // l22
    public final void j(ArrayList arrayList) {
        arrayList.add(this.S);
        super.j(arrayList);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        g0();
    }

    @Override // l22
    public final boolean r() {
        return this.U.h();
    }

    public void setDelegate(b42 b42Var) {
        this.V = b42Var;
    }

    public void setMultipleSelectionAllowed(boolean z) {
        this.W = z;
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    public void setupBlurredSearchField(jm0 jm0Var) {
        p22 p22Var = this.U;
        if (p22Var != null) {
            p22Var.setupBlurredBackground(jm0Var.c(p22Var, h0e.a(this.c), false));
        }
    }

    @Override // ptb
    public final void updateColors() {
        try {
            p22 p22Var = this.U;
            if (p22Var != null) {
                p22Var.updateColors();
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // l22
    public final void v() {
        es7.f(this.d.N2).n(this, es7.N);
    }

    @Override // ta4
    public final void G(float f, int i) {
    }
}
