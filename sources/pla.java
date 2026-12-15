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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pla implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ pla(int i, Object obj, Object obj2, Object obj3, byte b) {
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
                    vla.b(i2, user, userFull, hv0Var);
                    return;
                }
            case 1:
                fma fmaVar = (fma) obj3;
                bma bmaVar = (bma) obj2;
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = fmaVar.c;
                boolean z = bmaVar != null;
                fmaVar.d = z;
                if (!z || i2 < 0 || i2 >= arrayList2.size()) {
                    fmaVar.i = arrayList;
                } else {
                    fmaVar.a++;
                    ((ema) arrayList2.get(i2)).c++;
                    fmaVar.g.edit().putInt(ps9.j(i2, "score"), ((ema) arrayList2.get(i2)).c).putInt("scoreall", fmaVar.a).apply();
                    fmaVar.i = null;
                }
                fmaVar.e.a(bmaVar);
                return;
            case 2:
                boa boaVar = (boa) obj3;
                TLObject tLObject = (TLObject) obj2;
                String str = (String) obj;
                HashMap hashMap = boaVar.w;
                if (i2 != boaVar.E) {
                    return;
                }
                boaVar.y = 0;
                if (tLObject instanceof TL_account.webPagePreview) {
                    TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) tLObject;
                    lj7.s1(boaVar.c).k4(webpagepreview.users, false);
                    lj7.s1(boaVar.c).d4(webpagepreview.chats, false);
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
                            boaVar.x = webPage;
                            boa.a(boaVar.a[0], webPage, str);
                            return;
                        }
                        if (webPage instanceof TLRPC.TL_webPagePending) {
                            boaVar.x = webPage;
                            return;
                        }
                        if (webPage instanceof TLRPC.TL_webPageEmpty) {
                            boaVar.x = null;
                            if (boaVar.b != 0) {
                                boaVar.b = (byte) 0;
                                aoa aoaVar = boaVar.I;
                                if (aoaVar != null) {
                                    ((tj3) aoaVar).f(0);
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
                dk.c0(i2, (TLRPC.TL_error) obj2, ((qsa) obj3).y1, (TLRPC.TL_messages_editMessage) obj, new Object[0]);
                return;
            case 4:
                ((qsa) obj3).R0((ab7) obj2, (View) obj, i2, false);
                return;
            case 5:
                ((qsa) obj3).F0(i2, (TL_stories.StoryItem) obj2, (String) obj);
                return;
            case 6:
                lra lraVar = (lra) obj3;
                ArrayList arrayList3 = (ArrayList) obj2;
                String str2 = (String) obj;
                qsa qsaVar = lraVar.w;
                if (lraVar.h != 0) {
                    if (i2 == lraVar.n) {
                        int b2 = lraVar.b();
                        lraVar.f = arrayList3;
                        lraVar.s--;
                        int b3 = lraVar.b();
                        if (lraVar.s == 0 || b3 != 0) {
                            qsaVar.E1(false);
                        }
                        int i3 = 0;
                        while (true) {
                            kra[] kraVarArr = qsaVar.n0;
                            if (i3 < kraVarArr.length) {
                                kra kraVar = kraVarArr[i3];
                                if (kraVar.F == lraVar.r) {
                                    if (lraVar.s == 0 && b3 == 0) {
                                        kraVar.w.d.setText(hi6.a0("NoResultFoundFor", null, 2131747812, str2));
                                        kraVarArr[i3].w.f.setVisibility(8);
                                        kraVarArr[i3].w.e(false, true);
                                    } else if (b2 == 0) {
                                        qsaVar.j(kraVar.h, 0, null);
                                    }
                                }
                                i3++;
                            } else {
                                lraVar.f();
                            }
                        }
                    }
                    lraVar.h = 0;
                    return;
                }
                return;
            case 7:
                int i4 = this.b;
                s4b s4bVar = new s4b((Context) obj3, i4, dlc.h(i4).e(), (yxb) obj2, null);
                s4bVar.j2((TL_stars.SavedStarGift) obj, null);
                s4bVar.show();
                return;
            case 8:
                idb idbVar = (idb) obj3;
                idbVar.m((Bitmap) obj2, this.b, idbVar.U, idbVar.V, (ui8) obj);
                return;
            case 9:
                ufb ufbVar = (ufb) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) obj;
                AbstractSet abstractSet = ufbVar.k;
                int i5 = ufbVar.f;
                AbstractSet abstractSet2 = ufbVar.l;
                ufbVar.A = -1;
                StringBuilder sb = new StringBuilder("StoriesList ");
                byte b4 = ufbVar.e;
                sb.append((int) b4);
                sb.append("{");
                long j = ufbVar.d;
                sb.append(j);
                sb.append("} loaded {");
                sb.append(bgb.k0(arrayList4));
                ps9.r("}", sb);
                ArrayList arrayList5 = ufbVar.g;
                arrayList5.clear();
                arrayList5.addAll(tL_stories_stories.pinned_to_top);
                int i6 = ufbVar.c;
                lj7.s1(i6).k4(tL_stories_stories.users, false);
                lj7.s1(i6).d4(tL_stories_stories.chats, false);
                zl7.a0(i6).q1(tL_stories_stories.users, tL_stories_stories.chats, true, true);
                ufbVar.u = false;
                ufbVar.s = tL_stories_stories.count;
                for (int i7 = 0; i7 < arrayList4.size(); i7++) {
                    ufbVar.t((ab7) arrayList4.get(i7), false);
                }
                boolean z2 = abstractSet2.size() >= ufbVar.s;
                ufbVar.r = z2;
                if (z2) {
                    Iterator it2 = abstractSet.iterator();
                    while (it2.hasNext()) {
                        Integer num = (Integer) it2.next();
                        int intValue = num.intValue();
                        if (!abstractSet2.contains(num)) {
                            it2.remove();
                            ufbVar.u(intValue, false);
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
                    int n = ufbVar.n();
                    Iterator it3 = abstractSet.iterator();
                    while (it3.hasNext()) {
                        Integer num3 = (Integer) it3.next();
                        int intValue3 = num3.intValue();
                        if (!abstractSet2.contains(num3) && intValue3 >= i2 && intValue3 <= n) {
                            it3.remove();
                            ufbVar.u(intValue3, false);
                        }
                    }
                }
                ufbVar.d(true);
                if (ufbVar.r) {
                    HashMap hashMap2 = ufb.B;
                    if (hashMap2 == null) {
                        hashMap2 = new HashMap();
                        ufb.B = hashMap2;
                    }
                    hashMap2.put(Integer.valueOf(Objects.hash(Integer.valueOf(i6), Integer.valueOf(b4), Long.valueOf(j), Integer.valueOf(i5))), Long.valueOf(System.currentTimeMillis()));
                } else {
                    ufbVar.w();
                }
                ufbVar.x();
                return;
            case 10:
                bpb bpbVar = (bpb) obj3;
                String[] strArr = (String[]) obj2;
                String str3 = (String) obj;
                HashSet hashSet = new HashSet();
                ArrayList arrayList7 = new ArrayList();
                int i9 = bpbVar.a;
                py6.d0(i9).W(strArr, str3, true, new yg(bpbVar, str3, this.b, hashSet, arrayList7), goa.E && dlc.h(i9).p());
                return;
            case 11:
                bpb bpbVar2 = (bpb) obj3;
                String str4 = (String) obj2;
                ArrayList arrayList8 = (ArrayList) obj;
                if (i2 == bpbVar2.L) {
                    bpbVar2.K = str4;
                    bpbVar2.J = (byte) 2;
                    arrayList8.remove(arrayList8.size() - 1);
                    if (arrayList8.isEmpty()) {
                        bpbVar2.y = true;
                        bpbVar2.f();
                        return;
                    }
                    bpbVar2.y = false;
                    bpbVar2.w = false;
                    bpbVar2.b();
                    iib iibVar = bpbVar2.d;
                    if (iibVar != null) {
                        iibVar.setVisibility(0);
                        bpbVar2.d.invalidate();
                    }
                    bpbVar2.x = arrayList8;
                    t82 t82Var = bpbVar2.f;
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
                ni7 ni7Var = (ni7) obj;
                if (i2 != cyb.om) {
                    c1Var.run();
                    return;
                } else {
                    cyb.cm = sparseIntArray;
                    ni7Var.run();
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
                h1c h1cVar = (h1c) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Drawable drawable = ((ug2) obj2).b;
                if (drawable instanceof xn7) {
                    xn7 xn7Var = (xn7) drawable;
                    xn7Var.v(i2, h1c.f(bitmap));
                    xn7Var.w(h1cVar.M);
                    h1cVar.invalidate();
                    return;
                }
                return;
            case 15:
                s3c s3cVar = (s3c) obj3;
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
                s3cVar.H.k.media = tL_messageMediaToDo;
                gw1Var.getSendMessagesHelper().s(s3cVar.H, null, null, null, null, null, null, null, false, false, null);
                gw1Var.Hd(false);
                s3cVar.b(false);
                return;
            case 16:
                i7c i7cVar = (i7c) obj3;
                ArrayList arrayList11 = (ArrayList) obj2;
                ArrayList arrayList12 = (ArrayList) obj;
                ArrayList arrayList13 = i7cVar.d;
                ArrayList arrayList14 = i7cVar.c;
                if (i2 == i7cVar.f) {
                    arrayList14.clear();
                    arrayList13.clear();
                    if (arrayList11 != null) {
                        arrayList14.addAll(arrayList11);
                        arrayList13.addAll(arrayList12);
                    }
                    i7cVar.f();
                    boolean isEmpty = arrayList14.isEmpty();
                    b64 b64Var = i7cVar.h.r;
                    if (isEmpty) {
                        b64Var.setVisibility(0);
                        return;
                    } else {
                        b64Var.setVisibility(8);
                        return;
                    }
                }
                return;
            default:
                kb0 kb0Var = (kb0) obj3;
                cc0 cc0Var = (cc0) obj2;
                Runnable runnable = (Runnable) obj;
                a1a a1aVar = (a1a) kb0Var.f;
                try {
                    try {
                        a1a a1aVar2 = (a1a) kb0Var.c;
                        Objects.requireNonNull(a1aVar2);
                        a1aVar.f(new tkc(a1aVar2, r5));
                        NetworkInfo activeNetworkInfo = ((ConnectivityManager) ((Context) kb0Var.a).getSystemService("connectivity")).getActiveNetworkInfo();
                        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                            a1aVar.f(new wf((Object) kb0Var, (Object) cc0Var, i2, (byte) 20));
                        } else {
                            kb0Var.a(cc0Var, i2);
                        }
                    } catch (sqb unused) {
                        ((lp3) kb0Var.d).C(cc0Var, i2 + 1, false);
                    }
                    return;
                } finally {
                    runnable.run();
                }
        }
    }

    public /* synthetic */ pla(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ pla(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ pla(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }
}
