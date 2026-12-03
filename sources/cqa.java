// default package

import android.content.pm.ShortcutManager;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.tasks.OnFailureListener;
import java.io.FileNotFoundException;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_bots;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class cqa implements kic, nd, rub, sub, lqa, OnFailureListener, sic, Vector.TLDeserializer {
    public final /* synthetic */ byte a;

    public static /* bridge */ /* synthetic */ ShortcutManager c(Object obj) {
        return (ShortcutManager) obj;
    }

    public static /* bridge */ /* synthetic */ Class f() {
        return ShortcutManager.class;
    }

    public static /* synthetic */ void h(Object obj) {
        throw new IllegalArgumentException(obj.toString());
    }

    public static /* synthetic */ void j(Object obj, String str) {
        throw new FileNotFoundException(str + obj);
    }

    public static /* synthetic */ void k(Throwable th) {
        throw new IllegalStateException(th);
    }

    @Override // sub
    public final void a(int i, View view) {
        ((b3b) view).setColor(i);
    }

    @Override // lqa
    public final float b(RecyclerView recyclerView) {
        return nqa.j(recyclerView);
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        switch (this.a) {
            case 19:
                return TLRPC.AttachMenuPeerType.TLdeserialize(inputSerializedData, i, z);
            case 20:
                return TLRPC.TL_attachMenuBotIcon.TLdeserialize(inputSerializedData, i, z);
            case 21:
                return TLRPC.TL_attachMenuBotIconColor.TLdeserialize(inputSerializedData, i, z);
            case 22:
                return TLRPC.AttachMenuBot.TLdeserialize(inputSerializedData, i, z);
            case 23:
                return TLRPC.User.TLdeserialize(inputSerializedData, i, z);
            case 24:
                return TLRPC.RestrictionReason.TLdeserialize(inputSerializedData, i, z);
            case 25:
                return TLRPC.TL_username.TLdeserialize(inputSerializedData, i, z);
            case 26:
                return TL_bots.BotInfo.TLdeserialize(inputSerializedData, i, z);
            case 27:
                return TLRPC.TL_messageRange.TLdeserialize(inputSerializedData, i, z);
            case 28:
                return TLRPC.TL_channelAdminLogEvent.TLdeserialize(inputSerializedData, i, z);
            default:
                return TLRPC.Chat.TLdeserialize(inputSerializedData, i, z);
        }
    }

    @Override // rub
    public final int e(View view) {
        return ((b3b) view).y;
    }

    @Override // kic
    public final Object g(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        switch (this.a) {
            case 4:
                if (num.intValue() != 0) {
                    break;
                } else {
                    break;
                }
            default:
                if (num.intValue() != 0) {
                    break;
                } else if (num2.intValue() != 0) {
                    break;
                } else {
                    break;
                }
        }
        return String.valueOf(num2);
    }

    @Override // lqa
    public final RecyclerView i(View view) {
        return ((c5b) view).a;
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        switch (this.a) {
            case 6:
                q0b.b2(new pdc(6, null));
                break;
            default:
                qdVar.dismiss();
                break;
        }
    }

    @Override // lqa
    public final /* synthetic */ void q(RecyclerView recyclerView) {
        ep9.d(recyclerView);
    }

    public /* synthetic */ cqa(byte b) {
        this.a = b;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
    }
}
