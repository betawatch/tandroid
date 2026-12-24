// default package

import android.content.DialogInterface;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h5 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;

    public /* synthetic */ h5(boolean[] zArr) {
        this.a = (byte) 1;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        switch (this.a) {
            case 0:
                i5.a = false;
                break;
            case 1:
                break;
            case 2:
                ldf.a.edit().putInt("dismissed_count", ldf.a.getInt("dismissed_count", 0) + 1).apply();
                break;
            case 3:
            case 4:
                break;
            case 5:
                MediaController.N1 = false;
                break;
            case 6:
                break;
            default:
                zed.i = false;
                break;
        }
    }

    public /* synthetic */ h5(vc vcVar, boolean[] zArr, byte b) {
        this.a = b;
    }

    public /* synthetic */ h5(byte b) {
        this.a = b;
    }

    private final void a(DialogInterface dialogInterface) {
    }

    private final void b(DialogInterface dialogInterface) {
    }

    private final void c(DialogInterface dialogInterface) {
    }

    private final void d(DialogInterface dialogInterface) {
    }
}
