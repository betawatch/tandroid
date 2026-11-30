// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.tasks.OnFailureListener;
import java.io.FileNotFoundException;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class p0b implements gna, OnFailureListener, ed, afc, ifc, Vector.TLDeserializer {
    public final /* synthetic */ byte a;

    public /* synthetic */ p0b(byte b) {
        this.a = b;
    }

    public static /* synthetic */ void a(Object obj) {
        throw new IllegalArgumentException(obj.toString());
    }

    public static /* synthetic */ void b(Object obj, String str) {
        throw new FileNotFoundException(str + obj);
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        switch (this.a) {
            case 9:
                return TLRPC.AttachMenuPeerType.TLdeserialize(inputSerializedData, i, z);
            case 10:
                return TLRPC.TL_attachMenuBotIcon.TLdeserialize(inputSerializedData, i, z);
            case 11:
                return TLRPC.TL_attachMenuBotIconColor.TLdeserialize(inputSerializedData, i, z);
            case 12:
                return TLRPC.AttachMenuBot.TLdeserialize(inputSerializedData, i, z);
            case 13:
                return TLRPC.User.TLdeserialize(inputSerializedData, i, z);
            case 14:
                return TLRPC.RestrictionReason.TLdeserialize(inputSerializedData, i, z);
            case 15:
                return TLRPC.TL_username.TLdeserialize(inputSerializedData, i, z);
            case 16:
                return TL_bots.BotInfo.TLdeserialize(inputSerializedData, i, z);
            case 17:
                return TLRPC.TL_messageRange.TLdeserialize(inputSerializedData, i, z);
            case 18:
                return TLRPC.TL_channelAdminLogEvent.TLdeserialize(inputSerializedData, i, z);
            case 19:
                return TLRPC.Chat.TLdeserialize(inputSerializedData, i, z);
            case 20:
                return TLRPC.ChannelParticipant.TLdeserialize(inputSerializedData, i, z);
            case 21:
                return TLRPC.TL_sendAsPeer.TLdeserialize(inputSerializedData, i, z);
            case 22:
                return TLRPC.TL_sponsoredMessageReportOption.TLdeserialize(inputSerializedData, i, z);
            case 23:
                return TLRPC.ChatParticipant.TLdeserialize(inputSerializedData, i, z);
            case 24:
                return TLRPC.Reaction.TLdeserialize(inputSerializedData, i, z);
            case 25:
                return TLRPC.ThemeSettings.TLdeserialize(inputSerializedData, i, z);
            case 26:
                return TL_communities.CommunityPeer.TLdeserialize(inputSerializedData, i, z);
            case 27:
                return TLRPC.TL_dcOption.TLdeserialize(inputSerializedData, i, z);
            case 28:
                return TLRPC.TL_peerBlocked.TLdeserialize(inputSerializedData, i, z);
            default:
                return TLRPC.TL_contact.TLdeserialize(inputSerializedData, i, z);
        }
    }

    @Override // gna
    public final float g(RecyclerView recyclerView) {
        return ina.j(recyclerView);
    }

    @Override // afc
    public final Object h(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        return num.intValue() == 0 ? num2.intValue() == 0 ? sc6.M0(2131748551, null) : sc6.H(',', "Stars", num2.intValue()) : String.valueOf(num2);
    }

    @Override // gna
    public final RecyclerView j(View view) {
        return ((y1b) view).a;
    }

    @Override // gna
    public final /* synthetic */ void p(RecyclerView recyclerView) {
        ck9.d(recyclerView);
    }

    @Override // ed
    public final void w(hd hdVar, int i) {
        hdVar.dismiss();
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
    }
}
