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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tz1 implements bl, io0, rz5, e4b, f4b, f45, e35, ve, yfe, bc3 {
    public final /* synthetic */ byte a;

    public /* synthetic */ tz1(byte b) {
        this.a = b;
    }

    public static ko2 a() {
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
                        return new ko2(new PrismaHighlighter(byteArray));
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

    public static /* synthetic */ void d(Object obj, String str) {
        throw new IllegalArgumentException(str + obj);
    }

    public static /* synthetic */ void e(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3);
    }

    @Override // bl
    public final void D(int i, int i2, boolean z) {
        MediaController.x().A0(1, i, z, false);
    }

    @Override // f4b
    public final void b(Object obj, float f) {
        switch (this.a) {
            case 4:
                ((g52) obj).setLoadProgress(f);
                break;
            case 6:
                ((l52) obj).setSwipeOffsetY(f);
                break;
            case 21:
                vo2 vo2Var = (vo2) obj;
                vo2Var.Q1 = f;
                if (vo2Var.getParent() != null) {
                    ((View) vo2Var.getParent()).invalidate();
                    break;
                }
                break;
            case 23:
                vo2 vo2Var2 = (vo2) obj;
                vo2Var2.R1 = f;
                if (vo2Var2.getParent() != null) {
                    ((View) vo2Var2.getParent()).invalidate();
                    break;
                }
                break;
            case 25:
                vo2 vo2Var3 = (vo2) obj;
                vo2Var3.S1 = f;
                if (vo2Var3.getParent() != null) {
                    ((View) vo2Var3.getParent()).invalidate();
                    break;
                }
                break;
            default:
                vo2 vo2Var4 = (vo2) obj;
                vo2Var4.T1 = f;
                if (vo2Var4.getParent() != null) {
                    ((View) vo2Var4.getParent()).invalidate();
                    break;
                }
                break;
        }
    }

    @Override // e35
    public final boolean c(f17 f17Var) {
        switch (this.a) {
            case 8:
                return false;
            default:
                return ChatAttachAlertPhotoLayout.V1.containsValue(f17Var);
        }
    }

    @Override // bc3
    public final dc3 createDataSource() {
        return new iz(a.b);
    }

    @Override // io0
    public final int f(bqd bqdVar, boolean z) {
        return fqd.q1(0.94f, fqd.u0(fqd.A8, bqdVar));
    }

    @Override // e4b
    public final float get(Object obj) {
        switch (this.a) {
            case 3:
                return ((g52) obj).c;
            case 5:
                return ((l52) obj).getSwipeOffsetY();
            case 20:
                return ((vo2) obj).Q1;
            case 22:
                return ((vo2) obj).R1;
            case 24:
                return ((vo2) obj).S1;
            default:
                return ((vo2) obj).T1;
        }
    }

    @Override // yfe
    public final Object h(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        return num.intValue() == 0 ? oo6.H(',', "Stars", num2.intValue()) : String.valueOf(num2);
    }

    @Override // f45
    public final Object k(Object obj) {
        switch (this.a) {
            case 7:
                g4b g4bVar = l52.f0;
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

    @Override // rz5
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Drawable s = imageReceiver.s();
        if (s instanceof qi9) {
            qi9 qi9Var = (qi9) s;
            qi9Var.L(0);
            qi9Var.stop();
            qi9Var.P(false, 0.0f);
        }
    }

    @Override // rz5
    public final void v(ImageReceiver imageReceiver) {
    }

    @Override // rz5
    public final void N(int i, Drawable drawable) {
    }
}
