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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class nw1 implements qk, dn0, zo5, ika, jka, wv4, wu4, te, rjf, n63 {
    public final /* synthetic */ byte a;

    public /* synthetic */ nw1(byte b) {
        this.a = b;
    }

    public static oj2 a() {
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
                        return new oj2(new PrismaHighlighter(byteArray));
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

    @Override // jka
    public final void b(Object obj, float f) {
        switch (this.a) {
            case 4:
                ((t12) obj).setLoadProgress(f);
                break;
            case 6:
                ((y12) obj).setSwipeOffsetY(f);
                break;
            case 21:
                zj2 zj2Var = (zj2) obj;
                zj2Var.Q1 = f;
                if (zj2Var.getParent() != null) {
                    ((View) zj2Var.getParent()).invalidate();
                    break;
                }
                break;
            case 23:
                zj2 zj2Var2 = (zj2) obj;
                zj2Var2.R1 = f;
                if (zj2Var2.getParent() != null) {
                    ((View) zj2Var2.getParent()).invalidate();
                    break;
                }
                break;
            case 25:
                zj2 zj2Var3 = (zj2) obj;
                zj2Var3.S1 = f;
                if (zj2Var3.getParent() != null) {
                    ((View) zj2Var3.getParent()).invalidate();
                    break;
                }
                break;
            default:
                zj2 zj2Var4 = (zj2) obj;
                zj2Var4.T1 = f;
                if (zj2Var4.getParent() != null) {
                    ((View) zj2Var4.getParent()).invalidate();
                    break;
                }
                break;
        }
    }

    @Override // n63
    public final p63 createDataSource() {
        return new oy(a.b);
    }

    @Override // wu4
    public final boolean d(vp6 vp6Var) {
        switch (this.a) {
            case 8:
                return false;
            default:
                return ChatAttachAlertPhotoLayout.V1.containsValue(vp6Var);
        }
    }

    @Override // dn0
    public final int g(ave aveVar, boolean z) {
        return eve.q1(0.94f, eve.u0(eve.A8, aveVar));
    }

    @Override // ika
    public final float get(Object obj) {
        switch (this.a) {
            case 3:
                return ((t12) obj).c;
            case 5:
                return ((y12) obj).getSwipeOffsetY();
            case 20:
                return ((zj2) obj).Q1;
            case 22:
                return ((zj2) obj).R1;
            case 24:
                return ((zj2) obj).S1;
            default:
                return ((zj2) obj).T1;
        }
    }

    @Override // rjf
    public final Object h(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        return num.intValue() == 0 ? md6.H(',', "Stars", num2.intValue()) : String.valueOf(num2);
    }

    @Override // wv4
    public final Object j(Object obj) {
        switch (this.a) {
            case 7:
                kka kkaVar = y12.f0;
                return Boolean.FALSE;
            default:
                return CheckBoxBase.K;
        }
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        switch (this.a) {
            case 9:
                bfVar.dismiss();
                break;
            default:
                bfVar.dismiss();
                break;
        }
    }

    @Override // qk
    public final void y(int i, int i2, boolean z) {
        MediaController.x().A0(1, i, z, false);
    }

    @Override // zo5
    public final void y0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Drawable s = imageReceiver.s();
        if (s instanceof n39) {
            n39 n39Var = (n39) s;
            n39Var.L(0);
            n39Var.stop();
            n39Var.P(false, 0.0f);
        }
    }

    @Override // zo5
    public final void b0(ImageReceiver imageReceiver) {
    }

    @Override // zo5
    public final void P0(int i, Drawable drawable) {
    }
}
