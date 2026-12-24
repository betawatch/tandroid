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
import org.telegram.tlgen.TLMethod_messages_editMessage;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.Components.e0;
import org.telegram.ui.Components.w;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qxa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ qxa(int i, Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }

    /* JADX WARN: Removed duplicated region for block: B:241:0x04db  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x050a  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        TLRPC.WebPage webPage;
        int i;
        int i2;
        byte b = this.a;
        int i3 = this.b;
        Object obj = this.d;
        Object obj2 = this.e;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                txa txaVar = (txa) obj3;
                TLObject tLObject = (TLObject) obj;
                String str = (String) obj2;
                HashMap hashMap = txaVar.w;
                if (i3 != txaVar.H) {
                    return;
                }
                txaVar.y = 0;
                if (tLObject instanceof TL_account.webPagePreview) {
                    TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) tLObject;
                    pq7.v1(txaVar.c).o4(webpagepreview.users, false);
                    pq7.v1(txaVar.c).h4(webpagepreview.chats, false);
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
                            txaVar.x = webPage;
                            txa.a(txaVar.a[0], webPage, str);
                            return;
                        }
                        if (webPage instanceof TLRPC.TL_webPagePending) {
                            txaVar.x = webPage;
                            return;
                        }
                        if (webPage instanceof TLRPC.TL_webPageEmpty) {
                            txaVar.x = null;
                            if (txaVar.b != 0) {
                                txaVar.b = (byte) 0;
                                sxa sxaVar = txaVar.L;
                                if (sxaVar != null) {
                                    ((mn3) sxaVar).g(0);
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
            case 1:
                el.c0(i3, (TLRPC.TL_error) obj, ((a2b) obj3).k1, (TLMethod_messages_editMessage) obj2, new Object[0]);
                return;
            case 2:
                ((a2b) obj3).T0((fi7) obj, (View) obj2, i3, false);
                return;
            case 3:
                ((a2b) obj3).H0(i3, (TL_stories.StoryItem) obj, (String) obj2);
                return;
            case 4:
                x0b x0bVar = (x0b) obj3;
                ArrayList arrayList = (ArrayList) obj;
                String str2 = (String) obj2;
                a2b a2bVar = x0bVar.w;
                if (x0bVar.h != 0) {
                    if (i3 == x0bVar.n) {
                        int b2 = x0bVar.b();
                        x0bVar.f = arrayList;
                        x0bVar.s--;
                        int b3 = x0bVar.b();
                        if (x0bVar.s == 0 || b3 != 0) {
                            a2bVar.D1(false);
                        }
                        int i4 = 0;
                        while (true) {
                            w0b[] w0bVarArr = a2bVar.b0;
                            if (i4 < w0bVarArr.length) {
                                w0b w0bVar = w0bVarArr[i4];
                                if (w0bVar.y == x0bVar.r) {
                                    if (x0bVar.s == 0 && b3 == 0) {
                                        w0bVar.r.d.setText(xo6.a0("NoResultFoundFor", null, 2131747732, str2));
                                        w0bVarArr[i4].r.f.setVisibility(8);
                                        w0bVarArr[i4].r.e(false, true);
                                    } else if (b2 == 0) {
                                        a2bVar.j(w0bVar.h, 0, null);
                                    }
                                }
                                i4++;
                            } else {
                                x0bVar.f();
                            }
                        }
                    }
                    x0bVar.h = 0;
                    return;
                }
                return;
            case 5:
                k4b k4bVar = (k4b) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                String str3 = (String) obj2;
                String str4 = k4bVar.U;
                k4bVar.d = i3 > 0 ? i3 : -1;
                k4bVar.f.clear();
                k4bVar.h = k4bVar.getConnectionsManager().getCurrentTime();
                k4bVar.S = "ok";
                k4bVar.X = null;
                k4bVar.V = true;
                k4bVar.b(updates, "bind");
                k4bVar.V = false;
                k4bVar.D();
                k4bVar.i(str3, str4);
                return;
            case 6:
                int i5 = this.b;
                meb mebVar = new meb((Context) obj3, i5, hwc.h(i5).e(), (h8c) obj, null);
                mebVar.n2((TL_stars.SavedStarGift) obj2, null);
                mebVar.show();
                return;
            case 7:
                bnb bnbVar = (bnb) obj3;
                bnbVar.m((Bitmap) obj, this.b, bnbVar.a0, bnbVar.b0, (br8) obj2);
                return;
            case 8:
                mpb mpbVar = (mpb) obj3;
                ArrayList arrayList2 = (ArrayList) obj;
                TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) obj2;
                AbstractSet abstractSet = mpbVar.k;
                int i6 = mpbVar.f;
                AbstractSet abstractSet2 = mpbVar.l;
                mpbVar.A = -1;
                StringBuilder sb = new StringBuilder("StoriesList ");
                byte b4 = mpbVar.e;
                sb.append((int) b4);
                sb.append("{");
                long j = mpbVar.d;
                sb.append(j);
                sb.append("} loaded {");
                sb.append(upb.k0(arrayList2));
                dg9.s("}", sb);
                ArrayList arrayList3 = mpbVar.g;
                arrayList3.clear();
                arrayList3.addAll(tL_stories_stories.pinned_to_top);
                int i7 = mpbVar.c;
                pq7.v1(i7).o4(tL_stories_stories.users, false);
                pq7.v1(i7).h4(tL_stories_stories.chats, false);
                et7.a0(i7).q1(tL_stories_stories.users, tL_stories_stories.chats, true, true);
                mpbVar.u = false;
                mpbVar.s = tL_stories_stories.count;
                for (int i8 = 0; i8 < arrayList2.size(); i8++) {
                    mpbVar.t((fi7) arrayList2.get(i8), false);
                }
                boolean z = abstractSet2.size() >= mpbVar.s;
                mpbVar.r = z;
                if (z) {
                    Iterator it2 = abstractSet.iterator();
                    while (it2.hasNext()) {
                        Integer num = (Integer) it2.next();
                        int intValue = num.intValue();
                        if (!abstractSet2.contains(num)) {
                            it2.remove();
                            mpbVar.u(intValue, false);
                        }
                    }
                } else if (i6 <= 0) {
                    if (i3 == -1) {
                        if (!abstractSet2.isEmpty()) {
                            ArrayList arrayList4 = new ArrayList(abstractSet2);
                            for (int i9 = 0; i9 < arrayList4.size(); i9++) {
                                Integer num2 = (Integer) arrayList4.get(i9);
                                int intValue2 = num2.intValue();
                                if (!arrayList3.contains(num2)) {
                                    i = intValue2;
                                    i3 = i;
                                }
                            }
                        }
                        i = -1;
                        i3 = i;
                    }
                    int n = mpbVar.n();
                    Iterator it3 = abstractSet.iterator();
                    while (it3.hasNext()) {
                        Integer num3 = (Integer) it3.next();
                        int intValue3 = num3.intValue();
                        if (!abstractSet2.contains(num3) && intValue3 >= i3 && intValue3 <= n) {
                            it3.remove();
                            mpbVar.u(intValue3, false);
                        }
                    }
                }
                mpbVar.d(true);
                if (mpbVar.r) {
                    HashMap hashMap2 = mpb.B;
                    if (hashMap2 == null) {
                        hashMap2 = new HashMap();
                        mpb.B = hashMap2;
                    }
                    hashMap2.put(Integer.valueOf(Objects.hash(Integer.valueOf(i7), Integer.valueOf(b4), Long.valueOf(j), Integer.valueOf(i6))), Long.valueOf(System.currentTimeMillis()));
                } else {
                    mpbVar.w();
                }
                mpbVar.x();
                return;
            case 9:
                ((qrb) obj3).k(i3, (jrb) obj, (b73) obj2, null);
                return;
            case 10:
                izb izbVar = (izb) obj3;
                String[] strArr = (String[]) obj;
                String str5 = (String) obj2;
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                int i10 = izbVar.a;
                x57.e0(i10).X(strArr, str5, true, new zh(izbVar, str5, this.b, hashSet, arrayList5), yxa.D && hwc.h(i10).p());
                return;
            case 11:
                izb izbVar2 = (izb) obj3;
                String str6 = (String) obj2;
                ArrayList arrayList6 = (ArrayList) obj;
                if (i3 == izbVar2.O) {
                    izbVar2.N = str6;
                    izbVar2.M = (byte) 2;
                    arrayList6.remove(arrayList6.size() - 1);
                    if (arrayList6.isEmpty()) {
                        izbVar2.y = true;
                        izbVar2.f();
                        return;
                    }
                    izbVar2.y = false;
                    izbVar2.w = false;
                    izbVar2.b();
                    gsb gsbVar = izbVar2.d;
                    if (gsbVar != null) {
                        gsbVar.setVisibility(0);
                        izbVar2.d.invalidate();
                    }
                    izbVar2.x = arrayList6;
                    ta2 ta2Var = izbVar2.f;
                    if (ta2Var != null) {
                        ta2Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 12:
                b1 b1Var = (b1) obj3;
                SparseIntArray sparseIntArray = (SparseIntArray) obj;
                sp7 sp7Var = (sp7) obj2;
                if (i3 != l8c.om) {
                    b1Var.run();
                    return;
                } else {
                    l8c.cm = sparseIntArray;
                    sp7Var.run();
                    return;
                }
            case 13:
                e0 e0Var = (e0) obj3;
                ArrayList arrayList7 = (ArrayList) obj;
                ArrayList arrayList8 = (ArrayList) obj2;
                ThemeEditorView.EditorAlert editorAlert = e0Var.r;
                w wVar = editorAlert.l1;
                if (i3 == e0Var.d) {
                    e0 e0Var2 = editorAlert.r1;
                    if (wVar.getAdapter() != e0Var2) {
                        editorAlert.y1 = editorAlert.z0();
                        wVar.setAdapter(e0Var2);
                        e0Var2.f();
                    }
                    boolean z2 = !e0Var.e.isEmpty() && arrayList7.isEmpty();
                    r6 = (e0Var.e.isEmpty() && arrayList7.isEmpty()) ? (byte) 1 : (byte) 0;
                    if (z2) {
                        editorAlert.y1 = editorAlert.z0();
                    }
                    e0Var.e = arrayList7;
                    e0Var.f = arrayList8;
                    e0Var.f();
                    if (r6 == 0 && !z2 && (i2 = editorAlert.y1) > 0) {
                        editorAlert.p1.g1(0, -i2);
                        editorAlert.y1 = -1000;
                    }
                    editorAlert.n1.c();
                    return;
                }
                return;
            case 14:
                sbc sbcVar = (sbc) obj3;
                Bitmap bitmap = (Bitmap) obj2;
                Drawable drawable = ((bj2) obj).b;
                if (drawable instanceof dv7) {
                    dv7 dv7Var = (dv7) drawable;
                    dv7Var.v(i3, sbc.f(bitmap));
                    dv7Var.w(sbcVar.P);
                    sbcVar.invalidate();
                    return;
                }
                return;
            case 15:
                kec kecVar = (kec) obj3;
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) obj;
                yx1 yx1Var = (yx1) obj2;
                int i11 = 0;
                while (i11 < tL_messageMediaToDo.todo.list.size()) {
                    if (tL_messageMediaToDo.todo.list.get(i11).id == i3) {
                        tL_messageMediaToDo.todo.list.remove(i11);
                        i11--;
                    }
                    i11++;
                }
                int i12 = 0;
                while (i12 < tL_messageMediaToDo.completions.size()) {
                    if (tL_messageMediaToDo.completions.get(i12).id == i3) {
                        tL_messageMediaToDo.completions.remove(i12);
                        if (tL_messageMediaToDo.completions.isEmpty()) {
                            tL_messageMediaToDo.flags &= -2;
                        }
                        i12--;
                    }
                    i12++;
                }
                kecVar.K.k.media = tL_messageMediaToDo;
                yx1Var.getSendMessagesHelper().s(kecVar.K, null, null, null, null, null, null, null, false, false, null);
                yx1Var.Ud(false);
                kecVar.b(false);
                return;
            case 16:
                zhc zhcVar = (zhc) obj3;
                ArrayList arrayList9 = (ArrayList) obj;
                ArrayList arrayList10 = (ArrayList) obj2;
                ArrayList arrayList11 = zhcVar.d;
                ArrayList arrayList12 = zhcVar.c;
                if (i3 == zhcVar.f) {
                    arrayList12.clear();
                    arrayList11.clear();
                    if (arrayList9 != null) {
                        arrayList12.addAll(arrayList9);
                        arrayList11.addAll(arrayList10);
                    }
                    zhcVar.f();
                    boolean isEmpty = arrayList12.isEmpty();
                    ca4 ca4Var = zhcVar.h.r;
                    if (isEmpty) {
                        ca4Var.setVisibility(0);
                        return;
                    } else {
                        ca4Var.setVisibility(8);
                        return;
                    }
                }
                return;
            case 17:
                vc0 vc0Var = (vc0) obj3;
                nd0 nd0Var = (nd0) obj;
                Runnable runnable = (Runnable) obj2;
                daa daaVar = (daa) vc0Var.f;
                try {
                    try {
                        daa daaVar2 = (daa) vc0Var.c;
                        Objects.requireNonNull(daaVar2);
                        daaVar.i(new xvc(daaVar2, r6));
                        NetworkInfo activeNetworkInfo = ((ConnectivityManager) ((Context) vc0Var.a).getSystemService("connectivity")).getActiveNetworkInfo();
                        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                            daaVar.i(new xg((Object) vc0Var, (Object) nd0Var, i3, (byte) 20));
                        } else {
                            vc0Var.a(nd0Var, i3);
                        }
                    } catch (b1c unused) {
                        ((b73) vc0Var.d).A(nd0Var, i3 + 1, false);
                    }
                    return;
                } finally {
                    runnable.run();
                }
            default:
                String str7 = (String) obj2;
                ((boolean[]) obj3)[0] = true;
                oxc.g().edit().putBoolean(oxc.d(i3, str7).concat("_accepted"), true).apply();
                oxc.h(i3, str7, ((TLRPC.User) obj).id);
                return;
        }
    }

    public /* synthetic */ qxa(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ qxa(Object obj, int i, String str, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.e = str;
        this.d = obj2;
    }

    public /* synthetic */ qxa(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ qxa(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }
}
