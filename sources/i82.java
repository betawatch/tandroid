// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class i82 implements qjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i82(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void b(Object obj, Object obj2) {
        final ww9 ww9Var = (ww9) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ArrayList arrayList2 = ww9Var.V;
        ArrayList arrayList3 = ww9Var.b0;
        int i = ww9Var.T;
        final byte b = 0;
        int i2 = 0;
        final byte b2 = 1;
        if (TextUtils.isEmpty(ww9Var.h0)) {
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                if (arrayList3.size() > 5) {
                    arrayList.add(zef.t(md6.M0(2131745268, null), md6.M0(ww9Var.a0 ? 2131744863 : 2131744862, null), new View.OnClickListener() { // from class: wk3
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b3 = b;
                            ww9 ww9Var2 = ww9Var;
                            switch (b3) {
                                case 0:
                                    ww9Var2.a0 = !ww9Var2.a0;
                                    ww9Var2.O(true);
                                    if (ww9Var2.a0) {
                                        pm.x1(ww9Var2.j0.getParentActivity().getCurrentFocus());
                                        break;
                                    }
                                    break;
                                default:
                                    ww9Var2.Z = !ww9Var2.Z;
                                    ww9Var2.O(true);
                                    if (ww9Var2.Z) {
                                        pm.x1(ww9Var2.j0.getParentActivity().getCurrentFocus());
                                        break;
                                    }
                                    break;
                            }
                        }
                    }));
                } else {
                    arrayList.add(zef.s(md6.M0(2131745268, null)));
                }
                int size = arrayList3.size();
                if (!ww9Var.a0) {
                    size = Math.min(5, size);
                }
                for (int i3 = 0; i3 < size; i3++) {
                    zef x = zef.x((TLObject) arrayList3.get(i3));
                    x.J = true;
                    arrayList.add(x);
                }
            }
            HashMap hashMap = rd7.w1(i).W4;
            sc7 sc7Var = hashMap == null ? null : (sc7) hashMap.get(0L);
            if (sc7Var == null) {
                arrayList.add(zef.p(30));
                arrayList.add(zef.p(29));
                arrayList.add(zef.p(29));
                arrayList.add(zef.p(29));
                arrayList.add(zef.p(29));
                return;
            }
            ArrayList arrayList4 = new ArrayList();
            ArrayList arrayList5 = sc7Var.b;
            int size2 = arrayList5.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj3 = arrayList5.get(i4);
                i4++;
                TLObject tLObject = (TLObject) obj3;
                if (tLObject instanceof jlb) {
                    jlb jlbVar = (jlb) tLObject;
                    jlb O0 = rd7.w1(i).O0(Long.valueOf(jlbVar.id));
                    if (lc2.r0(jlbVar) && (O0 == null || lc2.r0(O0))) {
                        arrayList4.add(jlbVar);
                    }
                }
            }
            if (!arrayList4.isEmpty()) {
                arrayList.add(zef.s(md6.M0(2131745240, null)));
            }
            int size3 = arrayList4.size();
            while (i2 < size3) {
                Object obj4 = arrayList4.get(i2);
                i2++;
                arrayList.add(zef.x((jlb) obj4));
            }
            return;
        }
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = ww9Var.W;
        int size4 = arrayList7.size();
        int i5 = 0;
        while (i5 < size4) {
            Object obj5 = arrayList7.get(i5);
            i5++;
            jlb jlbVar2 = (jlb) obj5;
            jlb O02 = rd7.w1(i).O0(Long.valueOf(jlbVar2.id));
            if (lc2.r0(jlbVar2) && (O02 == null || lc2.r0(O02))) {
                arrayList6.add(jlbVar2);
            }
        }
        ArrayList arrayList8 = ww9Var.X;
        int size5 = arrayList8.size();
        int i6 = 0;
        while (i6 < size5) {
            Object obj6 = arrayList8.get(i6);
            i6++;
            jlb jlbVar3 = (jlb) obj6;
            jlb O03 = rd7.w1(i).O0(Long.valueOf(jlbVar3.id));
            if (lc2.r0(jlbVar3) && (O03 == null || lc2.r0(O03))) {
                arrayList6.add(jlbVar3);
            }
        }
        ArrayList arrayList9 = ww9Var.Y;
        int size6 = arrayList9.size();
        int i7 = 0;
        while (i7 < size6) {
            Object obj7 = arrayList9.get(i7);
            i7++;
            jlb jlbVar4 = (jlb) obj7;
            jlb O04 = rd7.w1(i).O0(Long.valueOf(jlbVar4.id));
            if (lc2.r0(jlbVar4) && (O04 == null || lc2.r0(O04))) {
                arrayList6.add(jlbVar4);
            }
        }
        if (!arrayList6.isEmpty()) {
            if (arrayList6.size() <= 5 || arrayList2.isEmpty()) {
                arrayList.add(zef.s(md6.M0(2131745343, null)));
            } else {
                arrayList.add(zef.t(md6.M0(2131745343, null), md6.M0(ww9Var.Z ? 2131744863 : 2131744862, null), new View.OnClickListener() { // from class: wk3
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        ww9 ww9Var2 = ww9Var;
                        switch (b3) {
                            case 0:
                                ww9Var2.a0 = !ww9Var2.a0;
                                ww9Var2.O(true);
                                if (ww9Var2.a0) {
                                    pm.x1(ww9Var2.j0.getParentActivity().getCurrentFocus());
                                    break;
                                }
                                break;
                            default:
                                ww9Var2.Z = !ww9Var2.Z;
                                ww9Var2.O(true);
                                if (ww9Var2.Z) {
                                    pm.x1(ww9Var2.j0.getParentActivity().getCurrentFocus());
                                    break;
                                }
                                break;
                        }
                    }
                }));
            }
            int size7 = arrayList6.size();
            if (!ww9Var.Z && !arrayList2.isEmpty()) {
                size7 = Math.min(5, size7);
            }
            for (int i8 = 0; i8 < size7; i8++) {
                arrayList.add(zef.x((TLObject) arrayList6.get(i8)));
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        arrayList.add(zef.s(md6.M0(2131745285, null)));
        int size8 = arrayList2.size();
        while (b < size8) {
            Object obj8 = arrayList2.get(b);
            zef zefVar = new zef(33);
            zefVar.H = (n57) obj8;
            arrayList.add(zefVar);
            b++;
        }
        if (ww9Var.e0) {
            arrayList.add(zef.p(1));
        }
    }

    private final void c(Object obj, Object obj2) {
        uw9 uw9Var = (uw9) this.b;
        bwc bwcVar = (bwc) obj2;
        dk3 dk3Var = uw9Var.M0;
        pm.x1(dk3Var.getParentActivity().getCurrentFocus());
        uv5 L = uv5.L(dk3Var, (ww8) obj);
        if (!TextUtils.isEmpty(bwcVar.sponsor_info) || !TextUtils.isEmpty(bwcVar.additional_info)) {
            uv5 M = L.M();
            M.b(R.drawable.ic_ab_back, md6.M0(2131753710, null), new io1(L, (byte) 8), false);
            M.k();
            if (!TextUtils.isEmpty(bwcVar.sponsor_info)) {
                M.p(13, -1, bwcVar.sponsor_info);
            }
            if (!TextUtils.isEmpty(bwcVar.additional_info)) {
                if (!TextUtils.isEmpty(bwcVar.sponsor_info)) {
                    M.k();
                }
                M.p(13, -1, bwcVar.additional_info);
            }
            L.b(R.drawable.msg_channel, md6.M0(2131744665, null), new x20(L, M, (byte) 11), false);
        }
        L.b(R.drawable.msg_info, md6.M0(2131754939, null), new mr8((Object) uw9Var, (Object) dk3Var, (Object) uw9Var.N0, (Object) L, (byte) 14), false);
        L.b(R.drawable.msg_block2, md6.M0(2131745763, null), new mr8((Object) uw9Var, (Object) dk3Var, (Object) bwcVar, (Object) L, (byte) 15), false);
        L.k();
        L.b(R.drawable.msg_cancel, md6.M0(2131745851, null), new qv8(uw9Var, dk3Var, L, (byte) 23), false);
        L.Y(md6.a0 ? 3 : 5);
        L.q0 = true;
        L.t = false;
        L.c0();
    }

    private final void d(Object obj, Object obj2) {
        hx3 hx3Var = (hx3) this.b;
        String str = (String) obj;
        sx3 sx3Var = hx3Var.s;
        sx3Var.k1 = str;
        sx3Var.l1 = ((Integer) obj2).intValue();
        hx3Var.c.D(str);
    }

    private final void e(Object obj, Object obj2) {
        d24 d24Var = (d24) this.b;
        Integer num = (Integer) obj;
        Integer num2 = (Integer) obj2;
        o14 o14Var = d24Var.V1;
        if (o14Var == null || !(o14Var.getDrawable() instanceof yq2)) {
            return;
        }
        yq2 yq2Var = (yq2) d24Var.V1.getDrawable();
        int intValue = num.intValue();
        int intValue2 = num2.intValue();
        zq2 zq2Var = yq2Var.c;
        if (zq2Var.a != intValue) {
            zq2 zq2Var2 = yq2Var.g;
            if (zq2Var2 != null) {
                yq2Var.c = zq2Var2;
                zq2Var = zq2Var2;
            }
            if (zq2Var.a != intValue) {
                zq2Var = new zq2(intValue, zq2Var.b ? 1 : 0);
            }
            yq2Var.g = zq2Var;
            un unVar = yq2Var.e;
            if (unVar != null) {
                unVar.f(true, 0.0f);
            }
        }
        zq2 zq2Var3 = yq2Var.d;
        if (zq2Var3.a != intValue2) {
            zq2 zq2Var4 = yq2Var.h;
            if (zq2Var4 != null) {
                yq2Var.d = zq2Var4;
                zq2Var3 = zq2Var4;
            }
            if (zq2Var3.a != intValue2) {
                zq2Var3 = new zq2(intValue2, zq2Var3.b ? 1 : 0);
            }
            yq2Var.h = zq2Var3;
            un unVar2 = yq2Var.f;
            if (unVar2 != null) {
                unVar2.f(true, 0.0f);
            }
        }
        yq2Var.invalidateSelf();
        String str = (String) d24Var.V1.getTag();
        if (num.intValue() == -1 && num2.intValue() == -1) {
            lw3.j.remove(str);
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append(num.intValue() >= 0 ? (String) ar2.a.get(num.intValue()) : "");
            sb.append("\u200d");
            sb.append(num2.intValue() >= 0 ? (String) ar2.a.get(num2.intValue()) : "");
            lw3.j.put(str, sb.toString());
        }
        lw3.r();
    }

    private final void f(Object obj, Object obj2) {
        h14 h14Var = (h14) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ArrayList arrayList2 = h14Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj3 = arrayList2.get(i);
            i++;
            c14 c14Var = (c14) obj3;
            jpd jpdVar = c14Var.b;
            if (jpdVar != null) {
                boolean z = jpdVar.set.id == h14Var.d;
                int i2 = j14.b;
                zef M = zef.M(j14.class);
                long j = jpdVar.set.id;
                M.d = (int) ((j >>> 32) ^ j);
                M.C = j;
                M.H = jpdVar;
                M.e = z;
                arrayList.add(M);
            } else {
                vzc vzcVar = c14Var.a;
                if (vzcVar != null) {
                    arrayList.add(j14.i(vzcVar, c14Var, vzcVar.set.id == h14Var.d));
                }
            }
        }
    }

    private final void g(Object obj, Object obj2) {
        z14 z14Var = (z14) this.b;
        ArrayList arrayList = (ArrayList) obj;
        LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
        ArrayList arrayList2 = z14Var.I;
        int size = arrayList2.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            Object obj3 = arrayList2.get(i);
            i++;
            jpd jpdVar = (jpd) obj3;
            if (longSparseIntArray.indexOfKey(jpdVar.set.id) < 0) {
                longSparseIntArray.append(jpdVar.set.id, 1);
                boolean z = jpdVar.set.id == z14Var.d;
                int i2 = j14.b;
                zef M = zef.M(j14.class);
                long j = jpdVar.set.id;
                M.d = (int) ((j >>> 32) ^ j);
                M.C = j;
                M.H = jpdVar;
                M.e = z;
                arrayList.add(M);
            }
        }
        ArrayList arrayList3 = z14Var.N;
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj4 = arrayList3.get(i3);
            i3++;
            c14 c14Var = (c14) obj4;
            uzc uzcVar = c14Var.c;
            if (longSparseIntArray.indexOfKey(uzcVar.id) < 0) {
                longSparseIntArray.append(uzcVar.id, 1);
                arrayList.add(j14.i(c14Var.a, c14Var, uzcVar.id == z14Var.d));
            }
        }
    }

    private final void h(Object obj, Object obj2) {
        x24 x24Var = (x24) this.b;
        ArrayList arrayList = (ArrayList) obj;
        String M0 = md6.M0(2131743340, null);
        zef zefVar = new zef(2);
        zefVar.m = M0;
        zefVar.k = R.raw.topics_top;
        arrayList.add(zefVar);
        zef i = zef.i(1, md6.M0(2131743343, null));
        i.N(x24Var.c);
        arrayList.add(i);
        if (x24Var.c) {
            arrayList.add(zef.E(null));
            arrayList.add(zef.v(md6.M0(2131743339, null)));
            ik3 ik3Var = new ik3(x24Var, (byte) 7);
            int i2 = v24.b;
            zef M = zef.M(v24.class);
            M.d = 2;
            M.H = ik3Var;
            M.A = x24Var.e ? 2 : x24Var.d ? 0 : 1;
            arrayList.add(M);
            arrayList.add(zef.E(md6.M0(2131743338, null)));
        }
    }

    private final void i(Object obj, Object obj2) {
        ln2 ln2Var = (ln2) this.b;
        ArrayList arrayList = (ArrayList) obj;
        arrayList.add(zef.k((LinearLayout) ln2Var.T1));
        arrayList.add(e74.i(md6.M0(2131750790, null), md6.M0(2131750791, null), R.drawable.msg_gift_premium));
        arrayList.add(e74.i(md6.M0(2131750788, null), pm.I2(pm.S2(md6.M0(2131750789, null), -1, 0, new mw3((Object) ln2Var, (byte) 14), null), true), R.drawable.msg_bot));
        arrayList.add(e74.i(md6.M0(2131750786, null), md6.M0(2131750787, null), R.drawable.menu_unlock));
        arrayList.add(e74.i(md6.M0(2131750784, null), md6.M0(2131750785, null), R.drawable.menu_feature_paid));
        arrayList.add(zef.F(pm.M(68.0f)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // qjf
    public final void a(Object obj, Object obj2) {
        int i;
        byte b;
        byte b2;
        byte b3;
        int i2;
        u9d u9dVar;
        byte b4 = 13;
        final byte b5 = 1;
        final byte b6 = 0;
        int i3 = 0;
        int i4 = 0;
        r13 = false;
        boolean z = false;
        switch (this.a) {
            case 0:
                m82 m82Var = (m82) this.b;
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = m82Var.J;
                ase aseVar = m82Var.e;
                if (aseVar != null && m82Var.f != null) {
                    arrayList.add(zef.j(1, aseVar));
                    arrayList.add(zef.l(2, m82Var.f));
                    int i5 = m82Var.c0;
                    if (i5 == 1 || i5 == 0 || m82Var.a) {
                        for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                            View view = (View) arrayList2.get(i6);
                            arrayList.add(((Boolean) m82Var.K.get(i6)).booleanValue() ? zef.l(i6 + 100, view) : zef.j(i6 + 100, view));
                        }
                        break;
                    }
                }
                break;
            case 1:
                b92 b92Var = (b92) this.b;
                bvb bvbVar = (bvb) obj2;
                if (bvbVar != null) {
                    d41.b0(b92Var).f0(bvbVar, false);
                }
                pm.F2(b92Var.o0);
                pm.F2(b92Var.l0);
                pm.F2(b92Var.n0);
                break;
            case 2:
                le2 le2Var = (le2) this.b;
                k8d k8dVar = (k8d) obj;
                if (k8dVar != null) {
                    le2Var.getMessagesController().d4(k8dVar, false);
                    break;
                }
                break;
            case 3:
                pm.i3(new oe2((nf2) this.b, (byte) 1), 1000L);
                break;
            case 4:
                rf2 rf2Var = (rf2) this.b;
                ArrayList arrayList3 = (ArrayList) obj;
                jgf jgfVar = (jgf) obj2;
                jgfVar.J = true;
                arrayList3.add(zef.l(-5, rf2Var.U1));
                npb npbVar = rf2Var.R1;
                if (npbVar != null) {
                    if (TLObject.hasFlag(npbVar.flags, 1) || TLObject.hasFlag(npbVar.flags, 2) || TLObject.hasFlag(npbVar.flags, 4)) {
                        arrayList3.add(zef.v(md6.M0(2131745082, null)));
                        if (TLObject.hasFlag(npbVar.flags, 1)) {
                            arrayList3.add(zef.f(md6.M0(2131745079, null), npbVar.device, 1));
                        }
                        if (TLObject.hasFlag(npbVar.flags, 4)) {
                            i = 2;
                            arrayList3.add(zef.f(md6.M0(2131745078, null), npbVar.location, 2));
                        } else {
                            i = 2;
                        }
                        if (TLObject.hasFlag(npbVar.flags, i)) {
                            arrayList3.add(zef.f(md6.M0(2131745080, null), md6.x(npbVar.date, false), 3));
                        }
                        arrayList3.add(zef.E(null));
                    }
                    jgfVar.V();
                    arrayList3.add(zef.v(md6.M0(2131752762, null)));
                    zef y = zef.y(-1, md6.M0(2131752724, null));
                    y.N(rf2Var.Z1);
                    arrayList3.add(y);
                    int i7 = rf2.e2;
                    zef y2 = zef.y(-2, md6.M0(2131752719, null));
                    y2.N(!rf2Var.Z1);
                    arrayList3.add(y2);
                    jgfVar.U();
                    arrayList3.add(zef.E(null));
                    t51 t51Var = rf2Var.T1;
                    if (t51Var != null) {
                        t51Var.a(arrayList3, jgfVar, true);
                    }
                    arrayList3.add(zef.E(md6.M0(2131752761, null)));
                    break;
                }
                break;
            case 5:
                final ag2 ag2Var = (ag2) this.b;
                ArrayList arrayList4 = (ArrayList) obj;
                jgf jgfVar2 = (jgf) obj2;
                LongSparseArray longSparseArray = ag2Var.R;
                String M0 = md6.M0(2131752726, null);
                String M02 = md6.M0(2131752725, null);
                zef zefVar = new zef(2);
                zefVar.m = M0;
                zefVar.p = M02;
                zefVar.n = "tg_superplaceholders_android_2";
                zefVar.o = "🤖🏝️";
                zefVar.A = jq7.E1;
                arrayList4.add(zefVar);
                if (ag2Var.Q != null) {
                    jgfVar2.V();
                    long j = ag2Var.Q.id;
                    zef zefVar2 = new zef(13);
                    zefVar2.y = j;
                    zefVar2.N(true);
                    zefVar2.E = new View.OnClickListener() { // from class: vf2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b7 = b6;
                            ag2 ag2Var2 = ag2Var;
                            switch (b7) {
                                case 0:
                                    ag2Var2.Q = null;
                                    ag2Var2.c.j3.O(true);
                                    ag2Var2.g0(true);
                                    break;
                                case 1:
                                    bib bibVar = ag2Var2.N;
                                    if (bibVar.reply && bibVar.read_messages && bibVar.delete_received_messages && bibVar.delete_sent_messages) {
                                        bibVar.delete_sent_messages = false;
                                        bibVar.delete_received_messages = false;
                                        bibVar.read_messages = false;
                                        bibVar.reply = false;
                                    } else {
                                        bibVar.delete_sent_messages = true;
                                        bibVar.delete_received_messages = true;
                                        bibVar.read_messages = true;
                                        bibVar.reply = true;
                                    }
                                    ag2Var2.c.j3.O(true);
                                    ag2Var2.g0(true);
                                    break;
                                case 2:
                                    bib bibVar2 = ag2Var2.N;
                                    if (!bibVar2.edit_name || !bibVar2.edit_bio || !bibVar2.edit_profile_photo || !bibVar2.edit_username) {
                                        ag2Var2.e0(-14, true, new tf2(ag2Var2, (byte) 2));
                                        break;
                                    } else {
                                        bibVar2.edit_username = false;
                                        bibVar2.edit_profile_photo = false;
                                        bibVar2.edit_bio = false;
                                        bibVar2.edit_name = false;
                                        ag2Var2.c.j3.O(true);
                                        ag2Var2.g0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    bib bibVar3 = ag2Var2.N;
                                    if (!bibVar3.view_gifts || !bibVar3.sell_gifts || !bibVar3.change_gift_settings || !bibVar3.transfer_and_upgrade_gifts || !bibVar3.transfer_stars) {
                                        ag2Var2.e0(-17, true, new tf2(ag2Var2, (byte) 1));
                                        break;
                                    } else {
                                        bibVar3.transfer_stars = false;
                                        bibVar3.transfer_and_upgrade_gifts = false;
                                        bibVar3.change_gift_settings = false;
                                        bibVar3.sell_gifts = false;
                                        bibVar3.view_gifts = false;
                                        ag2Var2.c.j3.O(true);
                                        ag2Var2.g0(true);
                                        break;
                                    }
                                default:
                                    ag2Var2.N.manage_stories = !r4.manage_stories;
                                    ag2Var2.c.j3.O(true);
                                    ag2Var2.g0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(zefVar2);
                    jgfVar2.U();
                    b = 1;
                } else {
                    jgfVar2.V();
                    arrayList4.add(zef.k(ag2Var.e));
                    longSparseArray.clear();
                    int i8 = 0;
                    byte b7 = 0;
                    while (i8 < ag2Var.d.d.size()) {
                        TLObject tLObject = (TLObject) ag2Var.d.d.get(i8);
                        if (tLObject instanceof w8d) {
                            w8d w8dVar = (w8d) tLObject;
                            if (w8dVar.bot) {
                                byte b8 = b5;
                                i2 = i8;
                                long j2 = w8dVar.id;
                                String str = ag2Var.H;
                                b3 = b8;
                                zef zefVar3 = new zef(13);
                                zefVar3.y = j2;
                                zefVar3.o = str;
                                arrayList4.add(zefVar3);
                                longSparseArray.put(w8dVar.id, w8dVar);
                                b7 = b3;
                                i8 = i2 + 1;
                                b5 = b3;
                            }
                        }
                        b3 = b5;
                        i2 = i8;
                        i8 = i2 + 1;
                        b5 = b3;
                    }
                    b = b5;
                    for (int i9 = 0; i9 < ag2Var.d.e.size(); i9++) {
                        TLObject tLObject2 = (TLObject) ag2Var.d.e.get(i9);
                        if (tLObject2 instanceof w8d) {
                            w8d w8dVar2 = (w8d) tLObject2;
                            if (w8dVar2.bot) {
                                long j3 = w8dVar2.id;
                                String str2 = ag2Var.H;
                                zef zefVar4 = new zef(13);
                                zefVar4.y = j3;
                                zefVar4.o = str2;
                                arrayList4.add(zefVar4);
                                longSparseArray.put(w8dVar2.id, w8dVar2);
                                b7 = b;
                            }
                        }
                    }
                    if (longSparseArray.size() > 0 || !(!TextUtils.isEmpty(ag2Var.f.getText().toString()) || ag2Var.d.e() || ag2Var.y)) {
                        b2 = b7;
                    } else {
                        arrayList4.add(zef.k(ag2Var.n));
                        b2 = b;
                    }
                    ag2Var.h.setVisibility(b2 != 0 ? 0 : 8);
                    jgfVar2.U();
                }
                arrayList4.add(zef.E(md6.M0(2131752758, null)));
                jgfVar2.V();
                zef v = zef.v(md6.M0(2131752762, null));
                v.g = ag2Var.Q != null ? b : 0;
                arrayList4.add(v);
                zef y3 = zef.y(-1, md6.M0(2131752724, null));
                y3.N(ag2Var.M);
                y3.g = ag2Var.Q != null ? b : 0;
                arrayList4.add(y3);
                zef y4 = zef.y(-2, md6.M0(2131752719, null));
                y4.N(!ag2Var.M);
                y4.g = ag2Var.Q != null ? b : 0;
                arrayList4.add(y4);
                jgfVar2.U();
                arrayList4.add(zef.E(null));
                ag2Var.w.a(arrayList4, jgfVar2, ag2Var.Q != null ? b : 0);
                arrayList4.add(zef.E(md6.M0(2131752761, null)));
                if (ag2Var.Q != null) {
                    jgfVar2.V();
                    arrayList4.add(zef.v(md6.M0(2131752751, null)));
                    String M03 = md6.M0(2131752738, null);
                    StringBuilder sb = new StringBuilder();
                    bib bibVar = ag2Var.N;
                    sb.append((bibVar.reply ? 1 : 0) + 1 + (bibVar.read_messages ? 1 : 0) + (bibVar.delete_sent_messages ? 1 : 0) + (bibVar.delete_received_messages ? 1 : 0));
                    sb.append("/5");
                    zef o = zef.o(-4, M03, sb.toString());
                    bib bibVar2 = ag2Var.N;
                    o.N((bibVar2.reply && bibVar2.read_messages && bibVar2.delete_received_messages && bibVar2.delete_sent_messages) ? b : 0);
                    o.f = !ag2Var.T;
                    boolean z2 = b;
                    final byte b9 = z2 ? (byte) 1 : (byte) 0;
                    o.E = new View.OnClickListener() { // from class: vf2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b72 = b9;
                            ag2 ag2Var2 = ag2Var;
                            switch (b72) {
                                case 0:
                                    ag2Var2.Q = null;
                                    ag2Var2.c.j3.O(true);
                                    ag2Var2.g0(true);
                                    break;
                                case 1:
                                    bib bibVar3 = ag2Var2.N;
                                    if (bibVar3.reply && bibVar3.read_messages && bibVar3.delete_received_messages && bibVar3.delete_sent_messages) {
                                        bibVar3.delete_sent_messages = false;
                                        bibVar3.delete_received_messages = false;
                                        bibVar3.read_messages = false;
                                        bibVar3.reply = false;
                                    } else {
                                        bibVar3.delete_sent_messages = true;
                                        bibVar3.delete_received_messages = true;
                                        bibVar3.read_messages = true;
                                        bibVar3.reply = true;
                                    }
                                    ag2Var2.c.j3.O(true);
                                    ag2Var2.g0(true);
                                    break;
                                case 2:
                                    bib bibVar22 = ag2Var2.N;
                                    if (!bibVar22.edit_name || !bibVar22.edit_bio || !bibVar22.edit_profile_photo || !bibVar22.edit_username) {
                                        ag2Var2.e0(-14, true, new tf2(ag2Var2, (byte) 2));
                                        break;
                                    } else {
                                        bibVar22.edit_username = false;
                                        bibVar22.edit_profile_photo = false;
                                        bibVar22.edit_bio = false;
                                        bibVar22.edit_name = false;
                                        ag2Var2.c.j3.O(true);
                                        ag2Var2.g0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    bib bibVar32 = ag2Var2.N;
                                    if (!bibVar32.view_gifts || !bibVar32.sell_gifts || !bibVar32.change_gift_settings || !bibVar32.transfer_and_upgrade_gifts || !bibVar32.transfer_stars) {
                                        ag2Var2.e0(-17, true, new tf2(ag2Var2, (byte) 1));
                                        break;
                                    } else {
                                        bibVar32.transfer_stars = false;
                                        bibVar32.transfer_and_upgrade_gifts = false;
                                        bibVar32.change_gift_settings = false;
                                        bibVar32.sell_gifts = false;
                                        bibVar32.view_gifts = false;
                                        ag2Var2.c.j3.O(true);
                                        ag2Var2.g0(true);
                                        break;
                                    }
                                default:
                                    ag2Var2.N.manage_stories = !r4.manage_stories;
                                    ag2Var2.c.j3.O(true);
                                    ag2Var2.g0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(o);
                    if (ag2Var.T) {
                        zef A = zef.A(-5, md6.M0(2131752740, null));
                        A.N(z2);
                        A.g = false;
                        A.i = z2 ? 1 : 0;
                        arrayList4.add(A);
                        zef A2 = zef.A(-6, md6.M0(2131752739, null));
                        A2.N(ag2Var.N.reply);
                        A2.i = z2 ? 1 : 0;
                        arrayList4.add(A2);
                        zef A3 = zef.A(-7, md6.M0(2131752741, null));
                        A3.N(ag2Var.N.read_messages);
                        A3.i = z2 ? 1 : 0;
                        arrayList4.add(A3);
                        zef A4 = zef.A(-8, md6.M0(2131752742, null));
                        A4.N(ag2Var.N.delete_sent_messages);
                        A4.i = z2 ? 1 : 0;
                        arrayList4.add(A4);
                        zef A5 = zef.A(-9, md6.M0(2131752743, null));
                        A5.N(ag2Var.N.delete_received_messages);
                        A5.i = z2 ? 1 : 0;
                        arrayList4.add(A5);
                    }
                    String M04 = md6.M0(2131752734, null);
                    StringBuilder sb2 = new StringBuilder();
                    bib bibVar3 = ag2Var.N;
                    sb2.append((bibVar3.edit_name ? 1 : 0) + (bibVar3.edit_bio ? 1 : 0) + (bibVar3.edit_profile_photo ? 1 : 0) + (bibVar3.edit_username ? 1 : 0));
                    sb2.append("/4");
                    zef o2 = zef.o(-10, M04, sb2.toString());
                    bib bibVar4 = ag2Var.N;
                    o2.N(bibVar4.edit_name && bibVar4.edit_bio && bibVar4.edit_profile_photo && bibVar4.edit_username);
                    o2.f = !ag2Var.U;
                    final byte b10 = 2;
                    o2.E = new View.OnClickListener() { // from class: vf2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b72 = b10;
                            ag2 ag2Var2 = ag2Var;
                            switch (b72) {
                                case 0:
                                    ag2Var2.Q = null;
                                    ag2Var2.c.j3.O(true);
                                    ag2Var2.g0(true);
                                    break;
                                case 1:
                                    bib bibVar32 = ag2Var2.N;
                                    if (bibVar32.reply && bibVar32.read_messages && bibVar32.delete_received_messages && bibVar32.delete_sent_messages) {
                                        bibVar32.delete_sent_messages = false;
                                        bibVar32.delete_received_messages = false;
                                        bibVar32.read_messages = false;
                                        bibVar32.reply = false;
                                    } else {
                                        bibVar32.delete_sent_messages = true;
                                        bibVar32.delete_received_messages = true;
                                        bibVar32.read_messages = true;
                                        bibVar32.reply = true;
                                    }
                                    ag2Var2.c.j3.O(true);
                                    ag2Var2.g0(true);
                                    break;
                                case 2:
                                    bib bibVar22 = ag2Var2.N;
                                    if (!bibVar22.edit_name || !bibVar22.edit_bio || !bibVar22.edit_profile_photo || !bibVar22.edit_username) {
                                        ag2Var2.e0(-14, true, new tf2(ag2Var2, (byte) 2));
                                        break;
                                    } else {
                                        bibVar22.edit_username = false;
                                        bibVar22.edit_profile_photo = false;
                                        bibVar22.edit_bio = false;
                                        bibVar22.edit_name = false;
                                        ag2Var2.c.j3.O(true);
                                        ag2Var2.g0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    bib bibVar322 = ag2Var2.N;
                                    if (!bibVar322.view_gifts || !bibVar322.sell_gifts || !bibVar322.change_gift_settings || !bibVar322.transfer_and_upgrade_gifts || !bibVar322.transfer_stars) {
                                        ag2Var2.e0(-17, true, new tf2(ag2Var2, (byte) 1));
                                        break;
                                    } else {
                                        bibVar322.transfer_stars = false;
                                        bibVar322.transfer_and_upgrade_gifts = false;
                                        bibVar322.change_gift_settings = false;
                                        bibVar322.sell_gifts = false;
                                        bibVar322.view_gifts = false;
                                        ag2Var2.c.j3.O(true);
                                        ag2Var2.g0(true);
                                        break;
                                    }
                                default:
                                    ag2Var2.N.manage_stories = !r4.manage_stories;
                                    ag2Var2.c.j3.O(true);
                                    ag2Var2.g0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(o2);
                    if (ag2Var.U) {
                        zef A6 = zef.A(-11, md6.M0(2131752736, null));
                        A6.N(ag2Var.N.edit_name);
                        A6.i = 1;
                        arrayList4.add(A6);
                        zef A7 = zef.A(-12, md6.M0(2131752737, null));
                        A7.N(ag2Var.N.edit_bio);
                        A7.i = 1;
                        arrayList4.add(A7);
                        zef A8 = zef.A(-13, md6.M0(2131752735, null));
                        A8.N(ag2Var.N.edit_profile_photo);
                        A8.i = 1;
                        arrayList4.add(A8);
                        zef A9 = zef.A(-14, md6.M0(2131752733, null));
                        A9.N(ag2Var.N.edit_username);
                        A9.i = 1;
                        arrayList4.add(A9);
                    }
                    String M05 = md6.M0(2131752750, null);
                    StringBuilder sb3 = new StringBuilder();
                    bib bibVar5 = ag2Var.N;
                    sb3.append((bibVar5.view_gifts ? 1 : 0) + (bibVar5.sell_gifts ? 1 : 0) + (bibVar5.change_gift_settings ? 1 : 0) + (bibVar5.transfer_and_upgrade_gifts ? 1 : 0) + (bibVar5.transfer_stars ? 1 : 0));
                    sb3.append("/5");
                    zef o3 = zef.o(-15, M05, sb3.toString());
                    bib bibVar6 = ag2Var.N;
                    o3.N(bibVar6.view_gifts && bibVar6.sell_gifts && bibVar6.change_gift_settings && bibVar6.transfer_and_upgrade_gifts && bibVar6.transfer_stars);
                    o3.f = !ag2Var.V;
                    final byte b11 = 3;
                    o3.E = new View.OnClickListener() { // from class: vf2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b72 = b11;
                            ag2 ag2Var2 = ag2Var;
                            switch (b72) {
                                case 0:
                                    ag2Var2.Q = null;
                                    ag2Var2.c.j3.O(true);
                                    ag2Var2.g0(true);
                                    break;
                                case 1:
                                    bib bibVar32 = ag2Var2.N;
                                    if (bibVar32.reply && bibVar32.read_messages && bibVar32.delete_received_messages && bibVar32.delete_sent_messages) {
                                        bibVar32.delete_sent_messages = false;
                                        bibVar32.delete_received_messages = false;
                                        bibVar32.read_messages = false;
                                        bibVar32.reply = false;
                                    } else {
                                        bibVar32.delete_sent_messages = true;
                                        bibVar32.delete_received_messages = true;
                                        bibVar32.read_messages = true;
                                        bibVar32.reply = true;
                                    }
                                    ag2Var2.c.j3.O(true);
                                    ag2Var2.g0(true);
                                    break;
                                case 2:
                                    bib bibVar22 = ag2Var2.N;
                                    if (!bibVar22.edit_name || !bibVar22.edit_bio || !bibVar22.edit_profile_photo || !bibVar22.edit_username) {
                                        ag2Var2.e0(-14, true, new tf2(ag2Var2, (byte) 2));
                                        break;
                                    } else {
                                        bibVar22.edit_username = false;
                                        bibVar22.edit_profile_photo = false;
                                        bibVar22.edit_bio = false;
                                        bibVar22.edit_name = false;
                                        ag2Var2.c.j3.O(true);
                                        ag2Var2.g0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    bib bibVar322 = ag2Var2.N;
                                    if (!bibVar322.view_gifts || !bibVar322.sell_gifts || !bibVar322.change_gift_settings || !bibVar322.transfer_and_upgrade_gifts || !bibVar322.transfer_stars) {
                                        ag2Var2.e0(-17, true, new tf2(ag2Var2, (byte) 1));
                                        break;
                                    } else {
                                        bibVar322.transfer_stars = false;
                                        bibVar322.transfer_and_upgrade_gifts = false;
                                        bibVar322.change_gift_settings = false;
                                        bibVar322.sell_gifts = false;
                                        bibVar322.view_gifts = false;
                                        ag2Var2.c.j3.O(true);
                                        ag2Var2.g0(true);
                                        break;
                                    }
                                default:
                                    ag2Var2.N.manage_stories = !r4.manage_stories;
                                    ag2Var2.c.j3.O(true);
                                    ag2Var2.g0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(o3);
                    if (ag2Var.V) {
                        zef A10 = zef.A(-16, md6.M0(2131752745, null));
                        A10.N(ag2Var.N.view_gifts);
                        A10.i = 1;
                        arrayList4.add(A10);
                        zef A11 = zef.A(-17, md6.M0(2131752749, null));
                        A11.N(ag2Var.N.sell_gifts);
                        A11.i = 1;
                        arrayList4.add(A11);
                        zef A12 = zef.A(-18, md6.M0(2131752748, null));
                        A12.N(ag2Var.N.change_gift_settings);
                        A12.i = 1;
                        arrayList4.add(A12);
                        zef A13 = zef.A(-19, md6.M0(2131752747, null));
                        A13.N(ag2Var.N.transfer_and_upgrade_gifts);
                        A13.i = 1;
                        arrayList4.add(A13);
                        zef A14 = zef.A(-20, md6.M0(2131752746, null));
                        A14.N(ag2Var.N.transfer_stars);
                        A14.i = 1;
                        arrayList4.add(A14);
                    }
                    zef o4 = zef.o(-21, md6.M0(2131752732, null), "");
                    o4.N(ag2Var.N.manage_stories);
                    final byte b12 = 4;
                    o4.E = new View.OnClickListener() { // from class: vf2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b72 = b12;
                            ag2 ag2Var2 = ag2Var;
                            switch (b72) {
                                case 0:
                                    ag2Var2.Q = null;
                                    ag2Var2.c.j3.O(true);
                                    ag2Var2.g0(true);
                                    break;
                                case 1:
                                    bib bibVar32 = ag2Var2.N;
                                    if (bibVar32.reply && bibVar32.read_messages && bibVar32.delete_received_messages && bibVar32.delete_sent_messages) {
                                        bibVar32.delete_sent_messages = false;
                                        bibVar32.delete_received_messages = false;
                                        bibVar32.read_messages = false;
                                        bibVar32.reply = false;
                                    } else {
                                        bibVar32.delete_sent_messages = true;
                                        bibVar32.delete_received_messages = true;
                                        bibVar32.read_messages = true;
                                        bibVar32.reply = true;
                                    }
                                    ag2Var2.c.j3.O(true);
                                    ag2Var2.g0(true);
                                    break;
                                case 2:
                                    bib bibVar22 = ag2Var2.N;
                                    if (!bibVar22.edit_name || !bibVar22.edit_bio || !bibVar22.edit_profile_photo || !bibVar22.edit_username) {
                                        ag2Var2.e0(-14, true, new tf2(ag2Var2, (byte) 2));
                                        break;
                                    } else {
                                        bibVar22.edit_username = false;
                                        bibVar22.edit_profile_photo = false;
                                        bibVar22.edit_bio = false;
                                        bibVar22.edit_name = false;
                                        ag2Var2.c.j3.O(true);
                                        ag2Var2.g0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    bib bibVar322 = ag2Var2.N;
                                    if (!bibVar322.view_gifts || !bibVar322.sell_gifts || !bibVar322.change_gift_settings || !bibVar322.transfer_and_upgrade_gifts || !bibVar322.transfer_stars) {
                                        ag2Var2.e0(-17, true, new tf2(ag2Var2, (byte) 1));
                                        break;
                                    } else {
                                        bibVar322.transfer_stars = false;
                                        bibVar322.transfer_and_upgrade_gifts = false;
                                        bibVar322.change_gift_settings = false;
                                        bibVar322.sell_gifts = false;
                                        bibVar322.view_gifts = false;
                                        ag2Var2.c.j3.O(true);
                                        ag2Var2.g0(true);
                                        break;
                                    }
                                default:
                                    ag2Var2.N.manage_stories = !r4.manage_stories;
                                    ag2Var2.c.j3.O(true);
                                    ag2Var2.g0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(o4);
                    jgfVar2.U();
                    arrayList4.add(zef.D(-4, null));
                    arrayList4.add(zef.D(-5, null));
                    arrayList4.add(zef.D(-6, null));
                    arrayList4.add(zef.D(-7, null));
                    break;
                }
                break;
            case 6:
                ((cu3) this.b).G(((Boolean) obj2).booleanValue(), false, (((Float) obj).floatValue() * 2.3f) + 0.2f);
                break;
            case 7:
                wm2 wm2Var = (wm2) this.b;
                ArrayList arrayList5 = (ArrayList) obj;
                arrayList5.add(zef.G(0, pm.M(12.0f)));
                arrayList5.add(zef.j(1, wm2Var.T1));
                arrayList5.add(zef.G(2, pm.M(12.0f)));
                arrayList5.add(zef.u(3, md6.M0(2131751870, null)));
                wm2Var.W1 = arrayList5.size();
                String M06 = md6.M0(2131751869, null);
                boolean z3 = wm2Var.V1;
                zef z4 = zef.z(jq7.g2, M06, md6.M0(z3 ? 2131751868 : 2131751867, null));
                z4.N(!wm2Var.S1);
                arrayList5.add(z4);
                zef z5 = zef.z(jq7.f2, md6.M0(2131751873, null), md6.M0(z3 ? 2131751872 : 2131751871, null));
                z5.N(wm2Var.S1);
                arrayList5.add(z5);
                arrayList5.add(zef.D(6, md6.M0(2131751874, null)));
                break;
            case 8:
                ((ArrayList) obj).add(zef.j(0, (fg2) ((ln2) this.b).S1));
                break;
            case 9:
                ((vn2) this.b).w.c((ArrayList) obj);
                break;
            case 10:
                pt2 pt2Var = (pt2) this.b;
                ArrayList arrayList6 = (ArrayList) obj;
                w8d b22 = pt2Var.getMessagesController().b2(Long.valueOf(pt2Var.L));
                arrayList6.add(zef.k(pt2Var.Z));
                arrayList6.add(zef.k(pt2Var.b));
                arrayList6.add(zef.k(pt2Var.c));
                if (TextUtils.isEmpty(pt2Var.h0())) {
                    arrayList6.add(zef.E(pm.L2(pm.X2(md6.M0(2131748010, null)), hif.k(b22, true), "%1$s")));
                } else if (pt2Var.O) {
                    arrayList6.add(zef.E(pm.X2(md6.a0("MobileVisibleInfo", null, 2131748009, hif.k(b22, true)))));
                } else {
                    arrayList6.add(zef.E(null));
                }
                if (pt2Var.M && pt2Var.O) {
                    zef i10 = zef.i(2, md6.M0(2131754440, null));
                    i10.N(pt2Var.b0);
                    arrayList6.add(i10);
                    arrayList6.add(zef.E(md6.a0(null, null, 2131754439, hif.k(b22, true))));
                }
                arrayList6.add(zef.k(pt2Var.d));
                arrayList6.add(zef.E(md6.M0(2131754387, null)));
                if (!pt2Var.M) {
                    x8d c2 = pt2Var.getMessagesController().c2(pt2Var.L);
                    if (c2 != null && c2.birthday == null) {
                        arrayList6.add(zef.k(pt2Var.J));
                    }
                    arrayList6.add(zef.k(pt2Var.y));
                    arrayList6.add(zef.k(pt2Var.H));
                    if (b22 != null && (u9dVar = b22.photo) != null && u9dVar.personal) {
                        arrayList6.add(zef.k(pt2Var.I));
                    }
                    arrayList6.add(zef.E(null));
                    zef e = zef.e(1, md6.M0(2131751475, null));
                    e.s = true;
                    arrayList6.add(e);
                }
                arrayList6.add(zef.E(null));
                if (pt2Var.c0) {
                    pm.h3(new gt2(pt2Var, b22, b6));
                    pt2Var.c0 = false;
                    pm.i3(new et2(pt2Var, b5), 200L);
                    break;
                }
                break;
            case 11:
                ((aw2) this.b).f((Bitmap) obj, (Bitmap) obj2);
                break;
            case 12:
                o1 o1Var = (o1) this.b;
                CharSequence charSequence = (CharSequence) obj;
                xjf xjfVar = (xjf) obj2;
                aw2 aw2Var = (aw2) o1Var.b;
                yv2 yv2Var = aw2Var.l;
                if (yv2Var != null) {
                    yv2Var.l2(charSequence, TextUtils.join("", aw2Var.o), xjfVar != null ? new aw1(o1Var, xjfVar, b4) : null);
                    if (xjfVar == null) {
                        aw2Var.d();
                        break;
                    }
                }
                break;
            case 13:
                zx2 zx2Var = (zx2) this.b;
                ArrayList arrayList7 = (ArrayList) obj;
                ArrayList arrayList8 = zx2Var.U1;
                if (arrayList8 != null && !arrayList8.isEmpty()) {
                    int M = pm.M(13.0f) + ((pm.q.y - a.getCurrentActionBarHeight()) - pm.M(68.0f));
                    int M2 = pm.M(88.0f) + zx2Var.f2;
                    arrayList7.add(zef.G(0, M2));
                    int i11 = M - M2;
                    int size = arrayList8.size();
                    int i12 = 0;
                    while (i12 < size) {
                        Object obj3 = arrayList8.get(i12);
                        i12++;
                        for (ujd ujdVar : (List) zx2Var.T1.get((String) obj3)) {
                            if (TextUtils.isEmpty(zx2Var.W1) || e2a.X0(ujdVar, pm.N3(zx2Var.W1).toLowerCase())) {
                                i11 -= pm.M(44.0f);
                                boolean containsKey = zx2Var.d2.containsKey(ujdVar.iso2);
                                int i13 = yx2.b;
                                zef M3 = zef.M(yx2.class);
                                M3.m = ujdVar.iso2;
                                M3.H = ujdVar;
                                M3.e = containsKey;
                                arrayList7.add(M3);
                            }
                        }
                    }
                    arrayList7.add(zef.G(1, Math.max(0, i11)));
                    break;
                }
                break;
            case 14:
                o03 o03Var = (o03) this.b;
                ArrayList arrayList9 = (ArrayList) obj;
                arrayList9.add(zef.k(o03Var.R1));
                arrayList9.add(zef.E(null));
                ArrayList arrayList10 = o03Var.U1;
                if (arrayList10 != null && !arrayList10.isEmpty()) {
                    arrayList9.add(zef.v(md6.M0(2131749131, null)));
                    while (b6 < arrayList10.size()) {
                        Long l = (Long) arrayList10.get(b6);
                        l.getClass();
                        w8d b23 = rd7.w1(o03Var.a).b2(l);
                        if (b23 == null) {
                            break;
                        } else {
                            int i14 = o2a.b;
                            zef M4 = zef.M(o2a.class);
                            M4.H = b23;
                            M4.N(o03Var.V1.contains(l));
                            arrayList9.add(M4);
                            b6++;
                        }
                    }
                    break;
                }
                break;
            case 15:
                d13 d13Var = (d13) this.b;
                ArrayList arrayList11 = (ArrayList) obj;
                t1 t1Var = d13Var.a2;
                t1 t1Var2 = t1Var;
                if (t1Var == null) {
                    Context context = d13Var.getContext();
                    ave aveVar = d13Var.K0;
                    t1 t1Var3 = new t1((byte) 8, context, false);
                    t1Var3.setOrientation(1);
                    p39 p39Var = new p39(context);
                    p39Var.setAutoRepeat(true);
                    p39Var.f(R.raw.utyan_streaming, jq7.w1, jq7.w1, null);
                    p39Var.d();
                    t1Var3.addView(p39Var, f2i.t(jq7.w1, jq7.w1, 49, 0, 24, 0, 0));
                    TextView textView = new TextView(context);
                    textView.setTypeface(pm.o());
                    textView.setText(md6.a0(null, null, 2131743789, new Object[0]));
                    textView.setTextSize(1, 20.0f);
                    fwe.X(textView, eve.A6, aveVar);
                    t1Var3.addView(textView, f2i.t(-2, -2, 1, 0, 14, 0, 7));
                    TextView textView2 = new TextView(context);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setGravity(1);
                    fwe.X(textView2, eve.d5, aveVar);
                    textView2.setText(md6.a0(null, null, 2131742582, new Object[0]));
                    textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
                    t1Var3.addView(textView2, f2i.t(-2, -2, 1, 28, 0, 28, 17));
                    d13Var.a2 = t1Var3;
                    t1Var2 = t1Var3;
                }
                arrayList11.add(zef.k(t1Var2));
                arrayList11.add(zef.E(null));
                arrayList11.add(zef.v(md6.M0(2131742777, null)));
                String str3 = d13Var.V1;
                String M07 = md6.M0(2131742778, null);
                int i15 = c13.b;
                zef M5 = zef.M(c13.class);
                M5.m = str3;
                M5.o = M07;
                M5.j = false;
                M5.g = false;
                arrayList11.add(M5);
                SpannableStringBuilder spannableStringBuilder = d13Var.X1;
                String M08 = md6.M0(2131742779, null);
                zef M6 = zef.M(c13.class);
                M6.m = spannableStringBuilder;
                M6.o = M08;
                M6.j = true;
                M6.g = false;
                arrayList11.add(M6);
                arrayList11.add(zef.E(d13Var.Z1 ? md6.M0(d13Var.R1 ? 2131742774 : 2131742775, null) : null));
                break;
            case 16:
                y33 y33Var = (y33) this.b;
                iqd iqdVar = (iqd) obj;
                bvb bvbVar2 = (bvb) obj2;
                if (bvbVar2 != null) {
                    s98.q(bvbVar2.text, new StringBuilder("[gram-wallet] failed to load currency rates: "));
                    break;
                } else {
                    Utilities.d.b(new x33(y33Var, iqdVar, b6));
                    break;
                }
            case 17:
                dk3 dk3Var = (dk3) this.b;
                dk3Var.U1 = (Long) obj;
                dk3Var.A5();
                break;
            case 18:
                ((Runnable) this.b).run();
                break;
            case 19:
                final vk3 vk3Var = (vk3) this.b;
                ArrayList arrayList12 = (ArrayList) obj;
                int i16 = vk3Var.T;
                ik3 ik3Var = vk3Var.n0;
                uk3 uk3Var = vk3Var.W;
                ArrayList arrayList13 = vk3Var.Z;
                boolean z6 = vk3Var.V;
                HashSet hashSet = new HashSet();
                if (TextUtils.isEmpty(vk3Var.k0)) {
                    ArrayList arrayList14 = ut6.e0(i16).p1;
                    ArrayList arrayList15 = new ArrayList();
                    if (arrayList14 != null) {
                        for (int i17 = 0; i17 < arrayList14.size(); i17++) {
                            w8d b24 = rd7.w1(i16).b2(Long.valueOf(pth.n(((z1d) arrayList14.get(i17)).peer)));
                            if (b24 != null && b24.bot) {
                                arrayList15.add(b24);
                            }
                        }
                    }
                    vk3Var.d0 = arrayList12.size();
                    if (!arrayList15.isEmpty() && !z6) {
                        if (arrayList15.size() > 5) {
                            arrayList12.add(zef.t(md6.M0(2131745349, null), md6.M0(vk3Var.a0 ? 2131744863 : 2131744862, null), new View.OnClickListener() { // from class: sk3
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    byte b13 = b5;
                                    vk3 vk3Var2 = vk3Var;
                                    switch (b13) {
                                        case 0:
                                            vk3Var2.b0 = !vk3Var2.b0;
                                            vk3Var2.O(true);
                                            break;
                                        default:
                                            vk3Var2.a0 = !vk3Var2.a0;
                                            vk3Var2.O(true);
                                            break;
                                    }
                                }
                            }));
                        } else {
                            arrayList12.add(zef.s(md6.M0(2131745349, null)));
                        }
                        for (int i18 = 0; i18 < arrayList15.size() && (i18 < 5 || vk3Var.a0); i18++) {
                            w8d w8dVar3 = (w8d) arrayList15.get(i18);
                            if (!hashSet.contains(Long.valueOf(w8dVar3.id))) {
                                hashSet.add(Long.valueOf(w8dVar3.id));
                                zef x = zef.x(w8dVar3);
                                x.r = true;
                                x.u = true;
                                x.I = ik3Var;
                                arrayList12.add(x);
                            }
                        }
                    }
                    hashSet.clear();
                    vk3Var.e0 = arrayList12.size();
                    ArrayList arrayList16 = uk3Var.h;
                    if (!arrayList16.isEmpty()) {
                        if (!z6) {
                            arrayList12.add(zef.s(md6.M0(2131745348, null)));
                        }
                        boolean z7 = false;
                        while (i4 < arrayList16.size()) {
                            w8d w8dVar4 = (w8d) arrayList16.get(i4);
                            if (!hashSet.contains(Long.valueOf(w8dVar4.id))) {
                                hashSet.add(Long.valueOf(w8dVar4.id));
                                zef x2 = zef.x(w8dVar4);
                                x2.r = true;
                                x2.s = true;
                                x2.u = true;
                                x2.I = ik3Var;
                                arrayList12.add(x2);
                                z7 = true;
                            }
                            i4++;
                            z7 = z7;
                        }
                        if (uk3Var.c || !uk3Var.e) {
                            arrayList12.add(zef.p(29));
                            arrayList12.add(zef.p(29));
                            arrayList12.add(zef.p(29));
                        }
                        z = z7 ? 1 : 0;
                    } else if (uk3Var.c || !uk3Var.e) {
                        if (!z6) {
                            arrayList12.add(zef.p(30));
                        }
                        arrayList12.add(zef.p(29));
                        arrayList12.add(zef.p(29));
                        arrayList12.add(zef.p(29));
                        arrayList12.add(zef.p(29));
                    }
                    if (z) {
                        arrayList12.add(zef.E(vk3Var.c0));
                        break;
                    }
                } else {
                    ArrayList arrayList17 = new ArrayList();
                    arrayList17.addAll(vk3Var.X);
                    arrayList17.addAll(vk3Var.Y);
                    if (!arrayList17.isEmpty()) {
                        if (arrayList17.size() <= 5 || arrayList13.isEmpty() || z6) {
                            arrayList12.add(zef.s(md6.M0(2131745351, null)));
                        } else {
                            arrayList12.add(zef.t(md6.M0(2131745351, null), md6.M0(vk3Var.b0 ? 2131744863 : 2131744862, null), new View.OnClickListener() { // from class: sk3
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    byte b13 = b6;
                                    vk3 vk3Var2 = vk3Var;
                                    switch (b13) {
                                        case 0:
                                            vk3Var2.b0 = !vk3Var2.b0;
                                            vk3Var2.O(true);
                                            break;
                                        default:
                                            vk3Var2.a0 = !vk3Var2.a0;
                                            vk3Var2.O(true);
                                            break;
                                    }
                                }
                            }));
                        }
                        int size2 = arrayList17.size();
                        if (!vk3Var.b0 && !arrayList13.isEmpty() && !z6) {
                            size2 = Math.min(5, size2);
                        }
                        for (int i19 = 0; i19 < size2; i19++) {
                            zef x3 = zef.x((TLObject) arrayList17.get(i19));
                            x3.u = true;
                            x3.I = ik3Var;
                            arrayList12.add(x3);
                        }
                    }
                    if (!arrayList13.isEmpty() && !z6) {
                        arrayList12.add(zef.s(md6.M0(2131745285, null)));
                        int size3 = arrayList13.size();
                        while (i3 < size3) {
                            Object obj4 = arrayList13.get(i3);
                            i3++;
                            zef zefVar5 = new zef(33);
                            zefVar5.H = (n57) obj4;
                            arrayList12.add(zefVar5);
                        }
                        if (vk3Var.h0) {
                            arrayList12.add(zef.p(1));
                            break;
                        }
                    }
                }
                break;
            case 20:
                b(obj, obj2);
                break;
            case 21:
                c(obj, obj2);
                break;
            case 22:
                bx3 bx3Var = (bx3) this.b;
                String str4 = (String) obj;
                sx3 sx3Var = bx3Var.r;
                sx3Var.k1 = str4;
                sx3Var.l1 = ((Integer) obj2).intValue();
                bx3Var.c.G(str4);
                break;
            case 23:
                d(obj, obj2);
                break;
            case 24:
                e(obj, obj2);
                break;
            case 25:
                f(obj, obj2);
                break;
            case 26:
                g(obj, obj2);
                break;
            case 27:
                h(obj, obj2);
                break;
            case 28:
                i(obj, obj2);
                break;
            default:
                FragmentContextView fragmentContextView = (FragmentContextView) this.b;
                float[] fArr = FragmentContextView.Z0;
                fragmentContextView.D0 = !((Boolean) obj2).booleanValue();
                MediaController x4 = MediaController.x();
                boolean z8 = fragmentContextView.c0;
                x7 x7Var = fragmentContextView.L;
                float floatValue = ((Float) obj).floatValue();
                x7Var.getClass();
                x4.k0(z8, (floatValue * 2.8f) + 0.2f);
                break;
        }
    }
}
