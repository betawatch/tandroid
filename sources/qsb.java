// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class qsb extends d01 implements m28 {
    public static final /* synthetic */ int W1 = 0;
    public int A1;
    public int B1;
    public final ArrayList C1;
    public boolean D1;
    public boolean E1;
    public int F1;
    public int G1;
    public boolean H1;
    public HashMap I1;
    public int J1;
    public final Paint K1;
    public ArrayList L1;
    public zrb M1;
    public ege N1;
    public dsb O1;
    public ege P1;
    public wsb Q1;
    public final boolean R1;
    public boolean S1;
    public boolean T1;
    public BitmapDrawable U1;
    public vsb V1;
    public yt1 k1;
    public TLRPC.InputPeer l1;
    public final ArrayList m1;
    public final HashMap n1;
    public int o1;
    public final ArrayList p1;
    public final ArrayList q1;
    public final HashMap r1;
    public int s1;
    public final HashSet t1;
    public boolean u1;
    public boolean v1;
    public boolean w1;
    public boolean x1;
    public boolean y1;
    public boolean z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [int] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r23v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v20, types: [android.content.SharedPreferences] */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16, types: [int] */
    /* JADX WARN: Type inference failed for: r5v20 */
    public qsb(Context context, int i, ta3 ta3Var) {
        super(1, (bqd) ta3Var, context, true);
        boolean z;
        char c;
        boolean z2 = true;
        ArrayList arrayList = new ArrayList();
        this.m1 = arrayList;
        HashMap hashMap = new HashMap();
        this.n1 = hashMap;
        char c2 = 0;
        this.o1 = 0;
        ArrayList arrayList2 = new ArrayList();
        this.p1 = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        this.q1 = arrayList3;
        HashMap hashMap2 = new HashMap();
        this.r1 = hashMap2;
        this.s1 = 0;
        this.t1 = new HashSet();
        this.u1 = true;
        this.v1 = true;
        this.w1 = false;
        this.x1 = true;
        this.y1 = true;
        this.z1 = false;
        this.A1 = 0;
        this.B1 = 1;
        this.C1 = new ArrayList();
        this.F1 = 1;
        this.G1 = 4;
        this.I1 = new HashMap();
        this.J1 = 86400;
        this.K1 = new Paint(1);
        this.R1 = true;
        this.S1 = false;
        this.J1 = i;
        String string = wp7.w1(this.a).d4.getString("story_prv_contacts", null);
        if (string != null) {
            String[] split = string.split(",");
            arrayList3.clear();
            for (String str : split) {
                try {
                    arrayList3.add(Long.valueOf(Long.parseLong(str)));
                } catch (Exception unused) {
                }
            }
        }
        String string2 = wp7.w1(this.a).d4.getString("story_prv_grpcontacts", null);
        if (string2 != null) {
            String[] split2 = string2.split(";");
            hashMap2.clear();
            int i2 = 0;
            while (i2 < split2.length) {
                String[] split3 = split2[i2].split(",");
                if (split3.length > 0) {
                    try {
                        long parseLong = Long.parseLong(split3[c2]);
                        z = z2;
                        ArrayList arrayList4 = new ArrayList();
                        c = c2;
                        for (?? r5 = z; r5 < split3.length; r5++) {
                            arrayList4.add(Long.valueOf(Long.parseLong(split3[r5])));
                        }
                        hashMap2.put(Long.valueOf(parseLong), arrayList4);
                    } catch (Exception unused2) {
                    }
                    i2++;
                    c2 = c;
                    z2 = z;
                }
                z = z2;
                c = c2;
                i2++;
                c2 = c;
                z2 = z;
            }
        }
        boolean z3 = z2;
        ?? r23 = c2;
        String string3 = wp7.w1(this.a).d4.getString("story_prv_everyoneexcept", null);
        if (string3 != null) {
            String[] split4 = string3.split(",");
            arrayList.clear();
            for (int i3 = r23 == true ? 1 : 0; i3 < split4.length; i3++) {
                try {
                    arrayList.add(Long.valueOf(Long.parseLong(split4[i3])));
                } catch (Exception unused3) {
                }
            }
        }
        String string4 = wp7.w1(this.a).d4.getString("story_prv_grpeveryoneexcept", null);
        if (string4 != null) {
            String[] split5 = string4.split(";");
            hashMap.clear();
            for (int i4 = r23 == true ? 1 : 0; i4 < split5.length; i4++) {
                String[] split6 = split5[i4].split(",");
                if (split6.length > 0) {
                    try {
                        long parseLong2 = Long.parseLong(split6[r23 == true ? 1 : 0]);
                        ArrayList arrayList5 = new ArrayList();
                        for (?? r14 = z3; r14 < split6.length; r14++) {
                            arrayList5.add(Long.valueOf(Long.parseLong(split6[r14])));
                        }
                        hashMap.put(Long.valueOf(parseLong2), arrayList5);
                    } catch (Exception unused4) {
                    }
                }
            }
        }
        String string5 = wp7.w1(this.a).d4.getString("story_prv_excluded", null);
        if (string5 != null) {
            String[] split7 = string5.split(",");
            arrayList2.clear();
            for (int i5 = r23 == true ? 1 : 0; i5 < split7.length; i5++) {
                try {
                    arrayList2.add(Long.valueOf(Long.parseLong(split7[i5])));
                } catch (Exception unused5) {
                }
            }
        }
        this.s1 = I0(arrayList3, hashMap2).size();
        this.o1 = I0(arrayList, hashMap).size();
        this.v1 = !wp7.w1(this.a).d4.getBoolean("story_noforwards", r23);
        this.w1 = wp7.w1(this.a).d4.getBoolean("story_keep", z3);
        G0(context);
        this.k1.setAdapter(new srb(this, context, (byte) 0));
        ms7 b0 = ms7.b0(this.a);
        b0.a.b(new yob(this, b0, (byte) 14));
        wp7.w1(this.a).S1().R();
        wp7.w1(this.a).S1().T();
    }

    public static HashSet I0(ArrayList arrayList, HashMap hashMap) {
        HashSet hashSet = new HashSet();
        if (arrayList != null) {
            hashSet.addAll(arrayList);
        }
        if (hashMap != null) {
            Iterator it = hashMap.values().iterator();
            while (it.hasNext()) {
                hashSet.addAll((ArrayList) it.next());
            }
        }
        return hashSet;
    }

    public final void A0(boolean z) {
        this.x1 = z;
        yt1 yt1Var = this.k1;
        if (yt1Var != null) {
            for (View view : yt1Var.getViewPages()) {
                if (view instanceof lsb) {
                    ((lsb) view).f(false);
                }
            }
        }
    }

    public final void B0() {
        fsb fsbVar;
        for (View view : this.k1.getViewPages()) {
            if ((view instanceof lsb) && (fsbVar = ((lsb) view).y) != null) {
                an.x1(fsbVar.b);
            }
        }
    }

    @Override // d01
    public final void C() {
        q28.f(this.a).n(this, q28.N);
        q28.f(this.a).n(this, q28.d3);
        q28.f(this.a).n(this, q28.f3);
        super.C();
    }

    public final void C0(osb osbVar, Runnable runnable, boolean z) {
        ArrayList arrayList = new ArrayList();
        if (this.L1 != null) {
            wp7 w1 = wp7.w1(this.a);
            for (int i = 0; i < this.L1.size(); i++) {
                String str = (String) this.L1.get(i);
                TLObject g2 = w1.g2(str);
                if (g2 instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) g2;
                    TLRPC.User b2 = w1.b2(Long.valueOf(user.id));
                    if (b2 != null) {
                        user = b2;
                    }
                    if (!user.bot && !osbVar.b(user)) {
                        arrayList.add(str);
                    }
                }
            }
        }
        byte b = 16;
        if (arrayList.isEmpty() || z) {
            View view = this.k1.getViewPages()[0];
            y71 y71Var = view instanceof lsb ? ((lsb) view).w : null;
            if (y71Var != null) {
                y71Var.setLoading(true);
            }
            zrb zrbVar = this.M1;
            if (zrbVar != null) {
                zrbVar.c(osbVar, this.u1, this.v1, this.w1, this.z1, this.l1, this.A1, new yob(y71Var, runnable, b), new ubb((Object) y71Var, (byte) 27));
                return;
            } else {
                runnable.run();
                return;
            }
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        for (int i2 = 0; i2 < Math.min(2, arrayList.size()); i2++) {
            if (i2 > 0) {
                spannableStringBuilder.append((CharSequence) ", ");
            }
            SpannableString spannableString = new SpannableString("@" + ((String) arrayList.get(i2)));
            spannableString.setSpan(new wae(an.o()), 0, spannableString.length(), 33);
            spannableStringBuilder.append((CharSequence) spannableString);
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
        String M0 = oo6.M0(2131743939, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = an.L2(oo6.M0(2131743938, null), spannableStringBuilder, "%s");
        alertDialog$Builder.j(oo6.M0(2131746309, null), new ek8(this, osbVar, runnable, b));
        g09.z(null, 2131752532, alertDialog$Builder, null);
    }

    public final ArrayList D0() {
        ArrayList E0 = E0();
        int i = 0;
        while (i < E0.size()) {
            TLObject tLObject = (TLObject) E0.get(i);
            if ((tLObject instanceof TLRPC.User) && !((TLRPC.User) tLObject).close_friend) {
                E0.remove(i);
                i--;
            }
            i++;
        }
        return E0;
    }

    public final ArrayList E0() {
        TLRPC.User b2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = a03.r(this.a).i0;
        if (arrayList2 == null || arrayList2.isEmpty()) {
            a03.r(this.a).A(0L, false);
        }
        wp7 w1 = wp7.w1(this.a);
        if (arrayList2 != null) {
            for (int i = 0; i < arrayList2.size(); i++) {
                TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) arrayList2.get(i);
                if (tL_contact != null && (b2 = w1.b2(Long.valueOf(tL_contact.user_id))) != null && !nee.D(b2) && !b2.bot && b2.id != 777000) {
                    arrayList.add(b2);
                }
            }
        }
        return arrayList;
    }

    public final int F0(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull P0 = wp7.w1(this.a).P0(chat.id);
        if (P0 != null && (i = P0.participants_count) > 0) {
            return i;
        }
        HashMap hashMap = this.I1;
        return (hashMap == null || (num = (Integer) hashMap.get(Long.valueOf(chat.id))) == null) ? chat.participants_count : num.intValue();
    }

    public final void G0(Context context) {
        p51.a(this.c, new d10((byte) 13));
        q28.f(this.a).b(this, q28.N);
        q28.f(this.a).b(this, q28.d3);
        q28.f(this.a).b(this, q28.f3);
        int i = fqd.b5;
        this.K1.setColor(fqd.u0(i, this.K0));
        G(i);
        this.b = new yrb(this, context);
        yt1 yt1Var = new yt1((byte) 8, context, this);
        this.k1 = yt1Var;
        int i2 = this.v0;
        yt1Var.setPadding(i2, 0, i2, 0);
        this.b.addView(this.k1, hyg.e(-1, -1, q28.D1));
    }

    public final void H0(boolean z) {
        this.S1 = z;
        yt1 yt1Var = this.k1;
        if (yt1Var != null) {
            for (View view : yt1Var.getViewPages()) {
                if (view instanceof lsb) {
                    lsb lsbVar = (lsb) view;
                    lsbVar.h(false);
                    lsbVar.f(false);
                }
            }
        }
    }

    public final void J0(int i) {
        this.B1 = i;
        yt1 yt1Var = this.k1;
        if (yt1Var != null) {
            for (View view : yt1Var.getViewPages()) {
                if (view instanceof lsb) {
                    ((lsb) view).f(false);
                }
            }
        }
    }

    public final void K0(Bitmap bitmap) {
        this.U1 = bitmap == null ? null : new BitmapDrawable(bitmap);
        yt1 yt1Var = this.k1;
        if (yt1Var != null) {
            for (View view : yt1Var.getViewPages()) {
                if (view instanceof lsb) {
                    lsb lsbVar = (lsb) view;
                    lsbVar.h(false);
                    lsbVar.f(false);
                }
            }
        }
    }

    public final void L0() {
        this.D1 = true;
        View[] viewPages = this.k1.getViewPages();
        View view = viewPages[0];
        if (view instanceof lsb) {
            lsb lsbVar = (lsb) view;
            lsbVar.b(lsbVar.a);
        }
        View view2 = viewPages[1];
        if (view2 instanceof lsb) {
            lsb lsbVar2 = (lsb) view2;
            lsbVar2.b(lsbVar2.a);
        }
    }

    public final void M0(TLRPC.InputPeer inputPeer) {
        this.l1 = inputPeer;
        this.t1.clear();
        View[] viewPages = this.k1.getViewPages();
        View view = viewPages[0];
        if (view instanceof lsb) {
            lsb lsbVar = (lsb) view;
            lsbVar.b(lsbVar.a);
        }
        View view2 = viewPages[1];
        if (view2 instanceof lsb) {
            lsb lsbVar2 = (lsb) view2;
            lsbVar2.b(lsbVar2.a);
        }
    }

    public final void N0(osb osbVar) {
        if (osbVar != null) {
            HashMap hashMap = osbVar.d;
            int i = osbVar.a;
            ArrayList arrayList = osbVar.c;
            this.G1 = i;
            if (i == 2) {
                ArrayList arrayList2 = this.p1;
                arrayList2.clear();
                arrayList2.addAll(arrayList);
            } else if (i == 3) {
                ArrayList arrayList3 = this.q1;
                arrayList3.clear();
                arrayList3.addAll(arrayList);
                HashMap hashMap2 = this.r1;
                hashMap2.clear();
                hashMap2.putAll(hashMap);
                this.s1 = I0(arrayList3, hashMap2).size();
            } else if (i == 4) {
                ArrayList arrayList4 = this.m1;
                arrayList4.clear();
                arrayList4.addAll(arrayList);
                HashMap hashMap3 = this.n1;
                hashMap3.clear();
                hashMap3.putAll(hashMap);
                this.o1 = I0(arrayList4, hashMap3).size();
            }
            if (i == 5) {
                this.H1 = true;
                this.F1 = 5;
                ArrayList arrayList5 = this.C1;
                arrayList5.clear();
                arrayList5.addAll(osbVar.f);
                this.k1.setPosition(1);
            }
            View[] viewPages = this.k1.getViewPages();
            View view = viewPages[0];
            if (view instanceof lsb) {
                lsb lsbVar = (lsb) view;
                lsbVar.b(lsbVar.a);
            }
            View view2 = viewPages[1];
            if (view2 instanceof lsb) {
                lsb lsbVar2 = (lsb) view2;
                lsbVar2.b(lsbVar2.a);
            }
        }
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        yt1 yt1Var = this.k1;
        if (yt1Var != null) {
            int i3 = 0;
            if (i == q28.N) {
                View[] viewPages = yt1Var.getViewPages();
                View view = viewPages[0];
                if (view instanceof lsb) {
                    ((lsb) view).h(true);
                }
                View view2 = viewPages[1];
                if (view2 instanceof lsb) {
                    ((lsb) view2).h(true);
                    return;
                }
                return;
            }
            if (i != q28.d3) {
                if (i == q28.f3) {
                    View[] viewPages2 = yt1Var.getViewPages();
                    while (i3 < viewPages2.length) {
                        View view3 = viewPages2[i3];
                        if (view3 instanceof lsb) {
                            lsb lsbVar = (lsb) view3;
                            if (lsbVar.a == 0) {
                                lsbVar.h(true);
                            }
                        }
                        i3++;
                    }
                    return;
                }
                return;
            }
            View[] viewPages3 = yt1Var.getViewPages();
            while (i3 < viewPages3.length) {
                View view4 = viewPages3[i3];
                if (view4 instanceof lsb) {
                    lsb lsbVar2 = (lsb) view4;
                    int i4 = lsbVar2.a;
                    if (i4 == 6) {
                        lsbVar2.a(true);
                    } else if (i4 == 0) {
                        lsbVar2.h(true);
                    }
                }
                i3++;
            }
        }
    }

    @Override // d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        osb osbVar;
        ege egeVar = this.N1;
        ArrayList arrayList = this.p1;
        HashMap hashMap = this.n1;
        ArrayList arrayList2 = this.m1;
        HashMap hashMap2 = this.r1;
        ArrayList arrayList3 = this.q1;
        if (egeVar != null) {
            int i = this.G1;
            if (i == 3) {
                osbVar = new osb(this.G1, this.a, new ArrayList(I0(arrayList3, hashMap2)));
                ArrayList arrayList4 = osbVar.c;
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
                HashMap hashMap3 = osbVar.d;
                hashMap3.clear();
                hashMap3.putAll(hashMap2);
            } else if (i == 4) {
                osbVar = new osb(this.G1, this.a, new ArrayList(I0(arrayList2, hashMap)));
                ArrayList arrayList5 = osbVar.c;
                arrayList5.clear();
                arrayList5.addAll(arrayList2);
                HashMap hashMap4 = osbVar.d;
                hashMap4.clear();
                hashMap4.putAll(hashMap);
            } else {
                int i2 = this.a;
                osbVar = i == 2 ? new osb(i, i2, arrayList) : new osb(i, i2, (ArrayList) null);
            }
            this.N1.a(osbVar);
            this.N1 = null;
        }
        p51.h(this.c);
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : hashMap2.entrySet()) {
            if (sb.length() > 0) {
                sb.append(";");
            }
            sb.append(entry.getKey());
            sb.append(",");
            sb.append(TextUtils.join(",", (Iterable) entry.getValue()));
        }
        StringBuilder sb2 = new StringBuilder();
        for (Map.Entry entry2 : hashMap.entrySet()) {
            if (sb2.length() > 0) {
                sb2.append(";");
            }
            sb2.append(entry2.getKey());
            sb2.append(",");
            sb2.append(TextUtils.join(",", (Iterable) entry2.getValue()));
        }
        wp7.w1(this.a).d4.edit().putString("story_prv_everyoneexcept", TextUtils.join(",", arrayList2)).putString("story_prv_grpeveryoneexcept", sb2.toString()).putString("story_prv_contacts", TextUtils.join(",", arrayList3)).putString("story_prv_grpcontacts", sb.toString()).putString("story_prv_excluded", TextUtils.join(",", arrayList)).putBoolean("story_noforwards", !this.v1).putBoolean("story_keep", this.w1).apply();
        super.dismiss();
    }

    @Override // d01
    public final void m0() {
        super.m0();
        try {
            this.K1.setColor(fqd.u0(fqd.b5, this.K0));
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // d01, android.app.Dialog
    public final void onBackPressed() {
        if (this.k1.getCurrentPosition() <= 0) {
            super.onBackPressed();
            return;
        }
        B0();
        this.k1.E(r1.getCurrentPosition() - 1);
    }

    @Override // d01
    public final boolean z() {
        View currentView = this.k1.getCurrentView();
        if (currentView instanceof lsb) {
            return ((lsb) currentView).W;
        }
        return true;
    }

    public qsb(Context context, bqd bqdVar) {
        super(1, bqdVar, context, true);
        this.m1 = new ArrayList();
        this.n1 = new HashMap();
        this.o1 = 0;
        this.p1 = new ArrayList();
        this.q1 = new ArrayList();
        this.r1 = new HashMap();
        this.s1 = 0;
        this.t1 = new HashSet();
        this.u1 = true;
        this.v1 = true;
        this.w1 = false;
        this.x1 = true;
        this.y1 = true;
        this.z1 = false;
        this.A1 = 0;
        this.B1 = 1;
        this.C1 = new ArrayList();
        this.F1 = 1;
        this.G1 = 4;
        this.I1 = new HashMap();
        this.J1 = 86400;
        this.K1 = new Paint(1);
        this.R1 = true;
        this.S1 = false;
        G0(context);
        this.k1.setAdapter(new srb(this, context, (byte) 1));
    }
}
