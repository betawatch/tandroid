// default package

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Cells.f;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class sdb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ sdb(o6c o6cVar, ArrayList arrayList, jc jcVar) {
        this.a = (byte) 23;
        this.b = o6cVar;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ca8 ca8Var;
        m30 m30Var;
        db9 db9Var;
        byte b = this.a;
        byte b2 = 1;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                vdb vdbVar = (vdb) obj2;
                lj5 lj5Var = (lj5) obj;
                vdbVar.d.removeView(lj5Var);
                if (lj5Var == vdbVar.c) {
                    vdbVar.b = null;
                    vdbVar.invalidate();
                    vdbVar.b(false);
                    break;
                }
                break;
            case 1:
                yeb yebVar = (yeb) obj2;
                HashMap h0 = ((vi7) obj).h0();
                if (!h0.isEmpty()) {
                    gl.d3(new sdb(yebVar, h0, r1));
                    break;
                }
                break;
            case 2:
                yeb yebVar2 = (yeb) obj2;
                HashMap hashMap = (HashMap) obj;
                HashMap hashMap2 = yebVar2.F1;
                if (hashMap2 == null) {
                    hashMap2 = new HashMap();
                    yebVar2.F1 = hashMap2;
                }
                hashMap2.putAll(hashMap);
                break;
            case 3:
                o51 o51Var = (o51) obj2;
                Runnable runnable = (Runnable) obj;
                if (o51Var != null) {
                    o51Var.setLoading(false);
                }
                runnable.run();
                break;
            case 4:
                ugb ugbVar = (ugb) obj2;
                ugbVar.d(false);
                gl.r(ugbVar.h2);
                ugbVar.h2 = null;
                ugbVar.T1 = false;
                ((Runnable) obj).run();
                break;
            case 5:
                ((sdb) obj).run();
                ((ugb) obj2).p0();
                break;
            case 6:
                mhb mhbVar = (mhb) obj;
                nhb nhbVar = ((ehb) obj2).d;
                xa8 currentPeerView = nhbVar.o0.getCurrentPeerView();
                if (currentPeerView != null && (ca8Var = currentPeerView.S0) != null && (m30Var = nhbVar.G0) != null && ((mhb) m30Var.c) == mhbVar) {
                    ca8Var.invalidate();
                    break;
                }
                break;
            case 7:
                fg7.s1(((yjb) obj2).a.a).v5((TLRPC.EmojiStatus) obj, null);
                break;
            case 8:
                ((dl3) obj2).a((TLRPC.Chat) obj);
                break;
            case 9:
                btb btbVar = (btb) obj2;
                btbVar.b((File) obj, btbVar.i0);
                gl.d3(new en4(btbVar, b2));
                break;
            case 10:
                ThemeActivity themeActivity = (ThemeActivity) obj2;
                String str = (String) obj;
                ctb.w = str;
                if (str == null) {
                    ctb.w = String.format("(%.06f, %.06f)", Double.valueOf(ctb.x), Double.valueOf(ctb.y));
                }
                ctb.u1();
                tb9 tb9Var = themeActivity.b;
                if (tb9Var != null && (db9Var = (db9) tb9Var.L(themeActivity.Z)) != null) {
                    View view = db9Var.a;
                    if (view instanceof trb) {
                        ((trb) view).c(ve6.M0(2131753766, "AutoNightUpdateLocation"), ctb.w, false, false);
                        break;
                    }
                }
                break;
            case 11:
                ThemeActivity themeActivity2 = (ThemeActivity) obj2;
                View view2 = (View) obj;
                themeActivity2.getMessagesController().S4(true);
                if (view2 instanceof zpb) {
                    ((zpb) view2).setChecked(themeActivity2.getMessagesController().g5());
                    break;
                }
                break;
            case 12:
                svb svbVar = (svb) obj2;
                SharedPreferences sharedPreferences = (SharedPreferences) obj;
                if (svbVar.n == 3) {
                    sharedPreferences.edit().putBoolean("bganimationhint", true).commit();
                    svbVar.C0.c(svbVar.M0[0]);
                    break;
                }
                break;
            case 13:
                ((awb) obj2).a0((TLRPC.TL_theme) obj);
                break;
            case 14:
                ((awb) obj2).Z((String) obj);
                break;
            case 15:
                ((f) obj2).F1((btb) obj);
                break;
            case 16:
                lxb lxbVar = (lxb) obj2;
                Bitmap bitmap = (Bitmap) obj;
                if (lxbVar.k && !lxbVar.i) {
                    lxbVar.d.add(new kxb(lxbVar, bitmap));
                    lxbVar.k = false;
                    lxbVar.n.invalidate();
                    break;
                }
                break;
            case 17:
                gl.g((String) obj);
                ((oyb) obj2).b(true);
                break;
            case 18:
                gl.g(a87.h0(((TLRPC.TodoItem) obj).title, false));
                ((oyb) obj2).b(true);
                break;
            case 19:
                v3c v3cVar = (v3c) obj2;
                ArrayList arrayList = (ArrayList) obj;
                HashSet hashSet = new HashSet();
                for (int i = 0; i < arrayList.size(); i++) {
                    ui7 ui7Var = (ui7) arrayList.get(i);
                    long j = -ui7Var.a;
                    gl6 gl6Var = (gl6) v3cVar.b.f(j);
                    if (gl6Var != null) {
                        gl6Var.l(ui7Var.b);
                    }
                    ArrayList arrayList2 = (ArrayList) v3cVar.a.f(j);
                    if (arrayList2 != null) {
                        int i2 = 0;
                        while (true) {
                            if (i2 >= arrayList2.size()) {
                                break;
                            }
                            if ((v3cVar.getMessagesController().B2(ui7Var.a) ? bh3.n(((TLRPC.TL_forumTopic) arrayList2.get(i2)).from_id) : ((TLRPC.TL_forumTopic) arrayList2.get(i2)).id) == ui7Var.b) {
                                arrayList2.remove(i2);
                                v3cVar.getNotificationCenter().k(nr7.y1, Long.valueOf(-j), Long.valueOf(ui7Var.b));
                                hashSet.add(Long.valueOf(j));
                            } else {
                                i2++;
                            }
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    v3cVar.y(((Long) it.next()).longValue(), true);
                }
                break;
            case 20:
                Bundle bundle = new Bundle();
                w4c w4cVar = ((d4c) obj2).b;
                bundle.putLong("dialog_id", -w4cVar.a);
                bundle.putLong("topic_id", ((TLRPC.TL_forumTopic) obj).id);
                w4cVar.presentFragment(new rz8(bundle, null));
                break;
            case 21:
                s4c s4cVar = (s4c) obj2;
                String str2 = (String) obj;
                ArrayList arrayList3 = s4cVar.f0;
                w4c w4cVar2 = s4cVar.w0;
                String lowerCase = str2.trim().toLowerCase();
                ArrayList arrayList4 = new ArrayList();
                int i3 = 0;
                while (true) {
                    ArrayList arrayList5 = w4cVar2.b;
                    if (i3 >= arrayList5.size()) {
                        arrayList3.clear();
                        arrayList3.addAll(arrayList4);
                        s4cVar.N();
                        if (!arrayList3.isEmpty()) {
                            s4cVar.o0 = false;
                            s4cVar.r0.b(0);
                        }
                        s4cVar.L(str2);
                        break;
                    } else {
                        if (((o4c) arrayList5.get(i3)).c != null && ((o4c) arrayList5.get(i3)).c.title.toLowerCase().contains(lowerCase)) {
                            arrayList4.add(((o4c) arrayList5.get(i3)).c);
                            ((o4c) arrayList5.get(i3)).c.searchQuery = lowerCase;
                        }
                        i3++;
                    }
                }
                break;
            case 22:
                c5c c5cVar = ((y4c) obj2).b.a;
                c5cVar.e.remove(Integer.valueOf(((TLRPC.TL_forumTopic) obj).id));
                c5cVar.Z();
                break;
            case 23:
                o6c o6cVar = (o6c) obj2;
                fg7.s1(o6cVar.e).h4.d((ArrayList) obj, -o6cVar.f);
                break;
            case 24:
                fg7.s1(((o6c) obj2).e).e3(0, ((TLRPC.Updates) obj).chats.get(0).id, true);
                break;
            case 25:
                sc2 sc2Var = (sc2) obj2;
                TLRPC.TL_messages_transcribedAudio tL_messages_transcribedAudio = (TLRPC.TL_messages_transcribedAudio) obj;
                if (sc2Var != null) {
                    sc2Var.Y(tL_messages_transcribedAudio.trial_remains_num > 0 ? (byte) 1 : (byte) 2);
                    break;
                }
                break;
            case 26:
                nr7 nr7Var = (nr7) obj2;
                u7c u7cVar = (u7c) obj;
                nr7Var.n(u7cVar, nr7.Y1);
                nr7Var.n(u7cVar, nr7.Z1);
                break;
            case 27:
                u8c u8cVar = (u8c) obj2;
                TLObject tLObject = (TLObject) obj;
                ro9 ro9Var = u8cVar.o1;
                u8cVar.h1 = null;
                if (tLObject instanceof TLRPC.TL_messages_translatedRichMessage) {
                    TLRPC.TL_messages_translatedRichMessage tL_messages_translatedRichMessage = (TLRPC.TL_messages_translatedRichMessage) tLObject;
                    if (!tL_messages_translatedRichMessage.result.isEmpty() && tL_messages_translatedRichMessage.result.get(0) != null) {
                        u8cVar.K1 = false;
                        TL_iv.RichMessage richMessage = tL_messages_translatedRichMessage.result.get(0);
                        if (ro9Var != null) {
                            ro9Var.set(richMessage);
                            u8cVar.D1.D(ro9Var);
                            break;
                        }
                    }
                }
                if (u8cVar.K1) {
                    u8cVar.dismiss();
                    nr7.e().k(nr7.S4, 1, ve6.M0(2131743593, null));
                    break;
                } else {
                    nsb.y(null, 2131743593, new p31((FrameLayout) u8cVar.b, u8cVar.H0), null);
                    p8c p8cVar = u8cVar.s1.e;
                    String str3 = u8cVar.r1;
                    u8cVar.q1 = str3;
                    p8cVar.setText(u8c.E0(str3, null, null));
                    break;
                }
                break;
            case 28:
                ns1 ns1Var = (ns1) obj2;
                ((m8) obj).d(true);
                i9c.a(ns1Var.getContext(), ns1Var.d);
                break;
            default:
                ((dac) obj).J(((ns1) obj2).b, false, false);
                break;
        }
    }

    public /* synthetic */ sdb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
