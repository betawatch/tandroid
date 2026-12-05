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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class rla implements nd, zjc, gwb, hwb, rra, OnFailureListener, hkc, Vector.TLDeserializer {
    public final /* synthetic */ byte a;

    public static /* bridge */ /* synthetic */ ShortcutManager a(Object obj) {
        return (ShortcutManager) obj;
    }

    public static /* bridge */ /* synthetic */ Class d() {
        return ShortcutManager.class;
    }

    public static /* synthetic */ void j(Object obj) {
        throw new IllegalArgumentException(obj.toString());
    }

    public static /* synthetic */ void k(Object obj, String str) {
        throw new FileNotFoundException(str + obj);
    }

    public static /* synthetic */ void l(Throwable th) {
        throw new IllegalStateException(th);
    }

    @Override // rra
    public final float b(RecyclerView recyclerView) {
        return tra.j(recyclerView);
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        switch (this.a) {
            case 24:
                return TLRPC.AttachMenuPeerType.TLdeserialize(inputSerializedData, i, z);
            case 25:
                return TLRPC.TL_attachMenuBotIcon.TLdeserialize(inputSerializedData, i, z);
            case 26:
                return TLRPC.TL_attachMenuBotIconColor.TLdeserialize(inputSerializedData, i, z);
            case 27:
                return TLRPC.AttachMenuBot.TLdeserialize(inputSerializedData, i, z);
            case 28:
                return TLRPC.User.TLdeserialize(inputSerializedData, i, z);
            default:
                return TLRPC.RestrictionReason.TLdeserialize(inputSerializedData, i, z);
        }
    }

    @Override // hwb
    public final void e(int i, View view) {
        ((n4b) view).setColor(i);
    }

    @Override // gwb
    public final int f(View view) {
        return ((n4b) view).y;
    }

    @Override // zjc
    public final Object g(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        switch (this.a) {
            case 9:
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

    @Override // rra
    public final RecyclerView h(View view) {
        return ((q6b) view).a;
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        switch (this.a) {
            case 1:
                break;
            case 2:
                qdVar.dismiss();
                break;
            case 3:
                qdVar.dismiss();
                break;
            case 4:
                qdVar.dismiss();
                break;
            case 11:
                d2b.b2(new efc(6, null));
                break;
            default:
                qdVar.dismiss();
                break;
        }
    }

    @Override // rra
    public final /* synthetic */ void q(RecyclerView recyclerView) {
        io9.d(recyclerView);
    }

    public /* synthetic */ rla(byte b) {
        this.a = b;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
    }

    private final void m(qd qdVar, int i) {
    }
}
