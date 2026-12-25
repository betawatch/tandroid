// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tlgen.TLMethod_messages_getExtendedMedia;
import org.telegram.tlgen.TLMethod_messages_getMessagesReactions;
import org.telegram.tlgen.TLMethod_stories_getStoriesByID;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ng2 {
    public final wx1 a;
    public final ArrayList b = new ArrayList(10);
    public final ArrayList c = new ArrayList(10);
    public final ArrayList d = new ArrayList(10);
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();

    public ng2(wx1 wx1Var) {
        this.a = wx1Var;
    }

    public final void a(ew1 ew1Var, int i, int i2, long j) {
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        final ng2 ng2Var = this;
        ArrayList G = ew1Var.G();
        wx1 wx1Var = ng2Var.a;
        if (wx1Var.c8() || i < 0 || i2 < 0) {
            return;
        }
        int i3 = ew1Var.N;
        int i4 = (i2 - i3) - 10;
        int i5 = (i - i3) + 10;
        final byte b = 0;
        if (i4 < 0) {
            i4 = 0;
        }
        if (i5 > G.size()) {
            i5 = G.size();
        }
        ArrayList arrayList = ng2Var.b;
        arrayList.clear();
        ArrayList arrayList2 = ng2Var.c;
        arrayList2.clear();
        ArrayList arrayList3 = ng2Var.d;
        arrayList3.clear();
        while (i4 < i5) {
            qh7 qh7Var = (qh7) G.get(i4);
            if (wx1Var.q4 != qh7Var && qh7Var.i1() > 0 && ((qh7Var.k.action == null || qh7Var.z()) && j - qh7Var.E > 15000)) {
                qh7Var.E = j;
                arrayList.add(qh7Var);
            }
            if (wx1Var.q4 != qh7Var && qh7Var.i1() > 0 && ((qh7Var.z2() || ((messageMedia = qh7Var.k.media) != null && (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) && !messageMedia.extended_media.isEmpty() && (qh7Var.k.media.extended_media.get(0) instanceof TLRPC.TL_messageExtendedMediaPreview))) && j - qh7Var.F > 30000)) {
                qh7Var.F = j;
                arrayList2.add(qh7Var);
            }
            int i6 = qh7Var.D;
            if (i6 == 23 || i6 == 24 || qh7Var.k.replyStory != null) {
                TL_stories.StoryItem storyItem2 = (i6 == 23 || i6 == 24) ? qh7Var.k.media.storyItem : qh7Var.k.replyStory;
                if (storyItem2 != null && !(storyItem2 instanceof TL_stories.TL_storyItemDeleted) && j - storyItem2.lastUpdateTime > 300000) {
                    storyItem2.lastUpdateTime = j;
                    arrayList3.add(qh7Var);
                }
            }
            i4++;
        }
        long a = wx1Var.a();
        if (!arrayList.isEmpty()) {
            TLMethod_messages_getMessagesReactions tLMethod_messages_getMessagesReactions = new TLMethod_messages_getMessagesReactions();
            tLMethod_messages_getMessagesReactions.peer = wx1Var.getMessagesController().n1(a);
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                tLMethod_messages_getMessagesReactions.id.add(Integer.valueOf(((qh7) arrayList.get(i7)).i1()));
            }
            final byte b2 = 1;
            Integer valueOf = Integer.valueOf(wx1Var.getConnectionsManager().sendRequest(tLMethod_messages_getMessagesReactions, new RequestDelegate(ng2Var) { // from class: mg2
                public final /* synthetic */ ng2 b;

                {
                    this.b = ng2Var;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    byte b3 = b2;
                    ng2 ng2Var2 = this.b;
                    switch (b3) {
                        case 0:
                            if (tL_error == null) {
                                ng2Var2.a.getMessagesController().e4((TLRPC.Updates) tLObject, false);
                                break;
                            }
                            break;
                        default:
                            if (tL_error == null) {
                                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                                for (int i8 = 0; i8 < updates.updates.size(); i8++) {
                                    if (updates.updates.get(i8) instanceof TL_update.TL_updateMessageReactions) {
                                        ((TL_update.TL_updateMessageReactions) updates.updates.get(i8)).updateUnreadState = false;
                                    }
                                }
                                ng2Var2.a.getMessagesController().e4(updates, false);
                                break;
                            }
                            break;
                    }
                }
            }));
            ArrayList arrayList4 = ng2Var.e;
            arrayList4.add(valueOf);
            if (arrayList4.size() > 5) {
                wx1Var.getConnectionsManager().cancelRequest(((Integer) arrayList4.remove(0)).intValue(), true);
            }
        }
        long a2 = wx1Var.a();
        boolean isEmpty = arrayList2.isEmpty();
        ArrayList arrayList5 = ng2Var.f;
        if (!isEmpty) {
            TLMethod_messages_getExtendedMedia tLMethod_messages_getExtendedMedia = new TLMethod_messages_getExtendedMedia();
            tLMethod_messages_getExtendedMedia.peer = wx1Var.getMessagesController().n1(a2);
            for (int i8 = 0; i8 < arrayList2.size(); i8++) {
                tLMethod_messages_getExtendedMedia.id.add(Integer.valueOf(((qh7) arrayList2.get(i8)).i1()));
            }
            arrayList5.add(Integer.valueOf(wx1Var.getConnectionsManager().sendRequest(tLMethod_messages_getExtendedMedia, new RequestDelegate(ng2Var) { // from class: mg2
                public final /* synthetic */ ng2 b;

                {
                    this.b = ng2Var;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    byte b3 = b;
                    ng2 ng2Var2 = this.b;
                    switch (b3) {
                        case 0:
                            if (tL_error == null) {
                                ng2Var2.a.getMessagesController().e4((TLRPC.Updates) tLObject, false);
                                break;
                            }
                            break;
                        default:
                            if (tL_error == null) {
                                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                                for (int i82 = 0; i82 < updates.updates.size(); i82++) {
                                    if (updates.updates.get(i82) instanceof TL_update.TL_updateMessageReactions) {
                                        ((TL_update.TL_updateMessageReactions) updates.updates.get(i82)).updateUnreadState = false;
                                    }
                                }
                                ng2Var2.a.getMessagesController().e4(updates, false);
                                break;
                            }
                            break;
                    }
                }
            })));
            if (arrayList5.size() > 10) {
                wx1Var.getConnectionsManager().cancelRequest(((Integer) arrayList5.remove(0)).intValue(), false);
            }
        }
        if (arrayList3.isEmpty()) {
            return;
        }
        int i9 = 0;
        while (i9 < arrayList3.size()) {
            TLMethod_stories_getStoriesByID tLMethod_stories_getStoriesByID = new TLMethod_stories_getStoriesByID();
            qh7 qh7Var2 = (qh7) arrayList3.get(i9);
            new TL_stories.TL_storyItem();
            int i10 = qh7Var2.D;
            if (i10 == 23 || i10 == 24) {
                TLRPC.MessageMedia messageMedia2 = qh7Var2.k.media;
                TL_stories.StoryItem storyItem3 = messageMedia2.storyItem;
                storyItem3.dialogId = messageMedia2.user_id;
                storyItem = storyItem3;
            } else {
                TLRPC.Message message = qh7Var2.k;
                TLRPC.MessageReplyHeader messageReplyHeader = message.reply_to;
                if (messageReplyHeader != null) {
                    storyItem = message.replyStory;
                    storyItem.dialogId = im3.n(messageReplyHeader.peer);
                } else {
                    i9++;
                    ng2Var = this;
                }
            }
            long j2 = storyItem.dialogId;
            tLMethod_stories_getStoriesByID.peer = wx1Var.getMessagesController().n1(j2);
            tLMethod_stories_getStoriesByID.id.add(Integer.valueOf(storyItem.id));
            arrayList5.add(Integer.valueOf(wx1Var.getConnectionsManager().sendRequest(tLMethod_stories_getStoriesByID, new bi((Object) ng2Var, storyItem.id, (Object) qh7Var2, j2, (byte) 2))));
            i9++;
            ng2Var = this;
        }
        if (arrayList5.size() > 10) {
            wx1Var.getConnectionsManager().cancelRequest(((Integer) arrayList5.remove(0)).intValue(), false);
        }
    }
}
