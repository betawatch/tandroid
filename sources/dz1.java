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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dz1 implements ck, mn0, uy5, o3b, p3b, h35, h25, wd, svc, gb3 {
    public final /* synthetic */ byte a;

    public /* synthetic */ dz1(byte b) {
        this.a = b;
    }

    public static rn2 a() {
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
                        return new rn2(new PrismaHighlighter(byteArray));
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

    @Override // ck
    public final void B(int i, int i2, boolean z) {
        MediaController.x().A0(1, i, z, false);
    }

    @Override // p3b
    public final void b(Object obj, float f) {
        switch (this.a) {
            case 4:
                ((r42) obj).setLoadProgress(f);
                break;
            case 6:
                ((w42) obj).setSwipeOffsetY(f);
                break;
            case 21:
                co2 co2Var = (co2) obj;
                co2Var.Q1 = f;
                if (co2Var.getParent() != null) {
                    ((View) co2Var.getParent()).invalidate();
                    break;
                }
                break;
            case 23:
                co2 co2Var2 = (co2) obj;
                co2Var2.R1 = f;
                if (co2Var2.getParent() != null) {
                    ((View) co2Var2.getParent()).invalidate();
                    break;
                }
                break;
            case 25:
                co2 co2Var3 = (co2) obj;
                co2Var3.S1 = f;
                if (co2Var3.getParent() != null) {
                    ((View) co2Var3.getParent()).invalidate();
                    break;
                }
                break;
            default:
                co2 co2Var4 = (co2) obj;
                co2Var4.T1 = f;
                if (co2Var4.getParent() != null) {
                    ((View) co2Var4.getParent()).invalidate();
                    break;
                }
                break;
        }
    }

    @Override // gb3
    public final ib3 createDataSource() {
        return new ky(a.b);
    }

    @Override // h25
    public final boolean d(p07 p07Var) {
        switch (this.a) {
            case 8:
                return false;
            default:
                return ChatAttachAlertPhotoLayout.V1.containsValue(p07Var);
        }
    }

    @Override // o3b
    public final float get(Object obj) {
        switch (this.a) {
            case 3:
                return ((r42) obj).c;
            case 5:
                return ((w42) obj).getSwipeOffsetY();
            case 20:
                return ((co2) obj).Q1;
            case 22:
                return ((co2) obj).R1;
            case 24:
                return ((co2) obj).S1;
            default:
                return ((co2) obj).T1;
        }
    }

    @Override // svc
    public final Object i(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        return num.intValue() == 0 ? on6.H(',', "Stars", num2.intValue()) : String.valueOf(num2);
    }

    @Override // h35
    public final Object m(Object obj) {
        switch (this.a) {
            case 7:
                q3b q3bVar = w42.f0;
                return Boolean.FALSE;
            default:
                return CheckBoxBase.I;
        }
    }

    @Override // mn0
    public final int o(f6c f6cVar, boolean z) {
        return j6c.p1(0.94f, j6c.u0(j6c.A8, f6cVar));
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        switch (this.a) {
            case 9:
                eeVar.dismiss();
                break;
            default:
                eeVar.dismiss();
                break;
        }
    }

    @Override // uy5
    public final void u(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Drawable s = imageReceiver.s();
        if (s instanceof bi9) {
            bi9 bi9Var = (bi9) s;
            bi9Var.L(0);
            bi9Var.stop();
            bi9Var.P(false, 0.0f);
        }
    }

    @Override // uy5
    public final void l(ImageReceiver imageReceiver) {
    }

    @Override // uy5
    public final void E(int i, Drawable drawable) {
    }
}
