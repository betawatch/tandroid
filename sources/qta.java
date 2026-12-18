// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.SparseIntArray;
import android.view.View;
import j$.util.Objects;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.Components.e0;
import org.telegram.ui.Components.w;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qta implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ qta(int i, Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }

    /* JADX WARN: Removed duplicated region for block: B:232:0x047c  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x04ab  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        TLRPC.WebPage webPage;
        int i;
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                TLRPC.UserFull userFull = (TLRPC.UserFull) obj3;
                vv0 vv0Var = (vv0) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                if (userFull == null) {
                    vv0Var.a(Boolean.FALSE, "cancelled");
                    return;
                } else {
                    wta.b(i2, user, userFull, vv0Var);
                    return;
                }
            case 1:
                gua guaVar = (gua) obj3;
                cua cuaVar = (cua) obj2;
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = guaVar.c;
                boolean z = cuaVar != null;
                guaVar.d = z;
                if (!z || i2 < 0 || i2 >= arrayList2.size()) {
                    guaVar.i = arrayList;
                } else {
                    guaVar.a++;
                    ((fua) arrayList2.get(i2)).c++;
                    guaVar.g.edit().putInt(le9.l(i2, "score"), ((fua) arrayList2.get(i2)).c).putInt("scoreall", guaVar.a).apply();
                    guaVar.i = null;
                }
                guaVar.e.a(cuaVar);
                return;
            case 2:
                cwa cwaVar = (cwa) obj3;
                TLObject tLObject = (TLObject) obj2;
                String str = (String) obj;
                HashMap hashMap = cwaVar.w;
                if (i2 != cwaVar.H) {
                    return;
                }
                cwaVar.y = 0;
                if (tLObject instanceof TL_account.webPagePreview) {
                    TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) tLObject;
                    ep7.s1(cwaVar.c).k4(webpagepreview.users, false);
                    ep7.s1(cwaVar.c).d4(webpagepreview.chats, false);
                    TLRPC.MessageMedia messageMedia = webpagepreview.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                        webPage = ((TLRPC.TL_messageMediaWebPage) messageMedia).webpage;
                        if (!(webPage instanceof TLRPC.TL_webPage)) {
                            if (hashMap.size() > 5) {
                                Iterator it = hashMap.keySet().iterator();
                                while (it.hasNext() && hashMap.size() > 5) {
                                    it.next();
                                    it.remove();
                                }
                            }
                            hashMap.put(str, webPage);
                            cwaVar.x = webPage;
                            cwa.a(cwaVar.a[0], webPage, str);
                            return;
                        }
                        if (webPage instanceof TLRPC.TL_webPagePending) {
                            cwaVar.x = webPage;
                            return;
                        }
                        if (webPage instanceof TLRPC.TL_webPageEmpty) {
                            cwaVar.x = null;
                            if (cwaVar.b != 0) {
                                cwaVar.b = (byte) 0;
                                bwa bwaVar = cwaVar.L;
                                if (bwaVar != null) {
                                    ((hm3) bwaVar).g(0);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                webPage = null;
                if (!(webPage instanceof TLRPC.TL_webPage)) {
                }
            case 3:
                ek.c0(i2, (TLRPC.TL_error) obj2, ((m0b) obj3).i1, (TLRPC.TL_messages_editMessage) obj, new Object[0]);
                return;
            case 4:
                ((m0b) obj3).S0((ug7) obj2, (View) obj, i2, false);
                return;
            case 5:
                ((m0b) obj3).G0(i2, (TL_stories.StoryItem) obj2, (String) obj);
                return;
            case 6:
                iza izaVar = (iza) obj3;
                ArrayList arrayList3 = (ArrayList) obj2;
                String str2 = (String) obj;
                m0b m0bVar = izaVar.w;
                if (izaVar.h != 0) {
                    if (i2 == izaVar.n) {
                        int b2 = izaVar.b();
                        izaVar.f = arrayList3;
                        izaVar.s--;
                        int b3 = izaVar.b();
                        if (izaVar.s == 0 || b3 != 0) {
                            m0bVar.C1(false);
                        }
                        int i3 = 0;
                        while (true) {
                            hza[] hzaVarArr = m0bVar.b0;
                            if (i3 < hzaVarArr.length) {
                                hza hzaVar = hzaVarArr[i3];
                                if (hzaVar.y == izaVar.r) {
                                    if (izaVar.s == 0 && b3 == 0) {
                                        hzaVar.r.d.setText(on6.a0("NoResultFoundFor", null, 2131747776, str2));
                                        hzaVarArr[i3].r.f.setVisibility(8);
                                        hzaVarArr[i3].r.e(false, true);
                                    } else if (b2 == 0) {
                                        m0bVar.j(hzaVar.h, 0, null);
                                    }
                                }
                                i3++;
                            } else {
                                izaVar.f();
                            }
                        }
                    }
                    izaVar.h = 0;
                    return;
                }
                return;
            case 7:
                int i4 = this.b;
                pcb pcbVar = new pcb((Context) obj3, i4, ztc.h(i4).e(), (f6c) obj2, null);
                pcbVar.k2((TL_stars.SavedStarGift) obj, null);
                pcbVar.show();
                return;
            case 8:
                dlb dlbVar = (dlb) obj3;
                dlbVar.m((Bitmap) obj2, this.b, dlbVar.a0, dlbVar.b0, (np8) obj);
                return;
            case 9:
                onb onbVar = (onb) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) obj;
                AbstractSet abstractSet = onbVar.k;
                int i5 = onbVar.f;
                AbstractSet abstractSet2 = onbVar.l;
                onbVar.A = -1;
                StringBuilder sb = new StringBuilder("StoriesList ");
                byte b4 = onbVar.e;
                sb.append((int) b4);
                sb.append("{");
                long j = onbVar.d;
                sb.append(j);
                sb.append("} loaded {");
                sb.append(vnb.k0(arrayList4));
                le9.s("}", sb);
                ArrayList arrayList5 = onbVar.g;
                arrayList5.clear();
                arrayList5.addAll(tL_stories_stories.pinned_to_top);
                int i6 = onbVar.c;
                ep7.s1(i6).k4(tL_stories_stories.users, false);
                ep7.s1(i6).d4(tL_stories_stories.chats, false);
                sr7.a0(i6).q1(tL_stories_stories.users, tL_stories_stories.chats, true, true);
                onbVar.u = false;
                onbVar.s = tL_stories_stories.count;
                for (int i7 = 0; i7 < arrayList4.size(); i7++) {
                    onbVar.t((ug7) arrayList4.get(i7), false);
                }
                boolean z2 = abstractSet2.size() >= onbVar.s;
                onbVar.r = z2;
                if (z2) {
                    Iterator it2 = abstractSet.iterator();
                    while (it2.hasNext()) {
                        Integer num = (Integer) it2.next();
                        int intValue = num.intValue();
                        if (!abstractSet2.contains(num)) {
                            it2.remove();
                            onbVar.u(intValue, false);
                        }
                    }
                } else if (i5 <= 0) {
                    if (i2 == -1) {
                        if (!abstractSet2.isEmpty()) {
                            ArrayList arrayList6 = new ArrayList(abstractSet2);
                            for (int i8 = 0; i8 < arrayList6.size(); i8++) {
                                Integer num2 = (Integer) arrayList6.get(i8);
                                int intValue2 = num2.intValue();
                                if (!arrayList5.contains(num2)) {
                                    i2 = intValue2;
                                }
                            }
                        }
                        i2 = -1;
                    }
                    int n = onbVar.n();
                    Iterator it3 = abstractSet.iterator();
                    while (it3.hasNext()) {
                        Integer num3 = (Integer) it3.next();
                        int intValue3 = num3.intValue();
                        if (!abstractSet2.contains(num3) && intValue3 >= i2 && intValue3 <= n) {
                            it3.remove();
                            onbVar.u(intValue3, false);
                        }
                    }
                }
                onbVar.d(true);
                if (onbVar.r) {
                    HashMap hashMap2 = onb.B;
                    if (hashMap2 == null) {
                        hashMap2 = new HashMap();
                        onb.B = hashMap2;
                    }
                    hashMap2.put(Integer.valueOf(Objects.hash(Integer.valueOf(i6), Integer.valueOf(b4), Long.valueOf(j), Integer.valueOf(i5))), Long.valueOf(System.currentTimeMillis()));
                } else {
                    onbVar.w();
                }
                onbVar.x();
                return;
            case 10:
                ((ppb) obj3).j(i2, (hpb) obj2, (re3) obj, null);
                return;
            case 11:
                gxb gxbVar = (gxb) obj3;
                String[] strArr = (String[]) obj2;
                String str3 = (String) obj;
                HashSet hashSet = new HashSet();
                ArrayList arrayList7 = new ArrayList();
                int i9 = gxbVar.a;
                l47.d0(i9).W(strArr, str3, true, new zg(gxbVar, str3, this.b, hashSet, arrayList7), hwa.E && ztc.h(i9).p());
                return;
            case 12:
                gxb gxbVar2 = (gxb) obj3;
                String str4 = (String) obj2;
                ArrayList arrayList8 = (ArrayList) obj;
                if (i2 == gxbVar2.O) {
                    gxbVar2.N = str4;
                    gxbVar2.M = (byte) 2;
                    arrayList8.remove(arrayList8.size() - 1);
                    if (arrayList8.isEmpty()) {
                        gxbVar2.y = true;
                        gxbVar2.f();
                        return;
                    }
                    gxbVar2.y = false;
                    gxbVar2.w = false;
                    gxbVar2.b();
                    ylb ylbVar = gxbVar2.d;
                    if (ylbVar != null) {
                        ylbVar.setVisibility(0);
                        gxbVar2.d.invalidate();
                    }
                    gxbVar2.x = arrayList8;
                    w92 w92Var = gxbVar2.f;
                    if (w92Var != null) {
                        w92Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 13:
                b1 b1Var = (b1) obj3;
                SparseIntArray sparseIntArray = (SparseIntArray) obj2;
                ho7 ho7Var = (ho7) obj;
                if (i2 != j6c.om) {
                    b1Var.run();
                    return;
                } else {
                    j6c.cm = sparseIntArray;
                    ho7Var.run();
                    return;
                }
            case 14:
                e0 e0Var = (e0) obj3;
                ArrayList arrayList9 = (ArrayList) obj2;
                ArrayList arrayList10 = (ArrayList) obj;
                ThemeEditorView.EditorAlert editorAlert = e0Var.r;
                w wVar = editorAlert.l1;
                if (i2 == e0Var.d) {
                    e0 e0Var2 = editorAlert.r1;
                    if (wVar.getAdapter() != e0Var2) {
                        editorAlert.y1 = editorAlert.x0();
                        wVar.setAdapter(e0Var2);
                        e0Var2.f();
                    }
                    boolean z3 = !e0Var.e.isEmpty() && arrayList9.isEmpty();
                    r5 = (e0Var.e.isEmpty() && arrayList9.isEmpty()) ? (byte) 1 : (byte) 0;
                    if (z3) {
                        editorAlert.y1 = editorAlert.x0();
                    }
                    e0Var.e = arrayList9;
                    e0Var.f = arrayList10;
                    e0Var.f();
                    if (r5 == 0 && !z3 && (i = editorAlert.y1) > 0) {
                        editorAlert.p1.g1(0, -i);
                        editorAlert.y1 = -1000;
                    }
                    editorAlert.n1.c();
                    return;
                }
                return;
            case 15:
                q9c q9cVar = (q9c) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Drawable drawable = ((xh2) obj2).b;
                if (drawable instanceof rt7) {
                    rt7 rt7Var = (rt7) drawable;
                    rt7Var.v(i2, q9c.f(bitmap));
                    rt7Var.w(q9cVar.P);
                    q9cVar.invalidate();
                    return;
                }
                return;
            case 16:
                ecc eccVar = (ecc) obj3;
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) obj2;
                zw1 zw1Var = (zw1) obj;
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
                eccVar.K.k.media = tL_messageMediaToDo;
                zw1Var.getSendMessagesHelper().s(eccVar.K, null, null, null, null, null, null, null, false, false, null);
                zw1Var.Od(false);
                eccVar.b(false);
                return;
            case 17:
                tfc tfcVar = (tfc) obj3;
                ArrayList arrayList11 = (ArrayList) obj2;
                ArrayList arrayList12 = (ArrayList) obj;
                ArrayList arrayList13 = tfcVar.d;
                ArrayList arrayList14 = tfcVar.c;
                if (i2 == tfcVar.f) {
                    arrayList14.clear();
                    arrayList13.clear();
                    if (arrayList11 != null) {
                        arrayList14.addAll(arrayList11);
                        arrayList13.addAll(arrayList12);
                    }
                    tfcVar.f();
                    boolean isEmpty = arrayList14.isEmpty();
                    v84 v84Var = tfcVar.h.r;
                    if (isEmpty) {
                        v84Var.setVisibility(0);
                        return;
                    } else {
                        v84Var.setVisibility(8);
                        return;
                    }
                }
                return;
            default:
                vb0 vb0Var = (vb0) obj3;
                nc0 nc0Var = (nc0) obj2;
                Runnable runnable = (Runnable) obj;
                p8a p8aVar = (p8a) vb0Var.f;
                try {
                    try {
                        p8a p8aVar2 = (p8a) vb0Var.c;
                        Objects.requireNonNull(p8aVar2);
                        p8aVar.h(new ptc(p8aVar2, r5));
                        NetworkInfo activeNetworkInfo = ((ConnectivityManager) ((Context) vb0Var.a).getSystemService("connectivity")).getActiveNetworkInfo();
                        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                            p8aVar.h(new xf((Object) vb0Var, (Object) nc0Var, i2, (byte) 20));
                        } else {
                            vb0Var.a(nc0Var, i2);
                        }
                    } catch (zyb unused) {
                        ((re3) vb0Var.d).C(nc0Var, i2 + 1, false);
                    }
                    return;
                } finally {
                    runnable.run();
                }
        }
    }

    public /* synthetic */ qta(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ qta(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ qta(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }
}
