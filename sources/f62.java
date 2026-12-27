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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class f62 extends g42 implements ypd, m28, zf4 {
    public final bp0 M;
    public final FrameLayout N;
    public final cw O;
    public final u52 P;
    public final HashMap Q;
    public final ArrayList R;
    public boolean S;
    public final z52 T;
    public final b62 U;
    public final v94 V;
    public final q42 W;
    public final k42 a0;
    public w52 b0;
    public boolean c0;

    public f62(s42 s42Var, bqd bqdVar, Context context) {
        super(s42Var, bqdVar, context);
        this.M = new bp0(0, this, c93.h, 380L, false);
        this.Q = new HashMap();
        this.R = new ArrayList();
        this.S = false;
        this.U = new b62(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.N = frameLayout;
        k42 k42Var = new k42(this.d, bqdVar, context);
        this.a0 = k42Var;
        q42 q42Var = new q42(context, this.d, new te1((Object) k42Var, (byte) 21));
        this.W = q42Var;
        k42Var.setPadding(an.M(4.0f), an.M(4.0f), an.M(4.0f), an.M(4.0f));
        String M0 = oo6.M0(2131745329, null);
        n7 n7Var = k42Var.r;
        n7Var.setHint(M0);
        byte b = 8;
        n7Var.addTextChangedListener(new d7(this, b));
        frameLayout.addView(q42Var, hyg.g());
        FrameLayout.LayoutParams d = hyg.d(-1, 48.0f, 51, 7.0f, 8.0f, 7.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d).topMargin += this.d.W.c;
        frameLayout.addView(k42Var, d);
        v94 v94Var = new v94(context, bqdVar);
        this.V = v94Var;
        v94Var.c();
        v94Var.setText(oo6.M0(2131747792, null));
        addView(v94Var, hyg.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        cw cwVar = new cw(this, context, bqdVar, b);
        this.O = cwVar;
        setBlur3Capture(cwVar);
        this.r = true;
        this.n = true;
        cwVar.z1();
        cwVar.setClipToPadding(false);
        getContext();
        u52 u52Var = new u52(this, an.M(9.0f), cwVar, (byte) 0);
        this.P = u52Var;
        cwVar.setLayoutManager(u52Var);
        u52Var.P = false;
        cwVar.setHorizontalScrollBarEnabled(false);
        cwVar.setVerticalScrollBarEnabled(false);
        cwVar.setClipToPadding(false);
        addView(cwVar, hyg.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        z52 z52Var = new z52(this, context);
        this.T = z52Var;
        cwVar.setAdapter(z52Var);
        hrd.l(cwVar, 21, fqd.u5, bqdVar);
        cwVar.setOnItemClickListener(new k0(this, bqdVar, (byte) 9));
        cwVar.setOnScrollListener(new x(this, (byte) 20));
        cwVar.setOnItemLongClickListener(new r52(this));
        FrameLayout.LayoutParams e = hyg.e(-1, 60, 51);
        ((ViewGroup.MarginLayoutParams) e).height += this.d.W.c;
        addView(frameLayout, e);
        q28.f(this.d.Q2).b(this, q28.N);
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
        zm9 zm9Var = (zm9) cwVar.J(childAt);
        if (zm9Var == null) {
            return -1000;
        }
        int paddingTop = cwVar.getPaddingTop();
        if (zm9Var.b() == 0 && childAt.getTop() >= 0) {
            i = childAt.getTop();
        }
        return paddingTop - i;
    }

    @Override // g42
    public final void L(int i, int i2) {
        int i3;
        s42 s42Var = this.d;
        if (s42Var.B2.J() > an.M(20.0f)) {
            i3 = an.M(8.0f);
            s42Var.M = false;
        } else {
            i3 = s42Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1;
            s42Var.M = true;
        }
        this.O.y1(0, i3 + s42Var.W.c, 0, this.f);
    }

    @Override // zf4
    public final void P(int i, float f, float f2, ag4 ag4Var) {
        if (i == 0) {
            this.W.setFadeAlpha(f);
        }
    }

    @Override // g42
    public final void T(g42 g42Var) {
        this.P.g1(0, 0);
    }

    @Override // g42
    public final void V() {
        this.O.E0(0);
    }

    @Override // g42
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
            arrayList.add(f0(hashMap.get((v52) obj)));
        }
        s42 s42Var = this.d;
        return dl.Y(s42Var.Q2, s42Var.k0(), s42Var.f0() + arrayList.size(), new ege() { // from class: s52
            @Override // ege
            public final void a(Object obj2) {
                f62 f62Var = f62.this;
                w52 w52Var = f62Var.b0;
                s42 s42Var2 = f62Var.d;
                String obj3 = s42Var2.j0().getText().toString();
                ((Long) obj2).getClass();
                w52Var.a(arrayList, obj3, z, i, j, z2);
                s42Var2.dismiss();
            }
        }, 0L);
    }

    @Override // g42
    public final boolean Z() {
        return false;
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.O7));
        hashSet.add(Integer.valueOf(fqd.N7));
        hashSet.add(Integer.valueOf(fqd.M7));
        hashSet.add(Integer.valueOf(fqd.L7));
        hashSet.add(Integer.valueOf(fqd.K7));
        hashSet.add(Integer.valueOf(fqd.J7));
        hashSet.add(Integer.valueOf(fqd.I7));
        hashSet.add(Integer.valueOf(fqd.D7));
        hashSet.add(Integer.valueOf(fqd.k5));
        hashSet.add(Integer.valueOf(fqd.X6));
        hashSet.add(Integer.valueOf(fqd.c6));
    }

    public final void d0(e62 e62Var, Object obj) {
        boolean z;
        HashMap hashMap = this.Q;
        if (hashMap.isEmpty() && !this.c0) {
            String a0 = oo6.a0("AttachContactsSlowMode", null, 2131753931, new Object[0]);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
            String M0 = oo6.M0(R.string.AppName, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            dfVar.X = a0;
            w50.v(null, 2131747396, alertDialog$Builder, null);
            return;
        }
        v52 a = v52.a(obj);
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
        vk2 vk2Var = e62Var.d;
        if (vk2Var.getVisibility() != 0) {
            vk2Var.setVisibility(0);
        }
        vk2Var.a(z, true);
        this.d.m1(z ? 1 : 2);
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        z52 z52Var;
        if (i != q28.N || (z52Var = this.T) == null) {
            return;
        }
        z52Var.f();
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
        xz2 xz2Var;
        String str2;
        ArrayList arrayList;
        ArrayList<TLRPC.RestrictionReason> arrayList2;
        int lastIndexOf;
        if (obj instanceof xz2) {
            xz2Var = (xz2) obj;
            TLRPC.User user = xz2Var.m;
            if (user != null) {
                str = user.first_name;
                str2 = user.last_name;
            } else {
                str = xz2Var.i;
                str2 = xz2Var.j;
            }
        } else {
            TLRPC.User user2 = (TLRPC.User) obj;
            xz2 xz2Var2 = new xz2();
            str = user2.first_name;
            xz2Var2.i = str;
            String str3 = user2.last_name;
            xz2Var2.j = str3;
            xz2Var2.e.add(user2.phone);
            xz2Var2.m = user2;
            xz2Var = xz2Var2;
            str2 = str3;
        }
        String m = a03.m(0, str, str2);
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        String str4 = xz2Var.b;
        if (str4 != null) {
            arrayList = an.g2(Uri.withAppendedPath(ContactsContract.Contacts.CONTENT_VCARD_URI, str4), this.d.Q2, true, arrayList3, m);
        } else {
            zm zmVar = new zm();
            zmVar.c = 0;
            String str5 = "TEL;MOBILE:+" + xz2Var.m.phone;
            zmVar.b = str5;
            zmVar.a.add(str5);
            arrayList4.add(zmVar);
            arrayList = null;
        }
        TLRPC.User user3 = xz2Var.m;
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
                StringBuilder sb = tL_userContact_old2.restriction_reason.isEmpty() ? new StringBuilder(tL_userContact_old2.restriction_reason.get(0).text) : new StringBuilder(String.format(Locale.US, "BEGIN:VCARD\nVERSION:3.0\nFN:%1$s\nEND:VCARD", a03.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name)));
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

    @Override // g42
    public int getCurrentItemTop() {
        cw cwVar = this.O;
        if (cwVar.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View childAt = cwVar.getChildAt(0);
        zm9 zm9Var = (zm9) cwVar.J(childAt);
        int top = (childAt.getTop() - this.d.W.c) - an.M(8.0f);
        int i = (top <= 0 || zm9Var == null || zm9Var.b() != 0) ? 0 : top;
        bp0 bp0Var = this.M;
        if (top < 0 || zm9Var == null || zm9Var.b() != 0) {
            bp0Var.a(true, true);
            top = i;
        } else {
            bp0Var.a(false, true);
        }
        this.N.setTranslationY(top);
        return an.M(12.0f) + top;
    }

    @Override // g42
    public int getFirstOffset() {
        return an.M(4.0f) + getListTopPadding();
    }

    @Override // g42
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
            arrayList.add(f0(hashMap.get((v52) obj)));
        }
        return arrayList;
    }

    @Override // g42
    public int getSelectedItemsCount() {
        return this.Q.size();
    }

    @Override // g42
    public ArrayList<jrd> getThemeDescriptions() {
        ArrayList<jrd> arrayList = new ArrayList<>();
        arrayList.add(new jrd(this.V, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.W6));
        arrayList.add(new jrd(this.V, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.b6));
        int i = fqd.k5;
        arrayList.add(new jrd(this.O, 0, new Class[]{e62.class}, new String[]{"nameTextView"}, (Drawable[]) null, (ird) null, i));
        return arrayList;
    }

    public final void h0() {
        View childAt;
        v94 v94Var = this.V;
        if (v94Var.getVisibility() != 0 || (childAt = this.O.getChildAt(0)) == null) {
            return;
        }
        v94Var.setTranslationY((childAt.getTop() + (v94Var.getMeasuredHeight() - getMeasuredHeight())) / 2);
    }

    @Override // g42
    public final void j(ArrayList arrayList) {
        arrayList.add(this.V);
        super.j(arrayList);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        h0();
    }

    @Override // g42
    public final boolean s() {
        return this.a0.h();
    }

    public void setDelegate(w52 w52Var) {
        this.b0 = w52Var;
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
        k42 k42Var = this.a0;
        if (k42Var != null) {
            k42Var.setupBlurredBackground(go0Var.c(k42Var, d0g.a(this.c), false));
        }
    }

    @Override // ypd
    public final void updateColors() {
        try {
            k42 k42Var = this.a0;
            if (k42Var != null) {
                k42Var.updateColors();
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // g42
    public final void w() {
        q28.f(this.d.Q2).n(this, q28.N);
    }

    @Override // zf4
    public final void e0(float f, int i) {
    }
}
