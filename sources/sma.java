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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class sma implements ud, rkc, exb, fxb, tsa, OnFailureListener, zkc, Vector.TLDeserializer {
    public final /* synthetic */ byte a;

    public static /* bridge */ /* synthetic */ ShortcutManager a(Object obj) {
        return (ShortcutManager) obj;
    }

    public static /* bridge */ /* synthetic */ Class d() {
        return ShortcutManager.class;
    }

    public static /* synthetic */ void i(Object obj) {
        throw new IllegalArgumentException(obj.toString());
    }

    public static /* synthetic */ void k(Object obj, String str) {
        throw new FileNotFoundException(str + obj);
    }

    public static /* synthetic */ void l(Throwable th) {
        throw new IllegalStateException(th);
    }

    @Override // fxb
    public final void c(int i, View view) {
        ((n5b) view).setColor(i);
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

    @Override // exb
    public final int e(View view) {
        return ((n5b) view).y;
    }

    @Override // tsa
    public final float f(RecyclerView recyclerView) {
        return vsa.j(recyclerView);
    }

    @Override // rkc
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

    @Override // tsa
    public final RecyclerView j(View view) {
        return ((q7b) view).a;
    }

    @Override // ud
    public final void p(ce ceVar, int i) {
        switch (this.a) {
            case 1:
                break;
            case 2:
                ceVar.dismiss();
                break;
            case 3:
                ceVar.dismiss();
                break;
            case 4:
                ceVar.dismiss();
                break;
            case 11:
                d3b.d2(new tfc(6, null));
                break;
            default:
                ceVar.dismiss();
                break;
        }
    }

    @Override // tsa
    public final /* synthetic */ void r(RecyclerView recyclerView) {
        gp9.d(recyclerView);
    }

    public /* synthetic */ sma(byte b) {
        this.a = b;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
    }

    private final void m(ce ceVar, int i) {
    }
}
