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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class g32 extends k12 implements qrb, hq7, d94 {
    public boolean E;
    public final a32 F;
    public final c32 G;
    public final n34 H;
    public final r12 I;
    public final o12 J;
    public x22 K;
    public boolean L;
    public final fm0 n;
    public final FrameLayout r;
    public final fu s;
    public final v22 w;
    public final HashMap x;
    public final ArrayList y;

    public g32(s12 s12Var, trb trbVar, Context context) {
        super(s12Var, trbVar, context);
        this.n = new fm0(0, this, v43.h, 380L, false);
        this.x = new HashMap();
        this.y = new ArrayList();
        this.E = false;
        this.G = new c32(this, context);
        r12 r12Var = new r12(xrb.d6, trbVar, context);
        this.I = r12Var;
        r12Var.setVisibility(4);
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        o12 o12Var = new o12(this.b, trbVar, context);
        this.J = o12Var;
        o12Var.setPadding(hl.M(4.0f), hl.M(4.0f), hl.M(4.0f), hl.M(4.0f));
        String M0 = xd6.M0(2131745487, null);
        l7 l7Var = o12Var.r;
        l7Var.setHint(M0);
        byte b = 8;
        l7Var.addTextChangedListener(new b7(this, b));
        frameLayout.addView(r12Var, rwe.g());
        FrameLayout.LayoutParams d = rwe.d(-1, 48.0f, 51, 7.0f, 8.0f, 7.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d).topMargin += hl.m;
        frameLayout.addView(o12Var, d);
        n34 n34Var = new n34(context, trbVar);
        this.H = n34Var;
        n34Var.c();
        n34Var.setText(xd6.M0(2131747946, null));
        addView(n34Var, rwe.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        fu fuVar = new fu(this, context, trbVar, b);
        this.s = fuVar;
        setBlur3Capture(fuVar);
        this.d = fuVar;
        this.h = true;
        this.f = true;
        fuVar.u1();
        fuVar.setClipToPadding(false);
        getContext();
        v22 v22Var = new v22(this, hl.M(9.0f), fuVar, (byte) 0);
        this.w = v22Var;
        fuVar.setLayoutManager(v22Var);
        v22Var.P = false;
        fuVar.setHorizontalScrollBarEnabled(false);
        fuVar.setVerticalScrollBarEnabled(false);
        fuVar.setClipToPadding(false);
        addView(fuVar, rwe.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        a32 a32Var = new a32(this, context);
        this.F = a32Var;
        fuVar.setAdapter(a32Var);
        vsb.l(fuVar, 21, xrb.A5, trbVar);
        fuVar.setOnItemClickListener(new l0(this, trbVar, (byte) 9));
        fuVar.setOnScrollListener(new y(this, (byte) 18));
        fuVar.setOnItemLongClickListener(new s22(this));
        FrameLayout.LayoutParams e = rwe.e(-1, 60, 51);
        ((ViewGroup.MarginLayoutParams) e).height += hl.m;
        addView(frameLayout, e);
        lq7.f(this.b.G3).b(this, lq7.N);
        R();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCurrentTop() {
        fu fuVar = this.s;
        if (fuVar.getChildCount() == 0) {
            return -1000;
        }
        int i = 0;
        View childAt = fuVar.getChildAt(0);
        ba9 ba9Var = (ba9) fuVar.H(childAt);
        if (ba9Var == null) {
            return -1000;
        }
        int paddingTop = fuVar.getPaddingTop();
        if (ba9Var.b() == 0 && childAt.getTop() >= 0) {
            i = childAt.getTop();
        }
        return paddingTop - i;
    }

    @Override // d94
    public final void B(int i, float f, float f2, e94 e94Var) {
        if (i == 0) {
            r12 r12Var = this.I;
            r12Var.setAlpha(f);
            r12Var.setVisibility(f > 0.0f ? 0 : 4);
        }
    }

    @Override // k12
    public final void C(int i, int i2) {
        int i3;
        s12 s12Var = this.b;
        if (s12Var.o3.Q() > hl.M(20.0f)) {
            i3 = hl.M(8.0f);
            s12Var.r0 = false;
        } else {
            if (!hl.P1()) {
                Point point = hl.q;
                if (point.x > point.y) {
                    i3 = (int) (i2 / 3.5f);
                    s12Var.r0 = true;
                }
            }
            i3 = (i2 / 5) << 1;
            s12Var.r0 = true;
        }
        this.s.t1(0, i3 + hl.m, 0, this.e);
    }

    @Override // k12
    public final void H(k12 k12Var) {
        this.w.g1(0, 0);
    }

    @Override // k12
    public final void J() {
        this.s.B0(0);
    }

    @Override // k12
    public final boolean L(final boolean z, final int i, int i2, final long j, final boolean z2) {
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
            arrayList.add(Q(hashMap.get((w22) obj)));
        }
        s12 s12Var = this.b;
        return jj.Y(s12Var.G3, s12Var.W0(), s12Var.S0() + arrayList.size(), new ngc() { // from class: t22
            @Override // ngc
            public final void a(Object obj2) {
                g32 g32Var = g32.this;
                x22 x22Var = g32Var.K;
                s12 s12Var2 = g32Var.b;
                String obj3 = s12Var2.V0().getText().toString();
                ((Long) obj2).getClass();
                x22Var.a(arrayList, obj3, z, i, j, z2);
                s12Var2.dismiss();
            }
        }, 0L);
    }

    public final void P(f32 f32Var, Object obj) {
        boolean z;
        HashMap hashMap = this.x;
        if (hashMap.isEmpty() && !this.L) {
            String a0 = xd6.a0("AttachContactsSlowMode", null, 2131753963, new Object[0]);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.a, getContext());
            String M0 = xd6.M0(R.string.AppName, null);
            id idVar = alertDialog$Builder.a;
            idVar.S = M0;
            idVar.U = a0;
            b00.u(null, 2131747550, alertDialog$Builder, null);
            return;
        }
        w22 a = w22.a(obj);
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
        yg2 yg2Var = f32Var.d;
        if (yg2Var.getVisibility() != 0) {
            yg2Var.setVisibility(0);
        }
        yg2Var.a(z, true);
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
        tv2 tv2Var;
        String str2;
        ArrayList arrayList;
        ArrayList<TLRPC.RestrictionReason> arrayList2;
        int lastIndexOf;
        if (obj instanceof tv2) {
            tv2Var = (tv2) obj;
            TLRPC.User user = tv2Var.m;
            if (user != null) {
                str = user.first_name;
                str2 = user.last_name;
            } else {
                str = tv2Var.i;
                str2 = tv2Var.j;
            }
        } else {
            TLRPC.User user2 = (TLRPC.User) obj;
            tv2 tv2Var2 = new tv2();
            str = user2.first_name;
            tv2Var2.i = str;
            String str3 = user2.last_name;
            tv2Var2.j = str3;
            tv2Var2.e.add(user2.phone);
            tv2Var2.m = user2;
            tv2Var = tv2Var2;
            str2 = str3;
        }
        String m = wv2.m(0, str, str2);
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        String str4 = tv2Var.b;
        if (str4 != null) {
            arrayList = hl.d2(Uri.withAppendedPath(ContactsContract.Contacts.CONTENT_VCARD_URI, str4), this.b.G3, true, arrayList3, m);
        } else {
            gl glVar = new gl();
            glVar.c = 0;
            String str5 = "TEL;MOBILE:+" + tv2Var.m.phone;
            glVar.b = str5;
            glVar.a.add(str5);
            arrayList4.add(glVar);
            arrayList = null;
        }
        TLRPC.User user3 = tv2Var.m;
        if (arrayList != null) {
            for (int i = 0; i < arrayList3.size(); i++) {
                gl glVar2 = (gl) arrayList3.get(i);
                if (glVar2.c == 0) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= arrayList4.size()) {
                            arrayList4.add(glVar2);
                            break;
                        }
                        if (((gl) arrayList4.get(i2)).c(false).equals(glVar2.c(false))) {
                            glVar2.d = false;
                            break;
                        }
                        i2++;
                    }
                } else {
                    arrayList5.add(glVar2);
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
                StringBuilder sb = tL_userContact_old2.restriction_reason.isEmpty() ? new StringBuilder(tL_userContact_old2.restriction_reason.get(0).text) : new StringBuilder(String.format(Locale.US, "BEGIN:VCARD\nVERSION:3.0\nFN:%1$s\nEND:VCARD", wv2.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name)));
                lastIndexOf = sb.lastIndexOf("END:VCARD");
                if (lastIndexOf >= 0) {
                    tL_userContact_old2.phone = null;
                    for (int size = arrayList4.size() - 1; size >= 0; size--) {
                        gl glVar3 = (gl) arrayList4.get(size);
                        boolean z = glVar3.d;
                        ArrayList arrayList6 = glVar3.a;
                        if (z) {
                            if (tL_userContact_old2.phone == null) {
                                tL_userContact_old2.phone = glVar3.c(false);
                            }
                            for (int i3 = 0; i3 < arrayList6.size(); i3++) {
                                sb.insert(lastIndexOf, ((String) arrayList6.get(i3)) + "\n");
                            }
                        }
                    }
                    for (int size2 = arrayList5.size() - 1; size2 >= 0; size2--) {
                        gl glVar4 = (gl) arrayList5.get(size2);
                        boolean z2 = glVar4.d;
                        ArrayList arrayList7 = glVar4.a;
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
        n34 n34Var = this.H;
        if (n34Var.getVisibility() != 0 || (childAt = this.s.getChildAt(0)) == null) {
            return;
        }
        n34Var.setTranslationY((childAt.getTop() + (n34Var.getMeasuredHeight() - getMeasuredHeight())) / 2);
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.U7));
        hashSet.add(Integer.valueOf(xrb.T7));
        hashSet.add(Integer.valueOf(xrb.S7));
        hashSet.add(Integer.valueOf(xrb.R7));
        hashSet.add(Integer.valueOf(xrb.Q7));
        hashSet.add(Integer.valueOf(xrb.P7));
        hashSet.add(Integer.valueOf(xrb.O7));
        hashSet.add(Integer.valueOf(xrb.J7));
        hashSet.add(Integer.valueOf(xrb.q5));
        hashSet.add(Integer.valueOf(xrb.d7));
        hashSet.add(Integer.valueOf(xrb.i6));
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        a32 a32Var;
        if (i != lq7.N || (a32Var = this.F) == null) {
            return;
        }
        a32Var.f();
    }

    @Override // k12
    public int getCurrentItemTop() {
        fu fuVar = this.s;
        if (fuVar.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View childAt = fuVar.getChildAt(0);
        ba9 ba9Var = (ba9) fuVar.H(childAt);
        int top = (childAt.getTop() - hl.m) - hl.M(8.0f);
        int i = (top <= 0 || ba9Var == null || ba9Var.b() != 0) ? 0 : top;
        fm0 fm0Var = this.n;
        if (top < 0 || ba9Var == null || ba9Var.b() != 0) {
            fm0Var.a(true, true);
            top = i;
        } else {
            fm0Var.a(false, true);
        }
        this.r.setTranslationY(top);
        return hl.M(12.0f) + top;
    }

    @Override // k12
    public int getFirstOffset() {
        return hl.M(4.0f) + getListTopPadding();
    }

    @Override // k12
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
            arrayList.add(Q(hashMap.get((w22) obj)));
        }
        return arrayList;
    }

    @Override // k12
    public int getSelectedItemsCount() {
        return this.x.size();
    }

    @Override // k12
    public ArrayList<xsb> getThemeDescriptions() {
        ArrayList<xsb> arrayList = new ArrayList<>();
        arrayList.add(new xsb(this.H, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.c7));
        arrayList.add(new xsb(this.H, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.h6));
        int i = xrb.q5;
        arrayList.add(new xsb(this.s, 0, new Class[]{f32.class}, new String[]{"nameTextView"}, (Drawable[]) null, (wsb) null, i));
        return arrayList;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        S();
    }

    @Override // k12
    public final void p() {
        lq7.f(this.b.G3).n(this, lq7.N);
    }

    public void setDelegate(x22 x22Var) {
        this.K = x22Var;
    }

    public void setMultipleSelectionAllowed(boolean z) {
        this.L = z;
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.b.b.invalidate();
    }

    public void setupBlurredSearchField(ll0 ll0Var) {
        o12 o12Var = this.J;
        if (o12Var != null) {
            o12Var.setupBlurredBackground(ll0Var.c(o12Var, cyd.a(this.a), false));
        }
    }

    @Override // qrb
    public final void updateColors() {
        try {
            o12 o12Var = this.J;
            if (o12Var != null) {
                o12Var.updateColors();
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // d94
    public final void X(float f, int i) {
    }
}
