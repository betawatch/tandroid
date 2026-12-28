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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class i42 extends j22 implements tie, uv7, kc4 {
    public final fo0 M;
    public final FrameLayout N;
    public final ov O;
    public final x32 P;
    public final HashMap Q;
    public final ArrayList R;
    public boolean S;
    public final c42 T;
    public final e42 U;
    public final g64 V;
    public final t22 W;
    public final n22 a0;
    public z32 b0;
    public boolean c0;

    public i42(v22 v22Var, wie wieVar, Context context) {
        super(v22Var, wieVar, context);
        this.M = new fo0(0, this, h63.h, 380L, false);
        this.Q = new HashMap();
        this.R = new ArrayList();
        this.S = false;
        this.U = new e42(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.N = frameLayout;
        n22 n22Var = new n22(this.d, wieVar, context);
        this.a0 = n22Var;
        t22 t22Var = new t22(context, this.d, new ld1((Object) n22Var, (byte) 21));
        this.W = t22Var;
        n22Var.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
        String M0 = ki6.M0(2131745329, null);
        l7 l7Var = n22Var.r;
        l7Var.setHint(M0);
        l7Var.addTextChangedListener(new u(this, (byte) 10));
        frameLayout.addView(t22Var, nqh.g());
        FrameLayout.LayoutParams d = nqh.d(-1, 48.0f, 51, 7.0f, 8.0f, 7.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d).topMargin += this.d.W.c;
        frameLayout.addView(n22Var, d);
        g64 g64Var = new g64(context, wieVar);
        this.V = g64Var;
        g64Var.c();
        g64Var.setText(ki6.M0(2131747792, null));
        addView(g64Var, nqh.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        ov ovVar = new ov(this, context, wieVar, (byte) 8);
        this.O = ovVar;
        setBlur3Capture(ovVar);
        this.r = true;
        this.n = true;
        ovVar.z1();
        ovVar.setClipToPadding(false);
        getContext();
        x32 x32Var = new x32(this, nm.M(9.0f), ovVar, (byte) 0);
        this.P = x32Var;
        ovVar.setLayoutManager(x32Var);
        x32Var.P = false;
        ovVar.setHorizontalScrollBarEnabled(false);
        ovVar.setVerticalScrollBarEnabled(false);
        ovVar.setClipToPadding(false);
        addView(ovVar, nqh.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        c42 c42Var = new c42(this, context);
        this.T = c42Var;
        ovVar.setAdapter(c42Var);
        cke.l(ovVar, 21, aje.u5, wieVar);
        ovVar.setOnItemClickListener(new k0(this, wieVar, (byte) 9));
        ovVar.setOnScrollListener(new x(this, (byte) 20));
        ovVar.setOnItemLongClickListener(new u32(this));
        FrameLayout.LayoutParams e = nqh.e(-1, 60, 51);
        ((ViewGroup.MarginLayoutParams) e).height += this.d.W.c;
        addView(frameLayout, e);
        yv7.f(this.d.Q2).b(this, yv7.N);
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
        ue9 ue9Var = (ue9) ovVar.J(childAt);
        if (ue9Var == null) {
            return -1000;
        }
        int paddingTop = ovVar.getPaddingTop();
        if (ue9Var.b() == 0 && childAt.getTop() >= 0) {
            i = childAt.getTop();
        }
        return paddingTop - i;
    }

    @Override // kc4
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        if (i == 0) {
            this.W.setFadeAlpha(f);
        }
    }

    @Override // j22
    public final void M(int i, int i2) {
        int i3;
        v22 v22Var = this.d;
        if (v22Var.B2.J() > nm.M(20.0f)) {
            i3 = nm.M(8.0f);
            v22Var.M = false;
        } else {
            i3 = v22Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1;
            v22Var.M = true;
        }
        this.O.y1(0, i3 + v22Var.W.c, 0, this.f);
    }

    @Override // j22
    public final void T(j22 j22Var) {
        this.P.g1(0, 0);
    }

    @Override // j22
    public final void V() {
        this.O.E0(0);
    }

    @Override // j22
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
            arrayList.add(f0(hashMap.get((y32) obj)));
        }
        v22 v22Var = this.d;
        return qk.Y(v22Var.Q2, v22Var.k0(), v22Var.f0() + arrayList.size(), new d8f() { // from class: v32
            @Override // d8f
            public final void a(Object obj2) {
                i42 i42Var = i42.this;
                z32 z32Var = i42Var.b0;
                v22 v22Var2 = i42Var.d;
                String obj3 = v22Var2.j0().getText().toString();
                ((Long) obj2).getClass();
                z32Var.p0(arrayList, obj3, z, i, j, z2);
                v22Var2.dismiss();
            }
        }, 0L);
    }

    @Override // j22
    public final boolean Z() {
        return false;
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.O7));
        hashSet.add(Integer.valueOf(aje.N7));
        hashSet.add(Integer.valueOf(aje.M7));
        hashSet.add(Integer.valueOf(aje.L7));
        hashSet.add(Integer.valueOf(aje.K7));
        hashSet.add(Integer.valueOf(aje.J7));
        hashSet.add(Integer.valueOf(aje.I7));
        hashSet.add(Integer.valueOf(aje.D7));
        hashSet.add(Integer.valueOf(aje.k5));
        hashSet.add(Integer.valueOf(aje.X6));
        hashSet.add(Integer.valueOf(aje.c6));
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        c42 c42Var;
        if (i != yv7.N || (c42Var = this.T) == null) {
            return;
        }
        c42Var.f();
    }

    public final void e0(h42 h42Var, Object obj) {
        boolean z;
        HashMap hashMap = this.Q;
        if (hashMap.isEmpty() && !this.c0) {
            String a0 = ki6.a0("AttachContactsSlowMode", null, 2131753931, new Object[0]);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
            String M0 = ki6.M0(R.string.AppName, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = a0;
            h50.v(null, 2131747396, alertDialog$Builder, null);
            return;
        }
        y32 a = y32.a(obj);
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
        ji2 ji2Var = h42Var.d;
        if (ji2Var.getVisibility() != 0) {
            ji2Var.setVisibility(0);
        }
        ji2Var.a(z, true);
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
        ex2 ex2Var;
        String str2;
        ArrayList arrayList;
        ArrayList<wlc> arrayList2;
        int lastIndexOf;
        if (obj instanceof ex2) {
            ex2Var = (ex2) obj;
            qzc qzcVar = ex2Var.m;
            if (qzcVar != null) {
                str = qzcVar.first_name;
                str2 = qzcVar.last_name;
            } else {
                str = ex2Var.i;
                str2 = ex2Var.j;
            }
        } else {
            qzc qzcVar2 = (qzc) obj;
            ex2 ex2Var2 = new ex2();
            str = qzcVar2.first_name;
            ex2Var2.i = str;
            String str3 = qzcVar2.last_name;
            ex2Var2.j = str3;
            ex2Var2.e.add(qzcVar2.phone);
            ex2Var2.m = qzcVar2;
            ex2Var = ex2Var2;
            str2 = str3;
        }
        String m = hx2.m(0, str, str2);
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        String str4 = ex2Var.b;
        if (str4 != null) {
            arrayList = nm.g2(Uri.withAppendedPath(ContactsContract.Contacts.CONTENT_VCARD_URI, str4), this.d.Q2, true, arrayList3, m);
        } else {
            mm mmVar = new mm();
            mmVar.c = 0;
            String str5 = "TEL;MOBILE:+" + ex2Var.m.phone;
            mmVar.b = str5;
            mmVar.a.add(str5);
            arrayList4.add(mmVar);
            arrayList = null;
        }
        qzc qzcVar3 = ex2Var.m;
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
                qzc qzcVar4 = (qzc) arrayList.get(0);
                arrayList2 = qzcVar4.restriction_reason;
                if (TextUtils.isEmpty(str)) {
                    str = qzcVar4.first_name;
                    str2 = qzcVar4.last_name;
                }
                TLRPC.TL_userContact_old2 tL_userContact_old2 = new TLRPC.TL_userContact_old2();
                if (qzcVar3 == null) {
                    tL_userContact_old2.id = qzcVar3.id;
                    tL_userContact_old2.access_hash = qzcVar3.access_hash;
                    tL_userContact_old2.photo = qzcVar3.photo;
                    tL_userContact_old2.status = qzcVar3.status;
                    tL_userContact_old2.first_name = qzcVar3.first_name;
                    tL_userContact_old2.last_name = qzcVar3.last_name;
                    tL_userContact_old2.phone = qzcVar3.phone;
                    if (arrayList2 != null) {
                        tL_userContact_old2.restriction_reason = arrayList2;
                    }
                } else {
                    tL_userContact_old2.first_name = str;
                    tL_userContact_old2.last_name = str2;
                }
                StringBuilder sb = tL_userContact_old2.restriction_reason.isEmpty() ? new StringBuilder(tL_userContact_old2.restriction_reason.get(0).text) : new StringBuilder(String.format(Locale.US, "BEGIN:VCARD\nVERSION:3.0\nFN:%1$s\nEND:VCARD", hx2.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name)));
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
                    wlc wlcVar = new wlc();
                    wlcVar.text = sb.toString();
                    wlcVar.reason = "";
                    wlcVar.platform = "";
                    tL_userContact_old2.restriction_reason.add(wlcVar);
                }
                return tL_userContact_old2;
            }
        }
        arrayList2 = null;
        TLRPC.TL_userContact_old2 tL_userContact_old22 = new TLRPC.TL_userContact_old2();
        if (qzcVar3 == null) {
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

    @Override // j22
    public int getCurrentItemTop() {
        ov ovVar = this.O;
        if (ovVar.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View childAt = ovVar.getChildAt(0);
        ue9 ue9Var = (ue9) ovVar.J(childAt);
        int top = (childAt.getTop() - this.d.W.c) - nm.M(8.0f);
        int i = (top <= 0 || ue9Var == null || ue9Var.b() != 0) ? 0 : top;
        fo0 fo0Var = this.M;
        if (top < 0 || ue9Var == null || ue9Var.b() != 0) {
            fo0Var.a(true, true);
            top = i;
        } else {
            fo0Var.a(false, true);
        }
        this.N.setTranslationY(top);
        return nm.M(12.0f) + top;
    }

    @Override // j22
    public int getFirstOffset() {
        return nm.M(4.0f) + getListTopPadding();
    }

    @Override // j22
    public int getListTopPadding() {
        return this.O.getPaddingTop();
    }

    public ArrayList<qzc> getSelected() {
        HashMap hashMap = this.Q;
        ArrayList<qzc> arrayList = new ArrayList<>(hashMap.size());
        ArrayList arrayList2 = this.R;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(f0(hashMap.get((y32) obj)));
        }
        return arrayList;
    }

    @Override // j22
    public int getSelectedItemsCount() {
        return this.Q.size();
    }

    @Override // j22
    public ArrayList<eke> getThemeDescriptions() {
        ArrayList<eke> arrayList = new ArrayList<>();
        arrayList.add(new eke(this.V, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.W6));
        arrayList.add(new eke(this.V, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.b6));
        int i = aje.k5;
        arrayList.add(new eke(this.O, 0, new Class[]{h42.class}, new String[]{"nameTextView"}, (Drawable[]) null, (dke) null, i));
        return arrayList;
    }

    public final void h0() {
        View childAt;
        g64 g64Var = this.V;
        if (g64Var.getVisibility() != 0 || (childAt = this.O.getChildAt(0)) == null) {
            return;
        }
        g64Var.setTranslationY((childAt.getTop() + (g64Var.getMeasuredHeight() - getMeasuredHeight())) / 2);
    }

    @Override // j22
    public final void j(ArrayList arrayList) {
        arrayList.add(this.V);
        super.j(arrayList);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        h0();
    }

    @Override // j22
    public final boolean s() {
        return this.a0.h();
    }

    public void setDelegate(z32 z32Var) {
        this.b0 = z32Var;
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
        n22 n22Var = this.a0;
        if (n22Var != null) {
            n22Var.setupBlurredBackground(kn0Var.c(n22Var, ksg.a(this.c), false));
        }
    }

    @Override // tie
    public final void updateColors() {
        try {
            n22 n22Var = this.a0;
            if (n22Var != null) {
                n22Var.updateColors();
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // j22
    public final void w() {
        yv7.f(this.d.Q2).n(this, yv7.N);
    }

    @Override // kc4
    public final void a0(float f, int i) {
    }
}
