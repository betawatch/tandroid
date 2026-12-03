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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class ieb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ieb(j7c j7cVar, ArrayList arrayList, rc rcVar) {
        this.a = (byte) 24;
        this.b = j7cVar;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ta8 ta8Var;
        z30 z30Var;
        wb9 wb9Var;
        byte b = this.a;
        byte b2 = 3;
        boolean z = false;
        byte b3 = 1;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                meb mebVar = (meb) obj2;
                TextView textView = (TextView) obj;
                ClipboardManager clipboardManager = (ClipboardManager) mebVar.getContext().getSystemService("clipboard");
                aw3 aw3Var = mebVar.P1.d;
                if ((TextUtils.isEmpty(aw3Var.getText()) || TextUtils.equals(aw3Var.getText(), "https://") || TextUtils.isEmpty(aw3Var.getText().toString())) && clipboardManager != null && clipboardManager.hasPrimaryClip()) {
                    z = true;
                }
                op8.t(textView.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.7f).scaleY(z ? 1.0f : 0.7f), j63.h, 300L);
                break;
            case 1:
                peb pebVar = (peb) obj2;
                fk5 fk5Var = (fk5) obj;
                pebVar.d.removeView(fk5Var);
                if (fk5Var == pebVar.c) {
                    pebVar.b = null;
                    pebVar.invalidate();
                    pebVar.b(false);
                    break;
                }
                break;
            case 2:
                sfb sfbVar = (sfb) obj2;
                HashMap h0 = ((pj7) obj).h0();
                if (!h0.isEmpty()) {
                    ol.d3(new ieb(sfbVar, h0, b2));
                    break;
                }
                break;
            case 3:
                sfb sfbVar2 = (sfb) obj2;
                HashMap hashMap = (HashMap) obj;
                HashMap hashMap2 = sfbVar2.F1;
                if (hashMap2 == null) {
                    hashMap2 = new HashMap();
                    sfbVar2.F1 = hashMap2;
                }
                hashMap2.putAll(hashMap);
                break;
            case 4:
                a61 a61Var = (a61) obj2;
                Runnable runnable = (Runnable) obj;
                if (a61Var != null) {
                    a61Var.setLoading(false);
                }
                runnable.run();
                break;
            case 5:
                ohb ohbVar = (ohb) obj2;
                ohbVar.d(false);
                ol.r(ohbVar.h2);
                ohbVar.h2 = null;
                ohbVar.T1 = false;
                ((Runnable) obj).run();
                break;
            case 6:
                ((ieb) obj).run();
                ((ohb) obj2).p0();
                break;
            case 7:
                gib gibVar = (gib) obj;
                hib hibVar = ((yhb) obj2).d;
                ob8 currentPeerView = hibVar.o0.getCurrentPeerView();
                if (currentPeerView != null && (ta8Var = currentPeerView.W0) != null && (z30Var = hibVar.G0) != null && ((gib) z30Var.c) == gibVar) {
                    ta8Var.invalidate();
                    break;
                }
                break;
            case 8:
                zg7.s1(((skb) obj2).a.a).u5((TLRPC.EmojiStatus) obj, null);
                break;
            case 9:
                ((wl3) obj2).a((TLRPC.Chat) obj);
                break;
            case 10:
                wtb wtbVar = (wtb) obj2;
                wtbVar.b((File) obj, wtbVar.i0);
                ol.d3(new xn4(wtbVar, b3));
                break;
            case 11:
                ThemeActivity themeActivity = (ThemeActivity) obj2;
                String str = (String) obj;
                xtb.w = str;
                if (str == null) {
                    xtb.w = String.format("(%.06f, %.06f)", Double.valueOf(xtb.x), Double.valueOf(xtb.y));
                }
                xtb.u1();
                mc9 mc9Var = themeActivity.b;
                if (mc9Var != null && (wb9Var = (wb9) mc9Var.L(themeActivity.Z)) != null) {
                    View view = wb9Var.a;
                    if (view instanceof osb) {
                        ((osb) view).c(pf6.M0(2131753766, "AutoNightUpdateLocation"), xtb.w, false, false);
                        break;
                    }
                }
                break;
            case 12:
                ThemeActivity themeActivity2 = (ThemeActivity) obj2;
                View view2 = (View) obj;
                themeActivity2.getMessagesController().R4(true);
                if (view2 instanceof uqb) {
                    ((uqb) view2).setChecked(themeActivity2.getMessagesController().f5());
                    break;
                }
                break;
            case 13:
                nwb nwbVar = (nwb) obj2;
                SharedPreferences sharedPreferences = (SharedPreferences) obj;
                if (nwbVar.n == 3) {
                    sharedPreferences.edit().putBoolean("bganimationhint", true).commit();
                    nwbVar.C0.c(nwbVar.M0[0]);
                    break;
                }
                break;
            case 14:
                ((vwb) obj2).b0((TLRPC.TL_theme) obj);
                break;
            case 15:
                ((vwb) obj2).a0((String) obj);
                break;
            case 16:
                ((f) obj2).G1((wtb) obj);
                break;
            case 17:
                gyb gybVar = (gyb) obj2;
                Bitmap bitmap = (Bitmap) obj;
                if (gybVar.k && !gybVar.i) {
                    gybVar.d.add(new fyb(gybVar, bitmap));
                    gybVar.k = false;
                    gybVar.n.invalidate();
                    break;
                }
                break;
            case 18:
                ol.g((String) obj);
                ((jzb) obj2).b(true);
                break;
            case 19:
                ol.g(t87.h0(((TLRPC.TodoItem) obj).title, false));
                ((jzb) obj2).b(true);
                break;
            case 20:
                q4c q4cVar = (q4c) obj2;
                ArrayList arrayList = (ArrayList) obj;
                HashSet hashSet = new HashSet();
                for (int i = 0; i < arrayList.size(); i++) {
                    oj7 oj7Var = (oj7) arrayList.get(i);
                    long j = -oj7Var.a;
                    am6 am6Var = (am6) q4cVar.b.f(j);
                    if (am6Var != null) {
                        am6Var.l(oj7Var.b);
                    }
                    ArrayList arrayList2 = (ArrayList) q4cVar.a.f(j);
                    if (arrayList2 != null) {
                        int i2 = 0;
                        while (true) {
                            if (i2 >= arrayList2.size()) {
                                break;
                            }
                            if ((q4cVar.getMessagesController().A2(oj7Var.a) ? uh3.n(((TLRPC.TL_forumTopic) arrayList2.get(i2)).from_id) : ((TLRPC.TL_forumTopic) arrayList2.get(i2)).id) == oj7Var.b) {
                                arrayList2.remove(i2);
                                q4cVar.getNotificationCenter().k(es7.y1, Long.valueOf(-j), Long.valueOf(oj7Var.b));
                                hashSet.add(Long.valueOf(j));
                            } else {
                                i2++;
                            }
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    q4cVar.y(((Long) it.next()).longValue(), true);
                }
                break;
            case 21:
                Bundle bundle = new Bundle();
                r5c r5cVar = ((y4c) obj2).b;
                bundle.putLong("dialog_id", -r5cVar.a);
                bundle.putLong("topic_id", ((TLRPC.TL_forumTopic) obj).id);
                r5cVar.presentFragment(new j09(bundle, null));
                break;
            case 22:
                n5c n5cVar = (n5c) obj2;
                String str2 = (String) obj;
                ArrayList arrayList3 = n5cVar.f0;
                r5c r5cVar2 = n5cVar.w0;
                String lowerCase = str2.trim().toLowerCase();
                ArrayList arrayList4 = new ArrayList();
                int i3 = 0;
                while (true) {
                    ArrayList arrayList5 = r5cVar2.b;
                    if (i3 >= arrayList5.size()) {
                        arrayList3.clear();
                        arrayList3.addAll(arrayList4);
                        n5cVar.M();
                        if (!arrayList3.isEmpty()) {
                            n5cVar.o0 = false;
                            n5cVar.r0.b(0);
                        }
                        n5cVar.K(str2);
                        break;
                    } else {
                        if (((j5c) arrayList5.get(i3)).c != null && ((j5c) arrayList5.get(i3)).c.title.toLowerCase().contains(lowerCase)) {
                            arrayList4.add(((j5c) arrayList5.get(i3)).c);
                            ((j5c) arrayList5.get(i3)).c.searchQuery = lowerCase;
                        }
                        i3++;
                    }
                }
                break;
            case 23:
                x5c x5cVar = ((t5c) obj2).b.a;
                x5cVar.e.remove(Integer.valueOf(((TLRPC.TL_forumTopic) obj).id));
                x5cVar.a0();
                break;
            case 24:
                j7c j7cVar = (j7c) obj2;
                zg7.s1(j7cVar.e).h4.d((ArrayList) obj, -j7cVar.f);
                break;
            case 25:
                zg7.s1(((j7c) obj2).e).d3(0, ((TLRPC.Updates) obj).chats.get(0).id, true);
                break;
            case 26:
                fd2 fd2Var = (fd2) obj2;
                TLRPC.TL_messages_transcribedAudio tL_messages_transcribedAudio = (TLRPC.TL_messages_transcribedAudio) obj;
                if (fd2Var != null) {
                    fd2Var.Y(tL_messages_transcribedAudio.trial_remains_num > 0 ? 1 : 2);
                    break;
                }
                break;
            case 27:
                es7 es7Var = (es7) obj2;
                p8c p8cVar = (p8c) obj;
                es7Var.n(p8cVar, es7.Y1);
                es7Var.n(p8cVar, es7.Z1);
                break;
            case 28:
                p9c p9cVar = (p9c) obj2;
                TLObject tLObject = (TLObject) obj;
                jp9 jp9Var = p9cVar.o1;
                p9cVar.h1 = null;
                if (tLObject instanceof TLRPC.TL_messages_translatedRichMessage) {
                    TLRPC.TL_messages_translatedRichMessage tL_messages_translatedRichMessage = (TLRPC.TL_messages_translatedRichMessage) tLObject;
                    if (!tL_messages_translatedRichMessage.result.isEmpty() && tL_messages_translatedRichMessage.result.get(0) != null) {
                        p9cVar.K1 = false;
                        TL_iv.RichMessage richMessage = tL_messages_translatedRichMessage.result.get(0);
                        if (jp9Var != null) {
                            jp9Var.set(richMessage);
                            p9cVar.D1.D(jp9Var);
                            break;
                        }
                    }
                }
                if (p9cVar.K1) {
                    p9cVar.dismiss();
                    es7.e().k(es7.S4, 1, pf6.M0(2131743587, null));
                    break;
                } else {
                    utb.x(null, 2131743587, new b41((FrameLayout) p9cVar.b, p9cVar.H0), null);
                    k9c k9cVar = p9cVar.s1.e;
                    String str3 = p9cVar.r1;
                    p9cVar.q1 = str3;
                    k9cVar.setText(p9c.E0(str3, null, null));
                    break;
                }
                break;
            default:
                at1 at1Var = (at1) obj2;
                ((m8) obj).d(true);
                eac.a(at1Var.getContext(), at1Var.d);
                break;
        }
    }

    public /* synthetic */ ieb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
