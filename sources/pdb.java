// default package

import android.content.ClipboardManager;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final /* synthetic */ class pdb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ pdb(q6c q6cVar, ArrayList arrayList, jc jcVar) {
        this.a = (byte) 24;
        this.b = q6cVar;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        da8 da8Var;
        m30 m30Var;
        eb9 eb9Var;
        byte b = this.a;
        byte b2 = 3;
        boolean z = false;
        byte b3 = 1;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                tdb tdbVar = (tdb) obj2;
                TextView textView = (TextView) obj;
                ClipboardManager clipboardManager = (ClipboardManager) tdbVar.getContext().getSystemService("clipboard");
                gv3 gv3Var = tdbVar.P1.d;
                if ((TextUtils.isEmpty(gv3Var.getText()) || TextUtils.equals(gv3Var.getText(), "https://") || TextUtils.isEmpty(gv3Var.getText().toString())) && clipboardManager != null && clipboardManager.hasPrimaryClip()) {
                    z = true;
                }
                zo8.t(textView.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.7f).scaleY(z ? 1.0f : 0.7f), q53.h, 300L);
                break;
            case 1:
                wdb wdbVar = (wdb) obj2;
                kj5 kj5Var = (kj5) obj;
                wdbVar.d.removeView(kj5Var);
                if (kj5Var == wdbVar.c) {
                    wdbVar.b = null;
                    wdbVar.invalidate();
                    wdbVar.b(false);
                    break;
                }
                break;
            case 2:
                zeb zebVar = (zeb) obj2;
                HashMap h0 = ((vi7) obj).h0();
                if (!h0.isEmpty()) {
                    gl.d3(new pdb(zebVar, h0, b2));
                    break;
                }
                break;
            case 3:
                zeb zebVar2 = (zeb) obj2;
                HashMap hashMap = (HashMap) obj;
                HashMap hashMap2 = zebVar2.F1;
                if (hashMap2 == null) {
                    hashMap2 = new HashMap();
                    zebVar2.F1 = hashMap2;
                }
                hashMap2.putAll(hashMap);
                break;
            case 4:
                o51 o51Var = (o51) obj2;
                Runnable runnable = (Runnable) obj;
                if (o51Var != null) {
                    o51Var.setLoading(false);
                }
                runnable.run();
                break;
            case 5:
                vgb vgbVar = (vgb) obj2;
                vgbVar.d(false);
                gl.r(vgbVar.h2);
                vgbVar.h2 = null;
                vgbVar.T1 = false;
                ((Runnable) obj).run();
                break;
            case 6:
                ((pdb) obj).run();
                ((vgb) obj2).p0();
                break;
            case 7:
                nhb nhbVar = (nhb) obj;
                ohb ohbVar = ((fhb) obj2).d;
                ya8 currentPeerView = ohbVar.o0.getCurrentPeerView();
                if (currentPeerView != null && (da8Var = currentPeerView.S0) != null && (m30Var = ohbVar.G0) != null && ((nhb) m30Var.c) == nhbVar) {
                    da8Var.invalidate();
                    break;
                }
                break;
            case 8:
                fg7.s1(((zjb) obj2).a.a).v5((TLRPC.EmojiStatus) obj, null);
                break;
            case 9:
                ((dl3) obj2).a((TLRPC.Chat) obj);
                break;
            case 10:
                dtb dtbVar = (dtb) obj2;
                dtbVar.b((File) obj, dtbVar.i0);
                gl.d3(new dn4(dtbVar, b3));
                break;
            case 11:
                ThemeActivity themeActivity = (ThemeActivity) obj2;
                String str = (String) obj;
                etb.w = str;
                if (str == null) {
                    etb.w = String.format("(%.06f, %.06f)", Double.valueOf(etb.x), Double.valueOf(etb.y));
                }
                etb.u1();
                ub9 ub9Var = themeActivity.b;
                if (ub9Var != null && (eb9Var = (eb9) ub9Var.L(themeActivity.Z)) != null) {
                    View view = eb9Var.a;
                    if (view instanceof vrb) {
                        ((vrb) view).c(ue6.M0(2131753766, "AutoNightUpdateLocation"), etb.w, false, false);
                        break;
                    }
                }
                break;
            case 12:
                ThemeActivity themeActivity2 = (ThemeActivity) obj2;
                View view2 = (View) obj;
                themeActivity2.getMessagesController().S4(true);
                if (view2 instanceof bqb) {
                    ((bqb) view2).setChecked(themeActivity2.getMessagesController().g5());
                    break;
                }
                break;
            case 13:
                uvb uvbVar = (uvb) obj2;
                SharedPreferences sharedPreferences = (SharedPreferences) obj;
                if (uvbVar.n == 3) {
                    sharedPreferences.edit().putBoolean("bganimationhint", true).commit();
                    uvbVar.C0.c(uvbVar.M0[0]);
                    break;
                }
                break;
            case 14:
                ((cwb) obj2).b0((TLRPC.TL_theme) obj);
                break;
            case 15:
                ((cwb) obj2).a0((String) obj);
                break;
            case 16:
                ((f) obj2).F1((dtb) obj);
                break;
            case 17:
                nxb nxbVar = (nxb) obj2;
                Bitmap bitmap = (Bitmap) obj;
                if (nxbVar.k && !nxbVar.i) {
                    nxbVar.d.add(new mxb(nxbVar, bitmap));
                    nxbVar.k = false;
                    nxbVar.n.invalidate();
                    break;
                }
                break;
            case 18:
                gl.g((String) obj);
                ((qyb) obj2).b(true);
                break;
            case 19:
                gl.g(z77.h0(((TLRPC.TodoItem) obj).title, false));
                ((qyb) obj2).b(true);
                break;
            case 20:
                x3c x3cVar = (x3c) obj2;
                ArrayList arrayList = (ArrayList) obj;
                HashSet hashSet = new HashSet();
                for (int i = 0; i < arrayList.size(); i++) {
                    ui7 ui7Var = (ui7) arrayList.get(i);
                    long j = -ui7Var.a;
                    fl6 fl6Var = (fl6) x3cVar.b.f(j);
                    if (fl6Var != null) {
                        fl6Var.l(ui7Var.b);
                    }
                    ArrayList arrayList2 = (ArrayList) x3cVar.a.f(j);
                    if (arrayList2 != null) {
                        int i2 = 0;
                        while (true) {
                            if (i2 >= arrayList2.size()) {
                                break;
                            }
                            if ((x3cVar.getMessagesController().B2(ui7Var.a) ? bh3.n(((TLRPC.TL_forumTopic) arrayList2.get(i2)).from_id) : ((TLRPC.TL_forumTopic) arrayList2.get(i2)).id) == ui7Var.b) {
                                arrayList2.remove(i2);
                                x3cVar.getNotificationCenter().k(or7.y1, Long.valueOf(-j), Long.valueOf(ui7Var.b));
                                hashSet.add(Long.valueOf(j));
                            } else {
                                i2++;
                            }
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    x3cVar.y(((Long) it.next()).longValue(), true);
                }
                break;
            case 21:
                Bundle bundle = new Bundle();
                y4c y4cVar = ((f4c) obj2).b;
                bundle.putLong("dialog_id", -y4cVar.a);
                bundle.putLong("topic_id", ((TLRPC.TL_forumTopic) obj).id);
                y4cVar.presentFragment(new sz8(bundle, null));
                break;
            case 22:
                u4c u4cVar = (u4c) obj2;
                String str2 = (String) obj;
                ArrayList arrayList3 = u4cVar.f0;
                y4c y4cVar2 = u4cVar.w0;
                String lowerCase = str2.trim().toLowerCase();
                ArrayList arrayList4 = new ArrayList();
                int i3 = 0;
                while (true) {
                    ArrayList arrayList5 = y4cVar2.b;
                    if (i3 >= arrayList5.size()) {
                        arrayList3.clear();
                        arrayList3.addAll(arrayList4);
                        u4cVar.N();
                        if (!arrayList3.isEmpty()) {
                            u4cVar.o0 = false;
                            u4cVar.r0.b(0);
                        }
                        u4cVar.L(str2);
                        break;
                    } else {
                        if (((q4c) arrayList5.get(i3)).c != null && ((q4c) arrayList5.get(i3)).c.title.toLowerCase().contains(lowerCase)) {
                            arrayList4.add(((q4c) arrayList5.get(i3)).c);
                            ((q4c) arrayList5.get(i3)).c.searchQuery = lowerCase;
                        }
                        i3++;
                    }
                }
                break;
            case 23:
                e5c e5cVar = ((a5c) obj2).b.a;
                e5cVar.e.remove(Integer.valueOf(((TLRPC.TL_forumTopic) obj).id));
                e5cVar.a0();
                break;
            case 24:
                q6c q6cVar = (q6c) obj2;
                fg7.s1(q6cVar.e).h4.d((ArrayList) obj, -q6cVar.f);
                break;
            case 25:
                fg7.s1(((q6c) obj2).e).e3(0, ((TLRPC.Updates) obj).chats.get(0).id, true);
                break;
            case 26:
                sc2 sc2Var = (sc2) obj2;
                TLRPC.TL_messages_transcribedAudio tL_messages_transcribedAudio = (TLRPC.TL_messages_transcribedAudio) obj;
                if (sc2Var != null) {
                    sc2Var.Y(tL_messages_transcribedAudio.trial_remains_num > 0 ? 1 : 2);
                    break;
                }
                break;
            case 27:
                or7 or7Var = (or7) obj2;
                w7c w7cVar = (w7c) obj;
                or7Var.n(w7cVar, or7.Y1);
                or7Var.n(w7cVar, or7.Z1);
                break;
            case 28:
                w8c w8cVar = (w8c) obj2;
                TLObject tLObject = (TLObject) obj;
                to9 to9Var = w8cVar.o1;
                w8cVar.h1 = null;
                if (tLObject instanceof TLRPC.TL_messages_translatedRichMessage) {
                    TLRPC.TL_messages_translatedRichMessage tL_messages_translatedRichMessage = (TLRPC.TL_messages_translatedRichMessage) tLObject;
                    if (!tL_messages_translatedRichMessage.result.isEmpty() && tL_messages_translatedRichMessage.result.get(0) != null) {
                        w8cVar.K1 = false;
                        TL_iv.RichMessage richMessage = tL_messages_translatedRichMessage.result.get(0);
                        if (to9Var != null) {
                            to9Var.set(richMessage);
                            w8cVar.D1.D(to9Var);
                            break;
                        }
                    }
                }
                if (w8cVar.K1) {
                    w8cVar.dismiss();
                    or7.e().k(or7.S4, 1, ue6.M0(2131743588, null));
                    break;
                } else {
                    psb.y(null, 2131743588, new p31((FrameLayout) w8cVar.b, w8cVar.H0), null);
                    r8c r8cVar = w8cVar.s1.e;
                    String str3 = w8cVar.r1;
                    w8cVar.q1 = str3;
                    r8cVar.setText(w8c.E0(str3, null, null));
                    break;
                }
                break;
            default:
                ns1 ns1Var = (ns1) obj2;
                ((m8) obj).d(true);
                l9c.a(ns1Var.getContext(), ns1Var.d);
                break;
        }
    }

    public /* synthetic */ pdb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
