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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class dma implements td, gkc, nwb, owb, esa, OnFailureListener, okc, Vector.TLDeserializer {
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

    public static /* synthetic */ void j(Object obj, String str) {
        throw new FileNotFoundException(str + obj);
    }

    public static /* synthetic */ void k(Throwable th) {
        throw new IllegalStateException(th);
    }

    @Override // esa
    public final float b(RecyclerView recyclerView) {
        return gsa.j(recyclerView);
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        switch (this.a) {
            case 23:
                return TLRPC.AttachMenuPeerType.TLdeserialize(inputSerializedData, i, z);
            case 24:
                return TLRPC.TL_attachMenuBotIcon.TLdeserialize(inputSerializedData, i, z);
            case 25:
                return TLRPC.TL_attachMenuBotIconColor.TLdeserialize(inputSerializedData, i, z);
            case 26:
                return TLRPC.AttachMenuBot.TLdeserialize(inputSerializedData, i, z);
            case 27:
                return TLRPC.User.TLdeserialize(inputSerializedData, i, z);
            case 28:
                return TLRPC.RestrictionReason.TLdeserialize(inputSerializedData, i, z);
            default:
                return TLRPC.TL_username.TLdeserialize(inputSerializedData, i, z);
        }
    }

    @Override // owb
    public final void e(int i, View view) {
        ((w4b) view).setColor(i);
    }

    @Override // gkc
    public final Object f(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        switch (this.a) {
            case 8:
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

    @Override // esa
    public final RecyclerView g(View view) {
        return ((z6b) view).a;
    }

    @Override // nwb
    public final int h(View view) {
        return ((w4b) view).y;
    }

    @Override // esa
    public final /* synthetic */ void o(RecyclerView recyclerView) {
        to9.d(recyclerView);
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        switch (this.a) {
            case 0:
                break;
            case 1:
                wdVar.dismiss();
                break;
            case 2:
                wdVar.dismiss();
                break;
            case 3:
                wdVar.dismiss();
                break;
            case 10:
                m2b.b2(new lfc(6, null));
                break;
            default:
                wdVar.dismiss();
                break;
        }
    }

    public /* synthetic */ dma(byte b) {
        this.a = b;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
    }

    private final void l(wd wdVar, int i) {
    }
}
