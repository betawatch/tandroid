// default package

import android.view.View;
import com.google.firebase.components.ComponentRegistrar;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.List;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.utils.code.highlight.PrismaHighlighter;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class p32 implements fua, gua, ny4, nx4, ud, rkc, m93, wkc, ts2 {
    public final /* synthetic */ byte a;

    public /* synthetic */ p32(byte b) {
        this.a = b;
    }

    public static cm2 a() {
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
                        return new cm2(new PrismaHighlighter(byteArray));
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

    public static /* synthetic */ void f(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3);
    }

    @Override // gua
    public final void b(Object obj, float f) {
        switch (this.a) {
            case 1:
                ((q32) obj).setLoadProgress(f);
                break;
            case 3:
                ((v32) obj).setSwipeOffsetY(f);
                break;
            case 18:
                nm2 nm2Var = (nm2) obj;
                nm2Var.N1 = f;
                if (nm2Var.getParent() != null) {
                    ((View) nm2Var.getParent()).invalidate();
                    break;
                }
                break;
            case 20:
                nm2 nm2Var2 = (nm2) obj;
                nm2Var2.O1 = f;
                if (nm2Var2.getParent() != null) {
                    ((View) nm2Var2.getParent()).invalidate();
                    break;
                }
                break;
            case 22:
                nm2 nm2Var3 = (nm2) obj;
                nm2Var3.P1 = f;
                if (nm2Var3.getParent() != null) {
                    ((View) nm2Var3.getParent()).invalidate();
                    break;
                }
                break;
            default:
                nm2 nm2Var4 = (nm2) obj;
                nm2Var4.Q1 = f;
                if (nm2Var4.getParent() != null) {
                    ((View) nm2Var4.getParent()).invalidate();
                    break;
                }
                break;
        }
    }

    @Override // m93
    public final o93 createDataSource() {
        return new hy(a.b);
    }

    @Override // nx4
    public final boolean d(vt6 vt6Var) {
        switch (this.a) {
            case 5:
                return false;
            default:
                return ChatAttachAlertPhotoLayout.L1.containsValue(vt6Var);
        }
    }

    @Override // ts2
    public final List e(ComponentRegistrar componentRegistrar) {
        return componentRegistrar.getComponents();
    }

    @Override // rkc
    public final Object g(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        return num.intValue() == 0 ? jh6.H(',', "Stars", num2.intValue()) : String.valueOf(num2);
    }

    @Override // fua
    public final float get(Object obj) {
        switch (this.a) {
            case 0:
                return ((q32) obj).c;
            case 2:
                return ((v32) obj).getSwipeOffsetY();
            case 17:
                return ((nm2) obj).N1;
            case 19:
                return ((nm2) obj).O1;
            case 21:
                return ((nm2) obj).P1;
            default:
                return ((nm2) obj).Q1;
        }
    }

    @Override // wkc
    public final Boolean h(ggc ggcVar, View view, Integer num, Float f, Float f2) {
        byte b = this.a;
        return Boolean.FALSE;
    }

    @Override // ny4
    public final Object j(Object obj) {
        switch (this.a) {
            case 4:
                hua huaVar = v32.c0;
                return Boolean.FALSE;
            default:
                return CheckBoxBase.I;
        }
    }

    @Override // ud
    public final void p(ce ceVar, int i) {
        switch (this.a) {
            case 6:
                ceVar.dismiss();
                break;
            default:
                ceVar.dismiss();
                break;
        }
    }
}
