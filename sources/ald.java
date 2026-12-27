// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class ald implements Vector.TLDeserializer {
    public final /* synthetic */ byte a;

    public /* synthetic */ ald(byte b) {
        this.a = b;
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final Object deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        q9c q9cVar = null;
        u8c u8cVar = null;
        s6c s6cVar = null;
        r6c r6cVar = null;
        n9c n9cVar = null;
        switch (this.a) {
            case 0:
                return x4c.a(inputSerializedData, i, z);
            case 1:
                return u5c.a(inputSerializedData, i, z);
            case 2:
                return TLRPC.JSONValue.TLdeserialize(inputSerializedData, i, z);
            case 3:
                return TLRPC.TL_jsonObjectValue.TLdeserialize(inputSerializedData, i, z);
            case 4:
                return TLRPC.SecureValueType.TLdeserialize(inputSerializedData, i, z);
            case 5:
                if (-878074577 != i) {
                    int i2 = q9c.a;
                } else {
                    q9cVar = new q9c();
                }
                return (q9c) TLObject.TLdeserialize("todoItem", q9cVar, inputSerializedData, i, z);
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
                return o9c.a(inputSerializedData, i, z);
            case 22:
                if (-50416996 != i) {
                    int i3 = n9c.a;
                } else {
                    n9cVar = new n9c();
                    n9cVar.keyword = new ArrayList<>();
                }
                return (n9c) TLObject.TLdeserialize("stickerKeyword", n9cVar, inputSerializedData, i, z);
            case 23:
                return TLRPC.TL_textWithEntities.TLdeserialize(inputSerializedData, i, z);
            case 24:
                return TLRPC.MessagePeerVote.TLdeserialize(inputSerializedData, i, z);
            case 25:
                if (-1996951013 != i) {
                    int i4 = r6c.a;
                } else {
                    r6cVar = new r6c();
                }
                return (r6c) TLObject.TLdeserialize("paymentFormMethod", r6cVar, inputSerializedData, i, z);
            case 26:
                if (-842892769 != i) {
                    int i5 = s6c.a;
                } else {
                    s6cVar = new s6c();
                }
                return (s6c) TLObject.TLdeserialize("paymentSavedCredentialsCard", s6cVar, inputSerializedData, i, z);
            case 27:
                if (-1239335713 != i) {
                    int i6 = u8c.a;
                } else {
                    u8cVar = new u8c();
                }
                return (u8c) TLObject.TLdeserialize("shippingOption", u8cVar, inputSerializedData, i, z);
            case 28:
                return TLRPC.Photo.TLdeserialize(inputSerializedData, i, z);
            default:
                return TLRPC.PollAnswerVoters.TLdeserialize(inputSerializedData, i, z);
        }
    }
}
