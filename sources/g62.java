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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class g62 extends h42 implements hrd, a38, ag4 {
    public final bp0 M;
    public final FrameLayout N;
    public final cw O;
    public final v52 P;
    public final HashMap Q;
    public final ArrayList R;
    public boolean S;
    public final a62 T;
    public final c62 U;
    public final w94 V;
    public final r42 W;
    public final l42 a0;
    public x52 b0;
    public boolean c0;

    public g62(t42 t42Var, krd krdVar, Context context) {
        super(t42Var, krdVar, context);
        this.M = new bp0(0, this, d93.h, 380L, false);
        this.Q = new HashMap();
        this.R = new ArrayList();
        this.S = false;
        this.U = new c62(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.N = frameLayout;
        l42 l42Var = new l42(this.d, krdVar, context);
        this.a0 = l42Var;
        r42 r42Var = new r42(context, this.d, new ue1((Object) l42Var, (byte) 21));
        this.W = r42Var;
        l42Var.setPadding(an.M(4.0f), an.M(4.0f), an.M(4.0f), an.M(4.0f));
        String M0 = qo6.M0(2131745329, null);
        n7 n7Var = l42Var.r;
        n7Var.setHint(M0);
        byte b = 8;
        n7Var.addTextChangedListener(new d7(this, b));
        frameLayout.addView(r42Var, tzg.g());
        FrameLayout.LayoutParams d = tzg.d(-1, 48.0f, 51, 7.0f, 8.0f, 7.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d).topMargin += this.d.W.c;
        frameLayout.addView(l42Var, d);
        w94 w94Var = new w94(context, krdVar);
        this.V = w94Var;
        w94Var.c();
        w94Var.setText(qo6.M0(2131747792, null));
        addView(w94Var, tzg.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        cw cwVar = new cw(this, context, krdVar, b);
        this.O = cwVar;
        setBlur3Capture(cwVar);
        this.r = true;
        this.n = true;
        cwVar.z1();
        cwVar.setClipToPadding(false);
        getContext();
        v52 v52Var = new v52(this, an.M(9.0f), cwVar, (byte) 0);
        this.P = v52Var;
        cwVar.setLayoutManager(v52Var);
        v52Var.P = false;
        cwVar.setHorizontalScrollBarEnabled(false);
        cwVar.setVerticalScrollBarEnabled(false);
        cwVar.setClipToPadding(false);
        addView(cwVar, tzg.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        a62 a62Var = new a62(this, context);
        this.T = a62Var;
        cwVar.setAdapter(a62Var);
        qsd.l(cwVar, 21, ord.u5, krdVar);
        cwVar.setOnItemClickListener(new k0(this, krdVar, (byte) 9));
        cwVar.setOnScrollListener(new x(this, (byte) 20));
        cwVar.setOnItemLongClickListener(new s52(this));
        FrameLayout.LayoutParams e = tzg.e(-1, 60, 51);
        ((ViewGroup.MarginLayoutParams) e).height += this.d.W.c;
        addView(frameLayout, e);
        e38.f(this.d.Q2).b(this, e38.N);
        g0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCurrentTop() {
        cw cwVar = this.O;
        if (cwVar.getChildCount() == 0) {
            return -1000;
        }
        int i = 0;
        View childAt = cwVar.getChildAt(0);
        yn9 yn9Var = (yn9) cwVar.J(childAt);
        if (yn9Var == null) {
            return -1000;
        }
        int paddingTop = cwVar.getPaddingTop();
        if (yn9Var.b() == 0 && childAt.getTop() >= 0) {
            i = childAt.getTop();
        }
        return paddingTop - i;
    }

    @Override // h42
    public final void L(int i, int i2) {
        int i3;
        t42 t42Var = this.d;
        if (t42Var.B2.J() > an.M(20.0f)) {
            i3 = an.M(8.0f);
            t42Var.M = false;
        } else {
            i3 = t42Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1;
            t42Var.M = true;
        }
        this.O.y1(0, i3 + t42Var.W.c, 0, this.f);
    }

    @Override // ag4
    public final void P(int i, float f, float f2, bg4 bg4Var) {
        if (i == 0) {
            this.W.setFadeAlpha(f);
        }
    }

    @Override // h42
    public final void T(h42 h42Var) {
        this.P.g1(0, 0);
    }

    @Override // h42
    public final void V() {
        this.O.E0(0);
    }

    @Override // h42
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
            arrayList.add(f0(hashMap.get((w52) obj)));
        }
        t42 t42Var = this.d;
        return dl.Y(t42Var.Q2, t42Var.k0(), t42Var.f0() + arrayList.size(), new qhe() { // from class: t52
            @Override // qhe
            public final void a(Object obj2) {
                g62 g62Var = g62.this;
                x52 x52Var = g62Var.b0;
                t42 t42Var2 = g62Var.d;
                String obj3 = t42Var2.j0().getText().toString();
                ((Long) obj2).getClass();
                x52Var.a(arrayList, obj3, z, i, j, z2);
                t42Var2.dismiss();
            }
        }, 0L);
    }

    @Override // h42
    public final boolean Z() {
        return false;
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.O7));
        hashSet.add(Integer.valueOf(ord.N7));
        hashSet.add(Integer.valueOf(ord.M7));
        hashSet.add(Integer.valueOf(ord.L7));
        hashSet.add(Integer.valueOf(ord.K7));
        hashSet.add(Integer.valueOf(ord.J7));
        hashSet.add(Integer.valueOf(ord.I7));
        hashSet.add(Integer.valueOf(ord.D7));
        hashSet.add(Integer.valueOf(ord.k5));
        hashSet.add(Integer.valueOf(ord.X6));
        hashSet.add(Integer.valueOf(ord.c6));
    }

    public final void d0(f62 f62Var, Object obj) {
        boolean z;
        HashMap hashMap = this.Q;
        if (hashMap.isEmpty() && !this.c0) {
            String a0 = qo6.a0("AttachContactsSlowMode", null, 2131753931, new Object[0]);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
            String M0 = qo6.M0(R.string.AppName, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            dfVar.X = a0;
            w50.v(null, 2131747396, alertDialog$Builder, null);
            return;
        }
        w52 a = w52.a(obj);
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
        wk2 wk2Var = f62Var.d;
        if (wk2Var.getVisibility() != 0) {
            wk2Var.setVisibility(0);
        }
        wk2Var.a(z, true);
        this.d.m1(z ? 1 : 2);
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        a62 a62Var;
        if (i != e38.N || (a62Var = this.T) == null) {
            return;
        }
        a62Var.f();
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
        yz2 yz2Var;
        String str2;
        ArrayList arrayList;
        ArrayList<TLRPC.RestrictionReason> arrayList2;
        int lastIndexOf;
        if (obj instanceof yz2) {
            yz2Var = (yz2) obj;
            TLRPC.User user = yz2Var.m;
            if (user != null) {
                str = user.first_name;
                str2 = user.last_name;
            } else {
                str = yz2Var.i;
                str2 = yz2Var.j;
            }
        } else {
            TLRPC.User user2 = (TLRPC.User) obj;
            yz2 yz2Var2 = new yz2();
            str = user2.first_name;
            yz2Var2.i = str;
            String str3 = user2.last_name;
            yz2Var2.j = str3;
            yz2Var2.e.add(user2.phone);
            yz2Var2.m = user2;
            yz2Var = yz2Var2;
            str2 = str3;
        }
        String m = b03.m(0, str, str2);
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        String str4 = yz2Var.b;
        if (str4 != null) {
            arrayList = an.g2(Uri.withAppendedPath(ContactsContract.Contacts.CONTENT_VCARD_URI, str4), this.d.Q2, true, arrayList3, m);
        } else {
            zm zmVar = new zm();
            zmVar.c = 0;
            String str5 = "TEL;MOBILE:+" + yz2Var.m.phone;
            zmVar.b = str5;
            zmVar.a.add(str5);
            arrayList4.add(zmVar);
            arrayList = null;
        }
        TLRPC.User user3 = yz2Var.m;
        if (arrayList != null) {
            for (int i = 0; i < arrayList3.size(); i++) {
                zm zmVar2 = (zm) arrayList3.get(i);
                if (zmVar2.c == 0) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= arrayList4.size()) {
                            arrayList4.add(zmVar2);
                            break;
                        }
                        if (((zm) arrayList4.get(i2)).c(false).equals(zmVar2.c(false))) {
                            zmVar2.d = false;
                            break;
                        }
                        i2++;
                    }
                } else {
                    arrayList5.add(zmVar2);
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
                StringBuilder sb = tL_userContact_old2.restriction_reason.isEmpty() ? new StringBuilder(tL_userContact_old2.restriction_reason.get(0).text) : new StringBuilder(String.format(Locale.US, "BEGIN:VCARD\nVERSION:3.0\nFN:%1$s\nEND:VCARD", b03.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name)));
                lastIndexOf = sb.lastIndexOf("END:VCARD");
                if (lastIndexOf >= 0) {
                    tL_userContact_old2.phone = null;
                    for (int size = arrayList4.size() - 1; size >= 0; size--) {
                        zm zmVar3 = (zm) arrayList4.get(size);
                        boolean z = zmVar3.d;
                        ArrayList arrayList6 = zmVar3.a;
                        if (z) {
                            if (tL_userContact_old2.phone == null) {
                                tL_userContact_old2.phone = zmVar3.c(false);
                            }
                            for (int i3 = 0; i3 < arrayList6.size(); i3++) {
                                sb.insert(lastIndexOf, ((String) arrayList6.get(i3)) + "\n");
                            }
                        }
                    }
                    for (int size2 = arrayList5.size() - 1; size2 >= 0; size2--) {
                        zm zmVar4 = (zm) arrayList5.get(size2);
                        boolean z2 = zmVar4.d;
                        ArrayList arrayList7 = zmVar4.a;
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
        this.V.setVisibility(this.O.getAdapter().b() == 2 ? 0 : 8);
        h0();
    }

    @Override // h42
    public int getCurrentItemTop() {
        cw cwVar = this.O;
        if (cwVar.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View childAt = cwVar.getChildAt(0);
        yn9 yn9Var = (yn9) cwVar.J(childAt);
        int top = (childAt.getTop() - this.d.W.c) - an.M(8.0f);
        int i = (top <= 0 || yn9Var == null || yn9Var.b() != 0) ? 0 : top;
        bp0 bp0Var = this.M;
        if (top < 0 || yn9Var == null || yn9Var.b() != 0) {
            bp0Var.a(true, true);
            top = i;
        } else {
            bp0Var.a(false, true);
        }
        this.N.setTranslationY(top);
        return an.M(12.0f) + top;
    }

    @Override // h42
    public int getFirstOffset() {
        return an.M(4.0f) + getListTopPadding();
    }

    @Override // h42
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
            arrayList.add(f0(hashMap.get((w52) obj)));
        }
        return arrayList;
    }

    @Override // h42
    public int getSelectedItemsCount() {
        return this.Q.size();
    }

    @Override // h42
    public ArrayList<ssd> getThemeDescriptions() {
        ArrayList<ssd> arrayList = new ArrayList<>();
        arrayList.add(new ssd(this.V, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.W6));
        arrayList.add(new ssd(this.V, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.b6));
        int i = ord.k5;
        arrayList.add(new ssd(this.O, 0, new Class[]{f62.class}, new String[]{"nameTextView"}, (Drawable[]) null, (rsd) null, i));
        return arrayList;
    }

    public final void h0() {
        View childAt;
        w94 w94Var = this.V;
        if (w94Var.getVisibility() != 0 || (childAt = this.O.getChildAt(0)) == null) {
            return;
        }
        w94Var.setTranslationY((childAt.getTop() + (w94Var.getMeasuredHeight() - getMeasuredHeight())) / 2);
    }

    @Override // h42
    public final void j(ArrayList arrayList) {
        arrayList.add(this.V);
        super.j(arrayList);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        h0();
    }

    @Override // h42
    public final boolean s() {
        return this.a0.h();
    }

    public void setDelegate(x52 x52Var) {
        this.b0 = x52Var;
    }

    public void setMultipleSelectionAllowed(boolean z) {
        this.c0 = z;
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    public void setupBlurredSearchField(go0 go0Var) {
        l42 l42Var = this.a0;
        if (l42Var != null) {
            l42Var.setupBlurredBackground(go0Var.c(l42Var, r1g.a(this.c), false));
        }
    }

    @Override // hrd
    public final void updateColors() {
        try {
            l42 l42Var = this.a0;
            if (l42Var != null) {
                l42Var.updateColors();
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // h42
    public final void w() {
        e38.f(this.d.Q2).n(this, e38.N);
    }

    @Override // ag4
    public final void e0(float f, int i) {
    }
}
