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
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pbb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ pbb(c4c c4cVar, ArrayList arrayList, jc jcVar) {
        this.a = (byte) 22;
        this.b = c4cVar;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s78 s78Var;
        c30 c30Var;
        v89 v89Var;
        byte b = this.a;
        byte b2 = 1;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ocb ocbVar = (ocb) obj2;
                HashMap h0 = ((rg7) obj).h0();
                if (!h0.isEmpty()) {
                    gl.d3(new pbb(ocbVar, h0, b2));
                    break;
                }
                break;
            case 1:
                ocb ocbVar2 = (ocb) obj2;
                HashMap hashMap = (HashMap) obj;
                HashMap hashMap2 = ocbVar2.J1;
                if (hashMap2 == null) {
                    hashMap2 = new HashMap();
                    ocbVar2.J1 = hashMap2;
                }
                hashMap2.putAll(hashMap);
                break;
            case 2:
                d51 d51Var = (d51) obj2;
                Runnable runnable = (Runnable) obj;
                if (d51Var != null) {
                    d51Var.setLoading(false);
                }
                runnable.run();
                break;
            case 3:
                jeb jebVar = (jeb) obj2;
                jebVar.d(false);
                gl.r(jebVar.h2);
                jebVar.h2 = null;
                jebVar.T1 = false;
                ((Runnable) obj).run();
                break;
            case 4:
                ((pbb) obj).run();
                ((jeb) obj2).p0();
                break;
            case 5:
                bfb bfbVar = (bfb) obj;
                cfb cfbVar = ((teb) obj2).d;
                m88 currentPeerView = cfbVar.o0.getCurrentPeerView();
                if (currentPeerView != null && (s78Var = currentPeerView.M0) != null && (c30Var = cfbVar.G0) != null && ((bfb) c30Var.c) == bfbVar) {
                    s78Var.invalidate();
                    break;
                }
                break;
            case 6:
                ce7.s1(((mhb) obj2).a.a).v5((TLRPC.EmojiStatus) obj, null);
                break;
            case 7:
                ((ik3) obj2).a((TLRPC.Chat) obj);
                break;
            case 8:
                oqb oqbVar = (oqb) obj2;
                oqbVar.b((File) obj, oqbVar.i0);
                gl.d3(new bm4(oqbVar, b2));
                break;
            case 9:
                ThemeActivity themeActivity = (ThemeActivity) obj2;
                String str = (String) obj;
                pqb.w = str;
                if (str == null) {
                    pqb.w = String.format("(%.06f, %.06f)", Double.valueOf(pqb.x), Double.valueOf(pqb.y));
                }
                pqb.u1();
                l99 l99Var = themeActivity.b;
                if (l99Var != null && (v89Var = (v89) l99Var.L(themeActivity.Z)) != null) {
                    View view = v89Var.a;
                    if (view instanceof gpb) {
                        ((gpb) view).c(sc6.M0(2131753766, "AutoNightUpdateLocation"), pqb.w, false, false);
                        break;
                    }
                }
                break;
            case 10:
                ThemeActivity themeActivity2 = (ThemeActivity) obj2;
                View view2 = (View) obj;
                themeActivity2.getMessagesController().S4(true);
                if (view2 instanceof lnb) {
                    ((lnb) view2).setChecked(themeActivity2.getMessagesController().g5());
                    break;
                }
                break;
            case 11:
                ftb ftbVar = (ftb) obj2;
                SharedPreferences sharedPreferences = (SharedPreferences) obj;
                if (ftbVar.n == 3) {
                    sharedPreferences.edit().putBoolean("bganimationhint", true).commit();
                    ftbVar.C0.c(ftbVar.M0[0]);
                    break;
                }
                break;
            case 12:
                ((ntb) obj2).Z((TLRPC.TL_theme) obj);
                break;
            case 13:
                ((ntb) obj2).Y((String) obj);
                break;
            case 14:
                ((f) obj2).C1((oqb) obj);
                break;
            case 15:
                yub yubVar = (yub) obj2;
                Bitmap bitmap = (Bitmap) obj;
                if (yubVar.k && !yubVar.i) {
                    yubVar.d.add(new xub(yubVar, bitmap));
                    yubVar.k = false;
                    yubVar.n.invalidate();
                    break;
                }
                break;
            case 16:
                gl.g((String) obj);
                ((bwb) obj2).b(true);
                break;
            case 17:
                gl.g(y57.h0(((TLRPC.TodoItem) obj).title, false));
                ((bwb) obj2).b(true);
                break;
            case 18:
                h1c h1cVar = (h1c) obj2;
                ArrayList arrayList = (ArrayList) obj;
                HashSet hashSet = new HashSet();
                for (int i = 0; i < arrayList.size(); i++) {
                    qg7 qg7Var = (qg7) arrayList.get(i);
                    long j = -qg7Var.a;
                    ej6 ej6Var = (ej6) h1cVar.b.f(j);
                    if (ej6Var != null) {
                        ej6Var.l(qg7Var.b);
                    }
                    ArrayList arrayList2 = (ArrayList) h1cVar.a.f(j);
                    if (arrayList2 != null) {
                        int i2 = 0;
                        while (true) {
                            if (i2 >= arrayList2.size()) {
                                break;
                            }
                            if ((h1cVar.getMessagesController().B2(qg7Var.a) ? fg3.n(((TLRPC.TL_forumTopic) arrayList2.get(i2)).from_id) : ((TLRPC.TL_forumTopic) arrayList2.get(i2)).id) == qg7Var.b) {
                                arrayList2.remove(i2);
                                h1cVar.getNotificationCenter().k(ep7.y1, Long.valueOf(-j), Long.valueOf(qg7Var.b));
                                hashSet.add(Long.valueOf(j));
                            } else {
                                i2++;
                            }
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    h1cVar.y(((Long) it.next()).longValue(), true);
                }
                break;
            case 19:
                Bundle bundle = new Bundle();
                k2c k2cVar = ((q1c) obj2).b;
                bundle.putLong("dialog_id", -k2cVar.a);
                bundle.putLong("topic_id", ((TLRPC.TL_forumTopic) obj).id);
                k2cVar.presentFragment(new fx8(bundle, null));
                break;
            case 20:
                f2c f2cVar = (f2c) obj2;
                String str2 = (String) obj;
                ArrayList arrayList3 = f2cVar.f0;
                k2c k2cVar2 = f2cVar.w0;
                String lowerCase = str2.trim().toLowerCase();
                ArrayList arrayList4 = new ArrayList();
                int i3 = 0;
                while (true) {
                    ArrayList arrayList5 = k2cVar2.b;
                    if (i3 >= arrayList5.size()) {
                        arrayList3.clear();
                        arrayList3.addAll(arrayList4);
                        f2cVar.O();
                        if (!arrayList3.isEmpty()) {
                            f2cVar.o0 = false;
                            f2cVar.r0.b(0);
                        }
                        f2cVar.M(str2);
                        break;
                    } else {
                        if (((b2c) arrayList5.get(i3)).c != null && ((b2c) arrayList5.get(i3)).c.title.toLowerCase().contains(lowerCase)) {
                            arrayList4.add(((b2c) arrayList5.get(i3)).c);
                            ((b2c) arrayList5.get(i3)).c.searchQuery = lowerCase;
                        }
                        i3++;
                    }
                }
                break;
            case 21:
                q2c q2cVar = ((m2c) obj2).b.a;
                q2cVar.e.remove(Integer.valueOf(((TLRPC.TL_forumTopic) obj).id));
                q2cVar.Y();
                break;
            case 22:
                c4c c4cVar = (c4c) obj2;
                ce7.s1(c4cVar.e).h4.d((ArrayList) obj, -c4cVar.f);
                break;
            case 23:
                ce7.s1(((c4c) obj2).e).e3(0, ((TLRPC.Updates) obj).chats.get(0).id, true);
                break;
            case 24:
                yb2 yb2Var = (yb2) obj2;
                TLRPC.TL_messages_transcribedAudio tL_messages_transcribedAudio = (TLRPC.TL_messages_transcribedAudio) obj;
                if (yb2Var != null) {
                    yb2Var.Y(tL_messages_transcribedAudio.trial_remains_num > 0 ? 1 : 2);
                    break;
                }
                break;
            case 25:
                ep7 ep7Var = (ep7) obj2;
                i5c i5cVar = (i5c) obj;
                ep7Var.n(i5cVar, ep7.Y1);
                ep7Var.n(i5cVar, ep7.Z1);
                break;
            case 26:
                i6c i6cVar = (i6c) obj2;
                TLObject tLObject = (TLObject) obj;
                hm9 hm9Var = i6cVar.s1;
                i6cVar.l1 = null;
                if (tLObject instanceof TLRPC.TL_messages_translatedRichMessage) {
                    TLRPC.TL_messages_translatedRichMessage tL_messages_translatedRichMessage = (TLRPC.TL_messages_translatedRichMessage) tLObject;
                    if (!tL_messages_translatedRichMessage.result.isEmpty() && tL_messages_translatedRichMessage.result.get(0) != null) {
                        i6cVar.O1 = false;
                        TL_iv.RichMessage richMessage = tL_messages_translatedRichMessage.result.get(0);
                        if (hm9Var != null) {
                            hm9Var.set(richMessage);
                            i6cVar.H1.D(hm9Var);
                            break;
                        }
                    }
                }
                if (i6cVar.O1) {
                    i6cVar.dismiss();
                    ep7.e().k(ep7.S4, 1, sc6.M0(2131743593, null));
                    break;
                } else {
                    mqb.x(null, 2131743593, new e31((FrameLayout) i6cVar.b, i6cVar.J0), null);
                    d6c d6cVar = i6cVar.w1.e;
                    String str3 = i6cVar.v1;
                    i6cVar.u1 = str3;
                    d6cVar.setText(i6c.K0(str3, null, null));
                    break;
                }
                break;
            case 27:
                cs1 cs1Var = (cs1) obj2;
                ((m8) obj).d(true);
                w6c.a(cs1Var.getContext(), cs1Var.d);
                break;
            case 28:
                ((r7c) obj).J(((cs1) obj2).b, false, false);
                break;
            default:
                ((TwoStepVerificationActivity) obj2).p0((byte[]) obj);
                break;
        }
    }

    public /* synthetic */ pbb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
