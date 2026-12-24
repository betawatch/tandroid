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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b02 implements cl, mo0, b06, k5b, l5b, l45, l35, we, eyc, kc3 {
    public final /* synthetic */ byte a;

    public /* synthetic */ b02(byte b) {
        this.a = b;
    }

    public static to2 a() {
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
                        return new to2(new PrismaHighlighter(byteArray));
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

    @Override // cl
    public final void B(int i, int i2, boolean z) {
        MediaController.x().A0(1, i, z, false);
    }

    @Override // l5b
    public final void b(Object obj, float f) {
        switch (this.a) {
            case 4:
                ((o52) obj).setLoadProgress(f);
                break;
            case 6:
                ((t52) obj).setSwipeOffsetY(f);
                break;
            case 21:
                ep2 ep2Var = (ep2) obj;
                ep2Var.Q1 = f;
                if (ep2Var.getParent() != null) {
                    ((View) ep2Var.getParent()).invalidate();
                    break;
                }
                break;
            case 23:
                ep2 ep2Var2 = (ep2) obj;
                ep2Var2.R1 = f;
                if (ep2Var2.getParent() != null) {
                    ((View) ep2Var2.getParent()).invalidate();
                    break;
                }
                break;
            case 25:
                ep2 ep2Var3 = (ep2) obj;
                ep2Var3.S1 = f;
                if (ep2Var3.getParent() != null) {
                    ((View) ep2Var3.getParent()).invalidate();
                    break;
                }
                break;
            default:
                ep2 ep2Var4 = (ep2) obj;
                ep2Var4.T1 = f;
                if (ep2Var4.getParent() != null) {
                    ((View) ep2Var4.getParent()).invalidate();
                    break;
                }
                break;
        }
    }

    @Override // kc3
    public final mc3 createDataSource() {
        return new kz(a.b);
    }

    @Override // l35
    public final boolean d(a27 a27Var) {
        switch (this.a) {
            case 8:
                return false;
            default:
                return ChatAttachAlertPhotoLayout.V1.containsValue(a27Var);
        }
    }

    @Override // k5b
    public final float get(Object obj) {
        switch (this.a) {
            case 3:
                return ((o52) obj).c;
            case 5:
                return ((t52) obj).getSwipeOffsetY();
            case 20:
                return ((ep2) obj).Q1;
            case 22:
                return ((ep2) obj).R1;
            case 24:
                return ((ep2) obj).S1;
            default:
                return ((ep2) obj).T1;
        }
    }

    @Override // eyc
    public final Object i(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        return num.intValue() == 0 ? xo6.H(',', "Stars", num2.intValue()) : String.valueOf(num2);
    }

    @Override // l45
    public final Object l(Object obj) {
        switch (this.a) {
            case 7:
                m5b m5bVar = t52.f0;
                return Boolean.FALSE;
            default:
                return CheckBoxBase.K;
        }
    }

    @Override // mo0
    public final int n(h8c h8cVar, boolean z) {
        return l8c.q1(0.94f, l8c.u0(l8c.A8, h8cVar));
    }

    @Override // b06
    public final void s(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Drawable s = imageReceiver.s();
        if (s instanceof vj9) {
            vj9 vj9Var = (vj9) s;
            vj9Var.L(0);
            vj9Var.stop();
            vj9Var.P(false, 0.0f);
        }
    }

    @Override // we
    public final void y(ef efVar, int i) {
        switch (this.a) {
            case 9:
                efVar.dismiss();
                break;
            default:
                efVar.dismiss();
                break;
        }
    }

    @Override // b06
    public final void r(ImageReceiver imageReceiver) {
    }

    @Override // b06
    public final void A(int i, Drawable drawable) {
    }
}
