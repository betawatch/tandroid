// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.SparseIntArray;
import android.view.View;
import j$.util.Objects;
import java.io.Serializable;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.Components.d0;
import org.telegram.ui.Components.v;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qka implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ qka(byte b, int i, Serializable serializable, Object obj, Object obj2) {
        this.a = b;
        this.b = obj;
        this.c = i;
        this.d = obj2;
        this.e = serializable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        byte b = this.a;
        int i2 = this.c;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((eoa) obj3).N0((a87) obj2, (View) obj, i2, false);
                return;
            case 1:
                ((eoa) obj3).B0(i2, (TL_stories.StoryItem) obj2, (String) obj);
                return;
            case 2:
                bna bnaVar = (bna) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                String str = (String) obj;
                eoa eoaVar = bnaVar.w;
                if (bnaVar.h != 0) {
                    if (i2 == bnaVar.n) {
                        int b2 = bnaVar.b();
                        bnaVar.f = arrayList;
                        bnaVar.s--;
                        int b3 = bnaVar.b();
                        if (bnaVar.s == 0 || b3 != 0) {
                            eoaVar.z1(false);
                        }
                        int i3 = 0;
                        while (true) {
                            zma[] zmaVarArr = eoaVar.n0;
                            if (i3 < zmaVarArr.length) {
                                zma zmaVar = zmaVarArr[i3];
                                if (zmaVar.F == bnaVar.r) {
                                    if (bnaVar.s == 0 && b3 == 0) {
                                        zmaVar.w.d.setText(ve6.a0("NoResultFoundFor", null, 2131747889, str));
                                        zmaVarArr[i3].w.f.setVisibility(8);
                                        zmaVarArr[i3].w.e(false, true);
                                    } else if (b2 == 0) {
                                        eoaVar.i(zmaVar.h, 0, null);
                                    }
                                }
                                i3++;
                            } else {
                                bnaVar.f();
                            }
                        }
                    }
                    bnaVar.h = 0;
                    return;
                }
                return;
            case 3:
                int i4 = this.c;
                wza wzaVar = new wza((Context) obj3, i4, bgc.h(i4).e(), (ysb) obj2, null);
                wzaVar.i2((TL_stars.SavedStarGift) obj, null);
                wzaVar.show();
                return;
            case 4:
                l8b l8bVar = (l8b) obj3;
                l8bVar.m((Bitmap) obj2, this.c, l8bVar.U, l8bVar.V, (oe8) obj);
                return;
            case 5:
                wab wabVar = (wab) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) obj;
                AbstractSet abstractSet = wabVar.k;
                int i5 = wabVar.f;
                AbstractSet abstractSet2 = wabVar.l;
                wabVar.A = -1;
                StringBuilder sb = new StringBuilder("StoriesList ");
                byte b4 = wabVar.e;
                sb.append((int) b4);
                sb.append("{");
                long j = wabVar.d;
                sb.append(j);
                sb.append("} loaded {");
                sb.append(dbb.k0(arrayList2));
                mm9.r("}", sb);
                ArrayList arrayList3 = wabVar.g;
                arrayList3.clear();
                arrayList3.addAll(tL_stories_stories.pinned_to_top);
                int i6 = wabVar.c;
                fg7.s1(i6).j4(tL_stories_stories.users, false);
                fg7.s1(i6).c4(tL_stories_stories.chats, false);
                vi7.a0(i6).n1(tL_stories_stories.users, tL_stories_stories.chats, true, true);
                wabVar.u = false;
                wabVar.s = tL_stories_stories.count;
                for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                    wabVar.t((a87) arrayList2.get(i7), false);
                }
                boolean z = abstractSet2.size() >= wabVar.s;
                wabVar.r = z;
                if (z) {
                    Iterator it = abstractSet.iterator();
                    while (it.hasNext()) {
                        Integer num = (Integer) it.next();
                        int intValue = num.intValue();
                        if (!abstractSet2.contains(num)) {
                            it.remove();
                            wabVar.u(intValue, false);
                        }
                    }
                } else if (i5 <= 0) {
                    if (i2 == -1) {
                        if (!abstractSet2.isEmpty()) {
                            ArrayList arrayList4 = new ArrayList(abstractSet2);
                            for (int i8 = 0; i8 < arrayList4.size(); i8++) {
                                Integer num2 = (Integer) arrayList4.get(i8);
                                int intValue2 = num2.intValue();
                                if (!arrayList3.contains(num2)) {
                                    i2 = intValue2;
                                }
                            }
                        }
                        i2 = -1;
                    }
                    int n = wabVar.n();
                    Iterator it2 = abstractSet.iterator();
                    while (it2.hasNext()) {
                        Integer num3 = (Integer) it2.next();
                        int intValue3 = num3.intValue();
                        if (!abstractSet2.contains(num3) && intValue3 >= i2 && intValue3 <= n) {
                            it2.remove();
                            wabVar.u(intValue3, false);
                        }
                    }
                }
                wabVar.d(true);
                if (wabVar.r) {
                    HashMap hashMap = wab.B;
                    if (hashMap == null) {
                        hashMap = new HashMap();
                        wab.B = hashMap;
                    }
                    hashMap.put(Integer.valueOf(Objects.hash(Integer.valueOf(i6), Integer.valueOf(b4), Long.valueOf(j), Integer.valueOf(i5))), Long.valueOf(System.currentTimeMillis()));
                } else {
                    wabVar.w();
                }
                wabVar.x();
                return;
            case 6:
                ckb ckbVar = (ckb) obj3;
                String[] strArr = (String[]) obj2;
                String str2 = (String) obj;
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                int i9 = ckbVar.a;
                ov6.d0(i9).W(strArr, str2, true, new dg(ckbVar, str2, this.c, hashSet, arrayList5), vja.E && bgc.h(i9).p());
                return;
            case 7:
                ckb ckbVar2 = (ckb) obj3;
                String str3 = (String) obj2;
                ArrayList arrayList6 = (ArrayList) obj;
                if (i2 == ckbVar2.L) {
                    ckbVar2.K = str3;
                    ckbVar2.J = (byte) 2;
                    arrayList6.remove(arrayList6.size() - 1);
                    if (arrayList6.isEmpty()) {
                        ckbVar2.y = true;
                        ckbVar2.f();
                        return;
                    }
                    ckbVar2.y = false;
                    ckbVar2.w = false;
                    ckbVar2.b();
                    hdb hdbVar = ckbVar2.d;
                    if (hdbVar != null) {
                        hdbVar.setVisibility(0);
                        ckbVar2.d.invalidate();
                    }
                    ckbVar2.x = arrayList6;
                    c30 c30Var = ckbVar2.f;
                    if (c30Var != null) {
                        c30Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 8:
                c1 c1Var = (c1) obj3;
                SparseIntArray sparseIntArray = (SparseIntArray) obj2;
                we7 we7Var = (we7) obj;
                if (i2 != ctb.wm) {
                    c1Var.run();
                    return;
                } else {
                    ctb.km = sparseIntArray;
                    we7Var.run();
                    return;
                }
            case 9:
                d0 d0Var = (d0) obj3;
                ArrayList arrayList7 = (ArrayList) obj2;
                ArrayList arrayList8 = (ArrayList) obj;
                ThemeEditorView.EditorAlert editorAlert = d0Var.r;
                v vVar = editorAlert.i1;
                if (i2 == d0Var.d) {
                    d0 d0Var2 = editorAlert.o1;
                    if (vVar.getAdapter() != d0Var2) {
                        editorAlert.v1 = editorAlert.y0();
                        vVar.setAdapter(d0Var2);
                        d0Var2.f();
                    }
                    boolean z2 = !d0Var.e.isEmpty() && arrayList7.isEmpty();
                    r5 = (d0Var.e.isEmpty() && arrayList7.isEmpty()) ? (byte) 1 : (byte) 0;
                    if (z2) {
                        editorAlert.v1 = editorAlert.y0();
                    }
                    d0Var.e = arrayList7;
                    d0Var.f = arrayList8;
                    d0Var.f();
                    if (r5 == 0 && !z2 && (i = editorAlert.v1) > 0) {
                        editorAlert.m1.g1(0, -i);
                        editorAlert.v1 = -1000;
                    }
                    editorAlert.k1.c();
                    return;
                }
                return;
            case 10:
                cwb cwbVar = (cwb) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Drawable drawable = ((qf2) obj2).b;
                if (drawable instanceof tk7) {
                    tk7 tk7Var = (tk7) drawable;
                    tk7Var.r(i2, cwb.f(bitmap));
                    tk7Var.s(cwbVar.M);
                    cwbVar.invalidate();
                    return;
                }
                return;
            case 11:
                oyb oybVar = (oyb) obj3;
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) obj2;
                ov1 ov1Var = (ov1) obj;
                int i10 = 0;
                while (i10 < tL_messageMediaToDo.todo.list.size()) {
                    if (tL_messageMediaToDo.todo.list.get(i10).id == i2) {
                        tL_messageMediaToDo.todo.list.remove(i10);
                        i10--;
                    }
                    i10++;
                }
                int i11 = 0;
                while (i11 < tL_messageMediaToDo.completions.size()) {
                    if (tL_messageMediaToDo.completions.get(i11).id == i2) {
                        tL_messageMediaToDo.completions.remove(i11);
                        if (tL_messageMediaToDo.completions.isEmpty()) {
                            tL_messageMediaToDo.flags &= -2;
                        }
                        i11--;
                    }
                    i11++;
                }
                oybVar.H.k.media = tL_messageMediaToDo;
                ov1Var.getSendMessagesHelper().s(oybVar.H, null, null, null, null, null, null, null, false, false, null);
                ov1Var.Ed(false);
                oybVar.b(false);
                return;
            case 12:
                e2c e2cVar = (e2c) obj3;
                ArrayList arrayList9 = (ArrayList) obj2;
                ArrayList arrayList10 = (ArrayList) obj;
                ArrayList arrayList11 = e2cVar.d;
                ArrayList arrayList12 = e2cVar.c;
                if (i2 == e2cVar.f) {
                    arrayList12.clear();
                    arrayList11.clear();
                    if (arrayList9 != null) {
                        arrayList12.addAll(arrayList9);
                        arrayList11.addAll(arrayList10);
                    }
                    e2cVar.f();
                    boolean isEmpty = arrayList12.isEmpty();
                    k44 k44Var = e2cVar.h.r;
                    if (isEmpty) {
                        k44Var.setVisibility(0);
                        return;
                    } else {
                        k44Var.setVisibility(8);
                        return;
                    }
                }
                return;
            default:
                la0 la0Var = (la0) obj3;
                db0 db0Var = (db0) obj2;
                Runnable runnable = (Runnable) obj;
                ww9 ww9Var = (ww9) la0Var.f;
                try {
                    try {
                        ww9 ww9Var2 = (ww9) la0Var.c;
                        Objects.requireNonNull(ww9Var2);
                        ww9Var.f(new rfc(ww9Var2, r5));
                        NetworkInfo activeNetworkInfo = ((ConnectivityManager) ((Context) la0Var.a).getSystemService("connectivity")).getActiveNetworkInfo();
                        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                            ww9Var.f(new af((Object) la0Var, (Object) db0Var, i2, (byte) 20));
                        } else {
                            la0Var.a(db0Var, i2);
                        }
                    } catch (tlb unused) {
                        ((vn3) la0Var.d).F(db0Var, i2 + 1, false);
                    }
                    return;
                } finally {
                    runnable.run();
                }
        }
    }

    public /* synthetic */ qka(int i, Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = i;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ qka(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = i;
        this.e = obj3;
    }

    public /* synthetic */ qka(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.c = i;
    }
}
