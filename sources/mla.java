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
import org.telegram.ui.Components.d0;
import org.telegram.ui.Components.v;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mla implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ mla(int i, Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }

    /* JADX WARN: Removed duplicated region for block: B:230:0x0472  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x04a1  */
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
                hv0 hv0Var = (hv0) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                if (userFull == null) {
                    hv0Var.a(Boolean.FALSE, "cancelled");
                    return;
                } else {
                    sla.b(i2, user, userFull, hv0Var);
                    return;
                }
            case 1:
                cma cmaVar = (cma) obj3;
                yla ylaVar = (yla) obj2;
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = cmaVar.c;
                boolean z = ylaVar != null;
                cmaVar.d = z;
                if (!z || i2 < 0 || i2 >= arrayList2.size()) {
                    cmaVar.i = arrayList;
                } else {
                    cmaVar.a++;
                    ((bma) arrayList2.get(i2)).c++;
                    cmaVar.g.edit().putInt(ms9.j(i2, "score"), ((bma) arrayList2.get(i2)).c).putInt("scoreall", cmaVar.a).apply();
                    cmaVar.i = null;
                }
                cmaVar.e.a(ylaVar);
                return;
            case 2:
                yna ynaVar = (yna) obj3;
                TLObject tLObject = (TLObject) obj2;
                String str = (String) obj;
                HashMap hashMap = ynaVar.w;
                if (i2 != ynaVar.E) {
                    return;
                }
                ynaVar.y = 0;
                if (tLObject instanceof TL_account.webPagePreview) {
                    TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) tLObject;
                    ij7.s1(ynaVar.c).k4(webpagepreview.users, false);
                    ij7.s1(ynaVar.c).d4(webpagepreview.chats, false);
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
                            ynaVar.x = webPage;
                            yna.a(ynaVar.a[0], webPage, str);
                            return;
                        }
                        if (webPage instanceof TLRPC.TL_webPagePending) {
                            ynaVar.x = webPage;
                            return;
                        }
                        if (webPage instanceof TLRPC.TL_webPageEmpty) {
                            ynaVar.x = null;
                            if (ynaVar.b != 0) {
                                ynaVar.b = (byte) 0;
                                xna xnaVar = ynaVar.I;
                                if (xnaVar != null) {
                                    ((sj3) xnaVar).f(0);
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
                dk.c0(i2, (TLRPC.TL_error) obj2, ((nsa) obj3).y1, (TLRPC.TL_messages_editMessage) obj, new Object[0]);
                return;
            case 4:
                ((nsa) obj3).R0((xa7) obj2, (View) obj, i2, false);
                return;
            case 5:
                ((nsa) obj3).F0(i2, (TL_stories.StoryItem) obj2, (String) obj);
                return;
            case 6:
                ira iraVar = (ira) obj3;
                ArrayList arrayList3 = (ArrayList) obj2;
                String str2 = (String) obj;
                nsa nsaVar = iraVar.w;
                if (iraVar.h != 0) {
                    if (i2 == iraVar.n) {
                        int b2 = iraVar.b();
                        iraVar.f = arrayList3;
                        iraVar.s--;
                        int b3 = iraVar.b();
                        if (iraVar.s == 0 || b3 != 0) {
                            nsaVar.E1(false);
                        }
                        int i3 = 0;
                        while (true) {
                            gra[] graVarArr = nsaVar.n0;
                            if (i3 < graVarArr.length) {
                                gra graVar = graVarArr[i3];
                                if (graVar.F == iraVar.r) {
                                    if (iraVar.s == 0 && b3 == 0) {
                                        graVar.w.d.setText(fi6.a0("NoResultFoundFor", null, 2131747812, str2));
                                        graVarArr[i3].w.f.setVisibility(8);
                                        graVarArr[i3].w.e(false, true);
                                    } else if (b2 == 0) {
                                        nsaVar.j(graVar.h, 0, null);
                                    }
                                }
                                i3++;
                            } else {
                                iraVar.f();
                            }
                        }
                    }
                    iraVar.h = 0;
                    return;
                }
                return;
            case 7:
                int i4 = this.b;
                p4b p4bVar = new p4b((Context) obj3, i4, wkc.h(i4).e(), (rxb) obj2, null);
                p4bVar.j2((TL_stars.SavedStarGift) obj, null);
                p4bVar.show();
                return;
            case 8:
                fdb fdbVar = (fdb) obj3;
                fdbVar.m((Bitmap) obj2, this.b, fdbVar.U, fdbVar.V, (ri8) obj);
                return;
            case 9:
                rfb rfbVar = (rfb) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) obj;
                AbstractSet abstractSet = rfbVar.k;
                int i5 = rfbVar.f;
                AbstractSet abstractSet2 = rfbVar.l;
                rfbVar.A = -1;
                StringBuilder sb = new StringBuilder("StoriesList ");
                byte b4 = rfbVar.e;
                sb.append((int) b4);
                sb.append("{");
                long j = rfbVar.d;
                sb.append(j);
                sb.append("} loaded {");
                sb.append(yfb.k0(arrayList4));
                ms9.r("}", sb);
                ArrayList arrayList5 = rfbVar.g;
                arrayList5.clear();
                arrayList5.addAll(tL_stories_stories.pinned_to_top);
                int i6 = rfbVar.c;
                ij7.s1(i6).k4(tL_stories_stories.users, false);
                ij7.s1(i6).d4(tL_stories_stories.chats, false);
                wl7.a0(i6).p1(tL_stories_stories.users, tL_stories_stories.chats, true, true);
                rfbVar.u = false;
                rfbVar.s = tL_stories_stories.count;
                for (int i7 = 0; i7 < arrayList4.size(); i7++) {
                    rfbVar.t((xa7) arrayList4.get(i7), false);
                }
                boolean z2 = abstractSet2.size() >= rfbVar.s;
                rfbVar.r = z2;
                if (z2) {
                    Iterator it2 = abstractSet.iterator();
                    while (it2.hasNext()) {
                        Integer num = (Integer) it2.next();
                        int intValue = num.intValue();
                        if (!abstractSet2.contains(num)) {
                            it2.remove();
                            rfbVar.u(intValue, false);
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
                    int n = rfbVar.n();
                    Iterator it3 = abstractSet.iterator();
                    while (it3.hasNext()) {
                        Integer num3 = (Integer) it3.next();
                        int intValue3 = num3.intValue();
                        if (!abstractSet2.contains(num3) && intValue3 >= i2 && intValue3 <= n) {
                            it3.remove();
                            rfbVar.u(intValue3, false);
                        }
                    }
                }
                rfbVar.d(true);
                if (rfbVar.r) {
                    HashMap hashMap2 = rfb.B;
                    if (hashMap2 == null) {
                        hashMap2 = new HashMap();
                        rfb.B = hashMap2;
                    }
                    hashMap2.put(Integer.valueOf(Objects.hash(Integer.valueOf(i6), Integer.valueOf(b4), Long.valueOf(j), Integer.valueOf(i5))), Long.valueOf(System.currentTimeMillis()));
                } else {
                    rfbVar.w();
                }
                rfbVar.x();
                return;
            case 10:
                uob uobVar = (uob) obj3;
                String[] strArr = (String[]) obj2;
                String str3 = (String) obj;
                HashSet hashSet = new HashSet();
                ArrayList arrayList7 = new ArrayList();
                int i9 = uobVar.a;
                my6.d0(i9).W(strArr, str3, true, new yg(uobVar, str3, this.b, hashSet, arrayList7), doa.E && wkc.h(i9).p());
                return;
            case 11:
                uob uobVar2 = (uob) obj3;
                String str4 = (String) obj2;
                ArrayList arrayList8 = (ArrayList) obj;
                if (i2 == uobVar2.L) {
                    uobVar2.K = str4;
                    uobVar2.J = (byte) 2;
                    arrayList8.remove(arrayList8.size() - 1);
                    if (arrayList8.isEmpty()) {
                        uobVar2.y = true;
                        uobVar2.f();
                        return;
                    }
                    uobVar2.y = false;
                    uobVar2.w = false;
                    uobVar2.b();
                    bib bibVar = uobVar2.d;
                    if (bibVar != null) {
                        bibVar.setVisibility(0);
                        uobVar2.d.invalidate();
                    }
                    uobVar2.x = arrayList8;
                    t82 t82Var = uobVar2.f;
                    if (t82Var != null) {
                        t82Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 12:
                c1 c1Var = (c1) obj3;
                SparseIntArray sparseIntArray = (SparseIntArray) obj2;
                ki7 ki7Var = (ki7) obj;
                if (i2 != vxb.om) {
                    c1Var.run();
                    return;
                } else {
                    vxb.cm = sparseIntArray;
                    ki7Var.run();
                    return;
                }
            case 13:
                d0 d0Var = (d0) obj3;
                ArrayList arrayList9 = (ArrayList) obj2;
                ArrayList arrayList10 = (ArrayList) obj;
                ThemeEditorView.EditorAlert editorAlert = d0Var.r;
                v vVar = editorAlert.i1;
                if (i2 == d0Var.d) {
                    d0 d0Var2 = editorAlert.o1;
                    if (vVar.getAdapter() != d0Var2) {
                        editorAlert.v1 = editorAlert.y0();
                        vVar.setAdapter(d0Var2);
                        d0Var2.f();
                    }
                    boolean z3 = !d0Var.e.isEmpty() && arrayList9.isEmpty();
                    r5 = (d0Var.e.isEmpty() && arrayList9.isEmpty()) ? (byte) 1 : (byte) 0;
                    if (z3) {
                        editorAlert.v1 = editorAlert.y0();
                    }
                    d0Var.e = arrayList9;
                    d0Var.f = arrayList10;
                    d0Var.f();
                    if (r5 == 0 && !z3 && (i = editorAlert.v1) > 0) {
                        editorAlert.m1.g1(0, -i);
                        editorAlert.v1 = -1000;
                    }
                    editorAlert.k1.c();
                    return;
                }
                return;
            case 14:
                a1c a1cVar = (a1c) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Drawable drawable = ((ug2) obj2).b;
                if (drawable instanceof un7) {
                    un7 un7Var = (un7) drawable;
                    un7Var.v(i2, a1c.f(bitmap));
                    un7Var.w(a1cVar.M);
                    a1cVar.invalidate();
                    return;
                }
                return;
            case 15:
                l3c l3cVar = (l3c) obj3;
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) obj2;
                gw1 gw1Var = (gw1) obj;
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
                l3cVar.H.k.media = tL_messageMediaToDo;
                gw1Var.getSendMessagesHelper().s(l3cVar.H, null, null, null, null, null, null, null, false, false, null);
                gw1Var.Hd(false);
                l3cVar.b(false);
                return;
            case 16:
                b7c b7cVar = (b7c) obj3;
                ArrayList arrayList11 = (ArrayList) obj2;
                ArrayList arrayList12 = (ArrayList) obj;
                ArrayList arrayList13 = b7cVar.d;
                ArrayList arrayList14 = b7cVar.c;
                if (i2 == b7cVar.f) {
                    arrayList14.clear();
                    arrayList13.clear();
                    if (arrayList11 != null) {
                        arrayList14.addAll(arrayList11);
                        arrayList13.addAll(arrayList12);
                    }
                    b7cVar.f();
                    boolean isEmpty = arrayList14.isEmpty();
                    z54 z54Var = b7cVar.h.r;
                    if (isEmpty) {
                        z54Var.setVisibility(0);
                        return;
                    } else {
                        z54Var.setVisibility(8);
                        return;
                    }
                }
                return;
            default:
                kb0 kb0Var = (kb0) obj3;
                cc0 cc0Var = (cc0) obj2;
                Runnable runnable = (Runnable) obj;
                x0a x0aVar = (x0a) kb0Var.f;
                try {
                    try {
                        x0a x0aVar2 = (x0a) kb0Var.c;
                        Objects.requireNonNull(x0aVar2);
                        x0aVar.f(new mkc(x0aVar2, r5));
                        NetworkInfo activeNetworkInfo = ((ConnectivityManager) ((Context) kb0Var.a).getSystemService("connectivity")).getActiveNetworkInfo();
                        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                            x0aVar.f(new wf((Object) kb0Var, (Object) cc0Var, i2, (byte) 20));
                        } else {
                            kb0Var.a(cc0Var, i2);
                        }
                    } catch (lqb unused) {
                        ((jp3) kb0Var.d).C(cc0Var, i2 + 1, false);
                    }
                    return;
                } finally {
                    runnable.run();
                }
        }
    }

    public /* synthetic */ mla(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ mla(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ mla(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }
}
