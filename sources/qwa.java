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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class qwa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ qwa(int i, Object obj, Object obj2, Object obj3, byte b) {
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
                swa swaVar = (swa) obj3;
                TLObject tLObject = (TLObject) obj;
                String str = (String) obj2;
                HashMap hashMap = swaVar.w;
                if (i3 != swaVar.H) {
                    return;
                }
                swaVar.y = 0;
                if (tLObject instanceof TL_account.webPagePreview) {
                    TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) tLObject;
                    cq7.w1(swaVar.c).p4(webpagepreview.users, false);
                    cq7.w1(swaVar.c).i4(webpagepreview.chats, false);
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
                            swaVar.x = webPage;
                            swa.a(swaVar.a[0], webPage, str);
                            return;
                        }
                        if (webPage instanceof TLRPC.TL_webPagePending) {
                            swaVar.x = webPage;
                            return;
                        }
                        if (webPage instanceof TLRPC.TL_webPageEmpty) {
                            swaVar.x = null;
                            if (swaVar.b != 0) {
                                swaVar.b = (byte) 0;
                                rwa rwaVar = swaVar.L;
                                if (rwaVar != null) {
                                    ((kn3) rwaVar).g(0);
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
                el.c0(i3, (TLRPC.TL_error) obj, ((a1b) obj3).k1, (TLMethod_messages_editMessage) obj2, new Object[0]);
                return;
            case 2:
                ((a1b) obj3).T0((qh7) obj, (View) obj2, i3, false);
                return;
            case 3:
                ((a1b) obj3).H0(i3, (TL_stories.StoryItem) obj, (String) obj2);
                return;
            case 4:
                xza xzaVar = (xza) obj3;
                ArrayList arrayList = (ArrayList) obj;
                String str2 = (String) obj2;
                a1b a1bVar = xzaVar.w;
                if (xzaVar.h != 0) {
                    if (i3 == xzaVar.n) {
                        int b2 = xzaVar.b();
                        xzaVar.f = arrayList;
                        xzaVar.s--;
                        int b3 = xzaVar.b();
                        if (xzaVar.s == 0 || b3 != 0) {
                            a1bVar.D1(false);
                        }
                        int i4 = 0;
                        while (true) {
                            wza[] wzaVarArr = a1bVar.b0;
                            if (i4 < wzaVarArr.length) {
                                wza wzaVar = wzaVarArr[i4];
                                if (wzaVar.y == xzaVar.r) {
                                    if (xzaVar.s == 0 && b3 == 0) {
                                        wzaVar.r.d.setText(uo6.a0("NoResultFoundFor", null, 2131747735, str2));
                                        wzaVarArr[i4].r.f.setVisibility(8);
                                        wzaVarArr[i4].r.e(false, true);
                                    } else if (b2 == 0) {
                                        a1bVar.j(wzaVar.h, 0, null);
                                    }
                                }
                                i4++;
                            } else {
                                xzaVar.f();
                            }
                        }
                    }
                    xzaVar.h = 0;
                    return;
                }
                return;
            case 5:
                k3b k3bVar = (k3b) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                String str3 = (String) obj2;
                String str4 = k3bVar.U;
                k3bVar.d = i3 > 0 ? i3 : -1;
                k3bVar.f.clear();
                k3bVar.h = k3bVar.getConnectionsManager().getCurrentTime();
                k3bVar.S = "ok";
                k3bVar.X = null;
                k3bVar.V = true;
                k3bVar.b(updates, "bind");
                k3bVar.V = false;
                k3bVar.D();
                k3bVar.i(str3, str4);
                return;
            case 6:
                int i5 = this.b;
                ndb ndbVar = new ndb((Context) obj3, i5, yuc.h(i5).e(), (z6c) obj, null);
                ndbVar.n2((TL_stars.SavedStarGift) obj2, null);
                ndbVar.show();
                return;
            case 7:
                cmb cmbVar = (cmb) obj3;
                cmbVar.m((Bitmap) obj, this.b, cmbVar.a0, cmbVar.b0, (bq8) obj2);
                return;
            case 8:
                nob nobVar = (nob) obj3;
                ArrayList arrayList2 = (ArrayList) obj;
                TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) obj2;
                AbstractSet abstractSet = nobVar.k;
                int i6 = nobVar.f;
                AbstractSet abstractSet2 = nobVar.l;
                nobVar.A = -1;
                StringBuilder sb = new StringBuilder("StoriesList ");
                byte b4 = nobVar.e;
                sb.append((int) b4);
                sb.append("{");
                long j = nobVar.d;
                sb.append(j);
                sb.append("} loaded {");
                sb.append(uob.k0(arrayList2));
                hd9.r("}", sb);
                ArrayList arrayList3 = nobVar.g;
                arrayList3.clear();
                arrayList3.addAll(tL_stories_stories.pinned_to_top);
                int i7 = nobVar.c;
                cq7.w1(i7).p4(tL_stories_stories.users, false);
                cq7.w1(i7).i4(tL_stories_stories.chats, false);
                qs7.a0(i7).q1(tL_stories_stories.users, tL_stories_stories.chats, true, true);
                nobVar.u = false;
                nobVar.s = tL_stories_stories.count;
                for (int i8 = 0; i8 < arrayList2.size(); i8++) {
                    nobVar.t((qh7) arrayList2.get(i8), false);
                }
                boolean z = abstractSet2.size() >= nobVar.s;
                nobVar.r = z;
                if (z) {
                    Iterator it2 = abstractSet.iterator();
                    while (it2.hasNext()) {
                        Integer num = (Integer) it2.next();
                        int intValue = num.intValue();
                        if (!abstractSet2.contains(num)) {
                            it2.remove();
                            nobVar.u(intValue, false);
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
                    int n = nobVar.n();
                    Iterator it3 = abstractSet.iterator();
                    while (it3.hasNext()) {
                        Integer num3 = (Integer) it3.next();
                        int intValue3 = num3.intValue();
                        if (!abstractSet2.contains(num3) && intValue3 >= i3 && intValue3 <= n) {
                            it3.remove();
                            nobVar.u(intValue3, false);
                        }
                    }
                }
                nobVar.d(true);
                if (nobVar.r) {
                    HashMap hashMap2 = nob.B;
                    if (hashMap2 == null) {
                        hashMap2 = new HashMap();
                        nob.B = hashMap2;
                    }
                    hashMap2.put(Integer.valueOf(Objects.hash(Integer.valueOf(i7), Integer.valueOf(b4), Long.valueOf(j), Integer.valueOf(i6))), Long.valueOf(System.currentTimeMillis()));
                } else {
                    nobVar.w();
                }
                nobVar.x();
                return;
            case 9:
                ((rqb) obj3).k(i3, (kqb) obj, (z63) obj2, null);
                return;
            case 10:
                cyb cybVar = (cyb) obj3;
                String[] strArr = (String[]) obj;
                String str5 = (String) obj2;
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                int i10 = cybVar.a;
                i57.e0(i10).X(strArr, str5, true, new zh(cybVar, str5, this.b, hashSet, arrayList5), xwa.D && yuc.h(i10).p());
                return;
            case 11:
                cyb cybVar2 = (cyb) obj3;
                String str6 = (String) obj2;
                ArrayList arrayList6 = (ArrayList) obj;
                if (i3 == cybVar2.O) {
                    cybVar2.N = str6;
                    cybVar2.M = (byte) 2;
                    arrayList6.remove(arrayList6.size() - 1);
                    if (arrayList6.isEmpty()) {
                        cybVar2.y = true;
                        cybVar2.f();
                        return;
                    }
                    cybVar2.y = false;
                    cybVar2.w = false;
                    cybVar2.b();
                    irb irbVar = cybVar2.d;
                    if (irbVar != null) {
                        irbVar.setVisibility(0);
                        cybVar2.d.invalidate();
                    }
                    cybVar2.x = arrayList6;
                    ra2 ra2Var = cybVar2.f;
                    if (ra2Var != null) {
                        ra2Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 12:
                b1 b1Var = (b1) obj3;
                SparseIntArray sparseIntArray = (SparseIntArray) obj;
                fp7 fp7Var = (fp7) obj2;
                if (i3 != d7c.om) {
                    b1Var.run();
                    return;
                } else {
                    d7c.cm = sparseIntArray;
                    fp7Var.run();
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
                jac jacVar = (jac) obj3;
                Bitmap bitmap = (Bitmap) obj2;
                Drawable drawable = ((zi2) obj).b;
                if (drawable instanceof pu7) {
                    pu7 pu7Var = (pu7) drawable;
                    pu7Var.v(i3, jac.f(bitmap));
                    pu7Var.w(jacVar.P);
                    jacVar.invalidate();
                    return;
                }
                return;
            case 15:
                adc adcVar = (adc) obj3;
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) obj;
                wx1 wx1Var = (wx1) obj2;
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
                adcVar.K.k.media = tL_messageMediaToDo;
                wx1Var.getSendMessagesHelper().s(adcVar.K, null, null, null, null, null, null, null, false, false, null);
                wx1Var.Vd(false);
                adcVar.b(false);
                return;
            case 16:
                pgc pgcVar = (pgc) obj3;
                ArrayList arrayList9 = (ArrayList) obj;
                ArrayList arrayList10 = (ArrayList) obj2;
                ArrayList arrayList11 = pgcVar.d;
                ArrayList arrayList12 = pgcVar.c;
                if (i3 == pgcVar.f) {
                    arrayList12.clear();
                    arrayList11.clear();
                    if (arrayList9 != null) {
                        arrayList12.addAll(arrayList9);
                        arrayList11.addAll(arrayList10);
                    }
                    pgcVar.f();
                    boolean isEmpty = arrayList12.isEmpty();
                    aa4 aa4Var = pgcVar.h.r;
                    if (isEmpty) {
                        aa4Var.setVisibility(0);
                        return;
                    } else {
                        aa4Var.setVisibility(8);
                        return;
                    }
                }
                return;
            case 17:
                vc0 vc0Var = (vc0) obj3;
                nd0 nd0Var = (nd0) obj;
                Runnable runnable = (Runnable) obj2;
                d9a d9aVar = (d9a) vc0Var.f;
                try {
                    try {
                        d9a d9aVar2 = (d9a) vc0Var.c;
                        Objects.requireNonNull(d9aVar2);
                        d9aVar.i(new ouc(d9aVar2, r6));
                        NetworkInfo activeNetworkInfo = ((ConnectivityManager) ((Context) vc0Var.a).getSystemService("connectivity")).getActiveNetworkInfo();
                        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                            d9aVar.i(new xg((Object) vc0Var, (Object) nd0Var, i3, (byte) 20));
                        } else {
                            vc0Var.a(nd0Var, i3);
                        }
                    } catch (uzb unused) {
                        ((z63) vc0Var.d).A(nd0Var, i3 + 1, false);
                    }
                    return;
                } finally {
                    runnable.run();
                }
            default:
                String str7 = (String) obj2;
                ((boolean[]) obj3)[0] = true;
                gwc.g().edit().putBoolean(gwc.d(i3, str7).concat("_accepted"), true).apply();
                gwc.h(i3, str7, ((TLRPC.User) obj).id);
                return;
        }
    }

    public /* synthetic */ qwa(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ qwa(Object obj, int i, String str, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.e = str;
        this.d = obj2;
    }

    public /* synthetic */ qwa(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ qwa(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }
}
