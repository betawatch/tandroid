// default package

import android.content.ClipboardManager;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.Cells.f;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ijb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ijb(kec kecVar, ArrayList arrayList, vc vcVar) {
        this.a = (byte) 27;
        this.b = kecVar;
        this.c = arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:185:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x03da  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage;
        long j;
        ea4 ea4Var;
        cg8 cg8Var;
        k40 k40Var;
        lh9 lh9Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                Runnable runnable = (Runnable) obj;
                if (!((wjb) obj2).i) {
                    runnable.run();
                    break;
                }
                break;
            case 1:
                hkb hkbVar = (hkb) obj2;
                TLObject tLObject = (TLObject) obj;
                hkbVar.e1 = 0;
                if (tLObject instanceof Vector) {
                    hkbVar.V0 = new ArrayList();
                    Vector vector = (Vector) tLObject;
                    for (int i = 0; i < vector.objects.size(); i++) {
                        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) vector.objects.get(i);
                        TLRPC.Document document = stickerSetCovered.cover;
                        if (document == null && !stickerSetCovered.covers.isEmpty()) {
                            document = stickerSetCovered.covers.get(0);
                        }
                        if (document == null && (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered)) {
                            TLRPC.TL_stickerSetFullCovered tL_stickerSetFullCovered = (TLRPC.TL_stickerSetFullCovered) stickerSetCovered;
                            if (!tL_stickerSetFullCovered.documents.isEmpty()) {
                                document = tL_stickerSetFullCovered.documents.get(0);
                            }
                        }
                        if (document != null) {
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            tL_inputDocument.id = document.id;
                            tL_inputDocument.access_hash = document.access_hash;
                            tL_inputDocument.file_reference = document.file_reference;
                            hkbVar.V0.add(tL_inputDocument);
                        }
                    }
                    break;
                }
                break;
            case 2:
                vkb vkbVar = (vkb) obj2;
                TLObject tLObject2 = (TLObject) obj;
                if (tLObject2 instanceof TL_account.webPagePreview) {
                    TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) tLObject2;
                    pk7.u1(vkbVar.a).m4(webpagepreview.users, false);
                    pk7.u1(vkbVar.a).f4(webpagepreview.chats, false);
                    TLRPC.MessageMedia messageMedia = webpagepreview.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                        tL_messageMediaWebPage = (TLRPC.TL_messageMediaWebPage) messageMedia;
                        if (tL_messageMediaWebPage == null) {
                            TLRPC.WebPage webPage = tL_messageMediaWebPage.webpage;
                            vkbVar.X1 = webPage;
                            if (vkb.X0(webPage)) {
                                TLRPC.WebPage webPage2 = vkbVar.X1;
                                j = webPage2 == null ? 0L : webPage2.id;
                                vkbVar.W1 = j;
                                vkbVar.X1 = null;
                                vkbVar.Y1 = j != 0;
                                ea4Var = vkbVar.O1;
                                if (ea4Var != null) {
                                    ea4Var.O(true);
                                    break;
                                }
                            } else {
                                vkbVar.W1 = 0L;
                            }
                        } else {
                            vkbVar.X1 = null;
                            vkbVar.W1 = 0L;
                        }
                        j = 0;
                        vkbVar.Y1 = j != 0;
                        ea4Var = vkbVar.O1;
                        if (ea4Var != null) {
                        }
                    }
                }
                tL_messageMediaWebPage = null;
                if (tL_messageMediaWebPage == null) {
                }
                j = 0;
                vkbVar.Y1 = j != 0;
                ea4Var = vkbVar.O1;
                if (ea4Var != null) {
                }
                break;
            case 3:
                vkb vkbVar2 = (vkb) obj2;
                TextView textView = (TextView) obj;
                ClipboardManager clipboardManager = (ClipboardManager) vkbVar2.getContext().getSystemService("clipboard");
                ax3 ax3Var = vkbVar2.P1.d;
                r3 = ((TextUtils.isEmpty(ax3Var.getText()) || TextUtils.equals(ax3Var.getText(), "https://") || TextUtils.isEmpty(ax3Var.getText().toString())) && clipboardManager != null && clipboardManager.hasPrimaryClip()) ? (byte) 1 : (byte) 0;
                vu8.u(textView.animate().alpha(r3 != 0 ? 1.0f : 0.0f).scaleX(r3 != 0 ? 1.0f : 0.7f).scaleY(r3 == 0 ? 0.7f : 1.0f), a73.h, 300L);
                break;
            case 4:
                ykb ykbVar = (ykb) obj2;
                in5 in5Var = (in5) obj;
                ykbVar.d.removeView(in5Var);
                if (in5Var == ykbVar.c) {
                    ykbVar.b = null;
                    ykbVar.invalidate();
                    ykbVar.b(false);
                    break;
                }
                break;
            case 5:
                bmb bmbVar = (bmb) obj2;
                HashMap h0 = ((en7) obj).h0();
                if (!h0.isEmpty()) {
                    bm.g3(new ijb((Object) bmbVar, (Object) h0, (byte) 6));
                    break;
                }
                break;
            case 6:
                bmb bmbVar2 = (bmb) obj2;
                HashMap hashMap = (HashMap) obj;
                HashMap hashMap2 = bmbVar2.F1;
                if (hashMap2 == null) {
                    hashMap2 = new HashMap();
                    bmbVar2.F1 = hashMap2;
                }
                hashMap2.putAll(hashMap);
                break;
            case 7:
                l61 l61Var = (l61) obj2;
                Runnable runnable2 = (Runnable) obj;
                if (l61Var != null) {
                    l61Var.setLoading(false);
                }
                runnable2.run();
                break;
            case 8:
                xnb xnbVar = (xnb) obj2;
                xnbVar.d(false);
                bm.r(xnbVar.h2);
                xnbVar.h2 = null;
                xnbVar.T1 = false;
                ((Runnable) obj).run();
                break;
            case 9:
                ((ijb) obj).run();
                ((xnb) obj2).p0();
                break;
            case 10:
                pob pobVar = (pob) obj;
                qob qobVar = ((hob) obj2).d;
                vg8 currentPeerView = qobVar.o0.getCurrentPeerView();
                if (currentPeerView != null && (cg8Var = currentPeerView.D0) != null && (k40Var = qobVar.G0) != null && ((pob) k40Var.c) == pobVar) {
                    cg8Var.invalidate();
                    break;
                }
                break;
            case 11:
                pk7.u1(((jrb) obj2).a.a).y5((TLRPC.EmojiStatus) obj, null);
                break;
            case 12:
                ((zh3) obj2).a((TLRPC.Chat) obj);
                break;
            case 13:
                o0c o0cVar = (o0c) obj2;
                o0cVar.b((File) obj, o0cVar.i0);
                bm.g3(new bp4(o0cVar, r3));
                break;
            case 14:
                ThemeActivity themeActivity = (ThemeActivity) obj2;
                String str = (String) obj;
                p0c.w = str;
                if (str == null) {
                    p0c.w = String.format("(%.06f, %.06f)", Double.valueOf(p0c.x), Double.valueOf(p0c.y));
                }
                p0c.u1();
                bi9 bi9Var = themeActivity.b;
                if (bi9Var != null && (lh9Var = (lh9) bi9Var.N(themeActivity.Z)) != null) {
                    View view = lh9Var.a;
                    if (view instanceof fzb) {
                        ((fzb) view).c(wi6.M0(2131753767, "AutoNightUpdateLocation"), p0c.w, false, false);
                        break;
                    }
                }
                break;
            case 15:
                ThemeActivity themeActivity2 = (ThemeActivity) obj2;
                View view2 = (View) obj;
                themeActivity2.getMessagesController().V4(true);
                if (view2 instanceof kxb) {
                    ((kxb) view2).setChecked(themeActivity2.getMessagesController().j5());
                    break;
                }
                break;
            case 16:
                k3c k3cVar = (k3c) obj2;
                SharedPreferences sharedPreferences = (SharedPreferences) obj;
                if (k3cVar.n == 3) {
                    sharedPreferences.edit().putBoolean("bganimationhint", true).commit();
                    k3cVar.C0.c(k3cVar.M0[0]);
                    break;
                }
                break;
            case 17:
                ((t3c) obj2).b0((TLRPC.TL_theme) obj);
                break;
            case 18:
                ((t3c) obj2).a0((String) obj);
                break;
            case 19:
                ((f) obj2).H1((o0c) obj);
                break;
            case 20:
                k5c k5cVar = (k5c) obj2;
                Bitmap bitmap = (Bitmap) obj;
                if (k5cVar.n && !k5cVar.l) {
                    k5cVar.d.add(new j5c(k5cVar, bitmap));
                    k5cVar.n = false;
                    k5cVar.q.invalidate();
                    break;
                }
                break;
            case 21:
                bm.g((String) obj);
                ((m6c) obj2).b(true);
                break;
            case 22:
                bm.g(fc7.i0(((TLRPC.TodoItem) obj).title, false));
                ((m6c) obj2).b(true);
                break;
            case 23:
                sbc sbcVar = (sbc) obj2;
                ArrayList arrayList = (ArrayList) obj;
                HashSet hashSet = new HashSet();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    dn7 dn7Var = (dn7) arrayList.get(i2);
                    long j2 = -dn7Var.a;
                    kp6 kp6Var = (kp6) sbcVar.b.f(j2);
                    if (kp6Var != null) {
                        kp6Var.l(dn7Var.b);
                    }
                    ArrayList arrayList2 = (ArrayList) sbcVar.a.f(j2);
                    if (arrayList2 != null) {
                        int i3 = 0;
                        while (true) {
                            if (i3 >= arrayList2.size()) {
                                break;
                            }
                            if ((sbcVar.getMessagesController().C2(dn7Var.a) ? qi3.n(((TLRPC.TL_forumTopic) arrayList2.get(i3)).from_id) : ((TLRPC.TL_forumTopic) arrayList2.get(i3)).id) == dn7Var.b) {
                                arrayList2.remove(i3);
                                sbcVar.getNotificationCenter().k(xw7.A1, Long.valueOf(-j2), Long.valueOf(dn7Var.b));
                                hashSet.add(Long.valueOf(j2));
                            } else {
                                i3++;
                            }
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    sbcVar.z(((Long) it.next()).longValue(), true);
                }
                break;
            case 24:
                Bundle bundle = new Bundle();
                scc sccVar = ((acc) obj2).b;
                bundle.putLong("dialog_id", -sccVar.a);
                bundle.putLong("topic_id", ((TLRPC.TL_forumTopic) obj).id);
                sccVar.presentFragment(new b69(bundle, null));
                break;
            case 25:
                occ occVar = (occ) obj2;
                String str2 = (String) obj;
                ArrayList arrayList3 = occVar.f0;
                scc sccVar2 = occVar.w0;
                String lowerCase = str2.trim().toLowerCase();
                ArrayList arrayList4 = new ArrayList();
                int i4 = 0;
                while (true) {
                    ArrayList arrayList5 = sccVar2.b;
                    if (i4 >= arrayList5.size()) {
                        arrayList3.clear();
                        arrayList3.addAll(arrayList4);
                        occVar.N();
                        if (!arrayList3.isEmpty()) {
                            occVar.o0 = false;
                            occVar.r0.b(0);
                        }
                        occVar.L(str2);
                        break;
                    } else {
                        if (((lcc) arrayList5.get(i4)).c != null && ((lcc) arrayList5.get(i4)).c.title.toLowerCase().contains(lowerCase)) {
                            arrayList4.add(((lcc) arrayList5.get(i4)).c);
                            ((lcc) arrayList5.get(i4)).c.searchQuery = lowerCase;
                        }
                        i4++;
                    }
                }
                break;
            case 26:
                ycc yccVar = ((ucc) obj2).b.a;
                yccVar.e.remove(Integer.valueOf(((TLRPC.TL_forumTopic) obj).id));
                yccVar.a0();
                break;
            case 27:
                kec kecVar = (kec) obj2;
                pk7.u1(kecVar.e).j4.e((ArrayList) obj, -kecVar.f);
                break;
            case 28:
                pk7.u1(((kec) obj2).e).g3(0, ((TLRPC.Updates) obj).chats.get(0).id, true);
                break;
            default:
                rd2 rd2Var = (rd2) obj2;
                TLRPC.TL_messages_transcribedAudio tL_messages_transcribedAudio = (TLRPC.TL_messages_transcribedAudio) obj;
                if (rd2Var != null) {
                    rd2Var.d0(tL_messages_transcribedAudio.trial_remains_num > 0 ? 1 : 2);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ijb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
