// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class fg2 {
    public final qx1 a;
    public final ArrayList b = new ArrayList(10);
    public final ArrayList c = new ArrayList(10);
    public final ArrayList d = new ArrayList(10);
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();

    public fg2(qx1 qx1Var) {
        this.a = qx1Var;
    }

    public final void a(yv1 yv1Var, int i, int i2, long j) {
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        final fg2 fg2Var = this;
        ArrayList G = yv1Var.G();
        qx1 qx1Var = fg2Var.a;
        if (qx1Var.f8() || i < 0 || i2 < 0) {
            return;
        }
        int i3 = yv1Var.N;
        int i4 = (i2 - i3) - 10;
        int i5 = (i - i3) + 10;
        final byte b = 0;
        if (i4 < 0) {
            i4 = 0;
        }
        if (i5 > G.size()) {
            i5 = G.size();
        }
        ArrayList arrayList = fg2Var.b;
        arrayList.clear();
        ArrayList arrayList2 = fg2Var.c;
        arrayList2.clear();
        ArrayList arrayList3 = fg2Var.d;
        arrayList3.clear();
        while (i4 < i5) {
            hh7 hh7Var = (hh7) G.get(i4);
            if (qx1Var.q4 != hh7Var && hh7Var.i1() > 0 && ((hh7Var.k.action == null || hh7Var.z()) && j - hh7Var.E > 15000)) {
                hh7Var.E = j;
                arrayList.add(hh7Var);
            }
            if (qx1Var.q4 != hh7Var && hh7Var.i1() > 0 && ((hh7Var.z2() || ((messageMedia = hh7Var.k.media) != null && (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) && !messageMedia.extended_media.isEmpty() && (hh7Var.k.media.extended_media.get(0) instanceof TLRPC.TL_messageExtendedMediaPreview))) && j - hh7Var.F > 30000)) {
                hh7Var.F = j;
                arrayList2.add(hh7Var);
            }
            int i6 = hh7Var.D;
            if (i6 == 23 || i6 == 24 || hh7Var.k.replyStory != null) {
                TL_stories.StoryItem storyItem2 = (i6 == 23 || i6 == 24) ? hh7Var.k.media.storyItem : hh7Var.k.replyStory;
                if (storyItem2 != null && !(storyItem2 instanceof TL_stories.TL_storyItemDeleted) && j - storyItem2.lastUpdateTime > 300000) {
                    storyItem2.lastUpdateTime = j;
                    arrayList3.add(hh7Var);
                }
            }
            i4++;
        }
        long a = qx1Var.a();
        if (!arrayList.isEmpty()) {
            t5d t5dVar = new t5d();
            t5dVar.id = new ArrayList<>();
            t5dVar.peer = qx1Var.getMessagesController().n1(a);
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                t5dVar.id.add(Integer.valueOf(((hh7) arrayList.get(i7)).i1()));
            }
            final byte b2 = 1;
            Integer valueOf = Integer.valueOf(qx1Var.getConnectionsManager().sendRequest(t5dVar, new RequestDelegate(fg2Var) { // from class: eg2
                public final /* synthetic */ fg2 b;

                {
                    this.b = fg2Var;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    byte b3 = b2;
                    fg2 fg2Var2 = this.b;
                    switch (b3) {
                        case 0:
                            if (tL_error == null) {
                                fg2Var2.a.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                                break;
                            }
                            break;
                        default:
                            if (tL_error == null) {
                                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                                for (int i8 = 0; i8 < updates.updates.size(); i8++) {
                                    if (updates.updates.get(i8) instanceof nbc) {
                                        ((nbc) updates.updates.get(i8)).updateUnreadState = false;
                                    }
                                }
                                fg2Var2.a.getMessagesController().f4(updates, false);
                                break;
                            }
                            break;
                    }
                }
            }));
            ArrayList arrayList4 = fg2Var.e;
            arrayList4.add(valueOf);
            if (arrayList4.size() > 5) {
                qx1Var.getConnectionsManager().cancelRequest(((Integer) arrayList4.remove(0)).intValue(), true);
            }
        }
        long a2 = qx1Var.a();
        boolean isEmpty = arrayList2.isEmpty();
        ArrayList arrayList5 = fg2Var.f;
        if (!isEmpty) {
            d5d d5dVar = new d5d();
            d5dVar.peer = qx1Var.getMessagesController().n1(a2);
            for (int i8 = 0; i8 < arrayList2.size(); i8++) {
                d5dVar.id.add(Integer.valueOf(((hh7) arrayList2.get(i8)).i1()));
            }
            arrayList5.add(Integer.valueOf(qx1Var.getConnectionsManager().sendRequest(d5dVar, new RequestDelegate(fg2Var) { // from class: eg2
                public final /* synthetic */ fg2 b;

                {
                    this.b = fg2Var;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    byte b3 = b;
                    fg2 fg2Var2 = this.b;
                    switch (b3) {
                        case 0:
                            if (tL_error == null) {
                                fg2Var2.a.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                                break;
                            }
                            break;
                        default:
                            if (tL_error == null) {
                                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                                for (int i82 = 0; i82 < updates.updates.size(); i82++) {
                                    if (updates.updates.get(i82) instanceof nbc) {
                                        ((nbc) updates.updates.get(i82)).updateUnreadState = false;
                                    }
                                }
                                fg2Var2.a.getMessagesController().f4(updates, false);
                                break;
                            }
                            break;
                    }
                }
            })));
            if (arrayList5.size() > 10) {
                qx1Var.getConnectionsManager().cancelRequest(((Integer) arrayList5.remove(0)).intValue(), false);
            }
        }
        if (arrayList3.isEmpty()) {
            return;
        }
        int i9 = 0;
        while (i9 < arrayList3.size()) {
            ghd ghdVar = new ghd();
            hh7 hh7Var2 = (hh7) arrayList3.get(i9);
            new TL_stories.TL_storyItem();
            int i10 = hh7Var2.D;
            if (i10 == 23 || i10 == 24) {
                TLRPC.MessageMedia messageMedia2 = hh7Var2.k.media;
                TL_stories.StoryItem storyItem3 = messageMedia2.storyItem;
                storyItem3.dialogId = messageMedia2.user_id;
                storyItem = storyItem3;
            } else {
                TLRPC.Message message = hh7Var2.k;
                TLRPC.MessageReplyHeader messageReplyHeader = message.reply_to;
                if (messageReplyHeader != null) {
                    storyItem = message.replyStory;
                    storyItem.dialogId = cm3.n(messageReplyHeader.peer);
                } else {
                    i9++;
                    fg2Var = this;
                }
            }
            long j2 = storyItem.dialogId;
            ghdVar.peer = qx1Var.getMessagesController().n1(j2);
            ghdVar.id.add(Integer.valueOf(storyItem.id));
            arrayList5.add(Integer.valueOf(qx1Var.getConnectionsManager().sendRequest(ghdVar, new ai((Object) fg2Var, storyItem.id, (Object) hh7Var2, j2, (byte) 2))));
            i9++;
            fg2Var = this;
        }
        if (arrayList5.size() > 10) {
            qx1Var.getConnectionsManager().cancelRequest(((Integer) arrayList5.remove(0)).intValue(), false);
        }
    }
}
