package org.telegram.tgnet.tl;

import android.text.TextUtils;
import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class TL_wallet {

    /* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
    public static class WalletOnchainGiftAction extends TLObject {
        public static WalletOnchainGiftAction TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TLObject walletonchaingiftactiondelist;
            switch (i) {
                case walletOnchainGiftActionDelist.constructor /* -1710739570 */:
                    walletonchaingiftactiondelist = new walletOnchainGiftActionDelist();
                    break;
                case walletOnchainGiftActionOfferDecline.constructor /* -978823956 */:
                    walletonchaingiftactiondelist = new walletOnchainGiftActionOfferDecline();
                    break;
                case walletOnchainGiftActionOfferExpire.constructor /* -628781360 */:
                    walletonchaingiftactiondelist = new walletOnchainGiftActionOfferExpire();
                    break;
                case walletOnchainGiftActionOfferCreate.constructor /* -451948018 */:
                    walletonchaingiftactiondelist = new walletOnchainGiftActionOfferCreate();
                    break;
                case walletOnchainGiftActionOfferAccept.constructor /* -187298232 */:
                    walletonchaingiftactiondelist = new walletOnchainGiftActionOfferAccept();
                    break;
                case walletOnchainGiftActionBuy.constructor /* -114117331 */:
                    walletonchaingiftactiondelist = new walletOnchainGiftActionBuy();
                    break;
                case walletOnchainGiftActionChangePrice.constructor /* 1208637885 */:
                    walletonchaingiftactiondelist = new walletOnchainGiftActionChangePrice();
                    break;
                case walletOnchainGiftActionOfferCancel.constructor /* 1707653005 */:
                    walletonchaingiftactiondelist = new walletOnchainGiftActionOfferCancel();
                    break;
                default:
                    walletonchaingiftactiondelist = null;
                    break;
            }
            return (WalletOnchainGiftAction) TLObject.TLdeserialize((Class<TLObject>) WalletOnchainGiftAction.class, walletonchaingiftactiondelist, inputSerializedData, i, z);
        }

        public boolean equals(Object obj) {
            return obj != null && obj.getClass() == getClass();
        }

        public int hashCode() {
            return getClass().hashCode();
        }
    }

    /* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
    public static class WalletTransactionPeer extends TLObject {
        public String address;
        public long channel_id;
        public String domain;
        public long user_id;

        public static WalletTransactionPeer TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TLObject wallettransactionpeerstaking;
            switch (i) {
                case walletTransactionPeerStaking.constructor /* -1619557385 */:
                    wallettransactionpeerstaking = new walletTransactionPeerStaking();
                    break;
                case walletTransactionPeerUser.constructor /* -722833299 */:
                    wallettransactionpeerstaking = new walletTransactionPeerUser();
                    break;
                case walletTransactionPeerOnramp.constructor /* -443213714 */:
                    wallettransactionpeerstaking = new walletTransactionPeerOnramp();
                    break;
                case walletTransactionPeerTelegramGift.constructor /* -193817447 */:
                    wallettransactionpeerstaking = new walletTransactionPeerTelegramGift();
                    break;
                case walletTransactionPeerAddress.constructor /* 103596476 */:
                    wallettransactionpeerstaking = new walletTransactionPeerAddress();
                    break;
                case walletTransactionPeerOnchainGift.constructor /* 1257549816 */:
                    wallettransactionpeerstaking = new walletTransactionPeerOnchainGift();
                    break;
                case walletTransactionPeerChannel.constructor /* 1424428081 */:
                    wallettransactionpeerstaking = new walletTransactionPeerChannel();
                    break;
                case walletTransactionPeerUnsupported.constructor /* 1921772890 */:
                    wallettransactionpeerstaking = new walletTransactionPeerUnsupported();
                    break;
                default:
                    wallettransactionpeerstaking = null;
                    break;
            }
            return (WalletTransactionPeer) TLObject.TLdeserialize((Class<TLObject>) WalletTransactionPeer.class, wallettransactionpeerstaking, inputSerializedData, i, z);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof WalletTransactionPeer)) {
                return false;
            }
            WalletTransactionPeer walletTransactionPeer = (WalletTransactionPeer) obj;
            if (walletTransactionPeer instanceof walletTransactionPeerUser) {
                if (!(this instanceof walletTransactionPeerUser)) {
                    return false;
                }
                walletTransactionPeerUser wallettransactionpeeruser = (walletTransactionPeerUser) this;
                walletTransactionPeerUser wallettransactionpeeruser2 = (walletTransactionPeerUser) walletTransactionPeer;
                return wallettransactionpeeruser.user_id == wallettransactionpeeruser2.user_id && TextUtils.equals(wallettransactionpeeruser.address, wallettransactionpeeruser2.address);
            }
            if (walletTransactionPeer instanceof walletTransactionPeerChannel) {
                if (!(this instanceof walletTransactionPeerChannel)) {
                    return false;
                }
                walletTransactionPeerChannel wallettransactionpeerchannel = (walletTransactionPeerChannel) this;
                walletTransactionPeerChannel wallettransactionpeerchannel2 = (walletTransactionPeerChannel) walletTransactionPeer;
                return wallettransactionpeerchannel.channel_id == wallettransactionpeerchannel2.channel_id && TextUtils.equals(wallettransactionpeerchannel.address, wallettransactionpeerchannel2.address);
            }
            if (walletTransactionPeer instanceof walletTransactionPeerAddress) {
                if (this instanceof walletTransactionPeerAddress) {
                    return TextUtils.equals(((walletTransactionPeerAddress) this).address, ((walletTransactionPeerAddress) walletTransactionPeer).address);
                }
                return false;
            }
            if (walletTransactionPeer instanceof walletTransactionPeerTelegramGift) {
                return (this instanceof walletTransactionPeerTelegramGift) && ((walletTransactionPeerTelegramGift) this).own_profile == ((walletTransactionPeerTelegramGift) walletTransactionPeer).own_profile;
            }
            if (walletTransactionPeer instanceof walletTransactionPeerOnchainGift) {
                if (this instanceof walletTransactionPeerOnchainGift) {
                    return Objects.equals(((walletTransactionPeerOnchainGift) this).action, ((walletTransactionPeerOnchainGift) walletTransactionPeer).action);
                }
                return false;
            }
            if (walletTransactionPeer instanceof walletTransactionPeerStaking) {
                if (this instanceof walletTransactionPeerStaking) {
                    return Objects.equals(((walletTransactionPeerStaking) this).action, ((walletTransactionPeerStaking) walletTransactionPeer).action);
                }
                return false;
            }
            if (walletTransactionPeer instanceof walletTransactionPeerUnsupported) {
                return this instanceof walletTransactionPeerUnsupported;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
    /* loaded from: classes3.dex */
    public static class card extends TLObject {
        public static final int constructor = 545746145;
        public String address;
        public long balance;
        public nftItem bg_nft_item;
        public int flags;
        public long monthly_profit;
        public long staked_balance;
        public ArrayList<zid> stickers = new ArrayList<>();

        public static card TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (card) TLObject.TLdeserialize((Class<TLObject>) card.class, i != -1898953807 ? i != 545746145 ? null : new card() : new card_layer239(), inputSerializedData, i, z);
        }

        public boolean hasMonthlyProfit() {
            return TLObject.hasFlag(this.flags, 8);
        }

        public boolean hasStakedBalance() {
            return TLObject.hasFlag(this.flags, 4);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            if (TLObject.hasFlag(readInt32, 1)) {
                this.stickers = Vector.deserialize(inputSerializedData, new vce((byte) 23), z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.bg_nft_item = nftItem.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            this.address = inputSerializedData.readString(z);
            this.balance = inputSerializedData.readInt64(z);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.staked_balance = inputSerializedData.readInt64(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.monthly_profit = inputSerializedData.readInt64(z);
            }
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int i = this.flags;
            ArrayList<zid> arrayList = this.stickers;
            int flag = TLObject.setFlag(i, 1, (arrayList == null || arrayList.isEmpty()) ? false : true);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.bg_nft_item != null);
            this.flags = flag2;
            outputSerializedData.writeInt32(flag2);
            if (TLObject.hasFlag(this.flags, 1)) {
                Vector.serialize(outputSerializedData, this.stickers);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.bg_nft_item.serializeToStream(outputSerializedData);
            }
            outputSerializedData.writeString(this.address);
            outputSerializedData.writeInt64(this.balance);
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt64(this.staked_balance);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeInt64(this.monthly_profit);
            }
        }

        public void setMonthlyProfit(boolean z, long j) {
            this.flags = TLObject.setFlag(this.flags, 8, z);
            if (!z) {
                j = 0;
            }
            this.monthly_profit = j;
        }

        public void setStakedBalance(boolean z, long j) {
            this.flags = TLObject.setFlag(this.flags, 4, z);
            if (!z) {
                j = 0;
            }
            this.staked_balance = j;
        }

        public long totalBalance() {
            return this.balance + (hasStakedBalance() ? Math.max(0L, this.staked_balance) : 0L);
        }
    }

    /* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
    /* loaded from: classes3.dex */
    public static class card_layer239 extends card {
        public static final int constructor = -1898953807;

        @Override // org.telegram.tgnet.tl.TL_wallet.card, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z) & (-13);
            this.flags = readInt32;
            if (TLObject.hasFlag(readInt32, 1)) {
                this.stickers = Vector.deserialize(inputSerializedData, new vce((byte) 23), z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.bg_nft_item = nftItem.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            this.address = inputSerializedData.readString(z);
            this.balance = inputSerializedData.readInt64(z);
        }

        @Override // org.telegram.tgnet.tl.TL_wallet.card, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int i = this.flags;
            ArrayList<zid> arrayList = this.stickers;
            int flag = TLObject.setFlag(i, 1, (arrayList == null || arrayList.isEmpty()) ? false : true);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.bg_nft_item != null) & (-13);
            this.flags = flag2;
            outputSerializedData.writeInt32(flag2);
            if (TLObject.hasFlag(this.flags, 1)) {
                Vector.serialize(outputSerializedData, this.stickers);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.bg_nft_item.serializeToStream(outputSerializedData);
            }
            outputSerializedData.writeString(this.address);
            outputSerializedData.writeInt64(this.balance);
        }
    }

    /* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
    public static class mnemonic_decryptedKeyPart extends TLObject {
        public static final int constructor = -1953440504;
        public byte[] share;

        public static mnemonic_decryptedKeyPart TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (mnemonic_decryptedKeyPart) TLObject.TLdeserialize((Class<mnemonic_decryptedKeyPart>) mnemonic_decryptedKeyPart.class, -1953440504 != i ? null : new mnemonic_decryptedKeyPart(), inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.share = inputSerializedData.readByteArray(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeByteArray(this.share);
        }
    }

    /* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
    /* loaded from: classes3.dex */
    public static class nftItem extends TLObject {
        public static final int constructor = 389937907;
        public String address;
        public ArrayList<djd> attributes = new ArrayList<>();
        public String collection_address;
        public f2d content_url;
        public String description;
        public vxb extra;
        public TL_stars.StarGift gift;
        public f2d image;
        public f2d image_small;
        public String index;
        public f2d lottie;
        public String name;
        public String owner_address;

        public static nftItem TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (nftItem) TLObject.TLdeserialize((Class<nftItem>) nftItem.class, 389937907 != i ? null : new nftItem(), inputSerializedData, i, z);
        }

        public boolean isGift() {
            String str;
            String str2;
            f2d f2dVar = this.content_url;
            if (f2dVar != null && (str2 = f2dVar.url) != null && str2.startsWith("https://nft.fragment.com/gift/")) {
                return true;
            }
            f2d f2dVar2 = this.image;
            return (f2dVar2 == null || (str = f2dVar2.url) == null || !str.startsWith("https://nft.fragment.com/gift/")) ? false : true;
        }

        public boolean isPhoneNumber() {
            String str;
            String str2;
            f2d f2dVar = this.content_url;
            if (f2dVar != null && (str2 = f2dVar.url) != null && str2.startsWith("https://nft.fragment.com/number/")) {
                return true;
            }
            f2d f2dVar2 = this.image;
            return (f2dVar2 == null || (str = f2dVar2.url) == null || !str.startsWith("https://nft.fragment.com/number/")) ? false : true;
        }

        public boolean isUsername() {
            String str;
            String str2;
            f2d f2dVar = this.content_url;
            if (f2dVar != null && (str2 = f2dVar.url) != null && str2.startsWith("https://nft.fragment.com/username/")) {
                return true;
            }
            f2d f2dVar2 = this.image;
            return (f2dVar2 == null || (str = f2dVar2.url) == null || !str.startsWith("https://nft.fragment.com/username/")) ? false : true;
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(readInt32, 1)) {
                this.collection_address = inputSerializedData.readString(z);
            }
            this.address = inputSerializedData.readString(z);
            this.owner_address = inputSerializedData.readString(z);
            this.index = inputSerializedData.readString(z);
            if (TLObject.hasFlag(readInt32, 2)) {
                this.name = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(readInt32, 4)) {
                this.description = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(readInt32, 8)) {
                this.image = f2d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(readInt32, 16)) {
                this.image_small = f2d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(readInt32, 32)) {
                this.content_url = f2d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(readInt32, 64)) {
                this.lottie = f2d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(readInt32, 128)) {
                this.attributes = Vector.deserialize(inputSerializedData, new vce((byte) 24), z);
            }
            if (TLObject.hasFlag(readInt32, 256)) {
                this.extra = vxb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(readInt32, 512)) {
                this.gift = TL_stars.StarGift.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(TLObject.setFlag(TLObject.setFlag(TLObject.setFlag(TLObject.setFlag(TLObject.setFlag(TLObject.setFlag(0, 1, this.collection_address != null), 2, this.name != null), 4, this.description != null), 8, this.image != null), 16, this.image_small != null), 32, this.content_url != null), 64, this.lottie != null);
            ArrayList<djd> arrayList = this.attributes;
            int flag2 = TLObject.setFlag(TLObject.setFlag(TLObject.setFlag(flag, 128, (arrayList == null || arrayList.isEmpty()) ? false : true), 256, this.extra != null), 512, this.gift != null);
            outputSerializedData.writeInt32(flag2);
            if (TLObject.hasFlag(flag2, 1)) {
                outputSerializedData.writeString(this.collection_address);
            }
            outputSerializedData.writeString(this.address);
            outputSerializedData.writeString(this.owner_address);
            outputSerializedData.writeString(this.index);
            if (TLObject.hasFlag(flag2, 2)) {
                outputSerializedData.writeString(this.name);
            }
            if (TLObject.hasFlag(flag2, 4)) {
                outputSerializedData.writeString(this.description);
            }
            if (TLObject.hasFlag(flag2, 8)) {
                this.image.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(flag2, 16)) {
                this.image_small.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(flag2, 32)) {
                this.content_url.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(flag2, 64)) {
                this.lottie.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(flag2, 128)) {
                Vector.serialize(outputSerializedData, this.attributes);
            }
            if (TLObject.hasFlag(flag2, 256)) {
                this.extra.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(flag2, 512)) {
                this.gift.serializeToStream(outputSerializedData);
            }
        }
    }

    /* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
    public static class walletOnchainGiftActionBuy extends WalletOnchainGiftAction {
        public static final int constructor = -114117331;

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
        }
    }

    /* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
    /* loaded from: classes3.dex */
    public static class walletOnchainGiftActionChangePrice extends WalletOnchainGiftAction {
        public static final int constructor = 1208637885;
        public int flags;
        public long new_price;
        public long old_price;

        @Override // org.telegram.tgnet.tl.TL_wallet.WalletOnchainGiftAction
        public boolean equals(Object obj) {
            if ((obj instanceof walletOnchainGiftActionChangePrice) && obj.getClass() == getClass()) {
                walletOnchainGiftActionChangePrice walletonchaingiftactionchangeprice = (walletOnchainGiftActionChangePrice) obj;
                if (hasOldPrice() == walletonchaingiftactionchangeprice.hasOldPrice() && this.old_price == walletonchaingiftactionchangeprice.old_price && this.new_price == walletonchaingiftactionchangeprice.new_price) {
                    return true;
                }
            }
            return false;
        }

        public boolean hasOldPrice() {
            return TLObject.hasFlag(this.flags, 1);
        }

        @Override // org.telegram.tgnet.tl.TL_wallet.WalletOnchainGiftAction
        public int hashCode() {
            return Objects.hash(getClass(), Boolean.valueOf(hasOldPrice()), Long.valueOf(this.old_price), Long.valueOf(this.new_price));
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            if (TLObject.hasFlag(readInt32, 1)) {
                this.old_price = inputSerializedData.readInt64(z);
            }
            this.new_price = inputSerializedData.readInt64(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.flags);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt64(this.old_price);
            }
            outputSerializedData.writeInt64(this.new_price);
        }
    }

    /* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
    public static class walletOnchainGiftActionDelist extends WalletOnchainGiftAction {
        public static final int constructor = -1710739570;

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
        }
    }

    /* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
    public static class walletOnchainGiftActionOfferAccept extends WalletOnchainGiftAction {
        public static final int constructor = -187298232;
        public boolean buyer;
        public String counterparty_address;
        public int flags;
        public String offer_address;
        public long price;
        public long service_fee;

        @Override // org.telegram.tgnet.tl.TL_wallet.WalletOnchainGiftAction
        public boolean equals(Object obj) {
            if ((obj instanceof walletOnchainGiftActionOfferAccept) && obj.getClass() == getClass()) {
                walletOnchainGiftActionOfferAccept walletonchaingiftactionofferaccept = (walletOnchainGiftActionOfferAccept) obj;
                if (this.buyer == walletonchaingiftactionofferaccept.buyer && TextUtils.equals(this.offer_address, walletonchaingiftactionofferaccept.offer_address) && TextUtils.equals(this.counterparty_address, walletonchaingiftactionofferaccept.counterparty_address) && this.price == walletonchaingiftactionofferaccept.price && this.service_fee == walletonchaingiftactionofferaccept.service_fee) {
                    return true;
                }
            }
            return false;
        }

        @Override // org.telegram.tgnet.tl.TL_wallet.WalletOnchainGiftAction
        public int hashCode() {
            return Objects.hash(getClass(), Boolean.valueOf(this.buyer), this.offer_address, this.counterparty_address, Long.valueOf(this.price), Long.valueOf(this.service_fee));
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.buyer = TLObject.hasFlag(readInt32, 1);
            this.offer_address = inputSerializedData.readString(z);
            this.counterparty_address = inputSerializedData.readString(z);
            this.price = inputSerializedData.readInt64(z);
            this.service_fee = inputSerializedData.readInt64(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.buyer);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeString(this.offer_address);
            outputSerializedData.writeString(this.counterparty_address);
            outputSerializedData.writeInt64(this.price);
            outputSerializedData.writeInt64(this.service_fee);
        }
    }

    /* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
    public static class walletOnchainGiftActionOfferCancel extends WalletOnchainGiftAction {
        public static final int constructor = 1707653005;
        public String counterparty_address;
        public long fine;
        public int flags;
        public String offer_address;
        public long price;
        public long refund_amount;

        @Override // org.telegram.tgnet.tl.TL_wallet.WalletOnchainGiftAction
        public boolean equals(Object obj) {
            if ((obj instanceof walletOnchainGiftActionOfferCancel) && obj.getClass() == getClass()) {
                walletOnchainGiftActionOfferCancel walletonchaingiftactionoffercancel = (walletOnchainGiftActionOfferCancel) obj;
                if (this.flags == walletonchaingiftactionoffercancel.flags && TextUtils.equals(this.offer_address, walletonchaingiftactionoffercancel.offer_address) && TextUtils.equals(this.counterparty_address, walletonchaingiftactionoffercancel.counterparty_address) && this.price == walletonchaingiftactionoffercancel.price && this.refund_amount == walletonchaingiftactionoffercancel.refund_amount && this.fine == walletonchaingiftactionoffercancel.fine) {
                    return true;
                }
            }
            return false;
        }

        @Override // org.telegram.tgnet.tl.TL_wallet.WalletOnchainGiftAction
        public int hashCode() {
            return Objects.hash(getClass(), this.offer_address, this.counterparty_address, Long.valueOf(this.price), Long.valueOf(this.refund_amount), Long.valueOf(this.fine));
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.offer_address = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.counterparty_address = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.price = inputSerializedData.readInt64(z);
            }
            this.refund_amount = inputSerializedData.readInt64(z);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.fine = inputSerializedData.readInt64(z);
            }
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.counterparty_address != null);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeString(this.offer_address);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.counterparty_address);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt64(this.price);
            }
            outputSerializedData.writeInt64(this.refund_amount);
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt64(this.fine);
            }
        }
    }

    /* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
    public static class walletOnchainGiftActionOfferCreate extends WalletOnchainGiftAction {
        public static final int constructor = -451948018;
        public long amount;
        public String counterparty_address;
        public int expires_at;
        public int flags;
        public String offer_address;
        public long price;
        public long service_fee;

        @Override // org.telegram.tgnet.tl.TL_wallet.WalletOnchainGiftAction
        public boolean equals(Object obj) {
            if ((obj instanceof walletOnchainGiftActionOfferCreate) && obj.getClass() == getClass()) {
                walletOnchainGiftActionOfferCreate walletonchaingiftactionoffercreate = (walletOnchainGiftActionOfferCreate) obj;
                if (TextUtils.equals(this.offer_address, walletonchaingiftactionoffercreate.offer_address) && TextUtils.equals(this.counterparty_address, walletonchaingiftactionoffercreate.counterparty_address) && this.price == walletonchaingiftactionoffercreate.price && this.amount == walletonchaingiftactionoffercreate.amount && this.service_fee == walletonchaingiftactionoffercreate.service_fee && this.expires_at == walletonchaingiftactionoffercreate.expires_at) {
                    return true;
                }
            }
            return false;
        }

        @Override // org.telegram.tgnet.tl.TL_wallet.WalletOnchainGiftAction
        public int hashCode() {
            return Objects.hash(getClass(), this.offer_address, this.counterparty_address, Long.valueOf(this.price), Long.valueOf(this.amount), Long.valueOf(this.service_fee), Integer.valueOf(this.expires_at));
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.offer_address = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.counterparty_address = inputSerializedData.readString(z);
            }
            this.price = inputSerializedData.readInt64(z);
            this.amount = inputSerializedData.readInt64(z);
            this.service_fee = inputSerializedData.readInt64(z);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.expires_at = inputSerializedData.readInt32(z);
            }
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.counterparty_address != null);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeString(this.offer_address);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.counterparty_address);
            }
            outputSerializedData.writeInt64(this.price);
            outputSerializedData.writeInt64(this.amount);
            outputSerializedData.writeInt64(this.service_fee);
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt32(this.expires_at);
            }
        }
    }

    /* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
    public static class walletOnchainGiftActionOfferDecline extends WalletOnchainGiftAction {
        public static final int constructor = -978823956;
        public String counterparty_address;
        public int flags;
        public String offer_address;
        public long price;
        public long refund_amount;

        @Override // org.telegram.tgnet.tl.TL_wallet.WalletOnchainGiftAction
        public boolean equals(Object obj) {
            if ((obj instanceof walletOnchainGiftActionOfferDecline) && obj.getClass() == getClass()) {
                walletOnchainGiftActionOfferDecline walletonchaingiftactionofferdecline = (walletOnchainGiftActionOfferDecline) obj;
                if (TextUtils.equals(this.offer_address, walletonchaingiftactionofferdecline.offer_address) && TextUtils.equals(this.counterparty_address, walletonchaingiftactionofferdecline.counterparty_address) && this.price == walletonchaingiftactionofferdecline.price && this.refund_amount == walletonchaingiftactionofferdecline.refund_amount) {
                    return true;
                }
            }
            return false;
        }

        @Override // org.telegram.tgnet.tl.TL_wallet.WalletOnchainGiftAction
        public int hashCode() {
            return Objects.hash(getClass(), this.offer_address, this.counterparty_address, Long.valueOf(this.price), Long.valueOf(this.refund_amount));
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.offer_address = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.counterparty_address = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.price = inputSerializedData.readInt64(z);
            }
            this.refund_amount = inputSerializedData.readInt64(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.counterparty_address != null);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeString(this.offer_address);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.counterparty_address);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt64(this.price);
            }
            outputSerializedData.writeInt64(this.refund_amount);
        }
    }

    /* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
    public static class walletOnchainGiftActionOfferExpire extends WalletOnchainGiftAction {
        public static final int constructor = -628781360;
        public String counterparty_address;
        public int flags;
        public String offer_address;
        public long price;
        public long refund_amount;

        @Override // org.telegram.tgnet.tl.TL_wallet.WalletOnchainGiftAction
        public boolean equals(Object obj) {
            if ((obj instanceof walletOnchainGiftActionOfferExpire) && obj.getClass() == getClass()) {
                walletOnchainGiftActionOfferExpire walletonchaingiftactionofferexpire = (walletOnchainGiftActionOfferExpire) obj;
                if (TextUtils.equals(this.offer_address, walletonchaingiftactionofferexpire.offer_address) && TextUtils.equals(this.counterparty_address, walletonchaingiftactionofferexpire.counterparty_address) && this.price == walletonchaingiftactionofferexpire.price && this.refund_amount == walletonchaingiftactionofferexpire.refund_amount) {
                    return true;
                }
            }
            return false;
        }

        @Override // org.telegram.tgnet.tl.TL_wallet.WalletOnchainGiftAction
        public int hashCode() {
            return Objects.hash(getClass(), this.offer_address, this.counterparty_address, Long.valueOf(this.price), Long.valueOf(this.refund_amount));
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.offer_address = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.counterparty_address = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.price = inputSerializedData.readInt64(z);
            }
            this.refund_amount = inputSerializedData.readInt64(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.counterparty_address != null);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeString(this.offer_address);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.counterparty_address);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt64(this.price);
            }
            outputSerializedData.writeInt64(this.refund_amount);
        }
    }

    /* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
    /* loaded from: classes3.dex */
    public static class walletStakingInfo extends TLObject {
        public static final int constructor = -653652662;
        public double apr;
        public long available;
        public long daily_profit;
        public boolean deposits_closed;
        public long earned_total;
        public int flags;
        public boolean halted;
        public long monthly_profit;
        public long pending_ton;
        public int round_closes_at;
        public long staked;

        public static walletStakingInfo TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (walletStakingInfo) TLObject.TLdeserialize((Class<TLObject>) walletStakingInfo.class, i != -653652662 ? i != 2012441587 ? null : new walletStakingInfo_layer237() : new walletStakingInfo(), inputSerializedData, i, z);
        }

        public boolean hasDailyProfit() {
            return TLObject.hasFlag(this.flags, 4);
        }

        public boolean hasEarnedTotal() {
            return TLObject.hasFlag(this.flags, 16);
        }

        public boolean hasMonthlyProfit() {
            return TLObject.hasFlag(this.flags, 8);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.halted = TLObject.hasFlag(readInt32, 1);
            this.deposits_closed = TLObject.hasFlag(this.flags, 2);
            this.apr = inputSerializedData.readDouble(z);
            this.staked = inputSerializedData.readInt64(z);
            this.available = inputSerializedData.readInt64(z);
            this.pending_ton = inputSerializedData.readInt64(z);
            this.round_closes_at = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.daily_profit = inputSerializedData.readInt64(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.monthly_profit = inputSerializedData.readInt64(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.earned_total = inputSerializedData.readInt64(z);
            }
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.halted);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.deposits_closed);
            this.flags = flag2;
            outputSerializedData.writeInt32(flag2);
            outputSerializedData.writeDouble(this.apr);
            outputSerializedData.writeInt64(this.staked);
            outputSerializedData.writeInt64(this.available);
            outputSerializedData.writeInt64(this.pending_ton);
            outputSerializedData.writeInt32(this.round_closes_at);
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt64(this.daily_profit);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeInt64(this.monthly_profit);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeInt64(this.earned_total);
            }
        }
    }

    /* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
    /* loaded from: classes3.dex */
    public static class walletStakingInfo_layer237 extends walletStakingInfo {
        public static final int constructor = 2012441587;

        @Override // org.telegram.tgnet.tl.TL_wallet.walletStakingInfo, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z) & (-29);
            this.flags = readInt32;
            this.halted = TLObject.hasFlag(readInt32, 1);
            this.deposits_closed = TLObject.hasFlag(this.flags, 2);
            this.apr = inputSerializedData.readDouble(z);
            this.staked = inputSerializedData.readInt64(z);
            this.available = inputSerializedData.readInt64(z);
            this.pending_ton = inputSerializedData.readInt64(z);
            this.round_closes_at = inputSerializedData.readInt32(z);
        }

        @Override // org.telegram.tgnet.tl.TL_wallet.walletStakingInfo, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.halted);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.deposits_closed) & (-29);
            this.flags = flag2;
            outputSerializedData.writeInt32(flag2);
            outputSerializedData.writeDouble(this.apr);
            outputSerializedData.writeInt64(this.staked);
            outputSerializedData.writeInt64(this.available);
            outputSerializedData.writeInt64(this.pending_ton);
            outputSerializedData.writeInt32(this.round_closes_at);
        }
    }

    /* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
    /* loaded from: classes3.dex */
    public static class walletTransaction extends TLObject {
        public static final int constructor = -1792163517;
        public long amount;
        public String comment;
        public boolean comment_encrypted;
        public boolean comment_encrypted_preparing;
        public int date;
        public boolean failed;
        public long fee;
        public boolean feeUnknown;
        public boolean gasless;
        public String gaslessMessageBodyHash;
        public String id;
        public boolean incoming;
        public boolean key_change;
        public int localMessageId;
        public String messageHash;
        public nftItem nft;
        public String normalMessageBodyHash;
        public String operationId;
        public WalletTransactionPeer peer;
        public boolean pending;
        public WalletEngine2.SendPhase phase;
        public boolean preview;
        public long random_id;
        public boolean suspected_spam;
        public String traceFeesNanograms;
        public boolean traceIncomplete;
        public boolean traceSucceeded;
        public String tx_hash;
        public long validUntil;

        public static walletTransaction TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (walletTransaction) TLObject.TLdeserialize((Class<walletTransaction>) walletTransaction.class, -1792163517 != i ? null : new walletTransaction(), inputSerializedData, i, z);
        }

        private static boolean peerEquals(WalletTransactionPeer walletTransactionPeer, WalletTransactionPeer walletTransactionPeer2) {
            if (walletTransactionPeer != walletTransactionPeer2) {
                return (walletTransactionPeer == null || walletTransactionPeer2 == null || !walletTransactionPeer.equals(walletTransactionPeer2)) ? false : true;
            }
            return true;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof walletTransaction)) {
                return false;
            }
            walletTransaction wallettransaction = (walletTransaction) obj;
            return TextUtils.equals(this.id, wallettransaction.id) && this.incoming == wallettransaction.incoming && this.pending == wallettransaction.pending && this.key_change == wallettransaction.key_change && this.failed == wallettransaction.failed && this.amount == wallettransaction.amount && this.fee == wallettransaction.fee && this.date == wallettransaction.date && peerEquals(this.peer, wallettransaction.peer) && this.comment_encrypted == wallettransaction.comment_encrypted && this.comment_encrypted_preparing == wallettransaction.comment_encrypted_preparing && TextUtils.equals(this.comment, wallettransaction.comment) && TextUtils.equals(this.tx_hash, wallettransaction.tx_hash) && Objects.equals(this.nft, wallettransaction.nft) && this.preview == wallettransaction.preview && this.feeUnknown == wallettransaction.feeUnknown && Objects.equals(this.traceFeesNanograms, wallettransaction.traceFeesNanograms) && this.validUntil == wallettransaction.validUntil && this.traceSucceeded == wallettransaction.traceSucceeded && this.traceIncomplete == wallettransaction.traceIncomplete && Objects.equals(this.operationId, wallettransaction.operationId) && Objects.equals(this.messageHash, wallettransaction.messageHash) && this.phase == wallettransaction.phase;
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.incoming = TLObject.hasFlag(readInt32, 1);
            this.gasless = TLObject.hasFlag(readInt32, 2);
            this.failed = TLObject.hasFlag(readInt32, 4);
            this.key_change = TLObject.hasFlag(readInt32, 32);
            this.comment_encrypted = TLObject.hasFlag(readInt32, 64);
            this.suspected_spam = TLObject.hasFlag(readInt32, 256);
            this.id = inputSerializedData.readString(z);
            this.amount = inputSerializedData.readInt64(z);
            this.fee = inputSerializedData.readInt64(z);
            this.date = inputSerializedData.readInt32(z);
            this.peer = WalletTransactionPeer.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(readInt32, 8)) {
                this.comment = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(readInt32, 16)) {
                this.tx_hash = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(readInt32, 128)) {
                this.nft = nftItem.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(TLObject.setFlag(TLObject.setFlag(TLObject.setFlag(TLObject.setFlag(TLObject.setFlag(TLObject.setFlag(TLObject.setFlag(TLObject.setFlag(0, 1, this.incoming), 2, this.gasless), 4, this.failed), 8, this.comment != null), 16, this.tx_hash != null), 32, this.key_change), 64, this.comment_encrypted), 128, this.nft != null), 256, this.suspected_spam);
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeString(this.id);
            outputSerializedData.writeInt64(this.amount);
            outputSerializedData.writeInt64(this.fee);
            outputSerializedData.writeInt32(this.date);
            this.peer.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(flag, 8)) {
                outputSerializedData.writeString(this.comment);
            }
            if (TLObject.hasFlag(flag, 16)) {
                outputSerializedData.writeString(this.tx_hash);
            }
            if (TLObject.hasFlag(flag, 128)) {
                this.nft.serializeToStream(outputSerializedData);
            }
        }

        public boolean set(walletTransaction wallettransaction) {
            if (this.incoming == wallettransaction.incoming && this.pending == wallettransaction.pending && this.key_change == wallettransaction.key_change && this.failed == wallettransaction.failed && this.amount == wallettransaction.amount && this.fee == wallettransaction.fee && this.date == wallettransaction.date && peerEquals(this.peer, wallettransaction.peer) && this.comment_encrypted == wallettransaction.comment_encrypted && this.suspected_spam == wallettransaction.suspected_spam && this.comment_encrypted_preparing == wallettransaction.comment_encrypted_preparing && TextUtils.equals(this.comment, wallettransaction.comment) && TextUtils.equals(this.tx_hash, wallettransaction.tx_hash) && Objects.equals(this.nft, wallettransaction.nft) && this.preview == wallettransaction.preview && this.feeUnknown == wallettransaction.feeUnknown && TextUtils.equals(this.traceFeesNanograms, wallettransaction.traceFeesNanograms) && this.validUntil == wallettransaction.validUntil && this.traceSucceeded == wallettransaction.traceSucceeded && this.traceIncomplete == wallettransaction.traceIncomplete && TextUtils.equals(this.operationId, wallettransaction.operationId) && TextUtils.equals(this.messageHash, wallettransaction.messageHash) && this.phase == wallettransaction.phase) {
                return false;
            }
            this.incoming = wallettransaction.incoming;
            this.pending = wallettransaction.pending;
            this.key_change = wallettransaction.key_change;
            this.failed = wallettransaction.failed;
            this.amount = wallettransaction.amount;
            this.fee = wallettransaction.fee;
            this.date = wallettransaction.date;
            this.peer = wallettransaction.peer;
            this.comment_encrypted = wallettransaction.comment_encrypted;
            this.suspected_spam = wallettransaction.suspected_spam;
            this.comment_encrypted_preparing = wallettransaction.comment_encrypted_preparing;
            this.comment = wallettransaction.comment;
            this.tx_hash = wallettransaction.tx_hash;
            this.nft = wallettransaction.nft;
            this.preview = wallettransaction.preview;
            this.feeUnknown = wallettransaction.feeUnknown;
            this.traceFeesNanograms = wallettransaction.traceFeesNanograms;
            this.validUntil = wallettransaction.validUntil;
            this.traceSucceeded = wallettransaction.traceSucceeded;
            this.traceIncomplete = wallettransaction.traceIncomplete;
            this.operationId = wallettransaction.operationId;
            this.messageHash = wallettransaction.messageHash;
            this.phase = wallettransaction.phase;
            return true;
        }
    }

    /* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
    public static class walletTransactionPeerAddress extends WalletTransactionPeer {
        public static final int constructor = 103596476;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.address = inputSerializedData.readString(z);
            if (TLObject.hasFlag(readInt32, 1)) {
                this.domain = inputSerializedData.readString(z);
            }
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(0, 1, this.domain != null);
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeString(this.address);
            if (TLObject.hasFlag(flag, 1)) {
                outputSerializedData.writeString(this.domain);
            }
        }
    }

    /* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
    public static class walletTransactionPeerChannel extends WalletTransactionPeer {
        public static final int constructor = 1424428081;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.channel_id = inputSerializedData.readInt64(z);
            this.address = inputSerializedData.readString(z);
            if (TLObject.hasFlag(readInt32, 1)) {
                this.domain = inputSerializedData.readString(z);
            }
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(0, 1, this.domain != null);
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeInt64(this.channel_id);
            outputSerializedData.writeString(this.address);
            if (TLObject.hasFlag(flag, 1)) {
                outputSerializedData.writeString(this.domain);
            }
        }
    }

    /* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
    public static class walletTransactionPeerOnchainGift extends WalletTransactionPeer {
        public static final int constructor = 1257549816;
        public WalletOnchainGiftAction action;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            WalletOnchainGiftAction TLdeserialize = WalletOnchainGiftAction.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.action = TLdeserialize;
            this.address = e28.a(TLdeserialize);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            this.action.serializeToStream(outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
    public static class walletTransactionPeerOnramp extends WalletTransactionPeer {
        public static final int constructor = -443213714;
        public String provider_name;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.address = inputSerializedData.readString(z);
            if (TLObject.hasFlag(readInt32, 1)) {
                this.domain = inputSerializedData.readString(z);
            }
            this.provider_name = inputSerializedData.readString(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(0, 1, this.domain != null);
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeString(this.address);
            if (TLObject.hasFlag(flag, 1)) {
                outputSerializedData.writeString(this.domain);
            }
            outputSerializedData.writeString(this.provider_name);
        }
    }

    /* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
    public static class walletTransactionPeerStaking extends WalletTransactionPeer {
        public static final int constructor = -1619557385;
        public z1d action;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            z1d z1dVar = readInt32 != 253279603 ? readInt32 != 887385256 ? readInt32 != 1438248251 ? null : z1d.a : z1d.c : z1d.b;
            if (z1dVar == null) {
                TLParseException.doThrowOrLog(inputSerializedData, "WalletStakingAction", readInt32, z);
            }
            this.action = z1dVar;
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            this.action.serializeToStream(outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
    public static class walletTransactionPeerTelegramGift extends WalletTransactionPeer {
        public static final int constructor = -193817447;
        public boolean own_profile;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.own_profile = TLObject.hasFlag(inputSerializedData.readInt32(z), 1);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(TLObject.setFlag(0, 1, this.own_profile));
        }
    }

    /* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
    public static class walletTransactionPeerUser extends WalletTransactionPeer {
        public static final int constructor = -722833299;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.user_id = inputSerializedData.readInt64(z);
            this.address = inputSerializedData.readString(z);
            if (TLObject.hasFlag(readInt32, 1)) {
                this.domain = inputSerializedData.readString(z);
            }
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(0, 1, this.domain != null);
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeInt64(this.user_id);
            outputSerializedData.writeString(this.address);
            if (TLObject.hasFlag(flag, 1)) {
                outputSerializedData.writeString(this.domain);
            }
        }
    }

    /* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
    public static class walletTransactionPeerUnsupported extends WalletTransactionPeer {
        public static final int constructor = 1921772890;

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
        }
    }
}
