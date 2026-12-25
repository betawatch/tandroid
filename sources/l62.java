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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class l62 extends m42 implements w6c, r28, fg4 {
    public final ep0 M;
    public final FrameLayout N;
    public final ew O;
    public final a62 P;
    public final HashMap Q;
    public final ArrayList R;
    public boolean S;
    public final f62 T;
    public final h62 U;
    public final aa4 V;
    public final w42 W;
    public final q42 a0;
    public c62 b0;
    public boolean c0;

    public l62(y42 y42Var, z6c z6cVar, Context context) {
        super(y42Var, z6cVar, context);
        this.M = new ep0(0, this, k93.h, 380L, false);
        this.Q = new HashMap();
        this.R = new ArrayList();
        this.S = false;
        this.U = new h62(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.N = frameLayout;
        q42 q42Var = new q42(this.d, z6cVar, context);
        this.a0 = q42Var;
        w42 w42Var = new w42(context, this.d, new ye1((Object) q42Var, (byte) 21));
        this.W = w42Var;
        q42Var.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
        String M0 = uo6.M0(2131745329, null);
        n7 n7Var = q42Var.r;
        n7Var.setHint(M0);
        byte b = 8;
        n7Var.addTextChangedListener(new d7(this, b));
        frameLayout.addView(w42Var, eff.g());
        FrameLayout.LayoutParams d = eff.d(-1, 48.0f, 51, 7.0f, 8.0f, 7.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d).topMargin += this.d.W.c;
        frameLayout.addView(q42Var, d);
        aa4 aa4Var = new aa4(context, z6cVar);
        this.V = aa4Var;
        aa4Var.c();
        aa4Var.setText(uo6.M0(2131747792, null));
        addView(aa4Var, eff.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        ew ewVar = new ew(this, context, z6cVar, b);
        this.O = ewVar;
        setBlur3Capture(ewVar);
        this.r = true;
        this.n = true;
        ewVar.z1();
        ewVar.setClipToPadding(false);
        getContext();
        a62 a62Var = new a62(this, cn.M(9.0f), ewVar, (byte) 0);
        this.P = a62Var;
        ewVar.setLayoutManager(a62Var);
        a62Var.P = false;
        ewVar.setHorizontalScrollBarEnabled(false);
        ewVar.setVerticalScrollBarEnabled(false);
        ewVar.setClipToPadding(false);
        addView(ewVar, eff.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        f62 f62Var = new f62(this, context);
        this.T = f62Var;
        ewVar.setAdapter(f62Var);
        f8c.l(ewVar, 21, d7c.u5, z6cVar);
        ewVar.setOnItemClickListener(new k0(this, z6cVar, (byte) 9));
        ewVar.setOnScrollListener(new x(this, (byte) 20));
        ewVar.setOnItemLongClickListener(new x52(this));
        FrameLayout.LayoutParams e = eff.e(-1, 60, 51);
        ((ViewGroup.MarginLayoutParams) e).height += this.d.W.c;
        addView(frameLayout, e);
        v28.f(this.d.Q2).b(this, v28.N);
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
        en9 en9Var = (en9) ewVar.J(childAt);
        if (en9Var == null) {
            return -1000;
        }
        int paddingTop = ewVar.getPaddingTop();
        if (en9Var.b() == 0 && childAt.getTop() >= 0) {
            i = childAt.getTop();
        }
        return paddingTop - i;
    }

    @Override // m42
    public final void M(int i, int i2) {
        int i3;
        y42 y42Var = this.d;
        if (y42Var.B2.J() > cn.M(20.0f)) {
            i3 = cn.M(8.0f);
            y42Var.M = false;
        } else {
            i3 = y42Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1;
            y42Var.M = true;
        }
        this.O.y1(0, i3 + y42Var.W.c, 0, this.f);
    }

    @Override // m42
    public final void T(m42 m42Var) {
        this.P.g1(0, 0);
    }

    @Override // m42
    public final void V() {
        this.O.E0(0);
    }

    @Override // m42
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
            arrayList.add(e0(hashMap.get((b62) obj)));
        }
        y42 y42Var = this.d;
        return el.Y(y42Var.Q2, y42Var.j0(), y42Var.e0() + arrayList.size(), new cxc() { // from class: y52
            @Override // cxc
            public final void a(Object obj2) {
                l62 l62Var = l62.this;
                c62 c62Var = l62Var.b0;
                y42 y42Var2 = l62Var.d;
                String obj3 = y42Var2.i0().getText().toString();
                ((Long) obj2).getClass();
                c62Var.a(arrayList, obj3, z, i, j, z2);
                y42Var2.dismiss();
            }
        }, 0L);
    }

    @Override // m42
    public final boolean Z() {
        return false;
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.O7));
        hashSet.add(Integer.valueOf(d7c.N7));
        hashSet.add(Integer.valueOf(d7c.M7));
        hashSet.add(Integer.valueOf(d7c.L7));
        hashSet.add(Integer.valueOf(d7c.K7));
        hashSet.add(Integer.valueOf(d7c.J7));
        hashSet.add(Integer.valueOf(d7c.I7));
        hashSet.add(Integer.valueOf(d7c.D7));
        hashSet.add(Integer.valueOf(d7c.k5));
        hashSet.add(Integer.valueOf(d7c.X6));
        hashSet.add(Integer.valueOf(d7c.c6));
    }

    public final void d0(k62 k62Var, Object obj) {
        boolean z;
        HashMap hashMap = this.Q;
        if (hashMap.isEmpty() && !this.c0) {
            String a0 = uo6.a0("AttachContactsSlowMode", null, 2131753931, new Object[0]);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
            String M0 = uo6.M0(R.string.AppName, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = a0;
            y50.v(null, 2131747396, alertDialog$Builder, null);
            return;
        }
        b62 a = b62.a(obj);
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
        dl2 dl2Var = k62Var.d;
        if (dl2Var.getVisibility() != 0) {
            dl2Var.setVisibility(0);
        }
        dl2Var.a(z, true);
        this.d.m1(z ? 1 : 2);
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        f62 f62Var;
        if (i != v28.N || (f62Var = this.T) == null) {
            return;
        }
        f62Var.f();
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
        e03 e03Var;
        String str2;
        ArrayList arrayList;
        ArrayList<TLRPC.RestrictionReason> arrayList2;
        int lastIndexOf;
        if (obj instanceof e03) {
            e03Var = (e03) obj;
            TLRPC.User user = e03Var.m;
            if (user != null) {
                str = user.first_name;
                str2 = user.last_name;
            } else {
                str = e03Var.i;
                str2 = e03Var.j;
            }
        } else {
            TLRPC.User user2 = (TLRPC.User) obj;
            e03 e03Var2 = new e03();
            str = user2.first_name;
            e03Var2.i = str;
            String str3 = user2.last_name;
            e03Var2.j = str3;
            e03Var2.e.add(user2.phone);
            e03Var2.m = user2;
            e03Var = e03Var2;
            str2 = str3;
        }
        String m = h03.m(0, str, str2);
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        String str4 = e03Var.b;
        if (str4 != null) {
            arrayList = cn.g2(Uri.withAppendedPath(ContactsContract.Contacts.CONTENT_VCARD_URI, str4), this.d.Q2, true, arrayList3, m);
        } else {
            bn bnVar = new bn();
            bnVar.c = 0;
            String str5 = "TEL;MOBILE:+" + e03Var.m.phone;
            bnVar.b = str5;
            bnVar.a.add(str5);
            arrayList4.add(bnVar);
            arrayList = null;
        }
        TLRPC.User user3 = e03Var.m;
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
                StringBuilder sb = tL_userContact_old2.restriction_reason.isEmpty() ? new StringBuilder(tL_userContact_old2.restriction_reason.get(0).text) : new StringBuilder(String.format(Locale.US, "BEGIN:VCARD\nVERSION:3.0\nFN:%1$s\nEND:VCARD", h03.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name)));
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
        aa4 aa4Var = this.V;
        if (aa4Var.getVisibility() != 0 || (childAt = this.O.getChildAt(0)) == null) {
            return;
        }
        aa4Var.setTranslationY((childAt.getTop() + (aa4Var.getMeasuredHeight() - getMeasuredHeight())) / 2);
    }

    @Override // m42
    public int getCurrentItemTop() {
        ew ewVar = this.O;
        if (ewVar.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View childAt = ewVar.getChildAt(0);
        en9 en9Var = (en9) ewVar.J(childAt);
        int top = (childAt.getTop() - this.d.W.c) - cn.M(8.0f);
        int i = (top <= 0 || en9Var == null || en9Var.b() != 0) ? 0 : top;
        ep0 ep0Var = this.M;
        if (top < 0 || en9Var == null || en9Var.b() != 0) {
            ep0Var.a(true, true);
            top = i;
        } else {
            ep0Var.a(false, true);
        }
        this.N.setTranslationY(top);
        return cn.M(12.0f) + top;
    }

    @Override // m42
    public int getFirstOffset() {
        return cn.M(4.0f) + getListTopPadding();
    }

    @Override // m42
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
            arrayList.add(e0(hashMap.get((b62) obj)));
        }
        return arrayList;
    }

    @Override // m42
    public int getSelectedItemsCount() {
        return this.Q.size();
    }

    @Override // m42
    public ArrayList<h8c> getThemeDescriptions() {
        ArrayList<h8c> arrayList = new ArrayList<>();
        arrayList.add(new h8c(this.V, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.W6));
        arrayList.add(new h8c(this.V, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.b6));
        int i = d7c.k5;
        arrayList.add(new h8c(this.O, 0, new Class[]{k62.class}, new String[]{"nameTextView"}, (Drawable[]) null, (g8c) null, i));
        return arrayList;
    }

    @Override // m42
    public final void j(ArrayList arrayList) {
        arrayList.add(this.V);
        super.j(arrayList);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        g0();
    }

    @Override // m42
    public final boolean s() {
        return this.a0.h();
    }

    public void setDelegate(c62 c62Var) {
        this.b0 = c62Var;
    }

    public void setMultipleSelectionAllowed(boolean z) {
        this.c0 = z;
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    public void setupBlurredSearchField(jo0 jo0Var) {
        q42 q42Var = this.a0;
        if (q42Var != null) {
            q42Var.setupBlurredBackground(jo0Var.c(q42Var, che.a(this.c), false));
        }
    }

    @Override // w6c
    public final void updateColors() {
        try {
            q42 q42Var = this.a0;
            if (q42Var != null) {
                q42Var.updateColors();
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // fg4
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        if (i == 0) {
            this.W.setFadeAlpha(f);
        }
    }

    @Override // m42
    public final void x() {
        v28.f(this.d.Q2).n(this, v28.N);
    }

    @Override // fg4
    public final void u0(float f, int i) {
    }
}
