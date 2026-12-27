// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.utils.code.highlight.PrismaHighlighter;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uz1 implements bl, io0, tz5, d5b, e5b, g45, f35, ve, khe, cc3 {
    public final /* synthetic */ byte a;

    public /* synthetic */ uz1(byte b) {
        this.a = b;
    }

    public static lo2 a() {
        InputStream open = a.b.getAssets().open("grammars.dat");
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byte[] bArr = new byte[TLObject.FLAG_13];
                while (true) {
                    int read = open.read(bArr);
                    if (read == -1) {
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        byteArrayOutputStream.close();
                        open.close();
                        return new lo2(new PrismaHighlighter(byteArray));
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                }
            } finally {
            }
        } catch (Throwable th) {
            if (open != null) {
                try {
                    open.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static /* synthetic */ void c(Object obj, String str) {
        throw new IllegalArgumentException(str + obj);
    }

    public static /* synthetic */ void e(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3);
    }

    @Override // bl
    public final void D(int i, int i2, boolean z) {
        MediaController.x().A0(1, i, z, false);
    }

    @Override // e5b
    public final void b(Object obj, float f) {
        switch (this.a) {
            case 4:
                ((h52) obj).setLoadProgress(f);
                break;
            case 6:
                ((m52) obj).setSwipeOffsetY(f);
                break;
            case 21:
                wo2 wo2Var = (wo2) obj;
                wo2Var.Q1 = f;
                if (wo2Var.getParent() != null) {
                    ((View) wo2Var.getParent()).invalidate();
                    break;
                }
                break;
            case 23:
                wo2 wo2Var2 = (wo2) obj;
                wo2Var2.R1 = f;
                if (wo2Var2.getParent() != null) {
                    ((View) wo2Var2.getParent()).invalidate();
                    break;
                }
                break;
            case 25:
                wo2 wo2Var3 = (wo2) obj;
                wo2Var3.S1 = f;
                if (wo2Var3.getParent() != null) {
                    ((View) wo2Var3.getParent()).invalidate();
                    break;
                }
                break;
            default:
                wo2 wo2Var4 = (wo2) obj;
                wo2Var4.T1 = f;
                if (wo2Var4.getParent() != null) {
                    ((View) wo2Var4.getParent()).invalidate();
                    break;
                }
                break;
        }
    }

    @Override // cc3
    public final ec3 createDataSource() {
        return new iz(a.b);
    }

    @Override // f35
    public final boolean d(t17 t17Var) {
        switch (this.a) {
            case 8:
                return false;
            default:
                return ChatAttachAlertPhotoLayout.V1.containsValue(t17Var);
        }
    }

    @Override // io0
    public final int f(krd krdVar, boolean z) {
        return ord.q1(0.94f, ord.u0(ord.A8, krdVar));
    }

    @Override // d5b
    public final float get(Object obj) {
        switch (this.a) {
            case 3:
                return ((h52) obj).c;
            case 5:
                return ((m52) obj).getSwipeOffsetY();
            case 20:
                return ((wo2) obj).Q1;
            case 22:
                return ((wo2) obj).R1;
            case 24:
                return ((wo2) obj).S1;
            default:
                return ((wo2) obj).T1;
        }
    }

    @Override // khe
    public final Object h(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        return num.intValue() == 0 ? qo6.H(',', "Stars", num2.intValue()) : String.valueOf(num2);
    }

    @Override // g45
    public final Object k(Object obj) {
        switch (this.a) {
            case 7:
                f5b f5bVar = m52.f0;
                return Boolean.FALSE;
            default:
                return CheckBoxBase.K;
        }
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        switch (this.a) {
            case 9:
                dfVar.dismiss();
                break;
            default:
                dfVar.dismiss();
                break;
        }
    }

    @Override // tz5
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Drawable s = imageReceiver.s();
        if (s instanceof qj9) {
            qj9 qj9Var = (qj9) s;
            qj9Var.L(0);
            qj9Var.stop();
            qj9Var.P(false, 0.0f);
        }
    }

    @Override // tz5
    public final void v(ImageReceiver imageReceiver) {
    }

    @Override // tz5
    public final void N(int i, Drawable drawable) {
    }
}
