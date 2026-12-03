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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class bqa implements jic, md, rub, sub, kqa, OnFailureListener, ric, Vector.TLDeserializer {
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
        ((a3b) view).setColor(i);
    }

    @Override // kqa
    public final float b(RecyclerView recyclerView) {
        return mqa.j(recyclerView);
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
        return ((a3b) view).y;
    }

    @Override // jic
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

    @Override // kqa
    public final RecyclerView i(View view) {
        return ((b5b) view).a;
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        switch (this.a) {
            case 6:
                p0b.b2(new odc(6, null));
                break;
            default:
                pdVar.dismiss();
                break;
        }
    }

    @Override // kqa
    public final /* synthetic */ void q(RecyclerView recyclerView) {
        cn9.d(recyclerView);
    }

    public /* synthetic */ bqa(byte b) {
        this.a = b;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
    }
}
