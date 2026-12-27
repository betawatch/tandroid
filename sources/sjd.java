// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class sjd implements Vector.TLDeserializer {
    public final /* synthetic */ byte a;

    public /* synthetic */ sjd(byte b) {
        this.a = b;
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final Object deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        l4c l4cVar = null;
        w1c w1cVar = null;
        vgc vgcVar = null;
        TLObject tLObject = null;
        l7c l7cVar = null;
        switch (this.a) {
            case 0:
                return TL_keyboard.KeyboardInlineButtonRow.TLdeserialize(inputSerializedData, i, z);
            case 1:
                if (2002815875 != i) {
                    int i2 = l4c.a;
                } else {
                    l4cVar = new l4c();
                    l4cVar.buttons = new ArrayList<>();
                }
                return (l4c) TLObject.TLdeserialize("keyboardButtonRow", l4cVar, inputSerializedData, i, z);
            case 2:
                return TLRPC.SecureFile.TLdeserialize(inputSerializedData, i, z);
            case 3:
                if (1170331218 != i) {
                    int i3 = l7c.a;
                } else {
                    l7cVar = new l7c();
                }
                return (l7c) TLObject.TLdeserialize("shareThemeBackdropOption", l7cVar, inputSerializedData, i, z);
            case 4:
                return TLRPC.Reaction.TLdeserialize(inputSerializedData, i, z);
            case 5:
                return TLRPC.TL_themeSettings.TLdeserialize(inputSerializedData, i, z);
            case 6:
                return p8c.a(inputSerializedData, i, z);
            case 7:
                return TLRPC.TL_fileHash.TLdeserialize(inputSerializedData, i, z);
            case 8:
                return TLRPC.TL_premiumGiftOption.TLdeserialize(inputSerializedData, i, z);
            case 9:
                return TLRPC.WebPageAttribute.TLdeserialize(inputSerializedData, i, z);
            case 10:
                return TLRPC.EmojiStatus.TLdeserialize(inputSerializedData, i, z);
            case 11:
                return TL_account.WebDomainException.TLdeserialize(inputSerializedData, i, z);
            case 12:
                return v6c.a(inputSerializedData, i, z);
            case 13:
                return TLRPC.TL_secureValue.TLdeserialize(inputSerializedData, i, z);
            case 14:
                int i4 = z6c.a;
                switch (i) {
                    case -2037765467:
                        tLObject = new f7c();
                        break;
                    case -2036501105:
                        tLObject = new a7c();
                        break;
                    case -1592506512:
                        tLObject = new h7c();
                        break;
                    case -449327402:
                        tLObject = new g7c();
                        break;
                    case -391902247:
                        tLObject = new b7c();
                        break;
                    case 12467706:
                        tLObject = new e7c();
                        break;
                    case 878931416:
                        i7c i7cVar = new i7c();
                        i7cVar.file_hash = new ArrayList<>();
                        tLObject = i7cVar;
                        break;
                    case 1717706985:
                        d7c d7cVar = new d7c();
                        d7cVar.file_hash = new ArrayList<>();
                        tLObject = d7cVar;
                        break;
                    case 2054162547:
                        tLObject = new c7c();
                        break;
                }
                return (z6c) TLObject.TLdeserialize("SecureValueError", tLObject, inputSerializedData, i, z);
            case 15:
                return TLRPC.TL_authorization.TLdeserialize(inputSerializedData, i, z);
            case 16:
                return TL_account.inputSimBindDiagnosticSubscription.TLdeserialize(inputSerializedData, i, z);
            case 17:
                return TL_account.inputSimSlot.TLdeserialize(inputSerializedData, i, z);
            case 18:
                return TLRPC.PrivacyRule.TLdeserialize(inputSerializedData, i, z);
            case 19:
                if (2018344464 != i) {
                    int i5 = vgc.a;
                } else {
                    vgcVar = new vgc();
                }
                return (vgc) TLObject.TLdeserialize("agent.providerKey", vgcVar, inputSerializedData, i, z);
            case 20:
                return TL_aicompose.AiComposeTone.TLdeserialize(inputSerializedData, i, z);
            case 21:
                return TLRPC.BotCommand.TLdeserialize(inputSerializedData, i, z);
            case 22:
                int i6 = w1c.a;
                if (i == 1697598577) {
                    z1c z1cVar = new z1c();
                    z1cVar.messages = new ArrayList<>();
                    w1cVar = z1cVar;
                } else if (i == 1810307195) {
                    w1cVar = new x1c();
                } else if (i == 2121511845) {
                    w1cVar = new y1c();
                }
                return (w1c) TLObject.TLdeserialize("FeedItem", w1cVar, inputSerializedData, i, z);
            case 23:
                return TL_feed.InterestCategory.TLdeserialize(inputSerializedData, i, z);
            case 24:
                return TL_iv.PageBlock.TLdeserialize(inputSerializedData, i, z);
            case 25:
                return TLRPC.InputPhoto.TLdeserialize(inputSerializedData, i, z);
            case 26:
                return TL_keyboard.PageButton.TLdeserialize(inputSerializedData, i, z);
            case 27:
                return TL_iv.PageListItem.TLdeserialize(inputSerializedData, i, z);
            case 28:
                return TL_iv.PageListOrderedItem.TLdeserialize(inputSerializedData, i, z);
            default:
                return TL_iv.pageRelatedArticle.TLdeserialize(inputSerializedData, i, z);
        }
    }
}
