// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class qjd implements Vector.TLDeserializer {
    public final /* synthetic */ byte a;

    public /* synthetic */ qjd(byte b) {
        this.a = b;
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final Object deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        i8c i8cVar = null;
        m7c m7cVar = null;
        k5c k5cVar = null;
        j5c j5cVar = null;
        f8c f8cVar = null;
        switch (this.a) {
            case 0:
                return q3c.a(inputSerializedData, i, z);
            case 1:
                return n4c.a(inputSerializedData, i, z);
            case 2:
                return TLRPC.JSONValue.TLdeserialize(inputSerializedData, i, z);
            case 3:
                return TLRPC.TL_jsonObjectValue.TLdeserialize(inputSerializedData, i, z);
            case 4:
                return TLRPC.SecureValueType.TLdeserialize(inputSerializedData, i, z);
            case 5:
                if (-878074577 != i) {
                    int i2 = i8c.a;
                } else {
                    i8cVar = new i8c();
                }
                return (i8c) TLObject.TLdeserialize("todoItem", i8cVar, inputSerializedData, i, z);
            case 6:
                return TLRPC.MessageExtendedMedia.TLdeserialize(inputSerializedData, i, z);
            case 7:
                return TLRPC.TodoCompletion.TLdeserialize(inputSerializedData, i, z);
            case 8:
                return TLRPC.ReactionCount.TLdeserialize(inputSerializedData, i, z);
            case 9:
                return TLRPC.MessagePeerReaction.TLdeserialize(inputSerializedData, i, z);
            case 10:
                return TLRPC.MessageReactor.TLdeserialize(inputSerializedData, i, z);
            case 11:
                return TLRPC.StickerSet.TLdeserialize(inputSerializedData, i, z);
            case 12:
                return TLRPC.TL_availableEffect.TLdeserialize(inputSerializedData, i, z);
            case 13:
                return TLRPC.BotInlineResult.TLdeserialize(inputSerializedData, i, z);
            case 14:
                return TLRPC.Message.TLdeserialize(inputSerializedData, i, z);
            case 15:
                return TLRPC.TL_forumTopic.TLdeserialize(inputSerializedData, i, z);
            case 16:
                return TLRPC.ForumTopic.TLdeserialize(inputSerializedData, i, z);
            case 17:
                return TLRPC.Dialog.TLdeserialize(inputSerializedData, i, z);
            case 18:
                return TLRPC.EmojiGroup.TLdeserialize(inputSerializedData, i, z);
            case 19:
                return TLRPC.TL_savedReactionTag.TLdeserialize(inputSerializedData, i, z);
            case 20:
                return TLRPC.TL_sponsoredMessage.TLdeserialize(inputSerializedData, i, z);
            case 21:
                return g8c.a(inputSerializedData, i, z);
            case 22:
                if (-50416996 != i) {
                    int i3 = f8c.a;
                } else {
                    f8cVar = new f8c();
                    f8cVar.keyword = new ArrayList<>();
                }
                return (f8c) TLObject.TLdeserialize("stickerKeyword", f8cVar, inputSerializedData, i, z);
            case 23:
                return TLRPC.TL_textWithEntities.TLdeserialize(inputSerializedData, i, z);
            case 24:
                return TLRPC.MessagePeerVote.TLdeserialize(inputSerializedData, i, z);
            case 25:
                if (-1996951013 != i) {
                    int i4 = j5c.a;
                } else {
                    j5cVar = new j5c();
                }
                return (j5c) TLObject.TLdeserialize("paymentFormMethod", j5cVar, inputSerializedData, i, z);
            case 26:
                if (-842892769 != i) {
                    int i5 = k5c.a;
                } else {
                    k5cVar = new k5c();
                }
                return (k5c) TLObject.TLdeserialize("paymentSavedCredentialsCard", k5cVar, inputSerializedData, i, z);
            case 27:
                if (-1239335713 != i) {
                    int i6 = m7c.a;
                } else {
                    m7cVar = new m7c();
                }
                return (m7c) TLObject.TLdeserialize("shippingOption", m7cVar, inputSerializedData, i, z);
            case 28:
                return TLRPC.Photo.TLdeserialize(inputSerializedData, i, z);
            default:
                return TLRPC.PollAnswerVoters.TLdeserialize(inputSerializedData, i, z);
        }
    }
}
