// default package

import android.content.DialogInterface;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class j5 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;

    public /* synthetic */ j5(boolean[] zArr) {
        this.a = (byte) 1;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        switch (this.a) {
            case 0:
                kzg.a = false;
                break;
            case 1:
                break;
            case 2:
                wai.a.edit().putInt("dismissed_count", wai.a.getInt("dismissed_count", 0) + 1).apply();
                break;
            case 3:
            case 4:
                break;
            case 5:
                MediaController.Q1 = false;
                break;
            case 6:
                break;
            default:
                l9g.i = false;
                break;
        }
    }

    public /* synthetic */ j5(ud udVar, boolean[] zArr, byte b) {
        this.a = b;
    }

    public /* synthetic */ j5(byte b) {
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
