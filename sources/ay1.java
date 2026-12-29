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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ay1 implements ok, mn0, fu5, wva, xva, g05, gz4, re, obf, g93 {
    public final /* synthetic */ byte a;

    public /* synthetic */ ay1(byte b) {
        this.a = b;
    }

    public static xl2 a() {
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
                        return new xl2(new PrismaHighlighter(byteArray));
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

    public static /* synthetic */ void b(Object obj, String str) {
        throw new IllegalArgumentException(str + obj);
    }

    public static /* synthetic */ void f(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3);
    }

    @Override // fu5
    public final void A(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Drawable s = imageReceiver.s();
        if (s instanceof ic9) {
            ic9 ic9Var = (ic9) s;
            ic9Var.L(0);
            ic9Var.stop();
            ic9Var.P(false, 0.0f);
        }
    }

    @Override // ok
    public final void C(int i, int i2, boolean z) {
        MediaController.x().A0(1, i, z, false);
    }

    @Override // xva
    public final void c(Object obj, float f) {
        switch (this.a) {
            case 4:
                ((k32) obj).setLoadProgress(f);
                break;
            case 6:
                ((p32) obj).setSwipeOffsetY(f);
                break;
            case 21:
                im2 im2Var = (im2) obj;
                im2Var.Q1 = f;
                if (im2Var.getParent() != null) {
                    ((View) im2Var.getParent()).invalidate();
                    break;
                }
                break;
            case 23:
                im2 im2Var2 = (im2) obj;
                im2Var2.R1 = f;
                if (im2Var2.getParent() != null) {
                    ((View) im2Var2.getParent()).invalidate();
                    break;
                }
                break;
            case 25:
                im2 im2Var3 = (im2) obj;
                im2Var3.S1 = f;
                if (im2Var3.getParent() != null) {
                    ((View) im2Var3.getParent()).invalidate();
                    break;
                }
                break;
            default:
                im2 im2Var4 = (im2) obj;
                im2Var4.T1 = f;
                if (im2Var4.getParent() != null) {
                    ((View) im2Var4.getParent()).invalidate();
                    break;
                }
                break;
        }
    }

    @Override // g93
    public final i93 createDataSource() {
        return new ty(a.b);
    }

    @Override // gz4
    public final boolean d(bw6 bw6Var) {
        switch (this.a) {
            case 8:
                return false;
            default:
                return ChatAttachAlertPhotoLayout.V1.containsValue(bw6Var);
        }
    }

    @Override // mn0
    public final int e(ule uleVar, boolean z) {
        return yle.q1(0.94f, yle.u0(yle.A8, uleVar));
    }

    @Override // wva
    public final float get(Object obj) {
        switch (this.a) {
            case 3:
                return ((k32) obj).c;
            case 5:
                return ((p32) obj).getSwipeOffsetY();
            case 20:
                return ((im2) obj).Q1;
            case 22:
                return ((im2) obj).R1;
            case 24:
                return ((im2) obj).S1;
            default:
                return ((im2) obj).T1;
        }
    }

    @Override // obf
    public final Object h(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        return num.intValue() == 0 ? fj6.H(',', "Stars", num2.intValue()) : String.valueOf(num2);
    }

    @Override // g05
    public final Object k(Object obj) {
        switch (this.a) {
            case 7:
                yva yvaVar = p32.f0;
                return Boolean.FALSE;
            default:
                return CheckBoxBase.K;
        }
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        switch (this.a) {
            case 9:
                zeVar.dismiss();
                break;
            default:
                zeVar.dismiss();
                break;
        }
    }

    @Override // fu5
    public final void p(ImageReceiver imageReceiver) {
    }

    @Override // fu5
    public final void J(int i, Drawable drawable) {
    }
}
