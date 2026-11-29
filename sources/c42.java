// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Point;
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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class c42 extends g22 implements tqb, kp7, v94 {
    public boolean E;
    public final w32 F;
    public final y32 G;
    public final g44 H;
    public final n22 I;
    public final k22 J;
    public t32 K;
    public boolean L;
    public final fn0 n;
    public final FrameLayout r;
    public final fv s;
    public final r32 w;
    public final HashMap x;
    public final ArrayList y;

    public c42(o22 o22Var, wqb wqbVar, Context context) {
        super(o22Var, wqbVar, context);
        this.n = new fn0(0, this, r53.h, 380L, false);
        this.x = new HashMap();
        this.y = new ArrayList();
        this.E = false;
        this.G = new y32(this, context);
        n22 n22Var = new n22(brb.d6, wqbVar, context);
        this.I = n22Var;
        n22Var.setVisibility(4);
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        k22 k22Var = new k22(this.b, wqbVar, context);
        this.J = k22Var;
        k22Var.setPadding(hm.L(4.0f), hm.L(4.0f), hm.L(4.0f), hm.L(4.0f));
        String M0 = nd6.M0(2131745463, null);
        l7 l7Var = k22Var.r;
        l7Var.setHint(M0);
        byte b = 9;
        l7Var.addTextChangedListener(new b7(this, b));
        frameLayout.addView(n22Var, dve.g());
        FrameLayout.LayoutParams d = dve.d(-1, 48.0f, 51, 7.0f, 8.0f, 7.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d).topMargin += hm.m;
        frameLayout.addView(k22Var, d);
        g44 g44Var = new g44(context, wqbVar);
        this.H = g44Var;
        g44Var.c();
        g44Var.setText(nd6.M0(2131747922, null));
        addView(g44Var, dve.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        fv fvVar = new fv(this, context, wqbVar, (byte) 8);
        this.s = fvVar;
        setBlur3Capture(fvVar);
        this.d = fvVar;
        this.h = true;
        this.f = true;
        fvVar.t1();
        fvVar.setClipToPadding(false);
        getContext();
        r32 r32Var = new r32(this, hm.L(9.0f), fvVar, (byte) 0);
        this.w = r32Var;
        fvVar.setLayoutManager(r32Var);
        r32Var.P = false;
        fvVar.setHorizontalScrollBarEnabled(false);
        fvVar.setVerticalScrollBarEnabled(false);
        fvVar.setClipToPadding(false);
        addView(fvVar, dve.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        w32 w32Var = new w32(this, context);
        this.F = w32Var;
        fvVar.setAdapter(w32Var);
        asb.l(fvVar, 21, brb.A5, wqbVar);
        fvVar.setOnItemClickListener(new l0(this, wqbVar, b));
        fvVar.setOnScrollListener(new y(this, (byte) 19));
        fvVar.setOnItemLongClickListener(new o32(this));
        FrameLayout.LayoutParams e = dve.e(-1, 60, 51);
        ((ViewGroup.MarginLayoutParams) e).height += hm.m;
        addView(frameLayout, e);
        op7.f(this.b.G3).b(this, op7.N);
        R();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCurrentTop() {
        fv fvVar = this.s;
        if (fvVar.getChildCount() == 0) {
            return -1000;
        }
        int i = 0;
        View childAt = fvVar.getChildAt(0);
        e99 e99Var = (e99) fvVar.H(childAt);
        if (e99Var == null) {
            return -1000;
        }
        int paddingTop = fvVar.getPaddingTop();
        if (e99Var.b() == 0 && childAt.getTop() >= 0) {
            i = childAt.getTop();
        }
        return paddingTop - i;
    }

    @Override // v94
    public final void B(int i, float f, float f2, w94 w94Var) {
        if (i == 0) {
            n22 n22Var = this.I;
            n22Var.setAlpha(f);
            n22Var.setVisibility(f > 0.0f ? 0 : 4);
        }
    }

    @Override // g22
    public final void C(int i, int i2) {
        int i3;
        o22 o22Var = this.b;
        if (o22Var.o3.Q() > hm.L(20.0f)) {
            i3 = hm.L(8.0f);
            o22Var.r0 = false;
        } else {
            if (!hm.O1()) {
                Point point = hm.q;
                if (point.x > point.y) {
                    i3 = (int) (i2 / 3.5f);
                    o22Var.r0 = true;
                }
            }
            i3 = (i2 / 5) << 1;
            o22Var.r0 = true;
        }
        this.s.s1(0, i3 + hm.m, 0, this.e);
    }

    @Override // g22
    public final void H(g22 g22Var) {
        this.w.g1(0, 0);
    }

    @Override // g22
    public final void J() {
        this.s.A0(0);
    }

    @Override // g22
    public final boolean K(final boolean z, final int i, int i2, final long j, final boolean z2) {
        HashMap hashMap = this.x;
        int i3 = 0;
        if ((hashMap.size() == 0 && this.K == null) || this.E) {
            return false;
        }
        this.E = true;
        final ArrayList arrayList = new ArrayList(hashMap.size());
        ArrayList arrayList2 = this.y;
        int size = arrayList2.size();
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            arrayList.add(Q(hashMap.get((s32) obj)));
        }
        o22 o22Var = this.b;
        return jk.Y(o22Var.G3, o22Var.W0(), o22Var.S0() + arrayList.size(), new rfc() { // from class: p32
            @Override // rfc
            public final void a(Object obj2) {
                c42 c42Var = c42.this;
                t32 t32Var = c42Var.K;
                o22 o22Var2 = c42Var.b;
                String obj3 = o22Var2.V0().getText().toString();
                ((Long) obj2).getClass();
                t32Var.a(arrayList, obj3, z, i, j, z2);
                o22Var2.dismiss();
            }
        }, 0L);
    }

    public final void P(b42 b42Var, Object obj) {
        boolean z;
        HashMap hashMap = this.x;
        if (hashMap.isEmpty() && !this.L) {
            String a0 = nd6.a0("AttachContactsSlowMode", null, 2131753939, new Object[0]);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.a, getContext());
            String M0 = nd6.M0(R.string.AppName, null);
            ie ieVar = alertDialog$Builder.a;
            ieVar.S = M0;
            ieVar.U = a0;
            b10.u(null, 2131747526, alertDialog$Builder, null);
            return;
        }
        s32 a = s32.a(obj);
        boolean containsKey = hashMap.containsKey(a);
        ArrayList arrayList = this.y;
        if (containsKey) {
            hashMap.remove(a);
            arrayList.remove(a);
            z = false;
        } else {
            hashMap.put(a, obj);
            arrayList.add(a);
            z = true;
        }
        vh2 vh2Var = b42Var.d;
        if (vh2Var.getVisibility() != 0) {
            vh2Var.setVisibility(0);
        }
        vh2Var.a(z, true);
        this.b.G1(z ? 1 : 2);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00fd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final TLRPC.TL_userContact_old2 Q(Object obj) {
        String str;
        ow2 ow2Var;
        String str2;
        ArrayList arrayList;
        ArrayList<TLRPC.RestrictionReason> arrayList2;
        int lastIndexOf;
        if (obj instanceof ow2) {
            ow2Var = (ow2) obj;
            TLRPC.User user = ow2Var.m;
            if (user != null) {
                str = user.first_name;
                str2 = user.last_name;
            } else {
                str = ow2Var.i;
                str2 = ow2Var.j;
            }
        } else {
            TLRPC.User user2 = (TLRPC.User) obj;
            ow2 ow2Var2 = new ow2();
            str = user2.first_name;
            ow2Var2.i = str;
            String str3 = user2.last_name;
            ow2Var2.j = str3;
            ow2Var2.e.add(user2.phone);
            ow2Var2.m = user2;
            ow2Var = ow2Var2;
            str2 = str3;
        }
        String m = rw2.m(0, str, str2);
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        String str4 = ow2Var.b;
        if (str4 != null) {
            arrayList = hm.c2(Uri.withAppendedPath(ContactsContract.Contacts.CONTENT_VCARD_URI, str4), this.b.G3, true, arrayList3, m);
        } else {
            gm gmVar = new gm();
            gmVar.c = 0;
            String str5 = "TEL;MOBILE:+" + ow2Var.m.phone;
            gmVar.b = str5;
            gmVar.a.add(str5);
            arrayList4.add(gmVar);
            arrayList = null;
        }
        TLRPC.User user3 = ow2Var.m;
        if (arrayList != null) {
            for (int i = 0; i < arrayList3.size(); i++) {
                gm gmVar2 = (gm) arrayList3.get(i);
                if (gmVar2.c == 0) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= arrayList4.size()) {
                            arrayList4.add(gmVar2);
                            break;
                        }
                        if (((gm) arrayList4.get(i2)).c(false).equals(gmVar2.c(false))) {
                            gmVar2.d = false;
                            break;
                        }
                        i2++;
                    }
                } else {
                    arrayList5.add(gmVar2);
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
                StringBuilder sb = tL_userContact_old2.restriction_reason.isEmpty() ? new StringBuilder(tL_userContact_old2.restriction_reason.get(0).text) : new StringBuilder(String.format(Locale.US, "BEGIN:VCARD\nVERSION:3.0\nFN:%1$s\nEND:VCARD", rw2.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name)));
                lastIndexOf = sb.lastIndexOf("END:VCARD");
                if (lastIndexOf >= 0) {
                    tL_userContact_old2.phone = null;
                    for (int size = arrayList4.size() - 1; size >= 0; size--) {
                        gm gmVar3 = (gm) arrayList4.get(size);
                        boolean z = gmVar3.d;
                        ArrayList arrayList6 = gmVar3.a;
                        if (z) {
                            if (tL_userContact_old2.phone == null) {
                                tL_userContact_old2.phone = gmVar3.c(false);
                            }
                            for (int i3 = 0; i3 < arrayList6.size(); i3++) {
                                sb.insert(lastIndexOf, ((String) arrayList6.get(i3)) + "\n");
                            }
                        }
                    }
                    for (int size2 = arrayList5.size() - 1; size2 >= 0; size2--) {
                        gm gmVar4 = (gm) arrayList5.get(size2);
                        boolean z2 = gmVar4.d;
                        ArrayList arrayList7 = gmVar4.a;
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

    public final void R() {
        this.H.setVisibility(this.s.getAdapter().b() == 2 ? 0 : 8);
        S();
    }

    public final void S() {
        View childAt;
        g44 g44Var = this.H;
        if (g44Var.getVisibility() != 0 || (childAt = this.s.getChildAt(0)) == null) {
            return;
        }
        g44Var.setTranslationY((childAt.getTop() + (g44Var.getMeasuredHeight() - getMeasuredHeight())) / 2);
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.U7));
        hashSet.add(Integer.valueOf(brb.T7));
        hashSet.add(Integer.valueOf(brb.S7));
        hashSet.add(Integer.valueOf(brb.R7));
        hashSet.add(Integer.valueOf(brb.Q7));
        hashSet.add(Integer.valueOf(brb.P7));
        hashSet.add(Integer.valueOf(brb.O7));
        hashSet.add(Integer.valueOf(brb.J7));
        hashSet.add(Integer.valueOf(brb.q5));
        hashSet.add(Integer.valueOf(brb.d7));
        hashSet.add(Integer.valueOf(brb.i6));
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        w32 w32Var;
        if (i != op7.N || (w32Var = this.F) == null) {
            return;
        }
        w32Var.f();
    }

    @Override // g22
    public int getCurrentItemTop() {
        fv fvVar = this.s;
        if (fvVar.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View childAt = fvVar.getChildAt(0);
        e99 e99Var = (e99) fvVar.H(childAt);
        int top = (childAt.getTop() - hm.m) - hm.L(8.0f);
        int i = (top <= 0 || e99Var == null || e99Var.b() != 0) ? 0 : top;
        fn0 fn0Var = this.n;
        if (top < 0 || e99Var == null || e99Var.b() != 0) {
            fn0Var.a(true, true);
            top = i;
        } else {
            fn0Var.a(false, true);
        }
        this.r.setTranslationY(top);
        return hm.L(12.0f) + top;
    }

    @Override // g22
    public int getFirstOffset() {
        return hm.L(4.0f) + getListTopPadding();
    }

    @Override // g22
    public int getListTopPadding() {
        return this.s.getPaddingTop();
    }

    public ArrayList<TLRPC.User> getSelected() {
        HashMap hashMap = this.x;
        ArrayList<TLRPC.User> arrayList = new ArrayList<>(hashMap.size());
        ArrayList arrayList2 = this.y;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(Q(hashMap.get((s32) obj)));
        }
        return arrayList;
    }

    @Override // g22
    public int getSelectedItemsCount() {
        return this.x.size();
    }

    @Override // g22
    public ArrayList<csb> getThemeDescriptions() {
        ArrayList<csb> arrayList = new ArrayList<>();
        arrayList.add(new csb(this.H, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.c7));
        arrayList.add(new csb(this.H, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.h6));
        int i = brb.q5;
        arrayList.add(new csb(this.s, 0, new Class[]{b42.class}, new String[]{"nameTextView"}, (Drawable[]) null, (bsb) null, i));
        return arrayList;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        S();
    }

    @Override // g22
    public final void p() {
        op7.f(this.b.G3).n(this, op7.N);
    }

    public void setDelegate(t32 t32Var) {
        this.K = t32Var;
    }

    public void setMultipleSelectionAllowed(boolean z) {
        this.L = z;
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.b.b.invalidate();
    }

    public void setupBlurredSearchField(lm0 lm0Var) {
        k22 k22Var = this.J;
        if (k22Var != null) {
            k22Var.setupBlurredBackground(lm0Var.c(k22Var, swd.a(this.a), false));
        }
    }

    @Override // tqb
    public final void updateColors() {
        try {
            k22 k22Var = this.J;
            if (k22Var != null) {
                k22Var.updateColors();
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // v94
    public final void X(float f, int i) {
    }
}
